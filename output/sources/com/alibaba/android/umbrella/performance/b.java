package com.alibaba.android.umbrella.performance;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import pl1.j;
import pl1.u;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile u f11394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f11395b = new b();

    public static boolean c(a aVar) {
        d dVar;
        HashMap map;
        String str = aVar.f11385b;
        if (!TextUtils.isEmpty(str) && (dVar = aVar.f11390g) != null && !TextUtils.isEmpty(dVar.f11405a)) {
            c cVarB = c.b();
            cVarB.getClass();
            if (!TextUtils.isEmpty(str) && (map = (HashMap) cVarB.f11397a) != null && map.containsKey(str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(a aVar) {
        HashMap map;
        String str = aVar.f11385b;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        c cVarB = c.b();
        cVarB.getClass();
        return TextUtils.isEmpty(str) || (map = (HashMap) cVarB.f11397a) == null || !map.containsKey(str);
    }

    public synchronized void a(Context context, String str) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        int length;
        int length2;
        try {
            if (f11394a == null) {
                f11394a = new u(context);
            }
            if (TextUtils.isEmpty(str)) {
                f11394a.a("key_push_token");
            } else {
                String strC = j.c(context, context.getPackageName());
                byte[] bArrI = j.i("EA23F5B8C7577CDC744ABD1C6D7E143D5123F8F282BF4E7853C1EC86BD2EDD22");
                byte[] bArrI2 = j.i(strC);
                try {
                    bArr = new byte[32];
                    new SecureRandom().nextBytes(bArr);
                } catch (Exception unused) {
                    bArr = new byte[0];
                }
                byte[] bArrH = j.h(-4, bArrI);
                byte[] bArr4 = null;
                if (bArrH == null || bArrI2.length != (length2 = bArrH.length)) {
                    bArr2 = null;
                } else {
                    bArr2 = new byte[length2];
                    for (int i12 = 0; i12 < length2; i12++) {
                        bArr2[i12] = (byte) (bArrH[i12] ^ bArrI2[i12]);
                    }
                }
                byte[] bArrH2 = j.h(6, bArr2);
                if (bArrH2 != null && bArr.length == (length = bArrH2.length)) {
                    bArr4 = new byte[length];
                    for (int i13 = 0; i13 < length; i13++) {
                        bArr4[i13] = (byte) (bArrH2[i13] ^ bArr[i13]);
                    }
                }
                String strEncodeToString = Base64.encodeToString(bArr4, 0);
                boolean zB = f11394a.b("key_aes_gcm", strEncodeToString);
                byte[] bArrDecode = Base64.decode(strEncodeToString, 0);
                String str2 = "";
                if (!TextUtils.isEmpty(str) && bArrDecode != null && bArrDecode.length >= 16) {
                    try {
                        try {
                            bArr3 = new byte[12];
                            new SecureRandom().nextBytes(bArr3);
                        } catch (Exception unused2) {
                            bArr3 = new byte[0];
                        }
                        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode, "AES");
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArr3));
                        byte[] bArrDoFinal = cipher.doFinal(bytes);
                        if (bArrDoFinal != null && bArrDoFinal.length != 0) {
                            str2 = j.d(bArr3) + j.d(bArrDoFinal);
                        }
                    } catch (GeneralSecurityException e12) {
                        e12.getMessage();
                    }
                }
                if (zB && !TextUtils.isEmpty(str2)) {
                    f11394a.b("key_push_token", str2);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized String b(Context context) {
        String str;
        try {
            if (f11394a == null) {
                f11394a = new u(context);
            }
            str = "";
            SharedPreferences sharedPreferences = f11394a.f65868a;
            if (sharedPreferences != null && sharedPreferences.contains("key_push_token")) {
                SharedPreferences sharedPreferences2 = f11394a.f65868a;
                if (sharedPreferences2 == null || !sharedPreferences2.contains("key_aes_gcm")) {
                    f11394a.a("key_push_token");
                } else {
                    SharedPreferences sharedPreferences3 = f11394a.f65868a;
                    String string = sharedPreferences3 != null ? sharedPreferences3.getString("key_push_token", "") : "";
                    SharedPreferences sharedPreferences4 = f11394a.f65868a;
                    byte[] bArrDecode = Base64.decode(sharedPreferences4 != null ? sharedPreferences4.getString("key_aes_gcm", "") : "", 0);
                    String str2 = "";
                    if (!TextUtils.isEmpty(string) && bArrDecode != null && bArrDecode.length >= 16) {
                        try {
                            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode, "AES");
                            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                            String strSubstring = string.substring(0, 24);
                            String strSubstring2 = string.substring(24);
                            if (!TextUtils.isEmpty(strSubstring) && !TextUtils.isEmpty(strSubstring2)) {
                                cipher.init(2, secretKeySpec, new GCMParameterSpec(128, j.i(strSubstring)));
                                str2 = new String(cipher.doFinal(j.i(strSubstring2)), StandardCharsets.UTF_8);
                            }
                        } catch (Exception e12) {
                            e12.getMessage();
                        }
                    }
                    if (TextUtils.isEmpty(str2)) {
                        f11394a.a("key_aes_gcm");
                        f11394a.a("key_push_token");
                    } else {
                        str = str2;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return str;
    }
}
