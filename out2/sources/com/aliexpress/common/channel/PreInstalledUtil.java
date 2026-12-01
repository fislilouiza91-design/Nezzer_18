package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PreInstalledUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public enum GetChannelType {
        NORMAL,
        FRAUD_DETECTOR
    }

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "898432682") ? (String) iSurgeon.surgeon$dispatch("898432682", new Object[0]) : b(GetChannelType.NORMAL);
    }

    public static String b(GetChannelType getChannelType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1336181574")) {
            return (String) iSurgeon.surgeon$dispatch("1336181574", new Object[]{getChannelType});
        }
        d.e("PreInstalledUtil", "getPreInstalledChannel type: " + getChannelType, new Object[0]);
        Iterator<s> it = u.b().iterator();
        String strC = null;
        while (it.hasNext()) {
            strC = it.next().c();
            if (strC != null && !strC.trim().isEmpty()) {
                d.e("PreInstalledUtil", "preinstalled channel: ".concat(strC), new Object[0]);
                break;
            }
        }
        d.e("PreInstalledUtil", android.taobao.windvane.embed.a.c("getPreInstalledChannel channel: ", strC), new Object[0]);
        return strC;
    }
}
