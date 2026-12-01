package com.aliexpress.android.placeorder.ui.popup;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.felin.optional.bottomsheet.BottomSheetLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.v;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/UseCouponDialogFragment;", "Lcom/aliexpress/android/placeorder/ui/popup/POBaseDialogFragment;", "Lhj/b;", "<init>", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class UseCouponDialogFragment extends POBaseDialogFragment implements hj.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public BottomSheetLayout i;

    @Nullable
    public LayoutInflater j;

    @Nullable
    public ViewGroup k;

    public static void K2(UseCouponDialogFragment useCouponDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1746930793")) {
            iSurgeon.surgeon$dispatch("1746930793", new Object[]{useCouponDialogFragment, view});
        } else {
            useCouponDialogFragment.M2();
        }
    }

    public static void L2(UseCouponDialogFragment useCouponDialogFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1685353530")) {
            iSurgeon.surgeon$dispatch("-1685353530", new Object[]{useCouponDialogFragment});
            return;
        }
        LayoutInflater layoutInflater = useCouponDialogFragment.j;
        kotlin.jvm.internal.i.c(layoutInflater);
        View viewN2 = useCouponDialogFragment.N2(layoutInflater);
        ViewGroup viewGroup = useCouponDialogFragment.k;
        TextView textView = viewGroup != null ? (TextView) viewGroup.findViewById(2131367294) : null;
        if (textView != null) {
            textView.setText(useCouponDialogFragment.P2());
        }
        ViewGroup viewGroup2 = useCouponDialogFragment.k;
        if (viewGroup2 != null) {
            viewGroup2.addView(viewN2);
        }
        BottomSheetLayout bottomSheetLayout = useCouponDialogFragment.i;
        if (bottomSheetLayout != null) {
            bottomSheetLayout.addView(new View(useCouponDialogFragment.getContext()));
        }
        BottomSheetLayout bottomSheetLayout2 = useCouponDialogFragment.i;
        if (bottomSheetLayout2 != null) {
            bottomSheetLayout2.showWithSheetView(useCouponDialogFragment.k, (hj.c) null, useCouponDialogFragment);
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final boolean J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1203634748")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1203634748", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public void M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1284301005")) {
            iSurgeon.surgeon$dispatch("1284301005", new Object[]{this});
            return;
        }
        BottomSheetLayout bottomSheetLayout = this.i;
        if (bottomSheetLayout != null) {
            bottomSheetLayout.dismissSheet();
        }
    }

    @NotNull
    public abstract View N2(@NotNull LayoutInflater layoutInflater);

    @Nullable
    public final BottomSheetLayout O2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1175424018") ? (BottomSheetLayout) iSurgeon.surgeon$dispatch("1175424018", new Object[]{this}) : this.i;
    }

    @Nullable
    public abstract String P2();

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1302635349")) {
            iSurgeon.surgeon$dispatch("-1302635349", new Object[]{this, configuration});
            return;
        }
        kotlin.jvm.internal.i.f(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        BottomSheetLayout bottomSheetLayout = this.i;
        if (bottomSheetLayout != null) {
            bottomSheetLayout.resetLayout();
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1512251053")) {
            iSurgeon.surgeon$dispatch("1512251053", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            setStyle(1, 2131952031);
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewFindViewById;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038433097")) {
            return (View) iSurgeon.surgeon$dispatch("-2038433097", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559504, (ViewGroup) null);
        kotlin.jvm.internal.i.d(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.k = (ViewGroup) viewInflate;
        this.i = new BottomSheetLayout(getContext());
        ViewGroup viewGroup2 = this.k;
        if (viewGroup2 != null) {
        }
        ViewGroup viewGroup3 = this.k;
        if (viewGroup3 != null && (viewFindViewById = viewGroup3.findViewById(2131362576)) != null) {
            viewFindViewById.setOnClickListener(new com.aliexpress.android.aeaicart.ui.dialog.n(this, 3));
        }
        this.j = layoutInflater;
        return this.i;
    }

    public final void onDismissed(@Nullable BottomSheetLayout bottomSheetLayout) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1629760645")) {
            iSurgeon.surgeon$dispatch("-1629760645", new Object[]{this, bottomSheetLayout});
            return;
        }
        try {
            dismiss();
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, th2, new Object[0]);
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1918472902")) {
            iSurgeon.surgeon$dispatch("1918472902", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super.onViewCreated(view, bundle);
        BottomSheetLayout bottomSheetLayout = this.i;
        ViewGroup viewGroup = this.k;
        if (bottomSheetLayout != null && viewGroup != null) {
            c.b(bottomSheetLayout, viewGroup);
        }
        v.a(this.i, new com.alibaba.aliexpresshd.home.splash.k(this, 1));
        BottomSheetLayout bottomSheetLayout2 = this.i;
        if (bottomSheetLayout2 != null) {
            bottomSheetLayout2.setFocusableInTouchMode(true);
        }
        BottomSheetLayout bottomSheetLayout3 = this.i;
        if (bottomSheetLayout3 != null) {
            bottomSheetLayout3.requestFocus();
        }
    }
}
