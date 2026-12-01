package nw1;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c {

    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f63435a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f63436b;

        static {
            d.a aVar = d.f63438c;
            aVar.getClass();
            int i12 = d.f63446k;
            aVar.getClass();
            int i13 = d.f63444i;
            aVar.getClass();
            f63436b = (~(d.f63445j | i13)) & i12;
        }

        @Override // nw1.c
        public final int a() {
            return f63436b;
        }
    }

    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f63437a = new b();

        @Override // nw1.c
        public final int a() {
            return 0;
        }
    }

    public abstract int a();

    public final String toString() {
        return getClass().getSimpleName();
    }
}
