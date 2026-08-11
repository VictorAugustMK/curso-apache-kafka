package com.victor.paymentservice.resource.impl;

import com.victor.paymentservice.model.Payment;
import com.victor.paymentservice.resource.PaymentResource;
import com.victor.paymentservice.services.PaymenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/payments")
public class PaymentResourceImpl  implements PaymentResource {

    private final PaymenteService paymenteService;

    @Override
    public ResponseEntity<Payment> payment(final Payment payment) {
        paymenteService.sendPayment(payment);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
