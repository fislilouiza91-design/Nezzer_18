package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,133:1\n105#1,9:134\n105#1,9:143\n105#1,9:152\n774#2:161\n865#2,2:162\n*S KotlinDebug\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes\n*L\n74#1:134,9\n78#1:143,9\n82#1:152,9\n99#1:161\n99#1:162,2\n*E\n"})
public final class c1 extends uw1.e<a1<?>, a1<?>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f59463b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final c1 f59464c = new c1(EmptyList.INSTANCE);

    @SourceDebugExtension({"SMAP\nTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
    public static final class a extends uw1.c0<a1<?>, a1<?>> {
        @NotNull
        public static c1 a(@NotNull List list) {
            return list.isEmpty() ? c1.f59464c : new c1(list);
        }

        public final int b(@NotNull ConcurrentHashMap concurrentHashMap, @NotNull String str, @NotNull uw1.b0 b0Var) {
            int iIntValue;
            kotlin.jvm.internal.i.f(concurrentHashMap, "<this>");
            Integer num = (Integer) concurrentHashMap.get(str);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = (Integer) concurrentHashMap.get(str);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        Object objInvoke = b0Var.invoke(str);
                        concurrentHashMap.putIfAbsent(str, Integer.valueOf(((Number) objInvoke).intValue()));
                        iIntValue = ((Number) objInvoke).intValue();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return iIntValue;
        }
    }

    public c1() {
        throw null;
    }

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
    public c1(List<? extends a1<?>> list) {
        uw1.l lVar = uw1.l.f71080a;
        kotlin.jvm.internal.i.d(lVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this.f71068a = lVar;
        for (a1<?> a1Var : list) {
            kotlin.reflect.d<? extends T> tClass = a1Var.b();
            kotlin.jvm.internal.i.f(tClass, "tClass");
            String qualifiedName = tClass.getQualifiedName();
            kotlin.jvm.internal.i.c(qualifiedName);
            a aVar = f59463b;
            int iB = aVar.b(aVar.f71057a, qualifiedName, new uw1.b0(aVar));
            int iA = this.f71068a.a();
            if (iA != 0) {
                if (iA == 1) {
                    uw1.c<T> cVar = this.f71068a;
                    try {
                        kotlin.jvm.internal.i.d(cVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                        uw1.r rVar = (uw1.r) cVar;
                        int i12 = rVar.f71088b;
                        if (i12 == iB) {
                            this.f71068a = new uw1.r(iB, a1Var);
                        } else {
                            uw1.d dVar = new uw1.d();
                            dVar.f71059a = new Object[20];
                            dVar.f71060b = 0;
                            dVar.c(i12, rVar.f71087a);
                            this.f71068a = dVar;
                        }
                    } catch (ClassCastException e12) {
                        throw new IllegalStateException(uw1.e.c(cVar, 1, "OneElementArrayMap"), e12);
                    }
                }
                this.f71068a.c(iB, a1Var);
            } else {
                uw1.c<T> cVar2 = this.f71068a;
                if (!(cVar2 instanceof uw1.l)) {
                    throw new IllegalStateException(uw1.e.c(cVar2, 0, "EmptyArrayMap"));
                }
                this.f71068a = new uw1.r(iB, a1Var);
            }
        }
    }
}
