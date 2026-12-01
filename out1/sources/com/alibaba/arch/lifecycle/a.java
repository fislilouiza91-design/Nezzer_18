package com.alibaba.arch.lifecycle;

import android.view.View;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a<T> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e<b<T>> f9334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lambda f9335b;

    public a(@NotNull kv1.a<? extends T> aVar) {
        kotlin.jvm.internal.i.g(aVar, "messageGetter");
        this.f9335b = (Lambda) aVar;
        this.f9334a = new e<>();
    }

    public final void a(@NotNull Fragment fragment, @NotNull c cVar) {
        this.f9334a.f(fragment, cVar);
    }

    public final void b() {
        Object objInvoke = this.f9335b.invoke();
        if (objInvoke != null) {
            this.f9334a.m(new b<>(objInvoke));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        b();
    }
}
