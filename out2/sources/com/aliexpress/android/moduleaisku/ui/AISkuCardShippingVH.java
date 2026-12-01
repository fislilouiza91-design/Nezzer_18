package com.aliexpress.android.moduleaisku.ui;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.component.ship.service.IShippingService;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuCardShippingVH;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/l2;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuCardShippingVH extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.l2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RemoteImageView b;

    @NotNull
    public final AppCompatTextView c;

    @NotNull
    public final AppCompatTextView d;

    @NotNull
    public final LinearLayout e;
    public com.aliexpress.android.moduleaisku.viewmodel.l2 f;
    public androidx.lifecycle.x g;

    @NotNull
    public final Activity h;

    @NotNull
    public final kotlin.e i;
    public boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuCardShippingVH(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        super(view, wVar);
        kotlin.jvm.internal.i.f(wVar, "skuTracker");
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364263);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.iv_icon)");
        this.b = remoteImageViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131368062);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "itemView.findViewById(R.id.tv_title)");
        this.c = appCompatTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById2 = view.findViewById(2131367562);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById2, "itemView.findViewById(R.id.tv_locate_icon)");
        this.d = appCompatTextViewFindViewById2;
        View viewFindViewById = view.findViewById(2131366605);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.sv_scroll_container)");
        View viewFindViewById2 = view.findViewById(2131364619);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.ll_card_container)");
        this.e = (LinearLayout) viewFindViewById2;
        Context context = view.getContext();
        kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
        this.h = (Activity) context;
        this.i = kotlin.f.b(new kv1.a<IShippingService>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuCardShippingVH$shippingService$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final IShippingService m784invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-347307522") ? (IShippingService) iSurgeon.surgeon$dispatch("-347307522", new Object[]{this}) : (IShippingService) com.alibaba.droid.ripper.c.getServiceInstance(IShippingService.class);
            }
        });
    }

    public static void T(AISkuCardShippingVH aISkuCardShippingVH, com.aliexpress.android.moduleaisku.viewmodel.l2 l2Var, List list) {
        List list2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1622741405")) {
            iSurgeon.surgeon$dispatch("1622741405", new Object[]{aISkuCardShippingVH, l2Var, list});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuCardShippingVH, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "650801161")) {
            iSurgeon2.surgeon$dispatch("650801161", new Object[]{aISkuCardShippingVH, list, l2Var});
            return;
        }
        aISkuCardShippingVH.j = false;
        if ((l2Var != null && l2Var.V0()) || (list2 = list) == null || list2.isEmpty()) {
            return;
        }
        LinearLayout linearLayout = aISkuCardShippingVH.e;
        linearLayout.removeAllViews();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) it.next();
            if (selectedShippingInfo != null) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                IShippingService iShippingService = InstrumentAPI.support(iSurgeon3, "-564420570") ? (IShippingService) iSurgeon3.surgeon$dispatch("-564420570", new Object[]{aISkuCardShippingVH}) : (IShippingService) aISkuCardShippingVH.i.getValue();
                Context context = ((RecyclerView.ViewHolder) aISkuCardShippingVH).itemView.getContext();
                kotlin.jvm.internal.i.e(context, "itemView.context");
                he0.b shippingViewEngine = iShippingService.getShippingViewEngine(context, 1, new i());
                View viewInflate = LayoutInflater.from(((RecyclerView.ViewHolder) aISkuCardShippingVH).itemView.getContext()).inflate(2131558716, (ViewGroup) null, false);
                if (selectedShippingInfo.getUnreachable()) {
                    aISkuCardShippingVH.j = true;
                    viewInflate.setLayoutParams(new LinearLayout.LayoutParams(com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) aISkuCardShippingVH).itemView.getContext()) - com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) aISkuCardShippingVH).itemView.getContext(), 24.0f), -2));
                } else {
                    viewInflate.setLayoutParams(new LinearLayout.LayoutParams(com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) aISkuCardShippingVH).itemView.getContext(), 270.0f), -1));
                }
                FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(2131363546);
                frameLayout.removeAllViews();
                View viewE = shippingViewEngine.e();
                if (viewE != null) {
                    viewE.setBackground(null);
                    frameLayout.addView(viewE);
                }
                if (((RecyclerView.ViewHolder) aISkuCardShippingVH).itemView.getVisibility() == 0) {
                    shippingViewEngine.d(selectedShippingInfo);
                }
                linearLayout.addView(viewInflate);
            }
        }
        com.aliexpress.android.moduleaisku.viewmodel.l2 l2Var2 = aISkuCardShippingVH.f;
        if (l2Var2 != null) {
            l2Var2.W0((SelectedShippingInfo) kotlin.collections.y.I(list));
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public static void U(AISkuCardShippingVH aISkuCardShippingVH, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1095000770")) {
            iSurgeon.surgeon$dispatch("1095000770", new Object[]{aISkuCardShippingVH, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuCardShippingVH, "this$0");
        com.aliexpress.android.moduleaisku.util.o.a.g("EDG_ShippingTap");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-397034223")) {
            iSurgeon2.surgeon$dispatch("-397034223", new Object[]{aISkuCardShippingVH});
            return;
        }
        if (aISkuCardShippingVH.f != null) {
            com.aliexpress.android.moduleaisku.util.q.a.c(null, "SKUSelectingShipping_clk_v2", 0, null, aISkuCardShippingVH.j);
            com.aliexpress.android.moduleaisku.viewmodel.l2 l2Var = aISkuCardShippingVH.f;
            if (l2Var == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            AISkuPanelViewModel aISkuPanelViewModelN0 = l2Var.N0();
            com.aliexpress.android.moduleaisku.viewmodel.l2 l2Var2 = aISkuCardShippingVH.f;
            if (l2Var2 != null) {
                androidx.credentials.e.c(aISkuCardShippingVH.h, aISkuPanelViewModelN0.B3(l2Var2.O0()), "https://m.aliexpress.com/app/shipping.htm");
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public final void onBind(@Nullable final com.aliexpress.android.moduleaisku.viewmodel.l2 l2Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-915345921")) {
            iSurgeon.surgeon$dispatch("-915345921", new Object[]{this, l2Var});
            return;
        }
        if (l2Var == null) {
            return;
        }
        this.f = l2Var;
        androidx.lifecycle.x owner = getOwner();
        if (owner == null) {
            return;
        }
        this.g = owner;
        ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -2;
        }
        ((RecyclerView.ViewHolder) this).itemView.setVisibility(0);
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new be1.d(this, 2));
        this.d.setVisibility(0);
        String strS0 = l2Var.S0();
        if (strS0 != null) {
            this.b.load(strS0);
        }
        this.c.setText(l2Var.getTitle());
        androidx.lifecycle.x owner2 = getOwner();
        if (owner2 != null) {
            l2Var.U0().f(owner2, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.h
                public final void onChanged(Object obj) {
                    AISkuCardShippingVH.T(this.a, l2Var, (List) obj);
                }
            });
        }
        if (l2Var.P0() != null) {
            l2Var.U0().m(((IShippingService) com.alibaba.droid.ripper.c.getServiceInstance(IShippingService.class)).parseShippingDataList(l2Var.P0()));
        }
    }
}
