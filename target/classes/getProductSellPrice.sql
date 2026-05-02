CREATE PROCEDURE getProductSellPrice(IN p_id BIGINT)
BEGIN
    SELECT * FROM Price WHERE product_id = p_id AND price_type = 'SALE';
END //

CALL getProductSellPrice(2) //
