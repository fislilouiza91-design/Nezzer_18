package com.aliexpress.android.aesearch.recommend.module.marketingfloor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hz.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lhz/c;", "result", "Lkotlin/l;", "invoke", "(Lhz/c;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class RcmdMarketingFloorModule$setEventBus$1 extends Lambda implements l<c, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdMarketingFloorModule$setEventBus$1(b bVar) {
        super(1);
        this.this$0 = bVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((c) obj);
        return kotlin.l.a;
    }

    public final void invoke(@Nullable c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-242990679")) {
            iSurgeon.surgeon$dispatch("-242990679", new Object[]{this, cVar});
        } else if (cVar != null) {
            this.this$0.j(cVar);
        }
    }
}
