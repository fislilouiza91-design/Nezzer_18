package com.alibaba.sdk.android.media.upload;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.sdk.android.media.upload.a.RunnableC0011a;
import com.alibaba.sdk.android.media.utils.NetState;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import ol.l;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends e implements Runnable, h, l {
    public g n;
    public com.alibaba.sdk.android.media.upload.a o;
    public final ml.d p;
    public final d q;
    public final com.alibaba.sdk.android.media.upload.b r;
    public HashMap<String, Object> s;
    public String t;
    public String u;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar = j.this;
            jVar.p.a(jVar);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar = j.this;
            jVar.p.c(jVar);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ ml.b a;

        public c(ml.b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar = j.this;
            jVar.p.b(jVar, this.a);
        }
    }

    public j(d dVar, File file, f fVar, ml.d dVar2, String str) {
        String strReplaceAll = UUID.randomUUID().toString().replaceAll("-", InitSecurityBridge.BLANK_STRING);
        new AtomicBoolean(false);
        this.t = null;
        this.u = null;
        this.q = dVar;
        this.c = strReplaceAll;
        this.p = dVar2;
        this.d = str;
        this.j = Upload$UploadImpl.UploadState.UPLOADING;
        this.r = new com.alibaba.sdk.android.media.upload.b(this);
        dVar.b.put(strReplaceAll, this);
        this.i = file;
        this.e = null;
        this.k = fVar;
    }

    public final HashMap<String, String> c() {
        JSONObject jSONObject;
        if (!iu1.b.d(this.t)) {
            HashMap<String, String> map = new HashMap<>();
            map.put("Authorization", this.t);
            return map;
        }
        HashMap<String, String> map2 = new HashMap<>();
        String str = this.e;
        String strEncodeToString = null;
        String str2 = (str == null ? null : (com.alibaba.sdk.android.media.upload.c.a) com.alibaba.sdk.android.media.upload.c.a.get(str)).b;
        StringBuilder sb = new StringBuilder("UPLOAD_SID_SG ");
        int i = ol.c.a;
        sb.append(Base64.encodeToString(str2.getBytes(), 11));
        map2.put("Authorization", sb.toString());
        if (iu1.b.d(this.u)) {
            g gVar = this.n;
            String str3 = gVar.b;
            try {
                jSONObject = new JSONObject();
                jSONObject.put("namespace", gVar.a);
                if (!iu1.b.d(str3)) {
                    jSONObject.put("dir", str3);
                }
                jSONObject.put("name", gVar.c);
            } catch (Exception e) {
                ol.g.b(e);
                jSONObject = null;
            }
            if (jSONObject != null) {
                jSONObject.toString();
                String string = jSONObject.toString();
                int i2 = ol.c.a;
                strEncodeToString = Base64.encodeToString(string.getBytes(), 11);
            }
            this.u = strEncodeToString;
        }
        String str4 = this.u;
        if (!iu1.b.d(str4)) {
            map2.put("encodedPolicy", str4);
        }
        return map2;
    }

    public final int d() {
        this.k.getClass();
        return Math.max(Math.min(2097152, 5242880), 102400);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final HashMap<String, Object> e(byte[] bArr) {
        if (this.s == null) {
            this.s = new HashMap<>();
            if (!iu1.b.d(this.n.b)) {
                this.s.put("dir", this.n.b);
            }
            this.s.put("name", this.n.c);
            boolean z = bArr != null && bArr.length > 0;
            this.k.getClass();
            this.s.put("md5", z ? ol.f.c(bArr) : a());
            this.s.put("size", Long.valueOf(z ? bArr.length : this.i.length()));
            HashMap<String, Object> map = this.s;
            Object obj = bArr;
            if (!z) {
                obj = this.i;
            }
            map.put("content", obj);
            this.k.getClass();
            this.k.getClass();
            HashMap<String, Object> map2 = this.k.b;
            if (map2 != null) {
                for (Map.Entry<String, Object> entry : map2.entrySet()) {
                    this.s.put(entry.getKey(), entry.getValue().toString());
                }
            }
        }
        return this.s;
    }

    public final void f() {
        long jB = b();
        this.j = Upload$UploadImpl.UploadState.SUCCESS;
        ol.e.a(new i(this, jB, jB));
        j();
        ol.e.a(new a());
    }

    public final void g(ml.b bVar, boolean z) {
        String string;
        if (bVar == null) {
            bVar = ml.b.c;
        }
        synchronized (this) {
            if (this.m) {
                boolean zA = false;
                this.m = false;
                if (this.j == Upload$UploadImpl.UploadState.UPLOADING) {
                    if (400 == bVar.a) {
                        String str = bVar.b;
                        if (TextUtils.isEmpty(str)) {
                            string = null;
                        } else {
                            try {
                                string = new JSONObject(str).getString("message");
                            } catch (Exception e) {
                                ol.g.b(e);
                                string = null;
                            }
                        }
                        if ("InvalidToken".equals(string)) {
                            this.q.getClass();
                            if (this.d == null) {
                                String str2 = this.e;
                                if (str2 != null) {
                                    com.alibaba.sdk.android.media.upload.c.a.remove(str2);
                                    SharedPreferences.Editor editorEdit = com.alibaba.sdk.android.media.upload.c.b.a.edit();
                                    editorEdit.remove(str2);
                                    editorEdit.apply();
                                }
                                zA = com.alibaba.sdk.android.media.upload.c.a(this);
                            }
                        }
                    }
                    if (zA) {
                        k();
                        return;
                    }
                }
            }
            if (this.j == Upload$UploadImpl.UploadState.CANCEL) {
                ol.e.a(new b());
            }
            bVar.toString();
            this.j = Upload$UploadImpl.UploadState.FAIL;
            if (z) {
                j();
            }
            ol.e.a(new c(bVar));
        }
    }

    @Override // com.alibaba.sdk.android.media.upload.h
    public final String getTag() {
        return this.k.a;
    }

    public final boolean h(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("dir");
            String string2 = jSONObject.getString("name");
            String string3 = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
            String strOptString = jSONObject.optString("requestId", null);
            String string4 = jSONObject.getString("uri");
            jSONObject.optString("mimeType", null);
            jSONObject.optBoolean("isImage", false);
            jSONObject.optLong("fileModified", 0L);
            jSONObject.optInt("fileSize", 0);
            String strOptString2 = jSONObject.optString("fileId", null);
            jSONObject.optString("returnBody", null);
            jSONObject.optString("customBody", null);
            this.l = new h.a(string3, string, string2, strOptString, string4, strOptString2);
            return true;
        } catch (JSONException e) {
            ol.g.b(e);
            e.getMessage();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0214  */
    /* JADX WARN: Code duplicated, block: B:109:0x021c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x021e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0223  */
    /* JADX WARN: Code duplicated, block: B:113:0x022d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0232  */
    /* JADX WARN: Code duplicated, block: B:117:0x023e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0242  */
    /* JADX WARN: Code duplicated, block: B:120:0x0247  */
    /* JADX WARN: Code duplicated, block: B:123:0x0287  */
    /* JADX WARN: Code duplicated, block: B:126:0x028e  */
    /* JADX WARN: Code duplicated, block: B:132:0x029a  */
    /* JADX WARN: Code duplicated, block: B:138:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:144:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:147:0x02cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:152:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:154:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:156:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:157:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:158:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:198:0x0435  */
    /* JADX WARN: Code duplicated, block: B:199:0x043b  */
    /* JADX WARN: Code duplicated, block: B:232:0x02af A[EDGE_INSN: B:232:0x02af->B:137:0x02af BREAK  A[LOOP:1: B:124:0x0289->B:136:0x02ad], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:? A[RETURN, SYNTHETIC] */
    public final void i() throws Throwable {
        String str;
        long jCurrentTimeMillis;
        String str2;
        nl.a aVar;
        String str3;
        g gVar;
        String str4;
        Long lValueOf;
        String str5;
        ml.b bVar;
        long j;
        boolean z;
        boolean z2;
        String strC;
        String str6;
        int i;
        Upload$UploadImpl.UploadState uploadState;
        String str7;
        Upload$UploadImpl.UploadState uploadState2;
        String str8;
        boolean z3;
        ml.b bVar2;
        String str9;
        int i2;
        boolean z4;
        ml.a[] aVarArr;
        ml.a aVar2;
        int i3;
        ml.a[] aVarArr2;
        String strSubstring;
        String strOptString;
        if (this.e == null && (strSubstring = this.t) != null) {
            int i4 = ol.c.a;
            try {
                int iIndexOf = strSubstring.indexOf("UPLOAD_AK_TOP");
                if (iIndexOf >= 0) {
                    strSubstring = strSubstring.substring(iIndexOf + 13);
                }
                String str10 = new String(Base64.decode(strSubstring.trim(), 11));
                int iIndexOf2 = str10.indexOf(58);
                int iLastIndexOf = str10.lastIndexOf(58);
                strOptString = (iIndexOf2 <= 0 || iLastIndexOf <= iIndexOf2) ? null : new JSONObject(new String(Base64.decode(str10.substring(iIndexOf2 + 1, iLastIndexOf), 11))).optString("namespace");
            } catch (Exception e) {
                ol.g.b(e);
            }
            this.e = strOptString;
        }
        this.k.getClass();
        String str11 = "success";
        long j2 = 0;
        if (d() >= b()) {
            String strD = android.taobao.windvane.cache.d.d();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            int i5 = 20300;
            ml.b bVar3 = null;
            try {
                HashMap<String, Object> mapE = e(null);
                HashMap<String, String> mapC = c();
                mapC.put("X-Media-Session-Id", strD);
                ol.j jVarG = ml.c.g(mapC, mapE, this);
                jCurrentTimeMillis = System.currentTimeMillis();
                if (jVarG != null) {
                    try {
                        String strA = jVarG.a();
                        String strC2 = ol.j.c(strA);
                        try {
                            bVar3 = (jVarG.b() && h(strA)) ? null : new ml.b(jVarG.a, strA);
                            str = strC2;
                        } catch (Exception e2) {
                            e = e2;
                            str = strC2;
                            try {
                                ml.b bVar4 = new ml.b(e.getMessage());
                                try {
                                    ol.g.b(e);
                                    g(bVar4, true);
                                    j();
                                    long length = this.i.length();
                                    nl.a aVar3 = new nl.a("upload");
                                    aVar3.b(Long.valueOf(jCurrentTimeMillis - jCurrentTimeMillis2), 20301, "failed", Long.valueOf(jCurrentTimeMillis2), strD);
                                    aVar = aVar3;
                                    str3 = this.e;
                                    gVar = this.n;
                                    str4 = gVar.b;
                                    lValueOf = Long.valueOf(length);
                                } catch (Throwable th) {
                                    th = th;
                                    bVar3 = bVar4;
                                    if (bVar3 == null) {
                                        f();
                                        str2 = "success";
                                    } else {
                                        g(bVar3, true);
                                        j();
                                        str2 = "failed";
                                        i5 = 20301;
                                    }
                                    long length2 = this.i.length();
                                    nl.a aVar4 = new nl.a("upload");
                                    aVar4.b(Long.valueOf(jCurrentTimeMillis - jCurrentTimeMillis2), Integer.valueOf(i5), str2, Long.valueOf(jCurrentTimeMillis2), strD);
                                    String str12 = this.e;
                                    g gVar2 = this.n;
                                    aVar4.c(str12, str, gVar2.b, gVar2.c, Long.valueOf(length2));
                                    android.taobao.windvane.cache.d.c(aVar4);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            strD = strD;
                            str = strC2;
                            if (bVar3 == null) {
                                f();
                                str2 = "success";
                            } else {
                                g(bVar3, true);
                                j();
                                str2 = "failed";
                                i5 = 20301;
                            }
                            long length3 = this.i.length();
                            nl.a aVar5 = new nl.a("upload");
                            aVar5.b(Long.valueOf(jCurrentTimeMillis - jCurrentTimeMillis2), Integer.valueOf(i5), str2, Long.valueOf(jCurrentTimeMillis2), strD);
                            String str13 = this.e;
                            g gVar3 = this.n;
                            aVar5.c(str13, str, gVar3.b, gVar3.c, Long.valueOf(length3));
                            android.taobao.windvane.cache.d.c(aVar5);
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str = null;
                    } catch (Throwable th4) {
                        th = th4;
                        strD = strD;
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (bVar3 == null) {
                    f();
                    str5 = "success";
                } else {
                    g(bVar3, true);
                    j();
                    str5 = "failed";
                    i5 = 20301;
                }
                long length4 = this.i.length();
                nl.a aVar6 = new nl.a("upload");
                aVar6.b(Long.valueOf(jCurrentTimeMillis - jCurrentTimeMillis2), Integer.valueOf(i5), str5, Long.valueOf(jCurrentTimeMillis2), strD);
                aVar = aVar6;
                str3 = this.e;
                gVar = this.n;
                str4 = gVar.b;
                lValueOf = Long.valueOf(length4);
            } catch (Exception e4) {
                e = e4;
                str = null;
                jCurrentTimeMillis = 0;
            } catch (Throwable th5) {
                th = th5;
                strD = strD;
                str = null;
                jCurrentTimeMillis = 0;
            }
            aVar.c(str3, str, str4, gVar.c, lValueOf);
            android.taobao.windvane.cache.d.c(aVar);
            return;
        }
        if (this.h == null) {
            File file = this.i;
            long jD = d();
            try {
                long length5 = file.length();
                try {
                    int i6 = (int) (length5 / jD);
                    if (length5 % jD != 0) {
                        i6++;
                    }
                    aVarArr2 = new ml.a[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        long j3 = jD;
                        long j4 = i7 == i6 + (-1) ? length5 - (((long) i7) * j3) : j3;
                        ml.a aVar7 = new ml.a();
                        aVar7.g = j2;
                        aVar7.h = 0;
                        aVarArr2[i7] = aVar7;
                        aVar7.b = ((long) i7) * j3;
                        aVar7.c = j4;
                        i7++;
                        aVar7.a = i7;
                        jD = j3;
                        j2 = 0;
                    }
                } catch (Exception e5) {
                    e = e5;
                    e.toString();
                    ol.g.b(e);
                    aVarArr2 = null;
                }
            } catch (Exception e6) {
                e = e6;
            }
            this.h = aVarArr2;
        }
        if (this.o == null) {
            this.o = new com.alibaba.sdk.android.media.upload.a(this);
        }
        com.alibaba.sdk.android.media.upload.a aVar8 = this.o;
        j jVar = aVar8.a;
        ml.a[] aVarArr3 = jVar.h;
        com.alibaba.sdk.android.media.upload.b bVar5 = jVar.r;
        ml.a aVar9 = aVarArr3[0];
        if (aVar9.h == 2) {
            z3 = true;
        } else {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            int i8 = 20499;
            try {
                HashMap<String, String> mapC2 = jVar.c();
                mapC2.put("X-Media-Session-Id", aVar8.c);
                ol.j jVarB = ml.c.b(mapC2, jVar.e(aVar8.b(aVar9)), jVar);
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                if (jVarB != null) {
                    try {
                        String strA2 = jVarB.a();
                        strC = ol.j.c(strA2);
                        try {
                            z3 = jVarB.b() && aVar8.d(strA2, aVar9);
                            try {
                                if (z3) {
                                    aVar9.h = 2;
                                    bVar2 = null;
                                } else {
                                    bVar2 = new ml.b(jVarB.a, strA2);
                                }
                            } catch (Exception e7) {
                                e = e7;
                                str6 = strC;
                                z = z3;
                                j = jCurrentTimeMillis4;
                                try {
                                    e.toString();
                                    bVar = new ml.b(e.getMessage());
                                    try {
                                        ol.g.b(e);
                                        i = z ? 20400 : 20401;
                                        uploadState2 = jVar.j;
                                        if (uploadState2 == Upload$UploadImpl.UploadState.UPLOADING) {
                                            if (z) {
                                                bVar5.a();
                                            } else {
                                                jVar.g(bVar, true);
                                                str11 = "failed";
                                            }
                                            str8 = str11;
                                            i8 = i;
                                        } else {
                                            if (uploadState2 == Upload$UploadImpl.UploadState.CANCEL) {
                                                jVar.g(new ml.b(20499, "cancel"), true);
                                                str8 = "cancel";
                                            } else if (uploadState2 == Upload$UploadImpl.UploadState.PAUSE) {
                                                str8 = "pause";
                                                i8 = i;
                                            } else {
                                                i8 = i;
                                                str8 = null;
                                            }
                                            z = false;
                                        }
                                        nl.a aVar10 = new nl.a("blockInit");
                                        aVar10.b(Long.valueOf(j - jCurrentTimeMillis3), Integer.valueOf(i8), str8, Long.valueOf(jCurrentTimeMillis3), aVar8.c);
                                        String str14 = jVar.e;
                                        g gVar4 = jVar.n;
                                        aVar10.c(str14, str6, gVar4.b, gVar4.c, Long.valueOf(aVar9.c));
                                        android.taobao.windvane.cache.d.c(aVar10);
                                        z3 = z;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        z2 = z;
                                        strC = str6;
                                        i = z2 ? 20400 : 20401;
                                        uploadState = jVar.j;
                                        if (uploadState == Upload$UploadImpl.UploadState.UPLOADING) {
                                            if (uploadState != Upload$UploadImpl.UploadState.CANCEL) {
                                                jVar.g(new ml.b(20499, "cancel"), true);
                                                str7 = "cancel";
                                            } else if (uploadState == Upload$UploadImpl.UploadState.PAUSE) {
                                                str7 = "pause";
                                            } else {
                                                i8 = i;
                                                str7 = null;
                                            }
                                            nl.a aVar11 = new nl.a("blockInit");
                                            aVar11.b(Long.valueOf(j - jCurrentTimeMillis3), Integer.valueOf(i8), str7, Long.valueOf(jCurrentTimeMillis3), aVar8.c);
                                            String str15 = jVar.e;
                                            g gVar5 = jVar.n;
                                            aVar11.c(str15, strC, gVar5.b, gVar5.c, Long.valueOf(aVar9.c));
                                            android.taobao.windvane.cache.d.c(aVar11);
                                            throw th;
                                        }
                                        if (z2) {
                                            bVar5.a();
                                        } else {
                                            jVar.g(bVar, true);
                                            str11 = "failed";
                                        }
                                        str7 = str11;
                                        i8 = i;
                                        nl.a aVar12 = new nl.a("blockInit");
                                        aVar12.b(Long.valueOf(j - jCurrentTimeMillis3), Integer.valueOf(i8), str7, Long.valueOf(jCurrentTimeMillis3), aVar8.c);
                                        String str16 = jVar.e;
                                        g gVar6 = jVar.n;
                                        aVar12.c(str16, strC, gVar6.b, gVar6.c, Long.valueOf(aVar9.c));
                                        android.taobao.windvane.cache.d.c(aVar12);
                                        throw th;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    z2 = z;
                                    strC = str6;
                                    bVar = null;
                                    if (z2) {
                                    }
                                    uploadState = jVar.j;
                                    if (uploadState == Upload$UploadImpl.UploadState.UPLOADING) {
                                        if (uploadState != Upload$UploadImpl.UploadState.CANCEL) {
                                            jVar.g(new ml.b(20499, "cancel"), true);
                                            str7 = "cancel";
                                        } else if (uploadState == Upload$UploadImpl.UploadState.PAUSE) {
                                            str7 = "pause";
                                        } else {
                                            i8 = i;
                                            str7 = null;
                                        }
                                        nl.a aVar13 = new nl.a("blockInit");
                                        aVar13.b(Long.valueOf(j - jCurrentTimeMillis3), Integer.valueOf(i8), str7, Long.valueOf(jCurrentTimeMillis3), aVar8.c);
                                        String str17 = jVar.e;
                                        g gVar7 = jVar.n;
                                        aVar13.c(str17, strC, gVar7.b, gVar7.c, Long.valueOf(aVar9.c));
                                        android.taobao.windvane.cache.d.c(aVar13);
                                        throw th;
                                    }
                                    if (z2) {
                                        bVar5.a();
                                    } else {
                                        jVar.g(bVar, true);
                                        str11 = "failed";
                                    }
                                    str7 = str11;
                                    i8 = i;
                                    nl.a aVar14 = new nl.a("blockInit");
                                    aVar14.b(Long.valueOf(j - jCurrentTimeMillis3), Integer.valueOf(i8), str7, Long.valueOf(jCurrentTimeMillis3), aVar8.c);
                                    String str18 = jVar.e;
                                    g gVar8 = jVar.n;
                                    aVar14.c(str18, strC, gVar8.b, gVar8.c, Long.valueOf(aVar9.c));
                                    android.taobao.windvane.cache.d.c(aVar14);
                                    throw th;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                z2 = z3;
                                j = jCurrentTimeMillis4;
                                bVar = null;
                                if (z2) {
                                }
                                uploadState = jVar.j;
                                if (uploadState == Upload$UploadImpl.UploadState.UPLOADING) {
                                    if (uploadState != Upload$UploadImpl.UploadState.CANCEL) {
                                        jVar.g(new ml.b(20499, "cancel"), true);
                                        str7 = "cancel";
                                    } else if (uploadState == Upload$UploadImpl.UploadState.PAUSE) {
                                        str7 = "pause";
                                    } else {
                                        i8 = i;
                                        str7 = null;
                                    }
                                    nl.a aVar15 = new nl.a("blockInit");
                                    aVar15.b(Long.valueOf(j - jCurrentTimeMillis3), Integer.valueOf(i8), str7, Long.valueOf(jCurrentTimeMillis3), aVar8.c);
                                    String str19 = jVar.e;
                                    g gVar9 = jVar.n;
                                    aVar15.c(str19, strC, gVar9.b, gVar9.c, Long.valueOf(aVar9.c));
                                    android.taobao.windvane.cache.d.c(aVar15);
                                    throw th;
                                }
                                if (z2) {
                                    bVar5.a();
                                } else {
                                    jVar.g(bVar, true);
                                    str11 = "failed";
                                }
                                str7 = str11;
                                i8 = i;
                                nl.a aVar16 = new nl.a("blockInit");
                                aVar16.b(Long.valueOf(j - jCurrentTimeMillis3), Integer.valueOf(i8), str7, Long.valueOf(jCurrentTimeMillis3), aVar8.c);
                                String str110 = jVar.e;
                                g gVar10 = jVar.n;
                                aVar16.c(str110, strC, gVar10.b, gVar10.c, Long.valueOf(aVar9.c));
                                android.taobao.windvane.cache.d.c(aVar16);
                                throw th;
                            }
                        } catch (Exception e8) {
                            e = e8;
                            str6 = strC;
                            j = jCurrentTimeMillis4;
                            z = false;
                        } catch (Throwable th9) {
                            th = th9;
                            z2 = false;
                        }
                    } catch (Exception e9) {
                        e = e9;
                        j = jCurrentTimeMillis4;
                        z = false;
                        str6 = null;
                        e.toString();
                        bVar = new ml.b(e.getMessage());
                        ol.g.b(e);
                        if (z) {
                        }
                        uploadState2 = jVar.j;
                        if (uploadState2 == Upload$UploadImpl.UploadState.UPLOADING) {
                            if (z) {
                                bVar5.a();
                            } else {
                                jVar.g(bVar, true);
                                str11 = "failed";
                            }
                            str8 = str11;
                            i8 = i;
                        } else {
                            if (uploadState2 == Upload$UploadImpl.UploadState.CANCEL) {
                                jVar.g(new ml.b(20499, "cancel"), true);
                                str8 = "cancel";
                            } else if (uploadState2 == Upload$UploadImpl.UploadState.PAUSE) {
                                str8 = "pause";
                                i8 = i;
                            } else {
                                i8 = i;
                                str8 = null;
                            }
                            z = false;
                        }
                        nl.a aVar17 = new nl.a("blockInit");
                        aVar17.b(Long.valueOf(j - jCurrentTimeMillis3), Integer.valueOf(i8), str8, Long.valueOf(jCurrentTimeMillis3), aVar8.c);
                        String str111 = jVar.e;
                        g gVar11 = jVar.n;
                        aVar17.c(str111, str6, gVar11.b, gVar11.c, Long.valueOf(aVar9.c));
                        android.taobao.windvane.cache.d.c(aVar17);
                        z3 = z;
                        if (z3) {
                            i2 = 1;
                            z4 = true;
                            while (true) {
                                aVarArr = jVar.h;
                                if (i2 < aVarArr.length) {
                                    break;
                                }
                                aVar2 = aVarArr[i2];
                                if (aVar2 != null) {
                                    if (i3 != 1) {
                                        aVar2.h = 1;
                                        jVar.q.a.submit(aVar8.new RunnableC0011a(aVar2, i2));
                                    }
                                    z4 = false;
                                }
                                i2++;
                            }
                            if (z4) {
                                aVar8.a();
                            }
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        j = jCurrentTimeMillis4;
                        bVar = null;
                        z2 = false;
                        strC = null;
                        if (z2) {
                        }
                        uploadState = jVar.j;
                        if (uploadState == Upload$UploadImpl.UploadState.UPLOADING) {
                            if (uploadState != Upload$UploadImpl.UploadState.CANCEL) {
                                jVar.g(new ml.b(20499, "cancel"), true);
                                str7 = "cancel";
                            } else if (uploadState == Upload$UploadImpl.UploadState.PAUSE) {
                                str7 = "pause";
                            } else {
                                i8 = i;
                                str7 = null;
                            }
                            nl.a aVar18 = new nl.a("blockInit");
                            aVar18.b(Long.valueOf(j - jCurrentTimeMillis3), Integer.valueOf(i8), str7, Long.valueOf(jCurrentTimeMillis3), aVar8.c);
                            String str112 = jVar.e;
                            g gVar12 = jVar.n;
                            aVar18.c(str112, strC, gVar12.b, gVar12.c, Long.valueOf(aVar9.c));
                            android.taobao.windvane.cache.d.c(aVar18);
                            throw th;
                        }
                        if (z2) {
                            bVar5.a();
                        } else {
                            jVar.g(bVar, true);
                            str11 = "failed";
                        }
                        str7 = str11;
                        i8 = i;
                        nl.a aVar19 = new nl.a("blockInit");
                        aVar19.b(Long.valueOf(j - jCurrentTimeMillis3), Integer.valueOf(i8), str7, Long.valueOf(jCurrentTimeMillis3), aVar8.c);
                        String str113 = jVar.e;
                        g gVar13 = jVar.n;
                        aVar19.c(str113, strC, gVar13.b, gVar13.c, Long.valueOf(aVar9.c));
                        android.taobao.windvane.cache.d.c(aVar19);
                        throw th;
                    }
                } else {
                    bVar2 = null;
                    z3 = false;
                    strC = null;
                }
                i = z3 ? 20400 : 20401;
                Upload$UploadImpl.UploadState uploadState3 = jVar.j;
                if (uploadState3 == Upload$UploadImpl.UploadState.UPLOADING) {
                    if (z3) {
                        bVar5.a();
                    } else {
                        jVar.g(bVar2, true);
                        str11 = "failed";
                    }
                    str9 = str11;
                    i8 = i;
                } else {
                    if (uploadState3 == Upload$UploadImpl.UploadState.CANCEL) {
                        jVar.g(new ml.b(20499, "cancel"), true);
                        str9 = "cancel";
                    } else if (uploadState3 == Upload$UploadImpl.UploadState.PAUSE) {
                        str9 = "pause";
                        i8 = i;
                    } else {
                        i8 = i;
                        str9 = null;
                    }
                    z3 = false;
                }
                nl.a aVar20 = new nl.a("blockInit");
                aVar20.b(Long.valueOf(jCurrentTimeMillis4 - jCurrentTimeMillis3), Integer.valueOf(i8), str9, Long.valueOf(jCurrentTimeMillis3), aVar8.c);
                String str20 = jVar.e;
                g gVar14 = jVar.n;
                aVar20.c(str20, strC, gVar14.b, gVar14.c, Long.valueOf(aVar9.c));
                android.taobao.windvane.cache.d.c(aVar20);
            } catch (Exception e11) {
                e = e11;
                z = false;
                j = 0;
            } catch (Throwable th11) {
                th = th11;
                bVar = null;
                j = 0;
            }
        }
        if (z3) {
            i2 = 1;
            z4 = true;
            while (true) {
                aVarArr = jVar.h;
                if (i2 < aVarArr.length) {
                    break;
                    break;
                }
                aVar2 = aVarArr[i2];
                if (aVar2 != null && (i3 = aVar2.h) != 2) {
                    if (i3 != 1) {
                        aVar2.h = 1;
                        jVar.q.a.submit(aVar8.new RunnableC0011a(aVar2, i2));
                    }
                    z4 = false;
                }
                i2++;
            }
            if (z4) {
                aVar8.a();
            }
        }
    }

    public final void j() {
        com.alibaba.sdk.android.media.upload.b bVar = this.r;
        ol.b bVar2 = bVar.b;
        String str = bVar.a.c;
        bVar2.getClass();
        int length = str.length() / 2;
        StringBuilder sbA = m0.b.a(String.valueOf(str.substring(0, length).hashCode()));
        sbA.append(String.valueOf(str.substring(length).hashCode()));
        File file = new File((File) bVar2.a, sbA.toString().replaceAll("-", InitSecurityBridge.BLANK_STRING));
        file.delete();
        file.length();
        this.q.b.remove(this.c);
        com.alibaba.sdk.android.media.upload.a aVar = this.o;
        if (aVar != null) {
            for (ml.a aVar2 : aVar.a.h) {
                if (aVar2 != null) {
                    aVar2.d = null;
                }
            }
        }
    }

    public final void k() {
        int iLastIndexOf;
        if (this.n == null) {
            g.a aVar = this.k.c.c;
            File file = this.i;
            String name = aVar.b;
            if (TextUtils.isEmpty(name) && (iLastIndexOf = (name = file.getName()).lastIndexOf(46)) != -1) {
                name = name.substring(0, iLastIndexOf);
            }
            aVar.b = name;
            aVar.a = this.e;
            this.n = new g(aVar);
        }
        this.j = Upload$UploadImpl.UploadState.UPLOADING;
        this.q.a.submit(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            boolean zA = true;
            boolean z2 = false;
            if (ol.i.e != NetState.NET_NO) {
                this.k.getClass();
                z = true;
            } else {
                g(new ml.b(" network is not connected"), false);
                z = false;
            }
            if (z) {
                File file = this.i;
                if (file == null || file.isDirectory() || !file.exists() || file.length() == 0) {
                    g(new ml.b("file is not exists or is not file or is empty"), true);
                } else {
                    z2 = true;
                }
            } else {
                z2 = z;
            }
            if (z2) {
                if (!iu1.b.d(this.d)) {
                    this.t = this.d;
                } else if (iu1.b.d(this.t)) {
                    this.q.getClass();
                    zA = com.alibaba.sdk.android.media.upload.c.a(this);
                }
                if (zA) {
                    i();
                }
            }
        } catch (Throwable th) {
            th.toString();
            ol.g.b(th);
        }
    }
}
