package com.aliexpress.android.placeorder.ui.floors.payment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d80.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Le80/c;", "event", "Lkotlin/l;", "invoke", "(Le80/c;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class PaymentFloorViewModel$notifyBindCardSelected$1 extends Lambda implements l<e80.c, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentFloorViewModel$notifyBindCardSelected$1(b bVar) {
        super(1);
        this.this$0 = bVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((e80.c) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull e80.c cVar) {
        g gVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2093561646")) {
            iSurgeon.surgeon$dispatch("-2093561646", new Object[]{this, cVar});
            return;
        }
        i.f(cVar, "event");
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = this.this$0.T0();
        if (gVarT0 == null || (gVarB = gVarT0.b()) == null) {
            return;
        }
        gVarB.d(cVar);
    }
}
