import {SERVER_URL} from "./restaurantPresenter.ts";
import type {Dish} from "../domain/Dish.ts";
import "../../css/dish.css"

const dishesTable = document.querySelector<HTMLDivElement>('#dishes')!;
const queryString = window.location.search;
const urlParams = new URLSearchParams(queryString);
const restaurantId = urlParams.get("restaurantId")!;

export async function fetchDishesOfRestaurant(id: string): Promise<Dish[]> {
    const response = await (fetch(SERVER_URL + `/api/dishes/restaurant/${id}`));
    if (response.ok) {
        return response.json();
    }
    return Promise.resolve([]);
}

function showDishes(dishes: Dish[]) {
    dishesTable.innerHTML = dishes.map(dish => {
        const availabilityText = dish.availability
            .toLowerCase()
            .split('_')
            .map(word => word.charAt(0).toUpperCase() + word.slice(1))
            .join(' ');

        return `
            <div class="dish-card">
                <div>
                    <p class="isAvailable ${dish.availability.toLowerCase()}">${availabilityText}</p>
                    <h4 class="dish-name">${dish.name}</h4>
                    <hr>
                    <p class="dish-description">${dish.description}</p>
                    <p class="dish-preparation-time"><span>${dish.preparationTime}</span> min</p>
                    <p class="dish-tag">${dish.tag}</p>
                    <p class="dish-tag">${dish.category}</p>
                    <p class="dish-price">€ ${dish.price}</p>
                </div>
            </div>
        `;
    }).join('');
}

export async function getAndShowDishesOfRestaurant() {
    showDishes(await fetchDishesOfRestaurant(restaurantId));
}

getAndShowDishesOfRestaurant();