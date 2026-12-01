package com.alibaba.aliexpress.android.search.core.header.mindbar.ahe;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import e9.a;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/alibaba/aliexpress/android/search/core/header/mindbar/ahe/AHETitleViewDelegate$AHETitleViewHolder", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Le9/a;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AHETitleViewDelegate$AHETitleViewHolder extends ANCHolder<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void onBind(dt.a aVar) {
        a aVar2 = (a) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1475369789")) {
            iSurgeon.surgeon$dispatch("1475369789", new Object[]{this, aVar2});
            return;
        }
        if ((aVar2 != null ? aVar2.N0() : null) != null && aVar2.isShow()) {
            throw null;
        }
        throw null;
    }
}
