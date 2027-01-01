package com.star_apartment.star_apartment.Service;

//public class PaymentService {
//}

//package com.starapartment.service;

import com.star_apartment.star_apartment.dto.PaymentRequest;
import com.star_apartment.star_apartment.Entity.Payment;
import com.star_apartment.star_apartment.Repository.PaymentRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public Payment savePayment(PaymentRequest request) {

        Payment payment = new Payment();

        payment.setInvoiceNo("INV-"+UUID.randomUUID().toString().substring(0,8).toUpperCase());
        payment.setResidentName(request.residentName());
        payment.setFlatNumber(request.flatNumber());
        payment.setBillDate(LocalDate.parse(request.billDate()));
        payment.setBillingMonth(request.billingMonth());
        payment.setBillingYear(request.billingYear());
        payment.setMaintenanceAmount(request.maintenanceAmount());
        payment.setWaterBill(request.waterBill());
        BigDecimal total = request.maintenanceAmount().add(request.waterBill());
        payment.setTotalAmount(total);
        payment.setPaymentStatus(request.paymentStatus());
        payment.setPaymentMethod(request.paymentMethod());
        payment.setCreatedAt(LocalDateTime.now());
        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(String id) {
        return paymentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found"));
    }

    public List<Payment> getPaymentsByFlat(String flatNumber) {
        return paymentRepository.findByFlatNumber(flatNumber);
    }

    public void updatePaymentByInvoiceNo(String invoiceNo,Payment request) {
        Payment oldBill= paymentRepository.findByInvoiceNo(invoiceNo).orElseThrow(()->new RuntimeException("not found"));
        if (oldBill!=null){
            oldBill.setPaymentStatus(request.getPaymentStatus());
            oldBill.setPaymentMethod(request.getPaymentMethod());

        }
         paymentRepository.save(oldBill);
    }
}
