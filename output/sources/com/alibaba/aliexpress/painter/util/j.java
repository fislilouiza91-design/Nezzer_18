package com.alibaba.aliexpress.painter.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.InetAddress;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static InetAddress a(String str, String str2) throws Exception {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1162051289")) {
            return (InetAddress) iSurgeon.surgeon$dispatch("1162051289", new Object[]{str, str2});
        }
        if (str2.startsWith("[") && str2.endsWith("]") && str2.indexOf(58) != -1) {
            str2 = anet.channel.session.h.b(1, 1, str2);
        }
        String[] strArrSplit = str2.split("\\.");
        if (strArrSplit == null || strArrSplit.length <= 0) {
            return null;
        }
        byte[] bArr = new byte[strArrSplit.length];
        int length = strArrSplit.length;
        int i13 = 0;
        while (i12 < length) {
            bArr[i13] = (byte) Integer.parseInt(strArrSplit[i12]);
            i12++;
            i13++;
        }
        return InetAddress.getByAddress(str, bArr);
    }
}
