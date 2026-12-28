package com.dipo33.moneymod.util;

/**
 * An operation on three arguments. Java has none built in, and the Log4j of this Minecraft version doesn't either.
 */
@FunctionalInterface
public interface TriConsumer<A, B, C> {

    void accept(A first, B second, C third);
}
