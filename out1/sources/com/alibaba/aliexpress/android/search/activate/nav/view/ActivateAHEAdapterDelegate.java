package com.alibaba.aliexpress.android.search.activate.nav.view;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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
import com.aliexpress.component.ahe.ext.e;
import com.aliexpress.component.ahe.ext.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import mt.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ActivateAHEAdapterDelegate extends AHEAdapterDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final x0 f6708k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public com.aliexpress.component.ahe.event.a f6709l;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0096\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/activate/nav/view/ActivateAHEAdapterDelegate$ActivateAHEExtFloorHolder;", "Lcom/aliexpress/anc/core/container/render/AHEAdapterDelegate$AHEHolder;", "module-search-activate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public class ActivateAHEExtFloorHolder extends AHEAdapterDelegate.AHEHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        public final com.aliexpress.component.ahe.event.a f6710k;

        public static final class a implements d {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final boolean g() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1232961470")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1232961470", new Object[]{this})).booleanValue();
                }
                return false;
            }

            public final void h(boolean z10) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-552888720")) {
                    iSurgeon.surgeon$dispatch("-552888720", new Object[]{this, Boolean.valueOf(z10)});
                }
            }

            public final void i(@NotNull ViewGroup viewGroup, @NotNull JSONObject jSONObject) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "585187789")) {
                    iSurgeon.surgeon$dispatch("585187789", new Object[]{this, viewGroup, jSONObject});
                } else {
                    i.f(viewGroup, "root");
                }
            }

            public final boolean isSnapShot() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-940379589")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-940379589", new Object[]{this})).booleanValue();
                }
                return false;
            }

            public final void j(boolean z10) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1115038187")) {
                    iSurgeon.surgeon$dispatch("-1115038187", new Object[]{this, Boolean.valueOf(z10)});
                }
            }

            public final void k() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-854149512")) {
                    iSurgeon.surgeon$dispatch("-854149512", new Object[]{this});
                }
            }

            public final void l() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1642116602")) {
                    iSurgeon.surgeon$dispatch("1642116602", new Object[]{this});
                }
            }

            public final void m() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-504140437")) {
                    iSurgeon.surgeon$dispatch("-504140437", new Object[]{this});
                }
            }
        }

        @JvmOverloads
        public ActivateAHEExtFloorHolder(@NotNull FrameLayout frameLayout, @Nullable ActivateAHEAdapterDelegate activateAHEAdapterDelegate, com.aliexpress.component.ahe.event.a aVar) {
            super(frameLayout, activateAHEAdapterDelegate);
            this.f6710k = aVar;
        }

        public static void p0(ActivateAHEExtFloorHolder activateAHEExtFloorHolder, ActivateAHEAdapterDelegate activateAHEAdapterDelegate) {
            AHEngine aHEngineH;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1893865407")) {
                iSurgeon.surgeon$dispatch("-1893865407", new Object[]{activateAHEExtFloorHolder, activateAHEAdapterDelegate});
                return;
            }
            i.f(activateAHEAdapterDelegate, "this$1");
            if (!f.a(activateAHEExtFloorHolder.itemView, e.a.a()) || (aHEngineH = activateAHEAdapterDelegate.f6708k.h()) == null) {
                return;
            }
            aHEngineH.F(activateAHEExtFloorHolder.U());
        }

        public final void S(@NotNull AHERootView aHERootView, @Nullable IAncItemModel iAncItemModel, int i10, @Nullable List<? extends Object> list) {
            AHEngine aHEngineH;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-350520252")) {
                iSurgeon.surgeon$dispatch("-350520252", new Object[]{this, aHERootView, iAncItemModel, Integer.valueOf(i10), list});
                return;
            }
            i.f(aHERootView, "aheRootView");
            Object data = iAncItemModel != null ? iAncItemModel.getData() : null;
            JSONObject jSONObject = data instanceof JSONObject ? (JSONObject) data : null;
            if (jSONObject != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-723263358")) {
                    iSurgeon2.surgeon$dispatch("-723263358", new Object[]{this, aHERootView, jSONObject});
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
            return InstrumentAPI.support(iSurgeon, "739654082") ? (d) iSurgeon.surgeon$dispatch("739654082", new Object[]{this}) : new a();
        }

        @Nullable
        public final r0 d0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1821651835") ? (r0) iSurgeon.surgeon$dispatch("1821651835", new Object[]{this}) : this.f6710k;
        }

        public final void onViewWillAppear() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-254639579")) {
                iSurgeon.surgeon$dispatch("-254639579", new Object[]{this});
            } else {
                super/*com.aliexpress.anc.adapter.base.AbstractANCViewHolder*/.onViewWillAppear();
                this.itemView.post(new com.alibaba.aliexpress.android.search.activate.nav.view.a(this, ActivateAHEAdapterDelegate.this, 0));
            }
        }

        public final void onViewWillDisappear() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1767175789")) {
                iSurgeon.surgeon$dispatch("1767175789", new Object[]{this});
                return;
            }
            super/*com.aliexpress.anc.adapter.base.AbstractANCViewHolder*/.onViewWillDisappear();
            AHEngine aHEngineH = ActivateAHEAdapterDelegate.this.f6708k.h();
            if (aHEngineH != null) {
                aHEngineH.H(U());
            }
        }

        public final void onVisibleChanged(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "777211813")) {
                iSurgeon.surgeon$dispatch("777211813", new Object[]{this, Boolean.valueOf(z10)});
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivateAHEAdapterDelegate(@NotNull x0 x0Var) {
        super(x0Var);
        i.f(x0Var, "engineRouter");
        this.f6708k = x0Var;
    }

    public final void A(@Nullable com.aliexpress.component.ahe.event.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "650955174")) {
            iSurgeon.surgeon$dispatch("650955174", new Object[]{this, aVar});
        } else {
            this.f6709l = aVar;
        }
    }

    @NotNull
    public final AHEAdapterDelegate.AHEHolder w(@NotNull FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "113350295") ? (AHEAdapterDelegate.AHEHolder) iSurgeon.surgeon$dispatch("113350295", new Object[]{this, frameLayout}) : new ActivateAHEExtFloorHolder(frameLayout, this, this.f6709l);
    }
}
