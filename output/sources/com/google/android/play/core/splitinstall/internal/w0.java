package com.google.android.play.core.splitinstall.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f46307a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        com.google.android.play.core.splitinstall.l0 l0Var = (com.google.android.play.core.splitinstall.l0) this.f46307a;
        l0Var.getClass();
        Bundle bundleExtra = intent.getBundleExtra("session_state");
        if (bundleExtra == null) {
            return;
        }
        com.google.android.play.core.splitinstall.f fVarM = com.google.android.play.core.splitinstall.d.m(bundleExtra);
        l0Var.f46308a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", fVarM);
        com.google.android.play.core.splitinstall.y yVarZza = l0Var.f46330h.zza();
        if (fVarM.f46205b != 3 || yVarZza == null) {
            l0Var.e(fVarM);
        } else {
            yVarZza.a(fVarM.f46212i, new com.google.android.play.core.splitinstall.j0(l0Var, fVarM, intent, context));
        }
    }
}
