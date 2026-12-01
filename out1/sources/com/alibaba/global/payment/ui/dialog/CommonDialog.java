package com.alibaba.global.payment.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import com.alibaba.global.payment.sdk.util.h;
import com.alibaba.global.payment.ui.widgets.CardCvvLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class CommonDialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dialog f11223b;

    public enum DiyDialogGravity {
        GRAVITY_CENTER,
        GRAVITY_LEFT,
        GRAVITY_RIGHT,
        GRAVITY_TOP,
        GRAVITY_BOTTOM
    }

    public CommonDialog(@NonNull Context context, @NonNull View view) {
        this(context, view, 2131953180);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "585541389")) {
            iSurgeon.surgeon$dispatch("585541389", new Object[]{this});
            return;
        }
        Dialog dialog = this.f11223b;
        if (dialog != null) {
            try {
                dialog.cancel();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-502573457")) {
            return;
        }
        Dialog dialog = this.f11223b;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1717017849")) {
            return;
        }
        Dialog dialog = this.f11223b;
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    public final void d(DiyDialogGravity diyDialogGravity) {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1751052943")) {
            return;
        }
        Dialog dialog = this.f11223b;
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (diyDialogGravity == DiyDialogGravity.GRAVITY_BOTTOM) {
                i10 = 80;
            } else if (diyDialogGravity == DiyDialogGravity.GRAVITY_CENTER) {
                i10 = 17;
            } else if (diyDialogGravity == DiyDialogGravity.GRAVITY_LEFT) {
                i10 = 8388611;
            } else if (diyDialogGravity == DiyDialogGravity.GRAVITY_RIGHT) {
                i10 = 8388613;
            } else if (diyDialogGravity == DiyDialogGravity.GRAVITY_TOP) {
                i10 = 48;
            } else {
                i10 = 17;
            }
            if (window != null) {
                window.getAttributes().gravity = i10;
            }
        }
    }

    public final void e() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-767935535")) {
            return;
        }
        Dialog dialog = this.f11223b;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = (h.b(this.f11222a) * 70) / 100;
        window.setAttributes(attributes);
    }

    public final void f() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1015408972")) {
            return;
        }
        Dialog dialog = this.f11223b;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = (h.c(this.f11222a) * 80) / 100;
        window.setAttributes(attributes);
    }

    public final void g(CardCvvLayout.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-985176107")) {
            return;
        }
        Dialog dialog = this.f11223b;
        if (dialog != null) {
            dialog.setOnDismissListener(aVar);
        }
    }

    public final void h() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "30331593")) {
            return;
        }
        Dialog dialog = this.f11223b;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(2131952230);
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-311248614")) {
            iSurgeon.surgeon$dispatch("-311248614", new Object[]{this});
            return;
        }
        Dialog dialog = this.f11223b;
        if (dialog == null || dialog.isShowing()) {
            return;
        }
        try {
            dialog.show();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public CommonDialog(@NonNull Context context, @NonNull View view, @StyleRes int i10) {
        Dialog dialog = new Dialog(context, i10);
        this.f11223b = dialog;
        this.f11222a = context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-150831663")) {
            iSurgeon.surgeon$dispatch("-150831663", new Object[]{this, view});
            return;
        }
        dialog.setContentView(view);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1476275403")) {
        } else {
            Window window = dialog.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.dimAmount = 0.2f;
                window.setAttributes(attributes);
            }
        }
        d(DiyDialogGravity.GRAVITY_CENTER);
    }
}
