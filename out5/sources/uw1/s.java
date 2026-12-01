package uw1;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s implements kv1.l {
    public static final s a = new s();

    @Override // kv1.l
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.descriptors.t Checks = (kotlin.reflect.jvm.internal.impl.descriptors.t) obj;
        v vVar = v.a;
        kotlin.jvm.internal.i.f(Checks, "$this$Checks");
        List<f1> listE = Checks.e();
        kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
        f1 f1Var = (f1) kotlin.collections.y.Q(listE);
        if (f1Var == null || DescriptorUtilsKt.a(f1Var) || f1Var.n0() != null) {
            return "last parameter should not have a default value or be a vararg";
        }
        return null;
    }
}
