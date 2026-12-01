package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v extends h implements cw1.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f58384b;

    public v(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Object obj) {
        super(fVar);
        this.f58384b = obj;
    }

    @Override // cw1.o
    @NotNull
    public final Object getValue() {
        return this.f58384b;
    }
}
