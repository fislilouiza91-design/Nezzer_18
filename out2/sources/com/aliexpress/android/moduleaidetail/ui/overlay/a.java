package com.aliexpress.android.moduleaidetail.ui.overlay;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;

    @Nullable
    public final String b;

    @Nullable
    public final String c;

    @Nullable
    public final Integer d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    public a(@Nullable b60.b bVar, @Nullable b60.c cVar) {
        String string;
        String strB;
        b60.a aVarD;
        b60.a aVarC;
        if (bVar != null) {
            int iB = bVar.b();
            StringBuilder sb = new StringBuilder();
            sb.append(iB);
            sb.append('x');
            string = sb.toString();
        } else {
            string = null;
        }
        this.a = string;
        this.b = (bVar == null || (aVarC = bVar.c()) == null) ? null : aVarC.a();
        if (bVar == null || !bVar.a()) {
            if (cVar != null) {
                strB = cVar.b();
            } else {
                strB = null;
            }
        } else if (cVar != null) {
            strB = cVar.d();
        } else {
            strB = null;
        }
        this.c = strB;
        this.d = (bVar == null || !bVar.a()) ? -15032300 : null;
        this.e = (bVar == null || (aVarD = bVar.d()) == null) ? null : aVarD.a();
        this.f = cVar != null ? cVar.a() : null;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "874464082") ? (String) iSurgeon.surgeon$dispatch("874464082", new Object[]{this}) : this.f;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1284195159") ? (String) iSurgeon.surgeon$dispatch("1284195159", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-723376539") ? (String) iSurgeon.surgeon$dispatch("-723376539", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2039594025") ? (String) iSurgeon.surgeon$dispatch("-2039594025", new Object[]{this}) : this.c;
    }

    @Nullable
    public final Integer e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1084909307") ? (Integer) iSurgeon.surgeon$dispatch("-1084909307", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "63719079") ? (String) iSurgeon.surgeon$dispatch("63719079", new Object[]{this}) : this.a;
    }
}
