package com.squareup.picasso;

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a<T> {
    public boolean a;
    public boolean b;

    /* JADX INFO: renamed from: com.squareup.picasso.a$a, reason: collision with other inner class name */
    public static class C0051a<M> extends WeakReference<M> {
    }

    public abstract void a(Bitmap bitmap, Picasso.LoadedFrom loadedFrom);

    public abstract void b();

    public final T c() {
        return null;
    }
}
