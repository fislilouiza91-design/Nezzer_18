package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class a implements rv1.g {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] b = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(a.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i a;

    public a(@NotNull LockBasedStorageManager storageManager, @NotNull kv1.a aVar) {
        kotlin.jvm.internal.i.f(storageManager, "storageManager");
        this.a = new LockBasedStorageManager.h(storageManager, aVar);
    }

    @Override // rv1.g
    public final boolean S(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar) {
        return rv1.g.b.b(this, cVar);
    }

    @Override // rv1.g
    @Nullable
    public final rv1.c i(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar) {
        return rv1.g.b.a(this, cVar);
    }

    @Override // rv1.g
    public boolean isEmpty() {
        return ((List) kotlin.reflect.jvm.internal.impl.storage.m.a(this.a, b[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<rv1.c> iterator() {
        return ((List) kotlin.reflect.jvm.internal.impl.storage.m.a(this.a, b[0])).iterator();
    }
}
