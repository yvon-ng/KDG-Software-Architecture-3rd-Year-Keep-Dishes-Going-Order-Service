import {SERVER_URL} from "./restaurantPresenter.ts";
import type {Basket} from "../domain/Basket.ts";

const queryString = window.location.search;
const urlParams = new URLSearchParams(queryString);
const customerId = urlParams.get("customerId")!;
const restaurantId = urlParams.get("restaurantId")!;

const basketDiv = document.querySelector<HTMLDivElement>('#basket')!;

export async function fetchBasketByUserAndRestaurant(userId: string, restaurantID: string): Promise<Basket> {
    const response = await fetch(SERVER_URL + `/api/baskets/${userId}/${restaurantID}`);
    if (response.ok) {
        return response.json();
    }
    return { dishes: [] };
}

function showBasket(basket: Basket) {

    if (!basket.dishes || basket.dishes.length === 0) {
        basketDiv.innerHTML = `<p class="text-muted">Your basket is empty.</p>`;
        return;
    }

    const total = basket.dishes.reduce((sum, dish) => sum + dish.price * dish.quantity, 0);

    basketDiv.innerHTML = `
        <ul class="basket-list">
            ${basket.dishes.map(dish => `
                <li class="basket-item">
                    <span>${dish.dishName} × ${dish.quantity} <small>(€ ${dish.price.toFixed(2)} each)</small></span>
                    <span>€ ${(dish.price * dish.quantity).toFixed(2)}</span>
                </li>
            `).join('')}
        </ul>
        <p class="basket-total"><strong>Total:</strong> € ${total.toFixed(2)}</p>
    `;
}


export async function getAndShowBasket() {
    const basket = await fetchBasketByUserAndRestaurant(customerId, restaurantId);
    showBasket(basket);
}

getAndShowBasket();
