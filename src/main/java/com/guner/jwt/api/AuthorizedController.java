package com.guner.jwt.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * Redirect URL olarak kullanılıyor.
 */
@RestController
@RequestMapping(value = "/authorized")
public class AuthorizedController {

    private static final Logger logger = LoggerFactory.getLogger(AuthorizedController.class);


    @GetMapping
    public String authorized(@RequestParam String code) {
        logger.info("Authorized, code : {}", code );
        return code;
    }

}