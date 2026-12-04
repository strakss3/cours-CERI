/* Identifier le produit problématique
    SELECT product_id, product_name, COUNT(*)
    FROM customer_complaints
    JOIN products USING(product_id)
    GROUP BY product_id, product_name
    ORDER BY COUNT(*) DESC
    */

/* Lister les lots de production suspects */
SELECT *
FROM production_batches
WHERE product_id = 8