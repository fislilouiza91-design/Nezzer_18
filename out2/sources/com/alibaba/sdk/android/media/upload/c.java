package com.alibaba.sdk.android.media.upload;

import android.content.SharedPreferences;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import java.util.HashMap;
import ol.k;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    public static HashMap a;
    public static k b;

    public static final class a {
        public final String a;
        public final String b;
        public final long c;

        public a(String str, String str2, long j) {
            this.a = str;
            this.b = str2;
            this.c = j;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:4:0x0005, B:6:0x000f, B:8:0x001e, B:11:0x0026, B:20:0x0042, B:13:0x0034, B:15:0x003a, B:16:0x003e), top: B:24:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x003a A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:4:0x0005, B:6:0x000f, B:8:0x001e, B:11:0x0026, B:20:0x0042, B:13:0x0034, B:15:0x003a, B:16:0x003e), top: B:24:0x0005 }] */
    public static boolean a(j jVar) {
        ml.b bVarD;
        String str = jVar.e;
        synchronized (c.class) {
            try {
                a aVarB = (a) a.get(str);
                if (aVarB == null && (aVarB = b(str, b.a.getString(str, null))) != null) {
                    a.put(str, aVarB);
                }
                if (aVarB == null) {
                    bVarD = d(str);
                    if (bVarD != null) {
                        jVar.g(bVarD, true);
                        return false;
                    }
                } else if (aVarB.c < System.currentTimeMillis() + 1800000) {
                    bVarD = d(str);
                    if (bVarD != null) {
                        jVar.g(bVarD, true);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static a b(String str, String str2) {
        if (iu1.b.d(str2)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            return new a(str, jSONObject.getString(INoCaptchaComponent.token), jSONObject.getLong("expiration"));
        } catch (Exception e) {
            ol.g.b(e);
            return null;
        }
    }

    public static boolean c(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            e(new a(str, jSONObject.getString(INoCaptchaComponent.token), jSONObject.getLong("expiration")));
            return true;
        } catch (JSONException e) {
            ol.g.b(e);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00db  */
    /* JADX WARN: Code duplicated, block: B:38:0x00df  */
    public static ml.b d(String str) throws Throwable {
        String str2;
        String str3;
        int i;
        ml.b bVar;
        String str4;
        String str5;
        int i2;
        String strD = android.taobao.windvane.cache.d.d();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ml.b bVar2 = null;
        long jCurrentTimeMillis2 = 0;
        try {
            HashMap map = new HashMap();
            map.put("X-Media-Session-Id", strD);
            ol.j jVarF = ml.c.f(str, map);
            jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jVarF != null) {
                String strA = jVarF.a();
                String strC = ol.j.c(strA);
                try {
                    bVar = (jVarF.b() && c(str, strA)) ? null : new ml.b(jVarF.a, strA);
                    str4 = strC;
                } catch (Exception e) {
                    e = e;
                    str2 = strC;
                    try {
                        ml.b bVar3 = new ml.b(e.getMessage());
                        try {
                            ol.g.b(e);
                            bVar3.toString();
                            nl.a aVar = new nl.a(INoCaptchaComponent.token);
                            aVar.b(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), 20101, "RequestToken fail", Long.valueOf(jCurrentTimeMillis), strD);
                            aVar.a("namespace", str);
                            aVar.a("requestId", str2);
                            android.taobao.windvane.cache.d.c(aVar);
                            return bVar3;
                        } catch (Throwable th) {
                            th = th;
                            bVar2 = bVar3;
                            if (bVar2 == null) {
                                str3 = "RequestToken success";
                                i = 20100;
                            } else {
                                bVar2.toString();
                                str3 = "RequestToken fail";
                                i = 20101;
                            }
                            nl.a aVar2 = new nl.a(INoCaptchaComponent.token);
                            aVar2.b(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Integer.valueOf(i), str3, Long.valueOf(jCurrentTimeMillis), strD);
                            aVar2.a("namespace", str);
                            aVar2.a("requestId", str2);
                            android.taobao.windvane.cache.d.c(aVar2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    jCurrentTimeMillis = jCurrentTimeMillis;
                    str2 = strC;
                    if (bVar2 == null) {
                        str3 = "RequestToken success";
                        i = 20100;
                    } else {
                        bVar2.toString();
                        str3 = "RequestToken fail";
                        i = 20101;
                    }
                    nl.a aVar3 = new nl.a(INoCaptchaComponent.token);
                    aVar3.b(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Integer.valueOf(i), str3, Long.valueOf(jCurrentTimeMillis), strD);
                    aVar3.a("namespace", str);
                    aVar3.a("requestId", str2);
                    android.taobao.windvane.cache.d.c(aVar3);
                    throw th;
                }
            } else {
                bVar = null;
                str4 = null;
            }
            if (bVar == null) {
                str5 = "RequestToken success";
                i2 = 20100;
            } else {
                bVar.toString();
                str5 = "RequestToken fail";
                i2 = 20101;
            }
            nl.a aVar4 = new nl.a(INoCaptchaComponent.token);
            aVar4.b(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Integer.valueOf(i2), str5, Long.valueOf(jCurrentTimeMillis), strD);
            aVar4.a("namespace", str);
            aVar4.a("requestId", str4);
            android.taobao.windvane.cache.d.c(aVar4);
            return bVar;
        } catch (Exception e2) {
            e = e2;
            str2 = null;
        } catch (Throwable th4) {
            th = th4;
            jCurrentTimeMillis = jCurrentTimeMillis;
            str2 = null;
        }
    }

    public static void e(a aVar) {
        String string;
        HashMap map = a;
        String str = aVar.a;
        map.put(str, aVar);
        k kVar = b;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(INoCaptchaComponent.token, aVar.b);
            jSONObject.put("expiration", aVar.c);
            string = jSONObject.toString();
        } catch (Exception e) {
            ol.g.b(e);
            string = null;
        }
        SharedPreferences.Editor editorEdit = kVar.a.edit();
        editorEdit.putString(str, string);
        editorEdit.apply();
    }
}
