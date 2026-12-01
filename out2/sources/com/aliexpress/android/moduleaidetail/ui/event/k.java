package com.aliexpress.android.moduleaidetail.ui.event;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.e0;
import androidx.lifecycle.x;
import com.alibaba.global.payment.ui.viewholder2.g1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBatchBHandlers$4;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailFragment$initBatchBHandlers$4 a;

    @NotNull
    public final Handler b = new Handler(Looper.getMainLooper());

    @Nullable
    public j c;
    public boolean d;

    @Nullable
    public ri.a e;

    public k(@NotNull AIProductDetailFragment$initBatchBHandlers$4 aIProductDetailFragment$initBatchBHandlers$4) {
        this.a = aIProductDetailFragment$initBatchBHandlers$4;
    }

    public static void a(k kVar, Boolean bool) {
        Activity activity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-276984032")) {
            iSurgeon.surgeon$dispatch("-276984032", new Object[]{kVar, bool});
            return;
        }
        kotlin.jvm.internal.i.f(kVar, "this$0");
        if (!kotlin.jvm.internal.i.a(bool, Boolean.TRUE)) {
            kVar.d();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1739119853")) {
            iSurgeon2.surgeon$dispatch("1739119853", new Object[]{kVar});
            return;
        }
        if (kVar.d || (activity = (Activity) kVar.a.invoke()) == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        kVar.d = true;
        if (kVar.e == null) {
            kVar.e = new ri.a(activity, (String) null);
        }
        ri.a aVar = kVar.e;
        if (aVar != null) {
            aVar.show();
        }
        j jVar = kVar.c;
        Handler handler = kVar.b;
        if (jVar != null) {
            handler.removeCallbacks(jVar);
        }
        j jVar2 = new j(kVar, 0);
        kVar.c = jVar2;
        handler.postDelayed(jVar2, 12000L);
    }

    public static void b(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "812539777")) {
            iSurgeon.surgeon$dispatch("812539777", new Object[]{kVar});
        } else {
            kotlin.jvm.internal.i.f(kVar, "this$0");
            kVar.d();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-573022178")) {
            iSurgeon.surgeon$dispatch("-573022178", new Object[]{this});
            return;
        }
        d();
        j jVar = this.c;
        if (jVar != null) {
            this.b.removeCallbacks(jVar);
        }
        this.c = null;
        this.e = null;
    }

    public final void d() {
        ri.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "264374886")) {
            iSurgeon.surgeon$dispatch("264374886", new Object[]{this});
            return;
        }
        if (this.d) {
            this.d = false;
            j jVar = this.c;
            if (jVar != null) {
                this.b.removeCallbacks(jVar);
            }
            this.c = null;
            try {
                ri.a aVar2 = this.e;
                if (aVar2 != null && aVar2.isShowing() && (aVar = this.e) != null) {
                    aVar.dismiss();
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public final void e(@NotNull x xVar, @NotNull e0<Boolean> e0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1398940145")) {
            iSurgeon.surgeon$dispatch("-1398940145", new Object[]{this, xVar, e0Var});
        } else {
            kotlin.jvm.internal.i.f(e0Var, "showLoadingDialog");
            e0Var.f(xVar, new g1(this, 1));
        }
    }
}
