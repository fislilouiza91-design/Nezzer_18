package fm1;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.iap.ac.android.common.log.ACLog;
import com.iap.ac.android.common.utils.MiscUtils;
import com.ta.utdid2.device.UTDevice;
import gm1.b;
import gm1.c;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    /* JADX WARN: Multi-variable type inference failed */
    public static String a(Context context) {
        String string;
        String str;
        String strMd5;
        byte b = 0;
        b = 0;
        String str2 = c.a;
        if (TextUtils.isEmpty(gm1.a.b)) {
            String str3 = b.a;
            String strB = null;
            try {
                string = context.getSharedPreferences("acInstanceInfo", 0).getString("iapInstanceId", "");
                ACLog.d(str3, "Get instance id from sharedPreferences: " + string);
            } catch (Throwable th) {
                ACLog.d(str3, "Get instance id from sharedPreferences error!", th);
                string = null;
            }
            gm1.a.b = string;
            if (TextUtils.isEmpty(string)) {
                try {
                    if (hm1.b.a("com.ta.utdid2.device.UTDevice")) {
                        strB = UTDevice.getUtdid(context);
                    } else if (hm1.b.a("com.ut.device.UTDevice")) {
                        strB = com.ut.device.UTDevice.getUtdid(context);
                    }
                } catch (Throwable th2) {
                    ACLog.e(gm1.a.a, "Try to get utdid failed!", th2);
                }
                if (TextUtils.isEmpty(strB)) {
                    strB = gm1.a.b(context);
                    if (TextUtils.isEmpty(strB)) {
                        UUID uuidRandomUUID = UUID.randomUUID();
                        UUID uuidRandomUUID2 = UUID.randomUUID();
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[32]);
                        byteBufferWrap.putLong(uuidRandomUUID.getMostSignificantBits());
                        byteBufferWrap.putLong(uuidRandomUUID.getLeastSignificantBits());
                        byteBufferWrap.putLong(uuidRandomUUID2.getMostSignificantBits());
                        byteBufferWrap.putLong(uuidRandomUUID2.getLeastSignificantBits());
                        byte[] bArrArray = byteBufferWrap.array();
                        try {
                            strMd5 = gm1.a.a(bArrArray);
                        } catch (Throwable th3) {
                            ACLog.e(gm1.a.a, "Generate instance id from seed error!", th3);
                            strMd5 = MiscUtils.md5(bArrArray);
                        }
                        strB = strMd5;
                    }
                }
                gm1.a.b = strB;
                try {
                    context.getSharedPreferences("acInstanceInfo", 0).edit().putString("iapInstanceId", strB).apply();
                } catch (Throwable th4) {
                    ACLog.w(b.a, "Save instance id to sharedPreferences error!", th4);
                }
                str = gm1.a.b;
            } else {
                str = gm1.a.b;
            }
        } else {
            str = gm1.a.b;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(c.b)) {
            String packageName = context.getPackageName();
            String str4 = "trace_id";
            if (!TextUtils.isEmpty(packageName)) {
                String[] strArrSplit = packageName.split("\\.");
                if (strArrSplit.length > 0) {
                    str4 = strArrSplit[strArrSplit.length - 1];
                }
            }
            c.b = str4;
        }
        int iRandom = (int) (Math.random() * 1000.0d);
        String str5 = c.b;
        String str6 = c.a;
        ACLog.d(str6, "Start to generate trace id internal");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(42);
        byte[] bytes = str.getBytes();
        if (bytes.length >= 23) {
            byteBufferAllocate.put(bytes, 0, 23);
        } else {
            byteBufferAllocate.put(bytes);
            byteBufferAllocate.put(new byte[23 - bytes.length]);
        }
        byteBufferAllocate.put(ByteBuffer.allocate(8).putLong(jCurrentTimeMillis).array(), 2, 6);
        byte[] bytes2 = str5.getBytes();
        if (bytes2.length >= 8) {
            byteBufferAllocate.put(bytes2, 0, 8);
        } else {
            byteBufferAllocate.put(bytes2);
            byteBufferAllocate.put(new byte[8 - bytes2.length]);
        }
        byteBufferAllocate.putInt(iRandom);
        byte[] bArrArray2 = byteBufferAllocate.array();
        if (bArrArray2 != null && bArrArray2.length != 0) {
            int i = 0 + 41;
            short s = 0;
            for (int i2 = 0; i2 < i; i2++) {
                s = hm1.a.a[(s ^ bArrArray2[i2] ? 1 : 0) & 255 ? 1 : 0];
            }
            b = (byte) s;
        }
        bArrArray2[41] = b;
        ACLog.d(str6, "Try to generate trace id internal: " + Arrays.toString(bArrArray2));
        return Base64.encodeToString(bArrArray2, 2);
    }
}
