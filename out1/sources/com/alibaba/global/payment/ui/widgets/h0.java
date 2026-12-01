package com.alibaba.global.payment.ui.widgets;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.adapter.base.AbstractVH;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h0 implements com.aliexpress.anc.core.container.exposure.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final WeakReference<RecyclerView> f12347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f12348b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Handler f12349c = new Handler(Looper.getMainLooper(), new a(new WeakReference(this)));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final g0 f12350d = new View.OnLayoutChangeListener() { // from class: com.alibaba.global.payment.ui.widgets.g0
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            h0.g(this.f12342a, view, i10, i11, i12, i13, i14, i15, i16, i17);
        }
    };

    @SourceDebugExtension({"SMAP\nFakeExposureHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FakeExposureHelper.kt\ncom/alibaba/global/payment/ui/widgets/FakeExposureHelper$ExposureCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
    public static final class a implements Handler.Callback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final WeakReference<h0> f12351a;

        public a(@NotNull WeakReference<h0> weakReference) {
            this.f12351a = weakReference;
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(@NotNull Message message) {
            kotlin.l lVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "133719135")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("133719135", new Object[]{this, message})).booleanValue();
            }
            kotlin.jvm.internal.i.f(message, "msg");
            if (message.what != 0) {
                return false;
            }
            try {
                h0 h0Var = this.f12351a.get();
                if (h0Var != null) {
                    h0.h(h0Var);
                    lVar = kotlin.l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
            return true;
        }
    }

    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RecyclerView f12353b;

        public b(RecyclerView recyclerView) {
            this.f12353b = recyclerView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-156560615")) {
                iSurgeon.surgeon$dispatch("-156560615", new Object[]{this});
            } else {
                h0.this.c();
                this.f12353b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [com.alibaba.global.payment.ui.widgets.g0] */
    public h0(@NotNull FakeANCContainerView fakeANCContainerView) {
        this.f12347a = new WeakReference<>(fakeANCContainerView);
    }

    public static void g(h0 h0Var, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331613017")) {
            iSurgeon.surgeon$dispatch("331613017", new Object[]{h0Var, view, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17)});
        } else {
            kotlin.jvm.internal.i.f(h0Var, "this$0");
            h0Var.c();
        }
    }

    public static final void h(h0 h0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "614824070")) {
            iSurgeon.surgeon$dispatch("614824070", new Object[]{h0Var});
            return;
        }
        for (AbstractANCViewHolder abstractANCViewHolder : h0Var.f12348b.keySet()) {
            AbstractVH.exposure$default(abstractANCViewHolder, true, h0Var.a(abstractANCViewHolder), abstractANCViewHolder.isExposureAlways(), false, 8, (Object) null);
        }
    }

    @NotNull
    public final Rect a(@NotNull AbstractANCViewHolder abstractANCViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-140547546")) {
            return (Rect) iSurgeon.surgeon$dispatch("-140547546", new Object[]{this, abstractANCViewHolder});
        }
        Rect visibleRect = abstractANCViewHolder.getVisibleRect();
        if (!abstractANCViewHolder.itemView.getLocalVisibleRect(visibleRect)) {
            visibleRect.setEmpty();
        }
        return visibleRect;
    }

    public final void b(@NotNull AbstractANCViewHolder abstractANCViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-233469166")) {
            iSurgeon.surgeon$dispatch("-233469166", new Object[]{this, abstractANCViewHolder});
        } else {
            abstractANCViewHolder.itemView.removeOnLayoutChangeListener(this.f12350d);
            this.f12348b.remove(abstractANCViewHolder);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1850406452")) {
            iSurgeon.surgeon$dispatch("1850406452", new Object[]{this});
            return;
        }
        Handler handler = this.f12349c;
        if (handler.hasMessages(0)) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        handler.sendMessageDelayed(messageObtain, 200L);
    }

    public final void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691596472")) {
            iSurgeon.surgeon$dispatch("-691596472", new Object[]{this});
        } else {
            this.f12349c.removeCallbacksAndMessages(null);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414882054")) {
            iSurgeon.surgeon$dispatch("-414882054", new Object[]{this});
        } else {
            this.f12348b.clear();
        }
    }

    public final void e(@Nullable com.aliexpress.anc.core.container.vm.o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-307432024")) {
            iSurgeon.surgeon$dispatch("-307432024", new Object[]{this, oVar});
            return;
        }
        RecyclerView recyclerView = this.f12347a.get();
        if (recyclerView == null) {
            return;
        }
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new b(recyclerView));
    }

    public final void f(@NotNull AbstractANCViewHolder abstractANCViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1045444881")) {
            iSurgeon.surgeon$dispatch("-1045444881", new Object[]{this, abstractANCViewHolder});
        } else {
            abstractANCViewHolder.itemView.addOnLayoutChangeListener(this.f12350d);
            this.f12348b.put(abstractANCViewHolder, abstractANCViewHolder.getVisibleRect());
        }
    }
}
