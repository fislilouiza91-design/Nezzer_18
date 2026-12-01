package vy;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aesearch.common.addcartoverlay.c;
import com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder;
import com.aliexpress.android.aesearch.common.floor.product.d;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends ly.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RcmdTabPageViewModel b;

    @Nullable
    public c c;

    @Nullable
    public a d;

    public b(@NotNull RcmdTabPageViewModel rcmdTabPageViewModel) {
        i.f(rcmdTabPageViewModel, "viewModel");
        this.b = rcmdTabPageViewModel;
    }

    public static void j(b bVar, EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "731440306")) {
            iSurgeon.surgeon$dispatch("731440306", new Object[]{bVar, eventBean});
            return;
        }
        i.f(bVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1079612114")) {
            iSurgeon2.surgeon$dispatch("-1079612114", new Object[]{bVar, eventBean});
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
        bVar.b.Y1(string);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [com.aliexpress.service.eventcenter.a, vy.a] */
    @Override // ly.a
    public final void d(@NotNull ly.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322436336")) {
            iSurgeon.surgeon$dispatch("-322436336", new Object[]{this, bVar});
            return;
        }
        this.c = new c(bVar.a());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-695665500")) {
            iSurgeon2.surgeon$dispatch("-695665500", new Object[]{this});
            return;
        }
        ?? r7 = new com.aliexpress.service.eventcenter.a() { // from class: vy.a
            public final void onEventHandler(EventBean eventBean) {
                b.j(this.a, eventBean);
            }
        };
        this.d = r7;
        try {
            EventCenter.b().e((com.aliexpress.service.eventcenter.a) r7, new EventType[]{EventType.build("ShopCartEvent", SecExceptionCode.SEC_ERROR_INIT_DECODESO_FAIL, EventType.ThreadMode.MainThread)});
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // ly.a
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1494762099")) {
            iSurgeon.surgeon$dispatch("-1494762099", new Object[]{this});
            return;
        }
        try {
            EventCenter.b().f(this.d);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        this.d = null;
        c cVar = this.c;
        if (cVar != null) {
            cVar.e();
        }
        this.c = null;
    }

    @Override // ly.a
    public final void g() {
        c cVar;
        ly.b bVarC;
        RecyclerView recyclerViewD;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440859030")) {
            iSurgeon.surgeon$dispatch("440859030", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-520843843")) {
            iSurgeon2.surgeon$dispatch("-520843843", new Object[]{this});
            return;
        }
        RcmdTabPageViewModel rcmdTabPageViewModel = this.b;
        jx.b bVarU1 = rcmdTabPageViewModel.U1();
        if (bVarU1 == null || (cVar = this.c) == null || (bVarC = c()) == null || (recyclerViewD = bVarC.d()) == null || (viewHolderFindViewHolderForAdapterPosition = recyclerViewD.findViewHolderForAdapterPosition(bVarU1.b())) == null) {
            return;
        }
        View view = viewHolderFindViewHolderForAdapterPosition.itemView;
        i.e(view, "holder.itemView");
        if (view.isShown()) {
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            rcmdTabPageViewModel.M1();
            rcmdTabPageViewModel.d1();
            ItemAHEFloorHolder itemAHEFloorHolder = viewHolderFindViewHolderForAdapterPosition instanceof ItemAHEFloorHolder ? (ItemAHEFloorHolder) viewHolderFindViewHolderForAdapterPosition : null;
            cVar.i(viewGroup, view, bVarU1, itemAHEFloorHolder != null ? itemAHEFloorHolder.Y() : null);
        }
    }

    public final void k(@NotNull JSONObject jSONObject, @NotNull d dVar) {
        ly.b bVarC;
        ANCContainerView aNCContainerViewB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-144066153")) {
            iSurgeon.surgeon$dispatch("-144066153", new Object[]{this, dVar, jSONObject});
            return;
        }
        JSONObject jSONObjectY0 = dVar.y0();
        if (jSONObjectY0 == null) {
            return;
        }
        String strH1 = dVar.h1();
        if (strH1.length() == 0 || (bVarC = c()) == null || (aNCContainerViewB = bVarC.b()) == null) {
            return;
        }
        int dataPositionByModel = aNCContainerViewB.getDataPositionByModel(dVar);
        RecyclerView.ViewHolder viewHolderByModel = aNCContainerViewB.getViewHolderByModel(dVar);
        BaseViewHolder baseViewHolder = viewHolderByModel instanceof BaseViewHolder ? (BaseViewHolder) viewHolderByModel : null;
        if (baseViewHolder != null) {
            this.b.u2(strH1, baseViewHolder.getSectionPosition(), dataPositionByModel, jSONObjectY0, jSONObject.getJSONObject("cardStatus"));
        }
    }
}
