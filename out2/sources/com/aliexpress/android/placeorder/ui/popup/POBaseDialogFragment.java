package com.aliexpress.android.placeorder.ui.popup;

import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicDialogFragment;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/POBaseDialogFragment;", "Lcom/aliexpress/framework/base/AEBasicDialogFragment;", "<init>", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class POBaseDialogFragment extends AEBasicDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public com.aliexpress.android.placeorder.viewmodel.g g;

    @NotNull
    public final f h = new e80.b() { // from class: com.aliexpress.android.placeorder.ui.popup.f
        @Override // e80.b
        public final boolean G0(e80.a aVar) {
            return POBaseDialogFragment.F2(this.a, aVar);
        }
    };

    public static WindowInsetsCompat E2(View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632259621")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("-632259621", new Object[]{view, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(view, "v");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), windowInsetsCompat.a.f(2).d);
        return windowInsetsCompat;
    }

    public static boolean F2(POBaseDialogFragment pOBaseDialogFragment, e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588887150")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1588887150", new Object[]{pOBaseDialogFragment, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        return pOBaseDialogFragment.I2(aVar);
    }

    public final void G2(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "706229747")) {
            iSurgeon.surgeon$dispatch("706229747", new Object[]{this, gVar});
        } else {
            this.g = gVar;
        }
    }

    public final void H2(int i, @NotNull String str, @Nullable Object obj) {
        d80.g gVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1328064805")) {
            iSurgeon.surgeon$dispatch("-1328064805", new Object[]{this, str, Integer.valueOf(i), obj});
            return;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.g;
        if (gVar == null || (gVarB = gVar.b()) == null) {
            return;
        }
        gVarB.a(new e80.a.j(str, i, obj));
    }

    public boolean I2(@NotNull e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833273901")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1833273901", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        return false;
    }

    public boolean J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1559982797")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1559982797", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "571265159")) {
            iSurgeon.surgeon$dispatch("571265159", new Object[]{this});
            return;
        }
        try {
            dismissAllowingStateLoss();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1739453078")) {
            iSurgeon.surgeon$dispatch("1739453078", new Object[]{this, bundle});
            return;
        }
        super/*tf0.a*/.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getInt("PO_REQUEST_CODE_KEY");
        }
    }

    public void onStart() {
        d80.g gVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-285445458")) {
            iSurgeon.surgeon$dispatch("-285445458", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.n*/.onStart();
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.g;
        if (gVar == null || (gVarB = gVar.b()) == null) {
            return;
        }
        gVarB.e(this.h);
    }

    public final void onStop() {
        d80.g gVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834872824")) {
            iSurgeon.surgeon$dispatch("834872824", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.n*/.onStop();
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.g;
        if (gVar == null || (gVarB = gVar.b()) == null) {
            return;
        }
        gVarB.h(this.h);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "558988207")) {
            iSurgeon.surgeon$dispatch("558988207", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        c.c(dialog != null ? dialog.getWindow() : null);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1258264318")) {
            iSurgeon2.surgeon$dispatch("-1258264318", new Object[]{this, view});
            return;
        }
        if (J2() && Build.VERSION.SDK_INT >= 35) {
            e eVar = new e();
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.i.u(view, eVar);
            view.requestApplyInsets();
        }
    }
}
