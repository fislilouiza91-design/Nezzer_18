package com.bumptech.glide.load.engine;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x implements f, f.a {
    public final g<?> a;
    public final DecodeJob b;
    public volatile int c;
    public volatile c d;
    public volatile Object e;
    public volatile ModelLoader.LoadData<?> f;
    public volatile d g;

    public x(g gVar, DecodeJob decodeJob) {
        this.a = gVar;
        this.b = decodeJob;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0012  */
    @Override // com.bumptech.glide.load.engine.f
    public final boolean a() {
        boolean z;
        if (this.e == null) {
            if (this.d != null) {
            }
            this.d = null;
            this.f = null;
            z = false;
            while (!z) {
                ArrayList arrayListB = this.a.b();
                int i = this.c;
                this.c = i + 1;
                this.f = (ModelLoader.LoadData) arrayListB.get(i);
                if (this.f == null) {
                }
            }
            return z;
        }
        Object obj = this.e;
        this.e = null;
        try {
            if (c(obj)) {
                if (this.d != null || !this.d.a()) {
                    this.d = null;
                    this.f = null;
                    z = false;
                    while (!z && this.c < this.a.b().size()) {
                        ArrayList arrayListB2 = this.a.b();
                        int i2 = this.c;
                        this.c = i2 + 1;
                        this.f = (ModelLoader.LoadData) arrayListB2.get(i2);
                        if (this.f == null && (this.a.p.c(this.f.fetcher.getDataSource()) || this.a.c(this.f.fetcher.getDataClass()) != null)) {
                            this.f.fetcher.loadData(this.a.o, new w(this, this.f));
                            z = true;
                        }
                    }
                    return z;
                }
            }
        } catch (IOException unused) {
        }
        return true;
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public final void b(ef1.c cVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource, ef1.c cVar2) {
        this.b.b(cVar, obj, dVar, this.f.fetcher.getDataSource(), cVar);
    }

    public final boolean c(Object obj) throws Throwable {
        Throwable th;
        int i = uf1.h.a;
        SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        try {
            com.bumptech.glide.load.data.e eVarF = this.a.c.a().f(obj);
            Object objA = eVarF.a();
            ef1.b<X> bVarD = this.a.d(objA);
            e eVar = new e(bVarD, objA, this.a.i);
            ef1.c cVar = this.f.sourceKey;
            g<?> gVar = this.a;
            d dVar = new d(cVar, gVar.n);
            gf1.a diskCache = gVar.h.getDiskCache();
            diskCache.b(dVar, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                dVar.toString();
                obj.toString();
                bVarD.toString();
                SystemClock.elapsedRealtimeNanos();
            }
            if (diskCache.a(dVar) != null) {
                this.g = dVar;
                this.d = new c(Collections.singletonList(this.f.sourceKey), this.a, this);
                this.f.fetcher.cleanup();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Objects.toString(this.g);
                obj.toString();
            }
            try {
                this.b.b(this.f.sourceKey, eVarF.a(), this.f.fetcher, this.f.fetcher.getDataSource(), this.f.sourceKey);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                if (z) {
                    throw th;
                }
                this.f.fetcher.cleanup();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.bumptech.glide.load.engine.f
    public final void cancel() {
        ModelLoader.LoadData<?> loadData = this.f;
        if (loadData != null) {
            loadData.fetcher.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public final void d(ef1.c cVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource) {
        this.b.d(cVar, exc, dVar, this.f.fetcher.getDataSource());
    }
}
