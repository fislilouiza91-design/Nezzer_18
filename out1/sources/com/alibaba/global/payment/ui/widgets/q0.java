package com.alibaba.global.payment.ui.widgets;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q0 implements TextInputWithPrefixSelectLayout.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ KlarnaView f12450a;

    public q0(KlarnaView klarnaView) {
        this.f12450a = klarnaView;
    }

    @Override // com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout.d
    public final void a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2101222940")) {
            iSurgeon.surgeon$dispatch("-2101222940", new Object[]{this, str});
            return;
        }
        KlarnaView klarnaView = this.f12450a;
        KlarnaView.a aVar = klarnaView.f12072l;
        if (aVar != null) {
            aVar.g(klarnaView.getUserInputKlarnaData());
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout.d
    public final void b(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-6994607")) {
            iSurgeon.surgeon$dispatch("-6994607", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        KlarnaView.a aVar = this.f12450a.f12072l;
        if (aVar != null) {
            aVar.b(i10);
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout.d
    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1405559492")) {
            iSurgeon.surgeon$dispatch("1405559492", new Object[]{this, str});
            return;
        }
        KlarnaView klarnaView = this.f12450a;
        KlarnaView.a aVar = klarnaView.f12072l;
        if (aVar != null) {
            aVar.g(klarnaView.getUserInputKlarnaData());
        }
    }
}
