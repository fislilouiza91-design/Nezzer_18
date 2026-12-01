package com.uc.webview.stats;

import com.taobao.tao.messagekit.core.Contants.Constant;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k1 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str = (String) map.get("ru");
        if (str == null) {
            str = "";
        }
        String str2 = (String) map.get("fu");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get("vr");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) map.get("qk");
        if (str4 == null) {
            str4 = "";
        }
        String str5 = (String) map.get("it");
        if (str5 == null) {
            str5 = "";
        }
        String str6 = (String) map.get("pt");
        if (str6 == null) {
            str6 = "";
        }
        String str7 = (String) map.get("dr");
        if (str7 == null) {
            str7 = "";
        }
        String str8 = (String) map.get("fc");
        if (str8 == null) {
            str8 = "";
        }
        String str9 = (String) map.get("fm");
        if (str9 == null) {
            str9 = "";
        }
        String str10 = (String) map.get("re");
        if (str10 == null) {
            str10 = "";
        }
        String str11 = (String) map.get("uf");
        if (str11 == null) {
            str11 = "";
        }
        String str12 = (String) map.get("zf");
        if (str12 == null) {
            str12 = "";
        }
        String str13 = (String) map.get("nd");
        if (str13 == null) {
            str13 = "";
        }
        String str14 = (String) map.get("upcd");
        String str15 = str14 == null ? "" : str14;
        String str16 = (String) map.get("upcs");
        String str17 = str16 == null ? "" : str16;
        String str18 = (String) map.get("pcdlt");
        String str19 = str18 == null ? "" : str18;
        String str20 = str;
        long jA = h2.a(map, "rcis", 0L);
        long jA2 = h2.a(map, "rcic", 0L);
        String str21 = (String) map.get("il");
        return new j1(str20, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str15, str17, str19, jA, jA2, str21 != null ? str21 : "", h2.a(map, "as", 0L), h2.a(map, "is", 0L), h2.a(map, "ise", 0L), h2.a(map, "cr", 0L), h2.a(map, "cre", 0L), h2.a(map, "us", 0L), h2.a(map, "uh", 0L), h2.a(map, "ue", 0L), h2.a(map, "ux", 0L), h2.a(map, "es", 0L), h2.a(map, "ee", 0L), h2.a(map, "ex", 0L), h2.a(map, "ci", 0L), h2.a(map, "ld", 0L), h2.a(map, "lde", 0L), h2.a(map, "ln", 0L), h2.a(map, "lne", 0L), h2.a(map, "ins", 0L), h2.a(map, "inse", 0L), h2.a(map, "ic", 0L), h2.a(map, "cf", 0L), h2.a(map, "cfe", 0L), h2.a(map, "ce", 0L), h2.a(map, "cee", 0L), h2.a(map, "crs", 0L), h2.a(map, "crse", 0L), h2.a(map, "chc", 0L), h2.a(map, "chce", 0L), h2.a(map, "cfr", 0L), h2.a(map, "cfre", 0L), h2.a(map, "vry", 0L), h2.a(map, "vrye", 0L), h2.a(map, "nl", 0L), h2.a(map, "nle", 0L), h2.a(map, "scc", 0L), h2.a(map, "scce", 0L), h2.a(map, "seci", 0L), h2.a(map, "secie", 0L), h2.a(map, "sci", 0L), h2.a(map, "scie", 0L), h2.a(map, "wves", 0L), h2.a(map, "wvese", 0L), h2.a(map, "wvi", 0L), h2.a(map, "wvie", 0L), h2.a(map, "ctx", 0L), h2.a(map, "ctxe", 0L), h2.a(map, "cmp", 0L), h2.a(map, "cmpe", 0L), h2.a(map, "pcmp", 0L), h2.a(map, "pcmpe", 0L), h2.a(map, "lld", 0L), h2.a(map, "llde", 0L), h2.a(map, "plc", 0L), h2.a(map, "plce", 0L), h2.a(map, "plcc", 0L), h2.a(map, "plcce", 0L), h2.a(map, "wpi", 0L), h2.a(map, "wpie", 0L), h2.a(map, "awll", 0L), h2.a(map, "awlle", 0L), h2.a(map, "aps", 0L), h2.a(map, "apse", 0L), h2.a(map, "thu", 0L), h2.a(map, "thue", 0L), h2.a(map, "cmdl", 0L), h2.a(map, "cmdle", 0L), h2.a(map, "nard", 0L), h2.a(map, "narde", 0L), h2.a(map, "wwp", 0L), h2.a(map, "wwpe", 0L), h2.a(map, "psce", 0L), h2.a(map, "pscee", 0L), h2.a(map, "ew", 0L), h2.a(map, "ewe", 0L), h2.a(map, "ww", 0L), h2.a(map, "wwe", 0L), h2.a(map, "aw", 0L), h2.a(map, "awe", 0L), h2.a(map, Constant.Monitor.C_ACCS_CNT, 0L), h2.a(map, "ace", 0L), h2.a(map, "fut", 0L), h2.a(map, "fute", 0L), h2.a(map, "scld", 0L), h2.a(map, "sclde", 0L), h2.a(map, "scl", 0L), h2.a(map, "scle", 0L), h2.a(map, "cbs", 0L), h2.a(map, "cbse", 0L), h2.a(map, "cst", 0L), h2.a(map, "pct", 0L), h2.a(map, "pcte", 0L), h2.a(map, "ct", 0L), h2.a(map, "cte", 0L), h2.a(map, "act", 0L), h2.a(map, "acte", 0L), h2.a(map, "pmlr", 0L), h2.a(map, "pmlre", 0L), h2.a(map, "cpf", 0L), h2.a(map, "cpfe", 0L), h2.a(map, "sui", 0L), h2.a(map, "suie", 0L), h2.a(map, "pr", 0L), h2.a(map, "pre", 0L), h2.a(map, "pi", 0L), h2.a(map, "pie", 0L), h2.a(map, "ps", 0L), h2.a(map, "px", 0L));
    }
}
