package com.aliexpress.module.global.payment.test;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class j implements com.aliexpress.module.global.payment.front.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AEFrontPaymentTestFragment f31004a;

    public j(AEFrontPaymentTestFragment aEFrontPaymentTestFragment) {
        this.f31004a = aEFrontPaymentTestFragment;
    }

    @Override // zj.a
    public final void E(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076810578")) {
            iSurgeon.surgeon$dispatch("1076810578", new Object[]{this, str, str2});
        } else {
            this.f31004a.a3(str);
        }
    }

    @Override // zj.a
    public final void N(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "191494241")) {
            iSurgeon.surgeon$dispatch("191494241", new Object[]{this, str});
            return;
        }
        AEFrontPaymentTestFragment aEFrontPaymentTestFragment = this.f31004a;
        aEFrontPaymentTestFragment.f30959h.m(str);
        AEFrontPaymentTestFragment.U2(aEFrontPaymentTestFragment);
    }

    @Override // com.aliexpress.module.global.payment.front.d
    public final void a0(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1687460581")) {
            iSurgeon.surgeon$dispatch("1687460581", new Object[]{this, map});
        } else {
            com.aliexpress.module.global.payment.front.d.a.a(this, map);
        }
    }

    @Override // com.aliexpress.module.global.payment.front.d
    public final void b0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1843248112")) {
            iSurgeon.surgeon$dispatch("-1843248112", new Object[]{this, str});
        } else {
            this.f31004a.V2();
        }
    }

    @Override // zj.a
    public final void e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "479214888")) {
            iSurgeon.surgeon$dispatch("479214888", new Object[]{this, ""});
        }
    }

    @Override // com.aliexpress.module.global.payment.front.d
    public final void u0(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "941722932")) {
            iSurgeon.surgeon$dispatch("941722932", new Object[]{this, str, str2});
        } else {
            com.aliexpress.module.global.payment.front.d.a.b(this, str, str2);
        }
    }
}
