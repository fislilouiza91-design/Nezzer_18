package com.aliexpress.w.library.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class TransactionCommonDialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dialog f41022a;

    public enum DiyDialogGravity {
        GRAVITY_CENTER,
        GRAVITY_LEFT,
        GRAVITY_RIGHT,
        GRAVITY_TOP,
        GRAVITY_BOTTOM
    }

    public TransactionCommonDialog(@NonNull Context context, @NonNull View view) {
        Dialog dialog = new Dialog(context, 2131951683);
        this.f41022a = dialog;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560139654")) {
            iSurgeon.surgeon$dispatch("-560139654", new Object[]{this, view});
            return;
        }
        dialog.setContentView(view);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1113866955")) {
        } else {
            Window window = dialog.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.dimAmount = 0.2f;
                window.setAttributes(attributes);
            }
        }
        DiyDialogGravity diyDialogGravity = DiyDialogGravity.GRAVITY_CENTER;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1986345196")) {
            return;
        }
        Window window2 = dialog.getWindow();
        int i12 = diyDialogGravity == DiyDialogGravity.GRAVITY_BOTTOM ? 80 : 17;
        if (window2 != null) {
            window2.getAttributes().gravity = i12;
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1352376388")) {
            iSurgeon.surgeon$dispatch("1352376388", new Object[]{this});
            return;
        }
        Dialog dialog = this.f41022a;
        if (dialog != null) {
            dialog.cancel();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "21591811")) {
            return;
        }
        Dialog dialog = this.f41022a;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-147964669")) {
            iSurgeon.surgeon$dispatch("-147964669", new Object[]{this});
            return;
        }
        Dialog dialog = this.f41022a;
        if (dialog != null) {
            dialog.show();
        }
    }
}
