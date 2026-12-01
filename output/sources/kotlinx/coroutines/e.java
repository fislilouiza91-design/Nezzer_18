package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends w0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final Thread f59917j;

    public e(@NotNull Thread thread) {
        this.f59917j = thread;
    }

    @Override // kotlinx.coroutines.x0
    @NotNull
    public final Thread r0() {
        return this.f59917j;
    }
}
