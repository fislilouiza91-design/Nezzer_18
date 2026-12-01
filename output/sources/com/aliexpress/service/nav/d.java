package com.aliexpress.service.nav;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri.Builder f39260a = new Uri.Builder();

    public static d b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-657264227")) {
            return (d) iSurgeon.surgeon$dispatch("-657264227", new Object[]{str});
        }
        d dVar = new d();
        dVar.f39260a.scheme(OConstant.HTTP).authority(str);
        return dVar;
    }

    public final Uri a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-594992565") ? (Uri) iSurgeon.surgeon$dispatch("-594992565", new Object[]{this}) : this.f39260a.build();
    }

    public final d c(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065394744")) {
            return (d) iSurgeon.surgeon$dispatch("1065394744", new Object[]{this, "id", Long.valueOf(j12)});
        }
        this.f39260a.appendQueryParameter("id", String.valueOf(j12));
        return this;
    }

    public final d d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1064158592")) {
            return (d) iSurgeon.surgeon$dispatch("-1064158592", new Object[]{this, str});
        }
        this.f39260a.path(str);
        return this;
    }
}
