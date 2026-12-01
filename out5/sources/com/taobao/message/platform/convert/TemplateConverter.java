package com.taobao.message.platform.convert;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TemplateConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String CLOSE_TAG = "}";
    private static final String OPEN_TAG = "${";

    public static String evaluate(String str, String str2) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "576792651")) {
            return (String) iSurgeon.surgeon$dispatch("576792651", new Object[]{str, str2});
        }
        if (str == null || str.isEmpty()) {
            return str2;
        }
        if (str2 == null || str2.isEmpty()) {
            return str;
        }
        try {
            JSONObject object = JSON.parseObject(str2);
            if (object == null || "".equals(str)) {
                return str;
            }
            char[] charArray = str.toCharArray();
            int iIndexOf = str.indexOf(OPEN_TAG, 0);
            if (iIndexOf == -1) {
                return str;
            }
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = null;
            int length = 0;
            while (iIndexOf > -1) {
                if (iIndexOf <= 0 || charArray[iIndexOf - 1] != '\\') {
                    if (sb2 == null) {
                        sb2 = new StringBuilder();
                    } else {
                        sb2.setLength(i);
                    }
                    sb.append(charArray, length, iIndexOf - length);
                    int i2 = iIndexOf + 2;
                    int iIndexOf2 = str.indexOf(CLOSE_TAG, i2);
                    while (iIndexOf2 > -1) {
                        if (iIndexOf2 <= i2 || charArray[iIndexOf2 - 1] != '\\') {
                            sb2.append(charArray, i2, iIndexOf2 - i2);
                            break;
                        }
                        sb2.append(charArray, i2, (iIndexOf2 - i2) - 1);
                        sb2.append(CLOSE_TAG);
                        i2 = iIndexOf2 + 1;
                        iIndexOf2 = str.indexOf(CLOSE_TAG, i2);
                    }
                    if (iIndexOf2 == -1) {
                        sb.append(charArray, iIndexOf, charArray.length - iIndexOf);
                        length = charArray.length;
                    } else {
                        Object obj = object.get(sb2.toString());
                        String strReplace = obj == null ? "" : obj.toString().replace("\\", "\\\\");
                        sb.append(strReplace == null ? "" : strReplace.toString().replaceAll("\"", "\\\\\""));
                        length = iIndexOf2 + 1;
                    }
                } else {
                    sb.append(charArray, length, (iIndexOf - length) - 1);
                    sb.append(OPEN_TAG);
                    length = iIndexOf + 2;
                }
                iIndexOf = str.indexOf(OPEN_TAG, length);
                i = 0;
            }
            if (length < charArray.length) {
                sb.append(charArray, length, charArray.length - length);
            }
            return sb.toString();
        } catch (Exception unused) {
            return str;
        }
    }
}
