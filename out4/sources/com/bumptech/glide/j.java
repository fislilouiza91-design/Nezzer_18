package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.view.View;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.manager.o;
import com.bumptech.glide.manager.p;
import com.bumptech.glide.manager.v;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class j implements ComponentCallbacks2, com.bumptech.glide.manager.k {
    public static final com.bumptech.glide.request.g k = new com.bumptech.glide.request.g().e(Bitmap.class).o();
    public static final com.bumptech.glide.request.g l = new com.bumptech.glide.request.g().e(nf1.c.class).o();
    public final Glide a;
    public final Context b;
    public final com.bumptech.glide.manager.j c;

    @GuardedBy("this")
    public final p d;

    @GuardedBy("this")
    public final o e;

    @GuardedBy("this")
    public final v f;
    public final a g;
    public final com.bumptech.glide.manager.b h;
    public final CopyOnWriteArrayList<com.bumptech.glide.request.f<Object>> i;

    @GuardedBy("this")
    public com.bumptech.glide.request.g j;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar = j.this;
            jVar.c.b(jVar);
        }
    }

    public class c implements com.bumptech.glide.manager.b.a {

        @GuardedBy("RequestManager.this")
        public final p a;

        public c(p pVar) {
            this.a = pVar;
        }

        @Override // com.bumptech.glide.manager.b.a
        public final void a(boolean z) {
            if (z) {
                synchronized (j.this) {
                    p pVar = this.a;
                    for (com.bumptech.glide.request.d dVar : m.e(pVar.a)) {
                        if (!dVar.f() && !dVar.c()) {
                            dVar.j();
                            if (pVar.c) {
                                pVar.b.add(dVar);
                            } else {
                                dVar.begin();
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        new com.bumptech.glide.request.g().f(com.bumptech.glide.load.engine.i.b).A(Priority.LOW).H(true);
    }

    public j(@NonNull Glide glide, @NonNull com.bumptech.glide.manager.j jVar, @NonNull o oVar, @NonNull Context context) {
        com.bumptech.glide.request.g gVar;
        p pVar = new p();
        com.bumptech.glide.manager.c connectivityMonitorFactory = glide.getConnectivityMonitorFactory();
        this.f = new v();
        a aVar = new a();
        this.g = aVar;
        this.a = glide;
        this.c = jVar;
        this.e = oVar;
        this.d = pVar;
        this.b = context;
        Context applicationContext = context.getApplicationContext();
        c cVar = new c(pVar);
        ((com.bumptech.glide.manager.e) connectivityMonitorFactory).getClass();
        com.bumptech.glide.manager.b dVar = ContextCompat.a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0 ? new com.bumptech.glide.manager.d(applicationContext, cVar) : new com.bumptech.glide.manager.m();
        this.h = dVar;
        glide.registerRequestManager(this);
        char[] cArr = m.a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            jVar.b(this);
        } else {
            m.j(aVar);
        }
        jVar.b(dVar);
        this.i = new CopyOnWriteArrayList<>(glide.getGlideContext().e);
        e glideContext = glide.getGlideContext();
        synchronized (glideContext) {
            try {
                if (glideContext.j == null) {
                    glideContext.j = glideContext.d.build().o();
                }
                gVar = glideContext.j;
            } catch (Throwable th) {
                throw th;
            }
        }
        v(gVar);
    }

    @NonNull
    @CheckResult
    public <ResourceType> i<ResourceType> a(@NonNull Class<ResourceType> cls) {
        return new i<>(this.a, this, cls, this.b);
    }

    @NonNull
    @CheckResult
    public i<Bitmap> b() {
        return a(Bitmap.class).a(k);
    }

    @NonNull
    @CheckResult
    public i<Drawable> k() {
        return a(Drawable.class);
    }

    @NonNull
    @CheckResult
    public i<nf1.c> l() {
        return a(nf1.c.class).a(l);
    }

    public final void m(@Nullable rf1.j<?> jVar) {
        if (jVar == null) {
            return;
        }
        boolean zW = w(jVar);
        com.bumptech.glide.request.d dVarG = jVar.g();
        if (zW || this.a.removeFromManagers(jVar) || dVarG == null) {
            return;
        }
        jVar.i(null);
        dVarG.j();
    }

    public final synchronized void n() {
        try {
            Iterator it = m.e(this.f.a).iterator();
            while (it.hasNext()) {
                m((rf1.j) it.next());
            }
            this.f.a.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @NonNull
    @CheckResult
    public i<Drawable> o(@Nullable Uri uri) {
        return k().X(uri);
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bumptech.glide.manager.k
    public final synchronized void onDestroy() {
        this.f.onDestroy();
        n();
        p pVar = this.d;
        Iterator it = m.e(pVar.a).iterator();
        while (it.hasNext()) {
            pVar.a((com.bumptech.glide.request.d) it.next());
        }
        pVar.b.clear();
        this.c.a(this);
        this.c.a(this.h);
        m.f().removeCallbacks(this.g);
        this.a.unregisterRequestManager(this);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // com.bumptech.glide.manager.k
    public final synchronized void onStart() {
        t();
        this.f.onStart();
    }

    @Override // com.bumptech.glide.manager.k
    public final synchronized void onStop() {
        this.f.onStop();
        s();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
    }

    @NonNull
    @CheckResult
    public i<Drawable> p(@Nullable @DrawableRes @RawRes Integer num) {
        return k().Y(num);
    }

    @NonNull
    @CheckResult
    public i<Drawable> q(@Nullable Object obj) {
        return k().Z(obj);
    }

    @NonNull
    @CheckResult
    public i<Drawable> r(@Nullable String str) {
        return k().a0(str);
    }

    public final synchronized void s() {
        p pVar = this.d;
        pVar.c = true;
        for (com.bumptech.glide.request.d dVar : m.e(pVar.a)) {
            if (dVar.isRunning()) {
                dVar.pause();
                pVar.b.add(dVar);
            }
        }
    }

    public final synchronized void t() {
        p pVar = this.d;
        pVar.c = false;
        for (com.bumptech.glide.request.d dVar : m.e(pVar.a)) {
            if (!dVar.f() && !dVar.isRunning()) {
                dVar.begin();
            }
        }
        pVar.b.clear();
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.d + ", treeNode=" + this.e + "}";
    }

    @NonNull
    public synchronized j u(@NonNull com.bumptech.glide.request.g gVar) {
        v(gVar);
        return this;
    }

    public synchronized void v(@NonNull com.bumptech.glide.request.g gVar) {
        this.j = gVar.clone().b();
    }

    public final synchronized boolean w(@NonNull rf1.j<?> jVar) {
        com.bumptech.glide.request.d dVarG = jVar.g();
        if (dVarG == null) {
            return true;
        }
        if (!this.d.a(dVarG)) {
            return false;
        }
        this.f.a.remove(jVar);
        jVar.i(null);
        return true;
    }

    public static class b extends rf1.e<View, Object> {
        @Override // rf1.j
        public final void j(@Nullable Drawable drawable) {
        }

        @Override // rf1.j
        public final void d(@NonNull Object obj, @Nullable sf1.f<? super Object> fVar) {
        }
    }
}
