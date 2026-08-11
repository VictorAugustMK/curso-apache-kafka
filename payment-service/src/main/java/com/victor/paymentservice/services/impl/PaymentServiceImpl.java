package com.victor.paymentservice.services.impl;

import com.victor.paymentservice.model.Payment;
import com.victor.paymentservice.services.PaymenteService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class PaymentServiceImpl  implements PaymenteService {

    @Override
    public void sendPayment(final Payment payment) {
        log.info("PAYMENT_SERVICE_IMPL ::: Pagamento recebido {} ", payment);
    }
}
