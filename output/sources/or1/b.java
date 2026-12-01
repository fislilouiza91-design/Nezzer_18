package or1;

import android.text.TextUtils;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f64998a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final String a(byte[] bArr) {
        char[] cArr = new char[32];
        int i12 = 0;
        for (int i13 = 0; i13 < 16; i13++) {
            byte b12 = bArr[i13];
            int i14 = i12 + 1;
            char[] cArr2 = f64998a;
            cArr[i12] = cArr2[(b12 >>> 4) & 15];
            i12 += 2;
            cArr[i14] = cArr2[b12 & 15];
        }
        return new String(cArr);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[SYNTHETIC] */
    public static boolean b(String str, String str2) throws Throwable {
        FileChannel fileChannel;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String lowerCase = str.toLowerCase();
        if (str2 != null) {
            FileInputStream fileInputStream = null;
            channel = null;
            FileChannel channel = null;
            fileInputStream = null;
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                FileInputStream fileInputStream2 = new FileInputStream(str2);
                try {
                    channel = fileInputStream2.getChannel();
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(102400);
                    while (true) {
                        int i12 = channel.read(byteBufferAllocate);
                        if (i12 == -1) {
                            break;
                        }
                        messageDigest.update(byteBufferAllocate.array(), 0, i12);
                        byteBufferAllocate.position(0);
                        Thread.sleep(1L);
                    }
                    boolean zEquals = a(messageDigest.digest()).equals(lowerCase);
                    try {
                        fileInputStream2.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                    try {
                        channel.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                    return zEquals;
                } catch (Exception e14) {
                    e = e14;
                    fileChannel = channel;
                    fileInputStream = fileInputStream2;
                    try {
                        e.printStackTrace();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e15) {
                                e15.printStackTrace();
                            }
                        }
                        if (fileChannel != null) {
                            try {
                                fileChannel.close();
                            } catch (IOException e16) {
                                e16.printStackTrace();
                            }
                        }
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e17) {
                                e17.printStackTrace();
                            }
                        }
                        if (fileChannel != null) {
                            throw th;
                        }
                        try {
                            fileChannel.close();
                            throw th;
                        } catch (IOException e18) {
                            e18.printStackTrace();
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileChannel = channel;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (fileChannel != null) {
                        throw th;
                    }
                    fileChannel.close();
                    throw th;
                }
            } catch (Exception e19) {
                e = e19;
                fileChannel = null;
            } catch (Throwable th4) {
                th = th4;
                fileChannel = null;
            }
        }
        return false;
    }
}
