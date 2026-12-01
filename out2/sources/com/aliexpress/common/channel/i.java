package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static String d;
    public final l a = new l();
    public final q b = new q();
    public final x c;

    public i() {
        x xVar = new x();
        xVar.a = null;
        this.c = xVar;
    }

    @Override // com.aliexpress.common.channel.b
    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1556586599")) {
            iSurgeon.surgeon$dispatch("1556586599", new Object[]{this, str});
            return;
        }
        d.e("ChannelStrategy", android.taobao.windvane.embed.a.c("onChannelChanged subChannel: ", str), new Object[0]);
        if (str == null || str.trim().isEmpty()) {
            return;
        }
        synchronized (this) {
            this.c.a(str);
            d = null;
            d.e("ChannelStrategy", "set memory cached sChannel is null, need to refresh the channel", new Object[0]);
            b();
        }
    }

    public final String b() {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1453256896")) {
            return (String) iSurgeon.surgeon$dispatch("1453256896", new Object[]{this});
        }
        String strA = d;
        if (strA == null) {
            synchronized (this) {
                try {
                    strA = d;
                    if (strA == null) {
                        strA = w.b().a();
                        d.e("ChannelStrategy", "PreInstalled channel: " + strA, new Object[0]);
                        if (strA == null || strA.trim().isEmpty()) {
                            strA = this.b.b();
                            d.e("ChannelStrategy", "MultiChannelApk channel: " + strA, new Object[0]);
                        }
                        if (strA == null || strA.trim().isEmpty()) {
                            strA = this.a.b();
                            d.e("ChannelStrategy", "DefaultChannel channel: " + strA, new Object[0]);
                        }
                        if ("play".equals(strA) && (strB = this.c.b()) != null && !strB.trim().isEmpty()) {
                            strA = strA + "_" + strB;
                            d.e("ChannelStrategy", "ReferrerSubChannel channel: " + strA, new Object[0]);
                        }
                        d = strA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d.e("ChannelStrategy", android.taobao.windvane.embed.a.c("final channel: ", strA), new Object[0]);
        return strA;
    }
}
