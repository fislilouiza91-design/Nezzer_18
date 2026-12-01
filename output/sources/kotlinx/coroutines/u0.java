package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u0 implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f60221a;

    public u0(boolean z12) {
        this.f60221a = z12;
    }

    @Override // kotlinx.coroutines.d1
    @Nullable
    public final t1 b() {
        return null;
    }

    @Override // kotlinx.coroutines.d1
    public final boolean isActive() {
        return this.f60221a;
    }

    @NotNull
    public final String toString() {
        return aa0.z0.b(new StringBuilder("Empty{"), this.f60221a ? "Active" : "New", '}');
    }
}
