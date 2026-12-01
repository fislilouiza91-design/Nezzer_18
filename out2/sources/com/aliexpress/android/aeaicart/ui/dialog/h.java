package com.aliexpress.android.aeaicart.ui.dialog;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.base.TransactionCommonDialog;
import com.aliexpress.android.aeaicart.usecase.ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @Nullable
    public final ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 b;

    @Nullable
    public final ke.f c;

    @Nullable
    public final String d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final String g;
    public final boolean h;

    @Nullable
    public final String i;

    public h(@NotNull Context context, @Nullable ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1, @Nullable ke.f fVar, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, boolean z, @Nullable String str5) {
        kotlin.jvm.internal.i.f(context, "ctx");
        this.a = context;
        this.b = productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1;
        this.c = fVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = z;
        this.i = str5;
    }

    public static void a(h hVar, TransactionCommonDialog transactionCommonDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "461816530")) {
            iSurgeon.surgeon$dispatch("461816530", new Object[]{hVar, transactionCommonDialog, view});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "this$0");
        ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 = hVar.b;
        if (productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 != null) {
            productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1.invoke("showRemoveDialog", (Object) null, hVar.a);
        }
        transactionCommonDialog.a();
    }

    public static void b(h hVar, Activity activity, TransactionCommonDialog transactionCommonDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-773587553")) {
            iSurgeon.surgeon$dispatch("-773587553", new Object[]{hVar, activity, transactionCommonDialog, view});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "this$0");
        if (j61.a.b().k()) {
            HashMap map = new HashMap();
            map.put("sku_id", hVar.i);
            wu.d.j(wu.d.a, hVar.c, "Click_move_wish", map, null, 24);
            ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 = hVar.b;
            if (productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 != null) {
                productAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1.invoke("showMoveToWishDialog", (Object) null, hVar.a);
            }
        } else {
            bg0.a.b(activity, (bg0.c) null);
        }
        transactionCommonDialog.a();
    }

    public static void c(h hVar, TransactionCommonDialog transactionCommonDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1733412336")) {
            iSurgeon.surgeon$dispatch("-1733412336", new Object[]{hVar, transactionCommonDialog, view});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "this$0");
        HashMap map = new HashMap();
        map.put("sku_id", hVar.i);
        map.put("expired_type", InitSecurityBridge.BLANK_STRING);
        map.put("is_expired", "0");
        wu.d.j(wu.d.a, hVar.c, "Click_find_similiar", map, null, 24);
        Nav.d(view.getContext()).z(hVar.g);
        transactionCommonDialog.a();
    }

    public final void d() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1941646867")) {
            iSurgeon.surgeon$dispatch("1941646867", new Object[]{this});
            return;
        }
        Context context = this.a;
        final Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        View viewInflate = LayoutInflater.from(activity).inflate(2131559490, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(2131367271);
        TextView textView2 = (TextView) viewInflate.findViewById(2131367602);
        View viewFindViewById = viewInflate.findViewById(2131368330);
        View viewFindViewById2 = viewInflate.findViewById(2131366424);
        TextView textView3 = (TextView) viewInflate.findViewById(2131367384);
        textView.setText(this.d);
        textView2.setText(this.e);
        String str2 = this.f;
        if (str2 == null || kotlin.text.w.E(str2) || (str = this.g) == null || kotlin.text.w.E(str) || this.h) {
            viewFindViewById.setVisibility(8);
            viewFindViewById2.setVisibility(8);
        } else {
            textView3.setText(str2);
            viewFindViewById.setVisibility(0);
            viewFindViewById2.setVisibility(0);
        }
        final TransactionCommonDialog transactionCommonDialog = new TransactionCommonDialog(activity, viewInflate);
        viewInflate.findViewById(2131368329).setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.dialog.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.a(this.a, transactionCommonDialog, view);
            }
        });
        viewInflate.findViewById(2131368331).setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.dialog.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.b(this.a, activity, transactionCommonDialog, view);
            }
        });
        viewInflate.findViewById(2131368330).setOnClickListener(new g(this, transactionCommonDialog, 0));
        transactionCommonDialog.c();
        transactionCommonDialog.d();
    }
}
