# Write your MySQL query statement below
SELECT v.customer_id , count(*) as count_no_trans
FROM Visits v
left join Transactions t
ON v.visit_id = t.visit_id
where t.transaction_id is null
group by v.customer_id;