package com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/aesearch/common/floor/product/d;", "floors", InitSecurityBridge.BLANK_STRING, "<anonymous parameter 1>", "Lkotlin/l;", "invoke", "(Ljava/util/List;Z)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class SortProductModule$setupTimeout$1$1 extends Lambda implements p<List<? extends com.aliexpress.android.aesearch.common.floor.product.d>, Boolean, l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ SortProductModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SortProductModule$setupTimeout$1$1(SortProductModule sortProductModule) {
        super(2);
        this.this$0 = sortProductModule;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((List<com.aliexpress.android.aesearch.common.floor.product.d>) obj, ((Boolean) obj2).booleanValue());
        return l.a;
    }

    public final void invoke(@NotNull List<com.aliexpress.android.aesearch.common.floor.product.d> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156735889")) {
            iSurgeon.surgeon$dispatch("1156735889", new Object[]{this, list, Boolean.valueOf(z)});
        } else {
            i.f(list, "floors");
            SortProductModule.m(this.this$0, list);
        }
    }
}
