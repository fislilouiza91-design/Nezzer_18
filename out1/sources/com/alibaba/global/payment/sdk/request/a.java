package com.alibaba.global.payment.sdk.request;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Request.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Request.a f11147a;

    public a(Request.a aVar) {
        this.f11147a = aVar;
    }

    @Override // com.alibaba.global.payment.sdk.request.Request.a
    public final void a(MtopResponse mtopResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-491533429")) {
            iSurgeon.surgeon$dispatch("-491533429", new Object[]{this, mtopResponse});
            return;
        }
        Request.a aVar = this.f11147a;
        if (aVar == null || mtopResponse == null) {
            return;
        }
        aVar.a(mtopResponse);
    }

    @Override // com.alibaba.global.payment.sdk.request.Request.a
    public final void b(MtopResponse mtopResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2117592486")) {
            iSurgeon.surgeon$dispatch("2117592486", new Object[]{this, mtopResponse});
            return;
        }
        Request.a aVar = this.f11147a;
        if (aVar != null) {
            aVar.b(mtopResponse);
        }
    }
}
