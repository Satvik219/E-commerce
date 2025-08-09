const BASE_URL="http://localhost:8080"

async function loadProduct()
{
    try{
   const response = await fetch(`${BASE_URL}/product/all-product`);
   const product= await response.json();

   let trendingList=document.getElementById("trending-products");
   let clothingList=document.getElementById("clothing-products");
   let ElectronicsList=document.getElementById("electronic-products");
    
   trendingList.innerHTML="";
   clothingList.innerHTML="";
   ElectronicsList.innerHTML="";
    
   product.forEach(product => {
    let productCard= `
    <div class="col-lg-4 col-md-6 mb-5">
        <div class="card text-center p-2 h-100">
            <img src="${product.imageURL}" alt="${product.name}" class="card-img-top">
            <div>
                <h5 class="card-title">${product.name}</h5>
                <p class="card-text">${product.description}</p>
                <p class="price"><strong>₹${product.price}</strong></p>
                <button class="btn btn-primary mt-auto" 
                onclick="addtoCart(${product.id},'${product.name}',${product.price},'${product.imageURL}')"
                >
                Add To Cart
                </button>
            </div>
        </div>
    </div>
    `;
    if(product.category==="Clothing"){
        clothingList.innerHTML+= productCard;
    }
    else if(product.category==="Electronics"){
        ElectronicsList.innerHTML+= productCard;
    }
    else{
        trendingList.innerHTML+= productCard;
    }
   });

    }
    catch(error){
        console.log("Error fetching products:",error);

        
    }
}