package nw1;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c {

    public static final class a extends c {

        @NotNull
        public static final a a = new a();
        public static final int b;

        static {
            d.a aVar = d.c;
            aVar.getClass();
            int i = d.k;
            aVar.getClass();
            int i2 = d.i;
            aVar.getClass();
            b = (~(d.j | i2)) & i;
        }

        @Override // nw1.c
        public final int a() {
            return b;
        }
    }

    public static final class b extends c {

        @NotNull
        public static final b a = new b();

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
