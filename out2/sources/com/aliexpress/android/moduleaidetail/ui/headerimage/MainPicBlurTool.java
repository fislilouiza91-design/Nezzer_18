package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.graphics.drawable.Drawable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/MainPicBlurTool;", "Landroidx/lifecycle/w;", "<init>", "()V", "Lkotlin/l;", "onDestroy", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MainPicBlurTool implements androidx.lifecycle.w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public z1 a;

    public static void a(final MainPicBlurTool mainPicBlurTool, WeakReference weakReference, Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1336964014")) {
            iSurgeon.surgeon$dispatch("1336964014", new Object[]{mainPicBlurTool, weakReference, drawable, Float.valueOf(0.05f), null});
            return;
        }
        if (drawable == null) {
            return;
        }
        z1 z1Var = mainPicBlurTool.a;
        if (z1Var != null) {
            z1Var.f((CancellationException) null);
        }
        z1 z1VarA = kotlinx.coroutines.f.a(f0.a(q0.b), (kotlinx.coroutines.z) null, (CoroutineStart) null, new MainPicBlurTool$trySetBlurImage$1(drawable, 0.05f, weakReference, null, null), 3);
        z1VarA.y(new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.MainPicBlurTool$trySetBlurImage$2$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable Throwable th) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1394899582")) {
                    iSurgeon2.surgeon$dispatch("1394899582", new Object[]{this, th});
                } else {
                    this.this$0.a = null;
                }
            }
        });
        mainPicBlurTool.a = z1VarA;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-276634340")) {
            iSurgeon.surgeon$dispatch("-276634340", new Object[]{this});
            return;
        }
        z1 z1Var = this.a;
        if (z1Var != null) {
            z1Var.f((CancellationException) null);
        }
        this.a = null;
    }
}
