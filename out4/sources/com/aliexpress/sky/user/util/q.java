package com.aliexpress.sky.user.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements v.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ v.b b;
    public final /* synthetic */ String c;

    public q(String str, v.b bVar, String str2) {
        this.a = str;
        this.b = bVar;
        this.c = str2;
    }

    @Override // com.aliexpress.sky.user.util.v.b
    public final void a() {
        em.b bVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "132812527")) {
            iSurgeon.surgeon$dispatch("132812527", new Object[]{this});
            return;
        }
        v.a = null;
        c0.o(this.a, "memberUnmatchSaas_yesBtnClick", new HashMap());
        String str = this.c;
        if (!TextUtils.isEmpty(str) && (bVarC = ql.e.b().c()) != null) {
            bVarC.b(str);
        }
        this.b.a();
    }

    @Override // com.aliexpress.sky.user.util.v.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-362963149")) {
            iSurgeon.surgeon$dispatch("-362963149", new Object[]{this});
            return;
        }
        v.a = null;
        c0.o(this.a, "memberUnmatchSaas_noBtnClick", new HashMap());
        v.b bVar = this.b;
        if (bVar != null) {
            bVar.b();
        }
    }
}
