package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v extends h implements cw1.o {

    @NotNull
    public final Object b;

    public v(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Object obj) {
        super(fVar);
        this.b = obj;
    }

    @Override // cw1.o
    @NotNull
    public final Object getValue() {
        return this.b;
    }
}
