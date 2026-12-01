package com.alibaba.analytics.core.sync;

import android.os.SystemClock;
import android.text.TextUtils;
import anet.channel.strategy.n;
import com.alibaba.analytics.core.config.f;
import com.alibaba.analytics.core.config.s;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.ut.mini.core.sign.UTBaseRequestAuthentication;
import com.ut.mini.core.sign.UTSecuritySDKRequestAuthentication;
import com.ut.mini.core.sign.UTSecurityThridRequestAuthentication;
import com.ut.mini.extend.UTExtendSwitch;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLHandshakeException;
import kh.e;
import mh.d;
import oh.i;
import oh.j;
import oh.l;
import oh.m;
import oh.o;
import oh.q;
import ph.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends UploadLog {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static b f8985m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f8986d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8987e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8988f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8989g = 200.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8990h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f8991i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8992j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8993k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8994l = true;

    public static b c() {
        if (f8985m == null) {
            synchronized (b.class) {
                try {
                    if (f8985m == null) {
                        f8985m = new b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f8985m;
    }

    public final void d() {
        String strE = e.e();
        if ("Wi-Fi".equalsIgnoreCase(strE)) {
            this.f8987e = 50;
        } else if (!"4G".equalsIgnoreCase(strE) && "3G".equalsIgnoreCase(strE)) {
            this.f8987e = 30;
        } else {
            this.f8987e = 40;
        }
        this.f8988f = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e() {
        List<? extends hh.b> listG;
        ph.e.d();
        fh.c cVar = fh.c.E;
        if (!e.f(cVar.f13359b)) {
            ph.e.f("UploadLogFromDB", "Network is Disconnected");
            return;
        }
        UploadLog.NetworkStatus networkStatus = UploadLog.NetworkStatus.ALL;
        UploadLog.NetworkStatus networkStatus2 = this.f8979c;
        if (networkStatus != networkStatus2 && networkStatus2 != UploadLog.a()) {
            ph.e.m("UploadLogFromDB", "current networkstatus", UploadLog.a(), "mAllowedNetworkStatus", this.f8979c);
            return;
        }
        if (this.f8986d) {
            return;
        }
        this.f8986d = true;
        try {
            this.f8991i = 0L;
            if (!h.a(cVar.f13359b)) {
                ph.e.f("UploadLogFromDB", "Other Process is Uploading, break");
                this.f8986d = false;
                h.b();
                return;
            }
            nh.b bVar = nh.b.f14890f;
            if (this.f8987e == -1) {
                d();
            }
            int i10 = this.f8987e;
            synchronized (bVar.f14894a) {
                listG = cVar.f13375r.g(Log.class, null, "priority DESC , time DESC ", i10);
            }
            if (listG != null && listG.size() != 0) {
                if (this.f8992j <= 0) {
                    this.f8992j = this.f8977a;
                }
                ph.e.f("UploadLogFromDB", "mUploadIndex", Integer.valueOf(this.f8992j), "mMaxUploadTimes", Integer.valueOf(this.f8977a));
                if (f(listG, this.f8992j == this.f8977a)) {
                    this.f8992j = this.f8977a;
                } else {
                    int i11 = this.f8992j - 1;
                    this.f8992j = i11;
                    if (i11 > 0) {
                        o.f15157c.getClass();
                        o.a("i");
                    } else {
                        this.f8992j = this.f8977a;
                    }
                }
                this.f8986d = false;
                h.b();
                return;
            }
            ph.e.f("UploadLogFromDB", "logs is null");
            this.f8992j = this.f8977a;
            this.f8986d = false;
            this.f8986d = false;
            h.b();
        } catch (Throwable th2) {
            try {
                ph.e.h("UploadLogFromDB", th2, new Object[0]);
            } finally {
                this.f8986d = false;
                h.b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:267:0x0593  */
    /* JADX WARN: Code duplicated, block: B:269:0x059a  */
    /* JADX WARN: Code duplicated, block: B:272:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:273:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:276:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:277:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:279:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:283:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:300:0x04d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ec  */
    public final boolean f(List<Log> list, boolean z10) throws Exception {
        char c10;
        int i10;
        HashMap map;
        byte[] bArrC;
        char c11;
        char c12;
        oh.b bVarE;
        boolean zA;
        long j10;
        float f10;
        int i11;
        Throwable th2;
        DataOutputStream dataOutputStream;
        DataOutputStream dataOutputStream2;
        DataOutputStream dataOutputStream3;
        Throwable th3;
        DataInputStream dataInputStream;
        DataInputStream dataInputStream2;
        HashMap<String, String> mapB;
        int size;
        mh.c cVar;
        ph.e.f("UploadLogFromDB", "firstRequest", Boolean.valueOf(z10), "firstLaunch", Boolean.valueOf(this.f8993k));
        this.f8993k = false;
        if (list.size() == 0) {
            map = null;
            c10 = 5;
            i10 = 3;
        } else {
            HashMap map2 = new HashMap();
            ArrayList arrayList = null;
            int length = 0;
            ArrayList arrayList2 = null;
            c10 = 5;
            for (int i12 = 0; i12 < list.size(); i12++) {
                Log log = list.get(i12);
                if (length > 5242880) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(log);
                    ph.e.f("UploadLogFromDB", "log delay to upload because totalUploadSize Exceed. log", log, "totalUploadSize", Integer.valueOf(length));
                } else {
                    f fVarG = f.g();
                    synchronized (fVarG) {
                        HashMap map3 = fVarG.f8900d;
                        if (map3 != null && map3.size() > 0) {
                            if (f.g().d(com.alibaba.analytics.core.logbuilder.b.c(log.getContent()))) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(log);
                                if (list.get(i12).priority.compareToIgnoreCase(Log.DEFAULT_PRIORITY) >= 0) {
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    arrayList2.add(list.get(i12));
                                }
                                ph.e.f("UploadLogFromDB", "log delay to upload because delay config. log", log);
                            }
                        }
                        StringBuilder sb2 = (StringBuilder) map2.get(log.eventId);
                        if (sb2 == null) {
                            sb2 = new StringBuilder();
                            map2.put(log.eventId, sb2);
                        } else {
                            sb2.append((char) 1);
                            length++;
                        }
                        String content = list.get(i12).getContent();
                        sb2.append(content);
                        length += content.length();
                    }
                }
            }
            i10 = 3;
            if (arrayList != null) {
                list.removeAll(arrayList);
            }
            if (arrayList2 != null) {
                for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                    ((Log) arrayList2.get(i13)).priority = "2";
                }
                nh.b.f14890f.e(arrayList2);
            }
            map = new HashMap();
            this.f8990h = length;
            for (String str : map2.keySet()) {
                map.put(str, ((StringBuilder) map2.get(str)).toString());
            }
            if (list.size() > 0) {
                this.f8989g = this.f8990h / list.size();
            }
            ph.e.f("UploadLogFromDB", "averagePackageSize", Float.valueOf(this.f8989g), "mUploadByteSize", Integer.valueOf(this.f8990h), "count", Integer.valueOf(list.size()));
        }
        if (map == null || map.size() == 0) {
            ph.e.f("UploadLogFromDB", "postDataMap is null");
            this.f8986d = false;
            return true;
        }
        if (fh.c.E.j()) {
            jh.e.a().f14250e = false;
        } else {
            if (this.f8994l && z10 && j.a().f15130f == 2 && j.a().b() == 0 && mh.f.a().f14756d == 0) {
                d dVar = mh.f.a().f14754b;
                if (dVar == null || (cVar = dVar.f14749a) == null || cVar.f14748g) {
                    size = 0;
                } else {
                    List<anet.channel.strategy.d> listE = n.a().e(i.d().f15119a.f15114a, cVar.f14746e);
                    mh.c.b(listE);
                    if (listE != null) {
                        size = listE.size();
                    } else {
                        size = 0;
                    }
                }
                if (size > 0) {
                    ph.e.f("UploadLogFromDB", "forceCloseSession");
                    l.b();
                    this.f8994l = false;
                }
            }
            if (l.f()) {
                oh.h hVarC = j.a().c();
                String str2 = hVarC.f15114a;
                Integer numValueOf = Integer.valueOf(hVarC.f15115b);
                Integer numValueOf2 = Integer.valueOf(hVarC.f15116c);
                Object[] objArr = new Object[6];
                objArr[0] = "CreateSession tnet host";
                objArr[1] = str2;
                objArr[2] = "port";
                objArr[i10] = numValueOf;
                objArr[4] = "type";
                objArr[c10] = numValueOf2;
                ph.e.f("UploadLogFromDB", objArr);
                if (hVarC.f15116c == 1) {
                    jh.e.a().f14250e = true;
                } else {
                    jh.e.a().f14250e = false;
                }
            } else {
                j jVarA = j.a();
                if (jVarA.f15126b == null) {
                    jVarA.f15126b = jVarA.c();
                }
                oh.h hVar = jVarA.f15126b;
                String str3 = hVar.f15114a;
                Integer numValueOf3 = Integer.valueOf(hVar.f15115b);
                Integer numValueOf4 = Integer.valueOf(hVar.f15116c);
                Object[] objArr2 = new Object[6];
                objArr2[0] = "TempSession tnet host";
                objArr2[1] = str3;
                objArr2[2] = "port";
                objArr2[i10] = numValueOf3;
                objArr2[4] = "type";
                objArr2[c10] = numValueOf4;
                ph.e.f("UploadLogFromDB", objArr2);
            }
        }
        try {
            bArrC = oh.a.c(map, 1, z10);
        } catch (Exception e10) {
            ph.e.i(null, e10.toString());
            bArrC = null;
        }
        if (bArrC == null) {
            int i14 = this.f8987e / 2;
            this.f8987e = i14;
            if (i14 < 1) {
                this.f8987e = 1;
                this.f8988f = 0;
            } else if (i14 > 350) {
                this.f8987e = 350;
            }
            ph.e.f("UploadLogFromDB", "winsize", Integer.valueOf(this.f8987e));
        } else {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            fh.c cVar2 = fh.c.E;
            if (cVar2.j()) {
                int i15 = q.f15159a;
                ph.e.d();
                bVarE = new oh.b();
                try {
                    c11 = 6;
                    try {
                        oh.c cVarB = oh.c.b();
                        c12 = 4;
                        try {
                            ph.e.f(CodeInputView.EMPTY_TEXT, "mHttpsUrl", cVarB.f15110a);
                            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(cVarB.f15110a).openConnection();
                            if (httpURLConnection != null) {
                                httpURLConnection.setDoOutput(true);
                                httpURLConnection.setDoInput(true);
                                try {
                                    httpURLConnection.setRequestMethod("POST");
                                    httpURLConnection.setUseCaches(false);
                                    httpURLConnection.setConnectTimeout(10000);
                                    httpURLConnection.setReadTimeout(60000);
                                    httpURLConnection.setInstanceFollowRedirects(true);
                                    httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                                    httpURLConnection.setRequestProperty("Charset", "UTF-8");
                                    String str4 = cVar2.f13360c;
                                    if (!TextUtils.isEmpty(str4)) {
                                        httpURLConnection.setRequestProperty("x-k", str4);
                                    }
                                    try {
                                        UTBaseRequestAuthentication uTBaseRequestAuthentication = cVar2.f13361d;
                                        if (uTBaseRequestAuthentication != null) {
                                            String sign = uTBaseRequestAuthentication.getSign(ph.f.a(bArrC));
                                            ph.e.f(CodeInputView.EMPTY_TEXT, "signValue", sign);
                                            httpURLConnection.setRequestProperty("x-s", sign);
                                            if (uTBaseRequestAuthentication instanceof UTBaseRequestAuthentication) {
                                                if (uTBaseRequestAuthentication.isEncode()) {
                                                    httpURLConnection.setRequestProperty("x-t", "2");
                                                    ph.e.f(CodeInputView.EMPTY_TEXT, "x-t", 2);
                                                } else {
                                                    httpURLConnection.setRequestProperty("x-t", Log.DEFAULT_PRIORITY);
                                                    ph.e.f(CodeInputView.EMPTY_TEXT, "x-t", Integer.valueOf(i10));
                                                }
                                            } else if ((uTBaseRequestAuthentication instanceof UTSecuritySDKRequestAuthentication) || (uTBaseRequestAuthentication instanceof UTSecurityThridRequestAuthentication)) {
                                                httpURLConnection.setRequestProperty("x-t", "1");
                                                ph.e.f(CodeInputView.EMPTY_TEXT, "x-t", 1);
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        ph.e.h(CodeInputView.EMPTY_TEXT, th4, new Object[0]);
                                    }
                                    if ((UTExtendSwitch.bXmodule && s.f8952a) && (mapB = m.a().b()) != null && !mapB.isEmpty()) {
                                        for (Map.Entry<String, String> entry : mapB.entrySet()) {
                                            String key = entry.getKey();
                                            String value = entry.getValue();
                                            if (value == null || value.isEmpty()) {
                                                value = CodeInputView.EMPTY_TEXT;
                                            }
                                            httpURLConnection.setRequestProperty(key, value);
                                        }
                                    }
                                    if (ph.e.f15322a) {
                                        ph.e.f("UrlWrapper", httpURLConnection.getRequestProperties());
                                    }
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    try {
                                        try {
                                            httpURLConnection.connect();
                                            if (bArrC.length > 0) {
                                                dataOutputStream3 = new DataOutputStream(httpURLConnection.getOutputStream());
                                                try {
                                                    dataOutputStream3.write(bArrC);
                                                    dataOutputStream3.flush();
                                                } catch (SSLHandshakeException e11) {
                                                    e = e11;
                                                    dataOutputStream2 = dataOutputStream3;
                                                    ph.e.f(CodeInputView.EMPTY_TEXT, e);
                                                    bVarE.f15105c = System.currentTimeMillis() - jCurrentTimeMillis;
                                                    if (dataOutputStream2 != null) {
                                                        try {
                                                            dataOutputStream2.close();
                                                        } catch (IOException e12) {
                                                            ph.e.f(CodeInputView.EMPTY_TEXT, e12);
                                                        }
                                                    }
                                                } catch (Exception e13) {
                                                    e = e13;
                                                    dataOutputStream2 = dataOutputStream3;
                                                    ph.e.f(CodeInputView.EMPTY_TEXT, e);
                                                    bVarE.f15105c = System.currentTimeMillis() - jCurrentTimeMillis;
                                                    if (dataOutputStream2 != null) {
                                                        try {
                                                            dataOutputStream2.close();
                                                        } catch (IOException e14) {
                                                            ph.e.f(CodeInputView.EMPTY_TEXT, e14);
                                                        }
                                                    }
                                                } catch (Throwable th5) {
                                                    th2 = th5;
                                                    dataOutputStream = dataOutputStream3;
                                                    if (dataOutputStream == null) {
                                                        throw th2;
                                                    }
                                                    try {
                                                        dataOutputStream.close();
                                                        throw th2;
                                                    } catch (IOException e15) {
                                                        ph.e.f(CodeInputView.EMPTY_TEXT, e15);
                                                        throw th2;
                                                    }
                                                }
                                            } else {
                                                dataOutputStream3 = null;
                                            }
                                            if (dataOutputStream3 != null) {
                                                try {
                                                    dataOutputStream3.close();
                                                } catch (IOException e16) {
                                                    ph.e.f(CodeInputView.EMPTY_TEXT, e16);
                                                }
                                            }
                                            jElapsedRealtime = jElapsedRealtime;
                                            bVarE.f15105c = System.currentTimeMillis() - jCurrentTimeMillis;
                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                            try {
                                                DataInputStream dataInputStream3 = new DataInputStream(httpURLConnection.getInputStream());
                                                try {
                                                    byte[] bArr = new byte[2048];
                                                    while (true) {
                                                        int i16 = dataInputStream3.read(bArr, 0, 2048);
                                                        if (i16 != -1) {
                                                            byteArrayOutputStream.write(bArr, 0, i16);
                                                        } else {
                                                            try {
                                                                break;
                                                            } catch (Exception e17) {
                                                                ph.e.f(CodeInputView.EMPTY_TEXT, e17);
                                                            }
                                                        }
                                                    }
                                                    dataInputStream3.close();
                                                } catch (IOException e18) {
                                                    e = e18;
                                                    dataInputStream2 = dataInputStream3;
                                                    try {
                                                        ph.e.f(CodeInputView.EMPTY_TEXT, e);
                                                        if (dataInputStream2 != null) {
                                                            try {
                                                                dataInputStream2.close();
                                                            } catch (Exception e19) {
                                                                ph.e.f(CodeInputView.EMPTY_TEXT, e19);
                                                            }
                                                        }
                                                    } catch (Throwable th6) {
                                                        th3 = th6;
                                                        dataInputStream = dataInputStream2;
                                                        if (dataInputStream != null) {
                                                            throw th3;
                                                        }
                                                        try {
                                                            dataInputStream.close();
                                                            throw th3;
                                                        } catch (Exception e20) {
                                                            ph.e.f(CodeInputView.EMPTY_TEXT, e20);
                                                            throw th3;
                                                        }
                                                    }
                                                } catch (Throwable th7) {
                                                    th3 = th7;
                                                    dataInputStream = dataInputStream3;
                                                    if (dataInputStream != null) {
                                                        throw th3;
                                                    }
                                                    dataInputStream.close();
                                                    throw th3;
                                                }
                                            } catch (IOException e21) {
                                                e = e21;
                                                dataInputStream2 = null;
                                            } catch (Throwable th8) {
                                                th3 = th8;
                                                dataInputStream = null;
                                            }
                                            if (byteArrayOutputStream.size() > 0) {
                                                int iF = oh.a.f(byteArrayOutputStream.toByteArray());
                                                int i17 = q.f15159a;
                                                bVarE.f15103a = iF;
                                                bVarE.f15107e = oh.a.f15094a;
                                            }
                                        } catch (Throwable th9) {
                                            th2 = th9;
                                            dataOutputStream = dataOutputStream2;
                                        }
                                    } catch (SSLHandshakeException e22) {
                                        e = e22;
                                        dataOutputStream2 = null;
                                    } catch (Exception e23) {
                                        e = e23;
                                        dataOutputStream2 = null;
                                    } catch (Throwable th10) {
                                        th2 = th10;
                                        dataOutputStream = null;
                                    }
                                } catch (ProtocolException e24) {
                                    jElapsedRealtime = jElapsedRealtime;
                                    ph.e.h(CodeInputView.EMPTY_TEXT, e24, new Object[0]);
                                }
                            } else {
                                jElapsedRealtime = jElapsedRealtime;
                            }
                        } catch (MalformedURLException e25) {
                            e = e25;
                            jElapsedRealtime = jElapsedRealtime;
                            ph.e.h(CodeInputView.EMPTY_TEXT, e, new Object[0]);
                        } catch (IOException e26) {
                            e = e26;
                            jElapsedRealtime = jElapsedRealtime;
                            ph.e.h(CodeInputView.EMPTY_TEXT, e, new Object[0]);
                        }
                    } catch (MalformedURLException e27) {
                        e = e27;
                        c12 = 4;
                        ph.e.h(CodeInputView.EMPTY_TEXT, e, new Object[0]);
                        zA = bVarE.a();
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        j10 = jElapsedRealtime2 - jElapsedRealtime;
                        if (j10 >= 0) {
                            f10 = this.f8990h / j10;
                            if (!zA) {
                                if (j10 <= 45000) {
                                    this.f8987e = (int) ((((double) (f10 * 45000.0f)) / ((double) this.f8989g)) - ((double) this.f8988f));
                                }
                                return false;
                            }
                            this.f8987e /= 2;
                            this.f8988f++;
                            i11 = this.f8987e;
                            if (i11 < 1) {
                                this.f8987e = 1;
                                this.f8988f = 0;
                            } else if (i11 > 350) {
                                this.f8987e = 350;
                            }
                            ph.e.f("UploadLogFromDB", "winsize", Integer.valueOf(this.f8987e));
                        }
                        j.a().d(bVarE);
                        if (zA) {
                            fh.c cVar3 = fh.c.E;
                            this.f8991i += (long) nh.b.f14890f.c(list);
                            try {
                                UploadLog.b(bVarE.f15107e);
                            } catch (Exception unused) {
                            }
                        }
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        Boolean boolValueOf = Boolean.valueOf(zA);
                        Integer numValueOf5 = Integer.valueOf(list.size());
                        Long lValueOf = Long.valueOf(j10);
                        Long lValueOf2 = Long.valueOf(jElapsedRealtime3 - jElapsedRealtime2);
                        Object[] objArr3 = new Object[8];
                        objArr3[0] = "isSendSuccess";
                        objArr3[1] = boolValueOf;
                        objArr3[2] = "upload log count";
                        objArr3[i10] = numValueOf5;
                        objArr3[c12] = "upload consume";
                        objArr3[c10] = lValueOf;
                        objArr3[c11] = "delete consume";
                        objArr3[7] = lValueOf2;
                        ph.e.j("UploadLogFromDB", objArr3);
                        Thread.sleep(100L);
                        return false;
                    } catch (IOException e28) {
                        e = e28;
                        c12 = 4;
                        ph.e.h(CodeInputView.EMPTY_TEXT, e, new Object[0]);
                        zA = bVarE.a();
                        long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                        j10 = jElapsedRealtime4 - jElapsedRealtime;
                        if (j10 >= 0) {
                            f10 = this.f8990h / j10;
                            if (!zA) {
                                if (j10 <= 45000) {
                                    this.f8987e = (int) ((((double) (f10 * 45000.0f)) / ((double) this.f8989g)) - ((double) this.f8988f));
                                }
                                return false;
                            }
                            this.f8987e /= 2;
                            this.f8988f++;
                            i11 = this.f8987e;
                            if (i11 < 1) {
                                this.f8987e = 1;
                                this.f8988f = 0;
                            } else if (i11 > 350) {
                                this.f8987e = 350;
                            }
                            ph.e.f("UploadLogFromDB", "winsize", Integer.valueOf(this.f8987e));
                        }
                        j.a().d(bVarE);
                        if (zA) {
                            fh.c cVar4 = fh.c.E;
                            this.f8991i += (long) nh.b.f14890f.c(list);
                            UploadLog.b(bVarE.f15107e);
                        }
                        long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                        Boolean boolValueOf2 = Boolean.valueOf(zA);
                        Integer numValueOf6 = Integer.valueOf(list.size());
                        Long lValueOf3 = Long.valueOf(j10);
                        Long lValueOf4 = Long.valueOf(jElapsedRealtime5 - jElapsedRealtime4);
                        Object[] objArr4 = new Object[8];
                        objArr4[0] = "isSendSuccess";
                        objArr4[1] = boolValueOf2;
                        objArr4[2] = "upload log count";
                        objArr4[i10] = numValueOf6;
                        objArr4[c12] = "upload consume";
                        objArr4[c10] = lValueOf3;
                        objArr4[c11] = "delete consume";
                        objArr4[7] = lValueOf4;
                        ph.e.j("UploadLogFromDB", objArr4);
                        Thread.sleep(100L);
                        return false;
                    }
                } catch (MalformedURLException e29) {
                    e = e29;
                    c11 = 6;
                } catch (IOException e30) {
                    e = e30;
                    c11 = 6;
                }
            } else {
                jElapsedRealtime = jElapsedRealtime;
                c11 = 6;
                c12 = 4;
                bVarE = l.e(bArrC);
                bVarE.f15108f = z10;
            }
            zA = bVarE.a();
            long jElapsedRealtime6 = SystemClock.elapsedRealtime();
            j10 = jElapsedRealtime6 - jElapsedRealtime;
            if (j10 >= 0) {
                f10 = this.f8990h / j10;
                if (!zA) {
                    this.f8987e /= 2;
                    this.f8988f++;
                } else if (j10 <= 45000) {
                    this.f8987e = (int) ((((double) (f10 * 45000.0f)) / ((double) this.f8989g)) - ((double) this.f8988f));
                }
                i11 = this.f8987e;
                if (i11 < 1) {
                    this.f8987e = 1;
                    this.f8988f = 0;
                } else if (i11 > 350) {
                    this.f8987e = 350;
                }
                ph.e.f("UploadLogFromDB", "winsize", Integer.valueOf(this.f8987e));
            }
            j.a().d(bVarE);
            if (zA) {
                fh.c cVar5 = fh.c.E;
                this.f8991i += (long) nh.b.f14890f.c(list);
                UploadLog.b(bVarE.f15107e);
            }
            long jElapsedRealtime7 = SystemClock.elapsedRealtime();
            Boolean boolValueOf3 = Boolean.valueOf(zA);
            Integer numValueOf7 = Integer.valueOf(list.size());
            Long lValueOf5 = Long.valueOf(j10);
            Long lValueOf6 = Long.valueOf(jElapsedRealtime7 - jElapsedRealtime6);
            Object[] objArr5 = new Object[8];
            objArr5[0] = "isSendSuccess";
            objArr5[1] = boolValueOf3;
            objArr5[2] = "upload log count";
            objArr5[i10] = numValueOf7;
            objArr5[c12] = "upload consume";
            objArr5[c10] = lValueOf5;
            objArr5[c11] = "delete consume";
            objArr5[7] = lValueOf6;
            ph.e.j("UploadLogFromDB", objArr5);
            try {
                Thread.sleep(100L);
            } catch (Throwable th11) {
                ph.e.l("UploadLogFromDB", th11, new Object[0]);
            }
        }
        return false;
    }
}
