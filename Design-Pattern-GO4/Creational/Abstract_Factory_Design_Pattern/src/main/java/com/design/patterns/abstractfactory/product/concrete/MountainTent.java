package com.design.patterns.abstractfactory.product.concrete;

import com.design.patterns.abstractfactory.enums.ExpeditionTerrain;
import com.design.patterns.abstractfactory.product.ITent;
import org.springframework.stereotype.Component;

@Component
public class MountainTent implements ITent {

  @Override
  public void pitch() {
    System.out.println("Pitching a mountain tent!");
  }

  @Override
  public ExpeditionTerrain getExpeditionTerrain() {
    return ExpeditionTerrain.MOUNTAIN;
  }
}
