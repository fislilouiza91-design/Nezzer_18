package com.ahe.android.hybridengine;

import android.view.View;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e0 extends AHERenderPipelineFlow {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s0 f5059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o f5060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public j0 f5061j;

    @Override // com.ahe.android.hybridengine.AHERenderPipelineFlow
    public final AHEWidgetNode a() {
        AHEWidgetNode aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-551113148")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-551113148", new Object[]{this});
        }
        if (this.f4845c == null || (aHEWidgetNode = this.f4846d) == null || this.f4844b == null) {
            return null;
        }
        return aHEWidgetNode;
    }

    @Override // com.ahe.android.hybridengine.AHERenderPipelineFlow
    public final AHEWidgetNode b() {
        AHERuntimeContext aHERuntimeContext;
        boolean zR = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1608376457")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1608376457", new Object[]{this});
        }
        AHEWidgetNode aHEWidgetNode = this.f4845c;
        if (aHEWidgetNode == null || (aHERuntimeContext = this.f4847e) == null) {
            return aHEWidgetNode;
        }
        if (aHERuntimeContext.v() != null && this.f4847e.v().d() != null) {
            zR = this.f4847e.v().d().r();
        }
        return this.f5060i.b(this.f4845c, this.f4847e, zR);
    }

    @Override // com.ahe.android.hybridengine.AHERenderPipelineFlow
    public final AHEWidgetNode c() {
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1674585921")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1674585921", new Object[]{this});
        }
        AHEWidgetNode aHEWidgetNode = this.f4845c;
        if (aHEWidgetNode == null || (aHERuntimeContext = this.f4847e) == null) {
            return aHEWidgetNode;
        }
        this.f5060i.c(aHEWidgetNode, aHERuntimeContext);
        return this.f4845c;
    }

    @Override // com.ahe.android.hybridengine.AHERenderPipelineFlow
    public final AHEWidgetNode d() {
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "519242095")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("519242095", new Object[]{this});
        }
        AHEWidgetNode aHEWidgetNode = this.f4845c;
        if (aHEWidgetNode == null || (aHERuntimeContext = this.f4847e) == null) {
            return aHEWidgetNode;
        }
        this.f5060i.d(aHEWidgetNode, this.f4848f, this.f4849g, aHERuntimeContext);
        return this.f4845c;
    }

    @Override // com.ahe.android.hybridengine.AHERenderPipelineFlow
    public final AHEWidgetNode e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2061472698")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("2061472698", new Object[]{this});
        }
        AHEWidgetNode aHEWidgetNode = this.f4845c;
        if (aHEWidgetNode == null || this.f4847e == null) {
            return aHEWidgetNode;
        }
        this.f5059h.e(aHEWidgetNode);
        return this.f4845c;
    }

    @Override // com.ahe.android.hybridengine.AHERenderPipelineFlow
    public final View f() {
        AHEWidgetNode aHEWidgetNode;
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1933836721")) {
            return (View) iSurgeon.surgeon$dispatch("-1933836721", new Object[]{this});
        }
        AHEWidgetNode aHEWidgetNode2 = this.f4845c;
        if (aHEWidgetNode2 == null || (aHEWidgetNode = this.f4846d) == null || (aHERuntimeContext = this.f4847e) == null) {
            return null;
        }
        return this.f5061j.d(1, this.f4844b, aHERuntimeContext, aHEWidgetNode2, aHEWidgetNode);
    }
}
