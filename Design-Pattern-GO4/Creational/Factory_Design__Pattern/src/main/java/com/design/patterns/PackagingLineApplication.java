package com.design.patterns;

import com.design.patterns.factory.AbstractContainerPacker;
import com.design.patterns.factory.creators.CartonPacker;
import com.design.patterns.factory.creators.EnvelopePacker;
import com.design.patterns.factory.creators.MailingTubePacker;
import java.util.List;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PackagingLineApplication {

  public static void main(String[] args) {
    SpringApplication.run(PackagingLineApplication.class, args);

    List<AbstractContainerPacker> packers =
        List.of(new CartonPacker(), new MailingTubePacker(), new EnvelopePacker());
    packers.forEach(AbstractContainerPacker::dispatch);
  }
}
