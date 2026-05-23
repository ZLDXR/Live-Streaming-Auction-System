package com.auction.livestream;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.auction.livestream.mapper")
public class LiveStreamingAuctionApplication {
    public static void main(String[] args) {
        SpringApplication.run(LiveStreamingAuctionApplication.class, args);
    }
}
