package nw1;

import kotlin.jvm.JvmOverloads;
import kotlin.reflect.jvm.internal.impl.descriptors.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h extends a {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.i<j> b;

    @JvmOverloads
    public h(@NotNull kotlin.reflect.jvm.internal.impl.storage.n storageManager, @NotNull kv1.a<? extends j> aVar) {
        kotlin.jvm.internal.i.f(storageManager, "storageManager");
        this.b = storageManager.b(new r0(aVar, 2));
    }

    @Override // nw1.a
    @NotNull
    public final j i() {
        return this.b.invoke();
    }
}
