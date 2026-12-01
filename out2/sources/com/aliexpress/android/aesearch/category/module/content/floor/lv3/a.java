package com.aliexpress.android.aesearch.category.module.content.floor.lv3;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends st.a<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FunctionReferenceImpl a;

    public a(@NotNull kv1.a<String> aVar) {
        this.a = (FunctionReferenceImpl) aVar;
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<c> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756415701")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-756415701", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559261, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new CategoryLv3FloorHolder(viewB, this.a);
    }
}
