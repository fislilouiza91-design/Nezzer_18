package com.aliexpress.android.moduleaidetail.ui.floor.errorpage;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.ui.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import st.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SoldOutBannerProvider extends a<c0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/floor/errorpage/SoldOutBannerProvider$SoldOutBannerHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/c0;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SoldOutBannerHolder extends AIDetailBaseHolder<c0> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            c0 c0Var = (c0) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-17899960")) {
                iSurgeon.surgeon$dispatch("-17899960", new Object[]{this, c0Var});
            }
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1805980493")) {
            return (SoldOutBannerHolder) iSurgeon.surgeon$dispatch("-1805980493", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131560978, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "itemView");
        return new SoldOutBannerHolder(viewB, null);
    }
}
