package com.uc.webview.export.devtools;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b {
    public static String a(Object obj) {
        if (obj == null) {
            return "\"\"";
        }
        String strC = obj instanceof String ? (String) obj : com.alibaba.fastjson.serializer.a.c(obj, "");
        StringBuilder sb = new StringBuilder("\"");
        StringBuilder sb2 = new StringBuilder(strC.length() * 2);
        for (int i = 0; i < strC.length(); i++) {
            char cCharAt = strC.charAt(i);
            String str = (String) a.a.get(cCharAt);
            if (str != null) {
                sb2.append(str);
            } else {
                sb2.append(cCharAt);
            }
        }
        sb.append(sb2.toString());
        sb.append("\"");
        return sb.toString();
    }
}
