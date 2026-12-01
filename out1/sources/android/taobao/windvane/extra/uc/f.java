package android.taobao.windvane.extra.uc;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f384a = {63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 63, 63, 63, 63, 63, 63, 63, 10, 11, 12, 13, 14, 15, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 10, 11, 12, 13, 14, 15, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63};

    public static String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545286873")) {
            return (String) iSurgeon.surgeon$dispatch("545286873", new Object[]{str});
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String strDecode = CodeInputView.EMPTY_TEXT;
        if (zIsEmpty) {
            return CodeInputView.EMPTY_TEXT;
        }
        try {
            strDecode = URLDecoder.decode(str, "utf-8");
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(strDecode)) {
            try {
                strDecode = URLDecoder.decode(str, "gbk");
            } catch (Throwable unused2) {
            }
        }
        if (TextUtils.isEmpty(strDecode)) {
            try {
                strDecode = c(str);
            } catch (Throwable unused3) {
            }
        }
        return TextUtils.isEmpty(strDecode) ? str : strDecode;
    }

    public static String b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1314623176")) {
            return (String) iSurgeon.surgeon$dispatch("-1314623176", new Object[]{str});
        }
        try {
            URI.create(str);
            return str;
        } catch (Throwable unused) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-174105103")) {
                return (String) iSurgeon2.surgeon$dispatch("-174105103", new Object[]{str});
            }
            try {
                URL url = new URL(str);
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(url.getProtocol());
                stringBuffer.append("://");
                stringBuffer.append(url.getHost());
                int port = url.getPort();
                if (port != 80 && port != -1) {
                    stringBuffer.append(":" + port);
                }
                String path = url.getPath();
                String query = url.getQuery();
                if (!TextUtils.isEmpty(path)) {
                    boolean z10 = path.length() > 1 && path.lastIndexOf("/") == path.length() - 1;
                    String[] strArrSplit = path.split("/");
                    if (strArrSplit != null) {
                        stringBuffer.append("/");
                        int length = strArrSplit.length;
                        for (int i10 = 0; i10 < length; i10++) {
                            if (!TextUtils.isEmpty(strArrSplit[i10])) {
                                stringBuffer.append(URLEncoder.encode(a(strArrSplit[i10]), "utf-8"));
                                if (i10 < length - 1) {
                                    stringBuffer.append("/");
                                }
                            }
                        }
                    }
                    if (z10) {
                        stringBuffer.append("/");
                    }
                }
                if (!TextUtils.isEmpty(query)) {
                    stringBuffer.append(WVUtils.URL_DATA_CHAR);
                    String[] strArrSplit2 = query.split("&");
                    if (strArrSplit2 != null) {
                        int length2 = strArrSplit2.length;
                        for (int i11 = 0; i11 < length2; i11++) {
                            int iIndexOf = strArrSplit2[i11].indexOf(61);
                            if (-1 != iIndexOf) {
                                stringBuffer.append(strArrSplit2[i11].substring(0, iIndexOf) + "=" + URLEncoder.encode(a(strArrSplit2[i11].substring(iIndexOf + 1)), "utf-8"));
                                if (i11 < length2 - 1) {
                                    stringBuffer.append("&");
                                }
                            }
                        }
                    }
                }
                return stringBuffer.toString();
            } catch (Throwable unused2) {
                return str;
            }
        }
    }

    public static String c(String str) {
        int i10;
        byte b10;
        int i11 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "206185964")) {
            return (String) iSurgeon.surgeon$dispatch("206185964", new Object[]{str});
        }
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '+') {
                stringBuffer.append(' ');
            } else if ('A' <= cCharAt && cCharAt <= 'Z') {
                stringBuffer.append(cCharAt);
            } else if ('a' <= cCharAt && cCharAt <= 'z') {
                stringBuffer.append(cCharAt);
            } else if ('0' <= cCharAt && cCharAt <= '9') {
                stringBuffer.append(cCharAt);
            } else if (cCharAt == '-' || cCharAt == '_' || cCharAt == '.' || cCharAt == '!' || cCharAt == '~' || cCharAt == '*' || cCharAt == '/' || cCharAt == '(' || cCharAt == ')') {
                stringBuffer.append(cCharAt);
            } else if (cCharAt == '%') {
                int i12 = i11 + 1;
                char cCharAt2 = str.charAt(i12);
                byte[] bArr = f384a;
                if ('u' != cCharAt2) {
                    i10 = bArr[str.charAt(i12)] << 4;
                    i11 += 2;
                    b10 = bArr[str.charAt(i11)];
                } else {
                    i10 = ((((bArr[str.charAt(i11 + 2)] << 4) | bArr[str.charAt(i11 + 3)]) << 4) | bArr[str.charAt(i11 + 4)]) << 4;
                    i11 += 5;
                    b10 = bArr[str.charAt(i11)];
                }
                stringBuffer.append((char) (i10 | b10));
            }
            i11++;
        }
        return stringBuffer.toString();
    }
}
