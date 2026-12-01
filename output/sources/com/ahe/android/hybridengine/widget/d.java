package com.ahe.android.hybridengine.widget;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7842b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7843c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7844d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f7845e;

    public final d a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-899069955")) {
            return (d) iSurgeon.surgeon$dispatch("-899069955", new Object[]{this});
        }
        d dVar = new d();
        dVar.f7841a = this.f7841a;
        dVar.f7842b = this.f7842b;
        dVar.f7843c = this.f7843c;
        dVar.f7844d = this.f7844d;
        dVar.f7845e = this.f7845e;
        return dVar;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-846902207") ? ((Integer) iSurgeon.surgeon$dispatch("-846902207", new Object[]{this})).intValue() : this.f7843c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1176316673") ? ((Integer) iSurgeon.surgeon$dispatch("-1176316673", new Object[]{this})).intValue() : this.f7844d;
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1921848300") ? (String) iSurgeon.surgeon$dispatch("1921848300", new Object[]{this}) : this.f7845e;
    }

    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1007126810") ? (String) iSurgeon.surgeon$dispatch("1007126810", new Object[]{this}) : this.f7841a;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-115491710") ? ((Integer) iSurgeon.surgeon$dispatch("-115491710", new Object[]{this})).intValue() : this.f7842b;
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1114153476")) {
            iSurgeon.surgeon$dispatch("1114153476", new Object[]{this, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.endsWith(FixedSizeBlockingDeque.SEPERATOR_1) && str.length() > 1) {
            str = anet.channel.session.h.b(1, 0, str);
        }
        if (str.startsWith("url(") && str.endsWith(")") && str.length() >= 5) {
            str = anet.channel.session.h.b(1, 4, str);
        }
        this.f7841a = str;
    }
}
