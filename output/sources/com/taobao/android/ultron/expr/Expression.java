package com.taobao.android.ultron.expr;

import java.util.StringTokenizer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Expression {
    private static final String DELIMITER = " ${.[]}";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5 */
    public static Object getValue(Object obj, String str) {
        if (obj != null && str != 0) {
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
                        str = obj;
                    }
                }
                if (z12) {
                    str = ValueResolverFactory.getValue(str, strNextToken);
                }
            }
        }
        return str;
    }
}
