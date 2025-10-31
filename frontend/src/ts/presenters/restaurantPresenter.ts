import type {Restaurant} from "../domain/Restaurant.ts";
import "../../css/restaurant.css"

export const SERVER_URL = "http://localhost:8085";
const RESTAURANTS_URL = `${SERVER_URL}/api/restaurants`;
const restaurantsTable = document.querySelector<HTMLDivElement>('#restaurants')!;

export async function fetchRestaurants(): Promise<Restaurant[]> {
    const response = await (fetch(RESTAURANTS_URL));
    if (response.ok) {
        return response.json();
    }
    return Promise.resolve([]);
}

function showRestaurants(restaurants: Restaurant[]) {
    const now = new Date();
    const currentDay = now.toLocaleString('be-BE', {weekday: 'long'}).toUpperCase(); // example "MONDAY"
    const currentTime = now.toTimeString().slice(0, 5); // example "14:30"

    restaurantsTable.innerHTML = restaurants.map(restaurant => {
        const todayHours = restaurant.openingHours.find(h => h.day === currentDay);

        let isOpenText = "Closed";
        if (todayHours) {
            if (currentTime >= todayHours.open.slice(0, 5) && currentTime <= todayHours.close.slice(0, 5)) {
                isOpenText = "Open now";
            }
        }

        return `
                <div class="restaurant-card" data-id="${restaurant.id}">
                    <div>
                        <h4 class="restaurant-name" >${restaurant.name}</h4>
                        <div class="isOpen ${isOpenText === 'Open now' ? 'open' : 'closed'}">${isOpenText}</div>
                        <hr>
                        <p class="restaurant-hours">
                            ${restaurant.openingHours
                .map(h => `${h.day}: <br> ${h.open.slice(0, 5)} - ${h.close.slice(0, 5)}`)
                .join("<br><br>")}
                        </p>
                    </div>
                </div>
        `;
    }).join('');

    // ✅ add click event listeners to navigate to dishes page
    document.querySelectorAll<HTMLDivElement>('.restaurant-card').forEach(card => {
        card.addEventListener('click', () => {
            const restaurantId = card.getAttribute('data-id')!;
            window.location.href = `src/pages/dishes.html?restaurantId=${restaurantId}`;
        });
    });
}

export async function getAndShowRestaurants() {
    showRestaurants(await fetchRestaurants());
}
