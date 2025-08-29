
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Coupons</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalCoupons = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalCoupons">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Coupon</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="CouponId" type="text" placeholder="Enter CouponId" v-model="couponToAdd.couponId"></base-input>
  <base-input label="Code" type="text" placeholder="Enter Code" v-model="couponToAdd.code"></base-input>
  <base-input label="DiscountPercentage" type="text" placeholder="Enter DiscountPercentage" v-model="couponToAdd.discountPercentage"></base-input>
  <base-input label="ExpiryDate" type="text" placeholder="Enter ExpiryDate" v-model="couponToAdd.expiryDate"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Coupons</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="coupons" :row-key="record => record.CouponId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="couponId" slot-scope="dataIndex">
	              	<router-link  :to="`/coupon/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <CouponPictureView :coupons="coupons" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import CouponService from "../services/CouponService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import CouponPictureView from './CouponPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const couponsColumns = [
  "couponId",
  "couponId"
]

export default {
  props: {
    coupons: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    CouponPictureView
  },

  data() {
    return {
      modalCoupons: false,
        isTableView: false,

      columns: [
        {
          title: 'Coupon Id',
		dataIndex: 'couponId',
          visible: true,
          scopedSlots: { customRender: 'couponId' },
          sorter: true
          //sorter: (a, b) => a.couponId - b.couponId,
          //sorter: (a, b) => a.couponId.localeCompare(b.couponId),
        },
        {
          title: 'Code',
		dataIndex: 'code',
          visible: true,
          scopedSlots: { customRender: 'code' },
          sorter: true
          //sorter: (a, b) => a.code - b.code,
          //sorter: (a, b) => a.code.localeCompare(b.code),
        },
        {
          title: 'Discount Percentage',
		dataIndex: 'discountPercentage',
          visible: true,
          scopedSlots: { customRender: 'discountPercentage' },
          sorter: true
          //sorter: (a, b) => a.discountPercentage - b.discountPercentage,
          //sorter: (a, b) => a.discountPercentage.localeCompare(b.discountPercentage),
        },
        {
          title: 'Expiry Date',
		dataIndex: 'expiryDate',
          visible: true,
          scopedSlots: { customRender: 'expiryDate' },
          sorter: true
          //sorter: (a, b) => a.expiryDate - b.expiryDate,
          //sorter: (a, b) => a.expiryDate.localeCompare(b.expiryDate),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} coupons`,
			},

			coupons: [],
			couponToAdd: {},

			couponsTable: {
				columns: [...couponsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'couponId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForCouponsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderCouponsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let couponsTableData = [];
			for (let i = 0; i < this.coupons.length; i++) {
				couponsTableData.push({
					id: i,
					couponId: this.coupons[i].couponId,
					couponId: this.coupons[i].couponId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-coupons', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToProductDetail(id) {
	      this.$router.push({ name: 'ProductDetail', params: { productId: id.toString() }})
	    },
	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToCategoryDetail(id) {
	      this.$router.push({ name: 'CategoryDetail', params: { categoryId: id.toString() }})
	    },
	    routingToOrderDetail(id) {
	      this.$router.push({ name: 'OrderDetail', params: { orderId: id.toString() }})
	    },
	    routingToOrderItemDetail(id) {
	      this.$router.push({ name: 'OrderItemDetail', params: { orderItemId: id.toString() }})
	    },
	    routingToCartDetail(id) {
	      this.$router.push({ name: 'CartDetail', params: { cartId: id.toString() }})
	    },
	    routingToCartItemDetail(id) {
	      this.$router.push({ name: 'CartItemDetail', params: { cartItemId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToAddressDetail(id) {
	      this.$router.push({ name: 'AddressDetail', params: { addressId: id.toString() }})
	    },
	    routingToAuctionDetail(id) {
	      this.$router.push({ name: 'AuctionDetail', params: { auctionId: id.toString() }})
	    },
	    routingToBidDetail(id) {
	      this.$router.push({ name: 'BidDetail', params: { bidId: id.toString() }})
	    },
	    routingToWishlistDetail(id) {
	      this.$router.push({ name: 'WishlistDetail', params: { wishlistId: id.toString() }})
	    },
	    routingToWishlistItemDetail(id) {
	      this.$router.push({ name: 'WishlistItemDetail', params: { wishlistItemId: id.toString() }})
	    },
	    routingToSellerDetail(id) {
	      this.$router.push({ name: 'SellerDetail', params: { sellerId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToFeedbackDetail(id) {
	      this.$router.push({ name: 'FeedbackDetail', params: { feedbackId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToCouponDetail(id) {
	      this.$router.push({ name: 'CouponDetail', params: { couponId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalCoupons = false;
	
	      const currentDate = new Date().getTime();
	      this.couponToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.couponToAdd);
	      console.log(jsonData);
	      
	      const res = await CouponService.addCoupon(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderCouponsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.coupon-link {
	color: #11ba81;
}

</style>
