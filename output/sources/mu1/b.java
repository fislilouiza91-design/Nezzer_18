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
                int i12 = 0;
                while (true) {
                    try {
                        int i13 = fileInputStream2.getChannel().read(byteBufferAllocate);
                        if (i13 <= 0) {
                            break;
                        }
                        messageDigest.update(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), i13);
                        byteBufferAllocate.clear();
                        i12++;
                    } catch (NoSuchAlgorithmException e12) {
                        throw e12;
                    } catch (Exception e13) {
                        throw e13;
                    } catch (Throwable th2) {
                        th = th2;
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
                Pair<String, byte[]> pair = new Pair<>(b(messageDigest.digest()), i12 == 1 ? byteBufferAllocate.array() : null);
                try {
                    fileInputStream2.close();
                } catch (Exception unused3) {
                }
                return pair;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (NoSuchAlgorithmException e14) {
            throw e14;
        } catch (Exception e15) {
            throw e15;
        }
    }

    public static String b(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', Logger.LEVEL_D, Logger.LEVEL_E, 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        int i12 = 0;
        for (byte b12 : bArr) {
            int i13 = i12 + 1;
            cArr2[i12] = cArr[(b12 >>> 4) & 15];
            i12 += 2;
            cArr2[i13] = cArr[b12 & 15];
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
