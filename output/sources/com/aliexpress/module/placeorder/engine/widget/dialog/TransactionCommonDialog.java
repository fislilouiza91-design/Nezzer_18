package com.aliexpress.module.placeorder.engine.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class TransactionCommonDialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dialog f34604a;

    public enum DiyDialogGravity {
        GRAVITY_CENTER,
        GRAVITY_LEFT,
        GRAVITY_RIGHT,
        GRAVITY_TOP,
        GRAVITY_BOTTOM
    }

    public TransactionCommonDialog(@NonNull Context context, @NonNull View view) {
        Dialog dialog = new Dialog(context, 2131952268);
        this.f34604a = dialog;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-55725733")) {
            iSurgeon.surgeon$dispatch("-55725733", new Object[]{this, view});
            return;
        }
        dialog.setContentView(view);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1219297676")) {
        } else {
            Window window = dialog.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.dimAmount = 0.6f;
                window.setAttributes(attributes);
            }
        }
        c(DiyDialogGravity.GRAVITY_CENTER);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223987133")) {
            iSurgeon.surgeon$dispatch("-1223987133", new Object[]{this});
            return;
        }
        Dialog dialog = this.f34604a;
        if (dialog != null) {
            dialog.cancel();
        }
    }

    public final TransactionCommonDialog b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-72302244")) {
            return (TransactionCommonDialog) iSurgeon.surgeon$dispatch("-72302244", new Object[]{this, Boolean.FALSE});
        }
        Dialog dialog = this.f34604a;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    public final TransactionCommonDialog c(DiyDialogGravity diyDialogGravity) {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1105426937")) {
            return (TransactionCommonDialog) iSurgeon.surgeon$dispatch("1105426937", new Object[]{this, diyDialogGravity});
        }
        Dialog dialog = this.f34604a;
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (diyDialogGravity == DiyDialogGravity.GRAVITY_BOTTOM) {
                i12 = 80;
            } else if (diyDialogGravity == DiyDialogGravity.GRAVITY_CENTER) {
                i12 = 17;
            } else if (diyDialogGravity == DiyDialogGravity.GRAVITY_LEFT) {
                i12 = 8388611;
            } else if (diyDialogGravity == DiyDialogGravity.GRAVITY_RIGHT) {
                i12 = 8388613;
            } else if (diyDialogGravity == DiyDialogGravity.GRAVITY_TOP) {
                i12 = 48;
            } else {
                i12 = 17;
            }
            if (window != null) {
                window.getAttributes().gravity = i12;
            }
        }
        return this;
    }

    public final void d(int i12) {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563451959")) {
            return;
        }
        Dialog dialog = this.f34604a;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = i12;
        window.setAttributes(attributes);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1570042148")) {
            iSurgeon.surgeon$dispatch("1570042148", new Object[]{this});
            return;
        }
        Dialog dialog = this.f34604a;
        if (dialog != null) {
            dialog.show();
        }
    }
}
