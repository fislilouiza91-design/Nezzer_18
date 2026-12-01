package com.aliexpress.module.shippingaddress.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class AddrTransactionCommonDialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dialog f36494a;

    public enum DiyDialogGravity {
        GRAVITY_CENTER,
        GRAVITY_LEFT,
        GRAVITY_RIGHT,
        GRAVITY_TOP,
        GRAVITY_BOTTOM
    }

    public AddrTransactionCommonDialog(@NonNull Context context, @NonNull View view) {
        Dialog dialog = new Dialog(context, 2131953133);
        this.f36494a = dialog;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "977987846")) {
            iSurgeon.surgeon$dispatch("977987846", new Object[]{this, view});
            return;
        }
        dialog.setContentView(view);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        c(0.2f);
        DiyDialogGravity diyDialogGravity = DiyDialogGravity.GRAVITY_CENTER;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1122275676")) {
            return;
        }
        Window window = dialog.getWindow();
        int i12 = diyDialogGravity == DiyDialogGravity.GRAVITY_BOTTOM ? 80 : 17;
        if (window != null) {
            window.getAttributes().gravity = i12;
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1484774456")) {
            iSurgeon.surgeon$dispatch("1484774456", new Object[]{this});
            return;
        }
        Dialog dialog = this.f36494a;
        if (dialog != null) {
            dialog.cancel();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1629971993")) {
            return;
        }
        Dialog dialog = this.f36494a;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }

    public final void c(float f12) {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "186366221")) {
            return;
        }
        Dialog dialog = this.f36494a;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = f12;
        window.setAttributes(attributes);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1667714417")) {
            iSurgeon.surgeon$dispatch("-1667714417", new Object[]{this});
            return;
        }
        Dialog dialog = this.f36494a;
        if (dialog != null) {
            dialog.show();
        }
    }
}
