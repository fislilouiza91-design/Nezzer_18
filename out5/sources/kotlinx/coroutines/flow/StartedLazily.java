package kotlinx.coroutines.flow;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class StartedLazily implements t1 {
    @Override // kotlinx.coroutines.flow.t1
    @NotNull
    public final c<SharingCommand> a(@NotNull w1<Integer> w1Var) {
        return new o1(new StartedLazily$command$1(w1Var, null));
    }

    @NotNull
    public final String toString() {
        return "SharingStarted.Lazily";
    }
}
