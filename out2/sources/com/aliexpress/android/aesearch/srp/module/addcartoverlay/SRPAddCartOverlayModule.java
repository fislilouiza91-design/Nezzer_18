package com.aliexpress.android.aesearch.srp.module.addcartoverlay;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aesearch.common.addcartoverlay.repo.AddCartOverlayFatigueRepoImpl;
import com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder;
import com.aliexpress.android.aesearch.srp.page.SearchPageViewModel;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import j00.c;
import j00.d;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pz.b;
import z10.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SRPAddCartOverlayModule extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public com.aliexpress.android.aesearch.common.addcartoverlay.c d;

    @Nullable
    public a e;

    @Nullable
    public SearchPageViewModel f;

    @Nullable
    public ANCContainerView g;

    @NotNull
    public final String c = "addcart_overlay";

    @NotNull
    public final e h = f.b(new kv1.a<com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a>() { // from class: com.aliexpress.android.aesearch.srp.module.addcartoverlay.SRPAddCartOverlayModule$addCartOverlayUseCase$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r8v0, types: [com.aliexpress.android.aesearch.srp.module.addcartoverlay.SRPAddCartOverlayModule$addCartOverlayUseCase$2$3] */
        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a m472invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2086622026")) {
                return (com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a) iSurgeon.surgeon$dispatch("2086622026", new Object[]{this});
            }
            AddCartOverlayFatigueRepoImpl addCartOverlayFatigueRepoImpl = new AddCartOverlayFatigueRepoImpl("21006");
            String strC = addCartOverlayFatigueRepoImpl.c();
            final SRPAddCartOverlayModule sRPAddCartOverlayModule = this.this$0;
            kv1.a<Integer> aVar = new kv1.a<Integer>() { // from class: com.aliexpress.android.aesearch.srp.module.addcartoverlay.SRPAddCartOverlayModule$addCartOverlayUseCase$2.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Integer m473invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1743792566")) {
                        return (Integer) iSurgeon2.surgeon$dispatch("1743792566", new Object[]{this});
                    }
                    SearchPageViewModel searchPageViewModel = sRPAddCartOverlayModule.f;
                    return Integer.valueOf(searchPageViewModel != null ? searchPageViewModel.Z0() : 1);
                }
            };
            final SRPAddCartOverlayModule sRPAddCartOverlayModule2 = this.this$0;
            kv1.a<JSONObject> aVar2 = new kv1.a<JSONObject>() { // from class: com.aliexpress.android.aesearch.srp.module.addcartoverlay.SRPAddCartOverlayModule$addCartOverlayUseCase$2.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final JSONObject m474invoke() {
                    fy.a aVarH1;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1315993806")) {
                        return (JSONObject) iSurgeon2.surgeon$dispatch("1315993806", new Object[]{this});
                    }
                    SearchPageViewModel searchPageViewModel = sRPAddCartOverlayModule2.f;
                    if (searchPageViewModel == null || (aVarH1 = searchPageViewModel.h1()) == null) {
                        return null;
                    }
                    return aVarH1.e();
                }
            };
            final SRPAddCartOverlayModule sRPAddCartOverlayModule3 = this.this$0;
            ?? r8 = new kv1.a<JSONObject>() { // from class: com.aliexpress.android.aesearch.srp.module.addcartoverlay.SRPAddCartOverlayModule$addCartOverlayUseCase$2.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final JSONObject m475invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "291299885")) {
                        return (JSONObject) iSurgeon2.surgeon$dispatch("291299885", new Object[]{this});
                    }
                    SearchPageViewModel searchPageViewModel = sRPAddCartOverlayModule3.f;
                    if (searchPageViewModel != null) {
                        return searchPageViewModel.c1();
                    }
                    return null;
                }
            };
            final SRPAddCartOverlayModule sRPAddCartOverlayModule4 = this.this$0;
            return new com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a("21006", "mainSearch", addCartOverlayFatigueRepoImpl, strC, aVar, aVar2, r8, new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.aesearch.srp.module.addcartoverlay.SRPAddCartOverlayModule$addCartOverlayUseCase$2.4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                public final Map<String, String> invoke() {
                    Map<String, String> mapV0;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "494810529")) {
                        return (Map) iSurgeon2.surgeon$dispatch("494810529", new Object[]{this});
                    }
                    SearchPageViewModel searchPageViewModel = sRPAddCartOverlayModule4.f;
                    return (searchPageViewModel == null || (mapV0 = searchPageViewModel.V0()) == null) ? i0.e() : mapV0;
                }
            }, new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.srp.module.addcartoverlay.SRPAddCartOverlayModule$addCartOverlayUseCase$2.5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final String invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "928509493") ? (String) iSurgeon2.surgeon$dispatch("928509493", new Object[]{this}) : j.a.d();
                }
            }, 4);
        }
    });

    public static void p(SRPAddCartOverlayModule sRPAddCartOverlayModule, EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593720745")) {
            iSurgeon.surgeon$dispatch("-1593720745", new Object[]{sRPAddCartOverlayModule, eventBean});
            return;
        }
        i.f(sRPAddCartOverlayModule, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-29081038")) {
            iSurgeon2.surgeon$dispatch("-29081038", new Object[]{sRPAddCartOverlayModule, eventBean});
            return;
        }
        Object object = eventBean != null ? eventBean.getObject() : null;
        JSONObject jSONObject = object instanceof JSONObject ? (JSONObject) object : null;
        if (jSONObject == null) {
            return;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("itemIds");
        String string = jSONArray != null ? jSONArray.getString(0) : null;
        if (string == null) {
            return;
        }
        sRPAddCartOverlayModule.q().g(string);
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "961896076") ? (String) iSurgeon.surgeon$dispatch("961896076", new Object[]{this}) : this.c;
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [com.aliexpress.android.aesearch.srp.module.addcartoverlay.a, com.aliexpress.service.eventcenter.a] */
    @Override // j00.c
    public final void f(@NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-681570400")) {
            iSurgeon.surgeon$dispatch("-681570400", new Object[]{this, dVar});
            return;
        }
        this.f = (SearchPageViewModel) new z0(dVar.c()).a(SearchPageViewModel.class);
        Object objFindViewById = dVar.d().findViewById(2131362220);
        this.g = objFindViewById instanceof ANCContainerView ? (ANCContainerView) objFindViewById : null;
        this.d = new com.aliexpress.android.aesearch.common.addcartoverlay.c(dVar.a());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "483594784")) {
            iSurgeon2.surgeon$dispatch("483594784", new Object[]{this});
        } else {
            ?? r7 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.android.aesearch.srp.module.addcartoverlay.a
                public final void onEventHandler(EventBean eventBean) {
                    SRPAddCartOverlayModule.p(this.a, eventBean);
                }
            };
            this.e = r7;
            try {
                EventCenter.b().e((com.aliexpress.service.eventcenter.a) r7, new EventType[]{EventType.build("ShopCartEvent", SecExceptionCode.SEC_ERROR_INIT_DECODESO_FAIL, EventType.ThreadMode.MainThread)});
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-660708040")) {
            iSurgeon3.surgeon$dispatch("-660708040", new Object[]{this});
        } else {
            o("event_trigger_add_cart_overlay", new kv1.l<pz.a, l>() { // from class: com.aliexpress.android.aesearch.srp.module.addcartoverlay.SRPAddCartOverlayModule$subscribeTrigger$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((pz.a) obj);
                    return l.a;
                }

                public final void invoke(@Nullable pz.a aVar) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-679405543")) {
                        iSurgeon4.surgeon$dispatch("-679405543", new Object[]{this, aVar});
                    } else {
                        if (aVar == null) {
                            return;
                        }
                        this.this$0.r(aVar.a(), aVar.b());
                    }
                }
            });
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1619441099")) {
            iSurgeon4.surgeon$dispatch("1619441099", new Object[]{this});
        } else {
            o("event_add_cart_signal_clear", new kv1.l<b, l>() { // from class: com.aliexpress.android.aesearch.srp.module.addcartoverlay.SRPAddCartOverlayModule$subscribeSignalClear$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((b) obj);
                    return l.a;
                }

                public final void invoke(@Nullable b bVar) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "1126496915")) {
                        iSurgeon5.surgeon$dispatch("1126496915", new Object[]{this, bVar});
                    } else {
                        this.this$0.q().g(null);
                    }
                }
            });
        }
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112647177")) {
            iSurgeon.surgeon$dispatch("112647177", new Object[]{this});
            return;
        }
        try {
            EventCenter.b().f(this.e);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        this.e = null;
        com.aliexpress.android.aesearch.common.addcartoverlay.c cVar = this.d;
        if (cVar != null) {
            cVar.e();
        }
        this.d = null;
        this.f = null;
        this.g = null;
    }

    @Override // j00.c
    public final void i() {
        String strB;
        com.aliexpress.android.aesearch.common.addcartoverlay.c cVar;
        ANCContainerView aNCContainerView;
        RecyclerView recyclerView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "354163610")) {
            iSurgeon.surgeon$dispatch("354163610", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-461516231")) {
            iSurgeon2.surgeon$dispatch("-461516231", new Object[]{this});
            return;
        }
        com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a aVarQ = q();
        jx.b bVarC = aVarQ.c();
        if (bVarC == null || (strB = aVarQ.b()) == null || !strB.equals(bVarC.c()) || (cVar = this.d) == null || (aNCContainerView = this.g) == null || (recyclerView = aNCContainerView.getRecyclerView()) == null || (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(bVarC.b())) == null) {
            return;
        }
        View view = viewHolderFindViewHolderForAdapterPosition.itemView;
        i.e(view, "holder.itemView");
        if (view.isShown()) {
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            aVarQ.f();
            aVarQ.g(null);
            aVarQ.a();
            ItemAHEFloorHolder itemAHEFloorHolder = viewHolderFindViewHolderForAdapterPosition instanceof ItemAHEFloorHolder ? (ItemAHEFloorHolder) viewHolderFindViewHolderForAdapterPosition : null;
            cVar.i(viewGroup, view, bVarC, itemAHEFloorHolder != null ? itemAHEFloorHolder.Y() : null);
        }
    }

    @Override // j00.c
    public final void m(@Nullable wx.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-521027891")) {
            iSurgeon.surgeon$dispatch("-521027891", new Object[]{this, bVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1022481084")) {
            iSurgeon2.surgeon$dispatch("1022481084", new Object[]{this});
        } else {
            q().a();
            q().g(null);
        }
    }

    public final com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1981001870") ? (com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a) iSurgeon.surgeon$dispatch("-1981001870", new Object[]{this}) : (com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a) this.h.getValue();
    }

    public final void r(@Nullable JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar) {
        ANCContainerView aNCContainerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-830004325")) {
            iSurgeon.surgeon$dispatch("-830004325", new Object[]{this, dVar, jSONObject});
            return;
        }
        i.f(dVar, "vm");
        JSONObject jSONObjectY0 = dVar.y0();
        if (jSONObjectY0 == null) {
            return;
        }
        String strH1 = dVar.h1();
        if (strH1.length() == 0 || (aNCContainerView = this.g) == null) {
            return;
        }
        int dataPositionByModel = aNCContainerView.getDataPositionByModel(dVar);
        RecyclerView.ViewHolder viewHolderByModel = aNCContainerView.getViewHolderByModel(dVar);
        BaseViewHolder baseViewHolder = viewHolderByModel instanceof BaseViewHolder ? (BaseViewHolder) viewHolderByModel : null;
        if (baseViewHolder != null) {
            com.aliexpress.android.aesearch.common.addcartoverlay.usecase.a.i(q(), new jx.e(strH1, baseViewHolder.getSectionPosition(), dataPositionByModel, jSONObjectY0, jSONObject));
        }
    }
}
