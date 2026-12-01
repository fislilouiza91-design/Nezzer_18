package com.aliexpress.android.aesearch.recommend.module.commonwaterfall.ui;

import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends st.a<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // st.a
    @NotNull
    public final ANCHolder<c> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1275895974")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("1275895974", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        return new CommonRecommendTitleHolder(new TextView(viewGroup.getContext()));
    }
}
