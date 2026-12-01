package com.aliexpress.component.ahe.view.widgets;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.e0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lcom/airbnb/lottie/d;", "<anonymous>", "(Lkotlinx/coroutines/e0;)Lcom/airbnb/lottie/d;"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.aliexpress.component.ahe.view.widgets.LottieView$fetchLottieComposition$2", f = "LottieView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class LottieView$fetchLottieComposition$2 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super com.airbnb.lottie.d>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ String $lottieUrl;
    int label;
    final /* synthetic */ LottieView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieView$fetchLottieComposition$2(LottieView lottieView, String str, kotlin.coroutines.e<? super LottieView$fetchLottieComposition$2> eVar) {
        super(2, eVar);
        this.this$0 = lottieView;
        this.$lottieUrl = str;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2053152327") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-2053152327", new Object[]{this, obj, eVar}) : new LottieView$fetchLottieComposition$2(this.this$0, this.$lottieUrl, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        com.airbnb.lottie.d dVar;
        Properties properties;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727805005")) {
            return iSurgeon.surgeon$dispatch("727805005", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        LottieView lottieView = this.this$0;
        String str = this.$lottieUrl;
        com.airbnb.lottie.d dVar2 = null;
        try {
            Context context = lottieView.getContext();
            try {
                HashMap map = com.airbnb.lottie.e.a;
                dVar = (com.airbnb.lottie.d) b7.b.b(context, str, str).a;
                try {
                    if (dVar == null) {
                        com.aliexpress.service.utils.l.c("LottieView", "fetchLottieComposition failed. composition is null.", new Object[0]);
                        properties = new Properties();
                        kotlin.h.a("errorMsg", "downloadFailure");
                        ke.i.d("FETCH_LOTTIE_ERROR", properties);
                    } else {
                        com.aliexpress.service.utils.l.a("LottieView", "fetchLottieComposition success", new Object[0]);
                        properties = kotlin.l.a;
                    }
                    obj2 = Result.constructor-impl(properties);
                } catch (Throwable th) {
                    th = th;
                    dVar2 = dVar;
                    obj2 = Result.constructor-impl(kotlin.g.a(th));
                    dVar = dVar2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            com.aliexpress.service.utils.l.c("LottieView", kotlin.jvm.internal.i.l(th4, "fetchLottieComposition failed. return null. error:"), new Object[0]);
            Properties properties2 = new Properties();
            kotlin.h.a("errorMsg", kotlin.jvm.internal.i.l(th4, "downloadError:"));
            ke.i.d("FETCH_LOTTIE_ERROR", properties2);
        }
        return dVar;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super com.airbnb.lottie.d> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-89444452") ? iSurgeon.surgeon$dispatch("-89444452", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
