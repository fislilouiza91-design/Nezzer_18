package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.Engine;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends ContextWrapper {

    @VisibleForTesting
    public static final b k = new b();
    public final com.bumptech.glide.load.engine.bitmap_recycle.b a;
    public final uf1.f b;
    public final rf1.h c;
    public final Glide.a d;
    public final List<com.bumptech.glide.request.f<Object>> e;
    public final Map<Class<?>, k<?, ?>> f;
    public final Engine g;
    public final f h;
    public final int i;

    @Nullable
    @GuardedBy("this")
    public com.bumptech.glide.request.g j;

    public e(@NonNull Context context, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b bVar, @NonNull g gVar, @NonNull rf1.h hVar, @NonNull Glide.a aVar, @NonNull Map map, @NonNull List list, @NonNull Engine engine, @NonNull f fVar, int i) {
        super(context.getApplicationContext());
        this.a = bVar;
        this.c = hVar;
        this.d = aVar;
        this.e = list;
        this.f = map;
        this.g = engine;
        this.h = fVar;
        this.i = i;
        this.b = new uf1.f(gVar);
    }

    @NonNull
    public final Registry a() {
        return (Registry) this.b.get();
    }
}
