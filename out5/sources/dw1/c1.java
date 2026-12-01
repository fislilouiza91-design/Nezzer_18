package dw1;

import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\npredefinedEnhancementInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/PredefinedEnhancementInfoKt\n+ 2 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n+ 3 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancementBuilder\n*L\n1#1,347:1\n287#1:349\n13#2:348\n293#3:350\n293#3:351\n293#3:352\n293#3:353\n293#3:354\n293#3:355\n293#3:356\n293#3:357\n293#3:358\n293#3:359\n293#3:360\n293#3:361\n293#3:362\n293#3:363\n293#3:364\n293#3:365\n293#3:366\n*S KotlinDebug\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/PredefinedEnhancementInfoKt\n*L\n67#1:349\n56#1:348\n68#1:350\n73#1:351\n78#1:352\n93#1:353\n117#1:354\n134#1:355\n154#1:356\n202#1:357\n214#1:358\n234#1:359\n240#1:360\n246#1:361\n253#1:362\n258#1:363\n264#1:364\n270#1:365\n277#1:366\n*E\n"})
public final class c1 {

    @NotNull
    public static final h a = new h(NullabilityQualifier.NULLABLE, false);

    @NotNull
    public static final h b;

    @NotNull
    public static final h c;

    @NotNull
    public static final LinkedHashMap d;

    static {
        NullabilityQualifier nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        b = new h(nullabilityQualifier, false);
        c = new h(nullabilityQualifier, true);
        String strConcat = "java/lang/".concat("Object");
        String strConcat2 = "java/util/function/".concat("Predicate");
        String strConcat3 = "java/util/function/".concat("Function");
        String strConcat4 = "java/util/function/".concat("Consumer");
        String strConcat5 = "java/util/function/".concat("BiFunction");
        String strConcat6 = "java/util/function/".concat("BiConsumer");
        String strConcat7 = "java/util/function/".concat("UnaryOperator");
        String strConcat8 = "java/util/".concat("stream/Stream");
        String strConcat9 = "java/util/".concat("Optional");
        k1 k1Var = new k1();
        new k1.a(k1Var, "java/util/".concat("Iterator")).a("forEachRemaining", null, new k(strConcat4));
        new k1.a(k1Var, "java/lang/".concat("Iterable")).a("spliterator", null, new v());
        k1.a aVar = new k1.a(k1Var, "java/util/".concat("Collection"));
        aVar.a("removeIf", null, new g0(strConcat2));
        aVar.a("stream", null, new r0(strConcat8));
        aVar.a("parallelStream", null, new w0(strConcat8));
        k1.a aVar2 = new k1.a(k1Var, "java/util/".concat("List"));
        aVar2.a("replaceAll", null, new x0(strConcat7));
        aVar2.a("addFirst", "2.1", new y0(strConcat));
        aVar2.a("addLast", "2.1", new z0(strConcat, 0));
        aVar2.a("removeFirst", "2.1", new a1(strConcat));
        aVar2.a("removeLast", "2.1", new b1(strConcat, 0));
        k1.a aVar3 = new k1.a(k1Var, "java/util/".concat("LinkedList"));
        aVar3.a("addFirst", "2.1", new l(strConcat));
        aVar3.a("addLast", "2.1", new m(strConcat));
        aVar3.a("removeFirst", "2.1", new n(strConcat, 0));
        aVar3.a("removeLast", "2.1", new o(strConcat, 0));
        k1.a aVar4 = new k1.a(k1Var, "java/util/".concat("LinkedHashSet"));
        aVar4.a("addFirst", "2.2", new p(strConcat));
        aVar4.a("addLast", "2.2", new q(strConcat, 0));
        aVar4.a("removeFirst", "2.2", new r(strConcat, 0));
        aVar4.a("removeLast", "2.2", new s(strConcat));
        aVar4.a("getFirst", "2.2", new t(strConcat));
        aVar4.a("getLast", "2.2", new u(strConcat));
        k1.a aVar5 = new k1.a(k1Var, "java/util/".concat("Map"));
        aVar5.a("forEach", null, new w(strConcat6, 0));
        aVar5.a("putIfAbsent", null, new x(strConcat));
        aVar5.a("replace", null, new y(strConcat, 0));
        aVar5.a("replace", null, new z(strConcat));
        aVar5.a("replaceAll", null, new a0(strConcat5));
        aVar5.a("compute", null, new b0(strConcat, strConcat5));
        aVar5.a("computeIfAbsent", null, new c0(strConcat, strConcat3, 0));
        aVar5.a("computeIfPresent", null, new d0(strConcat, strConcat5));
        aVar5.a("merge", null, new e0(strConcat, strConcat5));
        k1.a aVar6 = new k1.a(k1Var, "java/util/".concat("LinkedHashMap"));
        aVar6.a("putFirst", "2.2", new f0(strConcat));
        aVar6.a("putLast", "2.2", new h0(strConcat, 0));
        k1.a aVar7 = new k1.a(k1Var, strConcat9);
        aVar7.a("empty", null, new i0(strConcat9, 0));
        aVar7.a("of", null, new j0(strConcat, strConcat9));
        aVar7.a("ofNullable", null, new k0(strConcat, strConcat9));
        aVar7.a(MtopConnection.REQ_MODE_GET, null, new l0(strConcat));
        aVar7.a("ifPresent", null, new m0(strConcat4));
        new k1.a(k1Var, "java/lang/".concat("ref/Reference")).a(MtopConnection.REQ_MODE_GET, null, new n0(strConcat));
        new k1.a(k1Var, strConcat2).a("test", null, new o0(strConcat));
        new k1.a(k1Var, "java/util/function/".concat("BiPredicate")).a("test", null, new p0(strConcat));
        new k1.a(k1Var, strConcat4).a("accept", null, new q0(strConcat, 0));
        new k1.a(k1Var, strConcat6).a("accept", null, new s0(strConcat));
        new k1.a(k1Var, strConcat3).a("apply", null, new t0(strConcat, 0));
        new k1.a(k1Var, strConcat5).a("apply", null, new u0(strConcat, 0));
        new k1.a(k1Var, "java/util/function/".concat("Supplier")).a(MtopConnection.REQ_MODE_GET, null, new v0(strConcat, 0));
        d = k1Var.a;
    }
}
