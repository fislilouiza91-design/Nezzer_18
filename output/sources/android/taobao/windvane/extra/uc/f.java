package android.taobao.windvane.extra.uc;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.huawei.hms.framework.common.ContainerUtils;
import com.taobao.analysis.v3.Constants;
import com.taobao.orange.OConstant;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f907a = {63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 63, 63, 63, 63, 63, 63, 63, 10, 11, 12, Draft_75.CR, 14, 15, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 10, 11, 12, Draft_75.CR, 14, 15, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63};

    public static String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545286873")) {
            return (String) iSurgeon.surgeon$dispatch("545286873", new Object[]{str});
        }
        String strDecode = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            strDecode = URLDecoder.decode(str, OConstant.UTF_8);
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
                    stringBuffer.append(Constants.Symbol.COLON + port);
                }
                String path = url.getPath();
                String query = url.getQuery();
                if (!TextUtils.isEmpty(path)) {
                    boolean z12 = path.length() > 1 && path.lastIndexOf(MMYYInputEditText.Separator) == path.length() - 1;
                    String[] strArrSplit = path.split(MMYYInputEditText.Separator);
                    if (strArrSplit != null) {
                        stringBuffer.append(MMYYInputEditText.Separator);
                        int length = strArrSplit.length;
                        for (int i12 = 0; i12 < length; i12++) {
                            if (!TextUtils.isEmpty(strArrSplit[i12])) {
                                stringBuffer.append(URLEncoder.encode(a(strArrSplit[i12]), OConstant.UTF_8));
                                if (i12 < length - 1) {
                                    stringBuffer.append(MMYYInputEditText.Separator);
                                }
                            }
                        }
                    }
                    if (z12) {
                        stringBuffer.append(MMYYInputEditText.Separator);
                    }
                }
                if (!TextUtils.isEmpty(query)) {
                    stringBuffer.append(WVUtils.URL_DATA_CHAR);
                    String[] strArrSplit2 = query.split(ContainerUtils.FIELD_DELIMITER);
                    if (strArrSplit2 != null) {
                        int length2 = strArrSplit2.length;
                        for (int i13 = 0; i13 < length2; i13++) {
                            int iIndexOf = strArrSplit2[i13].indexOf(61);
                            if (-1 != iIndexOf) {
                                stringBuffer.append(strArrSplit2[i13].substring(0, iIndexOf) + "=" + URLEncoder.encode(a(strArrSplit2[i13].substring(iIndexOf + 1)), OConstant.UTF_8));
                                if (i13 < length2 - 1) {
                                    stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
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
        int i12;
        byte b12;
        int i13 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "206185964")) {
            return (String) iSurgeon.surgeon$dispatch("206185964", new Object[]{str});
        }
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        while (i13 < length) {
            char cCharAt = str.charAt(i13);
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
                int i14 = i13 + 1;
                char cCharAt2 = str.charAt(i14);
                byte[] bArr = f907a;
                if ('u' != cCharAt2) {
                    i12 = bArr[str.charAt(i14)] << 4;
                    i13 += 2;
                    b12 = bArr[str.charAt(i13)];
                } else {
                    i12 = ((((bArr[str.charAt(i13 + 2)] << 4) | bArr[str.charAt(i13 + 3)]) << 4) | bArr[str.charAt(i13 + 4)]) << 4;
                    i13 += 5;
                    b12 = bArr[str.charAt(i13)];
                }
                stringBuffer.append((char) (i12 | b12));
            }
            i13++;
        }
        return stringBuffer.toString();
    }
}
