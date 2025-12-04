package com.checkout.payment.gateway.validation;

import com.checkout.payment.gateway.model.PostPaymentRequest;

public class ValidationUtils {

  public PostPaymentRequest validPaymentRequest() {
    PostPaymentRequest payment = new PostPaymentRequest();
    payment.setCardNumber("2222405343248877");
    payment.setExpiryMonth(12);
    payment.setExpiryYear(2025);
    payment.setCurrency("GBP");
    payment.setAmount(100);
    payment.setCvv("123");
    return payment;
  }
}
