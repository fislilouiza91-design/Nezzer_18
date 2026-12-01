package com.google.android.gms.common.api.internal;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.IntentFilter;
import android.os.Build;
import android.widget.ProgressBar;
import androidx.annotation.MainThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0 f43254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b1 f43255b;

    public a1(b1 b1Var, y0 y0Var) {
        this.f43255b = b1Var;
        this.f43254a = y0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.android.gms.common.api.internal.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.android.gms.common.api.internal.i, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    @MainThread
    public final void run() {
        if (this.f43255b.f43261b) {
            ConnectionResult connectionResult = this.f43254a.f43371b;
            if (connectionResult.hasResolution()) {
                b1 b1Var = this.f43255b;
                ?? r6 = b1Var.f43250a;
                Activity activityA = b1Var.a();
                PendingIntent resolution = connectionResult.getResolution();
                com.google.android.gms.common.internal.g.i(resolution);
                r6.startActivityForResult(GoogleApiActivity.zaa(activityA, resolution, this.f43254a.f43370a, false), 1);
                return;
            }
            b1 b1Var2 = this.f43255b;
            if (b1Var2.f43264e.a(b1Var2.a(), connectionResult.getErrorCode(), null) != null) {
                b1 b1Var3 = this.f43255b;
                b1Var3.f43264e.g(b1Var3.a(), b1Var3.f43250a, connectionResult.getErrorCode(), this.f43255b);
                return;
            }
            if (connectionResult.getErrorCode() != 18) {
                this.f43255b.i(connectionResult, this.f43254a.f43370a);
                return;
            }
            b1 b1Var4 = this.f43255b;
            com.google.android.gms.common.h hVar = b1Var4.f43264e;
            Activity activityA2 = b1Var4.a();
            hVar.getClass();
            ProgressBar progressBar = new ProgressBar(activityA2, null, R.attr.progressBarStyleLarge);
            progressBar.setIndeterminate(true);
            progressBar.setVisibility(0);
            AlertDialog.Builder builder = new AlertDialog.Builder(activityA2);
            builder.setView(progressBar);
            builder.setMessage(com.google.android.gms.common.internal.n.c(18, activityA2));
            builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
            AlertDialog alertDialogCreate = builder.create();
            com.google.android.gms.common.h.e(activityA2, alertDialogCreate, "GooglePlayServicesUpdatingDialog", b1Var4);
            b1 b1Var5 = this.f43255b;
            Context applicationContext = b1Var5.a().getApplicationContext();
            z0 z0Var = new z0(this, alertDialogCreate);
            b1Var5.f43264e.getClass();
            IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
            intentFilter.addDataScheme("package");
            zabx zabxVar = new zabx(z0Var);
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 33) {
                applicationContext.registerReceiver(zabxVar, intentFilter, i12 >= 33 ? 2 : 0);
            } else {
                applicationContext.registerReceiver(zabxVar, intentFilter);
            }
            zabxVar.zaa(applicationContext);
            if (com.google.android.gms.common.k.d(applicationContext)) {
                return;
            }
            b1 b1Var6 = this.f43255b;
            b1Var6.f43262c.set(null);
            mi1.e eVar = ((t) b1Var6).f43361g.f43314n;
            eVar.sendMessage(eVar.obtainMessage(3));
            if (alertDialogCreate.isShowing()) {
                alertDialogCreate.dismiss();
            }
            zabxVar.zab();
        }
    }
}
