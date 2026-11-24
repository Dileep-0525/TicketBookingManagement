package com.dileep.tb.payment;

public interface PaymentServiceClient {

	PaymentResponse initiatePayment(PaymentRequest request);

	PaymentResponse getPayment(String paymentReference);

}
