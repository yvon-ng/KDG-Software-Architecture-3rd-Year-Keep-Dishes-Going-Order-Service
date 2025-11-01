import {SERVER_URL} from "./restaurantPresenter.ts";
import "../../css/dish.css";
import type {Menu} from "../domain/Menu.ts";

const dishesTable = document.querySelector<HTMLDivElement>('#dishes')!;
const queryString = window.location.search;
const urlParams = new URLSearchParams(queryString);
const restaurantId = urlParams.get("restaurantId")!;

// Basket elements
// const basketSidebar = document.querySelector<HTMLDivElement>('#basket')!;
const basketItemsList = document.querySelector<HTMLUListElement>('#basket-items')!;
const basketTotal = document.querySelector<HTMLSpanElement>('#basket-total')!;
const checkoutButton = document.querySelector<HTMLButtonElement>('#checkout-btn')!;

type BasketItem = {
    dishName: string;
    quantity: number;
    oldPrice: number;
    currentPrice: number;
};


let basket: BasketItem[] = [];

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
                <div class="dish-card" data-dish-name="${dish.name}" data-price="${dish.price}" data-availability="${dish.availability.toLowerCase()}">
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
            const availability = card.dataset.availability!;
            if (availability === 'available') {
                const name = card.dataset.dishName!;
                const price = parseFloat(card.dataset.price!);
                addToBasket(name, price);
            }
        });
    });
}

function addToBasket(dishName: string, price: number) {
    const existing = basket.find(item => item.dishName === dishName);
    if (existing) {
        existing.quantity++;
    } else {
        basket.push({dishName, quantity: 1, oldPrice: price, currentPrice: price});
    }
    renderBasket();
}

function removeFromBasket(name: string) {
    basket = basket.filter(item => item.dishName !== name);
    renderBasket();
}


function renderBasket() {
    basketItemsList.innerHTML = basket.map(item => `
        <li class="basket-item" data-dish-name="${item.dishName}">
            <span>${item.dishName} × ${item.quantity}</span>
            <span>€ ${(item.currentPrice * item.quantity).toFixed(2)}</span>
        </li>
    `).join('');

    const total = basket.reduce((sum, item) => sum + item.currentPrice * item.quantity, 0);
    basketTotal.textContent = total.toFixed(2);

    document.querySelectorAll<HTMLLIElement>('.basket-item').forEach(itemEl => {
        itemEl.addEventListener('click', () => {
            const name = itemEl.dataset.dishName!;
            removeFromBasket(name);
        });
    });
}

checkoutButton.addEventListener('click', () => {
    handleCheckout();
})

async function handleCheckout() {
    const guestId = "11111111-1111-1111-1111-111111111111"; // replace with actual logged-in user ID
    await postBasket(guestId, restaurantId);
    window.location.href = `../../../src/pages/confirmOrder.html?customerId=${guestId}&restaurantId=${restaurantId}`;
}

export async function postBasket(guestId: string, restaurantId: string) {
    const response = await fetch(SERVER_URL + `/api/baskets?customerId=${guestId}&restaurantId=${restaurantId}`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(basket)
    });

    if (response.ok) {
        return response.json();
    }
    return Promise.resolve([]);
}

export async function getAndShowDishesOfRestaurant() {
    showDishes(await fetchDishesOfRestaurant(restaurantId));
}

getAndShowDishesOfRestaurant();
