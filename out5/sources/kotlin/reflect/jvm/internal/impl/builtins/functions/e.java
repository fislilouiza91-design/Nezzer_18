package kotlin.reflect.jvm.internal.impl.builtins.functions;

import aa0.z0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import qv1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class e {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c a;

    @NotNull
    public final String b;

    public static final class a extends e {

        @NotNull
        public static final a c = new a("Function", n.l);
    }

    public static final class b extends e {

        @NotNull
        public static final b c = new b("KFunction", n.i);
    }

    public static final class c extends e {

        @NotNull
        public static final c c = new c("KSuspendFunction", n.i);
    }

    public static final class d extends e {

        @NotNull
        public static final d c = new d("SuspendFunction", n.f);
    }

    public e(@NotNull String str, @NotNull kotlin.reflect.jvm.internal.impl.name.c packageFqName) {
        i.f(packageFqName, "packageFqName");
        this.a = packageFqName;
        this.b = str;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.f a(int i) {
        return kotlin.reflect.jvm.internal.impl.name.f.i(this.b + i);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('.');
        return z0.b(sb, this.b, 'N');
    }
}
