package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import androidx.annotation.Nullable;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class x0 {
    public final z0 a;
    public final IntentFilter b;
    public final Context c;
    public final HashSet d = new HashSet();

    @Nullable
    public w0 e = null;
    public volatile boolean f = false;

    public x0(z0 z0Var, IntentFilter intentFilter, Context context) {
        this.a = z0Var;
        this.b = intentFilter;
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext != null ? applicationContext : context;
    }

    public final synchronized void a(com.google.android.play.core.splitinstall.e eVar) {
        this.a.d("registerListener", new Object[0]);
        if (eVar == null) {
            throw new NullPointerException("Registered Play Core listener should not be null.");
        }
        this.d.add(eVar);
        c();
    }

    public final synchronized void b(com.google.android.play.core.splitinstall.d dVar) {
        Iterator it = new HashSet(this.d).iterator();
        while (it.hasNext()) {
            ((vj1.a) it.next()).a(dVar);
        }
    }

    public final void c() {
        w0 w0Var;
        if ((this.f || !this.d.isEmpty()) && this.e == null) {
            w0 w0Var2 = new w0(this);
            this.e = w0Var2;
            if (Build.VERSION.SDK_INT >= 33) {
                com.aliexpress.service.utils.n.c(this.c, w0Var2, this.b);
            } else {
                this.c.registerReceiver(w0Var2, this.b);
            }
        }
        if (this.f || !this.d.isEmpty() || (w0Var = this.e) == null) {
            return;
        }
        this.c.unregisterReceiver(w0Var);
        this.e = null;
    }
}
