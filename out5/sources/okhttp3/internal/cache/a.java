package okhttp3.internal.cache;

import androidx.fragment.app.g0;
import com.taobao.powermsg.common.protocol.MsgSubType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.i;
import kotlin.text.Regex;
import okhttp3.Protocol;
import okhttp3.d.C0135d;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.q;
import okhttp3.s;
import okhttp3.t;
import okhttp3.u;
import okhttp3.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yy1.g;
import yy1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements u {
    public static final C0136a b = new C0136a();

    @Nullable
    public final okhttp3.d a;

    /* JADX INFO: renamed from: okhttp3.internal.cache.a$a, reason: collision with other inner class name */
    public static final class C0136a {
        public static final d0 a(C0136a c0136a, d0 d0Var) {
            c0136a.getClass();
            if ((d0Var != null ? d0Var.h : null) == null) {
                return d0Var;
            }
            d0.a aVarI = d0Var.i();
            aVarI.g = null;
            return aVarI.a();
        }

        public static boolean b(String str) {
            return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
        }
    }

    public a(@Nullable okhttp3.d dVar) {
        this.a = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0263  */
    /* JADX WARN: Code duplicated, block: B:106:0x026b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0279  */
    /* JADX WARN: Code duplicated, block: B:110:0x027f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0287  */
    /* JADX WARN: Code duplicated, block: B:117:0x029a  */
    /* JADX WARN: Code duplicated, block: B:120:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:122:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:124:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:133:0x02e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:135:0x02e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:140:0x0312  */
    /* JADX WARN: Code duplicated, block: B:150:0x033f  */
    /* JADX WARN: Code duplicated, block: B:257:0x0573  */
    /* JADX WARN: Code duplicated, block: B:26:0x00da  */
    /* JADX WARN: Code duplicated, block: B:276:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:278:0x05da  */
    /* JADX WARN: Code duplicated, block: B:279:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:282:0x05f8  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // okhttp3.u
    @NotNull
    public final d0 a(@NotNull g gVar) throws Throwable {
        d0 d0VarA;
        int iX;
        long j;
        long j2;
        Date dateA;
        Date dateA2;
        Date dateA3;
        String str;
        String str2;
        String str3;
        c cVar;
        long j3;
        long jMin;
        String string;
        long time;
        int i;
        int i2;
        long millis;
        long millis2;
        String str4;
        String str5;
        c cVar2;
        long j4;
        d0.a aVarI;
        int i3;
        okhttp3.internal.connection.e eVar;
        Object obj;
        e0 e0Var;
        okhttp3.d.C0135d c0135d;
        String strA;
        String str6;
        DiskLruCache.Editor editor;
        DiskLruCache.Editor editor2;
        e0 e0Var2;
        okhttp3.internal.connection.e call = gVar.b;
        okhttp3.d dVar = this.a;
        if (dVar != null) {
            y request = gVar.f;
            i.f(request, "request");
            okhttp3.d.b bVar = okhttp3.d.b;
            t tVar = request.b;
            bVar.getClass();
            try {
                DiskLruCache.b bVarK = dVar.a.k(okhttp3.d.b.a(tVar));
                if (bVarK != null) {
                    try {
                        okhttp3.d.c cVar3 = new okhttp3.d.c((gz1.d0) bVarK.c.get(0));
                        s sVar = cVar3.b;
                        String str7 = cVar3.c;
                        String str8 = cVar3.a;
                        s sVar2 = cVar3.g;
                        String strA2 = sVar2.a("Content-Type");
                        String strA3 = sVar2.a("Content-Length");
                        y.a aVar = new y.a();
                        aVar.g(str8);
                        aVar.e(str7, null);
                        aVar.d(sVar);
                        y yVarB = aVar.b();
                        d0.a aVar2 = new d0.a();
                        aVar2.a = yVarB;
                        Protocol protocol = cVar3.d;
                        i.f(protocol, "protocol");
                        aVar2.b = protocol;
                        aVar2.c = cVar3.e;
                        String message = cVar3.f;
                        i.f(message, "message");
                        aVar2.d = message;
                        aVar2.c(sVar2);
                        aVar2.g = new okhttp3.d.a(bVarK, strA2, strA3);
                        aVar2.e = cVar3.h;
                        aVar2.k = cVar3.i;
                        aVar2.l = cVar3.j;
                        d0VarA = aVar2.a();
                        if (str8.equals(tVar.j) && str7.equals(request.c)) {
                            Set setC = okhttp3.d.b.c(d0VarA.g);
                            if (setC == null || !setC.isEmpty()) {
                                Iterator it = setC.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        String str9 = (String) it.next();
                                        if (!i.a(sVar.l(str9), request.d.l(str9))) {
                                        }
                                    }
                                }
                            }
                        }
                        e0 e0Var3 = d0VarA.h;
                        if (e0Var3 != null) {
                            wy1.d.c(e0Var3);
                        }
                    } catch (IOException unused) {
                        wy1.d.c(bVarK);
                    }
                    d0VarA = null;
                } else {
                    d0VarA = null;
                }
            } catch (IOException unused2) {
            }
        } else {
            d0VarA = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        y request2 = gVar.f;
        i.f(request2, "request");
        if (d0VarA != null) {
            j = d0VarA.l;
            j2 = d0VarA.m;
            s sVar3 = d0VarA.g;
            int size = sVar3.size();
            int i4 = 0;
            iX = -1;
            dateA = null;
            dateA2 = null;
            dateA3 = null;
            str = null;
            str2 = null;
            str3 = null;
            while (i4 < size) {
                String strC = sVar3.c(i4);
                long j5 = jCurrentTimeMillis;
                String strJ = sVar3.j(i4);
                int i5 = i4;
                if (kotlin.text.t.m(strC, "Date", true)) {
                    str3 = strJ;
                    dateA = yy1.c.a(strJ);
                } else if (kotlin.text.t.m(strC, "Expires", true)) {
                    dateA3 = yy1.c.a(strJ);
                } else if (kotlin.text.t.m(strC, "Last-Modified", true)) {
                    str2 = strJ;
                    dateA2 = yy1.c.a(strJ);
                } else if (kotlin.text.t.m(strC, "ETag", true)) {
                    str = strJ;
                } else if (kotlin.text.t.m(strC, "Age", true)) {
                    iX = wy1.d.x(-1, strJ);
                }
                i4 = i5 + 1;
                jCurrentTimeMillis = j5;
            }
        } else {
            iX = -1;
            j = 0;
            j2 = 0;
            dateA = null;
            dateA2 = null;
            dateA3 = null;
            str = null;
            str2 = null;
            str3 = null;
        }
        long j6 = jCurrentTimeMillis;
        if (d0VarA == null) {
            cVar = new c(request2, null);
        } else if (!(request2.b.a && d0VarA.f == null) && c.a.a(request2, d0VarA)) {
            okhttp3.e eVarA = request2.a;
            if (eVarA == null) {
                okhttp3.e.b bVar2 = okhttp3.e.n;
                s sVar4 = request2.d;
                bVar2.getClass();
                eVarA = okhttp3.e.b.a(sVar4);
                request2.a = eVarA;
            }
            if (!eVarA.a && request2.d.a("If-Modified-Since") == null && request2.d.a("If-None-Match") == null) {
                okhttp3.e eVarF = d0VarA.f();
                long jMax = dateA != null ? Math.max(0L, j2 - dateA.getTime()) : 0L;
                if (iX != -1) {
                    jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(iX));
                }
                long j7 = jMax + (j2 - j) + (j6 - j2);
                int i6 = d0VarA.f().c;
                if (i6 != -1) {
                    time = TimeUnit.SECONDS.toMillis(i6);
                } else {
                    if (dateA3 != null) {
                        time = dateA3.getTime() - (dateA != null ? dateA.getTime() : j2);
                        if (time <= 0) {
                            jMin = 0;
                        }
                        j3 = 0;
                    } else if (dateA2 == null) {
                        j3 = 0;
                        jMin = j3;
                    } else {
                        ArrayList arrayList = d0VarA.b.b.h;
                        if (arrayList == null) {
                            string = null;
                        } else {
                            StringBuilder sb = new StringBuilder();
                            t.l.getClass();
                            t.b.f(arrayList, sb);
                            string = sb.toString();
                        }
                        if (string == null) {
                            long time2 = (dateA != null ? dateA.getTime() : j) - dateA2.getTime();
                            j3 = 0;
                            if (time2 > 0) {
                                jMin = time2 / ((long) 10);
                            }
                        } else {
                            j3 = 0;
                        }
                        jMin = j3;
                    }
                    i = eVarA.c;
                    if (i != -1) {
                        jMin = Math.min(jMin, TimeUnit.SECONDS.toMillis(i));
                    }
                    i2 = eVarA.i;
                    if (i2 != -1) {
                        millis = TimeUnit.SECONDS.toMillis(i2);
                    } else {
                        millis = j3;
                    }
                    if (!eVarF.g || (i3 = eVarA.h) == -1) {
                        millis2 = j3;
                    } else {
                        millis2 = TimeUnit.SECONDS.toMillis(i3);
                    }
                    if (eVarF.a) {
                        if (str != null) {
                            str4 = "If-None-Match";
                            str5 = str;
                        } else if (dateA2 != null) {
                            str4 = "If-Modified-Since";
                            str5 = str2;
                        } else if (dateA != null) {
                            str4 = r5;
                            str5 = str3;
                        } else {
                            cVar = new c(request2, null);
                        }
                        s.a aVarE = request2.d.e();
                        i.c(str5);
                        aVarE.c(str4, str5);
                        y.a aVarA = request2.a();
                        aVarA.d(aVarE.d());
                        cVar2 = new c(aVarA.b(), d0VarA);
                        cVar = cVar2;
                    } else {
                        j4 = j7 + millis;
                        if (j4 < millis2 + jMin) {
                            aVarI = d0VarA.i();
                            if (j4 >= jMin) {
                                aVarI.f.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                            }
                            if (j7 > 86400000 && d0VarA.f().c == -1 && dateA3 == null) {
                                aVarI.f.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                            }
                            cVar2 = new c(null, aVarI.a());
                        } else {
                            if (str != null) {
                                str4 = "If-None-Match";
                                str5 = str;
                            } else if (dateA2 != null) {
                                str4 = "If-Modified-Since";
                                str5 = str2;
                            } else if (dateA != null) {
                                str4 = r5;
                                str5 = str3;
                            } else {
                                cVar = new c(request2, null);
                            }
                            s.a aVarE2 = request2.d.e();
                            i.c(str5);
                            aVarE2.c(str4, str5);
                            y.a aVarA2 = request2.a();
                            aVarA2.d(aVarE2.d());
                            cVar2 = new c(aVarA2.b(), d0VarA);
                        }
                        cVar = cVar2;
                    }
                }
                jMin = time;
                j3 = 0;
                i = eVarA.c;
                if (i != -1) {
                    jMin = Math.min(jMin, TimeUnit.SECONDS.toMillis(i));
                }
                i2 = eVarA.i;
                if (i2 != -1) {
                    millis = TimeUnit.SECONDS.toMillis(i2);
                } else {
                    millis = j3;
                }
                if (eVarF.g) {
                    millis2 = j3;
                } else {
                    millis2 = j3;
                }
                if (eVarF.a) {
                    j4 = j7 + millis;
                    if (j4 < millis2 + jMin) {
                        aVarI = d0VarA.i();
                        if (j4 >= jMin) {
                            aVarI.f.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (j7 > 86400000) {
                            aVarI.f.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        cVar2 = new c(null, aVarI.a());
                    } else {
                        if (str != null) {
                            str4 = "If-None-Match";
                            str5 = str;
                        } else if (dateA2 != null) {
                            str4 = "If-Modified-Since";
                            str5 = str2;
                        } else if (dateA != null) {
                            str4 = r5;
                            str5 = str3;
                        } else {
                            cVar = new c(request2, null);
                        }
                        s.a aVarE3 = request2.d.e();
                        i.c(str5);
                        aVarE3.c(str4, str5);
                        y.a aVarA3 = request2.a();
                        aVarA3.d(aVarE3.d());
                        cVar2 = new c(aVarA3.b(), d0VarA);
                    }
                    cVar = cVar2;
                } else {
                    if (str != null) {
                        str4 = "If-None-Match";
                        str5 = str;
                    } else if (dateA2 != null) {
                        str4 = "If-Modified-Since";
                        str5 = str2;
                    } else if (dateA != null) {
                        str4 = r5;
                        str5 = str3;
                    } else {
                        cVar = new c(request2, null);
                    }
                    s.a aVarE4 = request2.d.e();
                    i.c(str5);
                    aVarE4.c(str4, str5);
                    y.a aVarA4 = request2.a();
                    aVarA4.d(aVarE4.d());
                    cVar2 = new c(aVarA4.b(), d0VarA);
                    cVar = cVar2;
                }
            } else {
                cVar = new c(request2, null);
            }
        } else {
            cVar = new c(request2, null);
        }
        if (cVar.a == null) {
            eVar = null;
        } else {
            okhttp3.e eVarA2 = request2.a;
            if (eVarA2 == null) {
                okhttp3.e.b bVar3 = okhttp3.e.n;
                s sVar5 = request2.d;
                bVar3.getClass();
                eVarA2 = okhttp3.e.b.a(sVar5);
                request2.a = eVarA2;
            }
            if (eVarA2.j) {
                eVar = null;
                cVar = new c(null, null);
            } else {
                eVar = null;
            }
        }
        y yVar = cVar.a;
        d0 d0Var = cVar.b;
        okhttp3.d dVar2 = this.a;
        if (dVar2 != null) {
            synchronized (dVar2) {
            }
        }
        okhttp3.internal.connection.e eVar2 = !g0.b(call) ? eVar : call;
        if (eVar2 == null || (obj = eVar2.b) == null) {
            obj = q.a;
        }
        if (d0VarA != null && d0Var == null && (e0Var2 = d0VarA.h) != null) {
            wy1.d.c(e0Var2);
        }
        if (yVar == null && d0Var == null) {
            d0.a aVar3 = new d0.a();
            y request3 = gVar.f;
            i.f(request3, "request");
            aVar3.a = request3;
            Protocol protocol2 = Protocol.HTTP_1_1;
            i.f(protocol2, "protocol");
            aVar3.b = protocol2;
            aVar3.c = MsgSubType.connectReport;
            aVar3.d = "Unsatisfiable Request (only-if-cached)";
            aVar3.g = wy1.d.c;
            aVar3.k = -1L;
            aVar3.l = System.currentTimeMillis();
            d0 d0VarA2 = aVar3.a();
            obj.getClass();
            i.f(call, "call");
            return d0VarA2;
        }
        if (yVar == null) {
            i.c(d0Var);
            d0.a aVarI2 = d0Var.i();
            d0 d0VarA3 = C0136a.a(b, d0Var);
            d0.a.b("cacheResponse", d0VarA3);
            aVarI2.i = d0VarA3;
            d0 d0VarA4 = aVarI2.a();
            obj.getClass();
            i.f(call, "call");
            return d0VarA4;
        }
        if (d0Var != null || this.a != null) {
            obj.getClass();
            i.f(call, "call");
        }
        try {
            d0 d0VarC = gVar.c(yVar);
            if (d0Var != null) {
                if (d0VarC.e == 304) {
                    d0.a aVarI3 = d0Var.i();
                    C0136a c0136a = b;
                    s sVar6 = d0Var.g;
                    s sVar7 = d0VarC.g;
                    c0136a.getClass();
                    s.a aVar4 = new s.a();
                    int size2 = sVar6.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        String strC2 = sVar6.c(i7);
                        String strJ2 = sVar6.j(i7);
                        if (!"Warning".equalsIgnoreCase(strC2) || !kotlin.text.t.t(strJ2, "1", false)) {
                            if ("Content-Length".equalsIgnoreCase(strC2) || "Content-Encoding".equalsIgnoreCase(strC2) || "Content-Type".equalsIgnoreCase(strC2) || !C0136a.b(strC2) || sVar7.a(strC2) == null) {
                                aVar4.c(strC2, strJ2);
                            }
                        }
                    }
                    int size3 = sVar7.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        String strC3 = sVar7.c(i8);
                        if (!"Content-Length".equalsIgnoreCase(strC3) && !"Content-Encoding".equalsIgnoreCase(strC3) && !"Content-Type".equalsIgnoreCase(strC3) && C0136a.b(strC3)) {
                            aVar4.c(strC3, sVar7.j(i8));
                        }
                    }
                    aVarI3.c(aVar4.d());
                    aVarI3.k = d0VarC.l;
                    aVarI3.l = d0VarC.m;
                    C0136a c0136a2 = b;
                    d0 d0VarA5 = C0136a.a(c0136a2, d0Var);
                    d0.a.b("cacheResponse", d0VarA5);
                    aVarI3.i = d0VarA5;
                    d0 d0VarA6 = C0136a.a(c0136a2, d0VarC);
                    d0.a.b("networkResponse", d0VarA6);
                    aVarI3.h = d0VarA6;
                    d0 d0VarA7 = aVarI3.a();
                    e0 e0Var4 = d0VarC.h;
                    i.c(e0Var4);
                    e0Var4.close();
                    okhttp3.d dVar3 = this.a;
                    i.c(dVar3);
                    dVar3.h();
                    this.a.getClass();
                    okhttp3.d.c cVar4 = new okhttp3.d.c(d0VarA7);
                    e0 e0Var5 = d0Var.h;
                    if (e0Var5 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
                    }
                    DiskLruCache.b bVar4 = ((okhttp3.d.a) e0Var5).d;
                    try {
                        DiskLruCache.Editor editorI = bVar4.d.i(bVar4.b, bVar4.a);
                        if (editorI != null) {
                            try {
                                cVar4.c(editorI);
                                editorI.b();
                            } catch (IOException unused3) {
                                editor2 = editorI;
                                if (editor2 != 0) {
                                    try {
                                        editor2.a();
                                    } catch (IOException unused4) {
                                    }
                                }
                            }
                        }
                    } catch (IOException unused5) {
                        editor2 = eVar;
                    }
                    obj.getClass();
                    i.f(call, "call");
                    return d0VarA7;
                }
                e0 e0Var6 = d0Var.h;
                if (e0Var6 != null) {
                    wy1.d.c(e0Var6);
                }
            }
            d0.a aVarI4 = d0VarC.i();
            C0136a c0136a3 = b;
            d0 d0VarA8 = C0136a.a(c0136a3, d0Var);
            d0.a.b("cacheResponse", d0VarA8);
            aVarI4.i = d0VarA8;
            d0 d0VarA9 = C0136a.a(c0136a3, d0VarC);
            d0.a.b("networkResponse", d0VarA9);
            aVarI4.h = d0VarA9;
            d0 d0VarA10 = aVarI4.a();
            if (this.a != null) {
                if (yy1.e.a(d0VarA10) && c.a.a(yVar, d0VarA10)) {
                    okhttp3.d dVar4 = this.a;
                    dVar4.getClass();
                    y yVar2 = d0VarA10.b;
                    String method = yVar2.c;
                    i.f(method, "method");
                    try {
                        if (!method.equals("POST") && !method.equals("PATCH") && !method.equals("PUT") && !method.equals("DELETE") && !method.equals("MOVE")) {
                            if (method.equals("GET")) {
                                okhttp3.d.b.getClass();
                                if (okhttp3.d.b.c(d0VarA10.g).contains("*")) {
                                    c0135d = eVar;
                                } else {
                                    okhttp3.d.c cVar5 = new okhttp3.d.c(d0VarA10);
                                    try {
                                        DiskLruCache diskLruCache = dVar4.a;
                                        String strA4 = okhttp3.d.b.a(yVar2.b);
                                        Regex regex = DiskLruCache.s;
                                        DiskLruCache.Editor editorI2 = diskLruCache.i(-1L, strA4);
                                        if (editorI2 != null) {
                                            try {
                                                cVar5.c(editorI2);
                                                c0135d = dVar4.new C0135d(editorI2);
                                            } catch (IOException unused6) {
                                                editor = editorI2;
                                                if (editor != 0) {
                                                    editor.a();
                                                }
                                                c0135d = eVar;
                                            }
                                        } else {
                                            c0135d = eVar;
                                        }
                                    } catch (IOException unused7) {
                                        editor = eVar;
                                    }
                                }
                            } else {
                                c0135d = eVar;
                            }
                            if (c0135d != 0) {
                                okhttp3.d.C0135d.a aVar5 = c0135d.b;
                                e0 e0Var7 = d0VarA10.h;
                                i.c(e0Var7);
                                b bVar5 = new b(e0Var7.n(), c0135d, gz1.s.a(aVar5));
                                strA = d0VarA10.g.a("Content-Type");
                                if (strA != null) {
                                    str6 = strA;
                                } else {
                                    str6 = eVar;
                                }
                                long jH = d0VarA10.h.h();
                                d0.a aVarI5 = d0VarA10.i();
                                aVarI5.g = new h(str6, jH, gz1.s.b(bVar5));
                                d0VarA10 = aVarI5.a();
                            }
                            if (d0Var != null) {
                                obj.getClass();
                                i.f(call, "call");
                            }
                            return d0VarA10;
                        }
                        dVar4.f(yVar2);
                    } catch (IOException unused8) {
                    }
                    c0135d = eVar;
                    if (c0135d != 0) {
                        okhttp3.d.C0135d.a aVar6 = c0135d.b;
                        e0 e0Var8 = d0VarA10.h;
                        i.c(e0Var8);
                        b bVar6 = new b(e0Var8.n(), c0135d, gz1.s.a(aVar6));
                        strA = d0VarA10.g.a("Content-Type");
                        if (strA != null) {
                            str6 = strA;
                        } else {
                            str6 = eVar;
                        }
                        long jH2 = d0VarA10.h.h();
                        d0.a aVarI6 = d0VarA10.i();
                        aVarI6.g = new h(str6, jH2, gz1.s.b(bVar6));
                        d0VarA10 = aVarI6.a();
                    }
                    if (d0Var != null) {
                        obj.getClass();
                        i.f(call, "call");
                    }
                    return d0VarA10;
                }
                String method2 = yVar.c;
                i.f(method2, "method");
                if (method2.equals("POST") || method2.equals("PATCH") || method2.equals("PUT") || method2.equals("DELETE") || method2.equals("MOVE")) {
                    try {
                        this.a.f(yVar);
                    } catch (IOException unused9) {
                    }
                }
            }
            return d0VarA10;
        } catch (Throwable th) {
            if (d0VarA != null && (e0Var = d0VarA.h) != null) {
                wy1.d.c(e0Var);
            }
            throw th;
        }
    }
}
