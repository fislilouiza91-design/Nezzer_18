package kotlin.reflect.jvm.internal.impl.name;

import com.taobao.message.common.constant.EventConstants;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements Comparable<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f58979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f58980b;

    public f(@NotNull String str, boolean z12) {
        if (str == null) {
            a(0);
            throw null;
        }
        this.f58979a = str;
        this.f58980b = z12;
    }

    public static /* synthetic */ void a(int i12) {
        String str = (i12 == 1 || i12 == 2 || i12 == 3 || i12 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i12 == 1 || i12 == 2 || i12 == 3 || i12 == 4) ? 2 : 3];
        if (i12 == 1 || i12 == 2 || i12 == 3 || i12 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = "name";
        }
        if (i12 == 1) {
            objArr[1] = "asString";
        } else if (i12 == 2) {
            objArr[1] = "getIdentifier";
        } else if (i12 == 3 || i12 == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i12) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                objArr[2] = EventConstants.EVENT_KEY_IDENTIFIER;
                break;
            case 6:
                objArr[2] = "isValidIdentifier";
                break;
            case 7:
                objArr[2] = "identifierIfValid";
                break;
            case 8:
                objArr[2] = "special";
                break;
            case 9:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i12 != 1 && i12 != 2 && i12 != 3 && i12 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    public static f h(@NotNull String str) {
        if (str != null) {
            return str.startsWith("<") ? k(str) : i(str);
        }
        a(9);
        throw null;
    }

    @NotNull
    public static f i(@NotNull String str) {
        if (str != null) {
            return new f(str, false);
        }
        a(5);
        throw null;
    }

    public static boolean j(@NotNull String str) {
        if (str == null) {
            a(6);
            throw null;
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i12 = 0; i12 < str.length(); i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '.' || cCharAt == '/' || cCharAt == '\\') {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public static f k(@NotNull String str) {
        if (str == null) {
            a(8);
            throw null;
        }
        if (str.startsWith("<")) {
            return new f(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': ".concat(str));
    }

    @NotNull
    public final String b() {
        String str = this.f58979a;
        if (str != null) {
            return str;
        }
        a(1);
        throw null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(f fVar) {
        return this.f58979a.compareTo(fVar.f58979a);
    }

    @NotNull
    public final String d() {
        if (this.f58980b) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String strB = b();
        if (strB != null) {
            return strB;
        }
        a(2);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f58980b == fVar.f58980b && this.f58979a.equals(fVar.f58979a);
    }

    public final int hashCode() {
        return (this.f58979a.hashCode() * 31) + (this.f58980b ? 1 : 0);
    }

    public final String toString() {
        return this.f58979a;
    }
}
