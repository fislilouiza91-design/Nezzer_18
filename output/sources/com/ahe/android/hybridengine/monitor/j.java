package com.ahe.android.hybridengine.monitor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f7387a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f7388b = new ConcurrentHashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f7389a = new j();
    }

    public static j a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1618127237") ? (j) iSurgeon.surgeon$dispatch("1618127237", new Object[0]) : a.f7389a;
    }

    public final Map<String, Integer> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "774667809") ? (Map) iSurgeon.surgeon$dispatch("774667809", new Object[]{this}) : this.f7387a;
    }

    public final Map<String, Integer> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "719167143") ? (Map) iSurgeon.surgeon$dispatch("719167143", new Object[]{this}) : this.f7388b;
    }

    public final void d(Integer num, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "274386180")) {
            iSurgeon.surgeon$dispatch("274386180", new Object[]{this, str, num});
        } else {
            this.f7387a.put(str, num);
        }
    }

    public final void e(Integer num, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1800738488")) {
            iSurgeon.surgeon$dispatch("1800738488", new Object[]{this, str, num});
        } else {
            this.f7388b.put(str, num);
        }
    }
}
