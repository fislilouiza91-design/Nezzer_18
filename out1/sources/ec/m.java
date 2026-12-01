package ec;

import anet.channel.SessionCenter;
import anet.channel.statist.RequestStatistic;
import aq0.a0;
import com.alibaba.aliexpress.gundam.netengine.Method;
import com.alibaba.aliexpress.gundam.netengine.NameValuePair;
import com.alibaba.aliexpress.gundam.netengine.config.GdmEngineMode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m extends k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static m f13172a;

    public class a implements anet.channel.j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f13173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CountDownLatch f13174b;

        public a(f fVar, CountDownLatch countDownLatch) {
            this.f13173a = fVar;
            this.f13174b = countDownLatch;
        }

        @Override // anet.channel.j
        public final void onDataReceive(a3.a aVar, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "386032639")) {
                iSurgeon.surgeon$dispatch("386032639", new Object[]{this, aVar, Boolean.valueOf(z10)});
                return;
            }
            f fVar = this.f13173a;
            if (fVar.f13131f == null) {
                fVar.f13131f = new ByteArrayOutputStream();
            }
            fVar.f13131f.write(aVar.f14a, 0, aVar.f16c);
            fVar.f13128c.f13155h++;
        }

        @Override // anet.channel.j
        public final void onFinish(int i10, String str, RequestStatistic requestStatistic) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1850916091")) {
                iSurgeon.surgeon$dispatch("-1850916091", new Object[]{this, Integer.valueOf(i10), str, requestStatistic});
                return;
            }
            com.aliexpress.service.utils.l.e("Network.TnetEngine", androidx.appcompat.view.menu.c.a(i10, "onFinish:code:"), new Object[0]);
            f fVar = this.f13173a;
            fVar.f13130e = i10;
            fVar.f13128c.f13156i = requestStatistic.firstDataTime;
            this.f13173a.f13128c.f13158k = requestStatistic.recDataSize;
            this.f13173a.f13128c.f13157j = requestStatistic.sendDataSize;
            this.f13173a.f13132g = str;
            this.f13174b.countDown();
        }

        @Override // anet.channel.j
        public final void onResponseCode(int i10, Map<String, List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1767472303")) {
                iSurgeon.surgeon$dispatch("-1767472303", new Object[]{this, Integer.valueOf(i10), map});
            } else {
                this.f13173a.f13129d = i10;
            }
        }
    }

    public static m c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1266087695")) {
            return (m) iSurgeon.surgeon$dispatch("-1266087695", new Object[0]);
        }
        if (f13172a == null) {
            synchronized (m.class) {
                try {
                    if (f13172a == null) {
                        f13172a = new m();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f13172a;
    }

    @Override // ec.k
    public final f a(e eVar) {
        anet.channel.k kVarD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1213012119")) {
            return (f) iSurgeon.surgeon$dispatch("-1213012119", new Object[]{this, eVar});
        }
        ec.a aVarA = eVar.a();
        ArrayList<NameValuePair> arrayListI = eVar.i();
        String strA = c.a(eVar.e(), aVarA, arrayListI);
        eVar.l(strA);
        com.aliexpress.service.utils.l.h("Network.TnetEngine", strA, new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = aVarA.f13108e;
        String str2 = aVarA.f13104a;
        f fVar = new f(2, str);
        try {
            kVarD = d(str2);
        } catch (Exception e10) {
            fVar.f13132g = e10.toString();
            kVarD = null;
        }
        if (kVarD != null) {
            l lVar = new l();
            fVar.f13128c = lVar;
            lVar.f13151d = GdmEngineMode.TNetEngine;
            l3.c.a aVar = new l3.c.a();
            if (eVar.e() == Method.POST) {
                aVar.d("POST");
            } else {
                aVar.d("GET");
            }
            if (arrayListI != null) {
                for (NameValuePair nameValuePair : arrayListI) {
                    String name = nameValuePair.getName();
                    String value = nameValuePair.getValue();
                    if (aVar.f14535e == null) {
                        aVar.f14535e = new HashMap();
                    }
                    aVar.f14535e.put(name, value);
                    aVar.f14532b = null;
                }
            }
            aVar.g(str2);
            aVarA.f13110g = false;
            if (aVarA.f13106c && aVarA.f13108e != null && d.b().e()) {
                Iterator<String> it = d.b().h().iterator();
                while (it.hasNext()) {
                    if (str2.contains(it.next())) {
                        aVarA.f13110g = true;
                        break;
                    }
                }
            }
            if (eVar.c() != null) {
                g gVarC = eVar.c();
                for (int i10 = 0; i10 < gVarC.g(); i10++) {
                    aVar.a(gVarC.b(i10), gVarC.h(i10));
                }
            }
            if (eVar.h() != null) {
                g.a aVar2 = new g.a();
                eVar.h().a(this, eVar, aVar2);
                g gVarC2 = aVar2.c();
                for (int i11 = 0; i11 < gVarC2.g(); i11++) {
                    aVar.a(gVarC2.b(i11), gVarC2.h(i11));
                }
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            l3.c cVarB = aVar.b();
            com.aliexpress.service.utils.l.e("Network.TnetEngine", "Headers begin:=====================", new Object[0]);
            com.aliexpress.service.utils.l.e("Network.TnetEngine", Collections.unmodifiableMap(cVarB.f14517f).toString(), new Object[0]);
            com.aliexpress.service.utils.l.e("Network.TnetEngine", "Headers end:=====================", new Object[0]);
            kVarD.request(cVarB, new a(fVar, countDownLatch));
            try {
                countDownLatch.await(5L, TimeUnit.SECONDS);
                if (countDownLatch.getCount() == 1) {
                    fVar.f13130e = -9999;
                    fVar.f13129d = -9999;
                }
            } catch (Exception unused) {
            }
            if (fVar.f13131f != null) {
                try {
                    if (eVar.j()) {
                        fVar.f13131f.toByteArray();
                    } else {
                        fVar.f13133h = fVar.f13131f.toString("UTF-8");
                    }
                } catch (Exception unused2) {
                }
            }
            if (fVar.a()) {
                com.aliexpress.service.utils.l.e("Network.TnetEngine", a0.b(new StringBuilder(), aVarA.f13105b, " response as below: "), new Object[0]);
                l lVar2 = fVar.f13128c;
                lVar2.f13150c = "accs";
                lVar2.f13151d = GdmEngineMode.TNetEngine;
                lVar2.f13148a = aVarA.b();
                fVar.f13128c.f13152e = System.currentTimeMillis() - jCurrentTimeMillis;
            }
        } else {
            com.aliexpress.service.utils.l.e("Network.TnetEngine", "No Session ----------", new Object[0]);
            fVar.f13130e = -9998;
        }
        return fVar;
    }

    public final anet.channel.k d(String str) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1169429477")) {
            return (anet.channel.k) iSurgeon.surgeon$dispatch("-1169429477", new Object[]{this, str});
        }
        long jA = d.b().a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "1967800154") ? (anet.channel.k) iSurgeon2.surgeon$dispatch("1967800154", new Object[]{this, str, 1, Long.valueOf(jA)}) : SessionCenter.getInstance().get(u3.i.b(str), 1, jA);
    }
}
