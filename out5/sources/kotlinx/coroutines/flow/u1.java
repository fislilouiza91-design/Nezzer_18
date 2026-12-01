package kotlinx.coroutines.flow;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u1 implements t1 {
    @Override // kotlinx.coroutines.flow.t1
    @NotNull
    public final c<SharingCommand> a(@NotNull w1<Integer> w1Var) {
        return new p(SharingCommand.START);
    }

    @NotNull
    public final String toString() {
        return "SharingStarted.Eagerly";
    }
}
