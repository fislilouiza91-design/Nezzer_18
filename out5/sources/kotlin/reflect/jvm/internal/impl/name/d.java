package kotlin.reflect.jvm.internal.impl.name;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nFqNameUnsafe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FqNameUnsafe.kt\norg/jetbrains/kotlin/name/FqNameUnsafe\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n1#2:190\n*E\n"})
public final class d {

    @NotNull
    public static final f e = f.k("<root>");

    @NotNull
    public final String a;

    @Nullable
    public transient c b;

    @Nullable
    public transient d c;

    @Nullable
    public transient f d;

    static {
        kotlin.jvm.internal.i.e(Pattern.compile("\\."), "compile(...)");
    }

    public d(@NotNull String fqName, @NotNull c safe) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        kotlin.jvm.internal.i.f(safe, "safe");
        this.a = fqName;
        this.b = safe;
    }

    public static final List<f> e(d dVar) {
        if (dVar.c()) {
            return new ArrayList();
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
        List<f> listE = e(dVar2);
        listE.add(dVar.f());
        return listE;
    }

    @NotNull
    public final d a(@NotNull f name) {
        String strB;
        kotlin.jvm.internal.i.f(name, "name");
        if (c()) {
            strB = name.b();
        } else {
            strB = this.a + '.' + name.b();
        }
        kotlin.jvm.internal.i.c(strB);
        return new d(strB, this, name);
    }

    public final void b() {
        String str = this.a;
        int length = str.length() - 1;
        boolean z = false;
        while (true) {
            if (length < 0) {
                length = -1;
                break;
            }
            char cCharAt = str.charAt(length);
            if (cCharAt == '.' && !z) {
                break;
            }
            if (cCharAt == '`') {
                z = !z;
            } else if (cCharAt == '\\') {
                length--;
            }
            length--;
        }
        if (length < 0) {
            this.d = f.h(str);
            this.c = c.c.a;
            return;
        }
        String strSubstring = str.substring(length + 1);
        kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
        this.d = f.h(strSubstring);
        String strSubstring2 = str.substring(0, length);
        kotlin.jvm.internal.i.e(strSubstring2, "substring(...)");
        this.c = new d(strSubstring2);
    }

    public final boolean c() {
        return this.a.length() == 0;
    }

    public final boolean d() {
        return this.b != null || w.B(this.a, '<', 0, 6) < 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return kotlin.jvm.internal.i.a(this.a, ((d) obj).a);
        }
        return false;
    }

    @NotNull
    public final f f() {
        f fVar = this.d;
        if (fVar != null) {
            return fVar;
        }
        if (c()) {
            throw new IllegalStateException("root");
        }
        b();
        f fVar2 = this.d;
        kotlin.jvm.internal.i.c(fVar2);
        return fVar2;
    }

    @NotNull
    public final c g() {
        c cVar = this.b;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this);
        this.b = cVar2;
        return cVar2;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public final String toString() {
        if (!c()) {
            return this.a;
        }
        String strB = e.b();
        kotlin.jvm.internal.i.e(strB, "asString(...)");
        return strB;
    }

    public d(@NotNull String str) {
        this.a = str;
    }

    public d(String str, d dVar, f fVar) {
        this.a = str;
        this.c = dVar;
        this.d = fVar;
    }
}
