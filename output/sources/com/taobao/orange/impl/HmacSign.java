package com.taobao.orange.impl;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.orange.OConstant;
import com.taobao.orange.inner.ISign;
import com.taobao.orange.util.OLog;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class HmacSign implements ISign {
    private static final char[] DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final String HMAC_SHA1 = "HmacSHA1";
    private static final String TAG = "HmacSign";

    private char[] encodeHex(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i12 = 0;
        for (byte b12 : bArr) {
            int i13 = i12 + 1;
            char[] cArr2 = DIGITS;
            cArr[i12] = cArr2[(b12 & 240) >>> 4];
            i12 += 2;
            cArr[i13] = cArr2[b12 & 15];
        }
        return cArr;
    }

    private String hmacSha1(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                Mac mac = Mac.getInstance(HMAC_SHA1);
                mac.init(new SecretKeySpec(str2.getBytes(OConstant.UTF_8), HMAC_SHA1));
                char[] cArrEncodeHex = encodeHex(mac.doFinal(str.getBytes(OConstant.UTF_8)));
                if (cArrEncodeHex != null) {
                    return new String(cArrEncodeHex);
                }
                return null;
            } catch (Exception e12) {
                OLog.e(TAG, "hmacSha1", e12, new Object[0]);
            }
        }
        return null;
    }

    @Override // com.taobao.orange.inner.ISign
    public String sign(Context context, String str, String str2, String str3, String str4) {
        return hmacSha1(str3, str2);
    }
}
