package com.aurionpro.payrollsystem.dto.organizationtransaction;


import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class PaymentReqestDto {

	 private Long paymentRequestId;
	    private Double amount;
	    private String paymentFileUrl;
	    private String paymentRecipientType;
	    private String recipientAccountNumber;
	    private String recipientBankName;
	    private String recipientIfscCode;
	    private LocalDateTime scheduledTime;
	    private Boolean singlePayment;
	    private String status;
	    private String organizationName;
	    private String recipientName;
	    private LocalDateTime createdAt;
}
