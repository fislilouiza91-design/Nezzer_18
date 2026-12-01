package kotlin.reflect.jvm.internal.impl.utils;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class WrappedValues {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f59571a = new a();

    public static class WrappedProcessCanceledException extends RuntimeException {
        public WrappedProcessCanceledException(Throwable th2) {
            super("Rethrow stored exception", th2);
        }
    }

    public static class a {
        public final String toString() {
            return "NULL_VALUE";
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f59572a;

        public b(Throwable th2) {
            this.f59572a = th2;
        }

        public final String toString() {
            return this.f59572a.toString();
        }
    }

    @Nullable
    public static void a(@Nullable Object obj) throws Throwable {
        if (obj instanceof b) {
            throw ((b) obj).f59572a;
        }
    }
}
