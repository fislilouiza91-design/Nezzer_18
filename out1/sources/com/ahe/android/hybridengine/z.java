package com.ahe.android.hybridengine;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHETemplateWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class z {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f6173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AHERuntimeContext f6174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AHETemplateWidgetNode f6175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f6177e;

    public z(x xVar, l0 l0Var, AHERuntimeContext aHERuntimeContext, AHETemplateWidgetNode aHETemplateWidgetNode, int i10) {
        this.f6177e = xVar;
        this.f6173a = l0Var;
        this.f6174b = aHERuntimeContext;
        this.f6175c = aHETemplateWidgetNode;
        this.f6176d = i10;
    }

    public final void a(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1035475249")) {
            iSurgeon.surgeon$dispatch("1035475249", new Object[]{this, aHETemplateItem});
            return;
        }
        AHETemplateItem aHETemplateItemH = this.f6173a.h(aHETemplateItem);
        if (AHEngine.y()) {
            b5.a.b("AHERemoteChildTemplateManager", "模版" + aHETemplateItemH.getIdentifier() + "下载完成，开始构建  thread " + Thread.currentThread().getName());
        }
        if (aHETemplateItemH.getIdentifier().equals(aHETemplateItem.getIdentifier())) {
            x.f6164a.set(Boolean.TRUE);
            this.f6177e.c(this.f6176d, this.f6174b, this.f6173a, aHETemplateItemH, this.f6175c);
        }
    }
}
