package com.alibaba.aliexpresshd.home.splash;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.alibaba.aliexpresshd.home.splash.SplashUIController$loadScreenMultipleGifs$5", f = "SplashUIController.kt", i = {}, l = {785}, m = "invokeSuspend", n = {}, s = {})
public final class SplashUIController$loadScreenMultipleGifs$5 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ CountDownLatch $latch;
    int label;
    final /* synthetic */ a0 this$0;

    /* JADX INFO: renamed from: com.alibaba.aliexpresshd.home.splash.SplashUIController$loadScreenMultipleGifs$5$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.alibaba.aliexpresshd.home.splash.SplashUIController$loadScreenMultipleGifs$5$1", f = "SplashUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ CountDownLatch $latch;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CountDownLatch countDownLatch, kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$latch = countDownLatch;
        }

        @NotNull
        public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1780886325") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("1780886325", new Object[]{this, obj, eVar}) : new AnonymousClass1(this.$latch, eVar);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InterruptedException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1795873199")) {
                return iSurgeon.surgeon$dispatch("-1795873199", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
            this.$latch.await();
            return kotlin.l.a;
        }

        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-604232544") ? iSurgeon.surgeon$dispatch("-604232544", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashUIController$loadScreenMultipleGifs$5(a0 a0Var, FragmentActivity fragmentActivity, CountDownLatch countDownLatch, kotlin.coroutines.e<? super SplashUIController$loadScreenMultipleGifs$5> eVar) {
        super(2, eVar);
        this.this$0 = a0Var;
        this.$activity = fragmentActivity;
        this.$latch = countDownLatch;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2102517336") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-2102517336", new Object[]{this, obj, eVar}) : new SplashUIController$loadScreenMultipleGifs$5(this.this$0, this.$activity, this.$latch, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1053568830")) {
            return iSurgeon.surgeon$dispatch("1053568830", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.g.b(obj);
            ax1.a aVar = q0.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$latch, null);
            this.label = 1;
            if (kotlinx.coroutines.f.c(aVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
        }
        if (this.this$0.G.compareAndSet(false, true) && !this.this$0.A) {
            this.this$0.a0(this.$activity);
        }
        return kotlin.l.a;
    }

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1843612339") ? iSurgeon.surgeon$dispatch("-1843612339", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
