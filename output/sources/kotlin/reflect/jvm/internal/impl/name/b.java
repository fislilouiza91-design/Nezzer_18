package kotlin.reflect.jvm.internal.impl.name;

import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nClassId.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassId.kt\norg/jetbrains/kotlin/name/ClassId\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n*L\n1#1,141:1\n1#2:142\n231#3:143\n231#3:144\n*S KotlinDebug\n*F\n+ 1 ClassId.kt\norg/jetbrains/kotlin/name/ClassId\n*L\n37#1:143\n47#1:144\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f58967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f58968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f58969c;

    public static final class a {
        @JvmStatic
        @JvmOverloads
        @NotNull
        public static b a(@NotNull String string, boolean z12) {
            String strP;
            kotlin.jvm.internal.i.f(string, "string");
            int iB = w.B(string, '`', 0, 6);
            if (iB == -1) {
                iB = string.length();
            }
            int iF = w.F(string, MMYYInputEditText.Separator, iB, 4);
            String str = "";
            if (iF == -1) {
                strP = t.p(string, "`", "");
            } else {
                String strSubstring = string.substring(0, iF);
                kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
                String strQ = t.q(strSubstring, '/', '.');
                String strSubstring2 = string.substring(iF + 1);
                kotlin.jvm.internal.i.e(strSubstring2, "substring(...)");
                strP = t.p(strSubstring2, "`", "");
                str = strQ;
            }
            return new b(new c(str), new c(strP), z12);
        }

        @JvmStatic
        @NotNull
        public static b b(@NotNull c topLevelFqName) {
            kotlin.jvm.internal.i.f(topLevelFqName, "topLevelFqName");
            return new b(topLevelFqName.b(), topLevelFqName.f58971a.f());
        }
    }

    public b(@NotNull c packageFqName, @NotNull c relativeClassName, boolean z12) {
        kotlin.jvm.internal.i.f(packageFqName, "packageFqName");
        kotlin.jvm.internal.i.f(relativeClassName, "relativeClassName");
        this.f58967a = packageFqName;
        this.f58968b = relativeClassName;
        this.f58969c = z12;
        relativeClassName.f58971a.c();
    }

    public static final String c(c cVar) {
        String str = cVar.f58971a.f58974a;
        return w.v(str, '/') ? androidx.room.j.c('`', "`", str) : str;
    }

    @NotNull
    public final c a() {
        c cVar = this.f58967a;
        boolean zC = cVar.f58971a.c();
        c cVar2 = this.f58968b;
        if (zC) {
            return cVar2;
        }
        return new c(cVar.f58971a.f58974a + '.' + cVar2.f58971a.f58974a);
    }

    @NotNull
    public final String b() {
        c cVar = this.f58967a;
        boolean zC = cVar.f58971a.c();
        c cVar2 = this.f58968b;
        if (zC) {
            return c(cVar2);
        }
        return t.q(cVar.f58971a.f58974a, '.', '/') + MMYYInputEditText.Separator + c(cVar2);
    }

    @NotNull
    public final b d(@NotNull f name) {
        kotlin.jvm.internal.i.f(name, "name");
        return new b(this.f58967a, this.f58968b.a(name), this.f58969c);
    }

    @Nullable
    public final b e() {
        c cVarB = this.f58968b.b();
        if (cVarB.f58971a.c()) {
            return null;
        }
        return new b(this.f58967a, cVarB, this.f58969c);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.i.a(this.f58967a, bVar.f58967a) && kotlin.jvm.internal.i.a(this.f58968b, bVar.f58968b) && this.f58969c == bVar.f58969c;
    }

    @NotNull
    public final f f() {
        return this.f58968b.f58971a.f();
    }

    public final boolean g() {
        return !this.f58968b.b().f58971a.c();
    }

    public final int hashCode() {
        return ((this.f58968b.hashCode() + (this.f58967a.hashCode() * 31)) * 31) + (this.f58969c ? 1231 : 1237);
    }

    @NotNull
    public final String toString() {
        if (!this.f58967a.f58971a.c()) {
            return b();
        }
        return MMYYInputEditText.Separator + b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@NotNull c packageFqName, @NotNull f topLevelName) {
        this(packageFqName, c.a.a(topLevelName), false);
        kotlin.jvm.internal.i.f(packageFqName, "packageFqName");
        kotlin.jvm.internal.i.f(topLevelName, "topLevelName");
        c cVar = c.f58970c;
    }
}
