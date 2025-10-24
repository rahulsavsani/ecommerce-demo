-- Test data population script for E-Commerce Order Management System
-- This script inserts sample data for testing and development
-- Author: Rahul Savsani
-- Version: 1.0

-- ======================================
-- PENDING ORDERS (To be processed)
-- ======================================

-- Order 1: Pending order with ADVANCE payment (PAID)
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1001, CURRENT_TIMESTAMP, 'PENDING', 18.00, 10.00, 218.00, 
        'REGULAR', 15.00, DATEADD('DAY', 5, CURRENT_TIMESTAMP), 'PAID', 'ADVANCE', CURRENT_TIMESTAMP);

-- Order items for Order 1
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (1, 2001, 2, 99.99, 199.98),
    (1, 2002, 1, 15.00, 15.00);

-- Order 2: Pending order with COD payment
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1002, CURRENT_TIMESTAMP, 'PENDING', 12.00, 0.00, 162.00, 
        'EXPRESS', 20.00, DATEADD('DAY', 2, CURRENT_TIMESTAMP), 'PAID', 'COD', CURRENT_TIMESTAMP);

-- Order items for Order 2
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (2, 2003, 3, 40.00, 120.00),
    (2, 2004, 1, 22.00, 22.00);

-- Order 3: Another pending order
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1003, CURRENT_TIMESTAMP, 'PENDING', 25.00, 50.00, 325.00, 
        'ONE_DAY', 30.00, DATEADD('DAY', 1, CURRENT_TIMESTAMP), 'PAID', 'ADVANCE', CURRENT_TIMESTAMP);

-- Order items for Order 3
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (3, 2005, 2, 149.99, 299.98),
    (3, 2006, 1, 45.00, 45.00);

-- ======================================
-- PROCESSING ORDERS (Being prepared)
-- ======================================

-- Order 4: Processing order
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1001, DATEADD('HOUR', -2, CURRENT_TIMESTAMP), 'PROCESSING', 15.00, 20.00, 195.00, 
        'REGULAR', 15.00, DATEADD('DAY', 5, CURRENT_TIMESTAMP), 'PAID', 'ADVANCE', DATEADD('HOUR', -2, CURRENT_TIMESTAMP));

-- Order items for Order 4
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (4, 2007, 1, 199.99, 199.99),
    (4, 2008, 1, 0.01, 0.01);

-- Order 5: Another processing order
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1004, DATEADD('HOUR', -1, CURRENT_TIMESTAMP), 'PROCESSING', 8.00, 0.00, 108.00, 
        'EXPRESS', 20.00, DATEADD('DAY', 2, CURRENT_TIMESTAMP), 'PAID', 'COD', DATEADD('HOUR', -1, CURRENT_TIMESTAMP));

-- Order items for Order 5
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (5, 2009, 4, 20.00, 80.00),
    (5, 2010, 1, 8.00, 8.00);

-- ======================================
-- SHIPPED ORDERS (On the way)
-- ======================================

-- Order 6: Shipped order
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1002, DATEADD('DAY', -2, CURRENT_TIMESTAMP), 'SHIPPED', 20.00, 30.00, 270.00, 
        'REGULAR', 15.00, DATEADD('DAY', 3, CURRENT_TIMESTAMP), 'PAID', 'ADVANCE', DATEADD('DAY', -2, CURRENT_TIMESTAMP));

-- Order items for Order 6
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (6, 2011, 1, 249.99, 249.99),
    (6, 2012, 2, 17.50, 35.00);

-- Order 7: Another shipped order
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1005, DATEADD('DAY', -1, CURRENT_TIMESTAMP), 'SHIPPED', 10.00, 0.00, 145.00, 
        'ONE_DAY', 30.00, DATEADD('DAY', 1, CURRENT_TIMESTAMP), 'PAID', 'ADVANCE', DATEADD('DAY', -1, CURRENT_TIMESTAMP));

-- Order items for Order 7
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (7, 2013, 3, 35.00, 105.00),
    (7, 2014, 1, 10.00, 10.00);

-- ======================================
-- DELIVERED ORDERS (Successfully completed)
-- ======================================

-- Order 8: Delivered order
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1001, DATEADD('DAY', -7, CURRENT_TIMESTAMP), 'DELIVERED', 30.00, 100.00, 480.00, 
        'REGULAR', 15.00, DATEADD('DAY', -2, CURRENT_TIMESTAMP), 'PAID', 'ADVANCE', DATEADD('DAY', -7, CURRENT_TIMESTAMP));

-- Order items for Order 8
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (8, 2015, 2, 249.99, 499.98),
    (8, 2016, 3, 21.67, 65.01);

