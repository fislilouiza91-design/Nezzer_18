package com.aliexpress.module.global.payment.wallet.utils;

import androidx.databinding.ObservableField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/module/global/payment/wallet/utils/DistinctObservableField;", "T", "Landroidx/databinding/ObservableField;", "<init>", "()V", "value", "Lkotlin/l;", "set", "(Ljava/lang/Object;)V", "module-global-payment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DistinctObservableField<T> extends ObservableField<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // androidx.databinding.ObservableField
    public void set(@Nullable T value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1953805609")) {
            iSurgeon.surgeon$dispatch("1953805609", new Object[]{this, value});
        } else {
            if (i.a(value, get())) {
                return;
            }
            super.set(value);
        }
    }
}
