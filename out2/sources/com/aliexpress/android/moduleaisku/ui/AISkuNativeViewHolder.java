package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import jt.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Ljt/b;", "T", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class AISkuNativeViewHolder<T extends jt.b> extends ANCHolder<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuNativeViewHolder(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        super(view);
        kotlin.jvm.internal.i.f(view, "itemView");
        kotlin.jvm.internal.i.f(wVar, "skuTracker");
        this.a = wVar;
    }

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "350051583") ? (com.aliexpress.android.moduleaisku.util.w) iSurgeon.surgeon$dispatch("350051583", new Object[]{this}) : this.a;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public void onBind(@Nullable T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2090197605")) {
            iSurgeon.surgeon$dispatch("-2090197605", new Object[]{this, t});
        }
    }
}
