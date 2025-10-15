import type {Restaurant} from "./domain/Restaurant.ts";

const SERVER_URL = "http://localhost:8085";
const RESTAURANTS_URL = `${SERVER_URL}/api/restaurants`;
const restaurantsTable = document.querySelector<HTMLDivElement>('#restaurants')!;

export async function fetchRestaurants(): Promise<Restaurant[]> {
    const response = await (fetch(RESTAURANTS_URL));
    if (response.ok) {
        return response.json();
    }
    return Promise.resolve([]);
}

function showOrders(restaurants: Restaurant[]) {
    restaurantsTable.innerHTML = restaurants.map(restaurant => `
        <div class="restaurant-card">
            <div>
                <h4 class="restaurant-name">${restaurant.name}</h4>
                <hr>
                <p class="restaurant-hours">${restaurant.openingHours.map(h => `${h.day}: <br> ${h.open.slice(0, 5)}-${h.close.slice(0, 5)}`).join("<br><br>")}</p>
            </div>
        </div>
    `).join('');
}

export async function getAndShowRestaurants() {
    showOrders(await fetchRestaurants());
}
