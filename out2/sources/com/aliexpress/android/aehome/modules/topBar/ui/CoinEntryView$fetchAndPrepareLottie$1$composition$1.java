package com.aliexpress.android.aehome.modules.topBar.ui;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lcom/airbnb/lottie/d;", "<anonymous>", "(Lkotlinx/coroutines/e0;)Lcom/airbnb/lottie/d;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aehome.modules.topBar.ui.CoinEntryView$fetchAndPrepareLottie$1$composition$1", f = "CoinEntryView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class CoinEntryView$fetchAndPrepareLottie$1$composition$1 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super com.airbnb.lottie.d>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ String $lottieUrl;
    int label;
    final /* synthetic */ CoinEntryView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoinEntryView$fetchAndPrepareLottie$1$composition$1(CoinEntryView coinEntryView, String str, kotlin.coroutines.e<? super CoinEntryView$fetchAndPrepareLottie$1$composition$1> eVar) {
        super(2, eVar);
        this.this$0 = coinEntryView;
        this.$lottieUrl = str;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1709616239") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("1709616239", new Object[]{this, obj, eVar}) : new CoinEntryView$fetchAndPrepareLottie$1$composition$1(this.this$0, this.$lottieUrl, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738735529")) {
            return iSurgeon.surgeon$dispatch("-738735529", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        try {
            Context context = this.this$0.getContext();
            String str = this.$lottieUrl;
            HashMap map = com.airbnb.lottie.e.a;
            return (com.airbnb.lottie.d) b7.b.b(context, str, str).a;
        } catch (Throwable th) {
            if (!vw.e.a.f()) {
                return null;
            }
            System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, new StringBuilder("[CoinEntryView] lottie fetch failed: "), new StringBuilder("HomeFlowLog_New: ")));
            return null;
        }
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super com.airbnb.lottie.d> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2097520346") ? iSurgeon.surgeon$dispatch("-2097520346", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
