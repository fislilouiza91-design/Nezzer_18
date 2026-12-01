package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Method;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final /* synthetic */ class ReflectJavaClass$methods$2 extends FunctionReferenceImpl implements kv1.l<Method, x> {
    public static final ReflectJavaClass$methods$2 INSTANCE = new ReflectJavaClass$methods$2();

    public ReflectJavaClass$methods$2() {
        super(1, x.class, "<init>", "<init>(Ljava/lang/reflect/Method;)V", 0);
    }

    @Override // kv1.l
    public final x invoke(Method p0) {
        kotlin.jvm.internal.i.f(p0, "p0");
        return new x(p0);
    }
}
