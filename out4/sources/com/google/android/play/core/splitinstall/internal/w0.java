package com.google.android.play.core.splitinstall.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w0 extends BroadcastReceiver {
    public final /* synthetic */ x0 a;

    public /* synthetic */ w0(x0 x0Var) {
        this.a = x0Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        com.google.android.play.core.splitinstall.l0 l0Var = (com.google.android.play.core.splitinstall.l0) this.a;
        l0Var.getClass();
        Bundle bundleExtra = intent.getBundleExtra("session_state");
        if (bundleExtra == null) {
            return;
        }
        com.google.android.play.core.splitinstall.f fVarM = com.google.android.play.core.splitinstall.d.m(bundleExtra);
        l0Var.a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", fVarM);
        com.google.android.play.core.splitinstall.y yVarZza = l0Var.h.zza();
        if (fVarM.b != 3 || yVarZza == null) {
            l0Var.e(fVarM);
        } else {
            yVarZza.a(fVarM.i, new com.google.android.play.core.splitinstall.j0(l0Var, fVarM, intent, context));
        }
    }
}
