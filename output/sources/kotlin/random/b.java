package kotlin.random;

import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends kotlin.random.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f58026a = new a();

    public static final class a extends ThreadLocal<java.util.Random> {
        @Override // java.lang.ThreadLocal
        public final java.util.Random initialValue() {
            return new java.util.Random();
        }
    }

    @Override // kotlin.random.a
    @NotNull
    public final java.util.Random getImpl() {
        java.util.Random random = this.f58026a.get();
        i.e(random, "get(...)");
        return random;
    }
}
