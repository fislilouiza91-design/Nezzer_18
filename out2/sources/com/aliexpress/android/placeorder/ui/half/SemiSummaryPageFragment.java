package com.aliexpress.android.placeorder.ui.half;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.placeorder.types.half.SemiSummaryData;
import com.aliexpress.android.placeorder.ui.ahe.PlaceOrderAHEAdapterDelegate;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.tao.log.TLog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/half/SemiSummaryPageFragment;", "Lcom/aliexpress/android/placeorder/ui/popup/h;", "<init>", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SemiSummaryPageFragment extends com.aliexpress.android.placeorder.ui.popup.h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public SemiSummaryData c;
    public boolean d;

    @Nullable
    public String e;

    @Nullable
    public TextView f;

    @Nullable
    public LinearLayout g;

    @NotNull
    public final q h = new q();

    public static void J2(SemiSummaryPageFragment semiSummaryPageFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "553356374")) {
            iSurgeon.surgeon$dispatch("553356374", new Object[]{semiSummaryPageFragment, view});
            return;
        }
        ke.i.H("PlaceOrder", "SemiSummaryBackClick", "PlaceOrder", i0.k(new Pair[]{new Pair("displayMode", "semi")}));
        try {
            semiSummaryPageFragment.getParentFragmentManager().P();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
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
    public static void K2(ANCContainerView aNCContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-9009476")) {
            iSurgeon.surgeon$dispatch("-9009476", new Object[]{aNCContainerView});
            return;
        }
        TLog.logw("placeOrder", "SemiSummarySticky", "link3 pageContainer childCount=" + aNCContainerView.getChildCount() + " height=" + aNCContainerView.getHeight());
    }

    public static void L2(PlaceOrderAHEAdapterDelegate placeOrderAHEAdapterDelegate, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265620988")) {
            iSurgeon.surgeon$dispatch("265620988", new Object[]{placeOrderAHEAdapterDelegate, list});
        } else if (placeOrderAHEAdapterDelegate != null) {
            kotlin.jvm.internal.i.e(list, "templates");
            placeOrderAHEAdapterDelegate.x(list);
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
    public static void M2(PlaceOrderHalfScreenActivity placeOrderHalfScreenActivity, SemiSummaryPageFragment semiSummaryPageFragment, ANCContainerView aNCContainerView, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1755006906")) {
            iSurgeon.surgeon$dispatch("1755006906", new Object[]{placeOrderHalfScreenActivity, semiSummaryPageFragment, aNCContainerView, list});
            return;
        }
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        List listB = p.b(list, placeOrderHalfScreenActivity != null && placeOrderHalfScreenActivity.getHasKrAgreementFloor());
        TLog.logw("placeOrder", "SemiSummarySticky", "link2 observe size=" + listB.size() + ' ' + p.c(listB));
        semiSummaryPageFragment.h.H().m(listB);
        aNCContainerView.post(new com.alibaba.aliexpress.android.search.core.ahe.common.a(aNCContainerView, 3));
    }

    public static final void N2(SemiSummaryPageFragment semiSummaryPageFragment, String str, String str2) {
        semiSummaryPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "534486077")) {
            iSurgeon.surgeon$dispatch("534486077", new Object[]{semiSummaryPageFragment, str, str2});
            return;
        }
        try {
            ke.i.H("PlaceOrder", "SemiPromoCodeApply", "PlaceOrder", i0.k(new Pair[]{new Pair("displayMode", "semi")}));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        semiSummaryPageFragment.d = true;
        semiSummaryPageFragment.e = str;
        semiSummaryPageFragment.G2(0, "semiSummaryPromoApply", i0.i(new Pair[]{new Pair("promotionInfo", str), new Pair("actionType", str2)}));
    }

    public static final void O2(SemiSummaryPageFragment semiSummaryPageFragment, int i, SemiSummaryData.SummaryLine summaryLine, SemiSummaryData.LineBlock lineBlock) {
        d80.h hVarA;
        boolean zA = false;
        semiSummaryPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501299886")) {
            iSurgeon.surgeon$dispatch("-1501299886", new Object[]{semiSummaryPageFragment, Integer.valueOf(i), summaryLine, lineBlock});
            return;
        }
        semiSummaryPageFragment.G2(i, "semiSummaryLineJump", i0.i(new Pair[]{new Pair("requestCode", Integer.valueOf(i)), new Pair("summaryLine", summaryLine)}));
        Context context = semiSummaryPageFragment.getContext();
        if (context == null) {
            return;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarH2 = semiSummaryPageFragment.H2();
        if (gVarH2 != null && (hVarA = gVarH2.a()) != null) {
            zA = kotlin.jvm.internal.i.a(hVarA.x(), Boolean.TRUE);
        }
        h.e(context, summaryLine, lineBlock, i, zA);
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.h
    public final boolean I2(@NotNull e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1664004827")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1664004827", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (aVar instanceof e80.a.j) {
            e80.a.j jVar = (e80.a.j) aVar;
            if (kotlin.jvm.internal.i.a(jVar.c(), "semiSummaryDataUpdated")) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1750196858")) {
                    return ((Boolean) iSurgeon2.surgeon$dispatch("1750196858", new Object[]{this, jVar})).booleanValue();
                }
                Object objA = jVar.a();
                String str = objA instanceof String ? (String) objA : null;
                SemiSummaryData semiSummaryDataF = com.aliexpress.android.placeorder.usecase.half.f.a.f(str);
                if (semiSummaryDataF != null) {
                    p.a(this, semiSummaryDataF);
                }
                if (str != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void P2() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-576723168")) {
            iSurgeon.surgeon$dispatch("-576723168", new Object[]{this});
            return;
        }
        TextView textView = this.f;
        if (textView == null) {
            return;
        }
        SemiSummaryData semiSummaryData = this.c;
        String str2 = null;
        if (semiSummaryData != null && (str = semiSummaryData.title) != null && !w.E(str)) {
            str2 = str;
        }
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        textView.setText(str2);
    }

    @Nullable
    public final LinearLayout Q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-71232172") ? (LinearLayout) iSurgeon.surgeon$dispatch("-71232172", new Object[]{this}) : this.g;
    }

    public final boolean R2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1907473258") ? ((Boolean) iSurgeon.surgeon$dispatch("-1907473258", new Object[]{this})).booleanValue() : this.d;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.aliexpress.android.placeorder.ui.half.SemiSummaryPageFragment$renderLines$1] */
    public final void S2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-389880562")) {
            iSurgeon.surgeon$dispatch("-389880562", new Object[]{this});
        } else {
            this.h.L().m(kotlin.collections.q.b(new m(this.c, new r(this.e, new SemiSummaryPageFragment$renderLines$renderContext$1(this), new SemiSummaryPageFragment$renderLines$renderContext$2(this)), new kv1.l<LinearLayout, kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.half.SemiSummaryPageFragment$renderLines$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((LinearLayout) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull LinearLayout linearLayout) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "355716330")) {
                        iSurgeon2.surgeon$dispatch("355716330", new Object[]{this, linearLayout});
                    } else {
                        kotlin.jvm.internal.i.f(linearLayout, "container");
                        this.this$0.T2(linearLayout);
                    }
                }
            })));
        }
    }

    public final void T2(@Nullable LinearLayout linearLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-853277442")) {
            iSurgeon.surgeon$dispatch("-853277442", new Object[]{this, linearLayout});
        } else {
            this.g = linearLayout;
        }
    }

    public final void U2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-317348874")) {
            iSurgeon.surgeon$dispatch("-317348874", new Object[]{this, Boolean.FALSE});
        } else {
            this.d = false;
        }
    }

    public final void V2(@Nullable SemiSummaryData semiSummaryData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-388490807")) {
            iSurgeon.surgeon$dispatch("-388490807", new Object[]{this, semiSummaryData});
        } else {
            this.c = semiSummaryData;
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.h
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-604228952")) {
            iSurgeon.surgeon$dispatch("-604228952", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        com.aliexpress.android.placeorder.usecase.half.f fVar = com.aliexpress.android.placeorder.usecase.half.f.a;
        Bundle arguments = getArguments();
        this.c = fVar.f(arguments != null ? arguments.getString("floatFragDataKey") : null);
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1612612572")) {
            return (View) iSurgeon.surgeon$dispatch("1612612572", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559530, viewGroup, false);
        kotlin.jvm.internal.i.e(viewInflate, "inflater.inflate(R.layou…y_page, container, false)");
        return viewInflate;
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-390417533")) {
            iSurgeon.surgeon$dispatch("-390417533", new Object[]{this});
        } else {
            l.f(this.g);
            super.onDestroyView();
        }
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        LiveData<List<AHETemplateItem>> aheTemplates;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782916545")) {
            iSurgeon.surgeon$dispatch("1782916545", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super.onViewCreated(view, bundle);
        this.f = (TextView) view.findViewById(2131366320);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1828701505")) {
            iSurgeon2.surgeon$dispatch("1828701505", new Object[]{this, view});
        } else {
            AEIconFontView aEIconFontViewFindViewById = view.findViewById(2131366307);
            if (aEIconFontViewFindViewById != null) {
                try {
                    if (com.aliexpress.service.utils.a.p(aEIconFontViewFindViewById.getContext())) {
                        aEIconFontViewFindViewById.setText(2131888392);
                    }
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
                aEIconFontViewFindViewById.setOnClickListener(new av0.q(this, 2));
            }
        }
        P2();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2045122272")) {
            iSurgeon3.surgeon$dispatch("-2045122272", new Object[]{this, view});
        } else {
            final ANCContainerView aNCContainerView = (ANCContainerView) view.findViewById(2131366314);
            if (aNCContainerView != null) {
                Lifecycle lifecycle = getLifecycle();
                kotlin.jvm.internal.i.e(lifecycle, "lifecycle");
                aNCContainerView.bindObserver(lifecycle);
                aNCContainerView.setEnabled(false);
                ANCAdapterHelper adapterHelper = aNCContainerView.getAdapterHelper();
                adapterHelper.n(new SemiSummaryContentDelegate(), IAncItemModel.INSTANCE.viewTypeId("native", "semi_summary_content", InitSecurityBridge.BLANK_STRING));
                PlaceOrderHalfScreenActivity activity = getActivity();
                final PlaceOrderHalfScreenActivity placeOrderHalfScreenActivity = activity instanceof PlaceOrderHalfScreenActivity ? activity : null;
                PlaceOrderAHEAdapterDelegate placeOrderAHEAdapterDelegateRegisterSubPageFloorDelegates = placeOrderHalfScreenActivity != null ? placeOrderHalfScreenActivity.registerSubPageFloorDelegates(adapterHelper) : null;
                if (placeOrderHalfScreenActivity != null && (aheTemplates = placeOrderHalfScreenActivity.getAheTemplates()) != null) {
                    aheTemplates.f(getViewLifecycleOwner(), new com.alibaba.global.verifysdk.sms.e(placeOrderAHEAdapterDelegateRegisterSubPageFloorDelegates, 1));
                }
                aNCContainerView.setViewModel(this.h);
                LiveData<List<IAncItemModel>> bottomSticky = placeOrderHalfScreenActivity != null ? placeOrderHalfScreenActivity.getBottomSticky() : null;
                StringBuilder sb = new StringBuilder("link1 host=");
                sb.append(placeOrderHalfScreenActivity != null);
                sb.append(" outlet=");
                sb.append(bottomSticky != null);
                sb.append(" delegate=");
                sb.append(placeOrderAHEAdapterDelegateRegisterSubPageFloorDelegates != null);
                TLog.logw("placeOrder", "SemiSummarySticky", sb.toString());
                if (bottomSticky != null) {
                    bottomSticky.f(getViewLifecycleOwner(), new f0() { // from class: com.aliexpress.android.placeorder.ui.half.o
                        public final void onChanged(Object obj) {
                            SemiSummaryPageFragment semiSummaryPageFragment = this;
                            SemiSummaryPageFragment.M2(placeOrderHalfScreenActivity, semiSummaryPageFragment, aNCContainerView, (List) obj);
                        }
                    });
                }
            }
        }
        S2();
    }
}
