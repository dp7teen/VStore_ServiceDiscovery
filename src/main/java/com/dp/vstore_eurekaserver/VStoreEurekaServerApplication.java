package com.dp.vstore_eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class VStoreEurekaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(VStoreEurekaServerApplication.class, args);
    }

}
