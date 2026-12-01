package com.aliexpress.module.cart.widget;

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
    public final Context f29658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dialog f29659b;

    public enum DiyDialogGravity {
        GRAVITY_CENTER,
        GRAVITY_LEFT,
        GRAVITY_RIGHT,
        GRAVITY_TOP,
        GRAVITY_BOTTOM
    }

    public TransactionCommonDialog(@NonNull Context context, @NonNull View view) {
        Dialog dialog = new Dialog(context, 2131953013);
        this.f29659b = dialog;
        this.f29658a = context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637899328")) {
            iSurgeon.surgeon$dispatch("-1637899328", new Object[]{this, view});
            return;
        }
        dialog.setContentView(view);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-763448116")) {
        } else {
            Window window = dialog.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.dimAmount = 0.6f;
                window.setAttributes(attributes);
            }
        }
        DiyDialogGravity diyDialogGravity = DiyDialogGravity.GRAVITY_CENTER;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-668892418")) {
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
        if (InstrumentAPI.support(iSurgeon, "377309246")) {
            iSurgeon.surgeon$dispatch("377309246", new Object[]{this});
            return;
        }
        Dialog dialog = this.f29659b;
        if (dialog != null) {
            dialog.cancel();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1749311374")) {
            return;
        }
        Dialog dialog = this.f29659b;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void c() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772805833")) {
            return;
        }
        Dialog dialog = this.f29659b;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "130827406");
        Context context = this.f29658a;
        attributes.width = ((zSupport ? ((Integer) iSurgeon2.surgeon$dispatch("130827406", new Object[]{this, context})).intValue() : context.getResources().getDisplayMetrics().widthPixels) * 60) / 100;
        window.setAttributes(attributes);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651865545")) {
            iSurgeon.surgeon$dispatch("651865545", new Object[]{this});
            return;
        }
        Dialog dialog = this.f29659b;
        if (dialog != null) {
            dialog.show();
        }
    }
}
