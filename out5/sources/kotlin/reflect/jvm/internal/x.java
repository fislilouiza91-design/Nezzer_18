package kotlin.reflect.jvm.internal;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x implements kv1.a {
    public final y a;

    public x(y yVar) {
        this.a = yVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        Type[] lowerBounds;
        y yVar = this.a;
        Type type = null;
        if (yVar.isSuspend()) {
            Object objQ = kotlin.collections.y.Q(yVar.f().a());
            ParameterizedType parameterizedType = objQ instanceof ParameterizedType ? (ParameterizedType) objQ : null;
            if (kotlin.jvm.internal.i.a(parameterizedType != null ? parameterizedType.getRawType() : null, kotlin.coroutines.e.class)) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                kotlin.jvm.internal.i.e(actualTypeArguments, "getActualTypeArguments(...)");
                Object objW = kotlin.collections.o.w(actualTypeArguments);
                WildcardType wildcardType = objW instanceof WildcardType ? (WildcardType) objW : null;
                if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                    type = (Type) kotlin.collections.o.m(lowerBounds);
                }
            }
        }
        return type == null ? yVar.f().getReturnType() : type;
    }
}
