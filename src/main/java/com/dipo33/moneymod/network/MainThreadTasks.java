package com.dipo33.moneymod.network;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.relauncher.Side;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * Runs tasks on a side's main thread at its next tick. Messages arrive on the network thread, but the game may only be
 * changed on the main thread.
 */
public class MainThreadTasks {

    private static final Queue<Runnable> CLIENT_TASKS = new ConcurrentLinkedQueue<>();
    private static final Queue<Runnable> SERVER_TASKS = new ConcurrentLinkedQueue<>();

    public static void add(Side side, Runnable task) {
        (side.isClient() ? CLIENT_TASKS : SERVER_TASKS).add(task);
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START)
            runAll(CLIENT_TASKS);
    }

    @SubscribeEvent
    public void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.START)
            runAll(SERVER_TASKS);
    }

    private static void runAll(Queue<Runnable> tasks) {
        Runnable task;
        while ((task = tasks.poll()) != null) {
            task.run();
        }
    }
}
