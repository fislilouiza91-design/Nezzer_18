package com.aliexpress.module.dispute.util;

import androidx.p004lifecycle.f0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d<T> implements f0<c<? extends T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lambda f29903a;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull kv1.l<? super T, kotlin.l> lVar) {
        this.f29903a = (Lambda) lVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.Lambda, kv1.l] */
    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        T t7;
        c cVar = (c) obj;
        if (cVar != null) {
            if (cVar.f29901a) {
                t7 = null;
            } else {
                cVar.f29901a = true;
                t7 = cVar.f29902b;
            }
            if (t7 != null) {
                this.f29903a.invoke(t7);
            }
        }
    }
}
