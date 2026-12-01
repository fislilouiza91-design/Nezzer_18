package com.alibaba.aliexpress.gundam.ocean.mtop;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, Object> f7815a = new ConcurrentHashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f7816a = new e();
    }

    public static final e a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-420687120") ? (e) iSurgeon.surgeon$dispatch("-420687120", new Object[0]) : a.f7816a;
    }

    public final <T extends mtopsdk.mtop.common.b> T b(GdmOceanNetScene gdmOceanNetScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "583453153")) {
            return (T) iSurgeon.surgeon$dispatch("583453153", new Object[]{this, gdmOceanNetScene});
        }
        if (gdmOceanNetScene == null) {
            return null;
        }
        return (T) this.f7815a.get(gdmOceanNetScene.getCombineRequestKey());
    }

    public final <T extends mtopsdk.mtop.common.b> void c(GdmOceanNetScene gdmOceanNetScene, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950985427")) {
            iSurgeon.surgeon$dispatch("950985427", new Object[]{this, gdmOceanNetScene, t7});
        } else {
            if (gdmOceanNetScene == null || t7 == null) {
                return;
            }
            this.f7815a.put(gdmOceanNetScene.getCombineRequestKey(), t7);
        }
    }

    public final void d(GdmOceanNetScene gdmOceanNetScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784024385")) {
            iSurgeon.surgeon$dispatch("1784024385", new Object[]{this, gdmOceanNetScene});
        } else {
            if (gdmOceanNetScene == null) {
                return;
            }
            this.f7815a.remove(gdmOceanNetScene.getCombineRequestKey());
        }
    }
}
