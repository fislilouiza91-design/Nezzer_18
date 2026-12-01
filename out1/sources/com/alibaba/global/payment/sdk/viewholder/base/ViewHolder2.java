package com.alibaba.global.payment.sdk.viewholder.base;

import android.view.View;
import com.alibaba.global.payment.sdk.util.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gk.a;
import hk.c;
import kotlin.TypeCastException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class ViewHolder2<T extends c> extends PaymentBaseComponent.GBPaymentFloorViewHolder2<T> implements a<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public final void onBind(@Nullable T t7) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "459442492")) {
            iSurgeon.surgeon$dispatch("459442492", new Object[]{this, t7});
        } else {
            super.onBind(t7);
        }
    }

    @Override // gk.a
    public final View L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2001698163") ? (View) iSurgeon.surgeon$dispatch("2001698163", new Object[]{this}) : this.itemView;
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    public void U(@NotNull T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313650182")) {
            iSurgeon.surgeon$dispatch("1313650182", new Object[]{this, t7});
        }
    }

    public final void onVisibleChanged(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1813671978")) {
            iSurgeon.surgeon$dispatch("1813671978", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        k.c("ViewHolder", "onVisibleChanged attached: " + z10);
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1706540735")) {
            return (String) iSurgeon.surgeon$dispatch("-1706540735", new Object[]{this});
        }
        return (getClass().getSimpleName() + "{" + Integer.toHexString(hashCode()) + " mViewModel=" + this.f11179b) + "}";
    }
}
