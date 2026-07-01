package com.kursovaya;

import com.kursovaya.concurrent.factory.CustomThreadFactory;
import com.kursovaya.service.concurrent.MyCustomThreadPool;
import com.kursovaya.wrapper.TaskWrapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandles;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class App 
{
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
    public static void main( String[] args ) throws ExecutionException, InterruptedException {
        AtomicInteger count = new AtomicInteger(0);

        MyCustomThreadPool mcts = new MyCustomThreadPool(2, 4, 5, TimeUnit.SECONDS, 5, 2, MyCustomThreadPool.RejectPolicy.DISCARDPOLICY);
        for (int i = 0; i < 10; i++) {
            TaskWrapper tw = new TaskWrapper(()-> System.out.println("Мяу"), i, "Крутое описание");
            mcts.execute(tw);
            Thread.sleep(500);
        }
        for (int i = 0; i < 1000; i++) {
            TaskWrapper tw = new TaskWrapper(()-> System.out.println("Мяу"), i, "Крутое описание для проверки политики отказа");
            mcts.execute(tw);
        }
        Thread.sleep(10000);
        mcts.shutdown();

    }
}
