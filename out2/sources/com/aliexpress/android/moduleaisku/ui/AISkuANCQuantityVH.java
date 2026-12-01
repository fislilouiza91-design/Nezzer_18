package com.aliexpress.android.moduleaisku.ui;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxySKUPrice;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.widget.PlusMinusEditText;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuANCQuantityVH;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/d2;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuANCQuantityVH extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.d2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public View b;
    public PlusMinusEditText c;
    public TextView d;
    public TextView e;
    public com.aliexpress.android.moduleaisku.viewmodel.d2 f;

    @NotNull
    public final com.alibaba.aliexpress.featuremanager.l g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuANCQuantityVH(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        super(view, wVar);
        kotlin.jvm.internal.i.f(wVar, "tracker");
        this.g = new com.alibaba.aliexpress.featuremanager.l(this, 2);
    }

    public static void T(AISkuANCQuantityVH aISkuANCQuantityVH, com.aliexpress.android.moduleaisku.viewmodel.d2 d2Var, int i) {
        Object objD;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1741092568")) {
            iSurgeon.surgeon$dispatch("-1741092568", new Object[]{aISkuANCQuantityVH, d2Var, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuANCQuantityVH, "this$0");
        kotlin.jvm.internal.i.f(d2Var, "$viewModel");
        com.aliexpress.android.moduleaisku.util.w wVarS = aISkuANCQuantityVH.S();
        if (wVarS != null) {
            com.aliexpress.android.moduleaisku.util.w.c(wVarS, "BDG_SKU_Quantity_Change_Click", null, "number", null, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE);
        }
        LiveData<com.aliexpress.android.moduleaisku.viewmodel.c2> liveDataW0 = d2Var.W0();
        if (!(liveDataW0 instanceof androidx.lifecycle.d0) || liveDataW0.e()) {
            objD = liveDataW0.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(com.aliexpress.android.moduleaisku.viewmodel.c2.class);
            if (obj == null) {
                obj = d.a;
                linkedHashMap.put(com.aliexpress.android.moduleaisku.viewmodel.c2.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = bc0.c.a(liveDataW0, f0Var, f0Var);
        }
        com.aliexpress.android.moduleaisku.viewmodel.c2 c2Var = (com.aliexpress.android.moduleaisku.viewmodel.c2) objD;
        if (c2Var == null) {
            return;
        }
        int iA = c2Var.a();
        if (iA >= 0 && iA < i) {
            i = c2Var.a();
            com.aliexpress.service.utils.m.b(((RecyclerView.ViewHolder) aISkuANCQuantityVH).itemView.getContext(), com.aliexpress.android.moduleaisku.util.j.a(com.aidc.immortal.a.a.getString(2131890940), Integer.valueOf(c2Var.a())));
        }
        Integer num = (Integer) d2Var.V0().d();
        if (num == null) {
            num = 1;
        }
        if (i > num.intValue()) {
            d2Var.N0().P3();
            z = true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        d2Var.V0().m(i > 0 ? Integer.valueOf(i) : 1);
        d2Var.N0().E3(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        AISkuPanelViewModel.t1(d2Var.N0(), "ChangeQuantity", 1);
        Boolean bool = (Boolean) d2Var.N0().G2().d();
        Boolean bool2 = Boolean.TRUE;
        if (kotlin.jvm.internal.i.a(bool, bool2)) {
            if (z) {
                d2Var.N0().k2().m(bool2);
            }
            PlusMinusEditText plusMinusEditText = aISkuANCQuantityVH.c;
            if (plusMinusEditText == null) {
                kotlin.jvm.internal.i.o("quantityView");
                throw null;
            }
            Runnable runnable = aISkuANCQuantityVH.g;
            plusMinusEditText.removeCallbacks(runnable);
            PlusMinusEditText plusMinusEditText2 = aISkuANCQuantityVH.c;
            if (plusMinusEditText2 != null) {
                plusMinusEditText2.postDelayed(runnable, 500L);
            } else {
                kotlin.jvm.internal.i.o("quantityView");
                throw null;
            }
        }
    }

    public static void U(AISkuANCQuantityVH aISkuANCQuantityVH) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1700360863")) {
            iSurgeon.surgeon$dispatch("1700360863", new Object[]{aISkuANCQuantityVH});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuANCQuantityVH, "this$0");
        com.aliexpress.android.moduleaisku.viewmodel.d2 d2Var = aISkuANCQuantityVH.f;
        if (d2Var == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        Integer num = (Integer) d2Var.V0().d();
        if (num != null) {
            com.aliexpress.android.moduleaisku.viewmodel.d2 d2Var2 = aISkuANCQuantityVH.f;
            if (d2Var2 != null) {
                d2Var2.N0().s1(num.intValue());
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public static void V(com.aliexpress.android.moduleaisku.viewmodel.d2 d2Var, AISkuANCQuantityVH aISkuANCQuantityVH, String str) {
        Object objD;
        Object objD2;
        GalaxySKUPrice.LimitBuyInfo limitBuyInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1263470424")) {
            iSurgeon.surgeon$dispatch("-1263470424", new Object[]{d2Var, aISkuANCQuantityVH, str});
            return;
        }
        kotlin.jvm.internal.i.f(d2Var, "$viewModel");
        kotlin.jvm.internal.i.f(aISkuANCQuantityVH, "this$0");
        if (str != null) {
            LiveData<GalaxySKUInfo> liveDataY0 = d2Var.Y0();
            if (!(liveDataY0 instanceof androidx.lifecycle.d0) || liveDataY0.e()) {
                objD = liveDataY0.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(GalaxySKUInfo.class);
                if (obj == null) {
                    obj = b.a;
                    linkedHashMap.put(GalaxySKUInfo.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD = bc0.c.a(liveDataY0, f0Var, f0Var);
            }
            GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD;
            if (TextUtils.isEmpty((galaxySKUInfo == null || (limitBuyInfo = galaxySKUInfo.getLimitBuyInfo()) == null) ? null : limitBuyInfo.limitBuyTips)) {
                TextView textView = aISkuANCQuantityVH.d;
                if (textView == null) {
                    kotlin.jvm.internal.i.o("tvSkuStock");
                    throw null;
                }
                textView.setText(str.toString());
                TextView textView2 = aISkuANCQuantityVH.d;
                if (textView2 == null) {
                    kotlin.jvm.internal.i.o("tvSkuStock");
                    throw null;
                }
                textView2.setVisibility(0);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("stock", str.toString());
                LiveData<com.aliexpress.android.moduleaisku.viewmodel.c2> liveDataW0 = d2Var.W0();
                if (!(liveDataW0 instanceof androidx.lifecycle.d0) || liveDataW0.e()) {
                    objD2 = liveDataW0.d();
                } else {
                    LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
                    Object obj2 = linkedHashMap3.get(com.aliexpress.android.moduleaisku.viewmodel.c2.class);
                    if (obj2 == null) {
                        obj2 = c.a;
                        linkedHashMap3.put(com.aliexpress.android.moduleaisku.viewmodel.c2.class, obj2);
                    }
                    androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                    objD2 = bc0.c.a(liveDataW0, f0Var2, f0Var2);
                }
                com.aliexpress.android.moduleaisku.viewmodel.c2 c2Var = (com.aliexpress.android.moduleaisku.viewmodel.c2) objD2;
                linkedHashMap2.put("limit", c2Var != null ? Integer.valueOf(c2Var.a()).toString() : null);
                com.aliexpress.android.moduleaisku.util.w wVarS = aISkuANCQuantityVH.S();
                if (wVarS != null) {
                    com.aliexpress.android.moduleaisku.util.w.a(wVarS, "Page_SKUSelecting_BDG_SKU_Stock_Exposure", null, "stock", linkedHashMap2, false, 50);
                    return;
                }
                return;
            }
        }
        TextView textView3 = aISkuANCQuantityVH.d;
        if (textView3 == null) {
            kotlin.jvm.internal.i.o("tvSkuStock");
            throw null;
        }
        textView3.setText(InitSecurityBridge.BLANK_STRING);
        TextView textView4 = aISkuANCQuantityVH.d;
        if (textView4 != null) {
            textView4.setVisibility(8);
        } else {
            kotlin.jvm.internal.i.o("tvSkuStock");
            throw null;
        }
    }

    public static void W(AISkuANCQuantityVH aISkuANCQuantityVH, com.aliexpress.android.moduleaisku.viewmodel.c2 c2Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "663627600")) {
            iSurgeon.surgeon$dispatch("663627600", new Object[]{aISkuANCQuantityVH, c2Var});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuANCQuantityVH, "this$0");
        kotlin.jvm.internal.i.e(c2Var, "it");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1328172945")) {
            iSurgeon2.surgeon$dispatch("-1328172945", new Object[]{aISkuANCQuantityVH, c2Var});
            return;
        }
        PlusMinusEditText plusMinusEditText = aISkuANCQuantityVH.c;
        if (plusMinusEditText != null) {
            plusMinusEditText.setData(c2Var.c(), c2Var.d(), c2Var.a());
        } else {
            kotlin.jvm.internal.i.o("quantityView");
            throw null;
        }
    }

    public static void X(AISkuANCQuantityVH aISkuANCQuantityVH, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1422659345")) {
            iSurgeon.surgeon$dispatch("-1422659345", new Object[]{aISkuANCQuantityVH, str});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuANCQuantityVH, "this$0");
        if (str == null || str.length() <= 0) {
            TextView textView = aISkuANCQuantityVH.e;
            if (textView == null) {
                kotlin.jvm.internal.i.o("tvSKUStockTips");
                throw null;
            }
            textView.setText(InitSecurityBridge.BLANK_STRING);
            TextView textView2 = aISkuANCQuantityVH.e;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.i.o("tvSKUStockTips");
                throw null;
            }
        }
        TextView textView3 = aISkuANCQuantityVH.e;
        if (textView3 == null) {
            kotlin.jvm.internal.i.o("tvSKUStockTips");
            throw null;
        }
        textView3.setText(str);
        TextView textView4 = aISkuANCQuantityVH.e;
        if (textView4 != null) {
            textView4.setVisibility(0);
        } else {
            kotlin.jvm.internal.i.o("tvSKUStockTips");
            throw null;
        }
    }

    @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final void onBind(@Nullable final com.aliexpress.android.moduleaisku.viewmodel.d2 d2Var) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1542464549")) {
            iSurgeon.surgeon$dispatch("-1542464549", new Object[]{this, d2Var});
            return;
        }
        if (d2Var == null) {
            return;
        }
        this.f = d2Var;
        androidx.lifecycle.x owner = getOwner();
        if (owner != null) {
            View view = ((RecyclerView.ViewHolder) this).itemView;
            kotlin.jvm.internal.i.e(view, "itemView");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-803173711")) {
                iSurgeon2.surgeon$dispatch("-803173711", new Object[]{this, d2Var, view, owner});
            } else {
                View viewFindViewById = view.findViewById(2131366072);
                kotlin.jvm.internal.i.e(viewFindViewById, "rootView.findViewById(R.id.rl_sku_quantity)");
                this.b = viewFindViewById;
                PlusMinusEditText plusMinusEditTextFindViewById = view.findViewById(2131364856);
                kotlin.jvm.internal.i.e(plusMinusEditTextFindViewById, "rootView.findViewById(R.id.ll_sku_quantity_button)");
                this.c = plusMinusEditTextFindViewById;
                View viewFindViewById2 = view.findViewById(2131367947);
                kotlin.jvm.internal.i.e(viewFindViewById2, "rootView.findViewById(R.id.tv_sku_stock)");
                this.d = (TextView) viewFindViewById2;
                View viewFindViewById3 = view.findViewById(2131367949);
                kotlin.jvm.internal.i.e(viewFindViewById3, "rootView.findViewById(R.id.tv_sku_tips)");
                this.e = (TextView) viewFindViewById3;
                d2Var.Z0().f(owner, new com.aliexpress.android.moduleaidetail.ui.bottombar.e(d2Var, this, 1));
                d2Var.O0().f(owner, new com.aliexpress.android.aesearch.category.module.content.j(this, 3));
                d2Var.W0().f(owner, new com.alibaba.global.payment.ui.viewholder2.d(this, 3));
                PlusMinusEditText plusMinusEditText = this.c;
                if (plusMinusEditText == null) {
                    kotlin.jvm.internal.i.o("quantityView");
                    throw null;
                }
                plusMinusEditText.setOnTextChangeListener(new PlusMinusEditText.b() { // from class: com.aliexpress.android.moduleaisku.ui.a
                    public final void a(int i) {
                        AISkuANCQuantityVH.T(this.a, d2Var, i);
                    }
                });
            }
        }
        if (kotlin.jvm.internal.i.a(d2Var.N0().j2().d(), Boolean.TRUE)) {
            return;
        }
        View view2 = ((RecyclerView.ViewHolder) this).itemView;
        kotlin.jvm.internal.i.e(view2, "itemView");
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "484813468")) {
            iSurgeon3.surgeon$dispatch("484813468", new Object[]{this, d2Var, view2});
            return;
        }
        View viewFindViewById4 = view2.findViewById(2131366072);
        kotlin.jvm.internal.i.e(viewFindViewById4, "rootView.findViewById(R.id.rl_sku_quantity)");
        this.b = viewFindViewById4;
        PlusMinusEditText plusMinusEditTextFindViewById2 = view2.findViewById(2131364856);
        kotlin.jvm.internal.i.e(plusMinusEditTextFindViewById2, "rootView.findViewById(R.id.ll_sku_quantity_button)");
        this.c = plusMinusEditTextFindViewById2;
        View viewFindViewById5 = view2.findViewById(2131367947);
        kotlin.jvm.internal.i.e(viewFindViewById5, "rootView.findViewById(R.id.tv_sku_stock)");
        this.d = (TextView) viewFindViewById5;
        View viewFindViewById6 = view2.findViewById(2131367949);
        kotlin.jvm.internal.i.e(viewFindViewById6, "rootView.findViewById(R.id.tv_sku_tips)");
        this.e = (TextView) viewFindViewById6;
        if (TextUtils.isEmpty(d2Var.S0())) {
            TextView textView = this.d;
            if (textView == null) {
                kotlin.jvm.internal.i.o("tvSkuStock");
                throw null;
            }
            textView.setText(InitSecurityBridge.BLANK_STRING);
            TextView textView2 = this.d;
            if (textView2 == null) {
                kotlin.jvm.internal.i.o("tvSkuStock");
                throw null;
            }
            textView2.setVisibility(8);
        } else {
            TextView textView3 = this.d;
            if (textView3 == null) {
                kotlin.jvm.internal.i.o("tvSkuStock");
                throw null;
            }
            textView3.setText(d2Var.S0());
            if (TextUtils.isEmpty(d2Var.T0())) {
                TextView textView4 = this.d;
                if (textView4 == null) {
                    kotlin.jvm.internal.i.o("tvSkuStock");
                    throw null;
                }
                textView4.setTextColor(Color.parseColor("#666666"));
            } else {
                try {
                    TextView textView5 = this.d;
                    if (textView5 == null) {
                        kotlin.jvm.internal.i.o("tvSkuStock");
                        throw null;
                    }
                    textView5.setTextColor(Color.parseColor(d2Var.T0()));
                    obj = Result.constructor-impl(kotlin.l.a);
                    if (Result.exceptionOrNull-impl(obj) != null) {
                        TextView textView6 = this.d;
                        if (textView6 == null) {
                            kotlin.jvm.internal.i.o("tvSkuStock");
                            throw null;
                        }
                        textView6.setTextColor(Color.parseColor("#666666"));
                    }
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
            }
            TextView textView7 = this.d;
            if (textView7 == null) {
                kotlin.jvm.internal.i.o("tvSkuStock");
                throw null;
            }
            textView7.setVisibility(0);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TextView textView8 = this.d;
            if (textView8 == null) {
                kotlin.jvm.internal.i.o("tvSkuStock");
                throw null;
            }
            linkedHashMap.put("stock", textView8.toString());
            linkedHashMap.put("limit", String.valueOf(d2Var.U0()));
            com.aliexpress.android.moduleaisku.util.w wVarS = S();
            if (wVarS != null) {
                com.aliexpress.android.moduleaisku.util.w.a(wVarS, "Page_SKUSelecting_BDG_SKU_Stock_Exposure", null, "stock", linkedHashMap, false, 50);
            }
        }
        if (TextUtils.isEmpty(d2Var.X0())) {
            TextView textView9 = this.e;
            if (textView9 == null) {
                kotlin.jvm.internal.i.o("tvSKUStockTips");
                throw null;
            }
            textView9.setText(InitSecurityBridge.BLANK_STRING);
            TextView textView10 = this.e;
            if (textView10 == null) {
                kotlin.jvm.internal.i.o("tvSKUStockTips");
                throw null;
            }
            textView10.setVisibility(8);
        } else {
            TextView textView11 = this.e;
            if (textView11 == null) {
                kotlin.jvm.internal.i.o("tvSKUStockTips");
                throw null;
            }
            textView11.setText(d2Var.X0());
            TextView textView12 = this.e;
            if (textView12 == null) {
                kotlin.jvm.internal.i.o("tvSKUStockTips");
                throw null;
            }
            textView12.setVisibility(0);
        }
        PlusMinusEditText plusMinusEditText2 = this.c;
        if (plusMinusEditText2 != null) {
            plusMinusEditText2.setData(d2Var.P0(), d2Var.U0(), d2Var.U0());
        } else {
            kotlin.jvm.internal.i.o("quantityView");
            throw null;
        }
    }
}
