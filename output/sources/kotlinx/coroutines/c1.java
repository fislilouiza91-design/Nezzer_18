package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c1 implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final t1 f59831a;

    public c1(@NotNull t1 t1Var) {
        this.f59831a = t1Var;
    }

    @Override // kotlinx.coroutines.d1
    @NotNull
    public final t1 b() {
        return this.f59831a;
    }

    @Override // kotlinx.coroutines.d1
    public final boolean isActive() {
        return false;
    }
}
