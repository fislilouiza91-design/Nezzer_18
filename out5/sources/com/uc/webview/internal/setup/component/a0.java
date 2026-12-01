package com.uc.webview.internal.setup.component;

import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0 extends t {
    /* JADX WARN: Illegal instructions before constructor call */
    public a0(o oVar, int i) {
        String strConcat;
        Locale.getDefault();
        String str = com.uc.webview.internal.setup.v.a[oVar.d + 1];
        String str2 = oVar.a;
        String str3 = oVar.b;
        String binaryString = Long.toBinaryString(oVar.c);
        String str4 = oVar.d == 0 ? "" : ", 6.15.5.1.260707202153";
        StringBuilder sbC = ag0.i.c("Core：", str, "(", str2, ".");
        com.lazada.msg.ui.component.translationpanel.i.b(sbC, str3, "_", binaryString, str4);
        sbC.append(")");
        String string = sbC.toString();
        if (oVar.e == 4) {
            strConcat = string.concat("，动态切核模式，不执行升级");
        } else {
            Locale.getDefault();
            int i2 = oVar.e;
            strConcat = string.concat("，mode: " + com.uc.webview.internal.setup.k1.a(i2) + ", strategy: " + g2.b(i) + ", nu: " + oVar.g);
        }
        super(strConcat, Integer.toString(oVar.d));
        this.a[1] = Long.toString(oVar.g ? 1L : 0L);
        this.a[2] = Long.toString(g2.a(i));
        this.a[3] = Long.toString(p.a ? 1L : 0L);
        this.a[4] = Long.toString(k.a < 0 ? 1L : 0L);
        this.a[5] = Long.toString(1L);
    }
}
