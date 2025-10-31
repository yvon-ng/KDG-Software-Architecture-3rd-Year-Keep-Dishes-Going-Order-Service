import { SERVER_URL } from "./restaurantPresenter.ts";
import "../../css/dish.css";
import type { Menu } from "../domain/Menu.ts";

const dishesTable = document.querySelector<HTMLDivElement>('#dishes')!;
const queryString = window.location.search;
const urlParams = new URLSearchParams(queryString);
const restaurantId = urlParams.get("restaurantId")!;

// Basket elements
// const basketSidebar = document.querySelector<HTMLDivElement>('#basket')!;
const basketItemsList = document.querySelector<HTMLUListElement>('#basket-items')!;
const basketTotal = document.querySelector<HTMLSpanElement>('#basket-total')!;
const checkoutButton = document.querySelector<HTMLButtonElement>('#checkout-btn')!;

let basket: { name: string; price: number }[] = [];

export async function fetchDishesOfRestaurant(id: string): Promise<Menu[]> {
    const response = await fetch(SERVER_URL + `/api/menus/restaurant/${id}`);
    if (response.ok) {
        return response.json();
    }
    return Promise.resolve([]);
}

function showDishes(menus: Menu[]) {
    dishesTable.innerHTML = menus.map(menu => {
        const dishesHtml = menu.dishes.map(dish => {
            const availabilityText = dish.availability
                .toLowerCase()
                .split('_')
                .map(word => word.charAt(0).toUpperCase() + word.slice(1))
                .join(' ');

            const tagsHtml = dish.tags.map(t => `<span>${t}</span>`).join('');

            return `
                <div class="dish-card" data-name="${dish.name}" data-price="${dish.price}">
                    <div>
                        <p class="isAvailable ${dish.availability.toLowerCase()}">${availabilityText}</p>
                        <h4 class="dish-name">${dish.name}</h4>
                        <hr>
                        <p class="dish-description">${dish.description}</p>
                        <p class="dish-preparation-time"><span>${dish.preparationTime}</span> min</p>
                        <p class="dish-tags">
                            <span class="dish-tag">${tagsHtml}</span>
                            <span class="dish-tag">${dish.category}</span>
                        </p>
                        <p class="dish-price">€ ${dish.price}</p>
                    </div>
                </div>
            `;
        }).join('');

        return `
            <div class="menu-section">
                <h2 class="menu-name">${menu.name}</h2>
                <div class="dish-list">
                    ${dishesHtml}
                </div>
            </div>
        `;
    }).join('');

    document.querySelectorAll<HTMLDivElement>('.dish-card').forEach(card => {
        card.addEventListener('click', () => {
            const name = card.dataset.name!;
            const price = parseFloat(card.dataset.price!);
            addToBasket(name, price);
        });
    });
}

function addToBasket(name: string, price: number) {
    basket.push({ name, price });
    renderBasket();
}

function renderBasket() {
    basketItemsList.innerHTML = basket.map(item => `
        <li class="basket-item">
            <span>${item.name}</span>
            <span>€ ${item.price.toFixed(2)}</span>
        </li>
    `).join('');

    const total = basket.reduce((sum, item) => sum + item.price, 0);
    basketTotal.textContent = total.toFixed(2);

    document.querySelectorAll<HTMLLIElement>('.basket-item').forEach(itemEl => {
        itemEl.addEventListener('click', () => {
            const index = parseInt(itemEl.dataset.index!);
            removeFromBasket(index);
        });
    });
}

function removeFromBasket(index: number) {
    basket.splice(index, 1);
    renderBasket();
}

checkoutButton.addEventListener('click', () => {
    handleCheckout();
})

function handleCheckout() {

    window.location.href = `../../../src/pages/confirmOrder.html`;
}

export async function postBasket(){
    const response = await fetch(SERVER_URL + `/api/menus/restaurant/${id}`); //TODO
    if (response.ok) {
        return response.json();
    }
    return Promise.resolve([]);
}

export async function getAndShowDishesOfRestaurant() {
    showDishes(await fetchDishesOfRestaurant(restaurantId));
}

getAndShowDishesOfRestaurant();
