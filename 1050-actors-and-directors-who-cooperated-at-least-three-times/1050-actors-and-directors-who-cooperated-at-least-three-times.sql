# Write your MySQL query statement below
select actor_id,director_id from Actordirector
Group by  actor_id,director_id Having Count(*)>=3;