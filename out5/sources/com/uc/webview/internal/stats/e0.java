package com.uc.webview.internal.stats;

import com.uc.webview.base.Log;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e0 {
    public static byte[] a(ArrayList arrayList) {
        b0 b0Var = new b0();
        HashMap map = new HashMap();
        v.a.getClass();
        z.a(map);
        for (Map.Entry entry : map.entrySet()) {
            b0Var.a((String) entry.getKey(), (String) entry.getValue());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            b0Var.a.append("\n");
            b0 b0VarA = b0Var.a("lt", "ev").a("ct", "corepv").a("ev_ac", mVar.a);
            for (Map.Entry entry2 : mVar.b.entrySet()) {
                b0VarA.a((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        b0Var.a.append("\n");
        b0Var.a("stat_size", String.valueOf(b0Var.a.toString().getBytes().length));
        b0Var.a.getClass();
        int i = Log.c;
        return b0Var.a.toString().getBytes();
    }

    public static byte[] b(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    com.uc.webview.base.io.h.a(gZIPOutputStream);
                    com.uc.webview.base.io.h.a(byteArrayOutputStream);
                    return byteArray;
                } catch (Throwable th) {
                    th = th;
                    try {
                        Log.d("e0", "zip failed", th);
                        return null;
                    } finally {
                        com.uc.webview.base.io.h.a(gZIPOutputStream);
                        com.uc.webview.base.io.h.a(byteArrayOutputStream);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        }
    }

    public static byte[] a(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(com.uc.webview.base.c.a, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, ivParameterSpec);
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 16];
        bArr2[0] = (byte) (length & 255);
        bArr2[1] = (byte) ((length >> 8) & 255);
        bArr2[2] = (byte) ((length >> 16) & 255);
        bArr2[3] = (byte) ((length >> 24) & 255);
        for (int i = 4; i < 16; i++) {
            bArr2[i] = 0;
        }
        System.arraycopy(bArr, 0, bArr2, 16, length);
        return cipher.doFinal(bArr2);
    }

    public static boolean a(String str, byte[] bArr) {
        InputStream inputStream;
        OutputStream outputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            int length = bArr.length;
            int i = Log.c;
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setReadTimeout(5000);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty("Content-Length", String.valueOf(bArr.length));
            outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bArr);
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 200) {
                    Log.w("e0", "upload response error:" + responseCode);
                    com.uc.webview.base.io.h.a(outputStream);
                    return false;
                }
                InputStream inputStream2 = httpURLConnection.getInputStream();
                try {
                    byte[] bArr2 = new byte[1024];
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(inputStream2.available());
                    while (true) {
                        try {
                            int i2 = inputStream2.read(bArr2);
                            if (i2 == -1) {
                                break;
                            }
                            byteArrayOutputStream2.write(bArr2, 0, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            try {
                                Log.e("e0", "uploadInternal failed", th);
                            } finally {
                                com.uc.webview.base.io.h.a(outputStream);
                                com.uc.webview.base.io.h.a(inputStream2);
                                com.uc.webview.base.io.h.a(byteArrayOutputStream);
                            }
                        }
                    }
                    String str2 = new String(byteArrayOutputStream2.toByteArray());
                    Log.i("e0", "upload response:" + str2);
                    if (str2.contains("retcode=0")) {
                        com.uc.webview.base.io.h.a(outputStream);
                        com.uc.webview.base.io.h.a(inputStream2);
                        com.uc.webview.base.io.h.a(byteArrayOutputStream2);
                        return true;
                    }
                    com.uc.webview.base.io.h.a(outputStream);
                    com.uc.webview.base.io.h.a(inputStream2);
                    com.uc.webview.base.io.h.a(byteArrayOutputStream2);
                    return false;
                } catch (Throwable th3) {
                    inputStream = inputStream2;
                    th = th3;
                    InputStream inputStream3 = inputStream;
                    th = th;
                    inputStream2 = inputStream3;
                    Log.e("e0", "uploadInternal failed", th);
                    return false;
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
            }
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
            outputStream = null;
        }
    }
}
