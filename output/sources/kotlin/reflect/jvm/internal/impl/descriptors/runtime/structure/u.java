package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u extends w implements cw1.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Field f58383a;

    public u(@NotNull Field field) {
        this.f58383a = field;
    }

    @Override // cw1.n
    public final boolean B() {
        return this.f58383a.isEnumConstant();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w
    public final Member F() {
        return this.f58383a;
    }

    @Override // cw1.n
    public final cw1.w getType() {
        Type genericType = this.f58383a.getGenericType();
        kotlin.jvm.internal.i.e(genericType, "getGenericType(...)");
        boolean z12 = genericType instanceof Class;
        if (z12) {
            Class cls = (Class) genericType;
            if (cls.isPrimitive()) {
                return new z(cls);
            }
        }
        if ((genericType instanceof GenericArrayType) || (z12 && ((Class) genericType).isArray())) {
            return new l(genericType);
        }
        return genericType instanceof WildcardType ? new e0((WildcardType) genericType) : new q(genericType);
    }
}
