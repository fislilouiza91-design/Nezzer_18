package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i extends h implements cw1.c {

    @NotNull
    public final Annotation b;

    public i(@Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Annotation annotation) {
        super(fVar);
        this.b = annotation;
    }

    @Override // cw1.c
    @NotNull
    public final g a() {
        return new g(this.b);
    }
}
