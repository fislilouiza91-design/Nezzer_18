package com.alibaba.global.payment.sdk.viewmodel;

import com.alibaba.global.payment.ui.viewmodel.PaymentPaymentResultActionViewModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class y<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public PaymentPaymentResultActionViewModel f11219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11220b;

    public y() {
        throw null;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "9726948") ? ((Boolean) iSurgeon.surgeon$dispatch("9726948", new Object[]{this})).booleanValue() : this.f11220b;
    }

    @Nullable
    public final T b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1466799277") ? (T) iSurgeon.surgeon$dispatch("1466799277", new Object[]{this}) : (T) this.f11219a;
    }

    public final void c(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1212333568")) {
            iSurgeon.surgeon$dispatch("1212333568", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f11220b = z10;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1174310852")) {
            return (String) iSurgeon.surgeon$dispatch("-1174310852", new Object[]{this});
        }
        return "Event{object=" + this.f11219a + ", name='null', source='null'}";
    }
}
