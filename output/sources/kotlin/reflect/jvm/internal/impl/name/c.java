package kotlin.reflect.jvm.internal.impl.name;

import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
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

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final c f58970c = new c("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final d f58971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public transient c f58972b;

    public static final class a {
        @JvmStatic
        @NotNull
        public static c a(@NotNull f shortName) {
            kotlin.jvm.internal.i.f(shortName, "shortName");
            String strB = shortName.b();
            kotlin.jvm.internal.i.e(strB, "asString(...)");
            return new c(new d(strB, c.f58970c.f58971a, shortName));
        }
    }

    public c(@NotNull String fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        this.f58971a = new d(fqName, this);
    }

    @NotNull
    public final c a(@NotNull f name) {
        kotlin.jvm.internal.i.f(name, "name");
        return new c(this.f58971a.a(name), this);
    }

    @NotNull
    public final c b() {
        c cVar = this.f58972b;
        if (cVar != null) {
            return cVar;
        }
        d dVar = this.f58971a;
        if (dVar.c()) {
            throw new IllegalStateException(ProtocolConst.KEY_ROOT);
        }
        d dVar2 = dVar.f58976c;
        if (dVar2 == null) {
            if (dVar.c()) {
                throw new IllegalStateException(ProtocolConst.KEY_ROOT);
            }
            dVar.b();
            dVar2 = dVar.f58976c;
            kotlin.jvm.internal.i.c(dVar2);
        }
        c cVar2 = new c(dVar2);
        this.f58972b = cVar2;
        return cVar2;
    }

    public final boolean c(@NotNull f segment) {
        kotlin.jvm.internal.i.f(segment, "segment");
        d dVar = this.f58971a;
        dVar.getClass();
        if (!dVar.c()) {
            String str = dVar.f58974a;
            int iB = w.B(str, '.', 0, 6);
            if (iB == -1) {
                iB = str.length();
            }
            int i12 = iB;
            String strB = segment.b();
            kotlin.jvm.internal.i.e(strB, "asString(...)");
            if (i12 == strB.length() && t.n(0, 0, i12, dVar.f58974a, strB, false)) {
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
            return kotlin.jvm.internal.i.a(this.f58971a, ((c) obj).f58971a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f58971a.f58974a.hashCode();
    }

    @NotNull
    public final String toString() {
        return this.f58971a.toString();
    }

    public c(@NotNull d fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        this.f58971a = fqName;
    }

    public c(d dVar, c cVar) {
        this.f58971a = dVar;
        this.f58972b = cVar;
    }
}
