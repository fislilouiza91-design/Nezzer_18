package com.alibaba.global.payment.ui.viewmodel;

import android.text.TextUtils;
import com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel$Companion$excuteCollect$1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f11806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BasePageViewModel$Companion$excuteCollect$1 f11807b;

    public p0(o0 o0Var, BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1) {
        this.f11806a = o0Var;
        this.f11807b = basePageViewModel$Companion$excuteCollect$1;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230143768")) {
            iSurgeon.surgeon$dispatch("230143768", new Object[]{this});
        } else {
            this.f11806a.X0(this.f11807b, false, null);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1835994932")) {
            iSurgeon.surgeon$dispatch("1835994932", new Object[]{this});
        } else {
            this.f11806a.X0(this.f11807b, true, null);
        }
    }

    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "836857439")) {
            iSurgeon.surgeon$dispatch("836857439", new Object[]{this, str});
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        BasePageViewModel$Companion$excuteCollect$1 basePageViewModel$Companion$excuteCollect$1 = this.f11807b;
        o0 o0Var = this.f11806a;
        if (zIsEmpty) {
            o0Var.X0(basePageViewModel$Companion$excuteCollect$1, true, null);
        } else {
            o0Var.getData().writeFields("tempToken", str);
            o0Var.Y0(basePageViewModel$Companion$excuteCollect$1);
        }
    }
}
