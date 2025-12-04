package com.checkout.payment.gateway.model;

import com.checkout.payment.gateway.validation.ExpiryDateValid;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

@ExpiryDateValid
public class PostPaymentRequest implements Serializable {

  @NotBlank
  @Pattern(regexp = "\\d{14,19}")
  @JsonProperty("card_number")
  private String cardNumber;

  @Min(1) @Max(12)
  @JsonProperty("expiry_month")
  private int expiryMonth;

  @JsonProperty("expiry_year")
  private int expiryYear;

  @Pattern(regexp = "USD|EUR|GBP")
  @NotBlank
  @Size(min = 3, max = 3)
  private String currency;

  @Min(1)
  private int amount;

  @NotBlank
  @Pattern(regexp = "\\d{3,4}")
  private String cvv;

  public String getCardNumber() {
    return cardNumber;
  }

  public void setCardNumber(String cardNumber) {
    this.cardNumber = cardNumber;
  }

  public int getExpiryMonth() {
    return expiryMonth;
  }

  public void setExpiryMonth(int expiryMonth) {
    this.expiryMonth = expiryMonth;
  }

  public int getExpiryYear() {
    return expiryYear;
  }

  public void setExpiryYear(int expiryYear) {
    this.expiryYear = expiryYear;
  }

  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String currency) {
    this.currency = currency;
  }

  public int getAmount() {
    return amount;
  }

  public void setAmount(int amount) {
    this.amount = amount;
  }

  public String getCvv() {
    return cvv;
  }

  public void setCvv(String cvv) {
    this.cvv = cvv;
  }

  @JsonProperty("expiry_date")
  public String getExpiryDate() {
    return String.format("%d/%d", expiryMonth, expiryYear);
  }

  @JsonProperty("expiry_date")
  public void setExpiryDate(String expiryDate) {
    if (expiryDate != null && expiryDate.matches("\\d{2}/\\d{4}")) {
      String[] parts = expiryDate.split("/");
      this.expiryMonth = Integer.parseInt(parts[0]);
      this.expiryYear = Integer.parseInt(parts[1]);
    }
  }

  @Override
  public String toString() {
    return "PostPaymentRequest{" +
        "cardNumber=" + cardNumber +
        ", expiryMonth=" + expiryMonth +
        ", expiryYear=" + expiryYear +
        ", currency='" + currency + '\'' +
        ", amount=" + amount +
        ", cvv=" + cvv +
        '}';
  }
}
