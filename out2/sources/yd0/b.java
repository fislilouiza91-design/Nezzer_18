package yd0;

import ag0.j;
import android.os.Bundle;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ e a;

    public b(e eVar) {
        this.a = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-530457006")) {
            iSurgeon.surgeon$dispatch("-530457006", new Object[]{this, view});
            return;
        }
        e eVar = this.a;
        eVar.dismiss();
        if (eVar.k == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("INTENT_EXTRA_SHOPCART_WITH_CLOSE_ICON", true);
            Nav.d(eVar.a).C(bundle).z("https://m.aliexpress.com/shopcart/detail.htm");
            eVar.a.overridePendingTransition(2130771984, 2130771981);
            return;
        }
        try {
            String strC = j.c(eVar.a, "http://m.aliexpress.com/activities/dailyTask.htm", j61.a.b().c().accessToken);
            Bundle bundle2 = new Bundle();
            bundle2.putString(DialogData.ActionBtn.ACTION_URL, strC);
            Nav.d(eVar.a).C(bundle2).z("https://m.aliexpress.com/app/web_view.htm");
        } catch (Exception e) {
            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
    }
}
