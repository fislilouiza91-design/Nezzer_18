package com.alibaba.global.payment.sdk.util;

import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static byte[] a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2085012313")) {
            return (byte[]) iSurgeon.surgeon$dispatch("-2085012313", new Object[]{str, 2});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Base64.decode(str, 2);
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public static String b(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "878363959")) {
            return (String) iSurgeon.surgeon$dispatch("878363959", new Object[]{bArr, 2});
        }
        try {
            return Base64.encodeToString(bArr, 2);
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }
}
