package com.dipo33.moneymod.util;

import net.minecraft.world.World;

import javax.annotation.Nullable;

public class Location {

    private final int x;
    private final int y;
    private final int z;
    @Nullable
    private final World world;

    public Location(@Nullable World world, int x, int y, int z) {
        this.world = world;
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getZ() {
        return z;
    }

    @Nullable
    public World getWorld() {
        return world;
    }
}
