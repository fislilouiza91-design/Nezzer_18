package com.aliexpress.android.globalhouyiadapter.preloader;

import c40.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ g d;
    public final /* synthetic */ b e;

    public a(b bVar, String str, String str2, String str3, g gVar) {
        this.e = bVar;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = gVar;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2034701552")) {
            return iSurgeon.surgeon$dispatch("-2034701552", new Object[]{this, bVar});
        }
        try {
            this.e.b(this.a, this.b, this.c, this.d);
            return null;
        } catch (Exception e) {
            l.a("downloadAndSaveFileBackground", e);
            e.getMessage();
            return null;
        }
    }
}