-- Order 9: Another delivered order
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1003, DATEADD('DAY', -5, CURRENT_TIMESTAMP), 'DELIVERED', 12.00, 25.00, 162.00, 
        'EXPRESS', 20.00, DATEADD('DAY', -3, CURRENT_TIMESTAMP), 'PAID', 'COD', DATEADD('DAY', -5, CURRENT_TIMESTAMP));

-- Order items for Order 9
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (9, 2017, 1, 149.99, 149.99),
    (9, 2018, 1, 17.00, 17.00);

-- ======================================
-- CANCELLED ORDERS
-- ======================================

-- Order 10: Cancelled order
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1006, DATEADD('DAY', -3, CURRENT_TIMESTAMP), 'CANCELLED', 15.00, 0.00, 180.00, 
        'REGULAR', 15.00, DATEADD('DAY', 2, CURRENT_TIMESTAMP), 'FAILED', 'ADVANCE', DATEADD('DAY', -3, CURRENT_TIMESTAMP));

-- Order items for Order 10
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (10, 2019, 2, 75.00, 150.00),
    (10, 2020, 1, 15.00, 15.00);

-- Order 11: Another cancelled order
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1004, DATEADD('DAY', -1, CURRENT_TIMESTAMP), 'CANCELLED', 8.00, 10.00, 98.00, 
        'EXPRESS', 20.00, DATEADD('DAY', 1, CURRENT_TIMESTAMP), 'PAID', 'ADVANCE', DATEADD('DAY', -1, CURRENT_TIMESTAMP));

-- Order items for Order 11
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (11, 2021, 1, 79.99, 79.99),
    (11, 2022, 1, 8.00, 8.00);

-- ======================================
-- RETURNED ORDERS
-- ======================================

-- Order 12: Returned order
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1002, DATEADD('DAY', -10, CURRENT_TIMESTAMP), 'RETURNED', 18.00, 20.00, 218.00, 
        'REGULAR', 15.00, DATEADD('DAY', -5, CURRENT_TIMESTAMP), 'PAID', 'ADVANCE', DATEADD('DAY', -10, CURRENT_TIMESTAMP));

-- Order items for Order 12
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (12, 2023, 1, 199.99, 199.99),
    (12, 2024, 1, 23.00, 23.00);

-- ======================================
-- REFUNDED ORDER
-- ======================================

-- Order 13: Refunded order
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1005, DATEADD('DAY', -8, CURRENT_TIMESTAMP), 'REFUNDED', 25.00, 50.00, 325.00, 
        'ONE_DAY', 30.00, DATEADD('DAY', -7, CURRENT_TIMESTAMP), 'PAID', 'ADVANCE', DATEADD('DAY', -8, CURRENT_TIMESTAMP));

-- Order items for Order 13
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (13, 2025, 1, 299.99, 299.99),
    (13, 2026, 2, 22.50, 45.00);

-- ======================================
-- HIGH-VALUE ORDERS (For testing filters)
-- ======================================

-- Order 14: High-value order
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1007, CURRENT_TIMESTAMP, 'PENDING', 100.00, 200.00, 1200.00, 
        'ONE_DAY', 30.00, DATEADD('DAY', 1, CURRENT_TIMESTAMP), 'PAID', 'ADVANCE', CURRENT_TIMESTAMP);

-- Order items for Order 14
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (14, 2027, 2, 499.99, 999.98),
    (14, 2028, 1, 170.00, 170.00);

-- Order 15: Another high-value order
INSERT INTO orders (customer_id, order_date, order_status, tax_amount, coupon_discount, total_amount, 
                    delivery_speed, delivery_fee, estimated_delivery_date, payment_status, payment_type, created_at)
VALUES (1008, CURRENT_TIMESTAMP, 'PROCESSING', 80.00, 100.00, 1000.00, 
        'EXPRESS', 20.00, DATEADD('DAY', 2, CURRENT_TIMESTAMP), 'PAID', 'COD', CURRENT_TIMESTAMP);

-- Order items for Order 15
INSERT INTO order_items (order_id, product_id, quantity, price, subtotal)
VALUES 
    (15, 2029, 3, 333.33, 999.99),
    (15, 2030, 1, 0.01, 0.01);

-- ======================================
-- Summary of Test Data
-- ======================================
-- Total Orders: 15
-- - PENDING: 3 orders (IDs: 1, 2, 3)
-- - PROCESSING: 2 orders (IDs: 4, 5)
-- - SHIPPED: 2 orders (IDs: 6, 7)
-- - DELIVERED: 2 orders (IDs: 8, 9)
-- - CANCELLED: 2 orders (IDs: 10, 11)
-- - RETURNED: 1 order (ID: 12)
-- - REFUNDED: 1 order (ID: 13)
-- - High-value: 2 orders (IDs: 14, 15)
--
-- Customers: 8 (IDs: 1001-1008)
-- Products: 30 (IDs: 2001-2030)
-- Order Items: 30 items total
-- ======================================

