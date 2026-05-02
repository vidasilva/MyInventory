CREATE PROCEDURE getProductsBySupplier(IN supp_id BIGINT)
BEGIN
    SELECT * FROM Products WHERE supplier_id = supp_id;
END //

CALL getProductsBySupplier(2) //
