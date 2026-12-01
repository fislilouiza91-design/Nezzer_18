package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements f, com.bumptech.glide.load.data.d.a<Object> {
    public final List<ef1.c> a;
    public final g<?> b;
    public final f.a c;
    public int d = -1;
    public ef1.c e;
    public List<ModelLoader<File, ?>> f;
    public int g;
    public volatile ModelLoader.LoadData<?> h;
    public File i;

    public c(List<ef1.c> list, g<?> gVar, f.a aVar) {
        this.a = list;
        this.b = gVar;
        this.c = aVar;
    }

    @Override // com.bumptech.glide.load.engine.f
    public final boolean a() {
        while (true) {
            List<ModelLoader<File, ?>> list = this.f;
            boolean z = false;
            if (list != null && this.g < list.size()) {
                this.h = null;
                while (!z && this.g < this.f.size()) {
                    List<ModelLoader<File, ?>> list2 = this.f;
                    int i = this.g;
                    this.g = i + 1;
                    ModelLoader<File, ?> modelLoader = list2.get(i);
                    File file = this.i;
                    g<?> gVar = this.b;
                    this.h = modelLoader.buildLoadData(file, gVar.e, gVar.f, gVar.i);
                    if (this.h != null && this.b.c(this.h.fetcher.getDataClass()) != null) {
                        this.h.fetcher.loadData(this.b.o, this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.d + 1;
            this.d = i2;
            if (i2 >= this.a.size()) {
                return false;
            }
            ef1.c cVar = this.a.get(this.d);
            g<?> gVar2 = this.b;
            File fileA = gVar2.h.getDiskCache().a(new d(cVar, gVar2.n));
            this.i = fileA;
            if (fileA != null) {
                this.e = cVar;
                this.f = this.b.c.a().a.getModelLoaders(fileA);
                this.g = 0;
            }
        }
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
        this.c.b(this.e, obj, this.h.fetcher, DataSource.DATA_DISK_CACHE, this.e);
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void onLoadFailed(@NonNull Exception exc) {
        this.c.d(this.e, exc, this.h.fetcher, DataSource.DATA_DISK_CACHE);
    }
}
