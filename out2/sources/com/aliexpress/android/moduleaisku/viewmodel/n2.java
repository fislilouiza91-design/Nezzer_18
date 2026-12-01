package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.AEPaymentValidateFragment2;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n2<T> extends androidx.lifecycle.e0<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AtomicBoolean l = new AtomicBoolean(false);

    public static void n(n2 n2Var, androidx.lifecycle.f0 f0Var, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1656227056")) {
            iSurgeon.surgeon$dispatch("-1656227056", new Object[]{n2Var, f0Var, obj});
            return;
        }
        kotlin.jvm.internal.i.f(n2Var, "this$0");
        kotlin.jvm.internal.i.f(f0Var, "$observer");
        if (n2Var.l.compareAndSet(true, false)) {
            f0Var.onChanged(obj);
        }
    }

    public final void f(@NotNull androidx.lifecycle.x xVar, @NotNull final androidx.lifecycle.f0<? super T> f0Var) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1435432821")) {
            iSurgeon.surgeon$dispatch("-1435432821", new Object[]{this, xVar, f0Var});
            return;
        }
        kotlin.jvm.internal.i.f(xVar, "owner");
        kotlin.jvm.internal.i.f(f0Var, "observer");
        super/*androidx.lifecycle.LiveData*/.f(xVar, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.viewmodel.m2
            public final void onChanged(Object obj) {
                switch (i) {
                    case 0:
                        n2.n((n2) this, (androidx.lifecycle.f0) f0Var, obj);
                        break;
                    default:
                        AEPaymentValidateFragment2.E2((hk.a) this, (AEPaymentValidateFragment2) f0Var, (com.alibaba.arch.i) obj);
                        break;
                }
            }
        });
    }

    public final void m(T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1973077059")) {
            iSurgeon.surgeon$dispatch("1973077059", new Object[]{this, t});
        } else {
            this.l.set(true);
            super/*androidx.lifecycle.LiveData*/.m(t);
        }
    }
}
