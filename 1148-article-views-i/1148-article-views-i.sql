# Write your MySQL query statement below
SELECT DISTINCT  viewer_id as id FROM Views
where viewer_id = author_id
ORDER BY id;