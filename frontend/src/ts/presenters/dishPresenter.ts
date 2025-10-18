import {SERVER_URL} from "./restaurantPresenter.ts";
import type {Dish} from "../domain/Dish.ts";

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
        return `
            <div class="restaurant-card">
                <div>
                    <h4>${dish.name}</h4>
                    <p>${dish.tag}</p>
                    <p>${dish.availability}</p>
                    <p>${dish.price}</p>
                    <p>${dish.category}</p>
                    <p>${dish.description}</p>
                    <p>${dish.preparationTime}</p>
                </div>
            </div>
        `;
    }).join('');
}

export async function getAndShowDishesOfRestaurant() {
    showDishes(await fetchDishesOfRestaurant(restaurantId));
}

getAndShowDishesOfRestaurant();