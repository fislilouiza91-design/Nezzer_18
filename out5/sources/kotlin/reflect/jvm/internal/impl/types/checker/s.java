package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.e1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nutils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utils.kt\norg/jetbrains/kotlin/types/checker/UtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1761#2,3:109\n*S KotlinDebug\n*F\n+ 1 utils.kt\norg/jetbrains/kotlin/types/checker/UtilsKt\n*L\n51#1:109,3\n*E\n"})
public final class s {
    public static final String a(e1 e1Var) {
        StringBuilder sb = new StringBuilder();
        b("type: " + e1Var, sb);
        b("hashCode: " + e1Var.hashCode(), sb);
        b("javaClass: " + e1Var.getClass().getCanonicalName(), sb);
        for (kotlin.reflect.jvm.internal.impl.descriptors.i iVarB = e1Var.b(); iVarB != null; iVarB = iVarB.d()) {
            b("fqName: " + kotlin.reflect.jvm.internal.impl.renderer.m.a.w(iVarB), sb);
            b("javaClass: " + iVarB.getClass().getCanonicalName(), sb);
        }
        return sb.toString();
    }

    public static final void b(String str, StringBuilder sb) {
        kotlin.jvm.internal.i.f(str, "<this>");
        sb.append(str);
        sb.append('\n');
    }
}
