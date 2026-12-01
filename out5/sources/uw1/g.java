package uw1;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class g {
    public final boolean a;

    public static final class a extends g {

        @NotNull
        public static final a b = new a(false);
    }

    public static final class b extends g {
    }

    public static final class c extends g {

        @NotNull
        public static final c b = new c(true);
    }

    public g(boolean z) {
        this.a = z;
    }
}
