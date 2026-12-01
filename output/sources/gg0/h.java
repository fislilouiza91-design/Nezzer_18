package gg0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f53697a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f53698b = false;

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "304547774")) {
            iSurgeon.surgeon$dispatch("304547774", new Object[0]);
        } else {
            f53697a = false;
        }
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-414761246") ? ((Boolean) iSurgeon.surgeon$dispatch("-414761246", new Object[0])).booleanValue() : f53697a;
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "178589794") ? ((Boolean) iSurgeon.surgeon$dispatch("178589794", new Object[0])).booleanValue() : f53698b;
    }

    public static void d(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1348707832")) {
            iSurgeon.surgeon$dispatch("1348707832", new Object[]{Boolean.valueOf(z12)});
        } else {
            f53698b = z12;
        }
    }

    public static void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1086560278")) {
            iSurgeon.surgeon$dispatch("-1086560278", new Object[]{Boolean.TRUE});
        } else {
            f53697a = true;
        }
    }
}
