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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f53773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f53774b;

    static {
        String str = hm1.b.f55124a;
        f53773a = "TraceId#".concat("InstanceId");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String a(byte[] bArr) {
        String str = f53773a;
        ACLog.d(str, "Start to generate instance id internal");
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iRandom = (int) (Math.random() * 1000.0d);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(32);
        byteBufferAllocate.putInt(iCurrentTimeMillis);
        byteBufferAllocate.putInt(iRandom);
        byte b12 = 0;
        b12 = 0;
        if (bArr.length >= 23) {
            byteBufferAllocate.put(bArr, 0, 23);
        } else {
            byteBufferAllocate.put(bArr);
            byteBufferAllocate.put(new byte[23 - bArr.length]);
        }
        byte[] bArrArray = byteBufferAllocate.array();
        if (bArrArray != null && bArrArray.length != 0) {
            int i12 = 0 + 31;
            short s12 = 0;
            for (int i13 = 0; i13 < i12; i13++) {
                s12 = hm1.a.f55123a[(s12 ^ bArrArray[i13] ? 1 : 0) & 255 ? 1 : 0];
            }
            b12 = (byte) s12;
        }
        bArrArray[31] = b12;
        ACLog.d(str, "Try to generate instance id internal: " + Arrays.toString(bArrArray));
        return Base64.encodeToString(bArrArray, 2);
    }

    public static String b(Context context) {
        String apdidToken;
        String str = f53773a;
        byte[] bytes = null;
        try {
            apdidToken = hm1.b.a("com.alipay.alipaysecuritysdk.apdid.face.APSecuritySdk") ? APSecuritySdk.getInstance(context).getApdidToken() : null;
        } catch (Throwable th2) {
            ACLog.e(str, "Try to get security sdk token failed!", th2);
        }
        if (TextUtils.isEmpty(apdidToken)) {
            ACLog.e(str, "Security sdk token is empty!");
            return null;
        }
        try {
            bytes = Base64.decode(apdidToken, 2);
        } catch (Throwable th3) {
            ACLog.e(str, "Decode security sdk token failed!", th3);
        }
        if (bytes == null || bytes.length == 0) {
            bytes = apdidToken.getBytes();
        }
        try {
            return a(bytes);
        } catch (Throwable th4) {
            ACLog.e(str, "Generate instance id from seed error!", th4);
            return MiscUtils.md5(bytes);
        }
    }
}
