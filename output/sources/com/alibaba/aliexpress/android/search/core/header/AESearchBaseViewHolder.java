package com.alibaba.aliexpress.android.search.core.header;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCSlideHolder;
import dt.a;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/AESearchBaseViewHolder;", "Ldt/a;", "T", "Lcom/aliexpress/anc/core/container/vh/ANCSlideHolder;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class AESearchBaseViewHolder<T extends a> extends ANCSlideHolder<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(@Nullable T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "392675836")) {
            throw null;
        }
        iSurgeon.surgeon$dispatch("392675836", new Object[]{this, t7});
    }
}
