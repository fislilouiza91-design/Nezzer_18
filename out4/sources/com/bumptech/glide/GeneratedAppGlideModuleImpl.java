package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import com.alibaba.aliexpress.painter.image.plugin.glide.PainterGlideModule;
import com.bumptech.glide.manager.n;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {
    public final PainterGlideModule a = new PainterGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
    }

    @Override // pf1.c
    public final void a(@NonNull Context context, @NonNull Glide glide, @NonNull Registry registry) {
        new pe.b().a(context, glide, registry);
        this.a.getClass();
    }

    @Override // pf1.a
    public final void b(@NonNull Context context, @NonNull c cVar) {
        this.a.b(context, cVar);
    }

    @Override // pf1.a
    public final void c() {
        this.a.getClass();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    public final Set<Class<?>> d() {
        return Collections.EMPTY_SET;
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    public final n.b e() {
        return new a();
    }
}
