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

    private AHEHandlerThread ensureThread(int i10, ThreadIndexHolder threadIndexHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975698374")) {
            return (AHEHandlerThread) iSurgeon.surgeon$dispatch("1975698374", new Object[]{this, Integer.valueOf(i10), threadIndexHolder});
        }
        threadIndexHolder.setThreadIndex(i10);
        AHEHandlerThread aHEHandlerThread = this.threads[i10];
        if (aHEHandlerThread != null) {
            return aHEHandlerThread;
        }
        AHEHandlerThread aHEHandlerThread2 = new AHEHandlerThread(c.a(i10, THREAD_NAME));
        aHEHandlerThread2.setThreadId(i10);
        aHEHandlerThread2.start();
        this.threads[i10] = aHEHandlerThread2;
        return aHEHandlerThread2;
    }

    @MainThread
    public static AHEWorkThreadManager getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1189636087") ? (AHEWorkThreadManager) iSurgeon.surgeon$dispatch("1189636087", new Object[0]) : Holder.INSTANCE;
    }

    private void releasePool(Handler handler) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "304689084")) {
            iSurgeon.surgeon$dispatch("304689084", new Object[]{this, handler});
            return;
        }
        while (true) {
            AHEHandlerThread[] aHEHandlerThreadArr = this.threads;
            if (i10 >= aHEHandlerThreadArr.length) {
                return;
            }
            AHEHandlerThread aHEHandlerThread = aHEHandlerThreadArr[i10];
            if (aHEHandlerThread != null) {
                try {
                    handler.removeCallbacksAndMessages(null);
                    aHEHandlerThread.quitSafely();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                this.threads[i10] = null;
            }
            i10++;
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
        int i10 = iArr[0];
        int length = iArr.length;
        int i11 = i10;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = this.threadPayload[i13];
            if (i14 < i11) {
                i12 = i13;
                i11 = i14;
            }
        }
        int[] iArr2 = this.threadPayload;
        iArr2[i12] = iArr2[i12] + 1;
        this.totalPayload++;
        return ensureThread(i12, threadIndexHolder);
    }

    public synchronized void releaseThread(int i10, Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1089337259")) {
            iSurgeon.surgeon$dispatch("-1089337259", new Object[]{this, Integer.valueOf(i10), handler});
            return;
        }
        if (i10 >= 0) {
            int[] iArr = this.threadPayload;
            if (i10 < iArr.length) {
                iArr[i10] = iArr[i10] - 1;
                int i11 = this.totalPayload - 1;
                this.totalPayload = i11;
                if (i11 == 0) {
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
