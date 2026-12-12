INSERT INTO restaurants (id,name,location,status) VALUES
 (1,'Burger Yard','Stall 1','OPEN'), (2,'Rice Route','Stall 2','OPEN'), (3,'Slice House','Stall 3','CLOSED');
INSERT INTO food_items (restaurant_id,name,price,vegetarian,available) VALUES
 (1,'Classic beef burger',220,FALSE,TRUE), (1,'Veggie burger',180,TRUE,TRUE),
 (2,'Chicken fried rice',250,FALSE,TRUE), (2,'Vegetable khichuri',160,TRUE,TRUE),
 (3,'Margherita pizza',450,TRUE,TRUE);
