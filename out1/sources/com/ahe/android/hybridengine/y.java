package com.ahe.android.hybridengine;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHETemplateWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class y implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AHETemplateItem f6166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f6167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AHERuntimeContext f6168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AHETemplateWidgetNode f6169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f6171f;

    public y(x xVar, AHETemplateItem aHETemplateItem, l0 l0Var, AHERuntimeContext aHERuntimeContext, AHETemplateWidgetNode aHETemplateWidgetNode, int i10) {
        this.f6171f = xVar;
        this.f6166a = aHETemplateItem;
        this.f6167b = l0Var;
        this.f6168c = aHERuntimeContext;
        this.f6169d = aHETemplateWidgetNode;
        this.f6170e = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "342718960")) {
            iSurgeon.surgeon$dispatch("342718960", new Object[]{this});
            return;
        }
        boolean zY = AHEngine.y();
        AHETemplateItem aHETemplateItem = this.f6166a;
        if (zY) {
            b5.a.b("AHERemoteChildLoadTask", "开始在子线程处理的remote模版" + aHETemplateItem.getIdentifier() + " threadId " + Thread.currentThread().getName());
        }
        this.f6171f.j(this.f6170e, this.f6168c, this.f6167b, aHETemplateItem, this.f6169d);
        b5.a.b("AHERemoteChildLoadTask", "处理完所有的remote模版，准备回调");
        x.a aVar = x.f6164a;
        if (!aVar.get().booleanValue()) {
            b5.a.a("不需要通知外层进行刷新");
            return;
        }
        b5.a.a("通知外层进行刷新");
        aVar.set(Boolean.FALSE);
        x.a(this.f6171f, this.f6168c);
    }
}
