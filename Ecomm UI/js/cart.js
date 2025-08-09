let cart=JSON.parse(localStorage.getItem("cart")) || [];

function loadCart()
{
    let cartItems=document.getElementById("cart-items");
    let totalAmount=0;
    cartItems.innerHTML="";

    cart.forEach((item,index) => {
        let itemTotal=item.price+item.quantity;
        totalAmount+=itemTotal;

        cartItems.innerHTML+=`
        <tr>
            <td><img src="${item.imageURL}" width=
            "50"></td>
            <td>${item.name}</td>
            <td>${item.price}</td>
            <td>
                       <button class="btn btn-sm btn-secondary" onclick="changeQuantity(${index},1)">+</button>
                       ${item.quantity}
                       <button class="btn btn-sm btn-secondary" onclick="changeQuantity(${index},-1)">-</button>
            </td>
            <td>₹ ${itemTotal}</td>
            <td><button class="btn btn-sm btn-danger" onclick="removeFromCart(${index})">X</button></td>

        </tr>
        `;
    });
    document.getElementById("total-amount").innerText=totalAmount;
}
function changeQuantity(index,change){
    let cart=JSON.parse(localStorage.getItem("cart"))|| [];
    cart[index].quantity+=change;
    if(cart[index].quantity<=0){
        cart.splice(index,1);
    }
    localStorage.setItem("cart",JSON.stringify(cart));
    loadCart();
    updateCartCounter();
}

function addtoCart(id,name,price,imageURL)
{
    console.log("Adding products to cart:",id,name,price,imageURL);
    price=parseFloat(price);
    let itemIndex=cart.findIndex((item)=>{
        item.id===id;
    })
    if(itemIndex!==-1){
        cart[itemIndex].quantity+=1;
    }
    else{
        cart.push({
            id: id,
            name: name,
            price:price,
            imageURL:imageURL,
            quantity:1
        })
    }
    localStorage.setItem("cart",JSON.stringify(cart));
    updateCartCounter();
}

function updateCartCounter(){
    
    let cart= JSON.parse(localStorage.getItem("cart"))||[];
    document.querySelector(".cart-badge").innerText=cart.length;;
    
}

function removeFromCart(index){
  
    let cart= JSON.parse(localStorage.getItem("cart"))||[];
    cart.splice(index,1);
    localStorage.setItem("cart",JSON.stringify(cart));
    loadCart();
    updateCartCounter();
}
loadCart();
document.addEventListener("DOMContentLoaded",loadCart);