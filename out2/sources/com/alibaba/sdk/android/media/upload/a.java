package com.alibaba.sdk.android.media.upload;

import android.text.TextUtils;
import android.util.Base64;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    public final j a;
    public final MappedByteBuffer b;
    public final String c;

    /* JADX INFO: renamed from: com.alibaba.sdk.android.media.upload.a$a, reason: collision with other inner class name */
    public final class RunnableC0011a implements Runnable {
        public final ml.a a;
        public final int b;

        public RunnableC0011a(ml.a aVar, int i) {
            this.a = aVar;
            this.b = i;
        }

        public final boolean a(String str) {
            try {
                this.a.e = new JSONObject(str).getString("eTag");
                return true;
            } catch (JSONException e) {
                e.getMessage();
                ol.g.b(e);
                return false;
            }
        }

        /* JADX WARN: Code duplicated, block: B:57:0x0198  */
        /* JADX WARN: Code duplicated, block: B:58:0x01a1  */
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            int i;
            ml.b bVar;
            String str;
            long jCurrentTimeMillis;
            String str2;
            int i2;
            ml.b bVar2;
            String str3;
            String str4;
            int i3;
            a aVar = a.this;
            j jVar = aVar.a;
            Upload$UploadImpl.UploadState uploadState = jVar.j;
            Upload$UploadImpl.UploadState uploadState2 = Upload$UploadImpl.UploadState.UPLOADING;
            ml.a aVar2 = this.a;
            if (uploadState != uploadState2 || aVar2.h != 1) {
                aVar2.h = 0;
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            try {
                HashMap map = new HashMap();
                j jVar2 = aVar.a;
                i = 20501;
                try {
                    map.put("uploadId", jVar2.a);
                    map.put("id", jVar2.b);
                    map.put("partNumber", Integer.valueOf(aVar2.a));
                    jVar.k.getClass();
                    if (TextUtils.isEmpty(aVar2.f) && aVar.b(aVar2) != null) {
                        aVar2.f = ol.f.c(aVar2.d);
                    }
                    map.put("md5", aVar2.f);
                    map.put("size", Integer.valueOf(aVar.b(aVar2).length));
                    map.put("content", aVar.b(aVar2));
                    HashMap<String, String> mapC = jVar.c();
                    mapC.put("X-Media-Session-Id", aVar.c);
                    ol.j jVarC = ml.c.c(mapC, map, jVar, this.b);
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (jVarC != null) {
                        try {
                            String strA = jVarC.a();
                            String strC = ol.j.c(strA);
                            try {
                                if (jVarC.b() && a(strA)) {
                                    str3 = strC;
                                    bVar2 = null;
                                } else {
                                    bVar2 = new ml.b(jVarC.a, strA);
                                    str3 = strC;
                                }
                            } catch (Exception e) {
                                e = e;
                                str = strC;
                                try {
                                    e.toString();
                                    bVar = new ml.b(e.getMessage());
                                    try {
                                        ol.g.b(e);
                                        aVar2.h = 0;
                                        bVar.toString();
                                        nl.a aVar3 = new nl.a("blockUpload");
                                        aVar3.b(Long.valueOf(jCurrentTimeMillis - jCurrentTimeMillis2), Integer.valueOf(i), "failed", Long.valueOf(jCurrentTimeMillis2), aVar.c);
                                        String str5 = jVar.e;
                                        g gVar = jVar.n;
                                        aVar3.c(str5, str, gVar.b, gVar.c, Long.valueOf(aVar2.c));
                                        android.taobao.windvane.cache.d.c(aVar3);
                                        aVar.c(this, bVar);
                                    } catch (Throwable th) {
                                        th = th;
                                        if (bVar == null) {
                                            aVar2.h = 2;
                                            aVar2.d = null;
                                            str2 = "success";
                                            i2 = 20500;
                                        } else {
                                            aVar2.h = 0;
                                            bVar.toString();
                                            str2 = "failed";
                                            i2 = 20501;
                                        }
                                        nl.a aVar4 = new nl.a("blockUpload");
                                        aVar4.b(Long.valueOf(jCurrentTimeMillis - jCurrentTimeMillis2), Integer.valueOf(i2), str2, Long.valueOf(jCurrentTimeMillis2), aVar.c);
                                        String str6 = jVar.e;
                                        g gVar2 = jVar.n;
                                        aVar4.c(str6, str, gVar2.b, gVar2.c, Long.valueOf(aVar2.c));
                                        android.taobao.windvane.cache.d.c(aVar4);
                                        aVar.c(this, bVar);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    bVar = null;
                                    if (bVar == null) {
                                        aVar2.h = 2;
                                        aVar2.d = null;
                                        str2 = "success";
                                        i2 = 20500;
                                    } else {
                                        aVar2.h = 0;
                                        bVar.toString();
                                        str2 = "failed";
                                        i2 = 20501;
                                    }
                                    nl.a aVar5 = new nl.a("blockUpload");
                                    aVar5.b(Long.valueOf(jCurrentTimeMillis - jCurrentTimeMillis2), Integer.valueOf(i2), str2, Long.valueOf(jCurrentTimeMillis2), aVar.c);
                                    String str7 = jVar.e;
                                    g gVar3 = jVar.n;
                                    aVar5.c(str7, str, gVar3.b, gVar3.c, Long.valueOf(aVar2.c));
                                    android.taobao.windvane.cache.d.c(aVar5);
                                    aVar.c(this, bVar);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                str = strC;
                                bVar = null;
                                if (bVar == null) {
                                    aVar2.h = 2;
                                    aVar2.d = null;
                                    str2 = "success";
                                    i2 = 20500;
                                } else {
                                    aVar2.h = 0;
                                    bVar.toString();
                                    str2 = "failed";
                                    i2 = 20501;
                                }
                                nl.a aVar6 = new nl.a("blockUpload");
                                aVar6.b(Long.valueOf(jCurrentTimeMillis - jCurrentTimeMillis2), Integer.valueOf(i2), str2, Long.valueOf(jCurrentTimeMillis2), aVar.c);
                                String str8 = jVar.e;
                                g gVar4 = jVar.n;
                                aVar6.c(str8, str, gVar4.b, gVar4.c, Long.valueOf(aVar2.c));
                                android.taobao.windvane.cache.d.c(aVar6);
                                aVar.c(this, bVar);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str = null;
                        } catch (Throwable th4) {
                            th = th4;
                            bVar = null;
                            str = null;
                            if (bVar == null) {
                                aVar2.h = 2;
                                aVar2.d = null;
                                str2 = "success";
                                i2 = 20500;
                            } else {
                                aVar2.h = 0;
                                bVar.toString();
                                str2 = "failed";
                                i2 = 20501;
                            }
                            nl.a aVar7 = new nl.a("blockUpload");
                            aVar7.b(Long.valueOf(jCurrentTimeMillis - jCurrentTimeMillis2), Integer.valueOf(i2), str2, Long.valueOf(jCurrentTimeMillis2), aVar.c);
                            String str9 = jVar.e;
                            g gVar5 = jVar.n;
                            aVar7.c(str9, str, gVar5.b, gVar5.c, Long.valueOf(aVar2.c));
                            android.taobao.windvane.cache.d.c(aVar7);
                            aVar.c(this, bVar);
                            throw th;
                        }
                    } else {
                        bVar2 = null;
                        str3 = null;
                    }
                    if (bVar2 == null) {
                        aVar2.h = 2;
                        aVar2.d = null;
                        str4 = "success";
                        i3 = 20500;
                    } else {
                        aVar2.h = 0;
                        bVar2.toString();
                        str4 = "failed";
                        i3 = 20501;
                    }
                    nl.a aVar8 = new nl.a("blockUpload");
                    aVar8.b(Long.valueOf(jCurrentTimeMillis - jCurrentTimeMillis2), Integer.valueOf(i3), str4, Long.valueOf(jCurrentTimeMillis2), aVar.c);
                    String str10 = jVar.e;
                    g gVar6 = jVar.n;
                    aVar8.c(str10, str3, gVar6.b, gVar6.c, Long.valueOf(aVar2.c));
                    android.taobao.windvane.cache.d.c(aVar8);
                    aVar.c(this, bVar2);
                } catch (Exception e3) {
                    e = e3;
                    str = null;
                    jCurrentTimeMillis = 0;
                    e.toString();
                    bVar = new ml.b(e.getMessage());
                    ol.g.b(e);
                    aVar2.h = 0;
                    bVar.toString();
                    nl.a aVar9 = new nl.a("blockUpload");
                    aVar9.b(Long.valueOf(jCurrentTimeMillis - jCurrentTimeMillis2), Integer.valueOf(i), "failed", Long.valueOf(jCurrentTimeMillis2), aVar.c);
                    String str11 = jVar.e;
                    g gVar7 = jVar.n;
                    aVar9.c(str11, str, gVar7.b, gVar7.c, Long.valueOf(aVar2.c));
                    android.taobao.windvane.cache.d.c(aVar9);
                    aVar.c(this, bVar);
                } catch (Throwable th5) {
                    th = th5;
                    bVar = null;
                    str = null;
                    jCurrentTimeMillis = 0;
                    if (bVar == null) {
                        aVar2.h = 2;
                        aVar2.d = null;
                        str2 = "success";
                        i2 = 20500;
                    } else {
                        aVar2.h = 0;
                        bVar.toString();
                        str2 = "failed";
                        i2 = 20501;
                    }
                    nl.a aVar10 = new nl.a("blockUpload");
                    aVar10.b(Long.valueOf(jCurrentTimeMillis - jCurrentTimeMillis2), Integer.valueOf(i2), str2, Long.valueOf(jCurrentTimeMillis2), aVar.c);
                    String str12 = jVar.e;
                    g gVar8 = jVar.n;
                    aVar10.c(str12, str, gVar8.b, gVar8.c, Long.valueOf(aVar2.c));
                    android.taobao.windvane.cache.d.c(aVar10);
                    aVar.c(this, bVar);
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                i = 20501;
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:? A[SYNTHETIC] */
    public a(j jVar) throws Throwable {
        Throwable th;
        Exception exc;
        FileInputStream fileInputStream;
        this.a = jVar;
        File file = jVar.i;
        FileInputStream fileInputStream2 = null;
        map = null;
        MappedByteBuffer map = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length());
                } catch (Exception e) {
                    exc = e;
                    exc.toString();
                    if (fileInputStream != null) {
                    }
                    this.b = map;
                    this.c = android.taobao.windvane.cache.d.d();
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    throw th;
                }
                try {
                    fileInputStream2.close();
                    throw th;
                } catch (IOException unused) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            exc = e2;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (fileInputStream2 != null) {
                throw th;
            }
            fileInputStream2.close();
            throw th;
        }
        try {
            fileInputStream.close();
        } catch (IOException unused2) {
        }
        this.b = map;
        this.c = android.taobao.windvane.cache.d.d();
    }

    /* JADX WARN: Code duplicated, block: B:74:0x017d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0187  */
    /* JADX WARN: Code duplicated, block: B:79:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x018e A[Catch: all -> 0x0020, TryCatch #2 {, blocks: (B:4:0x0004, B:8:0x000e, B:10:0x0015, B:12:0x0019, B:20:0x0025, B:22:0x002d, B:25:0x0032, B:61:0x010f, B:69:0x012e, B:70:0x016a, B:66:0x011e, B:67:0x0126, B:90:0x01e2, B:93:0x01ec, B:98:0x0200, B:99:0x023f, B:94:0x01f3, B:75:0x017f, B:83:0x019e, B:80:0x018e, B:81:0x0196), top: B:102:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0196 A[Catch: all -> 0x0020, TryCatch #2 {, blocks: (B:4:0x0004, B:8:0x000e, B:10:0x0015, B:12:0x0019, B:20:0x0025, B:22:0x002d, B:25:0x0032, B:61:0x010f, B:69:0x012e, B:70:0x016a, B:66:0x011e, B:67:0x0126, B:90:0x01e2, B:93:0x01ec, B:98:0x0200, B:99:0x023f, B:94:0x01f3, B:75:0x017f, B:83:0x019e, B:80:0x018e, B:81:0x0196), top: B:102:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x01ec A[Catch: all -> 0x0020, TryCatch #2 {, blocks: (B:4:0x0004, B:8:0x000e, B:10:0x0015, B:12:0x0019, B:20:0x0025, B:22:0x002d, B:25:0x0032, B:61:0x010f, B:69:0x012e, B:70:0x016a, B:66:0x011e, B:67:0x0126, B:90:0x01e2, B:93:0x01ec, B:98:0x0200, B:99:0x023f, B:94:0x01f3, B:75:0x017f, B:83:0x019e, B:80:0x018e, B:81:0x0196), top: B:102:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01f3 A[Catch: all -> 0x0020, TryCatch #2 {, blocks: (B:4:0x0004, B:8:0x000e, B:10:0x0015, B:12:0x0019, B:20:0x0025, B:22:0x002d, B:25:0x0032, B:61:0x010f, B:69:0x012e, B:70:0x016a, B:66:0x011e, B:67:0x0126, B:90:0x01e2, B:93:0x01ec, B:98:0x0200, B:99:0x023f, B:94:0x01f3, B:75:0x017f, B:83:0x019e, B:80:0x018e, B:81:0x0196), top: B:102:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01fd  */
    public final synchronized void a() {
        String str;
        boolean z;
        int i;
        j jVar;
        String str2;
        ml.b bVar;
        j jVar2;
        String str3;
        nl.a aVar;
        String str4;
        String str5;
        j jVar3 = this.a;
        if (jVar3.j == Upload$UploadImpl.UploadState.PAUSE) {
            return;
        }
        for (ml.a aVar2 : jVar3.h) {
            if (aVar2 != null && aVar2.h != 2) {
                return;
            }
        }
        j jVar4 = this.a;
        if (jVar4.j == Upload$UploadImpl.UploadState.SUCCESS) {
            jVar4.f();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ml.b bVar2 = null;
        int i2 = 20799;
        long jCurrentTimeMillis2 = 0;
        try {
            JSONArray jSONArray = new JSONArray();
            int i3 = 0;
            while (true) {
                ml.a[] aVarArr = this.a.h;
                if (i3 >= aVarArr.length) {
                    break;
                }
                ml.a aVar3 = aVarArr[i3];
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("eTag", aVar3.e);
                jSONObject.put("partNumber", String.valueOf(aVar3.a));
                jSONArray.put(jSONObject);
                i3++;
                z = false;
                try {
                    e.toString();
                    bVar = new ml.b(e.getMessage());
                    i = z ? 20700 : 20701;
                    jVar2 = this.a;
                    if (jVar2.j == Upload$UploadImpl.UploadState.CANCEL) {
                        str3 = "BlockComplete cancel";
                    } else {
                        if (z) {
                            jVar2.f();
                            str3 = "success";
                        } else {
                            jVar2.g(bVar, false);
                            str3 = "failed";
                        }
                        i2 = i;
                    }
                    String str6 = str3;
                    this.a.getClass();
                    long length = this.a.i.length();
                    nl.a aVar4 = new nl.a("blockComplete");
                    aVar4.b(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Integer.valueOf(i2), str6, Long.valueOf(jCurrentTimeMillis), this.c);
                    aVar = aVar4;
                    j jVar5 = this.a;
                    String str7 = jVar5.e;
                    g gVar = jVar5.n;
                    aVar.c(str7, str, gVar.b, gVar.c, Long.valueOf(length));
                    android.taobao.windvane.cache.d.c(aVar);
                } catch (Throwable th) {
                    th = th;
                    i = z ? 20700 : 20701;
                    jVar = this.a;
                    if (jVar.j != Upload$UploadImpl.UploadState.CANCEL) {
                        if (z) {
                            str2 = "success";
                            jVar.f();
                        } else {
                            jVar.g(null, false);
                            str2 = "failed";
                        }
                        i2 = i;
                    } else {
                        str2 = "BlockComplete cancel";
                    }
                    String str8 = str2;
                    this.a.getClass();
                    long length2 = this.a.i.length();
                    nl.a aVar5 = new nl.a("blockComplete");
                    aVar5.b(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Integer.valueOf(i2), str8, Long.valueOf(jCurrentTimeMillis), this.c);
                    j jVar6 = this.a;
                    String str9 = jVar6.e;
                    g gVar2 = jVar6.n;
                    aVar5.c(str9, str, gVar2.b, gVar2.c, Long.valueOf(length2));
                    android.taobao.windvane.cache.d.c(aVar5);
                    throw th;
                }
            }
            HashMap map = new HashMap();
            j jVar7 = this.a;
            map.put("uploadId", jVar7.a);
            map.put("id", jVar7.b);
            String string = jSONArray.toString();
            int i4 = ol.c.a;
            map.put("parts", Base64.encodeToString(string.getBytes(), 11));
            this.a.k.getClass();
            map.put("md5", this.a.a());
            HashMap<String, String> mapC = this.a.c();
            mapC.put("X-Media-Session-Id", this.c);
            ol.j jVarA = ml.c.a(mapC, map);
            jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jVarA != null) {
                String strA = jVarA.a();
                String strC = ol.j.c(strA);
                try {
                    z = jVarA.b() && this.a.h(strA);
                    if (!z) {
                        try {
                            bVar2 = new ml.b(jVarA.a, strA);
                        } catch (Exception e) {
                            e = e;
                            str = strC;
                            e.toString();
                            bVar = new ml.b(e.getMessage());
                            if (z) {
                            }
                            jVar2 = this.a;
                            if (jVar2.j == Upload$UploadImpl.UploadState.CANCEL) {
                                str3 = "BlockComplete cancel";
                            } else {
                                if (z) {
                                    jVar2.f();
                                    str3 = "success";
                                } else {
                                    jVar2.g(bVar, false);
                                    str3 = "failed";
                                }
                                i2 = i;
                            }
                            String str10 = str3;
                            this.a.getClass();
                            long length3 = this.a.i.length();
                            nl.a aVar6 = new nl.a("blockComplete");
                            aVar6.b(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Integer.valueOf(i2), str10, Long.valueOf(jCurrentTimeMillis), this.c);
                            aVar = aVar6;
                            j jVar8 = this.a;
                            String str11 = jVar8.e;
                            g gVar3 = jVar8.n;
                            aVar.c(str11, str, gVar3.b, gVar3.c, Long.valueOf(length3));
                        } catch (Throwable th2) {
                            th = th2;
                            str = strC;
                            if (z) {
                            }
                            jVar = this.a;
                            if (jVar.j != Upload$UploadImpl.UploadState.CANCEL) {
                                if (z) {
                                    str2 = "success";
                                    jVar.f();
                                } else {
                                    jVar.g(null, false);
                                    str2 = "failed";
                                }
                                i2 = i;
                            } else {
                                str2 = "BlockComplete cancel";
                            }
                            String str12 = str2;
                            this.a.getClass();
                            long length4 = this.a.i.length();
                            nl.a aVar7 = new nl.a("blockComplete");
                            aVar7.b(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Integer.valueOf(i2), str12, Long.valueOf(jCurrentTimeMillis), this.c);
                            j jVar9 = this.a;
                            String str13 = jVar9.e;
                            g gVar4 = jVar9.n;
                            aVar7.c(str13, str, gVar4.b, gVar4.c, Long.valueOf(length4));
                            android.taobao.windvane.cache.d.c(aVar7);
                            throw th;
                        }
                    }
                    str4 = strC;
                } catch (Exception e2) {
                    e = e2;
                    str = strC;
                    z = false;
                } catch (Throwable th3) {
                    th = th3;
                    str = strC;
                    z = false;
                    if (z) {
                    }
                    jVar = this.a;
                    if (jVar.j != Upload$UploadImpl.UploadState.CANCEL) {
                        if (z) {
                            str2 = "success";
                            jVar.f();
                        } else {
                            jVar.g(null, false);
                            str2 = "failed";
                        }
                        i2 = i;
                    } else {
                        str2 = "BlockComplete cancel";
                    }
                    String str14 = str2;
                    this.a.getClass();
                    long length5 = this.a.i.length();
                    nl.a aVar8 = new nl.a("blockComplete");
                    aVar8.b(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Integer.valueOf(i2), str14, Long.valueOf(jCurrentTimeMillis), this.c);
                    j jVar10 = this.a;
                    String str15 = jVar10.e;
                    g gVar5 = jVar10.n;
                    aVar8.c(str15, str, gVar5.b, gVar5.c, Long.valueOf(length5));
                    android.taobao.windvane.cache.d.c(aVar8);
                    throw th;
                }
            } else {
                str4 = null;
                z = false;
            }
            i = z ? 20700 : 20701;
            j jVar11 = this.a;
            if (jVar11.j == Upload$UploadImpl.UploadState.CANCEL) {
                str5 = "BlockComplete cancel";
            } else {
                if (z) {
                    jVar11.f();
                    str5 = "success";
                } else {
                    jVar11.g(bVar2, false);
                    str5 = "failed";
                }
                i2 = i;
            }
            String str16 = str5;
            this.a.getClass();
            long length6 = this.a.i.length();
            nl.a aVar9 = new nl.a("blockComplete");
            aVar9.b(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Integer.valueOf(i2), str16, Long.valueOf(jCurrentTimeMillis), this.c);
            aVar = aVar9;
            j jVar12 = this.a;
            String str17 = jVar12.e;
            g gVar6 = jVar12.n;
            aVar.c(str17, str4, gVar6.b, gVar6.c, Long.valueOf(length6));
        } catch (Exception e3) {
            e = e3;
            str = null;
        } catch (Throwable th4) {
            th = th4;
            str = null;
        }
        android.taobao.windvane.cache.d.c(aVar);
    }

    public final byte[] b(ml.a aVar) {
        byte[] bArr = aVar.d;
        if (bArr == null || bArr.length == 0) {
            try {
                MappedByteBuffer mappedByteBuffer = this.b;
                int i = (int) aVar.b;
                byte[] bArr2 = new byte[(int) aVar.c];
                mappedByteBuffer.position(i);
                mappedByteBuffer.get(bArr2);
                aVar.d = bArr2;
            } catch (Exception e) {
                e.toString();
                ol.g.b(e);
            }
        }
        return aVar.d;
    }

    public final synchronized void c(RunnableC0011a runnableC0011a, ml.b bVar) {
        j jVar = this.a;
        Upload$UploadImpl.UploadState uploadState = jVar.j;
        if (uploadState != Upload$UploadImpl.UploadState.UPLOADING) {
            Objects.toString(uploadState);
            j jVar2 = this.a;
            if (jVar2.j == Upload$UploadImpl.UploadState.CANCEL) {
                jVar2.g(new ml.b(20499, "cancel"), true);
            }
            return;
        }
        int i = runnableC0011a.a.h;
        if (i == 0) {
            for (ml.a aVar : jVar.h) {
                if (aVar != null && aVar.h != 2) {
                    aVar.h = 3;
                }
            }
            this.a.g(bVar, false);
        } else if (i == 2) {
            jVar.r.a();
            a();
        }
    }

    public final boolean d(String str, ml.a aVar) {
        j jVar = this.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("uploadId");
            jVar.a = string;
            String string2 = jSONObject.getString("id");
            jVar.b = string2;
            aVar.e = jSONObject.getString("eTag");
            return (iu1.b.d(string) || iu1.b.d(string2)) ? false : true;
        } catch (JSONException e) {
            e.getMessage();
            ol.g.b(e);
            return false;
        }
    }
}
