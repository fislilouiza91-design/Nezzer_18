package com.aliexpress.framework.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements d61.f.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f27663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CameraView f27664b;

    public a(CameraView cameraView, byte[] bArr) {
        this.f27664b = cameraView;
        this.f27663a = bArr;
    }

    @Override // d61.f.a
    public final String run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1015401026") ? (String) iSurgeon.surgeon$dispatch("-1015401026", new Object[]{this, bVar}) : CameraView.access$400(this.f27664b, this.f27663a);
    }
}
