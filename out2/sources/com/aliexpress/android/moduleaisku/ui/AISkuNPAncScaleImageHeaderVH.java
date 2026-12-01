package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.ui.component.AISkuRoundedConstraintLayout;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.moduleaisku.viewmodel.SkuImage;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNPAncScaleImageHeaderVH;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/h2;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuNPAncScaleImageHeaderVH extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.h2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View b;

    @NotNull
    public final View c;

    @NotNull
    public final AISkuRoundedConstraintLayout d;

    @NotNull
    public final RemoteImageView e;

    @NotNull
    public final View f;

    @NotNull
    public final RecyclerView g;
    public com.aliexpress.android.moduleaisku.viewmodel.h2 h;
    public androidx.lifecycle.x i;
    public com.aliexpress.android.moduleaisku.ui.component.h j;
    public RecyclerView k;

    @NotNull
    public final PagerSnapHelper l;

    @Nullable
    public y0 m;

    @Nullable
    public Integer n;
    public boolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuNPAncScaleImageHeaderVH(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        super(view, wVar);
        kotlin.jvm.internal.i.f(wVar, "skuTracker");
        View viewFindViewById = view.findViewById(2131362300);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.ban_ux_mask)");
        this.b = viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131362370);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.bottom_divider)");
        this.c = viewFindViewById2;
        Object objFindViewById = view.findViewById(2131362784);
        kotlin.jvm.internal.i.e(objFindViewById, "itemView.findViewById(R.id.cl_header_container)");
        this.d = (AISkuRoundedConstraintLayout) objFindViewById;
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364090);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.iv_animate_image)");
        this.e = remoteImageViewFindViewById;
        View viewFindViewById3 = view.findViewById(2131364507);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.…ayout_small_image_header)");
        this.f = viewFindViewById3;
        RecyclerView recyclerViewFindViewById = view.findViewById(2131366153);
        kotlin.jvm.internal.i.e(recyclerViewFindViewById, "itemView.findViewById(R.id.rv_img_header)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.g = recyclerView;
        recyclerView.getLayoutParams().height = (int) (((double) com.aliexpress.service.utils.a.i(view.getContext())) * 0.7d);
        this.l = new PagerSnapHelper();
        this.n = -1;
        this.o = true;
    }

    public static void T(com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var, RemoteImageView remoteImageView, AISkuNPAncScaleImageHeaderVH aISkuNPAncScaleImageHeaderVH, View view, String str) {
        String str2;
        androidx.lifecycle.d0<String> d0VarF2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "820320247")) {
            iSurgeon.surgeon$dispatch("820320247", new Object[]{h2Var, remoteImageView, aISkuNPAncScaleImageHeaderVH, view, str});
            return;
        }
        kotlin.jvm.internal.i.f(h2Var, "$viewModel");
        kotlin.jvm.internal.i.f(aISkuNPAncScaleImageHeaderVH, "this$0");
        kotlin.jvm.internal.i.f(view, "$smallImgHeaderContainer");
        if (str != null) {
            try {
                IGalaxyComponent component = h2Var.getComponent();
                remoteImageView.addtrackInfo("floor_spm", component != null ? component.getCompName() : null);
                AISkuPanelViewModel aISkuPanelViewModelN0 = h2Var.N0();
                if (aISkuPanelViewModelN0 == null || (d0VarF2 = aISkuPanelViewModelN0.F2()) == null || (str2 = (String) d0VarF2.d()) == null) {
                    str2 = InitSecurityBridge.BLANK_STRING;
                }
                remoteImageView.addtrackInfo("productId", str2);
                remoteImageView.load(str);
                RemoteImageView remoteImageView2 = aISkuNPAncScaleImageHeaderVH.e;
                if (remoteImageView2 != null) {
                    remoteImageView2.load(str);
                }
                remoteImageView.setOnClickListener(new w0(h2Var, str, 0));
                aISkuNPAncScaleImageHeaderVH.Z(view);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        }
        Result.constructor-impl(kotlin.l.a);
    }

    public static void U(AISkuNPAncScaleImageHeaderVH aISkuNPAncScaleImageHeaderVH, com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var, GalaxySKUPropertyValue galaxySKUPropertyValue) {
        Integer numValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "90992464")) {
            iSurgeon.surgeon$dispatch("90992464", new Object[]{aISkuNPAncScaleImageHeaderVH, h2Var, galaxySKUPropertyValue});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPAncScaleImageHeaderVH, "this$0");
        kotlin.jvm.internal.i.f(h2Var, "$viewModel");
        List list = (List) h2Var.T0().d();
        if (list != null) {
            Iterator it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else {
                    if (kotlin.jvm.internal.i.a(((SkuImage) it.next()).getPvId(), galaxySKUPropertyValue != null ? galaxySKUPropertyValue.getPropertyValueId() : null)) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = null;
        }
        aISkuNPAncScaleImageHeaderVH.n = numValueOf;
        if (numValueOf != null) {
            RecyclerView recyclerView = aISkuNPAncScaleImageHeaderVH.k;
            if (recyclerView == null) {
                kotlin.jvm.internal.i.o("viewPager");
                throw null;
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            int itemCount = adapter != null ? adapter.getItemCount() : 0;
            Integer num = aISkuNPAncScaleImageHeaderVH.n;
            kotlin.jvm.internal.i.c(num);
            if (num.intValue() >= 0) {
                Integer num2 = aISkuNPAncScaleImageHeaderVH.n;
                kotlin.jvm.internal.i.c(num2);
                if (num2.intValue() < itemCount) {
                    RecyclerView recyclerView2 = aISkuNPAncScaleImageHeaderVH.k;
                    if (recyclerView2 == null) {
                        kotlin.jvm.internal.i.o("viewPager");
                        throw null;
                    }
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (linearLayoutManager != null) {
                        Integer num3 = aISkuNPAncScaleImageHeaderVH.n;
                        kotlin.jvm.internal.i.c(num3);
                        linearLayoutManager.scrollToPositionWithOffset(num3.intValue(), 0);
                    }
                    RemoteImageView remoteImageView = aISkuNPAncScaleImageHeaderVH.e;
                    if (remoteImageView == null) {
                        return;
                    }
                    remoteImageView.setTag(aISkuNPAncScaleImageHeaderVH.n);
                }
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void V(AISkuNPAncScaleImageHeaderVH aISkuNPAncScaleImageHeaderVH, com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var, List list) {
        Object objD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2107153427")) {
            iSurgeon.surgeon$dispatch("-2107153427", new Object[]{aISkuNPAncScaleImageHeaderVH, h2Var, list});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPAncScaleImageHeaderVH, "this$0");
        kotlin.jvm.internal.i.f(h2Var, "$viewModel");
        kotlin.jvm.internal.i.e(list, "it");
        if (!list.isEmpty()) {
            aISkuNPAncScaleImageHeaderVH.Y(list);
            return;
        }
        ArrayList arrayList = new ArrayList();
        LiveData<String> liveDataV0 = h2Var.V0();
        if (!(liveDataV0 instanceof androidx.lifecycle.d0) || liveDataV0.e()) {
            objD = liveDataV0.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(String.class);
            if (obj == null) {
                obj = x0.a;
                linkedHashMap.put(String.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = bc0.c.a(liveDataV0, f0Var, f0Var);
        }
        String str = (String) objD;
        if (str != null) {
            arrayList.add(new SkuImage(null, str, null));
        }
        aISkuNPAncScaleImageHeaderVH.Y(arrayList);
    }

    public static void W(com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var, String str, View view) {
        Object objD;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1708103360")) {
            iSurgeon.surgeon$dispatch("1708103360", new Object[]{h2Var, str, view});
            return;
        }
        kotlin.jvm.internal.i.f(h2Var, "$viewModel");
        com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
        AISkuPanelViewModel aISkuPanelViewModelN0 = h2Var.N0();
        if (!zVar.e0((aISkuPanelViewModelN0 == null || (e0VarO2 = aISkuPanelViewModelN0.o2()) == null) ? null : (JSONObject) e0VarO2.d())) {
            AISkuPanelViewModel aISkuPanelViewModelN1 = h2Var.N0();
            Context context = view.getContext();
            kotlin.jvm.internal.i.e(context, "view.context");
            kotlin.jvm.internal.i.e(str, "it");
            aISkuPanelViewModelN1.q3(context, str);
            return;
        }
        AISkuPanelViewModel aISkuPanelViewModelN2 = h2Var.N0();
        Context context2 = view.getContext();
        kotlin.jvm.internal.i.e(context2, "view.context");
        kotlin.jvm.internal.i.e(str, "it");
        LiveData<GalaxySKUPropertyValue> liveDataP2 = h2Var.N0().P2();
        if (!(liveDataP2 instanceof androidx.lifecycle.d0) || liveDataP2.e()) {
            objD = liveDataP2.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(GalaxySKUPropertyValue.class);
            if (obj == null) {
                obj = z0.a;
                linkedHashMap.put(GalaxySKUPropertyValue.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = bc0.c.a(liveDataP2, f0Var, f0Var);
        }
        AISkuPanelViewModel.w3(aISkuPanelViewModelN2, context2, str, 0, (GalaxySKUPropertyValue) objD, 4);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:113:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:120:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:122:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:134:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:139:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:141:0x0203  */
    /* JADX WARN: Code duplicated, block: B:149:0x0222  */
    public static void X(AISkuNPAncScaleImageHeaderVH aISkuNPAncScaleImageHeaderVH, List list) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "173218219")) {
            iSurgeon.surgeon$dispatch("173218219", new Object[]{aISkuNPAncScaleImageHeaderVH, list});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPAncScaleImageHeaderVH, "this$0");
        kotlin.jvm.internal.i.f(list, "$imgPathList");
        Context context = ((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext();
        kotlin.jvm.internal.i.e(context, "itemView.context");
        com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var3 = aISkuNPAncScaleImageHeaderVH.h;
        if (h2Var3 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        com.aliexpress.android.moduleaisku.ui.component.h hVar = new com.aliexpress.android.moduleaisku.ui.component.h(context, list, h2Var3);
        aISkuNPAncScaleImageHeaderVH.j = hVar;
        RecyclerView recyclerView = aISkuNPAncScaleImageHeaderVH.k;
        if (recyclerView == null) {
            kotlin.jvm.internal.i.o("viewPager");
            throw null;
        }
        recyclerView.setAdapter(hVar);
        RecyclerView recyclerView2 = aISkuNPAncScaleImageHeaderVH.k;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.i.o("viewPager");
            throw null;
        }
        recyclerView2.setBackgroundColor(Color.parseColor(list.size() > 1 ? "#F0F3F7" : CommonSearchBar.FOREGROUND_LIGHT));
        com.aliexpress.android.moduleaisku.ui.component.h hVar2 = aISkuNPAncScaleImageHeaderVH.j;
        if (hVar2 == null) {
            kotlin.jvm.internal.i.o("imageHeaderPageAdapter");
            throw null;
        }
        hVar2.notifyDataSetChanged();
        Integer num = aISkuNPAncScaleImageHeaderVH.n;
        RemoteImageView remoteImageView = aISkuNPAncScaleImageHeaderVH.e;
        if (num != null) {
            RecyclerView recyclerView3 = aISkuNPAncScaleImageHeaderVH.k;
            if (recyclerView3 == null) {
                kotlin.jvm.internal.i.o("viewPager");
                throw null;
            }
            RecyclerView.Adapter adapter = recyclerView3.getAdapter();
            int itemCount = adapter != null ? adapter.getItemCount() : 0;
            Integer num2 = aISkuNPAncScaleImageHeaderVH.n;
            kotlin.jvm.internal.i.c(num2);
            if (num2.intValue() >= 0) {
                Integer num3 = aISkuNPAncScaleImageHeaderVH.n;
                kotlin.jvm.internal.i.c(num3);
                if (num3.intValue() < itemCount) {
                    RecyclerView recyclerView4 = aISkuNPAncScaleImageHeaderVH.k;
                    if (recyclerView4 == null) {
                        kotlin.jvm.internal.i.o("viewPager");
                        throw null;
                    }
                    LinearLayoutManager layoutManager = recyclerView4.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
                    if (linearLayoutManager != null) {
                        Integer num4 = aISkuNPAncScaleImageHeaderVH.n;
                        kotlin.jvm.internal.i.c(num4);
                        linearLayoutManager.scrollToPositionWithOffset(num4.intValue(), 0);
                    }
                    if (remoteImageView != null) {
                        remoteImageView.setTag(aISkuNPAncScaleImageHeaderVH.n);
                    }
                }
            }
        }
        y0 y0Var = aISkuNPAncScaleImageHeaderVH.m;
        if (y0Var != null) {
            RecyclerView recyclerView5 = aISkuNPAncScaleImageHeaderVH.k;
            if (recyclerView5 == null) {
                kotlin.jvm.internal.i.o("viewPager");
                throw null;
            }
            recyclerView5.removeOnScrollListener(y0Var);
        }
        RecyclerView recyclerView6 = aISkuNPAncScaleImageHeaderVH.k;
        if (recyclerView6 == null) {
            kotlin.jvm.internal.i.o("viewPager");
            throw null;
        }
        RecyclerView.Adapter adapter2 = recyclerView6.getAdapter();
        int itemCount2 = adapter2 != null ? adapter2.getItemCount() : 0;
        if (itemCount2 == 1) {
            if (com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) {
                ViewGroup.LayoutParams layoutParams3 = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                if (marginLayoutParams3 != null) {
                    marginLayoutParams3.rightMargin = (int) (((double) com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) * 0.15d);
                }
            } else {
                ViewGroup.LayoutParams layoutParams4 = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                if (marginLayoutParams4 != null) {
                    marginLayoutParams4.leftMargin = (int) (((double) com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) * 0.15d);
                }
            }
        } else if (itemCount2 > 1) {
            Integer num5 = aISkuNPAncScaleImageHeaderVH.n;
            int i = itemCount2 - 1;
            if (num5 != null && num5.intValue() == i) {
                if (com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) {
                    ViewGroup.LayoutParams layoutParams5 = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                    if (marginLayoutParams5 != null) {
                        marginLayoutParams5.rightMargin = (int) (((double) com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) * 0.3d);
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams6 = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
                    if (marginLayoutParams6 != null) {
                        marginLayoutParams6.leftMargin = (int) (((double) com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) * 0.3d);
                    }
                }
            } else if (com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) {
                if (remoteImageView != null) {
                    layoutParams2 = remoteImageView.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                } else {
                    marginLayoutParams2 = null;
                }
                if (marginLayoutParams2 != null) {
                    h2Var2 = aISkuNPAncScaleImageHeaderVH.h;
                    if (h2Var2 != null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    marginLayoutParams2.rightMargin = h2Var2.S0() ? com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext(), 12.0f) : 0;
                }
            } else {
                if (remoteImageView != null) {
                    layoutParams = remoteImageView.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = null;
                }
                if (marginLayoutParams != null) {
                    h2Var = aISkuNPAncScaleImageHeaderVH.h;
                    if (h2Var != null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    marginLayoutParams.leftMargin = h2Var.S0() ? com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext(), 12.0f) : 0;
                }
            }
        } else if (com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) {
            if (remoteImageView != null) {
                layoutParams2 = remoteImageView.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            } else {
                marginLayoutParams2 = null;
            }
            if (marginLayoutParams2 != null) {
                h2Var2 = aISkuNPAncScaleImageHeaderVH.h;
                if (h2Var2 != null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                marginLayoutParams2.rightMargin = h2Var2.S0() ? com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext(), 12.0f) : 0;
            }
        } else {
            if (remoteImageView != null) {
                layoutParams = remoteImageView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                h2Var = aISkuNPAncScaleImageHeaderVH.h;
                if (h2Var != null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                marginLayoutParams.leftMargin = h2Var.S0() ? com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext(), 12.0f) : 0;
            }
        }
        y0 y0Var2 = new y0(aISkuNPAncScaleImageHeaderVH);
        aISkuNPAncScaleImageHeaderVH.m = y0Var2;
        RecyclerView recyclerView7 = aISkuNPAncScaleImageHeaderVH.k;
        if (recyclerView7 != null) {
            recyclerView7.addOnScrollListener(y0Var2);
        } else {
            kotlin.jvm.internal.i.o("viewPager");
            throw null;
        }
    }

    public final void Y(List<SkuImage> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "984009028")) {
            iSurgeon.surgeon$dispatch("984009028", new Object[]{this, list});
        } else {
            new Handler(Looper.getMainLooper()).post(new androidx.fragment.app.g(this, list, 1));
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    public final void Z(View view) {
        GalaxySKUProperty galaxySKUProperty;
        String name;
        androidx.lifecycle.d0<GalaxySKUPropertyValue[]> d0VarG2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1736744764")) {
            iSurgeon.surgeon$dispatch("-1736744764", new Object[]{this, view});
            return;
        }
        com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var = this.h;
        if (h2Var == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        AISkuPanelViewModel aISkuPanelViewModelN0 = h2Var.N0();
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr = (aISkuPanelViewModelN0 == null || (d0VarG2 = aISkuPanelViewModelN0.g2()) == null) ? null : (GalaxySKUPropertyValue[]) d0VarG2.d();
        StringBuilder sb = new StringBuilder();
        if (galaxySKUPropertyValueArr != null) {
            int length = galaxySKUPropertyValueArr.length;
            for (int i = 0; i < length; i++) {
                GalaxySKUPropertyValue galaxySKUPropertyValue = galaxySKUPropertyValueArr[i];
                com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var2 = this.h;
                if (h2Var2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                AISkuPanelViewModel aISkuPanelViewModelN1 = h2Var2.N0();
                if (aISkuPanelViewModelN1 == null) {
                    galaxySKUProperty = null;
                } else {
                    Pair<GalaxySKUProperty, Integer> pairO2 = aISkuPanelViewModelN1.O2(galaxySKUPropertyValue != null ? galaxySKUPropertyValue.getParentId() : null);
                    if (pairO2 != null) {
                        galaxySKUProperty = (GalaxySKUProperty) pairO2.getFirst();
                    } else {
                        galaxySKUProperty = null;
                    }
                }
                if (!kotlin.jvm.internal.i.a(galaxySKUProperty != null ? galaxySKUProperty.getSkuPropertyId() : null, "200007763")) {
                    String skuPropertyName = galaxySKUProperty != null ? galaxySKUProperty.getSkuPropertyName() : null;
                    if (skuPropertyName != null && skuPropertyName.length() > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(skuPropertyName);
                    }
                    if (galaxySKUPropertyValue != null && (name = galaxySKUPropertyValue.getName()) != null && name.length() > 0) {
                        sb.append(": " + galaxySKUPropertyValue.getName());
                    }
                }
            }
        }
        TextView textView = (TextView) view.findViewById(2131367540);
        if (textView == null) {
            return;
        }
        textView.setText(sb.toString());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a0(final com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1819382104")) {
            iSurgeon.surgeon$dispatch("1819382104", new Object[]{this, h2Var});
            return;
        }
        final View view = this.f;
        CardView cardViewFindViewById = view.findViewById(2131365520);
        kotlin.jvm.internal.i.e(cardViewFindViewById, "smallImgHeaderContainer.…id.product_img_container)");
        CardView cardView = cardViewFindViewById;
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131365519);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "smallImgHeaderContainer.…iewById(R.id.product_img)");
        final RemoteImageView remoteImageView = remoteImageViewFindViewById;
        View viewFindViewById = view.findViewById(2131367941);
        kotlin.jvm.internal.i.e(viewFindViewById, "smallImgHeaderContainer.findViewById(R.id.tv_sku)");
        TextView textView = (TextView) viewFindViewById;
        ConstraintLayout constraintLayout = this.d;
        constraintLayout.setElevation(com.aliexpress.service.utils.a.a(constraintLayout.getContext(), 0.5f));
        if (h2Var.X0()) {
            cardView.getLayoutParams().width = (int) (((double) com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 40.0f)) * 0.75d);
        } else {
            cardView.getLayoutParams().width = com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 40.0f);
        }
        LiveData<String> liveDataV0 = h2Var.V0();
        androidx.lifecycle.x xVar = this.i;
        if (xVar == null) {
            kotlin.jvm.internal.i.o("viewLifecycleOwner");
            throw null;
        }
        liveDataV0.f(xVar, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.v0
            public final void onChanged(Object obj) {
                RemoteImageView remoteImageView2 = remoteImageView;
                AISkuNPAncScaleImageHeaderVH aISkuNPAncScaleImageHeaderVH = this;
                AISkuNPAncScaleImageHeaderVH.T(h2Var, remoteImageView2, aISkuNPAncScaleImageHeaderVH, view, (String) obj);
            }
        });
        String strY0 = h2Var.Y0();
        if (strY0 == null) {
            strY0 = InitSecurityBridge.BLANK_STRING;
        }
        textView.setText(strY0);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.aliexpress.android.moduleaisku.ui.component.AISkuRoundedConstraintLayout] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final void onBind(@Nullable final com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var) {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "85724535")) {
            iSurgeon.surgeon$dispatch("85724535", new Object[]{this, h2Var});
            return;
        }
        if (h2Var == null) {
            return;
        }
        this.h = h2Var;
        androidx.lifecycle.x owner = getOwner();
        if (owner == null) {
            return;
        }
        this.i = owner;
        boolean zZ0 = h2Var.Z0();
        View view = this.c;
        View view2 = this.f;
        RecyclerView recyclerView = this.g;
        RemoteImageView remoteImageView = this.e;
        if (zZ0 || !h2Var.a1()) {
            if (h2Var.Z0()) {
                a0(h2Var);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1072643521")) {
                iSurgeon2.surgeon$dispatch("-1072643521", new Object[]{this, h2Var});
            } else {
                ?? r2 = this.d;
                r2.setElevation(com.aliexpress.service.utils.a.a(r2.getContext(), CommonSearchBar.STYLE_ALPHA_TRANSPARENT));
                this.k = recyclerView;
                if (recyclerView == null) {
                    kotlin.jvm.internal.i.o("viewPager");
                    throw null;
                }
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                PagerSnapHelper pagerSnapHelper = this.l;
                if (pagerSnapHelper != null) {
                    RecyclerView recyclerView2 = this.k;
                    if (recyclerView2 == null) {
                        kotlin.jvm.internal.i.o("viewPager");
                        throw null;
                    }
                    pagerSnapHelper.attachToRecyclerView(recyclerView2);
                }
                if (h2Var.S0()) {
                    r2.updateCornerRadius(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                    RecyclerView recyclerView3 = this.k;
                    if (recyclerView3 == null) {
                        kotlin.jvm.internal.i.o("viewPager");
                        throw null;
                    }
                    ViewGroup.LayoutParams layoutParams = recyclerView3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMarginStart(com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 12.0f));
                    }
                    RecyclerView recyclerView4 = this.k;
                    if (recyclerView4 == null) {
                        kotlin.jvm.internal.i.o("viewPager");
                        throw null;
                    }
                    recyclerView4.setLayoutParams(layoutParams);
                } else {
                    r2.updateCornerRadius(com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 18.0f));
                    RecyclerView recyclerView5 = this.k;
                    if (recyclerView5 == null) {
                        kotlin.jvm.internal.i.o("viewPager");
                        throw null;
                    }
                    ViewGroup.LayoutParams layoutParams2 = recyclerView5.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.setMarginStart(com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), CommonSearchBar.STYLE_ALPHA_TRANSPARENT));
                    }
                    RecyclerView recyclerView6 = this.k;
                    if (recyclerView6 == null) {
                        kotlin.jvm.internal.i.o("viewPager");
                        throw null;
                    }
                    recyclerView6.setLayoutParams(layoutParams2);
                }
                if (h2Var.X0()) {
                    recyclerView.getLayoutParams().height = (int) (((((double) com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) this).itemView.getContext())) * 0.7d) * ((double) 4)) / ((double) 3));
                } else {
                    recyclerView.getLayoutParams().height = (int) (((double) com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) this).itemView.getContext())) * 0.7d);
                }
                View view3 = this.b;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                androidx.lifecycle.x owner2 = getOwner();
                if (owner2 != null) {
                    h2Var.T0().f(owner2, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.t0
                        public final void onChanged(Object obj) {
                            AISkuNPAncScaleImageHeaderVH.V(this.a, h2Var, (List) obj);
                        }
                    });
                    h2Var.W0().f(owner2, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.u0
                        public final void onChanged(Object obj) {
                            AISkuNPAncScaleImageHeaderVH.U(this.a, h2Var, (GalaxySKUPropertyValue) obj);
                        }
                    });
                }
            }
            if (this.o) {
                ViewGroup.LayoutParams layoutParams3 = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
                if (layoutParams3 != null) {
                    layoutParams3.width = (int) (((double) com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) this).itemView.getContext())) * 0.7d);
                }
                ViewGroup.LayoutParams layoutParams4 = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
                z = false;
                if (layoutParams4 != null) {
                    layoutParams4.height = 0;
                }
                if (remoteImageView != null) {
                    remoteImageView.setVisibility(4);
                }
                view2.setVisibility(8);
                recyclerView.setVisibility(0);
                if (view != null) {
                    view.setVisibility(0);
                }
            }
            this.o = z;
        }
        a0(h2Var);
        view2.setVisibility(0);
        recyclerView.setVisibility(8);
        if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
        if (view != null) {
            view.setVisibility(8);
        }
        z = false;
        this.o = z;
    }
}
