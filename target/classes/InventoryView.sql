CREATE OR REPLACE VIEW InventoryView AS
SELECT
	p.id AS product_id,
    p.name AS product_name,
    p.description AS description,
    pi.price AS price,
    i.stocklevel AS stocklevel
FROM
	Products p
INNER JOIN
	Inventory i ON i.product_id = p.id
INNER JOIN
	Price pi ON pi.product_id = p.id AND pi.price_type = 'SALE';
    
    select * from Products;
