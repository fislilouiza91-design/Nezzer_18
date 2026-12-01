package com.ahe.jscore.sdk.pool;

import android.os.Handler;
import androidx.annotation.MainThread;
import androidx.appcompat.view.menu.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEWorkThreadManager implements AHEThreadPool {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int MAX_THREAD_COUNT = 6;
    private static final String THREAD_NAME = "AHEWorkThread_";
    private final int[] threadPayload;
    private final AHEHandlerThread[] threads;
    private int totalPayload;

    public static final class Holder {
        private static final AHEWorkThreadManager INSTANCE = new AHEWorkThreadManager();

        private Holder() {
        }
    }

    private AHEHandlerThread ensureThread(int i12, ThreadIndexHolder threadIndexHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975698374")) {
            return (AHEHandlerThread) iSurgeon.surgeon$dispatch("1975698374", new Object[]{this, Integer.valueOf(i12), threadIndexHolder});
        }
        threadIndexHolder.setThreadIndex(i12);
        AHEHandlerThread aHEHandlerThread = this.threads[i12];
        if (aHEHandlerThread != null) {
            return aHEHandlerThread;
        }
        AHEHandlerThread aHEHandlerThread2 = new AHEHandlerThread(c.a(i12, THREAD_NAME));
        aHEHandlerThread2.setThreadId(i12);
        aHEHandlerThread2.start();
        this.threads[i12] = aHEHandlerThread2;
        return aHEHandlerThread2;
    }

    @MainThread
    public static AHEWorkThreadManager getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1189636087") ? (AHEWorkThreadManager) iSurgeon.surgeon$dispatch("1189636087", new Object[0]) : Holder.INSTANCE;
    }

    private void releasePool(Handler handler) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "304689084")) {
            iSurgeon.surgeon$dispatch("304689084", new Object[]{this, handler});
            return;
        }
        while (true) {
            AHEHandlerThread[] aHEHandlerThreadArr = this.threads;
            if (i12 >= aHEHandlerThreadArr.length) {
                return;
            }
            AHEHandlerThread aHEHandlerThread = aHEHandlerThreadArr[i12];
            if (aHEHandlerThread != null) {
                try {
                    handler.removeCallbacksAndMessages(null);
                    aHEHandlerThread.quitSafely();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                this.threads[i12] = null;
            }
            i12++;
        }
    }

    @Override // com.ahe.jscore.sdk.pool.AHEThreadPool
    public AHEHandlerThread acquireThread(ThreadIndexHolder threadIndexHolder) {
        AHEHandlerThread aHEHandlerThread;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1076507355")) {
            return (AHEHandlerThread) iSurgeon.surgeon$dispatch("-1076507355", new Object[]{this, threadIndexHolder});
        }
        int threadIndex = threadIndexHolder.getThreadIndex();
        if (threadIndex >= 0) {
            AHEHandlerThread[] aHEHandlerThreadArr = this.threads;
            if (threadIndex < aHEHandlerThreadArr.length && (aHEHandlerThread = aHEHandlerThreadArr[threadIndex]) != null) {
                return aHEHandlerThread;
            }
        }
        int[] iArr = this.threadPayload;
        int i12 = iArr[0];
        int length = iArr.length;
        int i13 = i12;
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            int i16 = this.threadPayload[i15];
            if (i16 < i13) {
                i14 = i15;
                i13 = i16;
            }
        }
        int[] iArr2 = this.threadPayload;
        iArr2[i14] = iArr2[i14] + 1;
        this.totalPayload++;
        return ensureThread(i14, threadIndexHolder);
    }

    public synchronized void releaseThread(int i12, Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1089337259")) {
            iSurgeon.surgeon$dispatch("-1089337259", new Object[]{this, Integer.valueOf(i12), handler});
            return;
        }
        if (i12 >= 0) {
            int[] iArr = this.threadPayload;
            if (i12 < iArr.length) {
                iArr[i12] = iArr[i12] - 1;
                int i13 = this.totalPayload - 1;
                this.totalPayload = i13;
                if (i13 == 0) {
                    releasePool(handler);
                }
            }
        }
    }

    private AHEWorkThreadManager() {
        this.totalPayload = 0;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        AHEHandlerThread[] aHEHandlerThreadArr = new AHEHandlerThread[iAvailableProcessors > 6 ? 6 : iAvailableProcessors];
        this.threads = aHEHandlerThreadArr;
        this.threadPayload = new int[aHEHandlerThreadArr.length];
    }
}
