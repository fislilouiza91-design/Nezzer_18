package yv1;

import java.util.Map;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i extends d {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] h = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(i.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@Nullable cw1.a aVar, @NotNull zv1.k c) {
        super(c, aVar, qv1.n.a.m);
        kotlin.jvm.internal.i.f(c, "c");
        LockBasedStorageManager lockBasedStorageManager = c.a.a;
        h hVar = h.a;
        lockBasedStorageManager.getClass();
        this.g = new LockBasedStorageManager.h(lockBasedStorageManager, hVar);
    }

    @Override // yv1.d, rv1.c
    @NotNull
    public final Map<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> a() {
        return (Map) kotlin.reflect.jvm.internal.impl.storage.m.a(this.g, h[0]);
    }
}
