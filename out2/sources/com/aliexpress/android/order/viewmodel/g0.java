package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.android.order.types.OrderResponseAction;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final r a;

    @NotNull
    public final p b;

    public g0(r rVar) {
        p pVar = new p(0);
        this.a = rVar;
        this.b = pVar;
    }

    public final boolean a(@NotNull OrderResponseAction orderResponseAction, boolean z) {
        boolean zB = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "585508305")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("585508305", new Object[]{this, orderResponseAction, Boolean.valueOf(z)})).booleanValue();
        }
        OrderBottomActionButtonModel.DialogData dialogData = orderResponseAction.getDialogData();
        OrderResponseAction.OmOrderToast omOrderToast = orderResponseAction.getOmOrderToast();
        String message = orderResponseAction.getMessage();
        String schema = orderResponseAction.getSchema();
        if (z) {
            return b(dialogData);
        }
        r rVar = this.a;
        if (dialogData != null) {
            zB = b(dialogData);
        } else if (omOrderToast != null) {
            rVar.e(new q.h(omOrderToast, null, 2));
        } else if (message != null && message.length() != 0) {
            rVar.e(new q.h(null, message, 1));
        }
        if (schema != null && schema.length() != 0) {
            rVar.e(new q.d(schema, null, null, 6));
        }
        return zB;
    }

    public final boolean b(OrderBottomActionButtonModel.DialogData dialogData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055952574")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1055952574", new Object[]{this, dialogData})).booleanValue();
        }
        if (dialogData == null || !this.b.a(dialogData)) {
            return false;
        }
        this.a.e(new q.f(dialogData));
        return true;
    }
}
