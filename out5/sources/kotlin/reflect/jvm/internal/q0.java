package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q0 implements kv1.a {
    public final KClassImpl.a a;
    public final KClassImpl b;

    public q0(KClassImpl.a aVar, KClassImpl kClassImpl) {
        this.a = aVar;
        this.b = kClassImpl;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    @Override // kv1.a
    public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
        Field declaredField;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarA = this.a.a();
        if (dVarA.getKind() != ClassKind.OBJECT) {
            return null;
        }
        boolean zT = dVarA.T();
        KClassImpl kClassImpl = this.b;
        if (zT) {
            LinkedHashSet linkedHashSet = qv1.d.a;
            if (qv1.e.a(dVarA)) {
                declaredField = kClassImpl.getJClass().getDeclaredField("INSTANCE");
            } else {
                declaredField = kClassImpl.getJClass().getEnclosingClass().getDeclaredField(dVarA.getName().b());
            }
        } else {
            declaredField = kClassImpl.getJClass().getDeclaredField("INSTANCE");
        }
        Object obj = declaredField.get(null);
        kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
        return obj;
    }
}
