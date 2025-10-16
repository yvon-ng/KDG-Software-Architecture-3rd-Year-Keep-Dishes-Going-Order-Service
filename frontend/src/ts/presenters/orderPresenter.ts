import type {Order} from "../domain/Order.ts";

const SERVER_URL = "http://localhost:8080";
const ORDER_URL = SERVER_URL + "/api/orders";
const ordersTable = document.querySelector<HTMLDivElement>('#orders')!;

export async function fetchOrders(): Promise<Order[]> {
    const response = await (fetch(ORDER_URL));
    if (response.ok) {
        return response.json();
    }
    return Promise.resolve([]);
}

function showOrders(orders: Order[]) {
    ordersTable.innerHTML = orders.map(order => `
        <tr>
        <td>${order.id}</td>
        <td>${order.name}</td>
        <td>${order.price}</td>
    </tr>
    
`).join();
}

export async function getAndShowOrders() {
    showOrders(await fetchOrders());
}
