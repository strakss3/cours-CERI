/* Identifier le produit problématique
 * SELECT product_id, product_name, COUNT(*)
 * FROM customer_complaints
 * JOIN products USING(product_id)
 * GROUP BY product_id, product_name
 * ORDER BY COUNT(*) DESC
 */

/* Lister les lots de production suspects
 * SELECT *
 * FROM production_batches
 * WHERE product_id = 8
 */

/* Identifier le fournisseur impliqué
 * SELECT supplier_id, supplier_name, COUNT(*)
 * FROM production_batches
 * JOIN suppliers USING(supplier_id)
 * WHERE product_id = 8
 * GROUP BY supplier_id, supplier_name
 * ORDER BY COUNT(*) DESC
 */

/* Analyser les tests qualité de ces lots
 * SELECT *
 * FROM quality_tests
 * WHERE batch_id IN(
 *     SELECT batch_id
 *     FROM production_batches
 *     WHERE product_id = 8
 * )
 */

/* Identifier les responsables qualité
 * SELECT tester_id, employees.first_name, employees.last_name, COUNT(*)
 * FROM quality_tests
 * JOIN employees ON quality_tests.tester_id = employees.employee_id
 * WHERE batch_id IN(
 *     SELECT batch_id
 *     FROM production_batches
 *     WHERE product_id = 8
 * )
 * GROUP BY tester_id, employees.first_name, employees.last_name
 * ORDER BY COUNT(*) DESC
 */

/* Rechercher les modifications suspectes
 * SELECT *
 * FROM quality_tests
 * WHERE batch_id IN(
 *     SELECT batch_id
 *     FROM production_batches
 *     WHERE product_id = 8
 * ) AND modified_by IS NOT NULL
 * ORDER BY tester_id, notes
 */

/* Analyser les communications internes
 * SELECT sender_id, recipient_id, subject, category, body
 * FROM emails
 * WHERE sender_id IN(6,7,8) OR recipient_id IN(6,7,8)
 * ORDER by sender_id, recipient_id
 */

/* Tracer les flux financiers
 * SELECT *
 * FROM financial_transactions
 * WHERE (from_account ILIKE 'asiamanuf%' 
 * OR to_account ILIKE 'asiamanuf%'
 * OR to_account = 'Supplier-009')
 * AND authorized_by IS NULL
 */

/* Établir la chronologie des événements */

/* Identifier les complices potentiels
 * complices : 6 7 8
 */

/* Rassembler les preuves finales */