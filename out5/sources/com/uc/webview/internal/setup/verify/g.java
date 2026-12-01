package com.uc.webview.internal.setup.verify;

import android.content.pm.Signature;
import android.os.SystemClock;
import com.uc.webview.base.Log;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g {
    public final File a;
    public final boolean b;
    public final Signature[] c;
    public final PublicKey[] d;

    public g(String str) {
        RandomAccessFile randomAccessFile;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SystemClock.currentThreadTimeMillis();
        File file = new File(str);
        this.a = file;
        if (file.exists()) {
            Signature[] signatureArr = null;
            try {
                if (a(str)) {
                    try {
                        randomAccessFile = new RandomAccessFile(str, "r");
                        try {
                            X509Certificate[][] x509CertificateArrA = c.a(randomAccessFile);
                            randomAccessFile.close();
                            Signature[] signatureArr2 = new Signature[x509CertificateArrA.length];
                            for (int i = 0; i < x509CertificateArrA.length; i++) {
                                signatureArr2[i] = new Signature(x509CertificateArrA[i][0].getEncoded());
                            }
                            signatureArr = signatureArr2;
                        } catch (Throwable th) {
                            th = th;
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFile = null;
                    }
                } else {
                    Log.e("Verifier.dexIF", "no v2");
                }
            } catch (Throwable th3) {
                Log.e("Verifier.dexIF", "exception", th3);
            }
            this.c = signatureArr;
            this.d = i.a(signatureArr);
        }
        PublicKey[] publicKeyArr = this.d;
        boolean z = publicKeyArr == null || publicKeyArr.length <= 0;
        this.b = !z;
        StringBuilder sb = new StringBuilder();
        sb.append(!z ? "ok" : "failed");
        sb.append(", cost=");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        Log.d("Verifier.dexIF", sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0098 A[Catch: all -> 0x00da, TryCatch #6 {all -> 0x00da, blocks: (B:37:0x0092, B:39:0x0098, B:41:0x009e, B:43:0x00aa, B:45:0x00b2, B:48:0x00bb, B:49:0x00c5, B:51:0x00cc, B:53:0x00d1, B:56:0x00dd, B:57:0x00e4, B:58:0x00e5, B:60:0x00f1, B:68:0x010f, B:69:0x0116, B:70:0x0117, B:71:0x011e), top: B:84:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x009e A[Catch: all -> 0x00da, TryCatch #6 {all -> 0x00da, blocks: (B:37:0x0092, B:39:0x0098, B:41:0x009e, B:43:0x00aa, B:45:0x00b2, B:48:0x00bb, B:49:0x00c5, B:51:0x00cc, B:53:0x00d1, B:56:0x00dd, B:57:0x00e4, B:58:0x00e5, B:60:0x00f1, B:68:0x010f, B:69:0x0116, B:70:0x0117, B:71:0x011e), top: B:84:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa A[Catch: all -> 0x00da, TryCatch #6 {all -> 0x00da, blocks: (B:37:0x0092, B:39:0x0098, B:41:0x009e, B:43:0x00aa, B:45:0x00b2, B:48:0x00bb, B:49:0x00c5, B:51:0x00cc, B:53:0x00d1, B:56:0x00dd, B:57:0x00e4, B:58:0x00e5, B:60:0x00f1, B:68:0x010f, B:69:0x0116, B:70:0x0117, B:71:0x011e), top: B:84:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00cc A[Catch: all -> 0x00da, TryCatch #6 {all -> 0x00da, blocks: (B:37:0x0092, B:39:0x0098, B:41:0x009e, B:43:0x00aa, B:45:0x00b2, B:48:0x00bb, B:49:0x00c5, B:51:0x00cc, B:53:0x00d1, B:56:0x00dd, B:57:0x00e4, B:58:0x00e5, B:60:0x00f1, B:68:0x010f, B:69:0x0116, B:70:0x0117, B:71:0x011e), top: B:84:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d1 A[Catch: all -> 0x00da, LOOP:1: B:49:0x00c5->B:53:0x00d1, LOOP_END, TryCatch #6 {all -> 0x00da, blocks: (B:37:0x0092, B:39:0x0098, B:41:0x009e, B:43:0x00aa, B:45:0x00b2, B:48:0x00bb, B:49:0x00c5, B:51:0x00cc, B:53:0x00d1, B:56:0x00dd, B:57:0x00e4, B:58:0x00e5, B:60:0x00f1, B:68:0x010f, B:69:0x0116, B:70:0x0117, B:71:0x011e), top: B:84:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00dd A[SYNTHETIC] */
    public static boolean a(String str) throws Throwable {
        Throwable th;
        ZipInputStream zipInputStream;
        int i;
        ZipEntry nextEntry;
        int i2;
        String name;
        byte[] bArr;
        StringBuilder sb;
        int i3;
        int i4;
        int iIndexOf;
        int iIndexOf2;
        File file = new File(str);
        if (file.exists()) {
            try {
                try {
                    new ZipFile(file).close();
                } catch (Exception unused) {
                }
                RandomAccessFile randomAccessFile = null;
                try {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
                    try {
                        long length = randomAccessFile2.length();
                        if (length <= 2147483647L) {
                            try {
                                MappedByteBuffer map = randomAccessFile2.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, length);
                                map.order(ByteOrder.LITTLE_ENDIAN);
                                int iC = (int) c.c(map, c.b(map));
                                c.a(c.a(map, c.a(map, iC), iC));
                                randomAccessFile2.close();
                                return true;
                            } catch (IOException e) {
                                if (!(e.getCause() instanceof OutOfMemoryError)) {
                                    throw new IOException("Failed to memory-map APK", e);
                                }
                            }
                        }
                        randomAccessFile2.close();
                        while (true) {
                            try {
                                nextEntry = zipInputStream.getNextEntry();
                                if (nextEntry != null) {
                                    com.uc.webview.base.io.h.a(zipInputStream);
                                    return false;
                                }
                                i2 = i + 1;
                                if (i <= 1024) {
                                    throw new IOException("Too many files in zip");
                                }
                                name = nextEntry.getName();
                                if (!name.contains("../")) {
                                    throw new IOException("unsecurity zipfile!");
                                }
                                if (name.contains("META-INF") && name.endsWith(".SF")) {
                                    bArr = new byte[16384];
                                    sb = new StringBuilder();
                                    i3 = 0;
                                    while (true) {
                                        i4 = zipInputStream.read(bArr, 0, 16384);
                                        if (i4 != -1) {
                                            String string = sb.toString();
                                            iIndexOf = string.indexOf("X-Android-APK-Signed");
                                            if (iIndexOf >= 0 || (iIndexOf2 = (string.indexOf(Integer.toString(2), iIndexOf + 20) - iIndexOf) - 20) < 0 || iIndexOf2 >= 5) {
                                                com.uc.webview.base.io.h.a(zipInputStream);
                                                return false;
                                            }
                                            com.uc.webview.base.io.h.a(zipInputStream);
                                            return true;
                                        }
                                        i3 += i4;
                                        if (i3 <= 4194304) {
                                            throw new IOException("Zip contents is too big.");
                                        }
                                        sb.append(new String(bArr, 0, i4));
                                    }
                                }
                                i = i2;
                            } catch (Throwable th2) {
                                com.uc.webview.base.io.h.a(zipInputStream);
                                throw th2;
                            }
                        }
                    } catch (a unused2) {
                        randomAccessFile = randomAccessFile2;
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
                        i = 0;
                        while (true) {
                            nextEntry = zipInputStream.getNextEntry();
                            if (nextEntry != null) {
                                com.uc.webview.base.io.h.a(zipInputStream);
                                return false;
                            }
                            i2 = i + 1;
                            if (i <= 1024) {
                                throw new IOException("Too many files in zip");
                            }
                            name = nextEntry.getName();
                            if (!name.contains("../")) {
                                throw new IOException("unsecurity zipfile!");
                            }
                            if (name.contains("META-INF")) {
                                bArr = new byte[16384];
                                sb = new StringBuilder();
                                i3 = 0;
                                while (true) {
                                    i4 = zipInputStream.read(bArr, 0, 16384);
                                    if (i4 != -1) {
                                        String string2 = sb.toString();
                                        iIndexOf = string2.indexOf("X-Android-APK-Signed");
                                        if (iIndexOf >= 0) {
                                        }
                                        com.uc.webview.base.io.h.a(zipInputStream);
                                        return false;
                                    }
                                    i3 += i4;
                                    if (i3 <= 4194304) {
                                        throw new IOException("Zip contents is too big.");
                                    }
                                    sb.append(new String(bArr, 0, i4));
                                }
                            }
                            i = i2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        randomAccessFile = randomAccessFile2;
                        if (randomAccessFile == null) {
                            throw th;
                        }
                        randomAccessFile.close();
                        throw th;
                    }
                } catch (a unused3) {
                } catch (Throwable th4) {
                    th = th4;
                }
                zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
                i = 0;
            } catch (Exception unused4) {
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("file[");
        sb.append(this.a.getAbsolutePath());
        sb.append("], isValid:");
        sb.append(this.b);
        sb.append(", exists:");
        sb.append(this.a.exists());
        sb.append(", signatures:");
        Signature[] signatureArr = this.c;
        sb.append(signatureArr != null ? signatureArr.length : -1);
        sb.append(", publicKeys:");
        PublicKey[] publicKeyArr = this.d;
        sb.append(publicKeyArr != null ? publicKeyArr.length : -1);
        return sb.toString();
    }
}
