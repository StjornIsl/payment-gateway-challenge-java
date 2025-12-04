package com.checkout.payment.gateway.service;

import com.checkout.payment.gateway.enums.PaymentStatus;
import com.checkout.payment.gateway.exception.EventProcessingException;
import com.checkout.payment.gateway.model.GetPaymentResponse;
import com.checkout.payment.gateway.model.PostPaymentRequest;
import com.checkout.payment.gateway.model.PostPaymentResponse;
import com.checkout.payment.gateway.repository.PaymentsRepository;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PaymentGatewayService {

  private static final Logger LOG = LoggerFactory.getLogger(PaymentGatewayService.class);
  private final RestTemplate restTemplate = new RestTemplate();
  private final PaymentsRepository paymentsRepository;

  public PaymentGatewayService(PaymentsRepository paymentsRepository) {
    this.paymentsRepository = paymentsRepository;
  }

  public GetPaymentResponse getPaymentById(UUID id) {
    LOG.debug("Requesting access to to payment with ID {}", id);
    PostPaymentResponse postPaymentResponse = paymentsRepository.get(id).orElseThrow(() -> new EventProcessingException("Invalid ID"));
    return mapToGetPaymentResponse(postPaymentResponse);
  }

  public PostPaymentResponse processPayment(PostPaymentRequest paymentRequest) {
    UUID paymentId = UUID.randomUUID();
    PostPaymentResponse postPaymentResponse = sendPostPaymentRequestToBankSimulator(paymentRequest, paymentId);
    paymentsRepository.add(postPaymentResponse);
    return postPaymentResponse;
  }

  private PostPaymentResponse sendPostPaymentRequestToBankSimulator(PostPaymentRequest request, UUID paymentId) {
    String url = "http://localhost:8080/payments";
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    HttpEntity<PostPaymentRequest> entity = new HttpEntity<>(request, headers);

    ResponseEntity<JsonNode> response = restTemplate.exchange(url, HttpMethod.POST, entity, JsonNode.class);

    PostPaymentResponse postPaymentResponse = new PostPaymentResponse();
    postPaymentResponse.setId(paymentId);
    String cardNumber = request.getCardNumber();
    String maskedCardNumber = "*".repeat(cardNumber.length() - 4) + cardNumber.substring(cardNumber.length() - 4);
    postPaymentResponse.setCardNumberLastFour(maskedCardNumber);
    postPaymentResponse.setExpiryMonth(request.getExpiryMonth());
    postPaymentResponse.setExpiryYear(request.getExpiryYear());
    postPaymentResponse.setCurrency(request.getCurrency());
    postPaymentResponse.setAmount(request.getAmount());

    if (response.getStatusCode() == HttpStatus.OK) {
      JsonNode body = response.getBody();
      if (body != null && body.has("authorized")) {
        boolean authorized = body.get("authorized").asBoolean();
        postPaymentResponse.setStatus(authorized ? PaymentStatus.AUTHORIZED : PaymentStatus.DECLINED);
      }
    }
    return postPaymentResponse;
  }

  private GetPaymentResponse mapToGetPaymentResponse(PostPaymentResponse postPaymentResponse) {
    GetPaymentResponse getPaymentResponse = new GetPaymentResponse();
    getPaymentResponse.setId(postPaymentResponse.getId());
    getPaymentResponse.setStatus(postPaymentResponse.getStatus());
    getPaymentResponse.setCardNumberLastFour(postPaymentResponse.getCardNumberLastFour());
    getPaymentResponse.setExpiryMonth(postPaymentResponse.getExpiryMonth());
    getPaymentResponse.setExpiryYear(postPaymentResponse.getExpiryYear());
    getPaymentResponse.setCurrency(postPaymentResponse.getCurrency());
    getPaymentResponse.setAmount(postPaymentResponse.getAmount());
    return getPaymentResponse;
  }
}
