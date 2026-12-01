package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class l<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f41462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ContentResolver f41463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f41464c;

    public l(ContentResolver contentResolver, Uri uri) {
        this.f41463b = contentResolver;
        this.f41462a = uri;
    }

    public abstract void a(T t7) throws IOException;

    public abstract Object b(ContentResolver contentResolver, Uri uri) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cleanup() {
        T t7 = this.f41464c;
        if (t7 != null) {
            try {
                a(t7);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public final DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Object] */
    @Override // com.bumptech.glide.load.data.d
    public final void loadData(@NonNull Priority priority, @NonNull d.a<? super T> aVar) {
        try {
            ?? r6 = (T) b(this.f41463b, this.f41462a);
            this.f41464c = r6;
            aVar.onDataReady(r6);
        } catch (FileNotFoundException e12) {
            aVar.onLoadFailed(e12);
        }
    }
}
