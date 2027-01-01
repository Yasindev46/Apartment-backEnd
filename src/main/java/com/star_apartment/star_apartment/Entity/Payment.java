package com.star_apartment.star_apartment.Entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "payments")
public class Payment {

    @Id
    private String id;

    private String invoiceNo;
    private String residentName;
    private String flatNumber;

    private LocalDate billDate;
    private String billingMonth;
    private Integer billingYear;

    private BigDecimal maintenanceAmount;
    private BigDecimal waterBill;
    private BigDecimal totalAmount;
    private String paymentStatus;
    private String paymentMethod;

    private LocalDateTime createdAt;

    // Generate getters and setters
    // using IntelliJ: Alt + Insert
}
