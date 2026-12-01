package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class DistinctFlowImpl$collect$2<T> implements d {
    public final /* synthetic */ DistinctFlowImpl<T> a;
    public final /* synthetic */ Ref$ObjectRef<Object> b;
    public final /* synthetic */ d<T> c;

    /* JADX WARN: Multi-variable type inference failed */
    public DistinctFlowImpl$collect$2(DistinctFlowImpl<T> distinctFlowImpl, Ref$ObjectRef<Object> ref$ObjectRef, d<? super T> dVar) {
        this.a = distinctFlowImpl;
        this.b = ref$ObjectRef;
        this.c = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v4, types: [kotlin.jvm.internal.Lambda, kv1.p] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlinx.coroutines.flow.d
    @Nullable
    public final Object emit(T t, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) throws Throwable {
        DistinctFlowImpl$collect$2$emit$1 distinctFlowImpl$collect$2$emit$1;
        if (eVar instanceof DistinctFlowImpl$collect$2$emit$1) {
            distinctFlowImpl$collect$2$emit$1 = (DistinctFlowImpl$collect$2$emit$1) eVar;
            int i = distinctFlowImpl$collect$2$emit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                distinctFlowImpl$collect$2$emit$1.label = i - Integer.MIN_VALUE;
            } else {
                distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, eVar);
            }
        } else {
            distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, eVar);
        }
        Object obj = distinctFlowImpl$collect$2$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = distinctFlowImpl$collect$2$emit$1.label;
        if (i2 == 0) {
            kotlin.g.b(obj);
            DistinctFlowImpl<T> distinctFlowImpl = this.a;
            T t2 = (T) distinctFlowImpl.b.invoke(t);
            Ref$ObjectRef<Object> ref$ObjectRef = this.b;
            Object obj2 = ref$ObjectRef.element;
            if (obj2 != kotlinx.coroutines.flow.internal.n.a && ((Boolean) distinctFlowImpl.c.invoke(obj2, t2)).booleanValue()) {
                return kotlin.l.a;
            }
            ref$ObjectRef.element = t2;
            distinctFlowImpl$collect$2$emit$1.label = 1;
            if (this.c.emit(t, distinctFlowImpl$collect$2$emit$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
        }
        return kotlin.l.a;
    }
}
