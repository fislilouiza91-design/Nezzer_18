package com.aliexpress.android.aehome.modules.topBar.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.types.DisplayMode;
import com.taobao.android.animationkit.GuardedLottieAnimationView;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.q0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aehome.modules.topBar.ui.CoinEntryView$fetchAndPrepareLottie$1", f = "CoinEntryView.kt", i = {}, l = {462}, m = "invokeSuspend", n = {}, s = {})
public final class CoinEntryView$fetchAndPrepareLottie$1 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ String $lottieUrl;
    int label;
    final /* synthetic */ CoinEntryView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoinEntryView$fetchAndPrepareLottie$1(CoinEntryView coinEntryView, String str, kotlin.coroutines.e<? super CoinEntryView$fetchAndPrepareLottie$1> eVar) {
        super(2, eVar);
        this.this$0 = coinEntryView;
        this.$lottieUrl = str;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-463990180") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-463990180", new Object[]{this, obj, eVar}) : new CoinEntryView$fetchAndPrepareLottie$1(this.this$0, this.$lottieUrl, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-621604598")) {
            return iSurgeon.surgeon$dispatch("-621604598", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            ax1.a aVar = q0.b;
            CoinEntryView$fetchAndPrepareLottie$1$composition$1 coinEntryView$fetchAndPrepareLottie$1$composition$1 = new CoinEntryView$fetchAndPrepareLottie$1$composition$1(this.this$0, this.$lottieUrl, null);
            this.label = 1;
            obj = kotlinx.coroutines.f.c(aVar, coinEntryView$fetchAndPrepareLottie$1$composition$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
        }
        com.airbnb.lottie.d dVar = (com.airbnb.lottie.d) obj;
        if (dVar == null) {
            vw.e eVar = vw.e.a;
            String str = this.$lottieUrl;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[CoinEntryView] lottie composition is null, url=" + str);
                System.out.println((Object) sb.toString());
            }
            return l.a;
        }
        GuardedLottieAnimationView guardedLottieAnimationView = this.this$0.i;
        if (guardedLottieAnimationView != null) {
            guardedLottieAnimationView.setComposition(dVar);
        }
        lw.b.a aVar2 = this.this$0.o;
        if (aVar2 != null && this.this$0.n == DisplayMode.EXPANDED) {
            this.this$0.f(aVar2);
        } else if (this.this$0.k == CoinEntryView.LottieTarget.COLLAPSED) {
            this.this$0.k();
        }
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-784426983") ? iSurgeon.surgeon$dispatch("-784426983", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
