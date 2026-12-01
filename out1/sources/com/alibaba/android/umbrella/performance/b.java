package com.alibaba.android.umbrella.performance;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.global.verifysdk.widget.CodeInputView;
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
    public static volatile u f9287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f9288b = new b();

    public static boolean c(a aVar) {
        d dVar;
        HashMap map;
        String str = aVar.f9278b;
        if (!TextUtils.isEmpty(str) && (dVar = aVar.f9283g) != null && !TextUtils.isEmpty(dVar.f9298a)) {
            c cVarB = c.b();
            cVarB.getClass();
            if (!TextUtils.isEmpty(str) && (map = (HashMap) cVarB.f9290a) != null && map.containsKey(str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(a aVar) {
        HashMap map;
        String str = aVar.f9278b;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        c cVarB = c.b();
        cVarB.getClass();
        return TextUtils.isEmpty(str) || (map = (HashMap) cVarB.f9290a) == null || !map.containsKey(str);
    }

    public synchronized void a(Context context, String str) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        int length;
        int length2;
        try {
            if (f9287a == null) {
                f9287a = new u(context);
            }
            if (TextUtils.isEmpty(str)) {
                f9287a.a("key_push_token");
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
                    for (int i10 = 0; i10 < length2; i10++) {
                        bArr2[i10] = (byte) (bArrH[i10] ^ bArrI2[i10]);
                    }
                }
                byte[] bArrH2 = j.h(6, bArr2);
                if (bArrH2 != null && bArr.length == (length = bArrH2.length)) {
                    bArr4 = new byte[length];
                    for (int i11 = 0; i11 < length; i11++) {
                        bArr4[i11] = (byte) (bArrH2[i11] ^ bArr[i11]);
                    }
                }
                String strEncodeToString = Base64.encodeToString(bArr4, 0);
                boolean zB = f9287a.b("key_aes_gcm", strEncodeToString);
                byte[] bArrDecode = Base64.decode(strEncodeToString, 0);
                String str2 = CodeInputView.EMPTY_TEXT;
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
                    } catch (GeneralSecurityException e10) {
                        e10.getMessage();
                    }
                }
                if (zB && !TextUtils.isEmpty(str2)) {
                    f9287a.b("key_push_token", str2);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized String b(Context context) {
        String str;
        try {
            if (f9287a == null) {
                f9287a = new u(context);
            }
            str = CodeInputView.EMPTY_TEXT;
            SharedPreferences sharedPreferences = f9287a.a;
            if (sharedPreferences != null && sharedPreferences.contains("key_push_token")) {
                SharedPreferences sharedPreferences2 = f9287a.a;
                if (sharedPreferences2 == null || !sharedPreferences2.contains("key_aes_gcm")) {
                    f9287a.a("key_push_token");
                } else {
                    SharedPreferences sharedPreferences3 = f9287a.a;
                    String string = sharedPreferences3 != null ? sharedPreferences3.getString("key_push_token", CodeInputView.EMPTY_TEXT) : CodeInputView.EMPTY_TEXT;
                    SharedPreferences sharedPreferences4 = f9287a.a;
                    byte[] bArrDecode = Base64.decode(sharedPreferences4 != null ? sharedPreferences4.getString("key_aes_gcm", CodeInputView.EMPTY_TEXT) : CodeInputView.EMPTY_TEXT, 0);
                    String str2 = CodeInputView.EMPTY_TEXT;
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
                        } catch (Exception e10) {
                            e10.getMessage();
                        }
                    }
                    if (TextUtils.isEmpty(str2)) {
                        f9287a.a("key_aes_gcm");
                        f9287a.a("key_push_token");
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
