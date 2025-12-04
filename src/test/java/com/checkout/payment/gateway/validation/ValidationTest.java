package com.checkout.payment.gateway.validation;

import com.checkout.payment.gateway.model.PostPaymentRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class ValidationTest {

  private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
  private final ValidationUtils validationUtils = new ValidationUtils();

  @Test
  void whenCardNumberIsTooShort_thenValidationErrorReturned() {
    PostPaymentRequest payment = validationUtils.validPaymentRequest();
    payment.setCardNumber("2222405343248");

    Set<ConstraintViolation<PostPaymentRequest>> violations = validator.validate(payment);
    assertFalse(violations.isEmpty());
  }

  @Test
  void whenCardNumberIsTooLong_thenValidationErrorReturned() {
    PostPaymentRequest payment = validationUtils.validPaymentRequest();
    payment.setCardNumber("22224053432488771233");

    Set<ConstraintViolation<PostPaymentRequest>> violations = validator.validate(payment);
    assertFalse(violations.isEmpty());
  }

  @Test
  void whenCardNumberHasLetter_thenValidationErrorReturned() {
    PostPaymentRequest payment = validationUtils.validPaymentRequest();
    payment.setCardNumber("22e22405343248877");

    Set<ConstraintViolation<PostPaymentRequest>> violations = validator.validate(payment);
    assertFalse(violations.isEmpty());
  }

  @Test
  void whenExpiryMonthIsZero_thenValidationErrorReturned() {
    PostPaymentRequest payment = validationUtils.validPaymentRequest();
    payment.setExpiryMonth(0);

    Set<ConstraintViolation<PostPaymentRequest>> violations = validator.validate(payment);
    assertFalse(violations.isEmpty());
  }

  @Test
  void whenExpiryMonthIs13_thenValidationErrorReturned() {
    PostPaymentRequest payment = validationUtils.validPaymentRequest();
    payment.setExpiryMonth(13);

    Set<ConstraintViolation<PostPaymentRequest>> violations = validator.validate(payment);
    assertFalse(violations.isEmpty());
  }

  @Test
  void whenExpiryDateIsOld_thenValidationErrorReturned() {
    PostPaymentRequest payment = validationUtils.validPaymentRequest();
    payment.setExpiryMonth(11);
    payment.setExpiryYear(2025);

    Set<ConstraintViolation<PostPaymentRequest>> violations = validator.validate(payment);
    assertFalse(violations.isEmpty());
  }

  @Test
  void whenCurrencyHasTwoCharacters_thenValidationErrorReturned() {
    PostPaymentRequest payment = validationUtils.validPaymentRequest();
    payment.setCurrency("GB");

    Set<ConstraintViolation<PostPaymentRequest>> violations = validator.validate(payment);
    assertFalse(violations.isEmpty());
  }

  @Test
  void whenCurrencyHasFourCharacters_thenValidationErrorReturned() {
    PostPaymentRequest payment = validationUtils.validPaymentRequest();
    payment.setCurrency("GBPN");

    Set<ConstraintViolation<PostPaymentRequest>> violations = validator.validate(payment);
    assertFalse(violations.isEmpty());
  }

  @Test
  void whenCurrencyHasNotAllowedCurrencyCode_thenValidationErrorReturned() {
    PostPaymentRequest payment = validationUtils.validPaymentRequest();
    payment.setCurrency("JPY");

    Set<ConstraintViolation<PostPaymentRequest>> violations = validator.validate(payment);
    assertFalse(violations.isEmpty());
  }

  @Test
  void whenAmountIsZero_thenValidationErrorReturned() {
    PostPaymentRequest payment = validationUtils.validPaymentRequest();
    payment.setAmount(0);

    Set<ConstraintViolation<PostPaymentRequest>> violations = validator.validate(payment);
    assertFalse(violations.isEmpty());
  }

  @Test
  void whenCVVIsNotNumeric_thenValidationErrorReturned() {
    PostPaymentRequest payment = validationUtils.validPaymentRequest();
    payment.setCvv("123a");

    Set<ConstraintViolation<PostPaymentRequest>> violations = validator.validate(payment);
    assertFalse(violations.isEmpty());
  }

  @Test
  void whenCVVHasTwoCharacters_thenValidationErrorReturned() {
    PostPaymentRequest payment = validationUtils.validPaymentRequest();
    payment.setCvv("12");

    Set<ConstraintViolation<PostPaymentRequest>> violations = validator.validate(payment);
    assertFalse(violations.isEmpty());
  }

  @Test
  void whenCVVHasFiveCharacters_thenValidationErrorReturned() {
    PostPaymentRequest payment = validationUtils.validPaymentRequest();
    payment.setCvv("12345");

    Set<ConstraintViolation<PostPaymentRequest>> violations = validator.validate(payment);
    assertFalse(violations.isEmpty());
  }

}
