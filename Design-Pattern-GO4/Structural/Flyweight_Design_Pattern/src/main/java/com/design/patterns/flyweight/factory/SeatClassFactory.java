package com.design.patterns.flyweight.factory;

import com.design.patterns.flyweight.contract.ISeatClass;
import com.design.patterns.flyweight.contract.concrete.BusinessSeatClass;
import com.design.patterns.flyweight.contract.concrete.EconomySeatClass;
import com.design.patterns.flyweight.contract.enums.SeatClassType;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public class SeatClassFactory {

  private static final Map<SeatClassType, Supplier<ISeatClass>> CREATORS = creators();
  private final Map<SeatClassType, ISeatClass> pool = new EnumMap<>(SeatClassType.class);

  public ISeatClass getSeatClass(SeatClassType type) {
    return pool.computeIfAbsent(type, SeatClassFactory::create);
  }

  private static ISeatClass create(SeatClassType type) {
    System.out.println("(pool miss) creating flyweight for " + type);
    return Optional.ofNullable(CREATORS.get(type))
        .orElseThrow(
            () -> new IllegalArgumentException("No flyweight registered for " + type))
        .get();
  }

  private static Map<SeatClassType, Supplier<ISeatClass>> creators() {
    Map<SeatClassType, Supplier<ISeatClass>> creators = new EnumMap<>(SeatClassType.class);
    creators.put(SeatClassType.ECONOMY, EconomySeatClass::new);
    creators.put(SeatClassType.BUSINESS, BusinessSeatClass::new);
    return creators;
  }

  public int poolSize() {
    return pool.size();
  }
}
