DROP TABLE IF EXISTS transactions;
CREATE TABLE transactions (order_id integer PRIMARY KEY, customer_id integer NOT NULL, product_name text NOT NULL, purchase_date date NOT NULL, purchase_amount numeric(10,2) NOT NULL, order_status text NOT NULL);
INSERT INTO transactions VALUES
  (1001, 1, 'Canvas backpack', '2026-10-02', 34.99, 'Delivered'),
  (1002, 1, 'Desk lamp', '2026-10-08', 22.50, 'Delivered'),
  (1003, 1, 'Running shoes', '2026-10-15', 59.00, 'Delivered'),
  (1004, 1, 'Travel mug', '2026-11-01', 12.95, 'Delivered'),
  (1005, 2, 'Wireless mouse', '2026-10-05', 18.99, 'Delivered'),
  (1006, 2, 'Notebook set', '2026-10-20', 9.50, 'Delivered'),
  (1007, 3, 'Winter scarf', '2026-11-03', 16.00, 'Delivered'),
  (1008, 3, 'USB desk fan', '2026-11-08', 14.75, 'Delivered');
