package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class h implements cw1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.name.f f58369a;

    public h(kotlin.reflect.jvm.internal.impl.name.f fVar) {
        this.f58369a = fVar;
    }

    @Override // cw1.b
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.name.f getName() {
        return this.f58369a;
    }
}
