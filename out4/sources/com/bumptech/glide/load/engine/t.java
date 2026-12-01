package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t implements f, com.bumptech.glide.load.data.d.a<Object> {
    public final DecodeJob a;
    public final g<?> b;
    public int c;
    public int d = -1;
    public ef1.c e;
    public List<ModelLoader<File, ?>> f;
    public int g;
    public volatile ModelLoader.LoadData<?> h;
    public File i;
    public u j;

    public t(g gVar, DecodeJob decodeJob) {
        this.b = gVar;
        this.a = decodeJob;
    }

    @Override // com.bumptech.glide.load.engine.f
    public final boolean a() {
        List list;
        ArrayList arrayListA = this.b.a();
        boolean z = false;
        if (!arrayListA.isEmpty()) {
            g<?> gVar = this.b;
            Registry registryA = gVar.c.a();
            Class<?> cls = gVar.d.getClass();
            Class<?> cls2 = gVar.g;
            Class<?> cls3 = gVar.k;
            qf1.c cVar = registryA.h;
            uf1.k andSet = cVar.a.getAndSet(null);
            if (andSet == null) {
                andSet = new uf1.k(cls, cls2, cls3);
            } else {
                andSet.a = cls;
                andSet.b = cls2;
                andSet.c = cls3;
            }
            synchronized (cVar.b) {
                list = (List) cVar.b.get(andSet);
            }
            cVar.a.set(andSet);
            List list2 = list;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                Iterator<Class<?>> it = registryA.a.getDataClasses(cls).iterator();
                while (it.hasNext()) {
                    for (Class cls4 : registryA.c.b(it.next(), cls2)) {
                        if (!registryA.f.b(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                            arrayList.add(cls4);
                        }
                    }
                }
                registryA.h.a(cls, cls2, cls3, Collections.unmodifiableList(arrayList));
                list2 = arrayList;
            }
            if (!list2.isEmpty()) {
                while (true) {
                    List<ModelLoader<File, ?>> list3 = this.f;
                    if (list3 != null && this.g < list3.size()) {
                        this.h = null;
                        while (!z && this.g < this.f.size()) {
                            List<ModelLoader<File, ?>> list4 = this.f;
                            int i = this.g;
                            this.g = i + 1;
                            ModelLoader<File, ?> modelLoader = list4.get(i);
                            File file = this.i;
                            g<?> gVar2 = this.b;
                            this.h = modelLoader.buildLoadData(file, gVar2.e, gVar2.f, gVar2.i);
                            if (this.h != null && this.b.c(this.h.fetcher.getDataClass()) != null) {
                                this.h.fetcher.loadData(this.b.o, this);
                                z = true;
                            }
                        }
                        return z;
                    }
                    int i2 = this.d + 1;
                    this.d = i2;
                    if (i2 >= list2.size()) {
                        int i3 = this.c + 1;
                        this.c = i3;
                        if (i3 < arrayListA.size()) {
                            this.d = 0;
                        }
                    }
                    ef1.c cVar2 = (ef1.c) arrayListA.get(this.c);
                    Class cls5 = (Class) list2.get(this.d);
                    ef1.i<Z> iVarE = this.b.e(cls5);
                    g<?> gVar3 = this.b;
                    this.j = new u(gVar3.c.a, cVar2, gVar3.n, gVar3.e, gVar3.f, iVarE, cls5, gVar3.i);
                    File fileA = gVar3.h.getDiskCache().a(this.j);
                    this.i = fileA;
                    if (fileA != null) {
                        this.e = cVar2;
                        this.f = this.b.c.a().a.getModelLoaders(fileA);
                        this.g = 0;
                    }
                }
            } else if (!File.class.equals(this.b.k)) {
                throw new IllegalStateException("Failed to find any load path from " + this.b.d.getClass() + " to " + this.b.k);
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.engine.f
    public final void cancel() {
        ModelLoader.LoadData<?> loadData = this.h;
        if (loadData != null) {
            loadData.fetcher.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void onDataReady(Object obj) {
        this.a.b(this.e, obj, this.h.fetcher, DataSource.RESOURCE_DISK_CACHE, this.j);
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void onLoadFailed(@NonNull Exception exc) {
        this.a.d(this.j, exc, this.h.fetcher, DataSource.RESOURCE_DISK_CACHE);
    }
}
