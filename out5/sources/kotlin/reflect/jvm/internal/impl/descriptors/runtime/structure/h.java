package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class h implements cw1.b {

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.name.f a;

    public h(kotlin.reflect.jvm.internal.impl.name.f fVar) {
        this.a = fVar;
    }

    @Override // cw1.b
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.name.f getName() {
        return this.a;
    }
}
