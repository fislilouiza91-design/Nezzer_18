package tv1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class o extends rv1.b implements kotlin.reflect.jvm.internal.impl.descriptors.i {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.f b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(@NotNull rv1.g gVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar) {
        super(gVar);
        if (gVar == null) {
            Z(0);
            throw null;
        }
        if (fVar == null) {
            Z(1);
            throw null;
        }
        this.b = fVar;
    }

    public static /* synthetic */ void Z(int i) {
        String str = (i == 2 || i == 3 || i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i == 2) {
            objArr[1] = "getName";
        } else if (i == 3) {
            objArr[1] = "getOriginal";
        } else if (i == 5 || i == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i != 2 && i != 3) {
            if (i == 4) {
                objArr[2] = "toString";
            } else if (i != 5 && i != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 5 && i != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    public static String a0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        try {
            String str = kotlin.reflect.jvm.internal.impl.renderer.m.c.w(iVar) + "[" + iVar.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(iVar)) + "]";
            if (str != null) {
                return str;
            }
            Z(5);
            throw null;
        } catch (Throwable unused) {
            String str2 = iVar.getClass().getSimpleName() + " " + iVar.getName();
            if (str2 != null) {
                return str2;
            }
            Z(6);
            throw null;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.f getName() {
        kotlin.reflect.jvm.internal.impl.name.f fVar = this.b;
        if (fVar != null) {
            return fVar;
        }
        Z(2);
        throw null;
    }

    public String toString() {
        return a0(this);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public kotlin.reflect.jvm.internal.impl.descriptors.i z0() {
        return this;
    }
}
