package com.ahe.android.hybridengine;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o0 implements o5.j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f5297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f5298b;

    public o0(l0 l0Var, z zVar) {
        this.f5298b = l0Var;
        this.f5297a = zVar;
    }

    @Override // o5.j
    public final void a(AHETemplateItem aHETemplateItem, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1129490534")) {
            iSurgeon.surgeon$dispatch("-1129490534", new Object[]{this, aHETemplateItem, map});
            return;
        }
        if (map.size() > 0) {
            int size = map.size();
            AtomicInteger atomicInteger = new AtomicInteger();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                byte[] bArr = (byte[]) entry.getValue();
                p5.b.d().g(str, bArr);
                AHETemplateItem aHETemplateItem2 = aHETemplateItem;
                s5.c.g(new s5.a(2, new n0(this, str, bArr, atomicInteger, size, aHETemplateItem2)));
                aHETemplateItem = aHETemplateItem2;
            }
            AHETemplateItem aHETemplateItem3 = aHETemplateItem;
            m5.g gVarH = m5.g.h();
            l0 l0Var = this.f5298b;
            gVarH.t(l0Var.f4913b, l0Var.f5244h, aHETemplateItem3);
            this.f5297a.a(aHETemplateItem3);
        }
    }
}
