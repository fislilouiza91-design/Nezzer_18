package k61;

import android.app.Application;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Application f57553a;

    public static Context a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "816256582") ? (Context) iSurgeon.surgeon$dispatch("816256582", new Object[0]) : f57553a;
    }

    public static void b(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1071511110")) {
            iSurgeon.surgeon$dispatch("1071511110", new Object[]{application});
        } else {
            f57553a = application;
        }
    }
}
