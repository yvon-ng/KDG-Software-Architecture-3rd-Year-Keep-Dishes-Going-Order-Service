import {SERVER_URL} from "./restaurantPresenter.ts";
import type {Basket} from "../domain/Basket.ts";

const queryString = window.location.search;
const urlParams = new URLSearchParams(queryString);
const customerId = urlParams.get("customerId")!;
const restaurantId = urlParams.get("restaurantId")!;

const basketDiv = document.querySelector<HTMLDivElement>('#basket')!;
const cancelButton = document.querySelector<HTMLButtonElement>('#cancel-order-btn')!;

export async function fetchBasketByUserAndRestaurant(userId: string, restaurantID: string): Promise<Basket> {
    const response = await fetch(SERVER_URL + `/api/baskets/${userId}/${restaurantID}`);
    if (response.ok) {
        return response.json();
    }
    return { basketItems: [] };
}
function showBasket(basket: Basket) {

    if (!basket.basketItems || basket.basketItems.length === 0) {
        basketDiv.innerHTML = `<p class="text-muted">Your basket is empty.</p>`;
        return;
    }

    const total = basket.basketItems.reduce((sum, dish) => sum + dish.currentPrice * dish.quantity, 0);

    basketDiv.innerHTML = `
        <ul class="basket-list">
            ${basket.basketItems.map(dish => {
        const priceChanged = dish.oldPrice !== dish.currentPrice;
        return `
                    <li class="basket-item">
                        <span>${dish.dishName} × ${dish.quantity} 
                            <small>
                                ${priceChanged ? `<span class="price-old">€ ${dish.oldPrice.toFixed(2)}</span>` : ''}
                                <span class="price-current ${priceChanged ? '' : 'no-change'}">€ ${dish.currentPrice.toFixed(2)} each</span>
                            </small>
                        </span>
                        <span class="price-current ${priceChanged ? '' : 'no-change'}">€ ${(dish.currentPrice * dish.quantity).toFixed(2)}</span>
                    </li>
                `;
    }).join('')}
        </ul>
        <p class="basket-total"><strong>Total:</strong> € ${total.toFixed(2)}</p>
    `;
}


async function deleteBasket() {
    const response = await fetch(`${SERVER_URL}/api/baskets/${customerId}/${restaurantId}`, {
        method: 'DELETE'
    });

    if (response.ok) {
        window.location.href = `../../../src/pages/dishes.html?restaurantId=${restaurantId}`;
    } else {
        basketDiv.innerHTML = `<p class="text-danger">Failed to cancel your basket. Please try again.</p>`;
    }
}


export async function getAndShowBasket() {
    const basket = await fetchBasketByUserAndRestaurant(customerId, restaurantId);
    showBasket(basket);
    cancelButton.addEventListener('click', deleteBasket);
}

getAndShowBasket();
