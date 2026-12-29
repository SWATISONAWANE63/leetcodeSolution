# Write your MySQL query statement below
-- select email from Person as Email whereho
SELECT email
FROM Person
GROUP BY email
HAVING COUNT(*) > 1;