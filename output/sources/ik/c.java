package ik;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.h;
import com.google.android.material.bottomsheet.i;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lik/c;", "Lcom/google/android/material/bottomsheet/i;", "<init>", "()V", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class c extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public h f56010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56011b = -2;

    public static void F2(c cVar, DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1563286971")) {
            iSurgeon.surgeon$dispatch("1563286971", new Object[]{cVar, dialogInterface});
        }
    }

    public static void G2(DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "393298396")) {
            iSurgeon.surgeon$dispatch("393298396", new Object[]{dialogInterface});
            return;
        }
        kotlin.jvm.internal.i.d(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((h) dialogInterface).findViewById(2131363070);
        if (viewFindViewById != null) {
            BottomSheetBehavior.D(viewFindViewById).H(3);
        }
    }

    @Nullable
    public final Dialog H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "447438794") ? (Dialog) iSurgeon.surgeon$dispatch("447438794", new Object[]{this}) : this.f56010a;
    }

    @Override // com.google.android.material.bottomsheet.i, androidx.fragment.app.n
    public void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1750163541")) {
            iSurgeon.surgeon$dispatch("1750163541", new Object[]{this});
            return;
        }
        try {
            super.dismissAllowingStateLoss();
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
    }

    @Override // com.google.android.material.bottomsheet.i, androidx.fragment.app.n
    public final void dismissAllowingStateLoss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1353011578")) {
            iSurgeon.surgeon$dispatch("1353011578", new Object[]{this});
            return;
        }
        try {
            super.dismissAllowingStateLoss();
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2049449295")) {
            iSurgeon.surgeon$dispatch("2049449295", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        View view = getView();
        ViewParent parent = view != null ? view.getParent() : null;
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view2.setBackgroundColor(0);
        }
    }

    @Override // com.google.android.material.bottomsheet.i, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.n
    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1101852675")) {
            return (Dialog) iSurgeon.surgeon$dispatch("1101852675", new Object[]{this, bundle});
        }
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new b());
        this.f56010a = (h) dialogOnCreateDialog;
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "893452924")) {
            iSurgeon.surgeon$dispatch("893452924", new Object[]{this});
            return;
        }
        super.onStart();
        h hVar = this.f56010a;
        if (hVar != null) {
            View viewFindViewById = hVar.findViewById(2131363070);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            int i12 = this.f56011b;
            layoutParams.height = i12;
            if (i12 >= 0) {
                BottomSheetBehavior bottomSheetBehaviorD = BottomSheetBehavior.D(viewFindViewById);
                kotlin.jvm.internal.i.e(bottomSheetBehaviorD, "from(bottomSheet)");
                bottomSheetBehaviorD.G(i12);
            }
            View view = getView();
            if (view != null) {
                view.requestLayout();
            }
            hVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ik.a
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    c.F2(this.f56009a, dialogInterface);
                }
            });
        }
    }
}
