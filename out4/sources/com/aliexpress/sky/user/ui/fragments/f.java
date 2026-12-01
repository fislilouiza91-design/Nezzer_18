package com.aliexpress.sky.user.ui.fragments;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ SkySnsEmailExistLoginFragmentV2.a.C0005a c;

    public f(int i, SkySnsEmailExistLoginFragmentV2.a.C0005a c0005a, String str) {
        this.c = c0005a;
        this.a = i;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1293793655")) {
            iSurgeon.surgeon$dispatch("1293793655", new Object[]{this});
            return;
        }
        SkySnsEmailExistLoginFragmentV2.a.C0005a c0005a = this.c;
        SkySnsEmailExistLoginFragmentV2.a aVar = SkySnsEmailExistLoginFragmentV2.a.this;
        SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = SkySnsEmailExistLoginFragmentV2.this;
        r61.a aVar2 = skySnsEmailExistLoginFragmentV2.J;
        String str = skySnsEmailExistLoginFragmentV2.B;
        String str2 = skySnsEmailExistLoginFragmentV2.y;
        String str3 = aVar.a;
        String strC = com.alibaba.fastjson.serializer.b.c(this.a, "", new StringBuilder());
        SkySnsEmailExistLoginFragmentV2.a aVar3 = SkySnsEmailExistLoginFragmentV2.a.this;
        aVar2.b(str, str2, str3, strC, this.b, SkySnsEmailExistLoginFragmentV2.this.getPage());
        if (SkySnsEmailExistLoginFragmentV2.this.getContext() != null && SkySnsEmailExistLoginFragmentV2.this.isAlive()) {
            SkySnsEmailExistLoginFragmentV2.V2(SkySnsEmailExistLoginFragmentV2.this);
            String str4 = this.b;
            if (TextUtils.isEmpty(str4)) {
                SkySnsEmailExistLoginFragmentV2.this.F2(2131890993, 1);
            } else {
                SkySnsEmailExistLoginFragmentV2.this.l.setVisibility(0);
                SkySnsEmailExistLoginFragmentV2.this.l.setText(str4);
            }
        }
    }
}
