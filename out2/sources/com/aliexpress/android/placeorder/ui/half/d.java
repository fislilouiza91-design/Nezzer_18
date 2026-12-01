package com.aliexpress.android.placeorder.ui.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements d90.e.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ DialogData a;
    public final /* synthetic */ PlaceOrderHalfScreenActivity b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ d90.e d;

    public d(DialogData dialogData, PlaceOrderHalfScreenActivity placeOrderHalfScreenActivity, boolean z, d90.e eVar) {
        this.a = dialogData;
        this.b = placeOrderHalfScreenActivity;
        this.c = z;
        this.d = eVar;
    }

    @Override // d90.e.b
    public final void a(int i, @NotNull d90.e.a aVar) {
        DialogData.ActionBtn actionBtn;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1010556414")) {
            iSurgeon.surgeon$dispatch("1010556414", new Object[]{this, Integer.valueOf(i), aVar});
            return;
        }
        DialogData dialogData = this.a;
        List<DialogData.ActionBtn> actionBtns = dialogData.getActionBtns();
        if (actionBtns == null || (actionBtn = (DialogData.ActionBtn) y.J(i, actionBtns)) == null) {
            return;
        }
        PlaceOrderHalfScreenActivity placeOrderHalfScreenActivity = this.b;
        PlaceOrderHalfScreenActivity.access$trackDialogButtonClick(placeOrderHalfScreenActivity, actionBtn);
        d90.e eVar = this.d;
        PlaceOrderHalfScreenActivity.access$handleDialogAction(placeOrderHalfScreenActivity, actionBtn, dialogData, this.c ? eVar.e() : InitSecurityBridge.BLANK_STRING, eVar);
    }
}
