package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j0 implements w {
    public final /* synthetic */ f a;
    public final /* synthetic */ Intent b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ l0 d;

    public j0(l0 l0Var, f fVar, Intent intent, Context context) {
        this.d = l0Var;
        this.a = fVar;
        this.b = intent;
        this.c = context;
    }

    @Override // com.google.android.play.core.splitinstall.w
    public final void a(@SplitInstallErrorCode int i) {
        f fVar = this.a;
        l0 l0Var = this.d;
        l0Var.g.post(new k0(l0Var, fVar, 6, i));
    }

    @Override // com.google.android.play.core.splitinstall.w
    public final void zza() {
        f fVar = this.a;
        l0 l0Var = this.d;
        l0Var.g.post(new k0(l0Var, fVar, 5, 0));
    }

    @Override // com.google.android.play.core.splitinstall.w
    public final void zzc() {
        Intent intent = this.b;
        if (intent.getBooleanExtra("triggered_from_app_after_verification", false)) {
            this.d.a.b("Splits copied and verified more than once.", new Object[0]);
        } else {
            intent.putExtra("triggered_from_app_after_verification", true);
            this.c.sendBroadcast(intent);
        }
    }
}
