package uw1;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nmodifierChecks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 modifierChecks.kt\norg/jetbrains/kotlin/util/NoDefaultAndVarargsCheck\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,264:1\n1740#2,3:265\n*S KotlinDebug\n*F\n+ 1 modifierChecks.kt\norg/jetbrains/kotlin/util/NoDefaultAndVarargsCheck\n*L\n105#1:265,3\n*E\n"})
public final class p implements f {

    @NotNull
    public static final p a = new p();

    @Override // uw1.f
    public final boolean a(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        List<f1> listE = javaMethodDescriptor.e();
        kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
        List<f1> list = listE;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (f1 f1Var : list) {
            kotlin.jvm.internal.i.c(f1Var);
            if (DescriptorUtilsKt.a(f1Var) || f1Var.n0() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // uw1.f
    @Nullable
    public final String b(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        return f.a.a(this, javaMethodDescriptor);
    }

    @Override // uw1.f
    @NotNull
    public final String getDescription() {
        return "should not have varargs or parameters with default values";
    }
}
