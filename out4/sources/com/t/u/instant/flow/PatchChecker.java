package com.t.u.instant.flow;

import android.taobao.windvane.extra.uc.i;
import android.util.Pair;
import androidx.appcompat.view.menu.c;
import androidx.core.app.q;
import androidx.core.os.l;
import androidx.credentials.e;
import androidx.emoji2.text.flatbuffer.d;
import aq0.a0;
import com.taobao.android.tlog.protocol.utils.RSAUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class PatchChecker {
    public final ir1.a a = ir1.b.d(PatchChecker.class);

    public static class ApkSignatureSchemeV2Verifier {

        public static class SignatureNotFoundException extends Exception {
            private static final long serialVersionUID = 1;

            public SignatureNotFoundException(String str) {
                super(str);
            }

            public SignatureNotFoundException(String str, Throwable th) {
                super(str, th);
            }
        }

        public static class VerbatimX509Certificate extends WrappedX509Certificate {
            private byte[] encodedVerbatim;

            public VerbatimX509Certificate(X509Certificate x509Certificate, byte[] bArr) {
                super(x509Certificate);
                this.encodedVerbatim = bArr;
            }

            @Override // com.t.u.instant.flow.PatchChecker.ApkSignatureSchemeV2Verifier.WrappedX509Certificate, java.security.cert.Certificate
            public byte[] getEncoded() throws CertificateEncodingException {
                return this.encodedVerbatim;
            }
        }

        public static class WrappedX509Certificate extends X509Certificate {
            private final X509Certificate wrapped;

            public WrappedX509Certificate(X509Certificate x509Certificate) {
                this.wrapped = x509Certificate;
            }

            @Override // java.security.cert.X509Certificate
            public void checkValidity() throws CertificateNotYetValidException, CertificateExpiredException {
                this.wrapped.checkValidity();
            }

            @Override // java.security.cert.X509Certificate
            public int getBasicConstraints() {
                return this.wrapped.getBasicConstraints();
            }

            @Override // java.security.cert.X509Extension
            public Set<String> getCriticalExtensionOIDs() {
                return this.wrapped.getCriticalExtensionOIDs();
            }

            @Override // java.security.cert.Certificate
            public byte[] getEncoded() throws CertificateEncodingException {
                return this.wrapped.getEncoded();
            }

            @Override // java.security.cert.X509Extension
            public byte[] getExtensionValue(String str) {
                return this.wrapped.getExtensionValue(str);
            }

            @Override // java.security.cert.X509Certificate
            public Principal getIssuerDN() {
                return this.wrapped.getIssuerDN();
            }

            @Override // java.security.cert.X509Certificate
            public boolean[] getIssuerUniqueID() {
                return this.wrapped.getIssuerUniqueID();
            }

            @Override // java.security.cert.X509Certificate
            public boolean[] getKeyUsage() {
                return this.wrapped.getKeyUsage();
            }

            @Override // java.security.cert.X509Extension
            public Set<String> getNonCriticalExtensionOIDs() {
                return this.wrapped.getNonCriticalExtensionOIDs();
            }

            @Override // java.security.cert.X509Certificate
            public Date getNotAfter() {
                return this.wrapped.getNotAfter();
            }

            @Override // java.security.cert.X509Certificate
            public Date getNotBefore() {
                return this.wrapped.getNotBefore();
            }

            @Override // java.security.cert.Certificate
            public PublicKey getPublicKey() {
                return this.wrapped.getPublicKey();
            }

            @Override // java.security.cert.X509Certificate
            public BigInteger getSerialNumber() {
                return this.wrapped.getSerialNumber();
            }

            @Override // java.security.cert.X509Certificate
            public String getSigAlgName() {
                return this.wrapped.getSigAlgName();
            }

            @Override // java.security.cert.X509Certificate
            public String getSigAlgOID() {
                return this.wrapped.getSigAlgOID();
            }

            @Override // java.security.cert.X509Certificate
            public byte[] getSigAlgParams() {
                return this.wrapped.getSigAlgParams();
            }

            @Override // java.security.cert.X509Certificate
            public byte[] getSignature() {
                return this.wrapped.getSignature();
            }

            @Override // java.security.cert.X509Certificate
            public Principal getSubjectDN() {
                return this.wrapped.getSubjectDN();
            }

            @Override // java.security.cert.X509Certificate
            public boolean[] getSubjectUniqueID() {
                return this.wrapped.getSubjectUniqueID();
            }

            @Override // java.security.cert.X509Certificate
            public byte[] getTBSCertificate() throws CertificateEncodingException {
                return this.wrapped.getTBSCertificate();
            }

            @Override // java.security.cert.X509Certificate
            public int getVersion() {
                return this.wrapped.getVersion();
            }

            public X509Certificate getWrapped() {
                return this.wrapped;
            }

            @Override // java.security.cert.X509Extension
            public boolean hasUnsupportedCriticalExtension() {
                return this.wrapped.hasUnsupportedCriticalExtension();
            }

            @Override // java.security.cert.Certificate
            public String toString() {
                return this.wrapped.toString();
            }

            @Override // java.security.cert.Certificate
            public void verify(PublicKey publicKey) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
                this.wrapped.verify(publicKey);
            }

            @Override // java.security.cert.X509Certificate
            public void checkValidity(Date date) throws CertificateNotYetValidException, CertificateExpiredException {
                this.wrapped.checkValidity(date);
            }

            @Override // java.security.cert.Certificate
            public void verify(PublicKey publicKey, String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
                this.wrapped.verify(publicKey, str);
            }
        }

        public static int a(int i, int i2) {
            int iD = d(i);
            int iD2 = d(i2);
            if (iD == 1) {
                if (iD2 == 1) {
                    return 0;
                }
                if (iD2 == 2) {
                    return -1;
                }
                throw new IllegalArgumentException(c.a(iD2, "Unknown digestAlgorithm2: "));
            }
            if (iD != 2) {
                throw new IllegalArgumentException(c.a(iD, "Unknown digestAlgorithm1: "));
            }
            if (iD2 == 1) {
                return 1;
            }
            if (iD2 == 2) {
                return 0;
            }
            throw new IllegalArgumentException(c.a(iD2, "Unknown digestAlgorithm2: "));
        }

        public static ByteBuffer b(ByteBuffer byteBuffer, int i) throws BufferUnderflowException {
            if (i < 0) {
                throw new IllegalArgumentException(c.a(i, "size: "));
            }
            int iLimit = byteBuffer.limit();
            int iPosition = byteBuffer.position();
            int i2 = i + iPosition;
            if (i2 < iPosition || i2 > iLimit) {
                throw new BufferUnderflowException();
            }
            byteBuffer.limit(i2);
            try {
                ByteBuffer byteBufferSlice = byteBuffer.slice();
                byteBufferSlice.order(byteBuffer.order());
                byteBuffer.position(i2);
                return byteBufferSlice;
            } finally {
                byteBuffer.limit(iLimit);
            }
        }

        public static ByteBuffer c(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.remaining() < 4) {
                throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
            }
            int i = byteBuffer.getInt();
            if (i < 0) {
                throw new IllegalArgumentException("Negative length");
            }
            if (i <= byteBuffer.remaining()) {
                return b(byteBuffer, i);
            }
            StringBuilder sbA = q.a(i, "Length-prefixed field longer than remaining buffer. Field length: ", ", remaining: ");
            sbA.append(byteBuffer.remaining());
            throw new IOException(sbA.toString());
        }

        public static int d(int i) {
            if (i == 513) {
                return 1;
            }
            if (i == 514) {
                return 2;
            }
            if (i == 769) {
                return 1;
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

        public static byte[] e(ByteBuffer byteBuffer) throws IOException {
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

        public static X509Certificate[][] f(String str) throws SignatureNotFoundException, IOException, SecurityException {
            Pair<ByteBuffer, Long> pairA;
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            int i = 0;
            if (randomAccessFile.length() < 22) {
                pairA = null;
            } else {
                pairA = mr1.a.a(randomAccessFile, 0);
                if (pairA == null) {
                    pairA = mr1.a.a(randomAccessFile, 65535);
                }
            }
            if (pairA == null) {
                throw new SignatureNotFoundException("Not an APK file: ZIP End of Central Directory record not found");
            }
            ByteBuffer byteBuffer = (ByteBuffer) pairA.first;
            long jLongValue = ((Long) pairA.second).longValue();
            long j = jLongValue - 20;
            if (j >= 0) {
                randomAccessFile.seek(j);
                if (randomAccessFile.readInt() == 1347094023) {
                    throw new SignatureNotFoundException("ZIP64 APK not supported");
                }
            }
            ByteOrder byteOrderOrder = byteBuffer.order();
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            if (byteOrderOrder != byteOrder) {
                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
            }
            long j2 = ((long) byteBuffer.getInt(byteBuffer.position() + 16)) & 4294967295L;
            if (j2 > jLongValue) {
                StringBuilder sbA = androidx.concurrent.futures.a.a(j2, "ZIP Central Directory offset out of range: ", ". ZIP End of Central Directory offset: ");
                sbA.append(jLongValue);
                throw new SignatureNotFoundException(sbA.toString());
            }
            if (byteBuffer.order() != byteOrder) {
                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
            }
            if ((((long) byteBuffer.getInt(byteBuffer.position() + 12)) & 4294967295L) + j2 != jLongValue) {
                throw new SignatureNotFoundException("ZIP Central Directory is not immediately followed by End of Central Directory");
            }
            if (j2 < 32) {
                throw new SignatureNotFoundException(e.b(j2, "APK too small for APK Signing Block. ZIP Central Directory offset: "));
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
            byteBufferAllocate.order(byteOrder);
            randomAccessFile.seek(j2 - ((long) byteBufferAllocate.capacity()));
            randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
            if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
                throw new SignatureNotFoundException("No APK Signing Block before ZIP Central Directory");
            }
            long j3 = byteBufferAllocate.getLong(0);
            if (j3 < byteBufferAllocate.capacity() || j3 > 2147483639) {
                throw new SignatureNotFoundException(e.b(j3, "APK Signing Block size out of range: "));
            }
            int i2 = (int) (8 + j3);
            long j4 = j2 - ((long) i2);
            if (j4 < 0) {
                throw new SignatureNotFoundException(e.b(j4, "APK Signing Block offset out of range: "));
            }
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i2);
            byteBufferAllocate2.order(byteOrder);
            randomAccessFile.seek(j4);
            randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
            long j5 = byteBufferAllocate2.getLong(0);
            if (j5 != j3) {
                StringBuilder sbA2 = androidx.concurrent.futures.a.a(j5, "APK Signing Block sizes in header and footer do not match: ", " vs ");
                sbA2.append(j3);
                throw new SignatureNotFoundException(sbA2.toString());
            }
            Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j4));
            ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
            ((Long) pairCreate.second).getClass();
            if (byteBuffer2.order() != byteOrder) {
                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
            }
            int iCapacity = byteBuffer2.capacity() - 24;
            if (iCapacity < 8) {
                throw new IllegalArgumentException(l.c(iCapacity, "end < start: ", " < 8"));
            }
            int iCapacity2 = byteBuffer2.capacity();
            if (iCapacity > byteBuffer2.capacity()) {
                throw new IllegalArgumentException(d.a(iCapacity, iCapacity2, "end > capacity: ", " > "));
            }
            int iLimit = byteBuffer2.limit();
            int iPosition = byteBuffer2.position();
            try {
                byteBuffer2.position(0);
                byteBuffer2.limit(iCapacity);
                byteBuffer2.position(8);
                ByteBuffer byteBufferSlice = byteBuffer2.slice();
                byteBufferSlice.order(byteBuffer2.order());
                byteBuffer2.position(0);
                byteBuffer2.limit(iLimit);
                byteBuffer2.position(iPosition);
                int i3 = 0;
                while (byteBufferSlice.hasRemaining()) {
                    i3++;
                    if (byteBufferSlice.remaining() < 8) {
                        throw new SignatureNotFoundException(c.a(i3, "Insufficient data to read size of APK Signing Block entry #"));
                    }
                    long j6 = byteBufferSlice.getLong();
                    if (j6 < 4 || j6 > 2147483647L) {
                        throw new SignatureNotFoundException("APK Signing Block entry #" + i3 + " size out of range: " + j6);
                    }
                    int i4 = (int) j6;
                    int iPosition2 = byteBufferSlice.position() + i4;
                    if (i4 > byteBufferSlice.remaining()) {
                        StringBuilder sbB = androidx.recyclerview.widget.b.b(i3, "APK Signing Block entry #", i4, " size out of range: ", ", available: ");
                        sbB.append(byteBufferSlice.remaining());
                        throw new SignatureNotFoundException(sbB.toString());
                    }
                    if (byteBufferSlice.getInt() == 1896449818) {
                        ByteBuffer byteBufferB = b(byteBufferSlice, i4 - 4);
                        randomAccessFile.getFD();
                        HashMap map = new HashMap();
                        ArrayList arrayList = new ArrayList();
                        try {
                            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                            try {
                                ByteBuffer byteBufferC = c(byteBufferB);
                                while (byteBufferC.hasRemaining()) {
                                    i++;
                                    try {
                                        arrayList.add(g(c(byteBufferC), map, certificateFactory));
                                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                                        throw new SecurityException(l.c(i, "Failed to parse/verify signer #", " block"), e);
                                    }
                                }
                                if (i < 1) {
                                    throw new SecurityException("No signers found");
                                }
                                if (map.isEmpty()) {
                                    throw new SecurityException("No content digests found");
                                }
                                return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                            } catch (IOException e2) {
                                throw new SecurityException("Failed to read list of signers", e2);
                            }
                        } catch (CertificateException e3) {
                            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e3);
                        }
                    }
                    byteBufferSlice.position(iPosition2);
                }
                throw new SignatureNotFoundException("No APK Signature Scheme v2 block in APK Signing Block");
            } catch (Throwable th) {
                byteBuffer2.position(0);
                byteBuffer2.limit(iLimit);
                byteBuffer2.position(iPosition);
                throw th;
            }
        }

        public static X509Certificate[] g(ByteBuffer byteBuffer, HashMap map, CertificateFactory certificateFactory) throws IOException, SecurityException {
            String str;
            Pair pairCreate;
            String str2;
            ByteBuffer byteBufferC = c(byteBuffer);
            ByteBuffer byteBufferC2 = c(byteBuffer);
            byte[] bArrE = e(byteBuffer);
            ArrayList arrayList = new ArrayList();
            byte[] bArrE2 = null;
            byte[] bArrE3 = null;
            int i = -1;
            int i2 = 0;
            while (byteBufferC2.hasRemaining()) {
                i2++;
                try {
                    ByteBuffer byteBufferC3 = c(byteBufferC2);
                    if (byteBufferC3.remaining() < 8) {
                        throw new SecurityException("Signature record too short");
                    }
                    int i3 = byteBufferC3.getInt();
                    arrayList.add(Integer.valueOf(i3));
                    if (i3 != 513 && i3 != 514 && i3 != 769) {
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
                        bArrE3 = e(byteBufferC3);
                        i = i3;
                    }
                } catch (IOException e) {
                    e = e;
                    throw new SecurityException(c.a(i2, "Failed to parse signature record #"), e);
                } catch (BufferUnderflowException e2) {
                    e = e2;
                    throw new SecurityException(c.a(i2, "Failed to parse signature record #"), e);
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
            } else if (i != 769) {
                switch (i) {
                    case 257:
                    case 258:
                    case 259:
                    case 260:
                        str = RSAUtils.KEY_ALGORITHM;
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
            } else if (i != 769) {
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
                pairCreate = Pair.create("SHA256withDSA", null);
            }
            String str3 = (String) pairCreate.first;
            AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
            try {
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrE));
                Signature signature = Signature.getInstance(str3);
                signature.initVerify(publicKeyGeneratePublic);
                if (algorithmParameterSpec != null) {
                    signature.setParameter(algorithmParameterSpec);
                }
                signature.update(byteBufferC);
                if (!signature.verify(bArrE3)) {
                    throw new SecurityException(android.taobao.windvane.jsbridge.api.d.b(str3, " signature did not verify"));
                }
                byteBufferC.clear();
                ByteBuffer byteBufferC4 = c(byteBufferC);
                ArrayList arrayList2 = new ArrayList();
                int i4 = 0;
                while (byteBufferC4.hasRemaining()) {
                    i4++;
                    try {
                        ByteBuffer byteBufferC5 = c(byteBufferC4);
                        if (byteBufferC5.remaining() < 8) {
                            throw new IOException("Record too short");
                        }
                        int i5 = byteBufferC5.getInt();
                        arrayList2.add(Integer.valueOf(i5));
                        if (i5 == i) {
                            bArrE2 = e(byteBufferC5);
                        }
                    } catch (IOException e3) {
                        e = e3;
                        throw new IOException(c.a(i4, "Failed to parse digest record #"), e);
                    } catch (BufferUnderflowException e4) {
                        e = e4;
                        throw new IOException(c.a(i4, "Failed to parse digest record #"), e);
                    }
                }
                if (!arrayList.equals(arrayList2)) {
                    throw new SecurityException("Signature algorithms don't match between digests and signatures records");
                }
                int iD = d(i);
                byte[] bArr = (byte[]) map.put(Integer.valueOf(iD), bArrE2);
                if (bArr != null && !MessageDigest.isEqual(bArr, bArrE2)) {
                    StringBuilder sb = new StringBuilder();
                    if (iD == 1) {
                        str2 = "SHA-256";
                    } else {
                        if (iD != 2) {
                            throw new IllegalArgumentException(c.a(iD, "Unknown content digest algorthm: "));
                        }
                        str2 = "SHA-512";
                    }
                    throw new SecurityException(a0.b(sb, str2, " contents digest does not match the digest specified by a preceding signer"));
                }
                ByteBuffer byteBufferC6 = c(byteBufferC);
                ArrayList arrayList3 = new ArrayList();
                int i6 = 0;
                while (byteBufferC6.hasRemaining()) {
                    i6++;
                    byte[] bArrE4 = e(byteBufferC6);
                    try {
                        arrayList3.add(new VerbatimX509Certificate((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrE4)), bArrE4));
                    } catch (CertificateException e5) {
                        throw new SecurityException(c.a(i6, "Failed to decode certificate #"), e5);
                    }
                }
                if (arrayList3.isEmpty()) {
                    throw new SecurityException("No certificates listed");
                }
                if (Arrays.equals(bArrE, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                    return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
                }
                throw new SecurityException("Public key mismatch between certificate and signature record");
            } catch (InvalidAlgorithmParameterException e6) {
                e = e6;
                throw new SecurityException(i.b("Failed to verify ", str3, " signature"), e);
            } catch (InvalidKeyException e7) {
                e = e7;
                throw new SecurityException(i.b("Failed to verify ", str3, " signature"), e);
            } catch (NoSuchAlgorithmException e8) {
                e = e8;
                throw new SecurityException(i.b("Failed to verify ", str3, " signature"), e);
            } catch (SignatureException e9) {
                e = e9;
                throw new SecurityException(i.b("Failed to verify ", str3, " signature"), e);
            } catch (InvalidKeySpecException e10) {
                e = e10;
                throw new SecurityException(i.b("Failed to verify ", str3, " signature"), e);
            }
        }
    }

    public final boolean a(X509Certificate[][] x509CertificateArr, ArrayList<X509Certificate> arrayList) {
        if (x509CertificateArr != null && x509CertificateArr.length != 0 && x509CertificateArr[0].length != 0) {
            if (arrayList.isEmpty()) {
                this.a.a("No certificates found for app.");
                return false;
            }
            for (X509Certificate x509Certificate : arrayList) {
                boolean z = false;
                for (X509Certificate[] x509CertificateArr2 : x509CertificateArr) {
                    if (((ApkSignatureSchemeV2Verifier.VerbatimX509Certificate) x509CertificateArr2[0]).getWrapped().equals(x509Certificate)) {
                        z = true;
                    }
                }
                if (!z) {
                }
            }
            return true;
        }
        return false;
    }
}
