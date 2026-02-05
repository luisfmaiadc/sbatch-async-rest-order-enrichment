SELECT *
FROM TbOrder tbo
WHERE tbo.approved IS NULL
ORDER BY tbo.orderId
LIMIT :limit;