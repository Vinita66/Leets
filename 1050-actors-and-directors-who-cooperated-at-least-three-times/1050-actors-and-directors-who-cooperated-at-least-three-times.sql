# Write your MySQL query statement below
SELECT ACTOR_ID, DIRECTOR_ID
FROM ACTORDIRECTOR
group by actor_id, director_id
having count(*) >= 3
order by actor_id, director_id

