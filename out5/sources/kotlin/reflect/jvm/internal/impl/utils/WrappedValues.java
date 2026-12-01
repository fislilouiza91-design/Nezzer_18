package kotlin.reflect.jvm.internal.impl.utils;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class WrappedValues {
    public static final a a = new a();

    public static class WrappedProcessCanceledException extends RuntimeException {
        public WrappedProcessCanceledException(Throwable th) {
            super("Rethrow stored exception", th);
        }
    }

    public static class a {
        public final String toString() {
            return "NULL_VALUE";
        }
    }

    public static final class b {
        public final Throwable a;

        public b(Throwable th) {
            this.a = th;
        }

        public final String toString() {
            return this.a.toString();
        }
    }

    @Nullable
    public static void a(@Nullable Object obj) throws Throwable {
        if (obj instanceof b) {
            throw ((b) obj).a;
        }
    }
}
