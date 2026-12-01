package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static String b;
    public v a;

    /* JADX WARN: Code duplicated, block: B:27:0x0105 A[Catch: all -> 0x0092, ChannelNotValidException -> 0x0115, TRY_LEAVE, TryCatch #1 {ChannelNotValidException -> 0x0115, blocks: (B:24:0x00ea, B:26:0x00f4, B:27:0x0105), top: B:39:0x00ea, outer: #0 }] */
    public final String a() {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "851811881")) {
            return (String) iSurgeon.surgeon$dispatch("851811881", new Object[]{this});
        }
        if (b == null) {
            synchronized (this) {
                try {
                    if (b == null) {
                        boolean zA = h.c(c.b().a()).a();
                        d.e("PreInstalledChannelStrategy", "already read third party's preinstalled flag: " + zA, new Object[0]);
                        if (zA) {
                            String strD = h.b().d("csp_channel_preinstalled_channel", InitSecurityBridge.BLANK_STRING);
                            d.e("PreInstalledChannelStrategy", "already read third party's preinstalled flag, read cached preinstalled channel: " + strD, new Object[0]);
                            d.e("PreInstalledChannelStrategy", "already read preinstalled flag, just start fraud detector", new Object[0]);
                            this.a.a();
                            strA = strD;
                        } else {
                            h.c(c.b().a()).e();
                            strA = PreInstalledUtil.a();
                            d.e("PreInstalledChannelStrategy", "first read third party's preinstalled flag, channel: " + strA, new Object[0]);
                            if (strA == null || strA.trim().isEmpty()) {
                                h.b().f("csp_channel_preinstalled_channel", InitSecurityBridge.BLANK_STRING);
                            } else {
                                h.b().f("csp_channel_preinstalled_channel", strA);
                            }
                        }
                        d.e("PreInstalledChannelStrategy", "third party's channel: " + strA, new Object[0]);
                        if (strA != null) {
                            try {
                                if (strA.trim().isEmpty()) {
                                    b = InitSecurityBridge.BLANK_STRING;
                                    d.e("PreInstalledChannelStrategy", "channel may be null, set empty string instead", new Object[0]);
                                } else {
                                    u.a(strA);
                                    b = strA;
                                    d.e("PreInstalledChannelStrategy", "valid channel", new Object[0]);
                                }
                            } catch (ChannelNotValidException unused) {
                                b = InitSecurityBridge.BLANK_STRING;
                                d.g("PreInstalledChannelStrategy", "channel not valid, may be malicious user fraud", new Object[0]);
                                HashMap map = new HashMap();
                                map.put("channel", strA);
                                j.b("PreInstalled_Malicious_User_Fraud", map);
                            }
                        } else {
                            b = InitSecurityBridge.BLANK_STRING;
                            d.e("PreInstalledChannelStrategy", "channel may be null, set empty string instead", new Object[0]);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d.e("PreInstalledChannelStrategy", "final returned channel: " + b, new Object[0]);
        return b;
    }
}
