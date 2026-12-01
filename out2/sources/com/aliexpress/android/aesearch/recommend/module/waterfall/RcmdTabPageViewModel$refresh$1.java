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
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$refresh$1", f = "RcmdTabPageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RcmdTabPageViewModel$refresh$1 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Map<String, String> $params;
    int label;
    final /* synthetic */ RcmdTabPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdTabPageViewModel$refresh$1(RcmdTabPageViewModel rcmdTabPageViewModel, Map<String, String> map, kotlin.coroutines.e<? super RcmdTabPageViewModel$refresh$1> eVar) {
        super(2, eVar);
        this.this$0 = rcmdTabPageViewModel;
        this.$params = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invokeSuspend$lambda-0, reason: not valid java name */
    public static final void m459invokeSuspend$lambda0(RcmdTabPageViewModel rcmdTabPageViewModel, hz.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "793482740")) {
            iSurgeon.surgeon$dispatch("793482740", new Object[]{rcmdTabPageViewModel, cVar});
            return;
        }
        e0 e0VarA = w0.a(rcmdTabPageViewModel);
        ax1.b bVar = q0.a;
        kotlinx.coroutines.f.a(e0VarA, u.a.m0(), (CoroutineStart) null, new RcmdTabPageViewModel$refresh$1$1$1(rcmdTabPageViewModel, cVar, null), 2);
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1849979862") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("1849979862", new Object[]{this, obj, eVar}) : new RcmdTabPageViewModel$refresh$1(this.this$0, this.$params, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-598172464")) {
            return iSurgeon.surgeon$dispatch("-598172464", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        RcmdTabPageViewModel rcmdTabPageViewModel = this.this$0;
        rcmdTabPageViewModel.a.f(this.$params, new i(rcmdTabPageViewModel));
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "471993439") ? iSurgeon.surgeon$dispatch("471993439", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
