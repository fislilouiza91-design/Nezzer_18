package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d4 extends q5 {
    public static final Pair x = new Pair("", 0L);
    public SharedPreferences c;
    public b4 d;
    public final a4 e;
    public final c4 f;
    public String g;
    public boolean h;
    public long i;
    public final a4 j;
    public final y3 k;
    public final c4 l;
    public final y3 m;
    public final a4 n;
    public final a4 o;
    public boolean p;
    public final y3 q;
    public final y3 r;
    public final a4 s;
    public final c4 t;
    public final c4 u;
    public final a4 v;
    public final z3 w;

    public d4(x4 x4Var) {
        super(x4Var);
        this.j = new a4(this, "session_timeout", 1800000L);
        this.k = new y3(this, "start_new_session", true);
        this.n = new a4(this, "last_pause_time", 0L);
        this.o = new a4(this, "session_id", 0L);
        this.l = new c4(this, "non_personalized_ads");
        this.m = new y3(this, "allow_remote_dynamite", false);
        this.e = new a4(this, "first_open_time", 0L);
        com.google.android.gms.common.internal.g.e("app_install_time");
        this.f = new c4(this, "app_instance_id");
        this.q = new y3(this, "app_backgrounded", false);
        this.r = new y3(this, "deep_link_retrieval_complete", false);
        this.s = new a4(this, "deep_link_retrieval_attempts", 0L);
        this.t = new c4(this, "firebase_feature_rollouts");
        this.u = new c4(this, "deferred_attribution_cache");
        this.v = new a4(this, "deferred_attribution_cache_timestamp", 0L);
        this.w = new z3(this);
    }

    @Override // com.google.android.gms.measurement.internal.q5
    public final boolean h() {
        return true;
    }

    @WorkerThread
    public final SharedPreferences k() {
        g();
        i();
        com.google.android.gms.common.internal.g.i(this.c);
        return this.c;
    }

    @WorkerThread
    public final u5 l() {
        g();
        return u5.b(k().getInt("consent_source", 100), k().getString("consent_settings", "G1"));
    }

    @WorkerThread
    public final void m(boolean z) {
        g();
        p3 p3Var = this.a.i;
        x4.k(p3Var);
        p3Var.n.b(Boolean.valueOf(z), "App measurement setting deferred collection");
        SharedPreferences.Editor editorEdit = k().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    public final boolean n(long j) {
        return j - this.j.a() > this.n.a();
    }

    @WorkerThread
    public final boolean o(int i) {
        int i2 = k().getInt("consent_source", 100);
        u5 u5Var = u5.c;
        return i <= i2;
    }
}
