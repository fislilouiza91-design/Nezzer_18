package dw1;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\npredefinedEnhancementInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,347:1\n1563#2:348\n1634#2,3:349\n*S KotlinDebug\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo\n*L\n41#1:348\n41#1:349,3\n*E\n"})
public final class d1 {

    @Nullable
    public final m1 a;

    @NotNull
    public final List<m1> b;

    @Nullable
    public final String c;

    @Nullable
    public final d1 d;

    public d1(@Nullable m1 m1Var, @NotNull List<m1> parametersInfo, @Nullable String str) {
        kotlin.jvm.internal.i.f(parametersInfo, "parametersInfo");
        this.a = m1Var;
        this.b = parametersInfo;
        this.c = str;
        d1 d1Var = null;
        if (str != null) {
            m1 m1VarA = m1Var != null ? m1Var.a() : null;
            List<m1> list = parametersInfo;
            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
            for (m1 m1Var2 : list) {
                arrayList.add(m1Var2 != null ? m1Var2.a() : null);
            }
            d1Var = new d1(m1VarA, arrayList, null);
        }
        this.d = d1Var;
    }

    public d1() {
        this(null, EmptyList.INSTANCE, null);
    }
}
