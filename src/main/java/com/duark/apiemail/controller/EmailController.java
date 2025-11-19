package com.duark.apiemail.controller;

import com.duark.apiemail.controller.docs.EmailControllerDocs;
import com.duark.apiemail.data.dto.request.EmailRequestDTO;
import com.duark.apiemail.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/email")
public class EmailController implements EmailControllerDocs {

    @Autowired
    private EmailService service;

    @PostMapping
    @Override
    public ResponseEntity<String> sendEmail(
            @RequestBody EmailRequestDTO emailRequest) {
        service.sendSimpleEmail(emailRequest);
        return new ResponseEntity<>("E-mail sent with success!", HttpStatus.OK);
    }

    @PostMapping(
            value = "/withAttachment",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    @Override
    public ResponseEntity<String> sendEmailWithAttachment(
            @RequestPart("emailRequest") String emailRequest,
            @RequestPart("attachment") MultipartFile attachment
    ) {
        service.sendEmailWithAttachment(emailRequest, attachment);
        return new ResponseEntity<>("E-mail with attachment sent successfully!", HttpStatus.OK);
    }

}
