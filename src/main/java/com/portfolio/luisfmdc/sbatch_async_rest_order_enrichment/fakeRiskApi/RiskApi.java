package com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.fakeRiskApi;

import com.portfolio.luisfmdc.sbatch_async_rest_order_enrichment.domain.RiscoResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class RiskApi {

    @GetMapping("/risk-analysis/{customerId}")
    public RiscoResponse analisarRisco(@PathVariable Integer customerId) throws InterruptedException {
        Thread.sleep(25);
        double pontuacao = new Random().nextDouble(10);
        return new RiscoResponse(pontuacao, pontuacao < 5.0);
    }
}