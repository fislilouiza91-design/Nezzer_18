package com.aliexpress.anc.adapter.multitype;

import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/anc/adapter/multitype/DelegateNotFoundException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DelegateNotFoundException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DelegateNotFoundException(@NotNull Class<?> clazz) {
        super("Have you registered the " + ((Object) clazz.getName()) + " type and its delegate or binder?");
        i.f(clazz, "clazz");
    }
}
