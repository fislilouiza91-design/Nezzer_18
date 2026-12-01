package ql;

import android.app.Application;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Application f66603a;

    public static Context a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "701331946") ? (Context) iSurgeon.surgeon$dispatch("701331946", new Object[0]) : f66603a;
    }

    public static void b(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1803814690")) {
            iSurgeon.surgeon$dispatch("1803814690", new Object[]{application});
        } else {
            f66603a = application;
        }
    }
}
