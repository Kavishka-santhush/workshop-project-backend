package com.omis.workshopManagementSystemOUSL.controller;


import com.omis.workshopManagementSystemOUSL.models.invoice.Invoice;
import com.omis.workshopManagementSystemOUSL.payload.request.invoice.InvoiceRequestDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.invoice.InvoiceResponseDTO;
import com.omis.workshopManagementSystemOUSL.service.invoice.impl.InvoiceServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "invoice")
@CrossOrigin
public class InvoiceController {


@Autowired
    InvoiceServiceImpl invoiceServiceImple ;

//@GetMapping("/getInvoice/{id}")
//public ResponseEntity<InvoiceResponseDTO> getInvoiceById(@PathVariable Long id){
//
//    return invoiceServiceImple.getInvoiceById(id);
//
//}

    @PostMapping("/save")
    public ResponseEntity<InvoiceResponseDTO> saveInvoice(@RequestBody InvoiceRequestDTO invoiceRequestDTO) {
        return invoiceServiceImple.saveInvoice(invoiceRequestDTO);
    }



//    @PostMapping("/save")
//    public ResponseEntity<Invoice> saveInvoiceData(@RequestBody Invoice invoice) {
//        return invoiceServiceImple.saveInvoice(invoice);
//    }





}
