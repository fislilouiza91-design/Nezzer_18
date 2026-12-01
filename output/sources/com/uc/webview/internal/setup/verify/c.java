package com.uc.webview.internal.setup.verify;

import android.util.Pair;
import androidx.core.app.q;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.taobao.android.tlog.protocol.utils.RSAUtils;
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
        } catch (IOException e12) {
            if (e12.getCause() instanceof OutOfMemoryError) {
                throw new a(e12);
            }
            throw new IOException("Failed to memory-map APK", e12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    public static int b(ByteBuffer byteBuffer) throws a {
        int i12;
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
        int iCapacity = byteBuffer.capacity();
        if (iCapacity < 22) {
            System.out.println("File size smaller than EOCD min size");
        } else {
            int i13 = iCapacity - 22;
            int iMin = Math.min(i13, 65535);
            for (int i14 = 0; i14 < iMin; i14++) {
                i12 = i13 - i14;
                if (byteBuffer.getInt(i12) == 101010256 && (byteBuffer.getShort(i12 + 20) & 65535) == i14) {
                    if (i12 != -1) {
                        return i12;
                    }
                    throw new a("Not an APK file: ZIP End of Central Directory record not found");
                }
            }
        }
        i12 = -1;
        if (i12 != -1) {
            return i12;
        }
        throw new a("Not an APK file: ZIP End of Central Directory record not found");
    }

    public static long c(ByteBuffer byteBuffer, int i12) throws a {
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        if (byteOrderOrder != byteOrder) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
        int i13 = i12 - 20;
        if (i13 >= 0 && byteBuffer.getInt(i13) == 117853008) {
            throw new a("ZIP64 APK not supported");
        }
        ByteBuffer byteBufferA = a(byteBuffer, i12, byteBuffer.capacity());
        if (byteBufferA.order() != byteOrder) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
        long j12 = ((long) byteBufferA.getInt(byteBufferA.position() + 16)) & 4294967295L;
        long j13 = i12;
        if (j12 < j13) {
            if (byteBufferA.order() != byteOrder) {
                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
            }
            if ((((long) byteBufferA.getInt(byteBufferA.position() + 12)) & 4294967295L) + j12 == j13) {
                return j12;
            }
            throw new a("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        throw new a("ZIP Central Directory offset out of range: " + j12 + ". ZIP End of Central Directory offset: " + i12);
    }

    public static byte[] d(ByteBuffer byteBuffer) throws IOException {
        int i12 = byteBuffer.getInt();
        if (i12 < 0) {
            throw new IOException("Negative length");
        }
        if (i12 <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i12];
            byteBuffer.get(bArr);
            return bArr;
        }
        StringBuilder sbA = q.a(i12, "Underflow while reading length-prefixed value. Length: ", ", available: ");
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
                int i12 = 0;
                while (byteBufferC.hasRemaining()) {
                    i12++;
                    try {
                        arrayList.add(a(c(byteBufferC), map, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e12) {
                        throw new SecurityException(androidx.core.os.l.c(i12, "Failed to parse/verify signer #", " block"), e12);
                    }
                }
                if (i12 < 1) {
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
                long j12 = iA;
                if (byteBufferWrap.order() != ByteOrder.LITTLE_ENDIAN) {
                    throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
                }
                int iPosition = byteBufferWrap.position() + 16;
                if (j12 < 0 || j12 > 4294967295L) {
                    throw new IllegalArgumentException(androidx.credentials.e.b(j12, "uint32 value of out range: "));
                }
                byteBufferWrap.putInt(byteBufferWrap.position() + iPosition, (int) j12);
                int[] iArr = new int[map.size()];
                Iterator it = map.keySet().iterator();
                int i13 = 0;
                while (it.hasNext()) {
                    iArr[i13] = ((Integer) it.next()).intValue();
                    i13++;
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
                } catch (DigestException e13) {
                    throw new SecurityException("Failed to compute digest(s) of contents", e13);
                }
            } catch (IOException e14) {
                throw new SecurityException("Failed to read list of signers", e14);
            }
        } catch (CertificateException e15) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e15);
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
        int i12 = -1;
        int i13 = 0;
        while (byteBufferC2.hasRemaining()) {
            i13++;
            try {
                ByteBuffer byteBufferC3 = c(byteBufferC2);
                if (byteBufferC3.remaining() >= 8) {
                    int i14 = byteBufferC3.getInt();
                    arrayList.add(Integer.valueOf(i14));
                    if (i14 != 513 && i14 != 514 && i14 != 769 && i14 != 770) {
                        switch (i14) {
                            case 257:
                            case 258:
                            case 259:
                            case 260:
                                break;
                            default:
                                continue;
                        }
                    }
                    if (i12 == -1 || a(i14, i12) > 0) {
                        bArrD3 = d(byteBufferC3);
                        i12 = i14;
                    }
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException e12) {
                e = e12;
                throw new SecurityException(androidx.appcompat.view.menu.c.a(i13, "Failed to parse signature record #"), e);
            } catch (BufferUnderflowException e13) {
                e = e13;
                throw new SecurityException(androidx.appcompat.view.menu.c.a(i13, "Failed to parse signature record #"), e);
            }
        }
        if (i12 == -1) {
            if (i13 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i12 == 513 || i12 == 514) {
            str = "EC";
        } else if (i12 != 769 && i12 != 770) {
            switch (i12) {
                case 257:
                case 258:
                case 259:
                case 260:
                    str = RSAUtils.KEY_ALGORITHM;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i12));
            }
        } else {
            str = "DSA";
        }
        if (i12 == 513) {
            pairCreate = Pair.create("SHA256withECDSA", null);
        } else if (i12 == 514) {
            pairCreate = Pair.create("SHA512withECDSA", null);
        } else if (i12 == 769) {
            pairCreate = Pair.create("SHA256withDSA", null);
        } else if (i12 != 770) {
            switch (i12) {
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
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i12));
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
                int i15 = 0;
                while (byteBufferC4.hasRemaining()) {
                    i15++;
                    try {
                        ByteBuffer byteBufferC5 = c(byteBufferC4);
                        if (byteBufferC5.remaining() >= 8) {
                            int i16 = byteBufferC5.getInt();
                            arrayList2.add(Integer.valueOf(i16));
                            if (i16 == i12) {
                                bArrD2 = d(byteBufferC5);
                            }
                        } else {
                            throw new IOException("Record too short");
                        }
                    } catch (IOException e14) {
                        e = e14;
                        throw new IOException(androidx.appcompat.view.menu.c.a(i15, "Failed to parse digest record #"), e);
                    } catch (BufferUnderflowException e15) {
                        e = e15;
                        throw new IOException(androidx.appcompat.view.menu.c.a(i15, "Failed to parse digest record #"), e);
                    }
                }
                if (arrayList.equals(arrayList2)) {
                    int iB = b(i12);
                    byte[] bArr = (byte[]) map.put(Integer.valueOf(iB), bArrD2);
                    if (bArr != null && !MessageDigest.isEqual(bArr, bArrD2)) {
                        throw new SecurityException(a(iB).concat(" contents digest does not match the digest specified by a preceding signer"));
                    }
                    ByteBuffer byteBufferC6 = c(byteBufferC);
                    ArrayList arrayList3 = new ArrayList();
                    int i17 = 0;
                    while (byteBufferC6.hasRemaining()) {
                        i17++;
                        byte[] bArrD4 = d(byteBufferC6);
                        try {
                            arrayList3.add(new b((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrD4)), bArrD4));
                        } catch (CertificateException e16) {
                            throw new SecurityException(androidx.appcompat.view.menu.c.a(i17, "Failed to decode certificate #"), e16);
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
        } catch (InvalidAlgorithmParameterException e17) {
            e = e17;
            throw new SecurityException(android.taobao.windvane.extra.uc.i.b("Failed to verify ", str2, " signature"), e);
        } catch (InvalidKeyException e18) {
            e = e18;
            throw new SecurityException(android.taobao.windvane.extra.uc.i.b("Failed to verify ", str2, " signature"), e);
        } catch (NoSuchAlgorithmException e19) {
            e = e19;
            throw new SecurityException(android.taobao.windvane.extra.uc.i.b("Failed to verify ", str2, " signature"), e);
        } catch (SignatureException e22) {
            e = e22;
            throw new SecurityException(android.taobao.windvane.extra.uc.i.b("Failed to verify ", str2, " signature"), e);
        } catch (InvalidKeySpecException e23) {
            e = e23;
            throw new SecurityException(android.taobao.windvane.extra.uc.i.b("Failed to verify ", str2, " signature"), e);
        }
    }

    public static int b(int i12) {
        if (i12 == 513) {
            return 1;
        }
        if (i12 == 514) {
            return 2;
        }
        if (i12 == 769) {
            return 1;
        }
        if (i12 == 770) {
            return 2;
        }
        switch (i12) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i12));
        }
    }

    public static ByteBuffer b(ByteBuffer byteBuffer, int i12) {
        if (i12 >= 0) {
            int iLimit = byteBuffer.limit();
            int iPosition = byteBuffer.position();
            int i13 = i12 + iPosition;
            if (i13 >= iPosition && i13 <= iLimit) {
                try {
                    ByteBuffer byteBufferSlice = byteBuffer.slice();
                    byteBufferSlice.order(byteBuffer.order());
                    return byteBufferSlice;
                } finally {
                }
            }
            throw new BufferUnderflowException();
        }
        throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i12, "size: "));
    }

    public static ByteBuffer c(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() >= 4) {
            int i12 = byteBuffer.getInt();
            if (i12 >= 0) {
                if (i12 <= byteBuffer.remaining()) {
                    return b(byteBuffer, i12);
                }
                StringBuilder sbA = q.a(i12, "Length-prefixed field longer than remaining buffer. Field length: ", ", remaining: ");
                sbA.append(byteBuffer.remaining());
                throw new IOException(sbA.toString());
            }
            throw new IllegalArgumentException("Negative length");
        }
        throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
    }

    public static HashMap a(int[] iArr, ByteBuffer[] byteBufferArr) throws DigestException {
        int i12;
        int i13;
        int i14;
        ByteBuffer[] byteBufferArr2 = byteBufferArr;
        int length = byteBufferArr2.length;
        int i15 = 0;
        int iRemaining = 0;
        while (true) {
            i12 = 1048576;
            if (i15 >= length) {
                break;
            }
            iRemaining += (byteBufferArr2[i15].remaining() + 1048575) / 1048576;
            i15++;
        }
        HashMap map = new HashMap(iRemaining);
        for (int i16 : iArr) {
            if (i16 == 1) {
                i14 = 32;
            } else {
                if (i16 != 2) {
                    throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i16, "Unknown content digest algorthm: "));
                }
                i14 = 64;
            }
            byte[] bArr = new byte[(i14 * iRemaining) + 5];
            bArr[0] = 90;
            a(bArr, iRemaining);
            map.put(Integer.valueOf(i16), bArr);
        }
        byte[] bArr2 = new byte[5];
        bArr2[0] = -91;
        int length2 = byteBufferArr2.length;
        int i17 = 0;
        int i18 = 0;
        while (i17 < length2) {
            ByteBuffer byteBuffer = byteBufferArr2[i17];
            while (byteBuffer.hasRemaining()) {
                ByteBuffer byteBufferB = b(byteBuffer, Math.min(byteBuffer.remaining(), i12));
                for (int i19 : iArr) {
                    String strA = a(i19);
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance(strA);
                        a(bArr2, byteBufferB.remaining());
                        messageDigest.update(bArr2);
                        messageDigest.update(byteBufferB);
                        byte[] bArr3 = (byte[]) map.get(Integer.valueOf(i19));
                        if (i19 == 1) {
                            i13 = 32;
                        } else {
                            if (i19 != 2) {
                                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i19, "Unknown content digest algorthm: "));
                            }
                            i13 = 64;
                        }
                        int iDigest = messageDigest.digest(bArr3, (i18 * i13) + 5, i13);
                        if (iDigest != i13) {
                            throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                        }
                    } catch (NoSuchAlgorithmException e12) {
                        throw new RuntimeException(strA.concat(" digest not supported"), e12);
                    }
                }
                i18++;
                i12 = 1048576;
            }
            i17++;
            byteBufferArr2 = byteBufferArr;
            i12 = 1048576;
        }
        HashMap map2 = new HashMap(iArr.length);
        for (Map.Entry entry : map.entrySet()) {
            Integer num = (Integer) entry.getKey();
            int iIntValue = num.intValue();
            byte[] bArr4 = (byte[]) entry.getValue();
            String strA2 = a(iIntValue);
            try {
                map2.put(num, MessageDigest.getInstance(strA2).digest(bArr4));
            } catch (NoSuchAlgorithmException e13) {
                throw new RuntimeException(strA2.concat(" digest not supported"), e13);
            }
        }
        return map2;
    }

    public static int a(int i12, int i13) {
        int iB = b(i12);
        int iB2 = b(i13);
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

    public static String a(int i12) {
        if (i12 == 1) {
            return "SHA-256";
        }
        if (i12 == 2) {
            return "SHA-512";
        }
        throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i12, "Unknown content digest algorthm: "));
    }

    public static ByteBuffer a(ByteBuffer byteBuffer, int i12, int i13) {
        if (i12 < 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i12, "start: "));
        }
        if (i13 >= i12) {
            int iCapacity = byteBuffer.capacity();
            if (i13 <= byteBuffer.capacity()) {
                int iLimit = byteBuffer.limit();
                int iPosition = byteBuffer.position();
                try {
                    ByteBuffer byteBufferSlice = byteBuffer.slice();
                    byteBufferSlice.order(byteBuffer.order());
                    return byteBufferSlice;
                } finally {
                }
            }
            throw new IllegalArgumentException(androidx.emoji2.text.flatbuffer.d.a(i13, iCapacity, "end > capacity: ", " > "));
        }
        throw new IllegalArgumentException(androidx.emoji2.text.flatbuffer.d.a(i13, i12, "end < start: ", " < "));
    }

    public static void a(byte[] bArr, int i12) {
        bArr[1] = (byte) (i12 & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        bArr[2] = (byte) ((i12 >>> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        bArr[3] = (byte) ((i12 >>> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        bArr[4] = (byte) ((i12 >>> 24) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
    }

    public static ByteBuffer a(ByteBuffer byteBuffer) throws a {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            ByteBuffer byteBufferA = a(byteBuffer, 8, byteBuffer.capacity() - 24);
            int i12 = 0;
            while (byteBufferA.hasRemaining()) {
                i12++;
                if (byteBufferA.remaining() >= 8) {
                    long j12 = byteBufferA.getLong();
                    if (j12 >= 4 && j12 <= 2147483647L) {
                        int i13 = (int) j12;
                        int iPosition = byteBufferA.position() + i13;
                        if (i13 <= byteBufferA.remaining()) {
                            if (byteBufferA.getInt() == 1896449818) {
                                return b(byteBufferA, i13 - 4);
                            }
                        } else {
                            StringBuilder sbB = androidx.recyclerview.widget.b.b(i12, "APK Signing Block entry #", i13, " size out of range: ", ", available: ");
                            sbB.append(byteBufferA.remaining());
                            throw new a(sbB.toString());
                        }
                    } else {
                        throw new a("APK Signing Block entry #" + i12 + " size out of range: " + j12);
                    }
                } else {
                    throw new a(androidx.appcompat.view.menu.c.a(i12, "Insufficient data to read size of APK Signing Block entry #"));
                }
            }
            throw new a("No APK Signature Scheme v2 block in APK Signing Block");
        }
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    }

    public static int a(ByteBuffer byteBuffer, int i12) throws a {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
        if (i12 < 32) {
            throw new a(androidx.appcompat.view.menu.c.a(i12, "APK too small for APK Signing Block. ZIP Central Directory offset: "));
        }
        if (byteBuffer.getLong(i12 - 16) == 2334950737559900225L && byteBuffer.getLong(i12 - 8) == 3617552046287187010L) {
            long j12 = byteBuffer.getLong(i12 - 24);
            if (j12 < 24 || j12 > 2147483639) {
                throw new a(androidx.credentials.e.b(j12, "APK Signing Block size out of range: "));
            }
            int i13 = (int) j12;
            int i14 = i12 - (i13 + 8);
            if (i14 >= 0) {
                long j13 = byteBuffer.getLong(i14);
                if (j13 == i13) {
                    return i14;
                }
                throw new a("APK Signing Block sizes in header and footer do not match: " + j13 + " vs " + i13);
            }
            throw new a(androidx.appcompat.view.menu.c.a(i14, "APK Signing Block offset out of range: "));
        }
        throw new a("No APK Signing Block before ZIP Central Directory");
    }
}
