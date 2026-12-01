package com.aliexpress.module.navigation.service;

import android.net.Uri;
import android.taobao.windvane.embed.a;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class UrlPreProcessUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String preProcessUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850314282")) {
            return (String) iSurgeon.surgeon$dispatch("-1850314282", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String host = Uri.parse(str).getHost();
        if ((host != null && host.contains("promotion.aliexpress.ru")) || host == null || !host.contains("aliexpress.ru")) {
            return str;
        }
        l.a("nav", a.c("--- switch url src = ", str), new Object[0]);
        String strReplaceFirst = str.replaceFirst("aliexpress.ru", "aliexpress.com");
        l.a("nav", a.c("--- switch url target = ", strReplaceFirst), new Object[0]);
        return strReplaceFirst;
    }
}
