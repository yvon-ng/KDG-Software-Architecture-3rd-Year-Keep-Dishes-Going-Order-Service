import type {Dish} from "./domain/Dish.ts";

const SERVER_URL = "http://localhost:8080";
const DISHES_URL = SERVER_URL + "/api/dishes";
const dishesTable = document.querySelector<HTMLDivElement>('#dishes')!;

export async function fetchDishes(): Promise<Dish[]> {
    const response = await (fetch(DISHES_URL));
    if (response.ok) {
        return response.json();
    }
    return Promise.resolve([]);
}

function showDishes(dishes: Dish[]) {
    dishesTable.innerHTML = dishes.map(dish => `
        <tr>
        <td>${dish.id}</td>
        <td>${dish.name}</td>
        <td>${dish.price}</td>
    </tr>
    
`).join();
}

export async function getAndShowDishes() {
    showDishes(await fetchDishes());
}
