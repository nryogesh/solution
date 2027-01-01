# Write your MySQL query statement below
select(
select  num from mynumbers
group by num
having COUNT(num)=1
order by num desc
LIMIT 1
)as num;