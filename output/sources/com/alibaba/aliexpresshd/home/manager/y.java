package com.alibaba.aliexpresshd.home.manager;

import com.alibaba.aliexpresshd.home.pojo.FeedIconConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class y {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile y f10426b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FeedIconConfig f10427a = null;

    public static y d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1368614005")) {
            return (y) iSurgeon.surgeon$dispatch("1368614005", new Object[0]);
        }
        if (f10426b == null) {
            synchronized (y.class) {
                try {
                    if (f10426b == null) {
                        f10426b = new y();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f10426b;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2124348315")) {
            return (String) iSurgeon.surgeon$dispatch("2124348315", new Object[]{this});
        }
        FeedIconConfig feedIconConfigC = c();
        if (feedIconConfigC != null) {
            return feedIconConfigC.getPostId();
        }
        return null;
    }

    public final int b() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-915730279")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-915730279", new Object[]{this})).intValue();
        }
        FeedIconConfig feedIconConfigC = c();
        if (feedIconConfigC == null || (str = feedIconConfigC.showRedPoint) == null || !str.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            return 0;
        }
        return feedIconConfigC.iconType;
    }

    public final FeedIconConfig c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-562108647") ? (FeedIconConfig) iSurgeon.surgeon$dispatch("-562108647", new Object[]{this}) : this.f10427a;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-278235682")) {
            iSurgeon.surgeon$dispatch("-278235682", new Object[]{this});
        } else {
            this.f10427a = null;
        }
    }

    public final void f(FeedIconConfig feedIconConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1878295351")) {
            iSurgeon.surgeon$dispatch("-1878295351", new Object[]{this, feedIconConfig});
        } else {
            this.f10427a = feedIconConfig;
        }
    }
}
