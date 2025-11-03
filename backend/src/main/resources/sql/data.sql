/*
 Baskets
*/
INSERT INTO baskets (id, customer_id, restaurant_id)
VALUES
    ('b1111111-bbbb-0000-0000-000000000002', '11111111-1111-1111-1111-111111111111', 'a1111111-0000-0000-0000-000000000002');


/*
 Baskets Items
*/
INSERT INTO basket_items (basket_id, dish_name, quantity, price)
VALUES
    ('b1111111-bbbb-0000-0000-000000000002', 'Chicken Adobo', 2, 20.75);