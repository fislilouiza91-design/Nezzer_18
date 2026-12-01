package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.render.AHEAdapterDelegate;
import com.aliexpress.anc.core.container.render.UltronAHEAdapterDelegate;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.model.IDMEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuAHEAdapterDelegate extends UltronAHEAdapterDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.ahe.android.hybridengine.x0 m;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuAHEAdapterDelegate$AncSkuAHEViewHolder;", "Lcom/aliexpress/anc/core/container/render/UltronAHEAdapterDelegate$Holder;", "Lcom/aliexpress/anc/core/container/render/UltronAHEAdapterDelegate;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class AncSkuAHEViewHolder extends UltronAHEAdapterDelegate.Holder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final com.ahe.android.hybridengine.x0 p;

        @Nullable
        public IGalaxyComponent q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AncSkuAHEViewHolder(@NotNull AISkuAHEAdapterDelegate aISkuAHEAdapterDelegate, @NotNull FrameLayout frameLayout, @NotNull com.ahe.android.hybridengine.x0 x0Var, WeakHashMap weakHashMap) {
            super(aISkuAHEAdapterDelegate, frameLayout, aISkuAHEAdapterDelegate, weakHashMap);
            kotlin.jvm.internal.i.f(x0Var, "mEngineRouter");
            kotlin.jvm.internal.i.f(weakHashMap, "boundViews");
            this.p = x0Var;
        }

        public static void r0(IGalaxyComponent iGalaxyComponent, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-483816501")) {
                iSurgeon.surgeon$dispatch("-483816501", new Object[]{iGalaxyComponent, view});
            } else {
                pe0.c.e(view.getContext(), (me0.b) null, iGalaxyComponent);
            }
        }

        @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate.AHEHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder
        public final void bind(@Nullable dt.a aVar, int i, @Nullable List<? extends Object> list) {
            Map<String, List<IDMEvent>> eventMap;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-657572425")) {
                iSurgeon.surgeon$dispatch("-657572425", new Object[]{this, aVar, Integer.valueOf(i), list});
                return;
            }
            if (aVar instanceof com.aliexpress.android.moduleaisku.viewmodel.a) {
                IGalaxyComponent data = ((com.aliexpress.android.moduleaisku.viewmodel.a) aVar).getData();
                this.q = data;
                if (data.getEventMap() != null && (eventMap = data.getEventMap()) != null && eventMap.containsKey("action")) {
                    ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new com.alibaba.global.payment.ui.viewholder2.a(data, 3));
                }
            }
            super.bind(aVar, i, list);
        }

        @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
        public final void onVisibleChanged(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2041928633")) {
                iSurgeon.surgeon$dispatch("2041928633", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            super.onVisibleChanged(z);
            if (z) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-773384690")) {
                    iSurgeon2.surgeon$dispatch("-773384690", new Object[]{this});
                    return;
                }
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2108750738")) {
                iSurgeon3.surgeon$dispatch("2108750738", new Object[]{this});
            }
        }

        @Override // com.aliexpress.anc.core.container.render.UltronAHEAdapterDelegate.Holder
        public final void p0(@NotNull AHERootView aHERootView, @Nullable JSONObject jSONObject) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1498543122")) {
                iSurgeon.surgeon$dispatch("-1498543122", new Object[]{this, aHERootView, jSONObject});
                return;
            }
            kotlin.jvm.internal.i.f(aHERootView, "aheRootView");
            HashMap map = new HashMap();
            map.put("DinamicXComponent", this.q);
            qe0.c cVar = new qe0.c(map);
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            try {
                obj = Result.constructor-impl(jSONObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            this.p.r(context, (JSONObject) obj, aHERootView, o6.d.f(), o6.d.e(), cVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuAHEAdapterDelegate(@NotNull com.ahe.android.hybridengine.x0 x0Var) {
        super(x0Var, null);
        kotlin.jvm.internal.i.f(x0Var, "engineRouter");
        this.m = x0Var;
    }

    @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate
    public final boolean v(@NotNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "591713749")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("591713749", new Object[]{this, iAncItemModel})).booleanValue();
        }
        kotlin.jvm.internal.i.f(iAncItemModel, "viewModel");
        if ((iAncItemModel instanceof jt.b) && kotlin.jvm.internal.i.a(((jt.b) iAncItemModel).getData().getEngineType(), IGlobalHouyiService.Constant.TYPE_AHE)) {
            return true;
        }
        return super.v(iAncItemModel);
    }

    @Override // com.aliexpress.anc.core.container.render.UltronAHEAdapterDelegate, com.aliexpress.anc.core.container.render.AHEAdapterDelegate
    @NotNull
    public final AHEAdapterDelegate.AHEHolder w(@NotNull FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1493352951") ? (AHEAdapterDelegate.AHEHolder) iSurgeon.surgeon$dispatch("-1493352951", new Object[]{this, frameLayout}) : new AncSkuAHEViewHolder(this, frameLayout, this.m, A());
    }

    @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate
    @NotNull
    public final String y(@NotNull IAncItemModel iAncItemModel) {
        JSONObject engineInfo;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1987788624")) {
            return (String) iSurgeon.surgeon$dispatch("-1987788624", new Object[]{this, iAncItemModel});
        }
        kotlin.jvm.internal.i.f(iAncItemModel, "viewModel");
        if (iAncItemModel instanceof jt.b) {
            jt.b bVar = (jt.b) iAncItemModel;
            if (kotlin.jvm.internal.i.a(bVar.getData().getEngineType(), IGlobalHouyiService.Constant.TYPE_AHE) && (engineInfo = bVar.getData().getEngineInfo()) != null && (string = engineInfo.getString("compName")) != null && string.length() > 0) {
                JSONObject engineInfo2 = bVar.getData().getEngineInfo();
                String string2 = engineInfo2 != null ? engineInfo2.getString("compName") : null;
                return string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
            }
        }
        return super.y(iAncItemModel);
    }
}
