package xs1;

import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.iap.ac.android.rpc.http.impl.HttpUrlTransport;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static void a(int i12, byte[] bArr, byte[] bArr2) {
        for (int i13 = 0; i13 < 4; i13++) {
            bArr[i13 + i12] = bArr2[i13];
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0136 A[Catch: all -> 0x0139, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0139, blocks: (B:10:0x00c0, B:39:0x0136), top: B:58:0x0014 }] */
    public static boolean b(String str, String str2, byte[] bArr) {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        Throwable th2;
        InputStream inputStream2;
        Closeable closeable;
        l7.a.b("Uploading to " + str2);
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
                try {
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(60000);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setUseCaches(false);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("------------izQ290kHh6g3Yn2IeyJCoc\r\n");
                    sb2.append("Content-Disposition: form-data; name=\"file\";");
                    sb2.append(" filename=\"");
                    sb2.append(str);
                    sb2.append("\"\r\n");
                    sb2.append("Content-Type: application/octet-stream\r\n");
                    sb2.append("\r\n");
                    int length = sb2.length() + 40 + bArr.length;
                    httpURLConnection.setRequestProperty(HttpUrlTransport.HEADER_CONTENT_TYPE, "multipart/form-data; boundary=----------izQ290kHh6g3Yn2IeyJCoc");
                    httpURLConnection.setRequestProperty("Content-Disposition", "form-data; name=\"file\"; filename=" + str);
                    httpURLConnection.setRequestProperty("Content-Length", String.valueOf(length));
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(sb2.toString().getBytes());
                        outputStream.write(bArr);
                        outputStream.write("\r\n------------izQ290kHh6g3Yn2IeyJCoc--\r\n".getBytes());
                        int responseCode = httpURLConnection.getResponseCode();
                        l7.a.d("Response code: " + responseCode);
                        if (responseCode != 200) {
                            f.f(outputStream);
                        } else {
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArr2 = new byte[1024];
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(inputStream.available());
                                while (true) {
                                    try {
                                        int i12 = inputStream.read(bArr2);
                                        if (i12 == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr2, 0, i12);
                                    } catch (Throwable th3) {
                                        th2 = th3;
                                        closeable = byteArrayOutputStream;
                                        inputStream2 = outputStream;
                                        try {
                                            f.h(true, th2);
                                            f.f(inputStream2);
                                            f.f(inputStream);
                                            f.f(closeable);
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                            return false;
                                        } catch (Throwable th4) {
                                            f.f(inputStream2);
                                            f.f(inputStream);
                                            f.f(closeable);
                                            if (httpURLConnection != null) {
                                                try {
                                                    httpURLConnection.disconnect();
                                                } catch (Throwable unused) {
                                                }
                                            }
                                            throw th4;
                                        }
                                    }
                                }
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                if (byteArray != null) {
                                    l7.a.d("Log upload response: " + new String(byteArray));
                                    f.f(outputStream);
                                    f.f(inputStream);
                                    f.f(byteArrayOutputStream);
                                    try {
                                        httpURLConnection.disconnect();
                                    } catch (Throwable unused2) {
                                    }
                                    return true;
                                }
                                f.f(outputStream);
                                f.f(inputStream);
                                f.f(byteArrayOutputStream);
                            } catch (Throwable th5) {
                                closeable = null;
                                th2 = th5;
                                inputStream2 = outputStream;
                            }
                        }
                        httpURLConnection.disconnect();
                        return false;
                    } catch (Throwable th6) {
                        closeable = null;
                        th2 = th6;
                        inputStream = null;
                        inputStream2 = outputStream;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    inputStream = null;
                    InputStream inputStream3 = inputStream;
                    th2 = th;
                    inputStream2 = inputStream3;
                    closeable = inputStream3;
                    f.h(true, th2);
                    f.f(inputStream2);
                    f.f(inputStream);
                    f.f(closeable);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return false;
                }
            } catch (Throwable th8) {
                th = th8;
                httpURLConnection = null;
                inputStream = null;
            }
        } catch (Throwable unused3) {
        }
    }

    public static byte[] c(File file) throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArr;
        BufferedInputStream bufferedInputStream = null;
        byte[] bArr2 = null;
        bufferedInputStream = null;
        BufferedInputStream bufferedInputStream2 = null;
        bufferedInputStream = null;
        try {
            if (!file.isFile()) {
                return null;
            }
            try {
                int length = (int) file.length();
                fileInputStream = new FileInputStream(file);
                try {
                    BufferedInputStream bufferedInputStream3 = new BufferedInputStream(fileInputStream);
                    try {
                        bArr2 = new byte[length];
                        int i12 = 0;
                        while (i12 < length) {
                            int i13 = bufferedInputStream3.read(bArr2, i12, length - i12);
                            if (-1 == i13) {
                                break;
                            }
                            i12 += i13;
                        }
                        f.f(bufferedInputStream3);
                        f.f(fileInputStream);
                        return bArr2;
                    } catch (Exception e12) {
                        e = e12;
                        byte[] bArr3 = bArr2;
                        bufferedInputStream2 = bufferedInputStream3;
                        bArr = bArr3;
                        f.h(true, e);
                        f.f(bufferedInputStream2);
                        f.f(fileInputStream);
                        return bArr;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream = bufferedInputStream3;
                        f.f(bufferedInputStream);
                        f.f(fileInputStream);
                        throw th;
                    }
                } catch (Exception e13) {
                    e = e13;
                    bArr = null;
                }
            } catch (Exception e14) {
                e = e14;
                bArr = null;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    public static byte[] d(String str, byte[] bArr) {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        ?? outputStream;
        ?? byteArrayOutputStream;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setReadTimeout(5000);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setRequestProperty(HttpUrlTransport.HEADER_CONTENT_TYPE, HttpUrlTransport.DEFAULT_CONTENT_TYPE);
                    httpURLConnection.setRequestProperty("Content-Length", String.valueOf(bArr.length));
                    outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(bArr);
                        if (httpURLConnection.getResponseCode() != 200) {
                            f.f(outputStream);
                            httpURLConnection.disconnect();
                            return null;
                        }
                        inputStream = httpURLConnection.getInputStream();
                        try {
                            byte[] bArr2 = new byte[1024];
                            byteArrayOutputStream = new ByteArrayOutputStream(inputStream.available());
                            while (true) {
                                try {
                                    int i12 = inputStream.read(bArr2);
                                    if (i12 == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr2, 0, i12);
                                } catch (Throwable unused) {
                                }
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            f.f(outputStream);
                            f.f(inputStream);
                            f.f(byteArrayOutputStream);
                            try {
                                httpURLConnection.disconnect();
                            } catch (Throwable unused2) {
                            }
                            return byteArray;
                        } catch (Throwable unused3) {
                            byteArrayOutputStream = 0;
                        }
                    } catch (Throwable unused4) {
                        inputStream = null;
                        byteArrayOutputStream = 0;
                    }
                } catch (Throwable unused5) {
                    inputStream = null;
                    outputStream = inputStream;
                    byteArrayOutputStream = outputStream;
                }
            } catch (Throwable unused6) {
                httpURLConnection = null;
                inputStream = null;
            }
            f.f(outputStream);
            f.f(inputStream);
            f.f(byteArrayOutputStream);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        } catch (Throwable unused7) {
        }
        return null;
    }

    public static byte[] e(byte[] bArr, byte[] bArr2, boolean z12, boolean z13) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(z12 ? 1 : 2, secretKeySpec, ivParameterSpec);
        if (!z12) {
            return cipher.doFinal(bArr);
        }
        if (!z13) {
            byte[] bArr3 = new byte[bArr.length + 16];
            int length = bArr.length;
            bArr3[0] = (byte) (length & CommonSearchBar.STROKE_ALPHA_OPAQUE);
            bArr3[1] = (byte) ((length >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
            bArr3[2] = (byte) ((length >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
            bArr3[3] = (byte) ((length >> 24) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
            for (int i12 = 4; i12 < 16; i12++) {
                bArr3[i12] = 0;
            }
            System.arraycopy(bArr, 0, bArr3, 16, bArr.length);
            bArr = bArr3;
        }
        return cipher.doFinal(bArr);
    }
}
