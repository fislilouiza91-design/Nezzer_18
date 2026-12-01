package com.aliexpress.android.globalhouyi.trigger;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.norm.IConfigAdapter;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ r30.b a;

    public a(r30.b bVar) {
        this.a = bVar;
    }

    public final void a(int i, String str, String str2, List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "852915909")) {
            iSurgeon.surgeon$dispatch("852915909", new Object[]{this, Integer.valueOf(i), str, str2, list});
            return;
        }
        r30.b bVar = this.a;
        bVar.y(i);
        o.a(str2, i, list);
        if (x20.a.f().b() != null) {
            x20.a.f().b().configsUpdateListener(str, bVar.n());
        }
    }

    public final BaseConfigItem b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1642075802") ? (BaseConfigItem) iSurgeon.surgeon$dispatch("1642075802", new Object[]{this, str}) : this.a.z(str);
    }

    public final void c(IConfigAdapter iConfigAdapter, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1525943884")) {
            iSurgeon.surgeon$dispatch("-1525943884", new Object[]{this, iConfigAdapter, context});
        } else {
            this.a.t(iConfigAdapter, context);
        }
    }
}
