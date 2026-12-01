package tv1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p0 extends c {
    public final kotlin.reflect.jvm.internal.impl.descriptors.i c;
    public final ow1.a d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull ow1.a aVar, @NotNull rv1.g gVar) {
        this(iVar, aVar, gVar, kotlin.reflect.jvm.internal.impl.name.h.d);
        if (iVar == null) {
            Z(0);
            throw null;
        }
        if (gVar != null) {
        } else {
            Z(2);
            throw null;
        }
    }

    public static /* synthetic */ void Z(int i) {
        String str = (i == 7 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 7 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i == 7) {
            objArr[1] = "getValue";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 7 && i != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.i d() {
        kotlin.reflect.jvm.internal.impl.descriptors.i iVar = this.c;
        if (iVar != null) {
            return iVar;
        }
        Z(8);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.q0
    @NotNull
    public final ow1.g getValue() {
        ow1.a aVar = this.d;
        if (aVar != null) {
            return aVar;
        }
        Z(7);
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull ow1.a aVar, @NotNull rv1.g gVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar) {
        super(gVar, fVar);
        if (iVar == null) {
            Z(3);
            throw null;
        }
        if (gVar == null) {
            Z(5);
            throw null;
        }
        if (fVar != null) {
            this.c = iVar;
            this.d = aVar;
            return;
        }
        Z(6);
        throw null;
    }
}
