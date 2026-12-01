package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o implements xw1.b.c {
    public static final o a = new o();

    @Override // xw1.b.c
    public final Iterable a(Object obj) {
        kotlin.reflect.l<Object>[] lVarArr = JvmBuiltInsCustomizer.h;
        return ((CallableMemberDescriptor) obj).z0().k();
    }
}
