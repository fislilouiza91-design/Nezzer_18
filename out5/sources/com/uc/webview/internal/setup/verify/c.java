package com.uc.webview.internal.setup.verify;

import android.util.Pair;
import androidx.core.app.q;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c {
    public static X509Certificate[][] a(RandomAccessFile randomAccessFile) throws a, IOException {
        long length = randomAccessFile.length();
        if (length > 2147483647L) {
            throw new IOException("File too large: " + randomAccessFile.length() + " bytes");
        }
        try {
            MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, length);
            map.load();
            return e(map);
        } catch (IOException e) {
            if (e.getCause() instanceof OutOfMemoryError) {
                throw new a(e);
            }
            throw new IOException("Failed to memory-map APK", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    public static int b(ByteBuffer byteBuffer) throws a {
        int i;
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
        int iCapacity = byteBuffer.capacity();
        if (iCapacity < 22) {
            System.out.println("File size smaller than EOCD min size");
        } else {
            int i2 = iCapacity - 22;
            int iMin = Math.min(i2, 65535);
            for (int i3 = 0; i3 < iMin; i3++) {
                i = i2 - i3;
                if (byteBuffer.getInt(i) == 101010256 && (byteBuffer.getShort(i + 20) & 65535) == i3) {
                    if (i != -1) {
                        return i;
                    }
                    throw new a("Not an APK file: ZIP End of Central Directory record not found");
                }
            }
        }
        i = -1;
        if (i != -1) {
            return i;
        }
        throw new a("Not an APK file: ZIP End of Central Directory record not found");
    }

    public static long c(ByteBuffer byteBuffer, int i) throws a {
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        if (byteOrderOrder != byteOrder) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
        int i2 = i - 20;
        if (i2 >= 0 && byteBuffer.getInt(i2) == 117853008) {
            throw new a("ZIP64 APK not supported");
        }
        ByteBuffer byteBufferA = a(byteBuffer, i, byteBuffer.capacity());
        if (byteBufferA.order() != byteOrder) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
        long j = ((long) byteBufferA.getInt(byteBufferA.position() + 16)) & 4294967295L;
        long j2 = i;
        if (j < j2) {
            if (byteBufferA.order() != byteOrder) {
                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
            }
            if ((((long) byteBufferA.getInt(byteBufferA.position() + 12)) & 4294967295L) + j == j2) {
                return j;
            }
            throw new a("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        throw new a("ZIP Central Directory offset out of range: " + j + ". ZIP End of Central Directory offset: " + i);
    }

    public static byte[] d(ByteBuffer byteBuffer) throws IOException {
        int i = byteBuffer.getInt();
        if (i < 0) {
            throw new IOException("Negative length");
        }
        if (i <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            return bArr;
        }
        StringBuilder sbA = q.a(i, "Underflow while reading length-prefixed value. Length: ", ", available: ");
        sbA.append(byteBuffer.remaining());
        throw new IOException(sbA.toString());
    }

    public static X509Certificate[][] e(ByteBuffer byteBuffer) throws a {
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        int iB = b(byteBufferSlice);
        int iC = (int) c(byteBufferSlice, iB);
        int iA = a(byteBufferSlice, iC);
        ByteBuffer byteBufferA = a(a(byteBufferSlice, iA, iC));
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferC = c(byteBufferA);
                int i = 0;
                while (byteBufferC.hasRemaining()) {
                    i++;
                    try {
                        arrayList.add(a(c(byteBufferC), map, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        throw new SecurityException(androidx.core.os.l.c(i, "Failed to parse/verify signer #", " block"), e);
                    }
                }
                if (i < 1) {
                    throw new SecurityException("No signers found");
                }
                if (map.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                if (map.isEmpty()) {
                    throw new SecurityException("No digests provided");
                }
                ByteBuffer byteBufferA2 = a(byteBufferSlice, 0, iA);
                ByteBuffer byteBufferA3 = a(byteBufferSlice, iC, iB);
                byte[] bArr = new byte[byteBufferSlice.capacity() - iB];
                byteBufferSlice.get(bArr);
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                byteBufferWrap.order(byteBufferSlice.order());
                long j = iA;
                if (byteBufferWrap.order() != ByteOrder.LITTLE_ENDIAN) {
                    throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
                }
                int iPosition = byteBufferWrap.position() + 16;
                if (j < 0 || j > 4294967295L) {
                    throw new IllegalArgumentException(androidx.credentials.e.b(j, "uint32 value of out range: "));
                }
                byteBufferWrap.putInt(byteBufferWrap.position() + iPosition, (int) j);
                int[] iArr = new int[map.size()];
                Iterator it = map.keySet().iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    iArr[i2] = ((Integer) it.next()).intValue();
                    i2++;
                }
                try {
                    HashMap mapA = a(iArr, new ByteBuffer[]{byteBufferA2, byteBufferA3, byteBufferWrap});
                    for (Map.Entry entry : map.entrySet()) {
                        Integer num = (Integer) entry.getKey();
                        int iIntValue = num.intValue();
                        if (!MessageDigest.isEqual((byte[]) entry.getValue(), (byte[]) mapA.get(num))) {
                            throw new SecurityException(a(iIntValue).concat(" digest of contents did not verify"));
                        }
                    }
                    return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                } catch (DigestException e2) {
                    throw new SecurityException("Failed to compute digest(s) of contents", e2);
                }
            } catch (IOException e3) {
                throw new SecurityException("Failed to read list of signers", e3);
            }
        } catch (CertificateException e4) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e4);
        }
    }

    public static X509Certificate[] a(ByteBuffer byteBuffer, HashMap map, CertificateFactory certificateFactory) throws IOException {
        String str;
        Pair pairCreate;
        ByteBuffer byteBufferC = c(byteBuffer);
        ByteBuffer byteBufferC2 = c(byteBuffer);
        byte[] bArrD = d(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrD2 = null;
        byte[] bArrD3 = null;
        int i = -1;
        int i2 = 0;
        while (byteBufferC2.hasRemaining()) {
            i2++;
            try {
                ByteBuffer byteBufferC3 = c(byteBufferC2);
                if (byteBufferC3.remaining() >= 8) {
                    int i3 = byteBufferC3.getInt();
                    arrayList.add(Integer.valueOf(i3));
                    if (i3 != 513 && i3 != 514 && i3 != 769 && i3 != 770) {
                        switch (i3) {
                            case 257:
                            case 258:
                            case 259:
                            case 260:
                                break;
                            default:
                                continue;
                        }
                    }
                    if (i == -1 || a(i3, i) > 0) {
                        bArrD3 = d(byteBufferC3);
                        i = i3;
                    }
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException e) {
                e = e;
                throw new SecurityException(androidx.appcompat.view.menu.c.a(i2, "Failed to parse signature record #"), e);
            } catch (BufferUnderflowException e2) {
                e = e2;
                throw new SecurityException(androidx.appcompat.view.menu.c.a(i2, "Failed to parse signature record #"), e);
            }
        }
        if (i == -1) {
            if (i2 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i == 513 || i == 514) {
            str = "EC";
        } else if (i != 769 && i != 770) {
            switch (i) {
                case 257:
                case 258:
                case 259:
                case 260:
                    str = "RSA";
                    break;
                default:
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i));
            }
        } else {
            str = "DSA";
        }
        if (i == 513) {
            pairCreate = Pair.create("SHA256withECDSA", null);
        } else if (i == 514) {
            pairCreate = Pair.create("SHA512withECDSA", null);
        } else if (i == 769) {
            pairCreate = Pair.create("SHA256withDSA", null);
        } else if (i != 770) {
            switch (i) {
                case 257:
                    pairCreate = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                    break;
                case 258:
                    pairCreate = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                    break;
                case 259:
                    pairCreate = Pair.create("SHA256withRSA", null);
                    break;
                case 260:
                    pairCreate = Pair.create("SHA512withRSA", null);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i));
            }
        } else {
            pairCreate = Pair.create("SHA512withDSA", null);
        }
        String str2 = (String) pairCreate.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrD));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferC);
            if (signature.verify(bArrD3)) {
                ByteBuffer byteBufferC4 = c(byteBufferC);
                ArrayList arrayList2 = new ArrayList();
                int i4 = 0;
                while (byteBufferC4.hasRemaining()) {
                    i4++;
                    try {
                        ByteBuffer byteBufferC5 = c(byteBufferC4);
                        if (byteBufferC5.remaining() >= 8) {
                            int i5 = byteBufferC5.getInt();
                            arrayList2.add(Integer.valueOf(i5));
                            if (i5 == i) {
                                bArrD2 = d(byteBufferC5);
                            }
                        } else {
                            throw new IOException("Record too short");
                        }
                    } catch (IOException e3) {
                        e = e3;
                        throw new IOException(androidx.appcompat.view.menu.c.a(i4, "Failed to parse digest record #"), e);
                    } catch (BufferUnderflowException e4) {
                        e = e4;
                        throw new IOException(androidx.appcompat.view.menu.c.a(i4, "Failed to parse digest record #"), e);
                    }
                }
                if (arrayList.equals(arrayList2)) {
                    int iB = b(i);
                    byte[] bArr = (byte[]) map.put(Integer.valueOf(iB), bArrD2);
                    if (bArr != null && !MessageDigest.isEqual(bArr, bArrD2)) {
                        throw new SecurityException(a(iB).concat(" contents digest does not match the digest specified by a preceding signer"));
                    }
                    ByteBuffer byteBufferC6 = c(byteBufferC);
                    ArrayList arrayList3 = new ArrayList();
                    int i6 = 0;
                    while (byteBufferC6.hasRemaining()) {
                        i6++;
                        byte[] bArrD4 = d(byteBufferC6);
                        try {
                            arrayList3.add(new b((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrD4)), bArrD4));
                        } catch (CertificateException e5) {
                            throw new SecurityException(androidx.appcompat.view.menu.c.a(i6, "Failed to decode certificate #"), e5);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        if (Arrays.equals(bArrD, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                            return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
                        }
                        throw new SecurityException("Public key mismatch between certificate and signature record");
                    }
                    throw new SecurityException("No certificates listed");
                }
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            throw new SecurityException(com.uc.webview.base.io.f.a(str2, " signature did not verify"));
        } catch (InvalidAlgorithmParameterException e6) {
            e = e6;
            throw new SecurityException(android.taobao.windvane.extra.uc.i.b("Failed to verify ", str2, " signature"), e);
        } catch (InvalidKeyException e7) {
            e = e7;
            throw new SecurityException(android.taobao.windvane.extra.uc.i.b("Failed to verify ", str2, " signature"), e);
        } catch (NoSuchAlgorithmException e8) {
            e = e8;
            throw new SecurityException(android.taobao.windvane.extra.uc.i.b("Failed to verify ", str2, " signature"), e);
        } catch (SignatureException e9) {
            e = e9;
            throw new SecurityException(android.taobao.windvane.extra.uc.i.b("Failed to verify ", str2, " signature"), e);
        } catch (InvalidKeySpecException e10) {
            e = e10;
            throw new SecurityException(android.taobao.windvane.extra.uc.i.b("Failed to verify ", str2, " signature"), e);
        }
    }

    public static int b(int i) {
        if (i == 513) {
            return 1;
        }
        if (i == 514) {
            return 2;
        }
        if (i == 769) {
            return 1;
        }
        if (i == 770) {
            return 2;
        }
        switch (i) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i));
        }
    }

    public static ByteBuffer b(ByteBuffer byteBuffer, int i) {
        if (i >= 0) {
            int iLimit = byteBuffer.limit();
            int iPosition = byteBuffer.position();
            int i2 = i + iPosition;
            if (i2 >= iPosition && i2 <= iLimit) {
                try {
                    ByteBuffer byteBufferSlice = byteBuffer.slice();
                    byteBufferSlice.order(byteBuffer.order());
                    return byteBufferSlice;
                } finally {
                }
            }
            throw new BufferUnderflowException();
        }
        throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "size: "));
    }

    public static ByteBuffer c(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() >= 4) {
            int i = byteBuffer.getInt();
            if (i >= 0) {
                if (i <= byteBuffer.remaining()) {
                    return b(byteBuffer, i);
                }
                StringBuilder sbA = q.a(i, "Length-prefixed field longer than remaining buffer. Field length: ", ", remaining: ");
                sbA.append(byteBuffer.remaining());
                throw new IOException(sbA.toString());
            }
            throw new IllegalArgumentException("Negative length");
        }
        throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
    }

    public static HashMap a(int[] iArr, ByteBuffer[] byteBufferArr) throws DigestException {
        int i;
        int i2;
        int i3;
        ByteBuffer[] byteBufferArr2 = byteBufferArr;
        int length = byteBufferArr2.length;
        int i4 = 0;
        int iRemaining = 0;
        while (true) {
            i = 1048576;
            if (i4 >= length) {
                break;
            }
            iRemaining += (byteBufferArr2[i4].remaining() + 1048575) / 1048576;
            i4++;
        }
        HashMap map = new HashMap(iRemaining);
        for (int i5 : iArr) {
            if (i5 == 1) {
                i3 = 32;
            } else {
                if (i5 != 2) {
                    throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i5, "Unknown content digest algorthm: "));
                }
                i3 = 64;
            }
            byte[] bArr = new byte[(i3 * iRemaining) + 5];
            bArr[0] = 90;
            a(bArr, iRemaining);
            map.put(Integer.valueOf(i5), bArr);
        }
        byte[] bArr2 = new byte[5];
        bArr2[0] = -91;
        int length2 = byteBufferArr2.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length2) {
            ByteBuffer byteBuffer = byteBufferArr2[i6];
            while (byteBuffer.hasRemaining()) {
                ByteBuffer byteBufferB = b(byteBuffer, Math.min(byteBuffer.remaining(), i));
                for (int i8 : iArr) {
                    String strA = a(i8);
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance(strA);
                        a(bArr2, byteBufferB.remaining());
                        messageDigest.update(bArr2);
                        messageDigest.update(byteBufferB);
                        byte[] bArr3 = (byte[]) map.get(Integer.valueOf(i8));
                        if (i8 == 1) {
                            i2 = 32;
                        } else {
                            if (i8 != 2) {
                                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i8, "Unknown content digest algorthm: "));
                            }
                            i2 = 64;
                        }
                        int iDigest = messageDigest.digest(bArr3, (i7 * i2) + 5, i2);
                        if (iDigest != i2) {
                            throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                        }
                    } catch (NoSuchAlgorithmException e) {
                        throw new RuntimeException(strA.concat(" digest not supported"), e);
                    }
                }
                i7++;
                i = 1048576;
            }
            i6++;
            byteBufferArr2 = byteBufferArr;
            i = 1048576;
        }
        HashMap map2 = new HashMap(iArr.length);
        for (Map.Entry entry : map.entrySet()) {
            Integer num = (Integer) entry.getKey();
            int iIntValue = num.intValue();
            byte[] bArr4 = (byte[]) entry.getValue();
            String strA2 = a(iIntValue);
            try {
                map2.put(num, MessageDigest.getInstance(strA2).digest(bArr4));
            } catch (NoSuchAlgorithmException e2) {
                throw new RuntimeException(strA2.concat(" digest not supported"), e2);
            }
        }
        return map2;
    }

    public static int a(int i, int i2) {
        int iB = b(i);
        int iB2 = b(i2);
        if (iB == 1) {
            if (iB2 == 1) {
                return 0;
            }
            if (iB2 == 2) {
                return -1;
            }
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(iB2, "Unknown digestAlgorithm2: "));
        }
        if (iB != 2) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(iB, "Unknown digestAlgorithm1: "));
        }
        if (iB2 == 1) {
            return 1;
        }
        if (iB2 == 2) {
            return 0;
        }
        throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(iB2, "Unknown digestAlgorithm2: "));
    }

    public static String a(int i) {
        if (i == 1) {
            return "SHA-256";
        }
        if (i == 2) {
            return "SHA-512";
        }
        throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "Unknown content digest algorthm: "));
    }

    public static ByteBuffer a(ByteBuffer byteBuffer, int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "start: "));
        }
        if (i2 >= i) {
            int iCapacity = byteBuffer.capacity();
            if (i2 <= byteBuffer.capacity()) {
                int iLimit = byteBuffer.limit();
                int iPosition = byteBuffer.position();
                try {
                    ByteBuffer byteBufferSlice = byteBuffer.slice();
                    byteBufferSlice.order(byteBuffer.order());
                    return byteBufferSlice;
                } finally {
                }
            }
            throw new IllegalArgumentException(androidx.emoji2.text.flatbuffer.d.a(i2, iCapacity, "end > capacity: ", " > "));
        }
        throw new IllegalArgumentException(androidx.emoji2.text.flatbuffer.d.a(i2, i, "end < start: ", " < "));
    }

    public static void a(byte[] bArr, int i) {
        bArr[1] = (byte) (i & 255);
        bArr[2] = (byte) ((i >>> 8) & 255);
        bArr[3] = (byte) ((i >>> 16) & 255);
        bArr[4] = (byte) ((i >>> 24) & 255);
    }

    public static ByteBuffer a(ByteBuffer byteBuffer) throws a {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            ByteBuffer byteBufferA = a(byteBuffer, 8, byteBuffer.capacity() - 24);
            int i = 0;
            while (byteBufferA.hasRemaining()) {
                i++;
                if (byteBufferA.remaining() >= 8) {
                    long j = byteBufferA.getLong();
                    if (j >= 4 && j <= 2147483647L) {
                        int i2 = (int) j;
                        int iPosition = byteBufferA.position() + i2;
                        if (i2 <= byteBufferA.remaining()) {
                            if (byteBufferA.getInt() == 1896449818) {
                                return b(byteBufferA, i2 - 4);
                            }
                        } else {
                            StringBuilder sbB = androidx.recyclerview.widget.b.b(i, "APK Signing Block entry #", i2, " size out of range: ", ", available: ");
                            sbB.append(byteBufferA.remaining());
                            throw new a(sbB.toString());
                        }
                    } else {
                        throw new a("APK Signing Block entry #" + i + " size out of range: " + j);
                    }
                } else {
                    throw new a(androidx.appcompat.view.menu.c.a(i, "Insufficient data to read size of APK Signing Block entry #"));
                }
            }
            throw new a("No APK Signature Scheme v2 block in APK Signing Block");
        }
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    }

    public static int a(ByteBuffer byteBuffer, int i) throws a {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
        if (i < 32) {
            throw new a(androidx.appcompat.view.menu.c.a(i, "APK too small for APK Signing Block. ZIP Central Directory offset: "));
        }
        if (byteBuffer.getLong(i - 16) == 2334950737559900225L && byteBuffer.getLong(i - 8) == 3617552046287187010L) {
            long j = byteBuffer.getLong(i - 24);
            if (j < 24 || j > 2147483639) {
                throw new a(androidx.credentials.e.b(j, "APK Signing Block size out of range: "));
            }
            int i2 = (int) j;
            int i3 = i - (i2 + 8);
            if (i3 >= 0) {
                long j2 = byteBuffer.getLong(i3);
                if (j2 == i2) {
                    return i3;
                }
                throw new a("APK Signing Block sizes in header and footer do not match: " + j2 + " vs " + i2);
            }
            throw new a(androidx.appcompat.view.menu.c.a(i3, "APK Signing Block offset out of range: "));
        }
        throw new a("No APK Signing Block before ZIP Central Directory");
    }
}
