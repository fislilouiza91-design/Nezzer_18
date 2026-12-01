package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h1 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ g1 c;

    public h1(g1 g1Var, int i, String str) {
        this.c = g1Var;
        this.a = i;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097761044")) {
            iSurgeon.surgeon$dispatch("2097761044", new Object[]{this});
            return;
        }
        g1 g1Var = this.c;
        if (g1Var.a.isAdded()) {
            HashMap map = new HashMap();
            map.put("errCode", String.valueOf(this.a));
            String str = this.b;
            map.put("errMsg", str);
            com.aliexpress.sky.user.util.c0.e(g1Var.a.getPage(), "AEMember_register_phone_verifyphone_clk_failed", map);
            g1Var.a.Z2(str);
        }
    }
}
