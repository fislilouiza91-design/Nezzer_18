package com.aliexpress.android.moduleaidetail.ui.description;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DescViewMoreProvider extends st.a<jt.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/description/DescViewMoreProvider$PlaceholderHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Ljt/b;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class PlaceholderHolder extends AIDetailBaseHolder<jt.b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            jt.b bVar = (jt.b) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1752990239")) {
                iSurgeon.surgeon$dispatch("1752990239", new Object[]{this, bVar});
            }
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-572366367")) {
            return (PlaceholderHolder) iSurgeon.surgeon$dispatch("-572366367", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558680, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new PlaceholderHolder(viewB, null);
    }
}
