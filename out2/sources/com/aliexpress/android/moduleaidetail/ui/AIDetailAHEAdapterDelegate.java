package com.aliexpress.android.moduleaidetail.ui;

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
public final class AIDetailAHEAdapterDelegate extends UltronAHEAdapterDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.ahe.android.hybridengine.x0 m;

    @NotNull
    public final j50.a n;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/AIDetailAHEAdapterDelegate$AIDetailAHEHolder;", "Lcom/aliexpress/anc/core/container/render/UltronAHEAdapterDelegate$Holder;", "Lcom/aliexpress/anc/core/container/render/UltronAHEAdapterDelegate;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class AIDetailAHEHolder extends UltronAHEAdapterDelegate.Holder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final j50.a p;

        @NotNull
        public final com.ahe.android.hybridengine.x0 q;

        @Nullable
        public IGalaxyComponent r;

        @NotNull
        public final e60.a s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AIDetailAHEHolder(@NotNull AIDetailAHEAdapterDelegate aIDetailAHEAdapterDelegate, @NotNull FrameLayout frameLayout, @NotNull j50.a aVar, @NotNull com.ahe.android.hybridengine.x0 x0Var, WeakHashMap weakHashMap) {
            super(aIDetailAHEAdapterDelegate, frameLayout, aIDetailAHEAdapterDelegate, weakHashMap);
            kotlin.jvm.internal.i.f(aVar, "tracker");
            kotlin.jvm.internal.i.f(x0Var, "mEngineRouter");
            kotlin.jvm.internal.i.f(weakHashMap, "boundViews");
            this.p = aVar;
            this.q = x0Var;
            e60.a aVar2 = new e60.a();
            aVar2.c = -1L;
            this.s = aVar2;
        }

        public static void r0(IGalaxyComponent iGalaxyComponent, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-296470147")) {
                iSurgeon.surgeon$dispatch("-296470147", new Object[]{iGalaxyComponent, view});
            } else {
                pe0.c.e(view.getContext(), new b50.a(), iGalaxyComponent);
            }
        }

        @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate.AHEHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder
        public final void bind(@Nullable dt.a aVar, int i, @Nullable List<? extends Object> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1067431818")) {
                iSurgeon.surgeon$dispatch("1067431818", new Object[]{this, aVar, Integer.valueOf(i), list});
                return;
            }
            if (aVar instanceof a) {
                IGalaxyComponent data = ((a) aVar).getData();
                this.r = data;
                Map<String, List<IDMEvent>> eventMap = data.getEventMap();
                if (eventMap != null && eventMap.containsKey("action")) {
                    ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new com.aliexpress.android.aesearch.recommend.module.tabbar.b(data, 1));
                }
            }
            super.bind(aVar, i, list);
        }

        @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
        public final void onVisibleChanged(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1585518708")) {
                iSurgeon.surgeon$dispatch("-1585518708", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            super.onVisibleChanged(z);
            j50.a aVar = this.p;
            if (z) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1934177")) {
                    iSurgeon2.surgeon$dispatch("1934177", new Object[]{this});
                    return;
                } else {
                    aVar.a(this.r, true);
                    return;
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-134127579")) {
                iSurgeon3.surgeon$dispatch("-134127579", new Object[]{this});
            } else {
                aVar.a(this.r, false);
            }
        }

        @Override // com.aliexpress.anc.core.container.render.UltronAHEAdapterDelegate.Holder
        public final void p0(@NotNull AHERootView aHERootView, @Nullable JSONObject jSONObject) {
            AHERootView aHERootView2;
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-319577285")) {
                iSurgeon.surgeon$dispatch("-319577285", new Object[]{this, aHERootView, jSONObject});
                return;
            }
            kotlin.jvm.internal.i.f(aHERootView, "aheRootView");
            JSONObject jSONObject2 = jSONObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
            e60.a.C0105a c0105a = e60.a.d;
            boolean zB = c0105a.b();
            String strD = zB ? c0105a.d(jSONObject2) : null;
            e60.a aVar = this.s;
            if (zB && aVar.b(aHERootView, strD)) {
                return;
            }
            HashMap map = new HashMap();
            map.put("DinamicXComponent", this.r);
            try {
                aHERootView2 = aHERootView;
                try {
                    obj = Result.constructor-impl(this.q.r(((RecyclerView.ViewHolder) this).itemView.getContext(), jSONObject2, aHERootView2, o6.d.f(), o6.d.e(), new qe0.c(map)));
                } catch (Throwable th) {
                    th = th;
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
            } catch (Throwable th2) {
                th = th2;
                aHERootView2 = aHERootView;
            }
            if (Result.isSuccess-impl(obj)) {
                com.ahe.android.hybridengine.f0 f0Var = (com.ahe.android.hybridengine.f0) obj;
                if (f0Var == null || !f0Var.c()) {
                    aVar.a(aHERootView2, strD);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIDetailAHEAdapterDelegate(@NotNull com.ahe.android.hybridengine.x0 x0Var, @NotNull j50.a aVar) {
        super(x0Var, null);
        kotlin.jvm.internal.i.f(aVar, "tracker");
        this.m = x0Var;
        this.n = aVar;
    }

    @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate
    public final boolean v(@NotNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1400499521")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1400499521", new Object[]{this, iAncItemModel})).booleanValue();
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
        return InstrumentAPI.support(iSurgeon, "902959199") ? (AHEAdapterDelegate.AHEHolder) iSurgeon.surgeon$dispatch("902959199", new Object[]{this, frameLayout}) : new AIDetailAHEHolder(this, frameLayout, this.n, this.m, A());
    }

    @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate
    @NotNull
    public final String y(@NotNull IAncItemModel iAncItemModel) {
        JSONObject engineInfo;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-569598842")) {
            return (String) iSurgeon.surgeon$dispatch("-569598842", new Object[]{this, iAncItemModel});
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
