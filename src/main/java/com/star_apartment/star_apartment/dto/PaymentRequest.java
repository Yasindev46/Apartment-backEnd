package com.star_apartment.star_apartment.dto;

//public class PaymentRequest {
//}

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


public record PaymentRequest(

        @NotBlank
        String residentName,

        @NotBlank
        String flatNumber,

        @NotBlank
        String billDate,

        @NotBlank
        String billingMonth,

        @NotNull
        Integer billingYear,

        @NotNull
        @DecimalMin("0.00")
        BigDecimal maintenanceAmount,

        @NotNull
        @DecimalMin("0.00")
        BigDecimal waterBill,

        @NotBlank
        @Pattern(regexp = "Null|Online|Cash")
        String paymentMethod,

         @NotBlank
        @Pattern(regexp = "Pending|Paid")
                String paymentStatus



) {}
