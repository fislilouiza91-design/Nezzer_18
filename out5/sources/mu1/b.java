package mu1;

import android.text.TextUtils;
import android.util.Pair;
import com.taobao.orange.OConstant;
import com.taobao.tao.image.Logger;
import com.taobao.zcache.global.ZCacheGlobal;
import java.io.File;
import java.io.FileInputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static Pair<String, byte[]> a(File file) throws Exception {
        ByteBuffer byteBufferAllocate;
        try {
            byteBufferAllocate = ByteBuffer.allocate(204800);
        } catch (OutOfMemoryError unused) {
            byteBufferAllocate = ByteBuffer.allocate(ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI);
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                FileInputStream fileInputStream2 = new FileInputStream(file);
                int i = 0;
                while (true) {
                    try {
                        int i2 = fileInputStream2.getChannel().read(byteBufferAllocate);
                        if (i2 <= 0) {
                            break;
                        }
                        messageDigest.update(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), i2);
                        byteBufferAllocate.clear();
                        i++;
                    } catch (NoSuchAlgorithmException e) {
                        throw e;
                    } catch (Exception e2) {
                        throw e2;
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                }
                Pair<String, byte[]> pair = new Pair<>(b(messageDigest.digest()), i == 1 ? byteBufferAllocate.array() : null);
                try {
                    fileInputStream2.close();
                } catch (Exception unused3) {
                }
                return pair;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (NoSuchAlgorithmException e3) {
            throw e3;
        } catch (Exception e4) {
            throw e4;
        }
    }

    public static String b(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', Logger.LEVEL_D, Logger.LEVEL_E, 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b >>> 4) & 15];
            i += 2;
            cArr2[i2] = cArr[b & 15];
        }
        return new String(cArr2);
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return URLEncoder.encode(str, OConstant.UTF_8);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }
}
