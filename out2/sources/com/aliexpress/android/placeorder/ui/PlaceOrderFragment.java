package com.aliexpress.android.placeorder.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.painter.widget.RemoteImageViewExt;
import com.alibaba.global.payment.ui.viewholder2.d0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.half.SemiErrorPagePresentation;
import com.aliexpress.android.placeorder.ui.ahe.PlaceOrderAHEAdapterDelegate;
import com.aliexpress.android.placeorder.ui.half.PlaceOrderHalfScreenActivity;
import com.aliexpress.android.placeorder.ui.popup.PageErrorDialog;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel;
import com.aliexpress.framework.base.AEBasicFragment;
import com.google.android.material.snackbar.Snackbar;
import io.supercharge.shimmerlayout.ShimmerLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/PlaceOrderFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "<init>", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PlaceOrderFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public ANCContainerView a;

    @Nullable
    public ri.a b;

    @Nullable
    public PlaceOrderViewModel c;

    @Nullable
    public x0 d;

    @Nullable
    public PlaceOrderAHEAdapterDelegate e;

    @Nullable
    public ViewStub f;

    @Nullable
    public ShimmerLayout g;
    public boolean h = true;

    public static void E2(PlaceOrderFragment placeOrderFragment, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1787226903")) {
            iSurgeon.surgeon$dispatch("1787226903", new Object[]{placeOrderFragment, list});
            return;
        }
        PlaceOrderAHEAdapterDelegate placeOrderAHEAdapterDelegate = placeOrderFragment.e;
        if (placeOrderAHEAdapterDelegate != null) {
            kotlin.jvm.internal.i.e(list, "it");
            placeOrderAHEAdapterDelegate.x(list);
        }
    }

    public static void F2(PlaceOrderFragment placeOrderFragment, IAncItemModel iAncItemModel) {
        ANCContainerView aNCContainerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-229466430")) {
            iSurgeon.surgeon$dispatch("-229466430", new Object[]{placeOrderFragment, iAncItemModel});
        } else {
            if (iAncItemModel == null || (aNCContainerView = placeOrderFragment.a) == null) {
                return;
            }
            aNCContainerView.notifyItemDataSetChanged(iAncItemModel);
        }
    }

    public static void G2(PlaceOrderFragment placeOrderFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-502870427")) {
            iSurgeon.surgeon$dispatch("-502870427", new Object[]{placeOrderFragment, view});
            return;
        }
        PlaceOrderHalfScreenActivity activity = placeOrderFragment.getActivity();
        PlaceOrderHalfScreenActivity placeOrderHalfScreenActivity = activity instanceof PlaceOrderHalfScreenActivity ? activity : null;
        if (placeOrderHalfScreenActivity != null) {
            placeOrderHalfScreenActivity.closeWithExitAnimation$harness_placeorder_release();
            return;
        }
        FragmentActivity activity2 = placeOrderFragment.getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public static void H2(View view, PlaceOrderViewModel placeOrderViewModel, PlaceOrderFragment placeOrderFragment, String str) {
        ANCContainerView aNCContainerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-372987233")) {
            iSurgeon.surgeon$dispatch("-372987233", new Object[]{view, placeOrderViewModel, placeOrderFragment, str});
            return;
        }
        kotlin.jvm.internal.i.f(placeOrderViewModel, "$vm");
        if (str == null || str.equals("USER_NOT_AGREE_DIALOG")) {
            return;
        }
        if (!str.equals("USER_NOT_AGREE")) {
            Snackbar.g(view, str, 0).i();
            return;
        }
        List list = (List) placeOrderViewModel.L().d();
        int size = list != null ? list.size() : 0;
        if (size <= 0 || (aNCContainerView = placeOrderFragment.a) == null) {
            return;
        }
        ANCContainerView.scrollToPosition$default(aNCContainerView, size - 1, 0, false, 6, null);
    }

    public static void I2(View view, PlaceOrderFragment placeOrderFragment, PlaceOrderViewModel placeOrderViewModel, DialogData dialogData) {
        DialogData.ActionBtn actionBtn;
        DialogData.ActionBtn actionBtn2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334445703")) {
            iSurgeon.surgeon$dispatch("334445703", new Object[]{view, placeOrderFragment, placeOrderViewModel, dialogData});
            return;
        }
        kotlin.jvm.internal.i.f(placeOrderViewModel, "$vm");
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            return;
        }
        View viewFindViewWithTag = viewGroup.findViewWithTag("po_main_error_info");
        if (dialogData == null) {
            if (viewFindViewWithTag != null) {
                viewGroup.removeView(viewFindViewWithTag);
                return;
            }
            return;
        }
        com.aliexpress.android.placeorder.usecase.half.c cVar = com.aliexpress.android.placeorder.usecase.half.c.a;
        String content = dialogData.getContent();
        List<DialogData.ActionBtn> actionBtns = dialogData.getActionBtns();
        SemiErrorPagePresentation semiErrorPagePresentationA = cVar.a(content, (actionBtns == null || (actionBtn2 = (DialogData.ActionBtn) y.J(0, actionBtns)) == null) ? null : actionBtn2.getTitle());
        if (semiErrorPagePresentationA == SemiErrorPagePresentation.HIDDEN) {
            if (viewFindViewWithTag != null) {
                viewGroup.removeView(viewFindViewWithTag);
                return;
            }
            return;
        }
        View viewInflate = viewFindViewWithTag == null ? LayoutInflater.from(placeOrderFragment.requireContext()).inflate(2131559510, viewGroup, false) : viewFindViewWithTag;
        viewInflate.setId(2131365438);
        RemoteImageViewExt remoteImageViewExtFindViewById = viewInflate.findViewById(2131365844);
        TextView textView = (TextView) viewInflate.findViewById(2131367348);
        Button button = (Button) viewInflate.findViewById(2131362505);
        RemoteImageViewExt remoteImageViewExt = remoteImageViewExtFindViewById instanceof RemoteImageViewExt ? remoteImageViewExtFindViewById : null;
        if (remoteImageViewExt != null) {
            remoteImageViewExt.load(dialogData.getBgImgUrl());
        }
        if (textView != null) {
            textView.setText(dialogData.getContent());
        }
        if (semiErrorPagePresentationA != SemiErrorPagePresentation.IMAGE_TEXT_ONLY) {
            if (button != null) {
                button.setVisibility(0);
            }
            if (button != null) {
                List<DialogData.ActionBtn> actionBtns2 = dialogData.getActionBtns();
                button.setText((actionBtns2 == null || (actionBtn = (DialogData.ActionBtn) y.J(0, actionBtns2)) == null) ? null : actionBtn.getTitle());
            }
            if (button != null) {
                button.setOnClickListener(new com.alibaba.global.verifysdk.card.b(placeOrderFragment, 2));
            }
        } else if (button != null) {
            button.setVisibility(8);
        }
        if (placeOrderViewModel.u1().v()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1860533532")) {
                iSurgeon2.surgeon$dispatch("1860533532", new Object[]{placeOrderFragment, viewInflate});
            } else {
                ConstraintLayout constraintLayout = viewInflate instanceof ConstraintLayout ? (ConstraintLayout) viewInflate : null;
                if (constraintLayout != null) {
                    try {
                        View viewFindViewById = constraintLayout.findViewById(2131362505);
                        ViewGroup.LayoutParams layoutParams = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
                        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
                        if (layoutParams2 != null) {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                            layoutParams2.setMarginStart(placeOrderFragment.M2(12));
                            layoutParams2.setMarginEnd(placeOrderFragment.M2(12));
                            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = placeOrderFragment.M2(16);
                            viewFindViewById.setLayoutParams(layoutParams2);
                        }
                        if (constraintLayout.findViewById(2131365437) == null) {
                            View view2 = new View(placeOrderFragment.requireContext());
                            view2.setId(2131365437);
                            view2.setBackgroundColor(ContextCompat.b(placeOrderFragment.requireContext(), 2131100878));
                            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(0, placeOrderFragment.M2(1));
                            layoutParams3.q = 0;
                            layoutParams3.s = 0;
                            layoutParams3.j = 2131362505;
                            ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = placeOrderFragment.M2(12);
                            view2.setLayoutParams(layoutParams3);
                            constraintLayout.addView(view2);
                        }
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
            }
        }
        if (viewFindViewWithTag == null) {
            viewGroup.addView(viewInflate);
        }
    }

    public static void J2(PlaceOrderFragment placeOrderFragment, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1931418234")) {
            iSurgeon.surgeon$dispatch("-1931418234", new Object[]{placeOrderFragment, obj});
            return;
        }
        DialogData dialogData = obj instanceof DialogData ? (DialogData) obj : null;
        if (dialogData == null) {
            return;
        }
        try {
            PageErrorDialog pageErrorDialog = new PageErrorDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("floatFragDataKey", dialogData);
            pageErrorDialog.setArguments(bundle);
            pageErrorDialog.show(placeOrderFragment.getParentFragmentManager(), "PageErrorDialog");
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void K2(PlaceOrderFragment placeOrderFragment, PlaceOrderViewModel placeOrderViewModel, d80.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "805140494")) {
            iSurgeon.surgeon$dispatch("805140494", new Object[]{placeOrderFragment, placeOrderViewModel, eVar});
            return;
        }
        kotlin.jvm.internal.i.f(placeOrderViewModel, "$vm");
        if (eVar instanceof d80.e.c) {
            if (f80.d.a.a(placeOrderFragment.h, placeOrderViewModel.u1().E(), placeOrderViewModel.u1().v(), placeOrderViewModel.u1().w())) {
                placeOrderFragment.P2();
                return;
            }
            if (placeOrderFragment.b == null) {
                placeOrderFragment.b = new ri.a(placeOrderFragment.requireActivity(), placeOrderFragment.getString(2131890325));
            }
            ri.a aVar = placeOrderFragment.b;
            if (aVar != null) {
                aVar.show();
                return;
            }
            return;
        }
        if (eVar instanceof d80.e.d) {
            placeOrderFragment.h = false;
            placeOrderFragment.N2();
            ri.a aVar2 = placeOrderFragment.b;
            if (aVar2 != null) {
                aVar2.dismiss();
            }
            SwipeRefreshLayout swipeRefreshLayout = placeOrderFragment.a;
            if (swipeRefreshLayout == null) {
                return;
            }
            swipeRefreshLayout.setVisibility(0);
            return;
        }
        if (!(eVar instanceof d80.e.a)) {
            if (eVar instanceof d80.e.b) {
                placeOrderFragment.N2();
                ri.a aVar3 = placeOrderFragment.b;
                if (aVar3 != null) {
                    aVar3.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        placeOrderFragment.h = false;
        placeOrderFragment.N2();
        ri.a aVar4 = placeOrderFragment.b;
        if (aVar4 != null) {
            aVar4.dismiss();
        }
        SwipeRefreshLayout swipeRefreshLayout2 = placeOrderFragment.a;
        if (swipeRefreshLayout2 == null) {
            return;
        }
        swipeRefreshLayout2.setVisibility(8);
    }

    @Nullable
    public final x0 L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1588869826") ? (x0) iSurgeon.surgeon$dispatch("1588869826", new Object[]{this}) : this.d;
    }

    public final int M2(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1405825703") ? ((Integer) iSurgeon.surgeon$dispatch("-1405825703", new Object[]{this, Integer.valueOf(i)})).intValue() : (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void N2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "647575153")) {
            iSurgeon.surgeon$dispatch("647575153", new Object[]{this});
            return;
        }
        ShimmerLayout shimmerLayout = this.g;
        if (shimmerLayout != null) {
            shimmerLayout.stopShimmerAnimation();
        }
        ShimmerLayout shimmerLayout2 = this.g;
        if (shimmerLayout2 == null) {
            return;
        }
        shimmerLayout2.setVisibility(8);
    }

    public final void O2(@NotNull PlaceOrderViewModel placeOrderViewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1212257086")) {
            iSurgeon.surgeon$dispatch("1212257086", new Object[]{this, placeOrderViewModel});
        } else {
            kotlin.jvm.internal.i.f(placeOrderViewModel, "vm");
            this.c = placeOrderViewModel;
        }
    }

    public final void P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1269717868")) {
            iSurgeon.surgeon$dispatch("1269717868", new Object[]{this});
            return;
        }
        ViewStub viewStub = this.f;
        if (viewStub == null) {
            return;
        }
        if (this.g == null) {
            try {
                ShimmerLayout shimmerLayoutInflate = viewStub.inflate();
                this.g = shimmerLayoutInflate instanceof ShimmerLayout ? shimmerLayoutInflate : null;
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        ShimmerLayout shimmerLayout = this.g;
        if (shimmerLayout != null) {
            shimmerLayout.startShimmerAnimation();
        }
        ShimmerLayout shimmerLayout2 = this.g;
        if (shimmerLayout2 == null) {
            return;
        }
        shimmerLayout2.setVisibility(0);
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-130885395")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-130885395", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-325044415")) {
            return (View) iSurgeon.surgeon$dispatch("-325044415", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131559393, viewGroup, false);
    }

    public final void onDestroyView() {
        AHEngine aHEngineH;
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1029724286")) {
            iSurgeon.surgeon$dispatch("1029724286", new Object[]{this});
            return;
        }
        super.onDestroyView();
        try {
            ri.a aVar = this.b;
            if (aVar != null) {
                aVar.dismiss();
                lVar = kotlin.l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        this.b = null;
        x0 x0Var = this.d;
        if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
            aHEngineH.B();
        }
        this.d = null;
        this.e = null;
        this.g = null;
        this.f = null;
    }

    public final void onPause() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1112542489")) {
            iSurgeon.surgeon$dispatch("-1112542489", new Object[]{this});
            return;
        }
        super.onPause();
        x0 x0Var = this.d;
        if (x0Var == null || (aHEngineH = x0Var.h()) == null) {
            return;
        }
        aHEngineH.C();
    }

    public final void onResume() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1518707712")) {
            iSurgeon.surgeon$dispatch("1518707712", new Object[]{this});
            return;
        }
        super.onResume();
        x0 x0Var = this.d;
        if (x0Var == null || (aHEngineH = x0Var.h()) == null) {
            return;
        }
        aHEngineH.D();
    }

    public final void onStart() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069437701")) {
            iSurgeon.surgeon$dispatch("-1069437701", new Object[]{this});
            return;
        }
        super.onStart();
        x0 x0Var = this.d;
        if (x0Var == null || (aHEngineH = x0Var.h()) == null) {
            return;
        }
        aHEngineH.I();
    }

    public final void onStop() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "116846091")) {
            iSurgeon.surgeon$dispatch("116846091", new Object[]{this});
            return;
        }
        super.onStop();
        x0 x0Var = this.d;
        if (x0Var == null || (aHEngineH = x0Var.h()) == null) {
            return;
        }
        aHEngineH.J();
    }

    public final void onViewCreated(@NotNull final View view, @Nullable Bundle bundle) {
        FragmentActivity activity;
        ANCAdapterHelper adapterHelper;
        x0 x0Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-847104388")) {
            iSurgeon.surgeon$dispatch("-847104388", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        this.a = (ANCContainerView) view.findViewById(2131362218);
        this.f = (ViewStub) view.findViewById(2131366574);
        PlaceOrderViewModel placeOrderViewModel = this.c;
        d80.h hVarU1 = placeOrderViewModel != null ? placeOrderViewModel.u1() : null;
        if (f80.d.a.a(this.h, hVarU1 != null && hVarU1.E(), hVarU1 != null && hVarU1.v(), hVarU1 != null && hVarU1.w())) {
            P2();
        }
        ANCContainerView aNCContainerView = this.a;
        RecyclerView recyclerView = aNCContainerView != null ? aNCContainerView.getRecyclerView() : null;
        if (recyclerView != null) {
            recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        }
        final PlaceOrderViewModel placeOrderViewModel2 = this.c;
        if (placeOrderViewModel2 == null || (activity = getActivity()) == null) {
            return;
        }
        placeOrderViewModel2.J1(new g(placeOrderViewModel2.u1(), placeOrderViewModel2.j1(), activity, activity instanceof ke.f ? (ke.f) activity : null));
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1193431539");
        i iVar = i.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("1193431539", new Object[]{this});
        } else {
            this.d = iVar.a();
        }
        ANCContainerView aNCContainerView2 = this.a;
        if (aNCContainerView2 != null) {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.i.d(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            Lifecycle lifecycle = activity2.getLifecycle();
            kotlin.jvm.internal.i.e(lifecycle, "activity as AppCompatActivity).lifecycle");
            aNCContainerView2.bindObserver(lifecycle);
        }
        ANCContainerView aNCContainerView3 = this.a;
        if (aNCContainerView3 != null) {
            aNCContainerView3.setViewModel(placeOrderViewModel2);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2014500441")) {
            iSurgeon3.surgeon$dispatch("-2014500441", new Object[]{this});
        } else {
            ANCContainerView aNCContainerView4 = this.a;
            if (aNCContainerView4 != null && (adapterHelper = aNCContainerView4.getAdapterHelper()) != null && (x0Var = this.d) != null) {
                this.e = iVar.b(adapterHelper, x0Var, new kv1.a<com.aliexpress.android.placeorder.viewmodel.g>() { // from class: com.aliexpress.android.placeorder.ui.PlaceOrderFragment$registerFloorDelegates$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @Nullable
                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final com.aliexpress.android.placeorder.viewmodel.g m875invoke() {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "1528605780")) {
                            return (com.aliexpress.android.placeorder.viewmodel.g) iSurgeon4.surgeon$dispatch("1528605780", new Object[]{this});
                        }
                        PlaceOrderViewModel placeOrderViewModel3 = this.this$0.c;
                        if (placeOrderViewModel3 != null) {
                            return placeOrderViewModel3.e1();
                        }
                        return null;
                    }
                });
            }
        }
        placeOrderViewModel2.c1().f(getViewLifecycleOwner(), new com.alibaba.global.payment.ui.viewholder2.y(this, 2));
        placeOrderViewModel2.n1().f(getViewLifecycleOwner(), new com.aliexpress.anc.core.container.c(this, 1));
        placeOrderViewModel2.H0().f(getViewLifecycleOwner(), new f0() { // from class: com.aliexpress.android.placeorder.ui.j
            public final void onChanged(Object obj) {
                PlaceOrderFragment.K2(this.a, placeOrderViewModel2, (d80.e) obj);
            }
        });
        placeOrderViewModel2.T1().f(getViewLifecycleOwner(), new d0(this, 3));
        placeOrderViewModel2.i1().f(getViewLifecycleOwner(), new f0() { // from class: com.aliexpress.android.placeorder.ui.k
            public final void onChanged(Object obj) {
                PlaceOrderFragment.H2(view, placeOrderViewModel2, this, (String) obj);
            }
        });
        placeOrderViewModel2.w1().f(getViewLifecycleOwner(), new f0() { // from class: com.aliexpress.android.placeorder.ui.l
            public final void onChanged(Object obj) {
                PlaceOrderFragment.I2(view, this, placeOrderViewModel2, (DialogData) obj);
            }
        });
    }
}
