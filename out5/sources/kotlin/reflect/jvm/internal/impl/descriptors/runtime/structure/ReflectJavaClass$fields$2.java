package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Field;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final /* synthetic */ class ReflectJavaClass$fields$2 extends FunctionReferenceImpl implements kv1.l<Field, u> {
    public static final ReflectJavaClass$fields$2 INSTANCE = new ReflectJavaClass$fields$2();

    public ReflectJavaClass$fields$2() {
        super(1, u.class, "<init>", "<init>(Ljava/lang/reflect/Field;)V", 0);
    }

    @Override // kv1.l
    public final u invoke(Field p0) {
        kotlin.jvm.internal.i.f(p0, "p0");
        return new u(p0);
    }
}
