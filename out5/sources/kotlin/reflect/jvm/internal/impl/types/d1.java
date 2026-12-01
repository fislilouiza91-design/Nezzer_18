package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
public final class d1 {
    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public static final c1 a(@NotNull c1 c1Var, @NotNull rv1.g gVar) {
        c1 c1VarA;
        kotlin.jvm.internal.i.f(c1Var, "<this>");
        if (k.a(c1Var) == gVar) {
            return c1Var;
        }
        j jVar = (j) k.b.b(c1Var, k.a[0]);
        if (jVar != null) {
            if (c1Var.isEmpty()) {
                c1VarA = c1Var;
            } else {
                Iterable iterable = c1Var.a;
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (!kotlin.jvm.internal.i.a((a1) obj, jVar)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() == c1Var.a.a()) {
                    c1VarA = c1Var;
                } else {
                    c1.b.getClass();
                    c1VarA = c1.a.a(arrayList);
                }
            }
            if (c1VarA != null) {
                c1Var = c1VarA;
            }
        }
        if (gVar.iterator().hasNext() || !gVar.isEmpty()) {
            j jVar2 = new j(gVar);
            kotlin.reflect.d<? extends j> kClass = jVar2.b();
            c1.a aVar = c1.b;
            aVar.getClass();
            kotlin.jvm.internal.i.f(kClass, "kClass");
            String qualifiedName = kClass.getQualifiedName();
            kotlin.jvm.internal.i.c(qualifiedName);
            if (c1Var.a.get(aVar.b(aVar.a, qualifiedName, new uw1.b0(aVar))) == null) {
                return c1Var.isEmpty() ? new c1(kotlin.collections.q.b(jVar2)) : c1.a.a(kotlin.collections.y.W(kotlin.collections.y.i0(c1Var), jVar2));
            }
        }
        return c1Var;
    }

    @NotNull
    public static final c1 b(@NotNull rv1.g gVar) {
        kotlin.jvm.internal.i.f(gVar, "<this>");
        if (gVar.isEmpty()) {
            c1.b.getClass();
            return c1.c;
        }
        c1.a aVar = c1.b;
        List listB = kotlin.collections.q.b(new j(gVar));
        aVar.getClass();
        return c1.a.a(listB);
    }
}
