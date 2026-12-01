package com.bumptech.glide.request;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import rf1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface f<R> {
    boolean a(@NonNull R r6, @NonNull Object obj, j<R> jVar, @NonNull DataSource dataSource, boolean z12);

    boolean b(@Nullable GlideException glideException, @Nullable Object obj, @NonNull j<R> jVar, boolean z12);
}
