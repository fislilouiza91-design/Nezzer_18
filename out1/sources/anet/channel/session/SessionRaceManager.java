package anet.channel.session;

import android.content.Context;
import androidx.p004work.WorkRequest;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.IPConnStrategy;
import anet.channel.strategy.r;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class SessionRaceManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile SessionRaceManager f3874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static File f3875e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f3876a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f3877b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3878c = 0;

    public static class ScoreRecord implements Serializable {
        private static final long serialVersionUID = -4725454258962600811L;
        public double requestScore;
        public long timestamp;

        public ScoreRecord(double d10, long j10) {
            this.requestScore = d10;
            this.timestamp = j10;
        }
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f3879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ anet.channel.k f3880b;

        public a(long j10, anet.channel.k kVar) {
            this.f3879a = j10;
            this.f3880b = kVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SessionRaceManager sessionRaceManager = SessionRaceManager.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1140298435")) {
                iSurgeon.surgeon$dispatch("1140298435", new Object[]{this});
                return;
            }
            try {
                SessionRaceManager.b(sessionRaceManager, this.f3880b, new ScoreRecord(Math.round(SessionRaceManager.a(sessionRaceManager, this.f3879a) * 10000.0d) / 10000.0d, System.currentTimeMillis()));
            } catch (Throwable th2) {
                ALog.d("awcn.SessionRaceManager", "calcAndStoreOneRequestScore error.", null, th2, new Object[0]);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-667156028")) {
                iSurgeon.surgeon$dispatch("-667156028", new Object[]{this});
                return;
            }
            try {
                SessionRaceManager.c(SessionRaceManager.this);
            } catch (Throwable th2) {
                ALog.d("awcn.SessionRaceManager", "persistScore fail. ", null, th2, new Object[0]);
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "12902342")) {
                iSurgeon.surgeon$dispatch("12902342", new Object[]{this});
                return;
            }
            try {
                SessionRaceManager.d(SessionRaceManager.this);
            } catch (Throwable th2) {
                ALog.d("awcn.SessionRaceManager", "restoreScore fail. ", null, th2, new Object[0]);
            }
        }
    }

    public SessionRaceManager() {
        Context contextD = anet.channel.g.d();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-886925073")) {
            iSurgeon.surgeon$dispatch("-886925073", new Object[]{this, contextD});
            return;
        }
        if (contextD != null) {
            try {
                File file = new File(contextD.getFilesDir(), "awcn_race_" + anet.channel.g.g());
                f3875e = file;
                if (i(file)) {
                    return;
                }
                ALog.e("awcn.SessionRaceManager", "create directory failed!!!", null, "dir", f3875e.getAbsolutePath());
            } catch (Throwable th2) {
                ALog.d("awcn.SessionRaceManager", "SessionRaceManager initialize failed!!!", null, th2, new Object[0]);
            }
        }
    }

    public static double a(SessionRaceManager sessionRaceManager, long j10) {
        double d10;
        double d11;
        sessionRaceManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1603617937")) {
            return ((Double) iSurgeon.surgeon$dispatch("-1603617937", new Object[]{sessionRaceManager, Long.valueOf(j10)})).doubleValue();
        }
        if (j10 <= 0) {
            return 1.0d;
        }
        double dB = j.b();
        double dC = j.c();
        double d12 = j.d();
        double dE = j.e();
        double d13 = j10;
        if (d13 <= dB) {
            return Math.exp(Math.pow(d13 / dB, 2.0d) * (-0.5d));
        }
        if (d13 <= dC) {
            d10 = ((d13 - dB) * 0.1d) / (dC - dB);
            d11 = 0.9d;
        } else if (d13 <= d12) {
            d10 = ((d13 - dC) * 0.1d) / (d12 - dC);
            d11 = 0.8d;
        } else {
            if (d13 > dE) {
                return Math.max(0.0d, 0.5d - (((d13 - dE) * 0.1d) / 1000.0d));
            }
            d10 = ((d13 - d12) * 0.2d) / (dE - d12);
            d11 = 0.7d;
        }
        return d11 - d10;
    }

    public static void b(SessionRaceManager sessionRaceManager, anet.channel.k kVar, ScoreRecord scoreRecord) {
        synchronized (sessionRaceManager) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1231127803")) {
                iSurgeon.surgeon$dispatch("-1231127803", new Object[]{sessionRaceManager, kVar, scoreRecord});
                return;
            }
            int iM = m(kVar);
            if (iM == 0) {
                return;
            }
            LinkedList linkedList = (LinkedList) sessionRaceManager.f3876a.get(Integer.valueOf(iM));
            if (linkedList == null) {
                linkedList = new LinkedList();
                sessionRaceManager.f3876a.put(Integer.valueOf(iM), linkedList);
            }
            if (sessionRaceManager.f3876a.size() >= 10) {
                Iterator it = sessionRaceManager.f3876a.keySet().iterator();
                while (sessionRaceManager.f3876a.size() >= 10) {
                    sessionRaceManager.f3876a.remove((Integer) it.next());
                }
            }
            while (linkedList.size() >= 1000) {
                linkedList.removeFirst();
            }
            linkedList.add(scoreRecord);
            ALog.f("awcn.SessionRaceManager", "addScoreRecord ", kVar.mSeq, "record", String.format("%.4f", Double.valueOf(scoreRecord.requestScore)), "totalRecord", Integer.valueOf(linkedList.size()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x017b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void c(SessionRaceManager sessionRaceManager) {
        FileOutputStream fileOutputStream;
        synchronized (sessionRaceManager) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1518027917")) {
                ((Boolean) iSurgeon.surgeon$dispatch("1518027917", new Object[]{sessionRaceManager})).getClass();
                return;
            }
            if (sessionRaceManager.f3876a.isEmpty()) {
                return;
            }
            Iterator it = sessionRaceManager.f3876a.values().iterator();
            while (it.hasNext()) {
                LinkedList linkedList = (LinkedList) it.next();
                if (linkedList != null && !linkedList.isEmpty() && linkedList.getLast() != null && System.currentTimeMillis() - ((ScoreRecord) linkedList.getLast()).timestamp > r.e()) {
                    it.remove();
                }
            }
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            int size = 0;
            for (LinkedList<ScoreRecord> linkedList2 : sessionRaceManager.f3876a.values()) {
                if (linkedList2 != null && !linkedList2.isEmpty()) {
                    size += linkedList2.size();
                    for (ScoreRecord scoreRecord : linkedList2) {
                        arrayList.add(scoreRecord);
                        map.put(scoreRecord, linkedList2);
                    }
                }
            }
            FileOutputStream fileOutputStream2 = null;
            if (size > 100) {
                Collections.sort(arrayList, new k());
                int i10 = size - 100;
                for (int i11 = 100; i11 < arrayList.size(); i11++) {
                    ScoreRecord scoreRecord2 = (ScoreRecord) arrayList.get(i11);
                    LinkedList linkedList3 = (LinkedList) map.get(scoreRecord2);
                    if (linkedList3 != null) {
                        linkedList3.remove(scoreRecord2);
                    }
                }
                ALog.f("awcn.SessionRaceManager", "apply global size limit for score records.", null, "totalBefore", Integer.valueOf(size), "kept", 100, "removed", Integer.valueOf(i10));
            }
            File fileK = k();
            try {
                fileOutputStream = new FileOutputStream(fileK);
                try {
                    try {
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream));
                        objectOutputStream.writeObject(sessionRaceManager.f3876a);
                        objectOutputStream.flush();
                        objectOutputStream.close();
                        ALog.f("awcn.SessionRaceManager", "评分记录写到本地完成.", null, "file", fileK.getAbsoluteFile(), "scoreCnt", Integer.valueOf(sessionRaceManager.f3876a.size()));
                    } catch (Exception e10) {
                        e = e10;
                        ALog.d("awcn.SessionRaceManager", "persist fail. ", null, e, "file", fileK.getName());
                        try {
                            if (fileK.exists()) {
                                fileK.delete();
                            }
                        } catch (Throwable unused) {
                        }
                        if (fileOutputStream != null) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                throw th;
            }
            try {
                fileOutputStream.close();
            } catch (IOException unused3) {
            }
        }
    }

    public static void d(SessionRaceManager sessionRaceManager) {
        sessionRaceManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1695981280")) {
            iSurgeon.surgeon$dispatch("-1695981280", new Object[]{sessionRaceManager});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (SessionRaceManager.class) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2144920594")) {
                iSurgeon2.surgeon$dispatch("2144920594", new Object[0]);
            } else {
                File fileK = k();
                if (fileK != null && System.currentTimeMillis() - fileK.lastModified() > r.e()) {
                    ALog.f("awcn.SessionRaceManager", "移除过期的文件", null, "file", fileK.getName(), "lastModified", Long.valueOf(fileK.lastModified()));
                    try {
                        fileK.delete();
                    } catch (Exception unused) {
                        ALog.e("awcn.SessionRaceManager", "delete failed.", null, new Object[0]);
                    }
                }
            }
        }
        sessionRaceManager.p();
        ALog.f("awcn.SessionRaceManager", "restoreScore finish.", null, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static boolean i(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1453564644")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1453564644", new Object[]{file})).booleanValue();
        }
        if (file == null || file.exists()) {
            return true;
        }
        return file.mkdir();
    }

    public static SessionRaceManager j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730756823")) {
            return (SessionRaceManager) iSurgeon.surgeon$dispatch("-730756823", new Object[0]);
        }
        if (f3874d == null) {
            synchronized (SessionRaceManager.class) {
                try {
                    if (f3874d == null) {
                        f3874d = new SessionRaceManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f3874d;
    }

    public static File k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1865649942")) {
            return (File) iSurgeon.surgeon$dispatch("1865649942", new Object[]{"session_score"});
        }
        i(f3875e);
        return new File(f3875e, "session_score");
    }

    public static int m(anet.channel.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1987982678")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1987982678", new Object[]{kVar})).intValue();
        }
        if (kVar != null && kVar.getConnInfo() != null) {
            anet.channel.strategy.d dVar = kVar.getConnInfo().f13016a;
            if (dVar instanceof IPConnStrategy) {
                return ((IPConnStrategy) dVar).getUniqueId();
            }
        }
        return 0;
    }

    public final void e(l3.c cVar, anet.channel.k kVar, RequestStatistic requestStatistic) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1175907910")) {
            iSurgeon.surgeon$dispatch("-1175907910", new Object[]{this, cVar, kVar, requestStatistic});
            return;
        }
        long j10 = requestStatistic.firstDataTime - requestStatistic.serverRT;
        if (j10 < 0) {
            return;
        }
        s3.a.c(new a(j10, kVar));
    }

    public final double f(anet.channel.k kVar) {
        LinkedList<ScoreRecord> linkedList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1754704895")) {
            return ((Double) iSurgeon.surgeon$dispatch("-1754704895", new Object[]{this, kVar})).doubleValue();
        }
        int iM = m(kVar);
        if (iM == 0 || (linkedList = (LinkedList) this.f3876a.get(Integer.valueOf(iM))) == null || linkedList.isEmpty()) {
            return -1.0d;
        }
        return Math.round(g(linkedList) * 10000.0d) / 10000.0d;
    }

    public final double g(LinkedList<ScoreRecord> linkedList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-869645208")) {
            return ((Double) iSurgeon.surgeon$dispatch("-869645208", new Object[]{this, linkedList})).doubleValue();
        }
        Iterator<ScoreRecord> it = linkedList.iterator();
        double d10 = 0.0d;
        while (it.hasNext()) {
            d10 += it.next().requestScore;
        }
        return d10 / ((double) linkedList.size());
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f1  */
    public final double h(int i10) {
        double d10;
        char c10;
        char c11;
        double dSqrt;
        ISurgeon iSurgeon;
        double dExp;
        double dDoubleValue;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "629950343")) {
            return ((Double) iSurgeon2.surgeon$dispatch("629950343", new Object[]{this, Integer.valueOf(i10)})).doubleValue();
        }
        LinkedList<ScoreRecord> linkedList = (LinkedList) this.f3876a.get(Integer.valueOf(i10));
        if (linkedList == null) {
            return -1.0d;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "467004503")) {
            dDoubleValue = ((Double) iSurgeon3.surgeon$dispatch("467004503", new Object[]{this, linkedList})).doubleValue();
            d10 = 1.0d;
            c11 = 0;
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-2047291395")) {
                dSqrt = ((Double) iSurgeon4.surgeon$dispatch("-2047291395", new Object[]{this, linkedList})).doubleValue();
            } else {
                int size = linkedList.size();
                if (size < 2) {
                    dSqrt = 1.0d;
                } else {
                    Iterator<ScoreRecord> it = linkedList.iterator();
                    d10 = 1.0d;
                    double d11 = 0.0d;
                    double dPow = 0.0d;
                    while (it.hasNext()) {
                        double d12 = it.next().requestScore;
                        d11 += d12;
                        dPow = Math.pow(d12, 2.0d) + dPow;
                    }
                    c10 = 1;
                    c11 = 0;
                    double d13 = size;
                    double d14 = d11 / d13;
                    dSqrt = 1.0d / ((Math.sqrt(Math.max((dPow / d13) - Math.pow(d14, 2.0d), 0.0d)) / d14) + 1.0d);
                }
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1791576392")) {
                    Object[] objArr = new Object[2];
                    objArr[c11] = this;
                    objArr[c10] = linkedList;
                    dExp = ((Double) iSurgeon.surgeon$dispatch("1791576392", objArr)).doubleValue();
                } else if (linkedList.size() < 2) {
                    dExp = d10;
                } else {
                    dExp = Math.exp(((-Math.abs(linkedList.getLast().timestamp - linkedList.getFirst().timestamp)) / ((long) j.h())) / 1000);
                }
                Double dValueOf = Double.valueOf(dSqrt);
                Double dValueOf2 = Double.valueOf(dExp);
                Object[] objArr2 = new Object[4];
                objArr2[c11] = "consistency";
                objArr2[c10] = dValueOf;
                objArr2[2] = "timeDecay";
                objArr2[3] = dValueOf2;
                ALog.c("awcn.SessionRaceManager", "calculateConfidence ", null, objArr2);
                dDoubleValue = (dSqrt + dExp) / 2.0d;
            }
            d10 = 1.0d;
            c10 = 1;
            c11 = 0;
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1791576392")) {
                Object[] objArr3 = new Object[2];
                objArr3[c11] = this;
                objArr3[c10] = linkedList;
                dExp = ((Double) iSurgeon.surgeon$dispatch("1791576392", objArr3)).doubleValue();
            } else if (linkedList.size() < 2) {
                dExp = d10;
            } else {
                dExp = Math.exp(((-Math.abs(linkedList.getLast().timestamp - linkedList.getFirst().timestamp)) / ((long) j.h())) / 1000);
            }
            Double dValueOf3 = Double.valueOf(dSqrt);
            Double dValueOf4 = Double.valueOf(dExp);
            Object[] objArr4 = new Object[4];
            objArr4[c11] = "consistency";
            objArr4[c10] = dValueOf3;
            objArr4[2] = "timeDecay";
            objArr4[3] = dValueOf4;
            ALog.c("awcn.SessionRaceManager", "calculateConfidence ", null, objArr4);
            dDoubleValue = (dSqrt + dExp) / 2.0d;
        }
        double d15 = linkedList.getLast().requestScore;
        double dG = g(linkedList);
        double dRound = Math.round((((d10 - dDoubleValue) * d15) + (dG * dDoubleValue)) * 10000.0d) / 10000.0d;
        Object[] objArr5 = new Object[1];
        objArr5[c11] = Double.valueOf(dRound);
        String str = String.format("%.4f", objArr5);
        Object[] objArr6 = new Object[1];
        objArr6[c11] = Double.valueOf(dDoubleValue);
        String str2 = String.format("%.4f", objArr6);
        Object[] objArr7 = new Object[1];
        objArr7[c11] = Double.valueOf(d15);
        String str3 = String.format("%.4f", objArr7);
        Object[] objArr8 = new Object[1];
        objArr8[c11] = Double.valueOf(dG);
        String str4 = String.format("%.4f", objArr8);
        Integer numValueOf = Integer.valueOf(linkedList.size());
        Object[] objArr9 = new Object[10];
        objArr9[c11] = "smoothScore";
        objArr9[1] = str;
        objArr9[2] = "confidence";
        objArr9[3] = str2;
        objArr9[4] = "lastSrore";
        objArr9[5] = str3;
        objArr9[6] = "meanSrore";
        objArr9[7] = str4;
        objArr9[8] = "totalRecord";
        objArr9[9] = numValueOf;
        ALog.f("awcn.SessionRaceManager", "getSmoothedScore ", null, objArr9);
        return dRound;
    }

    public final double l(anet.channel.k kVar) {
        LinkedList linkedList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-220386956")) {
            return ((Double) iSurgeon.surgeon$dispatch("-220386956", new Object[]{this, kVar})).doubleValue();
        }
        int iM = m(kVar);
        if (iM == 0 || (linkedList = (LinkedList) this.f3876a.get(Integer.valueOf(iM))) == null || linkedList.isEmpty()) {
            return -1.0d;
        }
        return linkedList.size();
    }

    public final synchronized void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1993810475")) {
            iSurgeon.surgeon$dispatch("1993810475", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f3878c > WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            this.f3878c = jCurrentTimeMillis;
            s3.a.b(500L, new b());
        }
    }

    public final synchronized void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-103620379")) {
            iSurgeon.surgeon$dispatch("-103620379", new Object[]{this});
            return;
        }
        if (!this.f3877b) {
            this.f3877b = true;
            s3.a.c(new c());
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c0 A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #3 {all -> 0x0023, blocks: (B:4:0x0008, B:6:0x0012, B:11:0x0026, B:23:0x009a, B:39:0x00c0, B:40:0x00c8, B:42:0x00ce, B:44:0x00e8, B:45:0x00f8, B:47:0x00fe, B:48:0x0108, B:49:0x012f, B:54:0x0156, B:55:0x0159, B:30:0x00a4, B:32:0x00b4), top: B:65:0x0008, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce A[Catch: all -> 0x0023, TryCatch #3 {all -> 0x0023, blocks: (B:4:0x0008, B:6:0x0012, B:11:0x0026, B:23:0x009a, B:39:0x00c0, B:40:0x00c8, B:42:0x00ce, B:44:0x00e8, B:45:0x00f8, B:47:0x00fe, B:48:0x0108, B:49:0x012f, B:54:0x0156, B:55:0x0159, B:30:0x00a4, B:32:0x00b4), top: B:65:0x0008, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00fe A[Catch: all -> 0x0023, LOOP:1: B:45:0x00f8->B:47:0x00fe, LOOP_END, TryCatch #3 {all -> 0x0023, blocks: (B:4:0x0008, B:6:0x0012, B:11:0x0026, B:23:0x009a, B:39:0x00c0, B:40:0x00c8, B:42:0x00ce, B:44:0x00e8, B:45:0x00f8, B:47:0x00fe, B:48:0x0108, B:49:0x012f, B:54:0x0156, B:55:0x0159, B:30:0x00a4, B:32:0x00b4), top: B:65:0x0008, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e8 A[SYNTHETIC] */
    public final synchronized void p() {
        FileInputStream fileInputStream;
        Map map;
        Integer num;
        LinkedList linkedList;
        LinkedList linkedList2;
        Iterator it;
        try {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-225727981")) {
                ((Boolean) iSurgeon.surgeon$dispatch("-225727981", new Object[]{this})).getClass();
                return;
            }
            File fileK = k();
            try {
                if (!fileK.exists()) {
                    ALog.h("awcn.SessionRaceManager", "file not exist.", null, "file", fileK.getName());
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                fileInputStream = new FileInputStream(fileK);
                try {
                    ObjectInputStream objectInputStream = new ObjectInputStream(new BufferedInputStream(fileInputStream));
                    map = (Map) objectInputStream.readObject();
                    try {
                        objectInputStream.close();
                        ALog.f("awcn.SessionRaceManager", "评分记录文件读取完成.", null, "file", fileK.getAbsoluteFile(), "mapCnt", Integer.valueOf(map.size()), "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            ALog.g("awcn.SessionRaceManager", "restore file fail.", null, th, new Object[0]);
                            if (fileK.exists()) {
                                fileK.delete();
                            }
                            if (fileInputStream != null) {
                            }
                            if (map != null) {
                                for (Map.Entry entry : map.entrySet()) {
                                    num = (Integer) entry.getKey();
                                    linkedList = (LinkedList) entry.getValue();
                                    if (this.f3876a.containsKey(num)) {
                                        linkedList2 = (LinkedList) this.f3876a.get(num);
                                        int size = linkedList2.size();
                                        it = linkedList.iterator();
                                        while (it.hasNext()) {
                                            linkedList2.addFirst((ScoreRecord) it.next());
                                        }
                                        ALog.f("awcn.SessionRaceManager", "评分历史纪录和当前记录合并完成.", String.valueOf(num), "currScoresCnt", Integer.valueOf(size), "historyScoresCnt", Integer.valueOf(linkedList.size()));
                                    } else {
                                        this.f3876a.put(num, linkedList);
                                        ALog.f("awcn.SessionRaceManager", "评分历史纪录填充完成.", String.valueOf(num), "historyScoresCnt", Integer.valueOf(linkedList.size()));
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    map = null;
                }
                try {
                    fileInputStream.close();
                } catch (IOException unused2) {
                }
                if (map != null) {
                    while (r0.hasNext()) {
                        num = (Integer) entry.getKey();
                        linkedList = (LinkedList) entry.getValue();
                        if (this.f3876a.containsKey(num)) {
                            linkedList2 = (LinkedList) this.f3876a.get(num);
                            int size2 = linkedList2.size();
                            it = linkedList.iterator();
                            while (it.hasNext()) {
                                linkedList2.addFirst((ScoreRecord) it.next());
                            }
                            ALog.f("awcn.SessionRaceManager", "评分历史纪录和当前记录合并完成.", String.valueOf(num), "currScoresCnt", Integer.valueOf(size2), "historyScoresCnt", Integer.valueOf(linkedList.size()));
                        } else {
                            this.f3876a.put(num, linkedList);
                            ALog.f("awcn.SessionRaceManager", "评分历史纪录填充完成.", String.valueOf(num), "historyScoresCnt", Integer.valueOf(linkedList.size()));
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                fileInputStream = null;
                map = null;
            }
        } catch (Throwable th6) {
            throw th6;
        }
    }
}
