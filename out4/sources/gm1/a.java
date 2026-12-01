package gm1;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.alipaysecuritysdk.apdid.face.APSecuritySdk;
import com.iap.ac.android.common.log.ACLog;
import com.iap.ac.android.common.utils.MiscUtils;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static final String a;
    public static String b;

    static {
        String str = hm1.b.a;
        a = "TraceId#".concat("InstanceId");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String a(byte[] bArr) {
        String str = a;
        ACLog.d(str, "Start to generate instance id internal");
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iRandom = (int) (Math.random() * 1000.0d);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(32);
        byteBufferAllocate.putInt(iCurrentTimeMillis);
        byteBufferAllocate.putInt(iRandom);
        byte b2 = 0;
        b2 = 0;
        if (bArr.length >= 23) {
            byteBufferAllocate.put(bArr, 0, 23);
        } else {
            byteBufferAllocate.put(bArr);
            byteBufferAllocate.put(new byte[23 - bArr.length]);
        }
        byte[] bArrArray = byteBufferAllocate.array();
        if (bArrArray != null && bArrArray.length != 0) {
            int i = 0 + 31;
            short s = 0;
            for (int i2 = 0; i2 < i; i2++) {
                s = hm1.a.a[(s ^ bArrArray[i2] ? 1 : 0) & 255 ? 1 : 0];
            }
            b2 = (byte) s;
        }
        bArrArray[31] = b2;
        ACLog.d(str, "Try to generate instance id internal: " + Arrays.toString(bArrArray));
        return Base64.encodeToString(bArrArray, 2);
    }

    public static String b(Context context) {
        String apdidToken;
        String str = a;
        byte[] bytes = null;
        try {
            apdidToken = hm1.b.a("com.alipay.alipaysecuritysdk.apdid.face.APSecuritySdk") ? APSecuritySdk.getInstance(context).getApdidToken() : null;
        } catch (Throwable th) {
            ACLog.e(str, "Try to get security sdk token failed!", th);
        }
        if (TextUtils.isEmpty(apdidToken)) {
            ACLog.e(str, "Security sdk token is empty!");
            return null;
        }
        try {
            bytes = Base64.decode(apdidToken, 2);
        } catch (Throwable th2) {
            ACLog.e(str, "Decode security sdk token failed!", th2);
        }
        if (bytes == null || bytes.length == 0) {
            bytes = apdidToken.getBytes();
        }
        try {
            return a(bytes);
        } catch (Throwable th3) {
            ACLog.e(str, "Generate instance id from seed error!", th3);
            return MiscUtils.md5(bytes);
        }
    }
}
