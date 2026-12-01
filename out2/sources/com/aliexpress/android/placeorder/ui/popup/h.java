package com.aliexpress.android.placeorder.ui.popup;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/h;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class h extends Fragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public com.aliexpress.android.placeorder.viewmodel.g a;

    @NotNull
    public final g b = new e80.b() { // from class: com.aliexpress.android.placeorder.ui.popup.g
        @Override // e80.b
        public final boolean G0(e80.a aVar) {
            return h.E2(this.a, aVar);
        }
    };

    public static boolean E2(h hVar, e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "3102606")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("3102606", new Object[]{hVar, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        return hVar.I2(aVar);
    }

    public final void F2(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "672047850")) {
            iSurgeon.surgeon$dispatch("672047850", new Object[]{this, gVar});
        } else {
            this.a = gVar;
        }
    }

    public final void G2(int i, @NotNull String str, @Nullable Object obj) {
        d80.g gVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-242181628")) {
            iSurgeon.surgeon$dispatch("-242181628", new Object[]{this, str, Integer.valueOf(i), obj});
            return;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.a;
        if (gVar == null || (gVarB = gVar.b()) == null) {
            return;
        }
        gVarB.a(new e80.a.j(str, i, obj));
    }

    @Nullable
    public final com.aliexpress.android.placeorder.viewmodel.g H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "377445650") ? (com.aliexpress.android.placeorder.viewmodel.g) iSurgeon.surgeon$dispatch("377445650", new Object[]{this}) : this.a;
    }

    public boolean I2(@NotNull e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-643975914")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-643975914", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        return false;
    }

    public void onCreate(@Nullable Bundle bundle) {
        d80.g gVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1946950477")) {
            iSurgeon.surgeon$dispatch("1946950477", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getInt("PO_REQUEST_CODE_KEY");
        }
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.a;
        if (gVar == null || (gVarB = gVar.b()) == null) {
            return;
        }
        gVarB.e(this.b);
    }

    public final void onDestroy() {
        d80.g gVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2139569613")) {
            iSurgeon.surgeon$dispatch("2139569613", new Object[]{this});
            return;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.a;
        if (gVar != null && (gVarB = gVar.b()) != null) {
            gVarB.h(this.b);
        }
        super.onDestroy();
    }
}
