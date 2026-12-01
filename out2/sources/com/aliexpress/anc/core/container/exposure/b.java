package com.aliexpress.anc.core.container.exposure;

import android.graphics.Rect;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.core.container.vm.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {
    @NotNull
    Rect a(@NotNull AbstractANCViewHolder abstractANCViewHolder);

    void b(@NotNull AbstractANCViewHolder abstractANCViewHolder);

    void c();

    void clear();

    void d();

    void e(@Nullable o oVar);

    void f(@NotNull AbstractANCViewHolder abstractANCViewHolder);
}
