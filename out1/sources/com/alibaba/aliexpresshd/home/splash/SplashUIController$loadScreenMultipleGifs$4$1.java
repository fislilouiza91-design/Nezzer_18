package com.alibaba.aliexpresshd.home.splash;

import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.alibaba.aliexpresshd.home.splash.SplashUIController$loadScreenMultipleGifs$4$1", f = "SplashUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SplashUIController$loadScreenMultipleGifs$4$1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ SplashScreen.AnimationResource $animationResource;
    final /* synthetic */ int $index;
    final /* synthetic */ boolean $isDowngrade;
    final /* synthetic */ CountDownLatch $latch;
    final /* synthetic */ SplashScreen.Screen $task;
    int label;
    final /* synthetic */ a0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashUIController$loadScreenMultipleGifs$4$1(boolean z10, a0 a0Var, FragmentActivity fragmentActivity, SplashScreen.AnimationResource animationResource, int i10, SplashScreen.Screen screen, CountDownLatch countDownLatch, kotlin.coroutines.e<? super SplashUIController$loadScreenMultipleGifs$4$1> eVar) {
        super(2, eVar);
        this.$isDowngrade = z10;
        this.this$0 = a0Var;
        this.$activity = fragmentActivity;
        this.$animationResource = animationResource;
        this.$index = i10;
        this.$task = screen;
        this.$latch = countDownLatch;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1105193716") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("1105193716", new Object[]{this, obj, eVar}) : new SplashUIController$loadScreenMultipleGifs$4$1(this.$isDowngrade, this.this$0, this.$activity, this.$animationResource, this.$index, this.$task, this.$latch, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1816210574")) {
            return iSurgeon.surgeon$dispatch("-1816210574", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        if (this.$isDowngrade) {
            a0 a0Var = this.this$0;
            FragmentActivity fragmentActivity = this.$activity;
            String path = d.l(this.$animationResource.downgradeImage).getPath();
            kotlin.jvm.internal.i.e(path, "getScreenCacheFile(anima…urce.downgradeImage).path");
            a0.a aVar = a0.O;
            Bitmap bitmapP = a0Var.P(fragmentActivity, path);
            Bitmap[] bitmapArr = this.this$0.C;
            if (bitmapArr != null) {
                bitmapArr[this.$index] = bitmapP;
            }
        } else {
            a0 a0Var2 = this.this$0;
            FragmentActivity fragmentActivity2 = this.$activity;
            String path2 = d.l(this.$animationResource.url).getPath();
            kotlin.jvm.internal.i.e(path2, "getScreenCacheFile(animationResource.url).path");
            nf1.c cVarY = a0.y(a0Var2, fragmentActivity2, path2);
            nf1.c[] cVarArr = this.this$0.D;
            if (cVarArr != null) {
                cVarArr[this.$index] = cVarY;
            }
        }
        a0 a0Var3 = this.this$0;
        FragmentActivity fragmentActivity3 = this.$activity;
        String path3 = d.l(this.$animationResource.animationLinkImage).getPath();
        kotlin.jvm.internal.i.e(path3, "getScreenCacheFile(anima….animationLinkImage).path");
        Bitmap bitmapP2 = a0Var3.P(fragmentActivity3, path3);
        a0 a0Var4 = this.this$0;
        Bitmap[] bitmapArr2 = a0Var4.E;
        if (bitmapArr2 != null) {
            bitmapArr2[this.$index] = bitmapP2;
        }
        if (a0Var4.f8346t == null) {
            a0 a0Var5 = this.this$0;
            FragmentActivity fragmentActivity4 = this.$activity;
            String path4 = d.l(this.$task.bottomLogo).getPath();
            kotlin.jvm.internal.i.e(path4, "getScreenCacheFile(task.bottomLogo).path");
            a0Var5.f8346t = a0Var5.P(fragmentActivity4, path4);
        }
        this.$latch.countDown();
        return kotlin.l.a;
    }

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "348969089") ? iSurgeon.surgeon$dispatch("348969089", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
