package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class b<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f41441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AssetManager f41442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f41443c;

    public b(AssetManager assetManager, String str) {
        this.f41442b = assetManager;
        this.f41441a = str;
    }

    public abstract void a(T t7) throws IOException;

    public abstract T b(AssetManager assetManager, String str) throws IOException;

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cleanup() {
        T t7 = this.f41443c;
        if (t7 == null) {
            return;
        }
        try {
            a(t7);
        } catch (IOException unused) {
        }
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public final DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void loadData(@NonNull Priority priority, @NonNull d.a<? super T> aVar) {
        try {
            T tB = b(this.f41442b, this.f41441a);
            this.f41443c = tB;
            aVar.onDataReady(tB);
        } catch (IOException e12) {
            aVar.onLoadFailed(e12);
        }
    }
}
