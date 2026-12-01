package com.aliexpress.android.aesearch.common.floor.antiaddiction;

import android.view.View;
import com.alibaba.global.payment.ui.widgets.z;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/common/floor/antiaddiction/ViewMoreFloorViewHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ViewMoreFloorViewHolder extends BaseViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Lambda a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewMoreFloorViewHolder(@NotNull View view, @NotNull a<l> aVar) {
        super(view);
        i.f(aVar, "onClicked");
        this.a = (Lambda) aVar;
        view.setOnClickListener(new z(this, 5));
    }

    public static void S(ViewMoreFloorViewHolder viewMoreFloorViewHolder, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720586472")) {
            iSurgeon.surgeon$dispatch("-720586472", new Object[]{viewMoreFloorViewHolder, view});
        } else {
            i.f(viewMoreFloorViewHolder, "this$0");
            viewMoreFloorViewHolder.a.invoke();
        }
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder
    public final void bind(@Nullable dt.a aVar, int i, @Nullable List<? extends Object> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334632192")) {
            iSurgeon.surgeon$dispatch("334632192", new Object[]{this, aVar, Integer.valueOf(i), list});
        }
    }
}
