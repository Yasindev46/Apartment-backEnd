package com.star_apartment.star_apartment.Controller;


//package com.star_apartment.star_apartment.controller;

import com.star_apartment.star_apartment.dto.PaymentRequest;
import com.star_apartment.star_apartment.Entity.Payment;
import com.star_apartment.star_apartment.Service.PaymentService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

        import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // Save payment
    @PostMapping
    public Payment savePayment(
            @Valid @RequestBody PaymentRequest request) {

        return paymentService.savePayment(request);
    }

    // Get all payments
    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    // Get payment by ID
    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable String id) {
        return paymentService.getPaymentById(id);
    }

    // Get payments by flat number
    @GetMapping("/flat/{flatNumber}")
    public List<Payment> getPaymentsByFlat(
            @PathVariable String flatNumber) {

        return paymentService.getPaymentsByFlat(flatNumber);
    }

    @PutMapping("/flat/{invoiceNo}")
    public void updatePayment(@PathVariable String invoiceNo,@RequestBody Payment request){
         paymentService.updatePaymentByInvoiceNo(invoiceNo,request);
    }
}
