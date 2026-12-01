package anet.channel.strategy;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Pair;
import androidx.p004work.WorkRequest;
import anet.channel.entity.ENV;
import anet.channel.util.ALog;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f4017g = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences f4021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4022e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f4018a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CopyOnWriteArrayList<String> f4019b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CopyOnWriteArrayList<d> f4020c = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ENV f4023f = ENV.ONLINE;

    /* JADX INFO: renamed from: anet.channel.strategy.a$a, reason: collision with other inner class name */
    public class C0039a implements Comparator<String> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f4024a;

        public C0039a(ArrayList arrayList) {
            this.f4024a = arrayList;
        }

        @Override // java.util.Comparator
        public final int compare(String str, String str2) {
            String str3 = str;
            String str4 = str2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-784612503")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-784612503", new Object[]{this, str3, str4})).intValue();
            }
            ArrayList arrayList = this.f4024a;
            int iIndexOf = arrayList.indexOf(str3);
            int iIndexOf2 = arrayList.indexOf(str4);
            a aVar = a.this;
            d dVar = aVar.f4020c.get(iIndexOf);
            d dVar2 = aVar.f4020c.get(iIndexOf2);
            long j10 = dVar.f4027a;
            long j11 = dVar2.f4027a;
            return j10 != j11 ? Long.compare(j11, j10) : dVar.f4028b - dVar2.f4028b;
        }
    }

    public class b implements Comparator<d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(d dVar, d dVar2) {
            d dVar3 = dVar;
            d dVar4 = dVar2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "199795990")) {
                return ((Integer) iSurgeon.surgeon$dispatch("199795990", new Object[]{this, dVar3, dVar4})).intValue();
            }
            long j10 = dVar3.f4027a;
            long j11 = dVar4.f4027a;
            return j10 != j11 ? Long.compare(j11, j10) : dVar3.f4028b - dVar4.f4028b;
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "257890046")) {
                iSurgeon.surgeon$dispatch("257890046", new Object[]{this});
            } else {
                a.a(a.this);
            }
        }
    }

    public static class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f4027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4028b;

        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1085602116")) {
                return (String) iSurgeon.surgeon$dispatch("-1085602116", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("(");
            sb2.append(this.f4027a);
            sb2.append(",");
            return com.alibaba.fastjson.serializer.b.c(this.f4028b, ")", sb2);
        }
    }

    public static void a(a aVar) {
        synchronized (aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2003607742")) {
                iSurgeon.surgeon$dispatch("2003607742", new Object[]{aVar});
                return;
            }
            if (!aVar.f4019b.isEmpty() && aVar.f4021d != null) {
                StringBuilder sb2 = new StringBuilder();
                for (int i10 = 0; i10 < aVar.f4019b.size(); i10++) {
                    String str = aVar.f4019b.get(i10);
                    d dVar = aVar.f4020c.get(i10);
                    sb2.append(str);
                    sb2.append("_");
                    sb2.append(dVar.f4027a);
                    sb2.append("_");
                    sb2.append(dVar.f4028b);
                    if (i10 != aVar.f4019b.size() - 1) {
                        sb2.append(",");
                    }
                }
                aVar.f4021d.edit().putString(aVar.d(), sb2.toString()).apply();
                ALog.f("awcn.AmdcRequestStrategyManager", "saveData", null, AHEScrollableLayout.MSG_PROPERTY_data, sb2.toString());
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "97125346")) {
            iSurgeon.surgeon$dispatch("97125346", new Object[]{this});
        } else {
            if (this.f4018a.get()) {
                return;
            }
            e();
        }
    }

    public final synchronized List<String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1612601992")) {
            return (List) iSurgeon.surgeon$dispatch("1612601992", new Object[]{this});
        }
        b();
        return this.f4019b.size() > 0 ? new ArrayList<>(this.f4019b) : Collections.EMPTY_LIST;
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-799706895")) {
            return (String) iSurgeon.surgeon$dispatch("-799706895", new Object[]{this});
        }
        return "amdc_ip_conn_record_" + anet.channel.g.g().getEnvMode();
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1493009504")) {
            iSurgeon.surgeon$dispatch("-1493009504", new Object[]{this});
            return;
        }
        if (anet.channel.b.F() && this.f4018a.compareAndSet(false, true)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(anet.channel.g.d());
            this.f4021d = defaultSharedPreferences;
            String string = defaultSharedPreferences.getString(d(), CodeInputView.EMPTY_TEXT);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            h(string);
            ALog.f("awcn.AmdcRequestStrategyManager", "init", null, "read cache cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    public final synchronized void f(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1895112319")) {
            iSurgeon.surgeon$dispatch("1895112319", new Object[]{this, arrayList});
            return;
        }
        b();
        if (this.f4019b.isEmpty() && !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                anet.channel.strategy.d dVar = (anet.channel.strategy.d) pair.first;
                ConnHistoryItem connHistoryItem = (ConnHistoryItem) pair.second;
                if (dVar != null && connHistoryItem != null && TextUtils.equals(dVar.getProtocol().protocol, "https") && !this.f4019b.contains(dVar.getIp())) {
                    this.f4019b.add(dVar.getIp());
                    d dVar2 = new d();
                    dVar2.f4027a = connHistoryItem.latestFail() ? -connHistoryItem.countFail() : 0L;
                    dVar2.f4028b = dVar.getIpType();
                    this.f4020c.add(dVar2);
                }
            }
            ALog.f("awcn.AmdcRequestStrategyManager", "initFromStrategyCenter", null, "mIpList", this.f4019b, "mIpConnRecordList", this.f4020c);
        }
    }

    public final synchronized void g(String str, anet.channel.strategy.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1453629472")) {
            iSurgeon.surgeon$dispatch("-1453629472", new Object[]{this, str, bVar});
            return;
        }
        int iIndexOf = this.f4019b.indexOf(str);
        if (iIndexOf < 0) {
            return;
        }
        b();
        ALog.f("awcn.AmdcRequestStrategyManager", "onReceiveConnEvent", null, "ip", str, "isSuccess", Boolean.valueOf(bVar.f4029a));
        long jCurrentTimeMillis = System.currentTimeMillis();
        d dVar = this.f4020c.get(iIndexOf);
        long j10 = dVar.f4027a;
        if (j10 < 0) {
            if (!bVar.f4029a) {
                jCurrentTimeMillis = j10 - 1;
            }
            dVar.f4027a = jCurrentTimeMillis;
        } else {
            if (!bVar.f4029a) {
                jCurrentTimeMillis = -1;
            }
            dVar.f4027a = jCurrentTimeMillis;
        }
        this.f4020c.set(iIndexOf, dVar);
        j();
    }

    public final synchronized void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1123380012")) {
            iSurgeon.surgeon$dispatch("1123380012", new Object[]{this, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            CopyOnWriteArrayList<d> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            for (String str2 : str.split(",")) {
                if (str2.contains("_")) {
                    String[] strArrSplit = str2.split("_");
                    copyOnWriteArrayList.add(strArrSplit[0]);
                    d dVar = new d();
                    dVar.f4027a = Long.parseLong(strArrSplit[1]);
                    dVar.f4028b = Integer.parseInt(strArrSplit[2]);
                    copyOnWriteArrayList2.add(dVar);
                }
            }
            this.f4019b = copyOnWriteArrayList;
            this.f4020c = copyOnWriteArrayList2;
        } catch (Exception e10) {
            ALog.e("awcn.AmdcRequestStrategyManager", "parseIpList error" + e10.getMessage(), null, new Object[0]);
        }
        ALog.f("awcn.AmdcRequestStrategyManager", "parseIpList", null, "mIpList", this.f4019b, "mIpConnRecordList", this.f4020c);
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "690568457")) {
            iSurgeon.surgeon$dispatch("690568457", new Object[]{this});
            return;
        }
        if (this.f4021d == null || !anet.channel.b.F()) {
            return;
        }
        b();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f4022e < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            return;
        }
        this.f4022e = jCurrentTimeMillis;
        s3.a.b(100L, new c());
    }

    public final synchronized void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1078568065")) {
            iSurgeon.surgeon$dispatch("1078568065", new Object[]{this});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f4019b);
        ALog.f("awcn.AmdcRequestStrategyManager", "sortByRecord before", null, "mIpList", this.f4019b, "mIpConnRecordList", this.f4020c);
        try {
            Collections.sort(this.f4019b, new C0039a(arrayList));
            Collections.sort(this.f4020c, new b());
        } catch (Throwable th2) {
            ALog.d("awcn.AmdcRequestStrategyManager", "sortByRecord error", null, th2, new Object[0]);
        }
        ALog.f("awcn.AmdcRequestStrategyManager", "sortByRecord after", null, "mIpList", this.f4019b, "mIpConnRecordList", this.f4020c);
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-953915039")) {
            iSurgeon.surgeon$dispatch("-953915039", new Object[]{this});
            return;
        }
        ENV envG = anet.channel.g.g();
        if (this.f4023f == envG || !this.f4018a.get()) {
            return;
        }
        this.f4023f = envG;
        ALog.f("awcn.AmdcRequestStrategyManager", "switchEnv ", envG.toString(), new Object[0]);
        synchronized (this) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1484516909")) {
                iSurgeon2.surgeon$dispatch("1484516909", new Object[]{this});
            } else {
                this.f4019b.clear();
                this.f4020c.clear();
            }
        }
        String string = this.f4021d.getString(d(), CodeInputView.EMPTY_TEXT);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        h(string);
    }

    public final synchronized void l(List<IPConnStrategy> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "527342968")) {
            iSurgeon.surgeon$dispatch("527342968", new Object[]{this, list});
            return;
        }
        if (list != null && !list.isEmpty() && anet.channel.b.F()) {
            b();
            ALog.f("awcn.AmdcRequestStrategyManager", "update", null, "ipStrategyList", list);
            for (IPConnStrategy iPConnStrategy : list) {
                if (iPConnStrategy != null && TextUtils.equals(iPConnStrategy.getProtocol().protocol, "https")) {
                    int iIndexOf = this.f4019b.indexOf(iPConnStrategy.ip);
                    if (iIndexOf < 0) {
                        this.f4019b.add(iPConnStrategy.ip);
                        d dVar = new d();
                        dVar.f4027a = 0L;
                        dVar.f4028b = iPConnStrategy.ipType;
                        this.f4020c.add(dVar);
                    } else if (iPConnStrategy.isToRemove) {
                        this.f4019b.remove(iIndexOf);
                        this.f4020c.remove(iIndexOf);
                    } else {
                        this.f4020c.get(iIndexOf).f4028b = iPConnStrategy.ipType;
                    }
                }
            }
            j();
            i();
            ALog.f("awcn.AmdcRequestStrategyManager", "update result", null, "mIpList", this.f4019b, "mIpConnRecordList", this.f4020c);
        }
    }
}
