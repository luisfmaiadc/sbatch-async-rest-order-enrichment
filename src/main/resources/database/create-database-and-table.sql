CREATE DATABASE sbatch_orderEnrichment;
USE sbatch_orderEnrichment;

CREATE TABLE TbOrder (
    orderId INT UNSIGNED PRIMARY KEY,
    customerId INT UNSIGNED NOT NULL,
    totalValue DECIMAL(10, 2) NOT NULL,
    riskScore DECIMAL(5, 2),
    approved TINYINT
);