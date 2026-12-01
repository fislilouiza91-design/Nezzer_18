package com.taobao.message.kit.core;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Coordinator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static ExceptionListener exceptionListener;
    private static volatile ExecutorService pool;
    private static volatile ExecutorService singlePool;

    public interface ExceptionListener {
        void onException(Throwable th2);
    }

    public static void doBackGroundSerialTask(BaseMsgRunnable baseMsgRunnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2004769073")) {
            iSurgeon.surgeon$dispatch("2004769073", new Object[]{baseMsgRunnable});
            return;
        }
        if (singlePool == null) {
            synchronized (SaturativeExecutor.class) {
                try {
                    if (singlePool == null) {
                        singlePool = new SaturativeExecutor(1, 1);
                        ((ThreadPoolExecutor) singlePool).allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        singlePool.execute(baseMsgRunnable);
    }

    public static void doBackGroundTask(BaseMsgRunnable baseMsgRunnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848426275")) {
            iSurgeon.surgeon$dispatch("-848426275", new Object[]{baseMsgRunnable});
            return;
        }
        if (pool == null) {
            synchronized (SaturativeExecutor.class) {
                try {
                    if (pool == null) {
                        pool = new SaturativeExecutor(4, 8);
                        ((ThreadPoolExecutor) pool).allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        pool.execute(baseMsgRunnable);
    }

    public static ExceptionListener getExceptionListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "413416706") ? (ExceptionListener) iSurgeon.surgeon$dispatch("413416706", new Object[0]) : exceptionListener;
    }

    public static void setExceptionListener(ExceptionListener exceptionListener2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1118579710")) {
            iSurgeon.surgeon$dispatch("1118579710", new Object[]{exceptionListener2});
        } else {
            exceptionListener = exceptionListener2;
        }
    }

    public static void doBackGroundTask(BaseMsgRunnable baseMsgRunnable, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-531380345")) {
            iSurgeon.surgeon$dispatch("-531380345", new Object[]{baseMsgRunnable, Long.valueOf(j12)});
            return;
        }
        if (pool == null) {
            synchronized (SaturativeExecutor.class) {
                try {
                    if (pool == null) {
                        pool = new SaturativeExecutor(4, 8);
                        ((ThreadPoolExecutor) pool).allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        pool.execute(baseMsgRunnable);
    }
}
