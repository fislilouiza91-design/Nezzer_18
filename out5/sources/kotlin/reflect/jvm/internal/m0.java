package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m0 implements kv1.a {
    public final KClassImpl a;
    public final KClassImpl.a b;

    public m0(KClassImpl.a aVar, KClassImpl kClassImpl) {
        this.a = kClassImpl;
        this.b = aVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        KClassImpl kClassImpl = this.a;
        if (kClassImpl.getJClass().isAnonymousClass()) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.name.b classId = kClassImpl.getClassId();
        if (!classId.c) {
            String strB = classId.f().b();
            kotlin.jvm.internal.i.e(strB, "asString(...)");
            return strB;
        }
        Class jClass = kClassImpl.getJClass();
        this.b.getClass();
        String simpleName = jClass.getSimpleName();
        Method enclosingMethod = jClass.getEnclosingMethod();
        if (enclosingMethod != null) {
            return kotlin.text.w.Q(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return kotlin.text.w.P(simpleName);
        }
        return kotlin.text.w.Q(simpleName, enclosingConstructor.getName() + '$');
    }
}
