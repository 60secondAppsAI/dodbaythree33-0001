<template> 


    <div>
        <div class="row card-container">
            <div class="col orderItem-card" v-for="orderItem in orderItems" :key="orderItem.orderItemId">
                <div class="orderItem-info">
                
                         <div class="orderItem-image">
                            <img :src="require('@/assets/a01.png')" alt="OrderItem image" class="orderItem-img" />
                        </div>

        		<div class="orderItem-name"><a :href="'#orderItem/' +  orderItem.orderItemId"  target="_blank" class="orderItem-link">{{ orderItem.quantity }}</a></div>
		  	  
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
        orderItems: Array,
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

.orderItem-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.orderItem-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.orderItem-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.orderItem-info {
    margin-top: 0px;
}

.orderItem-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.orderItem-details p {
    margin-top: 0px;
    text-align: left;
}

.orderItem-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.orderItem-image {
	height: 200px;

}

.orderItem-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
