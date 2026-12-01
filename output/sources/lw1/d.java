package lw1;

import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61513a;

    public d(@NotNull String str) {
        if (str != null) {
            this.f61513a = str;
        } else {
            a(7);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0018  */
    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    public static /* synthetic */ void a(int i12) {
        String str;
        int i13;
        if (i12 != 3 && i12 != 5) {
            switch (i12) {
                case 8:
                case 9:
                case 10:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i12 != 3 && i12 != 5) {
            switch (i12) {
                case 8:
                case 9:
                case 10:
                    i13 = 2;
                    break;
                default:
                    i13 = 3;
                    break;
            }
        } else {
            i13 = 2;
        }
        Object[] objArr = new Object[i13];
        switch (i12) {
            case 1:
            case 2:
                objArr[0] = "classId";
                break;
            case 3:
            case 5:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            case 4:
            case 6:
                objArr[0] = "fqName";
                break;
            case 7:
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i12 == 3) {
            objArr[1] = "internalNameByClassId";
        } else if (i12 != 5) {
            switch (i12) {
                case 8:
                    objArr[1] = "getFqNameForClassNameWithoutDollars";
                    break;
                case 9:
                    objArr[1] = "getPackageFqName";
                    break;
                case 10:
                    objArr[1] = "getInternalName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                    break;
            }
        } else {
            objArr[1] = "byFqNameWithoutInnerClasses";
        }
        switch (i12) {
            case 1:
                objArr[2] = "byClassId";
                break;
            case 2:
                objArr[2] = "internalNameByClassId";
                break;
            case 3:
            case 5:
            case 8:
            case 9:
            case 10:
                break;
            case 4:
            case 6:
                objArr[2] = "byFqNameWithoutInnerClasses";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "byInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i12 != 3 && i12 != 5) {
            switch (i12) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    public static d b(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar) {
        if (cVar != null) {
            return new d(cVar.f58971a.f58974a.replace('.', '/'));
        }
        a(4);
        throw null;
    }

    @NotNull
    public static d c(@NotNull String str) {
        if (str != null) {
            return new d(str);
        }
        a(0);
        throw null;
    }

    @NotNull
    public static String e(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar) {
        String strReplace = bVar.f58968b.f58971a.f58974a.replace('.', '$');
        kotlin.reflect.jvm.internal.impl.name.c cVar = bVar.f58967a;
        if (!cVar.f58971a.c()) {
            strReplace = cVar.f58971a.f58974a.replace('.', '/') + MMYYInputEditText.Separator + strReplace;
        }
        if (strReplace != null) {
            return strReplace;
        }
        a(3);
        throw null;
    }

    @NotNull
    public final String d() {
        String str = this.f61513a;
        if (str != null) {
            return str;
        }
        a(10);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        return this.f61513a.equals(((d) obj).f61513a);
    }

    public final int hashCode() {
        return this.f61513a.hashCode();
    }

    public final String toString() {
        return this.f61513a;
    }
}
