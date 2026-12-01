package com.aliexpress.android.moduleaisku.ui;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.component.ship.service.IShippingService;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0005²\u0006\f\u0010\u0004\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNPANCShippingVH;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/l2;", "Lcom/aliexpress/component/ship/service/IShippingService;", "shippingService", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuNPANCShippingVH extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.l2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public com.aliexpress.android.moduleaisku.viewmodel.l2 b;
    public androidx.lifecycle.x c;

    @NotNull
    public final Activity d;
    public he0.b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuNPANCShippingVH(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        super(view, wVar);
        kotlin.jvm.internal.i.f(wVar, "skuTracker");
        Context context = view.getContext();
        kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
        this.d = (Activity) context;
        kotlin.jvm.internal.i.e(view.findViewById(2131366449), "itemView.findViewById(R.id.sl_shimmer_layout)");
    }

    public static void T(AISkuNPANCShippingVH aISkuNPANCShippingVH, SelectedShippingInfo selectedShippingInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444236537")) {
            iSurgeon.surgeon$dispatch("-444236537", new Object[]{aISkuNPANCShippingVH, selectedShippingInfo});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCShippingVH, "this$0");
        if (((RecyclerView.ViewHolder) aISkuNPANCShippingVH).itemView.getVisibility() == 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1194426615")) {
                iSurgeon2.surgeon$dispatch("1194426615", new Object[]{aISkuNPANCShippingVH, selectedShippingInfo});
                return;
            }
            if (aISkuNPANCShippingVH.e != null) {
                com.aliexpress.android.moduleaisku.viewmodel.l2 l2Var = aISkuNPANCShippingVH.b;
                if (l2Var == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                if (l2Var.V0()) {
                    return;
                }
                com.aliexpress.android.moduleaisku.util.q qVar = com.aliexpress.android.moduleaisku.util.q.a;
                qVar.b(selectedShippingInfo, qVar.a(selectedShippingInfo) ? "sku_logistics_empty_exp" : "sku_logistics_ship_from_exp");
                com.aliexpress.android.moduleaisku.viewmodel.l2 l2Var2 = aISkuNPANCShippingVH.b;
                if (l2Var2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                l2Var2.W0(selectedShippingInfo);
                he0.b bVar = aISkuNPANCShippingVH.e;
                if (bVar != null) {
                    bVar.d(selectedShippingInfo);
                } else {
                    kotlin.jvm.internal.i.o("iShippingViewEngine");
                    throw null;
                }
            }
        }
    }

    public static void U(AISkuNPANCShippingVH aISkuNPANCShippingVH, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-648985146")) {
            iSurgeon.surgeon$dispatch("-648985146", new Object[]{aISkuNPANCShippingVH, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCShippingVH, "this$0");
        com.aliexpress.android.moduleaisku.util.w.c(aISkuNPANCShippingVH.S(), "BDG_SKU_Shipping_Click", null, "delivery", null, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE);
        aISkuNPANCShippingVH.V();
    }

    public final void V() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1821023673")) {
            iSurgeon.surgeon$dispatch("1821023673", new Object[]{this});
            return;
        }
        com.aliexpress.android.moduleaisku.viewmodel.l2 l2Var = this.b;
        if (l2Var != null) {
            com.aliexpress.android.moduleaisku.util.q qVar = com.aliexpress.android.moduleaisku.util.q.a;
            SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) l2Var.T0().d();
            com.aliexpress.android.moduleaisku.viewmodel.l2 l2Var2 = this.b;
            if (l2Var2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            qVar.c(selectedShippingInfo, "SKUSelectingShipping_clk_v2", 0, null, qVar.a((SelectedShippingInfo) l2Var2.T0().d()));
            com.aliexpress.android.moduleaisku.viewmodel.l2 l2Var3 = this.b;
            if (l2Var3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            AISkuPanelViewModel aISkuPanelViewModelN0 = l2Var3.N0();
            com.aliexpress.android.moduleaisku.viewmodel.l2 l2Var4 = this.b;
            if (l2Var4 != null) {
                androidx.credentials.e.c(this.d, aISkuPanelViewModelN0.A3(l2Var4.O0()), "https://m.aliexpress.com/app/shipping.htm");
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final void onBind(@Nullable com.aliexpress.android.moduleaisku.viewmodel.l2 l2Var) {
        IShippingService iShippingService;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1107993513")) {
            iSurgeon.surgeon$dispatch("-1107993513", new Object[]{this, l2Var});
            return;
        }
        if (l2Var == null) {
            return;
        }
        this.b = l2Var;
        androidx.lifecycle.x owner = getOwner();
        if (owner == null) {
            return;
        }
        this.c = owner;
        ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -2;
        }
        ((RecyclerView.ViewHolder) this).itemView.setVisibility(0);
        View view = ((RecyclerView.ViewHolder) this).itemView;
        kotlin.jvm.internal.i.e(view, "itemView");
        ISurgeon iSurgeon2 = $surgeonFlag;
        Object obj = null;
        if (InstrumentAPI.support(iSurgeon2, "-950852037")) {
            iSurgeon2.surgeon$dispatch("-950852037", new Object[]{this, view});
        } else {
            com.aliexpress.android.moduleaisku.viewmodel.l2 l2Var2 = this.b;
            if (l2Var2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            String strS0 = l2Var2.S0();
            if (strS0 != null) {
                ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364263).load(strS0);
            }
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new com.aliexpress.anc.recyclerview.a(this, 1));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "370055640")) {
                iSurgeon3.surgeon$dispatch("370055640", new Object[]{this, view});
            } else {
                kotlin.e eVarB = kotlin.f.b(new kv1.a<IShippingService>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuNPANCShippingVH$createNewShipping$shippingService$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final IShippingService m786invoke() {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon4, "172909908") ? (IShippingService) iSurgeon4.surgeon$dispatch("172909908", new Object[]{this}) : (IShippingService) com.alibaba.droid.ripper.c.getServiceInstance(IShippingService.class);
                    }
                });
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1701304218")) {
                    iShippingService = (IShippingService) iSurgeon4.surgeon$dispatch("1701304218", new Object[]{eVarB});
                } else {
                    Object value = eVarB.getValue();
                    kotlin.jvm.internal.i.e(value, "createNewShipping$lambda-4(...)");
                    iShippingService = (IShippingService) value;
                }
                Context context = view.getContext();
                kotlin.jvm.internal.i.e(context, "rootView.context");
                this.e = iShippingService.getShippingViewEngine(context, 1, new s0(this));
                FrameLayout frameLayout = (FrameLayout) view.findViewById(2131363496);
                frameLayout.removeAllViews();
                he0.b bVar = this.e;
                if (bVar == null) {
                    kotlin.jvm.internal.i.o("iShippingViewEngine");
                    throw null;
                }
                frameLayout.addView(bVar.e());
            }
        }
        androidx.lifecycle.d0<SelectedShippingInfo> d0VarT0 = l2Var.T0();
        androidx.lifecycle.x xVar = this.c;
        if (xVar == null) {
            kotlin.jvm.internal.i.o("viewLifecycleOwner");
            throw null;
        }
        d0VarT0.f(xVar, new com.alibaba.global.verifysdk.password.c(this, 1));
        if (l2Var.P0() != null) {
            List<SelectedShippingInfo> shippingDataList = ((IShippingService) com.alibaba.droid.ripper.c.getServiceInstance(IShippingService.class)).parseShippingDataList(l2Var.P0());
            l2Var.N0().Z2().m(shippingDataList);
            if (shippingDataList.size() <= 1) {
                if (shippingDataList.size() == 1) {
                    l2Var.T0().m(shippingDataList.get(0));
                    return;
                }
                return;
            }
            for (Object obj2 : shippingDataList) {
                SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) obj2;
                String selectedShippingCode = selectedShippingInfo != null ? selectedShippingInfo.getSelectedShippingCode() : null;
                JSONObject fields = l2Var.getComponent().getFields();
                if (kotlin.jvm.internal.i.a(selectedShippingCode, fields != null ? fields.getString("selectedDeliveryOptionCode") : null)) {
                    obj = obj2;
                    break;
                }
            }
            l2Var.T0().m((SelectedShippingInfo) obj);
        }
    }
}
