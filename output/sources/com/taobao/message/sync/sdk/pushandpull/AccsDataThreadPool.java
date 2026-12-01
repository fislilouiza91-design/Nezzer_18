package com.taobao.message.sync.sdk.pushandpull;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.core.SaturativeExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccsDataThreadPool {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static Coordinator.ExceptionListener exceptionListener;
    private static volatile ExecutorService pool;
    private static volatile ExecutorService singlePool;

    public interface ExceptionListener {
        void onException(Throwable th2);
    }

    public static void doBackGroundSerialTask(BaseMsgRunnable baseMsgRunnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1069157849")) {
            iSurgeon.surgeon$dispatch("1069157849", new Object[]{baseMsgRunnable});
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
        if (InstrumentAPI.support(iSurgeon, "-2028446331")) {
            iSurgeon.surgeon$dispatch("-2028446331", new Object[]{baseMsgRunnable});
            return;
        }
        if (pool == null) {
            synchronized (SaturativeExecutor.class) {
                try {
                    if (pool == null) {
                        pool = new SaturativeExecutor(4, 16);
                        ((ThreadPoolExecutor) pool).allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        pool.execute(baseMsgRunnable);
    }

    public static Coordinator.ExceptionListener getExceptionListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1650757466") ? (Coordinator.ExceptionListener) iSurgeon.surgeon$dispatch("1650757466", new Object[0]) : exceptionListener;
    }

    public static void setExceptionListener(Coordinator.ExceptionListener exceptionListener2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "821437606")) {
            iSurgeon.surgeon$dispatch("821437606", new Object[]{exceptionListener2});
        } else {
            exceptionListener = exceptionListener2;
        }
    }

    public static void doBackGroundTask(BaseMsgRunnable baseMsgRunnable, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1542703583")) {
            iSurgeon.surgeon$dispatch("1542703583", new Object[]{baseMsgRunnable, Long.valueOf(j12)});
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
