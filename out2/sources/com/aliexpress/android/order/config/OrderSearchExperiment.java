package com.aliexpress.android.order.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class OrderSearchExperiment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final OrderSearchExperiment a = new OrderSearchExperiment();

    @NotNull
    public static final OrderSearchExperiment$defaultReader$1 b = OrderSearchExperiment$defaultReader$1.INSTANCE;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1652887888")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1652887888", new Object[]{this})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1102841950");
        OrderSearchExperiment$defaultReader$1 orderSearchExperiment$defaultReader$1 = b;
        if (zSupport) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("1102841950", new Object[]{this, orderSearchExperiment$defaultReader$1})).booleanValue();
        }
        i.f(orderSearchExperiment$defaultReader$1, "reader");
        try {
            obj = Result.constructor-impl((String) orderSearchExperiment$defaultReader$1.invoke());
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = "0";
        }
        return i.a(obj, "1");
    }
}
