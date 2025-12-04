package com.checkout.payment.gateway.validation;

import com.checkout.payment.gateway.model.PostPaymentRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.time.YearMonth;

public class ExpiryDateValidator implements ConstraintValidator<ExpiryDateValid, PostPaymentRequest> {
  @Override
  public boolean isValid(PostPaymentRequest value, ConstraintValidatorContext context) {
    if (value == null) return false;
    int month = value.getExpiryMonth();
    int year = value.getExpiryYear();
    try {
      YearMonth expiry = YearMonth.of(year, month);
      return !expiry.isBefore(YearMonth.now());
    } catch (Exception e) {
      return false;
    }
  }
}
