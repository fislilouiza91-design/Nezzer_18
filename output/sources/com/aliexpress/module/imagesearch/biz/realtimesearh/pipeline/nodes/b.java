package com.aliexpress.module.imagesearch.biz.realtimesearh.pipeline.nodes;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.imagesearch.biz.realtimesearh.pojo.RealtimeObject;
import java.util.Comparator;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 FindMainObjectNode.kt\ncom/aliexpress/module/imagesearch/biz/realtimesearh/pipeline/nodes/FindMainObjectNode\n*L\n1#1,328:1\n52#2:329\n*E\n"})
public final class b<T> implements Comparator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32019b;

    public b(int i12, int i13) {
        this.f32018a = i12;
        this.f32019b = i13;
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
    @Override // java.util.Comparator
    public final int compare(T t7, T t12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "312224963")) {
            return ((Integer) iSurgeon.surgeon$dispatch("312224963", new Object[]{this, t7, t12})).intValue();
        }
        RealtimeObject realtimeObject = (RealtimeObject) t7;
        float centerX = realtimeObject.getCenterX();
        int i12 = this.f32018a;
        double d12 = 2;
        float fPow = (float) Math.pow(centerX - i12, d12);
        float centerY = realtimeObject.getCenterY();
        int i13 = this.f32019b;
        RealtimeObject realtimeObject2 = (RealtimeObject) t12;
        return fv1.a.a(Float.valueOf(fPow + ((float) Math.pow(centerY - i13, d12))), Float.valueOf(((float) Math.pow(realtimeObject2.getCenterX() - i12, d12)) + ((float) Math.pow(realtimeObject2.getCenterY() - i13, d12))));
    }
}
