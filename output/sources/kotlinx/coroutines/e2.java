package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e2 extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f59919c = 0;

    static {
        new e2();
    }

    @Override // kotlinx.coroutines.z
    public final void j0(@NotNull kotlin.coroutines.h hVar, @NotNull Runnable runnable) {
        i2 i2Var = (i2) hVar.get(i2.f60032c);
        if (i2Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        i2Var.f60033b = true;
    }

    @Override // kotlinx.coroutines.z
    @NotNull
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
