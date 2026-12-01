package com.taobao.android.trade.expr;

import java.util.StringTokenizer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Expression {
    private static final String DELIMITER = " ${.[]}";

    public static Object getValue(Object obj, String str) {
        Object value = null;
        if (obj != null && str != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, DELIMITER, true);
            boolean z12 = false;
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                if (strNextToken.length() == 1) {
                    char cCharAt = strNextToken.charAt(0);
                    if ('$' != cCharAt) {
                        if (' ' != cCharAt && '[' != cCharAt && ']' != cCharAt && '{' != cCharAt && '.' != cCharAt) {
                            if ('}' == cCharAt) {
                                break;
                            }
                        }
                    } else {
                        z12 = true;
                        value = obj;
                    }
                }
                if (z12) {
                    value = ValueResolverFactory.getValue(value, strNextToken);
                }
            }
        }
        return value;
    }
}
