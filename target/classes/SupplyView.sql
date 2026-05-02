CREATE OR REPLACE VIEW BuyPriceView AS
SELECT
	p.id AS id,
    p.name AS name,
    p.description AS description,
    pr.price AS price
FROM
	Products p
INNER JOIN
	Price pr ON p.id = pr.product_id AND pr.price_type = 'SUPPLY';
    
    select * from BuyPriceView;
