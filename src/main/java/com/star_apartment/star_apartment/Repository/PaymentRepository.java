package com.star_apartment.star_apartment.Repository;

import com.star_apartment.star_apartment.Entity.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository
        extends MongoRepository<Payment, String> {

    Optional<Payment> findByInvoiceNo(String invoiceNo);

    List<Payment> findByFlatNumber(String flatNumber);

    List<Payment> findByBillingMonthAndBillingYear(
            String billingMonth,
            Integer billingYear
    );

//    Payment billByInvoiceNumber(String invoiceNumber);
}
