select * from customers where customer_id  in(
select customer_id from orders group by customer_id 
HAVING STRING_AGG(product_name, ',') NOT LIKE '%C%'
   AND STRING_AGG(product_name, ',') LIKE '%A%'
   AND STRING_AGG(product_name, ',') LIKE '%B%') order by customer_name;