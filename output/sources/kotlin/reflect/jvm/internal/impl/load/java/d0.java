package kotlin.reflect.jvm.internal.impl.load.java;

import dw1.q0;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d0<T> implements c0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f58465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final LockBasedStorageManager.j f58466c = new LockBasedStorageManager("Java nullability annotation states").f(new q0(this, 1));

    public d0(@NotNull Map<kotlin.reflect.jvm.internal.impl.name.c, ? extends T> map) {
        this.f58465b = map;
    }
}
