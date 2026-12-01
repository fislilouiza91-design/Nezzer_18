package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u extends w implements cw1.n {

    @NotNull
    public final Field a;

    public u(@NotNull Field field) {
        this.a = field;
    }

    @Override // cw1.n
    public final boolean B() {
        return this.a.isEnumConstant();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w
    public final Member F() {
        return this.a;
    }

    @Override // cw1.n
    public final cw1.w getType() {
        Type genericType = this.a.getGenericType();
        kotlin.jvm.internal.i.e(genericType, "getGenericType(...)");
        boolean z = genericType instanceof Class;
        if (z) {
            Class cls = (Class) genericType;
            if (cls.isPrimitive()) {
                return new z(cls);
            }
        }
        if ((genericType instanceof GenericArrayType) || (z && ((Class) genericType).isArray())) {
            return new l(genericType);
        }
        return genericType instanceof WildcardType ? new e0((WildcardType) genericType) : new q(genericType);
    }
}
