package com.alibaba.global.payment.ui.fragments;

import android.R;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.n;
import com.alibaba.global.payment.ui.widgets.PaymentLinearContainerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hk.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/ui/fragments/k;", "Landroidx/fragment/app/n;", "<init>", "()V", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class k extends n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f11278c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public ArrayList f11279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ck.a f11280b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final k a(@NotNull ArrayList arrayList) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1085397535")) {
                return (k) iSurgeon.surgeon$dispatch("1085397535", new Object[]{this, null, arrayList});
            }
            k kVar = new k();
            kVar.G2(arrayList);
            kVar.setArguments(new Bundle());
            return kVar;
        }
    }

    public k() {
        ck.a aVar = new ck.a();
        aVar.f4742a = new LinkedHashMap<>();
        this.f11280b = aVar;
    }

    @Nullable
    public final List<o> E2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-426093865") ? (List) iSurgeon.surgeon$dispatch("-426093865", new Object[]{this}) : this.f11279a;
    }

    public void F2(@NotNull ck.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1959970048")) {
            iSurgeon.surgeon$dispatch("1959970048", new Object[]{this, aVar});
        } else {
            kotlin.jvm.internal.i.f(aVar, "viewHolderProvider");
        }
    }

    public final void G2(@NotNull List<? extends o> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813553195")) {
            iSurgeon.surgeon$dispatch("-813553195", new Object[]{this, list});
        } else {
            this.f11279a = (ArrayList) list;
        }
    }

    public void H2() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-44514925")) {
            iSurgeon.surgeon$dispatch("-44514925", new Object[]{this});
            return;
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(false);
        }
        Dialog dialog3 = getDialog();
        if ((dialog3 != null ? dialog3.getWindow() : null) != null) {
            Dialog dialog4 = getDialog();
            View decorView = (dialog4 == null || (window = dialog4.getWindow()) == null) ? null : window.getDecorView();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1893898217")) {
                iSurgeon2.surgeon$dispatch("1893898217", new Object[]{this, decorView});
            } else if (decorView != null) {
                decorView.setBackgroundColor(getResources().getColor(R.color.transparent));
            }
            Dialog dialog5 = getDialog();
            Window window2 = dialog5 != null ? dialog5.getWindow() : null;
            if (window2 != null) {
                window2.setLayout(-1, -2);
            }
        }
    }

    public void I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "65271893")) {
            iSurgeon.surgeon$dispatch("65271893", new Object[]{this});
        } else {
            setStyle(1, 2131952137);
        }
    }

    @Override // androidx.fragment.app.n
    public final void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-508301116")) {
            iSurgeon.surgeon$dispatch("-508301116", new Object[]{this});
            return;
        }
        try {
            super.dismissAllowingStateLoss();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1083312320")) {
            iSurgeon.surgeon$dispatch("-1083312320", new Object[]{this, bundle});
        } else {
            super.onActivityCreated(bundle);
            H2();
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-319319469")) {
            iSurgeon.surgeon$dispatch("-319319469", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        I2();
        ArrayList arrayList = this.f11279a;
        if (arrayList == null || arrayList.isEmpty()) {
            dismiss();
        } else {
            F2(this.f11280b);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1953164463")) {
            return (View) iSurgeon.surgeon$dispatch("-1953164463", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        return LayoutInflater.from(getContext()).inflate(2131560351, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "857142380")) {
            iSurgeon.surgeon$dispatch("857142380", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super.onViewCreated(view, bundle);
        PaymentLinearContainerView paymentLinearContainerView = (PaymentLinearContainerView) view.findViewById(2131364635);
        FragmentActivity activity = getActivity();
        jk.c cVar = new jk.c();
        cVar.f14261d = new HashMap<>();
        cVar.f14259b = paymentLinearContainerView;
        cVar.f14260c = this.f11280b;
        paymentLinearContainerView.setAdapter(cVar);
        cVar.c(this.f11279a);
        cVar.f();
        com.alibaba.global.payment.ui.edge.a.d(view);
    }
}
