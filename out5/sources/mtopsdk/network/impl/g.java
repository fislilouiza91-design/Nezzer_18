package mtopsdk.network.impl;

import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import anetwork.channel.aidl.DefaultFinishEvent;
import com.braintreepayments.api.c3;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.network.domain.NetworkStats;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g implements anetwork.channel.f, anetwork.channel.e, anetwork.channel.c {
    public b B;
    public final c D;
    public final by1.e E;
    public final String d;
    public final int e;
    public volatile boolean j;
    public int v;
    public byte[] w;
    public int x;
    public int y;
    public Map<String, List<String>> z;
    public final AtomicInteger a = new AtomicInteger(0);
    public final AtomicInteger b = new AtomicInteger(0);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public volatile boolean f = false;
    public volatile boolean g = false;
    public volatile boolean h = false;
    public volatile boolean i = false;
    public volatile long k = 0;
    public volatile long l = 0;
    public volatile long m = 0;
    public volatile long n = 0;
    public volatile long o = 0;
    public volatile long p = 0;
    public volatile long q = 0;
    public final AtomicInteger r = new AtomicInteger(0);
    public final AtomicInteger s = new AtomicInteger(0);
    public final AtomicBoolean t = new AtomicBoolean(false);
    public final AtomicLong u = new AtomicLong(0);
    public ByteArrayOutputStream A = null;
    public String C = "";

    public class a implements Runnable {
        public final /* synthetic */ DefaultFinishEvent a;

        public a(DefaultFinishEvent defaultFinishEvent) {
            this.a = defaultFinishEvent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ByteArrayOutputStream byteArrayOutputStream = g.this.A;
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                } catch (Exception unused) {
                }
            }
            g gVar = g.this;
            DefaultFinishEvent defaultFinishEvent = this.a;
            if (gVar.c.get()) {
                TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", gVar.d, "[callFinish] read timeout finish.");
                return;
            }
            b bVar = gVar.B;
            if (bVar != null) {
                bVar.b = true;
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                gVar.d(defaultFinishEvent);
                if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.b("mtopsdk.StreamNetworkListenerAdapter", gVar.d, "[callFinish] execute onFinishTask time[ms] " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
            } catch (Exception e) {
                TBSdkLog.e("mtopsdk.StreamNetworkListenerAdapter", gVar.d, "[callFinish]execute onFinishTask error.", e);
            }
        }
    }

    public class b implements Runnable {
        public volatile long a = 0;
        public volatile boolean b = false;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.b || g.this.h || System.currentTimeMillis() < this.a) {
                return;
            }
            g.this.c.set(true);
            TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", g.this.d, "[BodyTimeoutChecker] read timeout.");
            g gVar = g.this;
            String str = gVar.d;
            mtopsdk.mtop.util.e.j(str != null ? str.hashCode() : gVar.hashCode(), new k(gVar));
        }
    }

    public g(c cVar, by1.e eVar, String str, int i) {
        this.e = 10000;
        this.j = false;
        this.D = cVar;
        this.E = eVar;
        this.d = str;
        if (i > 0) {
            this.e = i;
        }
        this.j = tx1.c.q.l;
    }

    public static void a(g gVar, byte[] bArr, int i) {
        gVar.getClass();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayListB = dy1.b.b(i, bArr);
            TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", gVar.d, "[------parseAndCallback] index = " + arrayListB.size());
            if (arrayListB.size() > 0) {
                Iterator it = arrayListB.iterator();
                while (it.hasNext()) {
                    gVar.e(bArr, (Pair) it.next());
                }
                if (gVar.m <= 0) {
                    gVar.m = System.currentTimeMillis() - jCurrentTimeMillis;
                }
                gVar.c();
            }
        } catch (Throwable th) {
            TBSdkLog.e("mtopsdk.StreamNetworkListenerAdapter", gVar.d, "[parseAndCallback] failed.", th);
        }
    }

    public static int b(g gVar, byte[] bArr) {
        gVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (gVar.w == null) {
            gVar.w = new byte[16384];
            gVar.v = 0;
        }
        int length = gVar.v + bArr.length;
        int length2 = gVar.w.length;
        AtomicBoolean atomicBoolean = gVar.t;
        if (length2 < length) {
            if (!atomicBoolean.get()) {
                gVar.r.getAndAdd(1);
            }
            byte[] bArr2 = new byte[Math.max(length, gVar.w.length + 16384)];
            byte[] bArr3 = gVar.w;
            System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
            gVar.w = bArr2;
        }
        System.arraycopy(bArr, 0, gVar.w, gVar.v, bArr.length);
        gVar.v += bArr.length;
        if (!atomicBoolean.get()) {
            gVar.u.getAndAdd(System.currentTimeMillis() - jCurrentTimeMillis);
        }
        return gVar.v;
    }

    public final void c() throws IOException {
        String string;
        TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", this.d, "[callbackDataAndResetStatus] id: " + this.C);
        this.A.flush();
        byte[] byteArray = this.A.toByteArray();
        if (byteArray == null || byteArray.length == 0) {
            TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", this.d, "[onReceiveData] bytes is null.");
        } else if (this.c.get()) {
            TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", this.d, "[onReceiveData] read timeout finish.");
        } else if (this.h) {
            String str = new String(byteArray);
            String string2 = "";
            if (TextUtils.isEmpty(str)) {
                string = "";
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    string = jSONObject.getString("x-retcode");
                    try {
                        string2 = jSONObject.getString("x-bin-length");
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    string = "";
                }
            }
            if (this.z == null) {
                this.z = new HashMap();
            }
            if (!TextUtils.isEmpty(string)) {
                this.z.put("x-retcode", new ArrayList(Collections.singleton(string)));
            }
            if (!TextUtils.isEmpty(string2)) {
                this.z.put("x-bin-length", new ArrayList(Collections.singleton(string2)));
            }
        } else {
            if (this.l <= 0 && this.k > 0) {
                this.l = System.currentTimeMillis() - this.k;
            }
            if (!this.t.get()) {
                this.t.set(true);
            }
            by1.f fVar = new by1.f();
            fVar.c = this.C;
            fVar.d = this.l;
            fVar.e = this.m;
            fVar.f = this.r.get();
            fVar.h = this.s.get();
            fVar.g = this.u.get();
            fVar.i = this.o;
            cy1.c.a aVar = new cy1.c.a();
            aVar.a = this.D.a;
            aVar.b = this.x;
            aVar.c = this.y;
            aVar.e = new HashMap(this.z);
            aVar.h = byteArray;
            aVar.i = fVar;
            cy1.c cVarA = aVar.a();
            by1.e eVar = this.E;
            if (eVar instanceof vx1.e) {
                vx1.e eVar2 = (vx1.e) eVar;
                eVar2.getClass();
                d3.c cVar = new d3.c(eVar2, cVarA, 1);
                hx1.a aVar2 = eVar2.a;
                MtopNetworkProp mtopNetworkProp = aVar2.d;
                if (mtopNetworkProp.useThreadSwitchOpt) {
                    cVar.run();
                } else {
                    Handler handler = mtopNetworkProp.handler;
                    aVar2.h.getClass();
                    nx1.a.e(handler, cVar);
                }
            }
        }
        this.A.reset();
        this.i = false;
        if (this.B == null) {
            b bVar = new b();
            this.B = bVar;
            long j = this.e;
            bVar.a = System.currentTimeMillis() + j;
            mtopsdk.mtop.util.e.f().schedule(bVar, j, TimeUnit.MILLISECONDS);
            return;
        }
        if (this.h) {
            return;
        }
        b bVar2 = this.B;
        bVar2.getClass();
        bVar2.a = System.currentTimeMillis() + ((long) g.this.e);
    }

    public final void d(DefaultFinishEvent defaultFinishEvent) {
        byte[] bArr;
        if (this.E == null) {
            TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", this.d, "[onFinishTask]networkCallback is null");
            return;
        }
        by1.f fVar = null;
        if (this.f) {
            bArr = this.A != null ? new byte[0] : null;
        } else {
            bArr = this.w;
        }
        j jVar = new j(bArr);
        if (this.f) {
            fVar = new by1.f();
            fVar.a = this.a.get();
            fVar.b = this.b.get();
            fVar.j = this.q;
        }
        if (this.z == null) {
            this.z = new HashMap();
        }
        if (TextUtils.isEmpty(fx1.a.a("x-retcode", this.z))) {
            this.z.put("x-retcode", new ArrayList(Collections.singleton("ANDROID_SYS_STREAM_UNKNOWN_ERROR")));
        }
        NetworkStats networkStatsA = dy1.a.a(defaultFinishEvent.getStatisticData());
        cy1.c.a aVar = new cy1.c.a();
        aVar.a = this.D.a;
        aVar.b = defaultFinishEvent.getHttpCode();
        aVar.c = defaultFinishEvent.getNetErrorCode();
        aVar.d = defaultFinishEvent.getDesc();
        aVar.e = this.z;
        aVar.f = jVar;
        aVar.i = fVar;
        aVar.g = networkStatsA;
        this.E.a(aVar.a());
    }

    public final void e(byte[] bArr, Pair<Integer, Integer> pair) {
        Pair pair2;
        Pair pair3;
        String[] strArr = dy1.b.a;
        int i = 0;
        while (true) {
            pair2 = null;
            if (i >= 5) {
                pair3 = null;
                break;
            }
            String str = strArr[i];
            byte[] bytes = str.getBytes();
            if (((Integer) pair.second).intValue() >= bytes.length) {
                int i2 = 0;
                for (int i3 = 0; i3 < bytes.length && bArr[((Integer) pair.first).intValue() + i3] == bytes[i3]; i3++) {
                    i2++;
                }
                if (i2 == str.length()) {
                    pair3 = new Pair(str, new Pair(Integer.valueOf(((Integer) pair.first).intValue() + bytes.length), Integer.valueOf(((Integer) pair.second).intValue() - bytes.length)));
                    break;
                }
            }
            i++;
        }
        if (pair3 != null && pair3.second != null) {
            pair2 = pair3;
        }
        if (pair2 != null) {
            String str2 = (String) pair2.first;
            Pair pair4 = (Pair) pair2.second;
            if (TextUtils.equals(str2, "id: ")) {
                this.C = new String(bArr, ((Integer) pair4.first).intValue(), ((Integer) pair4.second).intValue());
                TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", this.d, "[parseSseProtocol] id: " + this.C);
                this.a.incrementAndGet();
                return;
            }
            if (!TextUtils.equals(str2, "event: ")) {
                if (TextUtils.equals(str2, "data: ")) {
                    if ((this.i || this.h) && ((Integer) pair4.second).intValue() > 0) {
                        TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", this.d, "[parseSseProtocol] validate data: id: " + this.C);
                        this.A.write(bArr, ((Integer) pair4.first).intValue(), ((Integer) pair4.second).intValue());
                        return;
                    }
                    return;
                }
                return;
            }
            if (!dy1.b.a("trailer".getBytes(), bArr, ((Integer) pair4.first).intValue(), ((Integer) pair4.second).intValue())) {
                if (dy1.b.a("resp".getBytes(), bArr, ((Integer) pair4.first).intValue(), ((Integer) pair4.second).intValue())) {
                    TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", this.d, "[parseSseProtocol] event response id: " + this.C);
                    this.i = true;
                    this.b.incrementAndGet();
                    return;
                }
                return;
            }
            TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", this.d, "[parseSseProtocol] event trailer: id: " + this.C);
            this.h = true;
            b bVar = this.B;
            if (bVar != null) {
                bVar.b = true;
            }
        }
    }

    public final void onDataReceived(anetwork.channel.h hVar, Object obj) {
        if (this.p <= 0) {
            this.p = System.currentTimeMillis();
        }
        if (!this.g) {
            this.g = true;
        }
        byte[] bArrCopyOf = Arrays.copyOf(hVar.getBytedata(), hVar.getSize());
        if (!this.f) {
            String str = this.d;
            mtopsdk.mtop.util.e.j(str != null ? str.hashCode() : hashCode(), new i(this, bArrCopyOf));
        } else {
            if (this.c.get()) {
                return;
            }
            if (this.A == null) {
                this.A = new ByteArrayOutputStream(bArrCopyOf.length);
            }
            String str2 = this.d;
            mtopsdk.mtop.util.e.j(str2 != null ? str2.hashCode() : hashCode(), new h(this, bArrCopyOf));
        }
    }

    public final void onFinished(anetwork.channel.g gVar, Object obj) {
        this.q = System.currentTimeMillis() - this.p;
        TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", this.d, "[onFinished] isNeedCallFinish = false, isStreamReceived = " + this.g);
        String str = this.d;
        mtopsdk.mtop.util.e.j(str != null ? str.hashCode() : hashCode(), new a((DefaultFinishEvent) gVar));
    }

    public final boolean onResponseCode(int i, Map<String, List<String>> map, Object obj) {
        this.x = i;
        this.y = i;
        this.z = map;
        TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", this.d, "[onResponseCode]Read head");
        try {
            String strA = fx1.a.a("content-length", this.z);
            if (c3.c(strA)) {
                strA = fx1.a.a("x-bin-length", this.z);
            }
            if (c3.e(strA)) {
                Integer.parseInt(strA);
            }
            this.f = TextUtils.equals("1", fx1.a.a("x-used-stream", this.z));
        } catch (Exception unused) {
            TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", this.d, "[onResponseCode]parse Response HeaderField ContentLength error ");
        }
        by1.e eVar = this.E;
        if (!(eVar instanceof vx1.e)) {
            return false;
        }
        mtopsdk.mtop.util.f fVar = ((vx1.e) eVar).a.g;
        fVar.getClass();
        fVar.N = mtopsdk.mtop.util.f.e();
        return false;
    }
}
