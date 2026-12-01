package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class EmptyHolderDelegate extends st.a<com.aliexpress.android.moduleaidetail.ui.c0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/bottombar/EmptyHolderDelegate$EmptyHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/c0;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class EmptyHolder extends AIDetailBaseHolder<com.aliexpress.android.moduleaidetail.ui.c0> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            com.aliexpress.android.moduleaidetail.ui.c0 c0Var = (com.aliexpress.android.moduleaidetail.ui.c0) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1976041911")) {
                iSurgeon.surgeon$dispatch("-1976041911", new Object[]{this, c0Var});
            }
        }
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<com.aliexpress.android.moduleaidetail.ui.c0> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1496365924")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-1496365924", new Object[]{this, viewGroup});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        View view = new View(viewGroup.getContext());
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, 0));
        return new EmptyHolder(view, null);
    }
}
