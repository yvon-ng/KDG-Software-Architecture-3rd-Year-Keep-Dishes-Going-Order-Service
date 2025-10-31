export interface BasketItem {
    dishName: string;
    quantity: number;
    price: number;
}

export type Basket = {
    dishes: BasketItem[]
}