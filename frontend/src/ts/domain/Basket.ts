export interface BasketItem {
    dishName: string;
    quantity: number;
    oldPrice: number;
    currentPrice: number;
}

export type Basket = {
    basketItems: BasketItem[]
}