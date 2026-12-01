package com.taobao.message.kit.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.URLDecoder;
import java.net.URLEncoder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class URLUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String decode(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "96562957")) {
            return (String) iSurgeon.surgeon$dispatch("96562957", new Object[]{str, str2});
        }
        try {
            return URLDecoder.decode(str, str2);
        } catch (Exception e12) {
            e12.printStackTrace();
            return "";
        }
    }

    public static String encode(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "673350453")) {
            return (String) iSurgeon.surgeon$dispatch("673350453", new Object[]{str, str2});
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (Exception e12) {
            e12.printStackTrace();
            return str;
        }
    }
}
