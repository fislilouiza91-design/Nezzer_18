package com.ahe.jscore.sdk.util;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class UIThreadUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static final Handler sMainHandler = new Handler(Looper.getMainLooper());

    public static Handler getMainHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1330180140") ? (Handler) iSurgeon.surgeon$dispatch("1330180140", new Object[0]) : sMainHandler;
    }

    public static boolean isOnMainThread() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-229858771")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-229858771", new Object[0])).booleanValue();
        }
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static void runOnUiThread(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "204465643")) {
            iSurgeon.surgeon$dispatch("204465643", new Object[]{runnable});
        } else if (isOnMainThread()) {
            runnable.run();
        } else {
            sMainHandler.post(runnable);
        }
    }
}
