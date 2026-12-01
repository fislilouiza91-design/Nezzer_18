package com.alibaba.aliexpress.android.search.core.loading;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.taobao.monitor.procedure.ViewToken;
import dt.a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.Nullable;
import za.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/alibaba/aliexpress/android/search/core/loading/CategoryLoadingDelegate$CategoryLoadingViewHolder", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CategoryLoadingDelegate$CategoryLoadingViewHolder extends BaseViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7048a;

    public final void bind(@Nullable a aVar) {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "428513102")) {
            iSurgeon.surgeon$dispatch("428513102", new Object[]{this, aVar});
            return;
        }
        if (aVar instanceof o9.a) {
            o9.a aVar2 = (o9.a) aVar;
            if (!aVar2.N0()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon2, "233717113")) {
                    throw null;
                }
                iSurgeon2.surgeon$dispatch("233717113", new Object[]{this});
                aVar2.O0();
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon3, "-1737378707")) {
                throw null;
            }
            iSurgeon3.surgeon$dispatch("-1737378707", new Object[]{this});
            if (!b.f17439a.e()) {
                throw null;
            }
            try {
                View view = this.itemView;
                int i10 = ViewToken.APM_VIEW_TOKEN;
                view.setTag(i10, "valid_view");
                Object parent = this.itemView.getParent();
                View view2 = parent instanceof View ? (View) parent : null;
                if (view2 != null) {
                    view2.setTag(i10, "valid_view");
                    lVar = l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
                throw null;
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
                throw null;
            }
        }
    }

    public final boolean isStaggered() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1248508031") ? ((Boolean) iSurgeon.surgeon$dispatch("1248508031", new Object[]{this})).booleanValue() : this.f7048a;
    }

    public final void setStaggered(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1252274449")) {
            iSurgeon.surgeon$dispatch("1252274449", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f7048a = z10;
        }
    }
}
