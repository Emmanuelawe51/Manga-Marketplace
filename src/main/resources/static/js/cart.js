// Function to add an item to the cart
function addToCart() {
    const productName = document.getElementById("purchaseButton").getAttribute("data-product-name");

    if (confirm("Would you like to add this item to your cart?")) {
        fetch(`/cart/add/${encodeURIComponent(productName)}`, { 
            method: 'POST',
            headers: { 'Content-Type': 'application/json' }
        }).then(response => {
            if (response.ok) {
                alert("Item added to cart!");
                location.reload(); 
            } else {
                alert("Failed to add item to cart.");
            }
        }).catch(error => {
            console.error("Error:", error);
        });
    }
}

// Function to remove an item from the cart
function removeFromCart(productName) {
    if (confirm("Are you sure you want to remove this item from your cart?")) {
        fetch(`/cart/remove/${encodeURIComponent(productName)}`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' }
        }).then(response => {
            if (response.ok) {
                location.reload();
            } else {
                alert("Failed to remove item from cart.");
            }
        }).catch(error => {
            console.error("Error:", error);
        });
    }
}

// Function to update item quantity
function updateQuantity(productName, delta) {
    fetch(`/cart/update/${encodeURIComponent(productName)}?delta=${delta}`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' }
    }).then(response => response.json())
    .then(data => {
        document.querySelector(".cart-badge").innerText = data.totalQuantity; 
        document.querySelector("#total-items").innerText = data.totalQuantity; 
        document.querySelector("#total-price").innerText = data.totalPrice.toFixed(2);

        const productRow = document.querySelector(`[data-product-name="${productName}"]`);
        if (productRow) {
            const quantitySpan = productRow.querySelector(".quantity");
            const updatedProduct = data.cartItems.find(item => item.name === productName);

            if (updatedProduct) {
                quantitySpan.innerText = updatedProduct.quantity; 
            } else {
                productRow.remove();
            }
        }
    }).catch(error => {
        console.error("Error:", error);
    });
}

function purchaseAll() {
    fetch('/cart/purchase', { method: 'POST' })
        .then(response => {
            if (response.ok) {
                window.location.href = '/account'; 
            } else {
                alert('Failed to complete purchase.');
            }
        });
}

// Add event listeners when the DOM is loaded
document.addEventListener("DOMContentLoaded", function() {

    document.querySelectorAll(".decrease-btn").forEach(button => {
        button.addEventListener("click", function() {
            const productName = this.getAttribute("data-product-name");
            updateQuantity(productName, -1);
        });
    });

    document.querySelectorAll(".increase-btn").forEach(button => {
        button.addEventListener("click", function() {
            const productName = this.getAttribute("data-product-name");
            updateQuantity(productName, 1);
        });
    });

    // Add event listener for remove buttons
    document.querySelectorAll(".remove-btn").forEach(button => {
        button.addEventListener("click", function() {
            const productName = this.getAttribute("data-product-name");
            removeFromCart(productName);
        });
    });

    // Add event listener for purchase button
    const purchaseButton = document.getElementById("purchase-button");
    if (purchaseButton) {
        purchaseButton.addEventListener("click", purchaseAll);
    }

    // Add event listener for the purchase button on product-details.html
    const productPurchaseButton = document.getElementById("purchaseButton");
    if (productPurchaseButton) {
        productPurchaseButton.addEventListener("click", addToCart);
    }
});