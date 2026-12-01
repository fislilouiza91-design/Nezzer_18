package com.aliexpress.android.aeaicart.viewmodel.collectbill;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.collectbill.CollectBillState;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0019\u0010\u0005\u001a\u00150\u0000j\u0011`\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlin/ParameterName;", "name", "error", "<anonymous parameter 0>", "Lkotlin/l;", "invoke", "(Ljava/lang/Exception;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class CollectBillViewModel$changeQuantity$2 extends Lambda implements l<Exception, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ CollectBillViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectBillViewModel$changeQuantity$2(CollectBillViewModel collectBillViewModel) {
        super(1);
        this.this$0 = collectBillViewModel;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Exception) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1986694585")) {
            iSurgeon.surgeon$dispatch("1986694585", new Object[]{this, exc});
        } else {
            i.f(exc, "<anonymous parameter 0>");
            this.this$0.b.invoke(new CollectBillState.Error(false, "network_error"));
        }
    }
}
