package com.aliexpress.android.aeaicart.ui.dialog;

import android.app.Activity;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.usecase.ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @Nullable
    public final ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 b;

    @Nullable
    public final ke.f c;

    @Nullable
    public final String d;

    public static final class a implements ou.f.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ou.f a;
        public final /* synthetic */ q b;

        public a(ou.f fVar, q qVar) {
            this.a = fVar;
            this.b = qVar;
        }

        @Override // ou.f.b
        public final void a(int i, @NotNull ou.f.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1351918089")) {
                iSurgeon.surgeon$dispatch("-1351918089", new Object[]{this, Integer.valueOf(i), aVar});
                return;
            }
            if (i == 0) {
                this.a.c();
                return;
            }
            q qVar = this.b;
            ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 = qVar.b;
            if (productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 != null) {
                productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1.invoke("MOVE_TO_WISH", (Object) null, qVar.a);
            }
            wu.d.j(wu.d.a, qVar.c, "Click_move_to_wish", null, null, 28);
        }
    }

    public q(@NotNull Context context, @Nullable ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1, @Nullable ke.f fVar, @Nullable String str) {
        kotlin.jvm.internal.i.f(context, "ctx");
        this.a = context;
        this.b = productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1;
        this.c = fVar;
        this.d = str;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "54637582")) {
            iSurgeon.surgeon$dispatch("54637582", new Object[]{this});
            return;
        }
        try {
            Context context = this.a;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                ou.f fVarK = ou.f.k(new ou.c(activity).o(this.d), null);
                fVarK.i(false).l(kotlin.collections.r.g(new ou.f.a[]{new ou.f.a(activity.getString(2131888177), null, 6), new ou.f.a(activity.getString(2131888187), null, 6)}), new a(fVarK, this)).p();
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
