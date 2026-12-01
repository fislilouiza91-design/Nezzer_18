package com.huawei.hms.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Base64;
import anet.channel.session.h;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.huawei.hms.support.log.HMSLog;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.tlog.protocol.utils.RSAUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ReadApkFileUtil {
    public static final String EMUI10_PK = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAx4nUogUyMCmzHhaEb420yvpw9zBs+ETzE9Qm77bGxl1Iml9JEkBkNTsUWOstLgUBajNhV+BAMVBHKMEdzoQbL5kIHkTgUVM65yewd+5+BhrcB9OQ3LHp+0BN6aLKZh71T4WvsvHFhfhQpShuGWkRkSaVGLFTHxX70kpWLzeZ3RtqiEUNIufPR2SFCH6EmecJ+HdkmBOh603IblCpGxwSWse0fDI98wZBEmV88RFaiYEgyiezLlWvXzqIj6I/xuyd5nGAegjH2y3cmoDE6CubecoB1jf4KdgACXgdiQ4Oc63MfLGTor3l6RCqeUk4APAMtyhK83jc72W1sdXMd/sj2wIDAQAB";
    public static final String EMUI11_PK = "MIIBojANBgkqhkiG9w0BAQEFAAOCAY8AMIIBigKCAYEAqq2eRTMYr2JHLtvuZzfgPrgU8oatD4Rar9fOD7E00es2VhtB3vTyaT2BvYPUPA/nbkHRPak3EZX77CfWj9tzLgSHJE8XLk9C+2ESkdrxCDA6z7I8X+cBDnA05OlCJeZFjnUbjYB8SP8M3BttdrvqtVPxTkEJhchC7UXnMLaJ3kQ3ZPjN7ubjYzO4rv7EtEpqr2bX+qjnSLIZZuUXraxqfdBuhGDIYq62dNsqiyrhX1mfvA3+43N4ZIs3BdfSYII8BNFmFxf+gyf1aoq386R2kAjHcrfOOhjAbZh+R1OAGLWPCqi3E9nB8EsZkeoTW/oIP6pJvgL3bnxq+1viT2dmZyipMgcx/3N6FJqkd67j/sPMtPlHJuq8/s0silzs13jAw1WBV6tWHFkLGpkWGs8jp50wQtndtY8cCPl2XPGmdPN72agH+zsHuKqr/HOB2TuzzaO8rKlGIDQlzZcCSHB28nnvOyBVN9xzLkbYiLnHfd6bTwzNPeqjWrTnPwKyH3BPAgMBAAE=";
    public static final String KEY_SIGNATURE = "Signature:";
    public static final String KEY_SIGNATURE2 = "Signature2:";
    public static final String KEY_SIGNATURE3 = "Signature3:";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f47738a = "ReadApkFileUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f47739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f47740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f47741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f47742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f47743f;

    public static byte[] a(ZipFile zipFile) {
        return a(zipFile, "META-INF/MANIFEST.MF");
    }

    @TargetApi(19)
    public static void b(byte[] bArr) throws Throwable {
        Throwable th2;
        ByteArrayInputStream byteArrayInputStream;
        BufferedReader bufferedReader;
        if (bArr == null) {
            HMSLog.e(f47738a, "manifest is null！");
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        BufferedReader bufferedReader2 = null;
        f47739b = null;
        f47740c = null;
        f47741d = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(byteArrayInputStream, StandardCharsets.UTF_8));
                try {
                    String strA = a(bufferedReader);
                    while (strA != null) {
                        if (strA.length() != 0) {
                            if (strA.startsWith("ApkHash:")) {
                                f47742e = a(strA.substring(strA.indexOf(Constants.Symbol.COLON) + 1));
                            }
                            if (strA.startsWith(KEY_SIGNATURE)) {
                                f47739b = a(strA.substring(strA.indexOf(Constants.Symbol.COLON) + 1));
                                strA = a(bufferedReader);
                            } else if (strA.startsWith(KEY_SIGNATURE2)) {
                                f47740c = a(strA.substring(strA.indexOf(Constants.Symbol.COLON) + 1));
                                strA = a(bufferedReader);
                            } else if (strA.startsWith(KEY_SIGNATURE3)) {
                                f47741d = a(strA.substring(strA.indexOf(Constants.Symbol.COLON) + 1));
                                strA = a(bufferedReader);
                            } else {
                                stringBuffer.append(strA);
                                stringBuffer.append("\r\n");
                            }
                        }
                        strA = a(bufferedReader);
                    }
                    f47743f = stringBuffer.toString();
                } catch (Exception unused) {
                    bufferedReader2 = bufferedReader;
                    try {
                        HMSLog.e(f47738a, "loadApkCert Exception!");
                        bufferedReader = bufferedReader2;
                    } catch (Throwable th3) {
                        th2 = th3;
                        IOUtils.closeQuietly((InputStream) byteArrayInputStream);
                        IOUtils.closeQuietly((Reader) bufferedReader2);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    bufferedReader2 = bufferedReader;
                    IOUtils.closeQuietly((InputStream) byteArrayInputStream);
                    IOUtils.closeQuietly((Reader) bufferedReader2);
                    throw th2;
                }
            } catch (Exception unused2) {
            } catch (Throwable th5) {
                th2 = th5;
            }
        } catch (Exception unused3) {
            byteArrayInputStream = null;
        } catch (Throwable th6) {
            th2 = th6;
            byteArrayInputStream = null;
        }
        IOUtils.closeQuietly((InputStream) byteArrayInputStream);
        IOUtils.closeQuietly((Reader) bufferedReader);
    }

    public static String bytesToString(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        for (int i12 = 0; i12 < bArr.length; i12++) {
            byte b12 = bArr[i12];
            int i13 = i12 * 2;
            cArr2[i13] = cArr[(b12 & Draft_75.END_OF_FRAME) >>> 4];
            cArr2[i13 + 1] = cArr[b12 & 15];
        }
        return String.valueOf(cArr2);
    }

    public static boolean c() {
        try {
            if (a(Base64.decode(EMUI11_PK, 0), a(f47743f, "SHA-384"), b(f47741d), "SHA384withRSA")) {
                HMSLog.i(f47738a, "verifyMDMSignatureV3 verify successful!");
                return true;
            }
            HMSLog.i(f47738a, "verifyMDMSignatureV3 verify failure!");
            return false;
        } catch (Exception e12) {
            HMSLog.i(f47738a, "verifyMDMSignatureV3 MDM verify Exception!:" + e12.getMessage());
        }
    }

    public static boolean checkSignature() {
        if (f47741d != null) {
            return c();
        }
        if (f47740c != null) {
            return b();
        }
        if (f47739b != null) {
            return a();
        }
        return false;
    }

    public static String getHmsPath(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo("com.huawei.hwid", 128).sourceDir;
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.e(f47738a, "HMS is not found!");
            return null;
        }
    }

    @TargetApi(19)
    public static boolean isCertFound(String str) throws Throwable {
        boolean z12 = false;
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(str);
                try {
                    boolean z13 = zipFile2.getEntry("META-INF/HUAWEI.CER") != null;
                    if (z13) {
                        b(a(zipFile2, "META-INF/HUAWEI.CER"));
                    }
                    try {
                        zipFile2.close();
                    } catch (IOException e12) {
                        HMSLog.e(f47738a, "zipFile.close Exception!" + e12.getMessage());
                    }
                    z12 = z13;
                } catch (Exception e13) {
                    e = e13;
                    zipFile = zipFile2;
                    HMSLog.e(f47738a, "isCertFound Exception!" + e.getMessage());
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException e14) {
                            HMSLog.e(f47738a, "zipFile.close Exception!" + e14.getMessage());
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    zipFile = zipFile2;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException e15) {
                            HMSLog.e(f47738a, "zipFile.close Exception!" + e15.getMessage());
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e16) {
            e = e16;
        }
        return z12;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public static boolean verifyApkHash(String str) throws Throwable {
        ?? sb2 = 0;
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(str);
                try {
                    byte[] bArrA = a(zipFile2);
                    ArrayList<String> arrayListA = a(bArrA);
                    if (arrayListA != null) {
                        bArrA = a(arrayListA);
                    }
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    messageDigest.update(bArrA);
                    String strBytesToString = bytesToString(messageDigest.digest());
                    String str2 = f47742e;
                    if (str2 == null || !str2.equals(strBytesToString)) {
                        try {
                            zipFile2.close();
                            return false;
                        } catch (Exception e12) {
                            HMSLog.i(f47738a, "close stream Exception!" + e12.getMessage());
                            return false;
                        }
                    }
                    try {
                        zipFile2.close();
                        return true;
                    } catch (Exception e13) {
                        HMSLog.i(f47738a, "close stream Exception!" + e13.getMessage());
                        return true;
                    }
                } catch (Exception e14) {
                    e = e14;
                    zipFile = zipFile2;
                    HMSLog.i(f47738a, "verifyApkHash Exception!" + e.getMessage());
                    if (zipFile == null) {
                        return false;
                    }
                    try {
                        zipFile.close();
                        return false;
                    } catch (Exception e15) {
                        String str3 = f47738a;
                        sb2 = new StringBuilder("close stream Exception!");
                        sb2.append(e15.getMessage());
                        HMSLog.i(str3, sb2.toString());
                        return false;
                    }
                    if (sb2 != 0) {
                        try {
                            sb2.close();
                        } catch (Exception e16) {
                            HMSLog.i(f47738a, "close stream Exception!" + e16.getMessage());
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    th = th2;
                    sb2 = zipFile2;
                    if (sb2 != 0) {
                        sb2.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e17) {
            e = e17;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.BufferedOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v5 */
    public static byte[] a(ZipFile zipFile, String str) throws Throwable {
        Throwable th2;
        InputStream inputStream;
        Exception e12;
        Throwable th3;
        BufferedInputStream bufferedInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ?? bufferedOutputStream;
        ZipEntry entry = zipFile.getEntry(str);
        ?? r1 = 0;
        r1 = 0;
        r1 = 0;
        if (entry == null) {
            return null;
        }
        try {
            inputStream = zipFile.getInputStream(entry);
            if (inputStream == null) {
                IOUtils.closeQuietly(inputStream);
                IOUtils.closeQuietly((InputStream) null);
                IOUtils.closeQuietly((OutputStream) null);
                IOUtils.closeQuietly((OutputStream) null);
                return null;
            }
            try {
                bufferedInputStream = new BufferedInputStream(inputStream);
                try {
                    byte[] bArr = new byte[4096];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bufferedOutputStream = new BufferedOutputStream(byteArrayOutputStream);
                        try {
                            try {
                                for (int i12 = bufferedInputStream.read(bArr, 0, 4096); i12 > 0; i12 = bufferedInputStream.read(bArr, 0, 4096)) {
                                    bufferedOutputStream.write(bArr, 0, i12);
                                }
                                bufferedOutputStream.flush();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                IOUtils.closeQuietly(inputStream);
                                IOUtils.closeQuietly((InputStream) bufferedInputStream);
                                IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                                IOUtils.closeQuietly((OutputStream) bufferedOutputStream);
                                return byteArray;
                            } catch (Exception e13) {
                                e12 = e13;
                                bufferedOutputStream = bufferedOutputStream;
                                HMSLog.i(f47738a, "getManifestBytes Exception!" + e12.getMessage());
                                IOUtils.closeQuietly(inputStream);
                                IOUtils.closeQuietly((InputStream) bufferedInputStream);
                                IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                                IOUtils.closeQuietly((OutputStream) bufferedOutputStream);
                                return null;
                            }
                        } catch (Throwable th4) {
                            th3 = th4;
                            r1 = bufferedOutputStream;
                            IOUtils.closeQuietly(inputStream);
                            IOUtils.closeQuietly((InputStream) bufferedInputStream);
                            IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                            IOUtils.closeQuietly((OutputStream) r1);
                            throw th3;
                        }
                    } catch (Exception e14) {
                        e12 = e14;
                        bufferedOutputStream = 0;
                    } catch (Throwable th5) {
                        th3 = th5;
                        IOUtils.closeQuietly(inputStream);
                        IOUtils.closeQuietly((InputStream) bufferedInputStream);
                        IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                        IOUtils.closeQuietly((OutputStream) r1);
                        throw th3;
                    }
                } catch (Exception e15) {
                    e12 = e15;
                    byteArrayOutputStream = null;
                    bufferedOutputStream = byteArrayOutputStream;
                    HMSLog.i(f47738a, "getManifestBytes Exception!" + e12.getMessage());
                    IOUtils.closeQuietly(inputStream);
                    IOUtils.closeQuietly((InputStream) bufferedInputStream);
                    IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                    IOUtils.closeQuietly((OutputStream) bufferedOutputStream);
                    return null;
                } catch (Throwable th6) {
                    th3 = th6;
                    byteArrayOutputStream = null;
                }
            } catch (Exception e16) {
                e12 = e16;
                bufferedInputStream = null;
                byteArrayOutputStream = null;
                bufferedOutputStream = byteArrayOutputStream;
                HMSLog.i(f47738a, "getManifestBytes Exception!" + e12.getMessage());
                IOUtils.closeQuietly(inputStream);
                IOUtils.closeQuietly((InputStream) bufferedInputStream);
                IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                IOUtils.closeQuietly((OutputStream) bufferedOutputStream);
                return null;
            } catch (Throwable th7) {
                th2 = th7;
                th3 = th2;
                bufferedInputStream = null;
                byteArrayOutputStream = null;
                IOUtils.closeQuietly(inputStream);
                IOUtils.closeQuietly((InputStream) bufferedInputStream);
                IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
                IOUtils.closeQuietly((OutputStream) r1);
                throw th3;
            }
        } catch (Exception e17) {
            e12 = e17;
            inputStream = null;
        } catch (Throwable th8) {
            th2 = th8;
            inputStream = null;
        }
    }

    @TargetApi(19)
    public static ArrayList<String> a(byte[] bArr) {
        if (bArr == null) {
            HMSLog.e(f47738a, "manifest is null！");
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(byteArrayInputStream, StandardCharsets.UTF_8));
                try {
                    if (a(bufferedReader, arrayList)) {
                        bufferedReader.close();
                        byteArrayInputStream.close();
                        return arrayList;
                    }
                    bufferedReader.close();
                    byteArrayInputStream.close();
                    return null;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th4) {
                            th2.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th7) {
                        th5.addSuppressed(th7);
                    }
                    throw th6;
                }
            }
        } catch (IOException unused) {
            HMSLog.e(f47738a, "getManifestLinesArrary IOException!");
            return null;
        }
    }

    public static boolean b() {
        try {
            if (a(Base64.decode(EMUI10_PK, 0), a(f47743f, "SHA-256"), b(f47740c), "SHA256withRSA")) {
                HMSLog.i(f47738a, "verifyMDMSignatureV2 verify successful!");
                return true;
            }
            HMSLog.i(f47738a, "verifyMDMSignatureV2 verify failure!");
            return false;
        } catch (Exception e12) {
            HMSLog.i(f47738a, "verifyMDMSignatureV2 MDM verify Exception!:" + e12.getMessage());
        }
    }

    public static byte[] b(String str) {
        int i12;
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        int length = str.length();
        if (length % 2 == 0) {
            i12 = length / 2;
        } else {
            i12 = (length / 2) + 1;
        }
        byte[] bArr = new byte[i12];
        for (int i13 = 0; i13 < length; i13 += 2) {
            int i14 = i13 + 1;
            if (i14 < length) {
                bArr[i13 / 2] = (byte) (Character.digit(str.charAt(i14), 16) + (Character.digit(str.charAt(i13), 16) << 4));
            } else {
                bArr[i13 / 2] = (byte) (Character.digit(str.charAt(i13), 16) << 4);
            }
        }
        return bArr;
    }

    @TargetApi(19)
    public static byte[] a(ArrayList<String> arrayList) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, StandardCharsets.UTF_8));
        try {
            try {
                Collections.sort(arrayList);
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    String str = arrayList.get(i12);
                    bufferedWriter.write(str, 0, str.length());
                    bufferedWriter.write("\r\n", 0, 2);
                }
                bufferedWriter.flush();
            } catch (Exception e12) {
                HMSLog.i(f47738a, "getManifestBytesbySorted Exception!" + e12.getMessage());
            }
            return byteArrayOutputStream.toByteArray();
        } finally {
            IOUtils.closeQuietly((OutputStream) byteArrayOutputStream);
            IOUtils.closeQuietly((Writer) bufferedWriter);
        }
    }

    public static boolean a(BufferedReader bufferedReader, ArrayList<String> arrayList) throws IOException {
        String strA = a(bufferedReader);
        boolean z12 = false;
        while (strA != null) {
            if (strA.equals("Name: META-INF/HUAWEI.CER")) {
                String strA2 = a(bufferedReader);
                while (strA2 != null) {
                    if (strA2.startsWith("Name:")) {
                        strA = strA2;
                        break;
                    }
                    strA2 = a(bufferedReader);
                }
                z12 = true;
            }
            if (strA.length() != 0) {
                arrayList.add(strA);
            }
            strA = a(bufferedReader);
        }
        return z12;
    }

    public static String a(BufferedReader bufferedReader) throws IOException {
        int i12;
        if (bufferedReader == null || (i12 = bufferedReader.read()) == -1) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(10);
        while (i12 != -1) {
            char c12 = (char) i12;
            if (c12 == '\n') {
                break;
            }
            if (sb2.length() < 4096) {
                sb2.append(c12);
                i12 = bufferedReader.read();
            } else {
                throw new IOException("cert line is too long!");
            }
        }
        String string = sb2.toString();
        return (string.isEmpty() || !string.endsWith("\r")) ? string : h.b(1, 0, string);
    }

    public static boolean a() {
        try {
            if (a(b("30820122300d06092a864886f70d01010105000382010f003082010a0282010100a3d269348ac59923f65e8111c337605e29a1d1bc54fa96c1445050dd14d8d63b10f9f0230bb87ef348183660bedcabfdec045e235ed96935799fcdb4af5c97717ff3b0954eaf1b723225b3a00f81cbd67ce6dc5a4c07f7741ad3bf1913a480c6e267ab1740f409edd2dc33c8b718a8e30e56d9a93f321723c1d0c9ea62115f996812ceef186954595e39a19b74245542c407f7dddb1d12e6eedcfc0bd7cd945ef7255ad0fc9e796258e0fb5e52a23013d15033a32b4071b65f3f924ae5c5761e22327b4d2ae60f4158a5eb15565ba079de29b81540f5fbb3be101a95357f367fc661d797074ff3826950029c52223e4594673a24a334cae62d63b838ba3df9770203010001"), a(f47743f, "SHA-256"), b(f47739b), "SHA256withRSA")) {
                HMSLog.i(f47738a, "verifyMDMSignatureV1 verify successful!");
                return true;
            }
            HMSLog.i(f47738a, "verifyMDMSignatureV1 verify failure!");
            return false;
        } catch (Exception e12) {
            HMSLog.i(f47738a, "verifyMDMSignatureV1 MDM verify Exception!:" + e12.getMessage());
            return false;
        }
    }

    public static boolean a(byte[] bArr, byte[] bArr2, byte[] bArr3, String str) throws Exception {
        Signature signature = Signature.getInstance(str);
        signature.initVerify(KeyFactory.getInstance(RSAUtils.KEY_ALGORITHM).generatePublic(new X509EncodedKeySpec(bArr)));
        signature.update(bArr2);
        return signature.verify(bArr3);
    }

    @TargetApi(19)
    public static byte[] a(String str, String str2) throws Exception {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        messageDigest.update(str.getBytes(StandardCharsets.UTF_8.name()));
        return messageDigest.digest();
    }

    public static String a(String str) {
        return str != null ? Pattern.compile("\\s*|\t|\r|\n").matcher(str).replaceAll("") : "";
    }
}
