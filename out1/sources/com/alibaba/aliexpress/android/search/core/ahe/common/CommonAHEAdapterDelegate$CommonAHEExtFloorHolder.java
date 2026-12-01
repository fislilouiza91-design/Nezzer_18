package com.alibaba.aliexpress.android.search.core.ahe.common;

import android.content.Context;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.r0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.render.AHEAdapterDelegate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import mt.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0096\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/alibaba/aliexpress/android/search/core/ahe/common/CommonAHEAdapterDelegate$CommonAHEExtFloorHolder", "Lcom/aliexpress/anc/core/container/render/AHEAdapterDelegate$AHEHolder;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class CommonAHEAdapterDelegate$CommonAHEExtFloorHolder extends AHEAdapterDelegate.AHEHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2146142685")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2146142685", new Object[]{this})).booleanValue();
            }
            return false;
        }

        public final void h(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-811611921")) {
                iSurgeon.surgeon$dispatch("-811611921", new Object[]{this, Boolean.valueOf(z10)});
            }
        }

        public final void i(@NotNull ViewGroup viewGroup, @NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "943620812")) {
                iSurgeon.surgeon$dispatch("943620812", new Object[]{this, viewGroup, jSONObject});
            } else {
                i.f(viewGroup, "root");
            }
        }

        public final boolean isSnapShot() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "266666140")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("266666140", new Object[]{this})).booleanValue();
            }
            return false;
        }

        public final void j(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-785262538")) {
                iSurgeon.surgeon$dispatch("-785262538", new Object[]{this, Boolean.valueOf(z10)});
            }
        }

        public final void k() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-379042505")) {
                iSurgeon.surgeon$dispatch("-379042505", new Object[]{this});
            }
        }

        public final void l() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "248297371")) {
                iSurgeon.surgeon$dispatch("248297371", new Object[]{this});
            }
        }

        public final void m() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1417321652")) {
                iSurgeon.surgeon$dispatch("-1417321652", new Object[]{this});
            }
        }
    }

    public static void p0(CommonAHEAdapterDelegate$CommonAHEExtFloorHolder commonAHEAdapterDelegate$CommonAHEExtFloorHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1803696104")) {
            iSurgeon.surgeon$dispatch("1803696104", new Object[]{commonAHEAdapterDelegate$CommonAHEExtFloorHolder, null});
        } else {
            i.f((Object) null, "this$1");
            throw null;
        }
    }

    public final void S(@NotNull AHERootView aHERootView, @Nullable IAncItemModel iAncItemModel, int i10, @Nullable List<? extends Object> list) {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2004941309")) {
            iSurgeon.surgeon$dispatch("-2004941309", new Object[]{this, aHERootView, iAncItemModel, Integer.valueOf(i10), list});
            return;
        }
        i.f(aHERootView, "aheRootView");
        Object data = iAncItemModel != null ? iAncItemModel.getData() : null;
        JSONObject jSONObject = data instanceof JSONObject ? (JSONObject) data : null;
        if (jSONObject != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "133488065")) {
                iSurgeon2.surgeon$dispatch("133488065", new Object[]{this, aHERootView, jSONObject});
                return;
            }
            AHERenderOptions aHERenderOptionsA = new AHERenderOptions.a().k(o6.d.f()).c(o6.d.e()).j(d0()).a();
            x0 x0VarM = Z().m();
            if (x0VarM == null || (aHEngineH = x0VarM.h()) == null) {
                return;
            }
            Context context = this.itemView.getContext();
            AHETemplateItem aHETemplateItem = aHERootView.getAHETemplateItem();
            Integer numW = W();
            aHEngineH.X(context, aHERootView, aHETemplateItem, jSONObject, numW != null ? numW.intValue() : -1, aHERenderOptionsA);
        }
    }

    @NotNull
    public final d c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1637327395") ? (d) iSurgeon.surgeon$dispatch("1637327395", new Object[]{this}) : new a();
    }

    @Nullable
    public final r0 d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1871986310")) {
            return (r0) iSurgeon.surgeon$dispatch("-1871986310", new Object[]{this});
        }
        return null;
    }

    public final void onViewWillAppear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1648398620")) {
            iSurgeon.surgeon$dispatch("-1648398620", new Object[]{this});
        } else {
            super/*com.aliexpress.anc.adapter.base.AbstractANCViewHolder*/.onViewWillAppear();
            this.itemView.post(new com.alibaba.aliexpress.android.search.core.ahe.common.a(this, 0));
        }
    }

    public final void onViewWillDisappear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-259564210")) {
            iSurgeon.surgeon$dispatch("-259564210", new Object[]{this});
        } else {
            super/*com.aliexpress.anc.adapter.base.AbstractANCViewHolder*/.onViewWillDisappear();
            throw null;
        }
    }

    public final void onVisibleChanged(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "520354502")) {
            iSurgeon.surgeon$dispatch("520354502", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        super/*com.aliexpress.anc.adapter.base.AbstractANCViewHolder*/.onVisibleChanged(z10);
        if (U() == null) {
            return;
        }
        if (!z10) {
            AHERootView aHERootViewU = U();
            i.c(aHERootViewU);
            n0(aHERootViewU, false);
        } else if (getVisibleRect() == null || !getVisibleRect().isEmpty()) {
            AHERootView aHERootViewU2 = U();
            i.c(aHERootViewU2);
            n0(aHERootViewU2, true);
        } else {
            AHERootView aHERootViewU3 = U();
            i.c(aHERootViewU3);
            n0(aHERootViewU3, false);
        }
    }
}
