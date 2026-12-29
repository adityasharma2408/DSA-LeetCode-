# Write your MySQL query statement below
DELETE P1 FROM PERSON P1 JOIN Person p2 ON P1.email=P2.email AND P1.ID>P2.ID;