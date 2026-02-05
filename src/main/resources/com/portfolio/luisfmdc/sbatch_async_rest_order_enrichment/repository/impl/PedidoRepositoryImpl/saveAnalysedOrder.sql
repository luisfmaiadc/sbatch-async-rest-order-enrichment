UPDATE TbOrder
SET riskScore = :pontuacaoRisco,
    approved = :aprovado
WHERE orderId = :idPedido