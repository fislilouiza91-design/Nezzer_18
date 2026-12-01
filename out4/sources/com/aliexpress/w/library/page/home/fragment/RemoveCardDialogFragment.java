package com.aliexpress.w.library.page.home.fragment;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.a0;
import com.aliexpress.android.aeaicart.ui.dialog.z;
import com.aliexpress.w.library.dialog.BaseDialogFragment;
import hd1.h;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wa0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/home/fragment/RemoveCardDialogFragment;", "Lcom/aliexpress/w/library/dialog/BaseDialogFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RemoveCardDialogFragment extends BaseDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public h g;

    @Nullable
    public a h;

    public interface a {
        void X0();

        void h1();
    }

    public static void H2(RemoveCardDialogFragment removeCardDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-464830119")) {
            iSurgeon.surgeon$dispatch("-464830119", new Object[]{removeCardDialogFragment, view});
            return;
        }
        i.f(removeCardDialogFragment, "this$0");
        a aVar = removeCardDialogFragment.h;
        if (aVar != null) {
            aVar.h1();
        }
    }

    public static void I2(RemoveCardDialogFragment removeCardDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-906584614")) {
            iSurgeon.surgeon$dispatch("-906584614", new Object[]{removeCardDialogFragment, view});
            return;
        }
        i.f(removeCardDialogFragment, "this$0");
        a aVar = removeCardDialogFragment.h;
        if (aVar != null) {
            aVar.X0();
        }
    }

    @Override // com.aliexpress.w.library.dialog.BaseDialogFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "5613809")) {
            iSurgeon.surgeon$dispatch("5613809", new Object[]{this, view});
            return;
        }
        h hVarA = h.a(view);
        i.e(hVarA, "bind(root)");
        this.g = hVarA;
    }

    @Override // com.aliexpress.w.library.dialog.BaseDialogFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110748961")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1110748961", new Object[]{this})).intValue();
        }
        return 2131560039;
    }

    @Override // com.aliexpress.w.library.dialog.BaseDialogFragment
    public final void G2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1511713513")) {
            iSurgeon.surgeon$dispatch("1511713513", new Object[]{this});
            return;
        }
        h hVar = this.g;
        if (hVar == null) {
            i.o("mBinding");
            throw null;
        }
        hVar.a.setOnClickListener(new z(this, 4));
        h hVar2 = this.g;
        if (hVar2 != null) {
            hVar2.b.setOnClickListener(new a0(this, 6));
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    public final void J2(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1050674118")) {
            iSurgeon.surgeon$dispatch("-1050674118", new Object[]{this, aVar});
        } else {
            i.f(aVar, "listener");
            this.h = aVar;
        }
    }

    @Override // com.aliexpress.w.library.dialog.BaseDialogFragment
    public final void onStart() {
        int iD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248641916")) {
            iSurgeon.surgeon$dispatch("-248641916", new Object[]{this});
            return;
        }
        super.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (c.h()) {
            iD = c.d();
            int iA = c.a();
            if (iD > iA) {
                iD = iA;
            }
        } else {
            iD = -1;
        }
        if (iD != -1 && attributes != null) {
            attributes.width = (iD / 4) * 3;
        }
        if (window == null) {
            return;
        }
        window.setAttributes(attributes);
    }
}
