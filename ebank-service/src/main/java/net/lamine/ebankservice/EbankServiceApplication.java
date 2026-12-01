package net.lamine.ebankservice;

import net.lamine.ebankservice.entites.BankAccount;
import net.lamine.ebankservice.service.EbankService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients
public class EbankServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EbankServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(EbankService ebankService){
        return args -> {
            for (int i= 1;i<=3;i++){
                for (int j=1;j<=4 ; j++ ){
                    ebankService.save(BankAccount.builder()
                                    .type(Math.random() > 0.5? "CURRENT-ACCOUNT" : "SAVING-ACCOUNT")
                                    .balence(1000 + Math.random()*6000)
                                    .customerId(i)
                            .build());
                }
            }
        };
    }

}
