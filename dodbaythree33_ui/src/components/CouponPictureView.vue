<template> 


    <div>
        <div class="row card-container">
            <div class="col coupon-card" v-for="coupon in coupons" :key="coupon.couponId">
                <div class="coupon-info">
                
                         <div class="coupon-image">
                            <img :src="require('@/assets/a01.png')" alt="Coupon image" class="coupon-img" />
                        </div>

        		<div class="coupon-name"><a :href="'#coupon/' +  coupon.couponId"  target="_blank" class="coupon-link">{{ coupon.code }}</a></div>
		  	        		<div class="coupon-detail">{{ coupon.discountPercentage }}</div>
	        		<div class="coupon-detail">{{ coupon.expiryDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        coupons: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.coupon-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.coupon-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.coupon-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.coupon-info {
    margin-top: 0px;
}

.coupon-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.coupon-details p {
    margin-top: 0px;
    text-align: left;
}

.coupon-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.coupon-image {
	height: 200px;

}

.coupon-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
