package el;

import android.text.TextUtils;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.google.android.play.core.splitinstall.internal.d0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.GZIPInputStream;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static c f13234a;

    static {
        System.setProperty("http.keepAlive", "true");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0188  */
    /* JADX WARN: Code duplicated, block: B:102:0x018b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x018d  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ab A[Catch: all -> 0x01af, Exception -> 0x01b3, LOOP:1: B:198:0x01a5->B:110:0x01ab, LOOP_END, TryCatch #1 {Exception -> 0x01b3, blocks: (B:108:0x01a5, B:110:0x01ab, B:115:0x01b5), top: B:198:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0202 A[Catch: IOException -> 0x01d0, TRY_ENTER, TRY_LEAVE, TryCatch #19 {IOException -> 0x01d0, blocks: (B:124:0x01cc, B:153:0x0202), top: B:218:0x0192 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x022b  */
    /* JADX WARN: Code duplicated, block: B:200:0x01ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x01f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x020e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0222 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0236 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x0218 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x01b5 A[EDGE_INSN: B:253:0x01b5->B:115:0x01b5 BREAK  A[LOOP:1: B:198:0x01a5->B:110:0x01ab], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x015a  */
    /* JADX WARN: Code duplicated, block: B:96:0x017b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0185  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    public static b a(String str, String str2, byte[] bArr) throws Throwable {
        DataOutputStream dataOutputStream;
        byte[] byteArray;
        boolean z10;
        int length;
        ByteArrayInputStream byteArrayInputStream;
        GZIPInputStream gZIPInputStream;
        ?? byteArrayOutputStream;
        byte[] bArr2;
        int i10;
        DataInputStream dataInputStream;
        byte[] bArrDigest;
        String strA;
        b bVar = new b();
        int i11 = -1;
        bVar.f13232a = -1;
        try {
            bl.b.f4557m.getClass();
            URL url = new URL(str2);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            if (httpURLConnection instanceof HttpsURLConnection) {
                if (f13234a == null && !TextUtils.isEmpty(url.getHost())) {
                    String host = url.getHost();
                    c cVar = new c();
                    cVar.f13233a = host;
                    f13234a = cVar;
                }
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(f13234a);
            }
            if (httpURLConnection != null) {
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(60000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                if (!TextUtils.isEmpty(str)) {
                    httpURLConnection.setRequestProperty("x-k", str);
                }
                DataOutputStream dataOutputStream2 = null;
                byteArray = null;
                byteArray = null;
                ?? r6 = 0;
                 = 0;
                 = 0;
                ?? r10 = 0;
                byte[] byteArray2 = null;
                DataOutputStream dataOutputStream3 = null;
                DataOutputStream dataOutputStream4 = null;
                try {
                    gl.a aVar = new gl.a();
                    aVar.f13627b = null;
                    aVar.f13626a = str;
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                        messageDigest.update(bArr);
                        bArrDigest = messageDigest.digest();
                    } catch (NoSuchAlgorithmException e10) {
                        e10.printStackTrace();
                        bArrDigest = null;
                    }
                    String strA2 = bArrDigest != null ? hl.d.a(bArrDigest) : "0000000000000000";
                    if (aVar.f13626a == null || strA2 == null) {
                        strA = null;
                    } else {
                        try {
                            byte[] bArrA = aVar.a();
                            byte[] bytes = strA2.getBytes();
                            Mac mac = Mac.getInstance("HmacSHA1");
                            mac.init(new SecretKeySpec(bArrA, mac.getAlgorithm()));
                            strA = hl.d.a(mac.doFinal(bytes));
                        } catch (Exception unused) {
                            strA = CodeInputView.EMPTY_TEXT;
                        }
                    }
                    httpURLConnection.setRequestProperty("x-s", strA);
                    httpURLConnection.setRequestProperty("x-t", Log.DEFAULT_PRIORITY);
                } catch (Throwable th2) {
                    th2.toString();
                }
                System.currentTimeMillis();
                try {
                    try {
                        try {
                            httpURLConnection.connect();
                            if (bArr.length > 0) {
                                dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                                try {
                                    dataOutputStream.write(bArr);
                                    dataOutputStream.flush();
                                } catch (SSLHandshakeException e11) {
                                    e = e11;
                                    dataOutputStream4 = dataOutputStream;
                                    e.toString();
                                    System.currentTimeMillis();
                                    if (dataOutputStream4 != null) {
                                        dataOutputStream4.close();
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    dataOutputStream2 = dataOutputStream;
                                    e.toString();
                                    System.currentTimeMillis();
                                    if (dataOutputStream2 != null) {
                                        dataOutputStream2.close();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    dataOutputStream3 = dataOutputStream;
                                    if (dataOutputStream3 != null) {
                                        try {
                                            dataOutputStream3.close();
                                        } catch (IOException e13) {
                                            e13.toString();
                                        }
                                    }
                                    throw th;
                                }
                            } else {
                                dataOutputStream = null;
                            }
                            if (dataOutputStream != null) {
                                try {
                                    dataOutputStream.close();
                                } catch (IOException e14) {
                                    e14.toString();
                                }
                            }
                            System.currentTimeMillis();
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                try {
                                    try {
                                        dataInputStream = new DataInputStream(httpURLConnection.getInputStream());
                                        try {
                                            byte[] bArr3 = new byte[2048];
                                            while (true) {
                                                int i12 = dataInputStream.read(bArr3, 0, 2048);
                                                if (i12 == -1) {
                                                    break;
                                                }
                                                byteArrayOutputStream2.write(bArr3, 0, i12);
                                            }
                                            dataInputStream.close();
                                        } catch (IOException e15) {
                                            e = e15;
                                            e.toString();
                                            if (dataInputStream != null) {
                                                dataInputStream.close();
                                            } else if (byteArrayOutputStream2.size() > 0) {
                                                byteArray = byteArrayOutputStream2.toByteArray();
                                                if (byteArray != null) {
                                                    z10 = 1 == (byteArray[5] & 1);
                                                    int iC = d0.c(8, 4, byteArray);
                                                    if (byteArray.length - 12 >= 0) {
                                                        length = byteArray.length - 12;
                                                    } else {
                                                        length = 0;
                                                    }
                                                    if (length > 0) {
                                                        if (z10) {
                                                            byte[] bArr4 = new byte[length];
                                                            System.arraycopy(byteArray, 12, bArr4, 0, length);
                                                            try {
                                                                try {
                                                                    byteArrayInputStream = new ByteArrayInputStream(bArr4);
                                                                    try {
                                                                        gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                                                        try {
                                                                            bArr2 = new byte[1024];
                                                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                                                            while (true) {
                                                                                try {
                                                                                    try {
                                                                                        i10 = gZIPInputStream.read(bArr2, 0, 1024);
                                                                                        if (i10 != -1) {
                                                                                            break;
                                                                                        }
                                                                                        byteArrayOutputStream.write(bArr2, 0, i10);
                                                                                    } catch (Exception e16) {
                                                                                        e = e16;
                                                                                        byteArrayOutputStream = byteArrayOutputStream;
                                                                                        e.printStackTrace();
                                                                                        if (byteArrayOutputStream != 0) {
                                                                                            try {
                                                                                                byteArrayOutputStream.close();
                                                                                            } catch (Exception e17) {
                                                                                                e17.printStackTrace();
                                                                                            }
                                                                                        }
                                                                                        if (gZIPInputStream != null) {
                                                                                            try {
                                                                                                gZIPInputStream.close();
                                                                                            } catch (IOException e18) {
                                                                                                e18.printStackTrace();
                                                                                            }
                                                                                        }
                                                                                        if (byteArrayInputStream != null) {
                                                                                            byteArrayInputStream.close();
                                                                                        }
                                                                                        new String(byteArray2, 0, byteArray2.length);
                                                                                        i11 = iC;
                                                                                        bVar.f13232a = i11;
                                                                                        return bVar;
                                                                                    }
                                                                                } catch (Throwable th4) {
                                                                                    th = th4;
                                                                                    r10 = byteArrayOutputStream;
                                                                                    if (r10 != 0) {
                                                                                        try {
                                                                                            r10.close();
                                                                                        } catch (Exception e19) {
                                                                                            e19.printStackTrace();
                                                                                        }
                                                                                    }
                                                                                    if (gZIPInputStream != null) {
                                                                                        try {
                                                                                            gZIPInputStream.close();
                                                                                        } catch (IOException e20) {
                                                                                            e20.printStackTrace();
                                                                                        }
                                                                                    }
                                                                                    if (byteArrayInputStream != null) {
                                                                                        throw th;
                                                                                    }
                                                                                    try {
                                                                                        byteArrayInputStream.close();
                                                                                        throw th;
                                                                                    } catch (IOException e21) {
                                                                                        e21.printStackTrace();
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                            }
                                                                            byteArrayOutputStream.flush();
                                                                            byteArray2 = byteArrayOutputStream.toByteArray();
                                                                            try {
                                                                                byteArrayOutputStream.close();
                                                                            } catch (Exception e22) {
                                                                                e22.printStackTrace();
                                                                            }
                                                                            try {
                                                                                gZIPInputStream.close();
                                                                            } catch (IOException e23) {
                                                                                e23.printStackTrace();
                                                                            }
                                                                            byteArrayInputStream.close();
                                                                        } catch (Exception e24) {
                                                                            e = e24;
                                                                            byteArrayOutputStream = 0;
                                                                        } catch (Throwable th5) {
                                                                            th = th5;
                                                                            if (r10 != 0) {
                                                                                r10.close();
                                                                            }
                                                                            if (gZIPInputStream != null) {
                                                                                gZIPInputStream.close();
                                                                            }
                                                                            if (byteArrayInputStream != null) {
                                                                                throw th;
                                                                            }
                                                                            byteArrayInputStream.close();
                                                                            throw th;
                                                                        }
                                                                    } catch (Exception e25) {
                                                                        e = e25;
                                                                        gZIPInputStream = null;
                                                                        byteArrayOutputStream = gZIPInputStream;
                                                                        e.printStackTrace();
                                                                        if (byteArrayOutputStream != 0) {
                                                                            byteArrayOutputStream.close();
                                                                        }
                                                                        if (gZIPInputStream != null) {
                                                                            gZIPInputStream.close();
                                                                        }
                                                                        if (byteArrayInputStream != null) {
                                                                            byteArrayInputStream.close();
                                                                        }
                                                                        new String(byteArray2, 0, byteArray2.length);
                                                                        i11 = iC;
                                                                        bVar.f13232a = i11;
                                                                        return bVar;
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        gZIPInputStream = null;
                                                                    }
                                                                } catch (IOException e26) {
                                                                    e26.printStackTrace();
                                                                }
                                                            } catch (Exception e27) {
                                                                e = e27;
                                                                byteArrayInputStream = null;
                                                                gZIPInputStream = null;
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                byteArrayInputStream = null;
                                                                gZIPInputStream = null;
                                                            }
                                                            new String(byteArray2, 0, byteArray2.length);
                                                        } else {
                                                            new String(byteArray, 12, length);
                                                        }
                                                    }
                                                    i11 = iC;
                                                }
                                                bVar.f13232a = i11;
                                            }
                                            return bVar;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        r6 = bArr;
                                        if (r6 != 0) {
                                            try {
                                                r6.close();
                                            } catch (Exception e28) {
                                                e28.toString();
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (IOException e29) {
                                    e = e29;
                                    dataInputStream = null;
                                } catch (Throwable th9) {
                                    th = th9;
                                    if (r6 != 0) {
                                        r6.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception e30) {
                                e30.toString();
                            }
                            if (byteArrayOutputStream2.size() > 0) {
                                byteArray = byteArrayOutputStream2.toByteArray();
                                if (byteArray != null && byteArray.length >= 12 && d0.c(1, 3, byteArray) + 8 == byteArray.length) {
                                    if (1 == (byteArray[5] & 1)) {
                                    }
                                    int iC2 = d0.c(8, 4, byteArray);
                                    if (byteArray.length - 12 >= 0) {
                                        length = byteArray.length - 12;
                                    } else {
                                        length = 0;
                                    }
                                    if (length > 0) {
                                        if (z10) {
                                            byte[] bArr5 = new byte[length];
                                            System.arraycopy(byteArray, 12, bArr5, 0, length);
                                            byteArrayInputStream = new ByteArrayInputStream(bArr5);
                                            gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                            bArr2 = new byte[1024];
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            while (true) {
                                                i10 = gZIPInputStream.read(bArr2, 0, 1024);
                                                if (i10 != -1) {
                                                    break;
                                                    break;
                                                }
                                                byteArrayOutputStream.write(bArr2, 0, i10);
                                            }
                                            byteArrayOutputStream.flush();
                                            byteArray2 = byteArrayOutputStream.toByteArray();
                                            byteArrayOutputStream.close();
                                            gZIPInputStream.close();
                                            byteArrayInputStream.close();
                                            new String(byteArray2, 0, byteArray2.length);
                                        } else {
                                            new String(byteArray, 12, length);
                                        }
                                    }
                                    i11 = iC2;
                                }
                                bVar.f13232a = i11;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                        }
                    } catch (SSLHandshakeException e31) {
                        e = e31;
                    } catch (Exception e32) {
                        e = e32;
                    }
                } catch (IOException e33) {
                    e33.toString();
                }
            }
        } catch (MalformedURLException | ProtocolException | IOException unused2) {
        }
        return bVar;
    }

    public static b b(String str, byte[] bArr) {
        return a(bl.b.f4557m.f4560c, "https://" + str + "/upload", bArr);
    }
}
