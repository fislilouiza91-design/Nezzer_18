package com.aliexpress.android.moduleaidetail.ui.description;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.log.TLog;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.s1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.moduleaidetail.ui.description.MainPicBlurTool$trySetBlurImage$1", f = "MainPicBlurTool.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
public final class MainPicBlurTool$trySetBlurImage$1 extends SuspendLambda implements kv1.p<e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ WeakReference<ImageView> $blurImageView;
    final /* synthetic */ kv1.l<Bitmap, kotlin.l> $callback;
    final /* synthetic */ Drawable $resource;
    final /* synthetic */ float $scale;
    int label;

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.description.MainPicBlurTool$trySetBlurImage$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.moduleaidetail.ui.description.MainPicBlurTool$trySetBlurImage$1$2", f = "MainPicBlurTool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements kv1.p<e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ WeakReference<ImageView> $blurImageView;
        final /* synthetic */ kv1.l<Bitmap, kotlin.l> $callback;
        final /* synthetic */ Ref.ObjectRef<Bitmap> $outputBitmap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Ref.ObjectRef<Bitmap> objectRef, WeakReference<ImageView> weakReference, kv1.l<? super Bitmap, kotlin.l> lVar, kotlin.coroutines.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.$outputBitmap = objectRef;
            this.$blurImageView = weakReference;
            this.$callback = lVar;
        }

        @NotNull
        public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2075804885") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("2075804885", new Object[]{this, obj, eVar}) : new AnonymousClass2(this.$outputBitmap, this.$blurImageView, this.$callback, eVar);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.l lVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-271179599")) {
                return iSurgeon.surgeon$dispatch("-271179599", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
            Ref.ObjectRef<Bitmap> objectRef = this.$outputBitmap;
            WeakReference<ImageView> weakReference = this.$blurImageView;
            kv1.l<Bitmap, kotlin.l> lVar2 = this.$callback;
            try {
                Object obj2 = objectRef.element;
                if (obj2 != null && !((Bitmap) obj2).isRecycled()) {
                    ImageView imageView = weakReference.get();
                    if (imageView != null) {
                        imageView.setImageBitmap((Bitmap) objectRef.element);
                    }
                    if (lVar2 != null) {
                        try {
                            lVar2.invoke(objectRef.element);
                            lVar = kotlin.l.a;
                        } catch (Throwable th) {
                            Result.constructor-impl(kotlin.g.a(th));
                        }
                    } else {
                        lVar = null;
                    }
                    Result.constructor-impl(lVar);
                    TLog.logi("Page_Detail", "Pdp_PageFlash_Blur", "setImage");
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
            return kotlin.l.a;
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2106468096") ? iSurgeon.surgeon$dispatch("2106468096", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MainPicBlurTool$trySetBlurImage$1(Drawable drawable, float f, WeakReference<ImageView> weakReference, kv1.l<? super Bitmap, kotlin.l> lVar, kotlin.coroutines.e<? super MainPicBlurTool$trySetBlurImage$1> eVar) {
        super(2, eVar);
        this.$resource = drawable;
        this.$scale = f;
        this.$blurImageView = weakReference;
        this.$callback = lVar;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-644769145") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-644769145", new Object[]{this, obj, eVar}) : new MainPicBlurTool$trySetBlurImage$1(this.$resource, this.$scale, this.$blurImageView, this.$callback, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1653581631")) {
            return iSurgeon.surgeon$dispatch("1653581631", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Drawable drawable = this.$resource;
            float f = this.$scale;
            try {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * f);
                int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * f);
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap bitmapA = p1.b.a(drawable, intrinsicWidth, intrinsicHeight);
                objectRef.element = Bitmap.createBitmap(bitmapA.getWidth(), bitmapA.getHeight(), bitmapA.getConfig());
                RenderScript renderScriptCreate = RenderScript.create(com.aidc.immortal.a.a);
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapA);
                Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, (Bitmap) objectRef.element);
                ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, allocationCreateFromBitmap.getElement());
                scriptIntrinsicBlurCreate.setRadius(25.0f);
                scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
                allocationCreateFromBitmap2.copyTo((Bitmap) objectRef.element);
                renderScriptCreate.destroy();
                Result.constructor-impl(bitmapA);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            TLog.logi("Page_Detail", "Pdp_PageFlash_Blur", "endBlur");
            ax1.b bVar = q0.a;
            s1 s1Var = u.a;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(objectRef, this.$blurImageView, this.$callback, null);
            this.label = 1;
            if (kotlinx.coroutines.f.c(s1Var, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
        }
        return kotlin.l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-481584114") ? iSurgeon.surgeon$dispatch("-481584114", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
