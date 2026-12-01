package com.uc.webview.stats;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e1 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str;
        String str2;
        String str3 = (String) map.get("ht");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) map.get("ph");
        if (str4 == null) {
            str4 = "";
        }
        String str5 = (String) map.get("t0");
        if (str5 == null) {
            str5 = "";
        }
        String str6 = (String) map.get("t1");
        if (str6 == null) {
            str6 = "";
        }
        String str7 = (String) map.get("t2");
        if (str7 == null) {
            str7 = "";
        }
        String str8 = (String) map.get("t3");
        if (str8 == null) {
            str8 = "";
        }
        String str9 = (String) map.get("fcp");
        if (str9 == null) {
            str9 = "";
        }
        String str10 = (String) map.get("fmp");
        if (str10 == null) {
            str10 = "";
        }
        String str11 = (String) map.get("mct");
        if (str11 == null) {
            str11 = "";
        }
        String str12 = (String) map.get("t2in");
        if (str12 == null) {
            str12 = "";
        }
        String str13 = (String) map.get("t2fs");
        if (str13 == null) {
            str13 = "";
        }
        String str14 = (String) map.get("pt");
        if (str14 == null) {
            str2 = str12;
            str = "";
        } else {
            String str15 = str12;
            str = str14;
            str2 = str15;
        }
        new d1(str3, str4, str5, str6, str7, str8, str9, str10, str11, str2, str13, str);
        return r1;
    }
}
