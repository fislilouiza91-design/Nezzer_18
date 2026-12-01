package com.uc.webview.export.devtools;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b {
    public static String a(Object obj) {
        if (obj == null) {
            return "\"\"";
        }
        String strC = obj instanceof String ? (String) obj : com.alibaba.fastjson.serializer.a.c(obj, "");
        StringBuilder sb2 = new StringBuilder("\"");
        StringBuilder sb3 = new StringBuilder(strC.length() * 2);
        for (int i12 = 0; i12 < strC.length(); i12++) {
            char cCharAt = strC.charAt(i12);
            String str = (String) a.f49294a.get(cCharAt);
            if (str != null) {
                sb3.append(str);
            } else {
                sb3.append(cCharAt);
            }
        }
        sb2.append(sb3.toString());
        sb2.append("\"");
        return sb2.toString();
    }
}
