package ek;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f52259a = new d();
    }

    public static d a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1603768624") ? (d) iSurgeon.surgeon$dispatch("-1603768624", new Object[0]) : a.f52259a;
    }
}
