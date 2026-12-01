package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nFqName.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FqName.kt\norg/jetbrains/kotlin/name/FqName\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1#2:129\n*E\n"})
public final class c {

    @JvmField
    @NotNull
    public static final c c = new c("");

    @NotNull
    public final d a;

    @Nullable
    public transient c b;

    public static final class a {
        @JvmStatic
        @NotNull
        public static c a(@NotNull f shortName) {
            kotlin.jvm.internal.i.f(shortName, "shortName");
            String strB = shortName.b();
            kotlin.jvm.internal.i.e(strB, "asString(...)");
            return new c(new d(strB, c.c.a, shortName));
        }
    }

    public c(@NotNull String fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        this.a = new d(fqName, this);
    }

    @NotNull
    public final c a(@NotNull f name) {
        kotlin.jvm.internal.i.f(name, "name");
        return new c(this.a.a(name), this);
    }

    @NotNull
    public final c b() {
        c cVar = this.b;
        if (cVar != null) {
            return cVar;
        }
        d dVar = this.a;
        if (dVar.c()) {
            throw new IllegalStateException("root");
        }
        d dVar2 = dVar.c;
        if (dVar2 == null) {
            if (dVar.c()) {
                throw new IllegalStateException("root");
            }
            dVar.b();
            dVar2 = dVar.c;
            kotlin.jvm.internal.i.c(dVar2);
        }
        c cVar2 = new c(dVar2);
        this.b = cVar2;
        return cVar2;
    }

    public final boolean c(@NotNull f segment) {
        kotlin.jvm.internal.i.f(segment, "segment");
        d dVar = this.a;
        dVar.getClass();
        if (!dVar.c()) {
            String str = dVar.a;
            int iB = w.B(str, '.', 0, 6);
            if (iB == -1) {
                iB = str.length();
            }
            int i = iB;
            String strB = segment.b();
            kotlin.jvm.internal.i.e(strB, "asString(...)");
            if (i == strB.length() && t.n(0, 0, i, dVar.a, strB, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return kotlin.jvm.internal.i.a(this.a, ((c) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    @NotNull
    public final String toString() {
        return this.a.toString();
    }

    public c(@NotNull d fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        this.a = fqName;
    }

    public c(d dVar, c cVar) {
        this.a = dVar;
        this.b = cVar;
    }
}
