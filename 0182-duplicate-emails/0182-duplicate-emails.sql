# Write your MySQL query statement below
SELECT email AS EMAIL FROM person
GROUP BY email HAVING COUNT(*)>1;