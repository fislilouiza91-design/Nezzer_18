package com.aliexpress.adc.bridge.systemwebview.net.interceptor;

import as.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Las/f;", "data", "Lkotlin/l;", AbilitySpanImpl.INVOKE, "(Las/f;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class ImageInterceptor$fetchDataWithTimeout$1 extends Lambda implements l<f, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ CountDownLatch $latch;
    final /* synthetic */ Ref$ObjectRef<f> $result;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageInterceptor$fetchDataWithTimeout$1(Ref$ObjectRef<f> ref$ObjectRef, CountDownLatch countDownLatch) {
        super(1);
        this.$result = ref$ObjectRef;
        this.$latch = countDownLatch;
    }

    @Override // kv1.l
    public /* bridge */ /* synthetic */ kotlin.l invoke(f fVar) {
        invoke2(fVar);
        return kotlin.l.f58020a;
    }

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
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1357617823")) {
            iSurgeon.surgeon$dispatch("1357617823", new Object[]{this, fVar});
        } else {
            this.$result.element = fVar;
            this.$latch.countDown();
        }
    }
}
