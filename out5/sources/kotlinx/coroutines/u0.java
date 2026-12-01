package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u0 implements d1 {
    public final boolean a;

    public u0(boolean z) {
        this.a = z;
    }

    @Override // kotlinx.coroutines.d1
    @Nullable
    public final t1 b() {
        return null;
    }

    @Override // kotlinx.coroutines.d1
    public final boolean isActive() {
        return this.a;
    }

    @NotNull
    public final String toString() {
        return aa0.z0.b(new StringBuilder("Empty{"), this.a ? "Active" : "New", '}');
    }
}
