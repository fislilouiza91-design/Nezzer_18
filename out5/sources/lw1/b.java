package lw1;

import iw1.i;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.e0;
import qv1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\ninlineClassManglingRules.kt\nKotlin\n*S Kotlin\n*F\n+ 1 inlineClassManglingRules.kt\norg/jetbrains/kotlin/resolve/jvm/InlineClassManglingRulesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1761#2,3:54\n1761#2,3:57\n1#3:60\n*S KotlinDebug\n*F\n+ 1 inlineClassManglingRules.kt\norg/jetbrains/kotlin/resolve/jvm/InlineClassManglingRulesKt\n*L\n21#1:54,3\n27#1:57,3\n*E\n"})
public final class b {
    public static final boolean a(e0 e0Var) {
        f fVarB = e0Var.F0().b();
        if (fVarB != null && ((i.b(fVarB) && i.f(fVarB) && !DescriptorUtilsKt.g((kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB).equals(n.h)) || i.h(e0Var))) {
            return true;
        }
        f fVarB2 = e0Var.F0().b();
        z0 z0Var = fVarB2 instanceof z0 ? (z0) fVarB2 : null;
        return z0Var != null && a(sw1.c.f(z0Var));
    }
}
