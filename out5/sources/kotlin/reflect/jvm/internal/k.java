package kotlin.reflect.jvm.internal;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k implements kv1.l {
    public static final k a = new k();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        Class<?> returnType = ((Method) obj).getReturnType();
        kotlin.jvm.internal.i.e(returnType, "getReturnType(...)");
        return kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.b(returnType);
    }
}
