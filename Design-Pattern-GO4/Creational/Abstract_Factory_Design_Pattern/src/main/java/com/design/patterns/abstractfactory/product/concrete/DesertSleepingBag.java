package com.design.patterns.abstractfactory.product.concrete;

import com.design.patterns.abstractfactory.enums.ExpeditionTerrain;
import com.design.patterns.abstractfactory.product.ISleepingBag;
import org.springframework.stereotype.Component;

@Component
public class DesertSleepingBag implements ISleepingBag {

  @Override
  public void unroll() {
    System.out.println("Unrolling a desert sleeping bag!");
  }

  @Override
  public ExpeditionTerrain getExpeditionTerrain() {
    return ExpeditionTerrain.DESERT;
  }
}
