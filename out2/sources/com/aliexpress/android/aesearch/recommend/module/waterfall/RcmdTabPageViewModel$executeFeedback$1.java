package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlinx.coroutines.e0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$executeFeedback$1", f = "RcmdTabPageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RcmdTabPageViewModel$executeFeedback$1 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ String $appId;
    final /* synthetic */ JSONObject $extInfo;
    final /* synthetic */ kv1.a<l> $onError;
    final /* synthetic */ kv1.l<String, l> $onSuccess;
    int label;
    final /* synthetic */ RcmdTabPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RcmdTabPageViewModel$executeFeedback$1(RcmdTabPageViewModel rcmdTabPageViewModel, String str, JSONObject jSONObject, kv1.l<? super String, l> lVar, kv1.a<l> aVar, kotlin.coroutines.e<? super RcmdTabPageViewModel$executeFeedback$1> eVar) {
        super(2, eVar);
        this.this$0 = rcmdTabPageViewModel;
        this.$appId = str;
        this.$extInfo = jSONObject;
        this.$onSuccess = lVar;
        this.$onError = aVar;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-735963435") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-735963435", new Object[]{this, obj, eVar}) : new RcmdTabPageViewModel$executeFeedback$1(this.this$0, this.$appId, this.$extInfo, this.$onSuccess, this.$onError, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-907112783")) {
            return iSurgeon.surgeon$dispatch("-907112783", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        cy.a aVar = this.this$0.b;
        String str = this.$appId;
        JSONObject jSONObject = this.$extInfo;
        final kv1.l<String, l> lVar = this.$onSuccess;
        kv1.l<String, l> lVar2 = new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$executeFeedback$1.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((String) obj2);
                return l.a;
            }

            public final void invoke(@Nullable String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1359084122")) {
                    iSurgeon2.surgeon$dispatch("-1359084122", new Object[]{this, str2});
                } else {
                    lVar.invoke(str2);
                }
            }
        };
        final kv1.a<l> aVar2 = this.$onError;
        aVar.a(jSONObject, str, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$executeFeedback$1.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m457invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m457invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-589234117")) {
                    iSurgeon2.surgeon$dispatch("-589234117", new Object[]{this});
                } else {
                    aVar2.invoke();
                }
            }
        }, lVar2);
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1463620864") ? iSurgeon.surgeon$dispatch("1463620864", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
