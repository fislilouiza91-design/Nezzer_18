package com.ta.audid.device;

import com.ta.audid.utils.ByteUtils;
import com.ta.utdid2.android.utils.Base64;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AppUtdidDecoder {
    public static UtdidObj decode(String str) {
        UtdidObj utdidObj = new UtdidObj();
        if (str == null || str.length() != 24) {
            utdidObj.setValid(false);
            return utdidObj;
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            if (bArrDecode.length == 18) {
                byte[] bArr = new byte[4];
                System.arraycopy(bArrDecode, 0, bArr, 0, 4);
                byte b12 = bArrDecode[8];
                try {
                    utdidObj.setValid(true);
                    utdidObj.setTimestamp(ByteUtils.getLongByByte4(bArr));
                    utdidObj.setVersion(b12);
                } catch (Exception unused) {
                }
            }
            return utdidObj;
        } catch (Exception unused2) {
            utdidObj.setValid(false);
            return utdidObj;
        }
    }
}
