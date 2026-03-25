package com.guts.controller;

import com.guts.dto.CustomerDetailsDTO;
import com.guts.service.ICustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "Rest APIs for Customer in Guts Bank",
        description = "This is a REST API for Customer Details in Guts Bank"
)
@RestController
@RequestMapping("/api")
@Validated
public class CustomerController {

    private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);

    @Autowired
    private ICustomerService iCustomerService;

    @GetMapping("/fetchCustomerDetails")
    @Operation(
            summary = "Fetch Customer Details",
            description = "This API is used to fetch Customer Details in GUTS Bank"
    )
    @ApiResponse(
            responseCode = "200"
    )
    public ResponseEntity<CustomerDetailsDTO> getCustomerDetails(@RequestHeader("gutsbank-correlation-id") String correlationId,  @RequestParam
                                                                 @Pattern(regexp = "^\\d{10}$", message = "Mobile number should be 10 digits")
                                                                 String mobileNumber) {
//        logger.debug("gutsbank correlation id : {}", correlationId);
        logger.debug("getCustomerDetails Start");
        CustomerDetailsDTO customerDetailsDTO = iCustomerService.fetchCustomerDetails(mobileNumber, correlationId);
        logger.debug("getCustomerDetails Ended");
        return ResponseEntity.status(HttpStatus.OK).body(customerDetailsDTO);
    }

    @GetMapping("/hello")
    public String hello() {
        return "hello";
    }

}
