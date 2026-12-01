package com.aliexpress.android.home.base.ahe.viewholder;

import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.v4.delegate.ANCHomeUltronAHEAdapterDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import lt.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/ahe/android/hybridengine/AHERootView;", "view", "Llt/d;", "viewModel", "Lkotlin/l;", "<anonymous>", "(Lcom/ahe/android/hybridengine/AHERootView;Llt/d;)V"}, k = 3, mv = {1, 5, 1})
public final class DefaultAHEHolder$refresh$1 extends Lambda implements p<AHERootView, d, l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultAHEHolder$refresh$1(b bVar) {
        super(2);
        this.this$0 = bVar;
    }

    @Nullable
    public final l invoke(@NotNull AHERootView aHERootView, @NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-105056430")) {
            return (l) iSurgeon.surgeon$dispatch("-105056430", new Object[]{this, aHERootView, dVar});
        }
        i.f(aHERootView, "view");
        i.f(dVar, "viewModel");
        ANCHomeUltronAHEAdapterDelegate.HomeHolder homeHolder = this.this$0.b;
        if (!(homeHolder != null)) {
            homeHolder = null;
        }
        if (homeHolder == null) {
            return null;
        }
        homeHolder.v0(aHERootView, new JSONObject(dVar.getData().getData()));
        return l.a;
    }
}
