package com.google.android.play.core.splitinstall;

import android.content.IntentSender;
import androidx.annotation.NonNull;
import com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b0 implements b {
    public final com.google.android.play.core.splitinstall.internal.l0 a;
    public final com.google.android.play.core.splitinstall.internal.l0 b;
    public final com.google.android.play.core.splitinstall.internal.l0 c;

    public b0(com.google.android.play.core.splitinstall.internal.l0 l0Var, com.google.android.play.core.splitinstall.internal.l0 l0Var2, com.google.android.play.core.splitinstall.internal.l0 l0Var3) {
        this.a = l0Var;
        this.b = l0Var2;
        this.c = l0Var3;
    }

    @Override // com.google.android.play.core.splitinstall.b
    @NonNull
    public final xi1.g<Void> a(int i) {
        return h().a(i);
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final boolean b(@NonNull d dVar, @NonNull FeatureLoadingActivity featureLoadingActivity, int i) throws IntentSender.SendIntentException {
        return h().b(dVar, featureLoadingActivity, i);
    }

    @Override // com.google.android.play.core.splitinstall.b
    @NonNull
    public final xi1.g<List<d>> c() {
        return h().c();
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final xi1.g<Integer> d(@NonNull c cVar) {
        return h().d(cVar);
    }

    @Override // com.google.android.play.core.splitinstall.b
    @NonNull
    public final Set<String> e() {
        return h().e();
    }

    @Override // com.google.android.play.core.splitinstall.b
    public final void f(@NonNull e eVar) {
        h().f(eVar);
    }

    @Override // com.google.android.play.core.splitinstall.b
    @NonNull
    public final Set<String> g() {
        return h().g();
    }

    public final b h() {
        return this.c.zza() != null ? (b) this.b.zza() : (b) this.a.zza();
    }
}
