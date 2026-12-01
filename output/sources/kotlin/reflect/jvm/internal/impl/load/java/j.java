package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DeprecationLevelValue;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j extends kw1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.load.java.descriptors.a f58477a;

    public j(@NotNull kotlin.reflect.jvm.internal.impl.load.java.descriptors.a target) {
        kotlin.jvm.internal.i.f(target, "target");
        this.f58477a = target;
    }

    @Override // kw1.a
    @NotNull
    public final DeprecationLevelValue a() {
        return DeprecationLevelValue.ERROR;
    }
}
