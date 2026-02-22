package com.algaworks.algashop.billingscheduler;

import org.springframework.boot.SpringApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
public class BillingSchedulerApplication {
    public static void main(String[] args) {
        SpringApplication.run(BillingSchedulerApplication.class, args);
    }
}
