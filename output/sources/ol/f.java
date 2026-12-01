package ol;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<MessageDigest> f64870a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f64871b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b12 : bArr) {
            char[] cArr = f64871b;
            char c12 = cArr[(b12 & 240) >> 4];
            char c13 = cArr[b12 & 15];
            stringBuffer.append(c12);
            stringBuffer.append(c13);
        }
        return stringBuffer.toString();
    }

    public static MessageDigest b() throws NoSuchAlgorithmException {
        ThreadLocal<MessageDigest> threadLocal = f64870a;
        MessageDigest messageDigest = threadLocal.get();
        if (messageDigest != null) {
            return messageDigest;
        }
        MessageDigest messageDigest2 = MessageDigest.getInstance("MD5");
        threadLocal.set(messageDigest2);
        return messageDigest2;
    }

    public static String c(byte[] bArr) {
        try {
            b().update(bArr);
            return a(b().digest());
        } catch (NoSuchAlgorithmException e12) {
            g.b(e12);
            return null;
        }
    }
}
