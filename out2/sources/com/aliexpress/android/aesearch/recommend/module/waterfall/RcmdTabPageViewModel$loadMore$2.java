package com.aliexpress.android.aesearch.recommend.module.waterfall;

import androidx.lifecycle.w0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$loadMore$2", f = "RcmdTabPageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RcmdTabPageViewModel$loadMore$2 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ int $nextPage;
    final /* synthetic */ Map<String, String> $params;
    int label;
    final /* synthetic */ RcmdTabPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdTabPageViewModel$loadMore$2(RcmdTabPageViewModel rcmdTabPageViewModel, Map<String, String> map, int i, kotlin.coroutines.e<? super RcmdTabPageViewModel$loadMore$2> eVar) {
        super(2, eVar);
        this.this$0 = rcmdTabPageViewModel;
        this.$params = map;
        this.$nextPage = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invokeSuspend$lambda-0, reason: not valid java name */
    public static final void m458invokeSuspend$lambda0(RcmdTabPageViewModel rcmdTabPageViewModel, int i, hz.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "820148270")) {
            iSurgeon.surgeon$dispatch("820148270", new Object[]{rcmdTabPageViewModel, Integer.valueOf(i), cVar});
            return;
        }
        e0 e0VarA = w0.a(rcmdTabPageViewModel);
        ax1.b bVar = q0.a;
        kotlinx.coroutines.f.a(e0VarA, u.a.m0(), (CoroutineStart) null, new RcmdTabPageViewModel$loadMore$2$1$1(cVar, rcmdTabPageViewModel, i, null), 2);
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1767251231") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("1767251231", new Object[]{this, obj, eVar}) : new RcmdTabPageViewModel$loadMore$2(this.this$0, this.$params, this.$nextPage, eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.aliexpress.android.aesearch.recommend.module.waterfall.h] */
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
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-176029785")) {
            return iSurgeon.surgeon$dispatch("-176029785", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        final RcmdTabPageViewModel rcmdTabPageViewModel = this.this$0;
        com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.c cVar = rcmdTabPageViewModel.a;
        Map<String, String> map = this.$params;
        final int i = this.$nextPage;
        cVar.c(map, new com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.c.b() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.h
            @Override // com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.c.b
            public final void a(hz.c cVar2) {
                RcmdTabPageViewModel$loadMore$2.m458invokeSuspend$lambda0(rcmdTabPageViewModel, i, cVar2);
            }
        });
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1214575222") ? iSurgeon.surgeon$dispatch("1214575222", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
