package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends xw1.b.AbstractC0162b<CallableMemberDescriptor, CallableMemberDescriptor> {
    public final /* synthetic */ Ref$ObjectRef<CallableMemberDescriptor> a;
    public final /* synthetic */ l<CallableMemberDescriptor, Boolean> b;

    public e(l lVar, Ref$ObjectRef ref$ObjectRef) {
        this.a = ref$ObjectRef;
        this.b = lVar;
    }

    @Override // xw1.b.d
    public final Object a() {
        return this.a.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor] */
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
    @Override // xw1.b.AbstractC0162b, xw1.b.d
    public final void b(Object obj) {
        ?? current = (CallableMemberDescriptor) obj;
        i.f(current, "current");
        Ref$ObjectRef<CallableMemberDescriptor> ref$ObjectRef = this.a;
        if (ref$ObjectRef.element == null && ((Boolean) this.b.invoke(current)).booleanValue()) {
            ref$ObjectRef.element = current;
        }
    }

    @Override // xw1.b.d
    public final boolean c(Object obj) {
        CallableMemberDescriptor current = (CallableMemberDescriptor) obj;
        i.f(current, "current");
        return this.a.element == null;
    }
}
