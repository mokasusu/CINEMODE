package com.cinemode.mobile.controller;

import com.cinemode.mobile.dto.request.InvoiceRequest;
import com.cinemode.mobile.dto.response.InvoiceResponse;
import com.cinemode.mobile.service.InvoiceService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/invoices")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class InvoiceController {

    InvoiceService invoiceService;

    @GetMapping("/history/{maUser}")
    public ResponseEntity<List<InvoiceResponse>> getHistory(@PathVariable String maUser) {
        return ResponseEntity.ok(invoiceService.getHistoryByUser(maUser));
    }

    @PostMapping()
    public ResponseEntity<InvoiceResponse> create(@RequestBody InvoiceRequest req) {
        return ResponseEntity.ok(invoiceService.createInvoice(req));
    }
}
