package ov1;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a extends kotlin.random.a {
    @Override // kotlin.random.a
    @NotNull
    public final Random getImpl() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        i.e(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }

    @Override // kotlin.random.Random
    public final double nextDouble(double d12) {
        return ThreadLocalRandom.current().nextDouble(d12);
    }

    @Override // kotlin.random.Random
    public final int nextInt(int i12, int i13) {
        return ThreadLocalRandom.current().nextInt(i12, i13);
    }

    @Override // kotlin.random.Random
    public final long nextLong(long j12) {
        return ThreadLocalRandom.current().nextLong(j12);
    }

    @Override // kotlin.random.Random
    public final long nextLong(long j12, long j13) {
        return ThreadLocalRandom.current().nextLong(j12, j13);
    }
}
