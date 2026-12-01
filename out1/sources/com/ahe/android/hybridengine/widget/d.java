package com.ahe.android.hybridengine.widget;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5739b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5740c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5741d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5742e;

    public final d a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-899069955")) {
            return (d) iSurgeon.surgeon$dispatch("-899069955", new Object[]{this});
        }
        d dVar = new d();
        dVar.f5738a = this.f5738a;
        dVar.f5739b = this.f5739b;
        dVar.f5740c = this.f5740c;
        dVar.f5741d = this.f5741d;
        dVar.f5742e = this.f5742e;
        return dVar;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-846902207") ? ((Integer) iSurgeon.surgeon$dispatch("-846902207", new Object[]{this})).intValue() : this.f5740c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1176316673") ? ((Integer) iSurgeon.surgeon$dispatch("-1176316673", new Object[]{this})).intValue() : this.f5741d;
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1921848300") ? (String) iSurgeon.surgeon$dispatch("1921848300", new Object[]{this}) : this.f5742e;
    }

    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1007126810") ? (String) iSurgeon.surgeon$dispatch("1007126810", new Object[]{this}) : this.f5738a;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-115491710") ? ((Integer) iSurgeon.surgeon$dispatch("-115491710", new Object[]{this})).intValue() : this.f5739b;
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
        if (str.endsWith(";") && str.length() > 1) {
            str = anet.channel.session.h.b(1, 0, str);
        }
        if (str.startsWith("url(") && str.endsWith(")") && str.length() >= 5) {
            str = anet.channel.session.h.b(1, 4, str);
        }
        this.f5738a = str;
    }
}
