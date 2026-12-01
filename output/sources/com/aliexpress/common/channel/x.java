package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x extends a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25288a;

    @Override // com.aliexpress.common.channel.b
    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-307120003")) {
            iSurgeon.surgeon$dispatch("-307120003", new Object[]{this, str});
            return;
        }
        if (str == null || str.trim().isEmpty()) {
            return;
        }
        d.e("ReferrerSubChannel", "onChannelChanged referrer subChannel: ".concat(str), new Object[0]);
        d.e("ReferrerSubChannel", "update memory cached referrer subChannel to ".concat(str), new Object[0]);
        d.e("ReferrerSubChannel", "update disk cached referrer subChannel to ".concat(str), new Object[0]);
        synchronized (this) {
            this.f25288a = str;
            ib0.a.c().A("channelKey", str);
        }
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "301606250")) {
            return (String) iSurgeon.surgeon$dispatch("301606250", new Object[]{this});
        }
        String strN = this.f25288a;
        if (strN == null || strN.trim().isEmpty()) {
            synchronized (this) {
                try {
                    strN = this.f25288a;
                    if (strN == null || strN.trim().isEmpty()) {
                        strN = ib0.a.c().n("channelKey", "");
                        this.f25288a = strN;
                        d.e("ReferrerSubChannel", "disk cached referrer subChannel: " + strN, new Object[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            d.e("ReferrerSubChannel", "memory cached referrer subChannel: ".concat(strN), new Object[0]);
        }
        d.e("ReferrerSubChannel", android.taobao.windvane.embed.a.c("final referrer subChannel: ", strN), new Object[0]);
        return strN;
    }
}
