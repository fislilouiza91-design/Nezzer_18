package r3;

import android.text.TextUtils;
import anet.channel.statist.AmdcStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Random f15580d = new Random();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashSet f15581e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicBoolean f15582f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f15583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Set<String> f15584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f15585c = new AtomicBoolean(true);

    /* JADX WARN: Code duplicated, block: B:56:0x00f4 A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #2 {all -> 0x003a, blocks: (B:8:0x0025, B:10:0x002b, B:12:0x0037, B:16:0x0040, B:15:0x003d, B:18:0x0042, B:20:0x0051, B:22:0x0059, B:34:0x0090, B:37:0x0093, B:38:0x0094, B:40:0x0098, B:42:0x009e, B:43:0x00a8, B:45:0x00ac, B:47:0x00b4, B:49:0x00bc, B:69:0x0127, B:77:0x017b, B:51:0x00c3, B:53:0x00c9, B:55:0x00d1, B:56:0x00f4, B:65:0x0111, B:68:0x0125, B:66:0x0118, B:67:0x011f, B:70:0x0145, B:72:0x015d, B:73:0x0160, B:75:0x016d, B:76:0x0173, B:23:0x005a, B:24:0x005e, B:26:0x0064, B:28:0x0072, B:32:0x0076, B:33:0x008f), top: B:85:0x0025, outer: #0, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0111 A[Catch: all -> 0x003a, TRY_ENTER, TryCatch #2 {all -> 0x003a, blocks: (B:8:0x0025, B:10:0x002b, B:12:0x0037, B:16:0x0040, B:15:0x003d, B:18:0x0042, B:20:0x0051, B:22:0x0059, B:34:0x0090, B:37:0x0093, B:38:0x0094, B:40:0x0098, B:42:0x009e, B:43:0x00a8, B:45:0x00ac, B:47:0x00b4, B:49:0x00bc, B:69:0x0127, B:77:0x017b, B:51:0x00c3, B:53:0x00c9, B:55:0x00d1, B:56:0x00f4, B:65:0x0111, B:68:0x0125, B:66:0x0118, B:67:0x011f, B:70:0x0145, B:72:0x015d, B:73:0x0160, B:75:0x016d, B:76:0x0173, B:23:0x005a, B:24:0x005e, B:26:0x0064, B:28:0x0072, B:32:0x0076, B:33:0x008f), top: B:85:0x0025, outer: #0, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0118 A[Catch: all -> 0x003a, TryCatch #2 {all -> 0x003a, blocks: (B:8:0x0025, B:10:0x002b, B:12:0x0037, B:16:0x0040, B:15:0x003d, B:18:0x0042, B:20:0x0051, B:22:0x0059, B:34:0x0090, B:37:0x0093, B:38:0x0094, B:40:0x0098, B:42:0x009e, B:43:0x00a8, B:45:0x00ac, B:47:0x00b4, B:49:0x00bc, B:69:0x0127, B:77:0x017b, B:51:0x00c3, B:53:0x00c9, B:55:0x00d1, B:56:0x00f4, B:65:0x0111, B:68:0x0125, B:66:0x0118, B:67:0x011f, B:70:0x0145, B:72:0x015d, B:73:0x0160, B:75:0x016d, B:76:0x0173, B:23:0x005a, B:24:0x005e, B:26:0x0064, B:28:0x0072, B:32:0x0076, B:33:0x008f), top: B:85:0x0025, outer: #0, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x011f A[Catch: all -> 0x003a, TryCatch #2 {all -> 0x003a, blocks: (B:8:0x0025, B:10:0x002b, B:12:0x0037, B:16:0x0040, B:15:0x003d, B:18:0x0042, B:20:0x0051, B:22:0x0059, B:34:0x0090, B:37:0x0093, B:38:0x0094, B:40:0x0098, B:42:0x009e, B:43:0x00a8, B:45:0x00ac, B:47:0x00b4, B:49:0x00bc, B:69:0x0127, B:77:0x017b, B:51:0x00c3, B:53:0x00c9, B:55:0x00d1, B:56:0x00f4, B:65:0x0111, B:68:0x0125, B:66:0x0118, B:67:0x011f, B:70:0x0145, B:72:0x015d, B:73:0x0160, B:75:0x016d, B:76:0x0173, B:23:0x005a, B:24:0x005e, B:26:0x0064, B:28:0x0072, B:32:0x0076, B:33:0x008f), top: B:85:0x0025, outer: #0, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x00fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void a(HashMap map) {
        int i10;
        int iNextInt;
        int i11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-464496628")) {
            iSurgeon.surgeon$dispatch("-464496628", new Object[]{this, map});
            return;
        }
        try {
            map.put("Env", anet.channel.g.g());
            synchronized (this) {
                try {
                    if (!b()) {
                        Set<String> set = (Set) map.get("hosts");
                        Set<String> set2 = this.f15584b;
                        if (set2 == null) {
                            this.f15584b = set;
                        } else {
                            set2.addAll(set);
                        }
                        return;
                    }
                    Set set3 = (Set) map.get("hosts");
                    if (anet.channel.b.C()) {
                        HashSet hashSet = f15581e;
                        if (!hashSet.isEmpty()) {
                            synchronized (hashSet) {
                                try {
                                    Iterator it = set3.iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            ALog.f("awcn.AmdcThreadPoolExecutor", "skip amdc request due to host overlap", null, "currentHosts", set3, "sendingHosts", f15581e);
                                            return;
                                        }
                                    } while (f15581e.contains((String) it.next()));
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }
                    Set<String> set4 = this.f15584b;
                    if (set4 != null && !set4.isEmpty()) {
                        set3.addAll(this.f15584b);
                        this.f15584b.clear();
                    }
                    HashMap map2 = this.f15583a;
                    if (map2 == null) {
                        this.f15583a = map;
                        if (anet.channel.b.G0() && this.f15585c.compareAndSet(true, false)) {
                            f15582f.set(true);
                        } else {
                            if (anet.channel.b.C()) {
                                AtomicBoolean atomicBoolean = f15582f;
                                if (atomicBoolean.get()) {
                                    ALog.f("awcn.AmdcThreadPoolExecutor", "amdc request delay 10s, first amdc requesting", null, "firstRequestInProgress", Boolean.valueOf(atomicBoolean.get()), "sendingHosts", f15581e);
                                    i11 = 10000;
                                } else {
                                    if (map.containsKey("amdcDelayTime")) {
                                        try {
                                            i10 = Integer.parseInt((String) map.remove("amdcDelayTime"));
                                        } catch (Throwable unused) {
                                            i10 = -1;
                                        }
                                        if (i10 >= 0) {
                                            iNextInt = f15580d.nextInt(3000);
                                        } else if (i10 == 0) {
                                            iNextInt = f15580d.nextInt(i10);
                                        }
                                    } else {
                                        iNextInt = f15580d.nextInt(3000);
                                    }
                                    i11 = iNextInt + 2000;
                                }
                            } else {
                                if (map.containsKey("amdcDelayTime")) {
                                    i10 = Integer.parseInt((String) map.remove("amdcDelayTime"));
                                    if (i10 >= 0) {
                                        iNextInt = f15580d.nextInt(3000);
                                    } else if (i10 == 0) {
                                        iNextInt = f15580d.nextInt(i10);
                                    }
                                } else {
                                    iNextInt = f15580d.nextInt(3000);
                                }
                                i11 = iNextInt + 2000;
                            }
                            ALog.f("awcn.AmdcThreadPoolExecutor", "merge amdc request", null, "delay", Integer.valueOf(i11));
                            s3.a.b(i11, new a());
                        }
                        i11 = 0;
                        ALog.f("awcn.AmdcThreadPoolExecutor", "merge amdc request", null, "delay", Integer.valueOf(i11));
                        s3.a.b(i11, new a());
                    } else {
                        Set set5 = (Set) map2.get("hosts");
                        if (map.get("Env") != this.f15583a.get("Env")) {
                            this.f15583a = map;
                        } else if (set5.size() + set3.size() <= 40) {
                            set3.addAll(set5);
                            this.f15583a = map;
                        } else {
                            s3.a.c(new a(map));
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Exception unused2) {
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141292534")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2141292534", new Object[]{this})).booleanValue();
        }
        h hVarC = r3.a.c();
        if (hVarC == null || TextUtils.isEmpty(hVarC.getAppkey())) {
            ALog.f("awcn.AmdcThreadPoolExecutor", "preCheck false: amdc sign is null or appkey is empty", null, new Object[0]);
            return false;
        }
        if (!NetworkStatusHelper.d()) {
            ALog.f("awcn.AmdcThreadPoolExecutor", "preCheck false: no network, don't send amdc request", null, new Object[0]);
            return false;
        }
        if (r3.a.f15576f != null && r3.a.f15575e != null) {
            return true;
        }
        ALog.f("awcn.AmdcThreadPoolExecutor", "preCheck false: appVersion or appName is null", null, new Object[0]);
        return false;
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f15586a;

        public a(HashMap map) {
            this.f15586a = map;
        }

        /* JADX WARN: Code duplicated, block: B:85:0x0185  */
        /* JADX WARN: Code duplicated, block: B:95:0x01af  */
        /* JADX WARN: Code duplicated, block: B:99:0x0188 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            Set set;
            AtomicBoolean atomicBoolean;
            HashSet hashSet;
            HashMap map;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1759071818")) {
                iSurgeon.surgeon$dispatch("-1759071818", new Object[]{this});
                return;
            }
            try {
                try {
                    ALog.f("awcn.AmdcThreadPoolExecutor", "amdc task run start", null, new Object[0]);
                    HashMap map2 = this.f15586a;
                    if (map2 == null) {
                        synchronized (b.class) {
                            b bVar = b.this;
                            map = bVar.f15583a;
                            bVar.f15583a = null;
                        }
                        map2 = map;
                    }
                    if (!NetworkStatusHelper.d()) {
                        ALog.e("awcn.AmdcThreadPoolExecutor", "amdc task not isConnected", null, new Object[0]);
                        AtomicBoolean atomicBoolean2 = b.f15582f;
                        if (atomicBoolean2.get()) {
                            atomicBoolean2.set(false);
                            ALog.f("awcn.AmdcThreadPoolExecutor", "first amdc request completed", null, new Object[0]);
                            return;
                        }
                        return;
                    }
                    if (anet.channel.g.g() != map2.get("Env")) {
                        ALog.h("awcn.AmdcThreadPoolExecutor", "task's env changed", null, new Object[0]);
                        AtomicBoolean atomicBoolean3 = b.f15582f;
                        if (atomicBoolean3.get()) {
                            atomicBoolean3.set(false);
                            ALog.f("awcn.AmdcThreadPoolExecutor", "first amdc request completed", null, new Object[0]);
                            return;
                        }
                        return;
                    }
                    set = (Set) map2.get("hosts");
                    if (set != null) {
                        try {
                            HashSet hashSet2 = b.f15581e;
                            synchronized (hashSet2) {
                                hashSet2.addAll(set);
                            }
                            ALog.f("awcn.AmdcThreadPoolExecutor", "add hosts to sending list", null, "hosts", set);
                        } catch (Exception e10) {
                            e = e10;
                            ALog.d("awcn.AmdcThreadPoolExecutor", "exec amdc task failed.", null, e, new Object[0]);
                            if (set != null) {
                                HashSet hashSet3 = b.f15581e;
                                synchronized (hashSet3) {
                                    hashSet3.removeAll(set);
                                }
                                ALog.f("awcn.AmdcThreadPoolExecutor", "remove hosts from sending list", null, "hosts", set, "sendingHosts", hashSet3);
                            }
                            AtomicBoolean atomicBoolean4 = b.f15582f;
                            if (atomicBoolean4.get()) {
                                atomicBoolean4.set(false);
                                ALog.f("awcn.AmdcThreadPoolExecutor", "first amdc request completed", null, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    AmdcStatistic amdcStatistic = new AmdcStatistic();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    amdcStatistic.startTime = jCurrentTimeMillis;
                    amdcStatistic.sinceNetInitTime = jCurrentTimeMillis - anet.channel.g.h();
                    g3.c cVarA = g3.a.f13433a.a();
                    if (cVarA != null) {
                        amdcStatistic.sinceInitTime = amdcStatistic.startTime - cVarA.f13441c;
                        amdcStatistic.startType = cVarA.f13439a;
                    }
                    if (map2.containsKey("source")) {
                        amdcStatistic.source = String.valueOf(map2.remove("source"));
                    }
                    d.e(f.a(map2), amdcStatistic);
                    ALog.f("awcn.AmdcThreadPoolExecutor", "exec amdc task completed", null, "hosts", set);
                    if (set != null) {
                        HashSet hashSet4 = b.f15581e;
                        synchronized (hashSet4) {
                            hashSet4.removeAll(set);
                        }
                        ALog.f("awcn.AmdcThreadPoolExecutor", "remove hosts from sending list", null, "hosts", set, "sendingHosts", hashSet4);
                    }
                    AtomicBoolean atomicBoolean5 = b.f15582f;
                    if (atomicBoolean5.get()) {
                        atomicBoolean5.set(false);
                        ALog.f("awcn.AmdcThreadPoolExecutor", "first amdc request completed", null, new Object[0]);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        hashSet = b.f15581e;
                        synchronized (hashSet) {
                            hashSet.removeAll(null);
                        }
                        ALog.f("awcn.AmdcThreadPoolExecutor", "remove hosts from sending list", null, "hosts", null, "sendingHosts", hashSet);
                    }
                    atomicBoolean = b.f15582f;
                    if (atomicBoolean.get()) {
                        atomicBoolean.set(false);
                        ALog.f("awcn.AmdcThreadPoolExecutor", "first amdc request completed", null, new Object[0]);
                    }
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                set = null;
            } catch (Throwable th3) {
                th = th3;
                if (0 != 0) {
                    hashSet = b.f15581e;
                    synchronized (hashSet) {
                        hashSet.removeAll(null);
                        ALog.f("awcn.AmdcThreadPoolExecutor", "remove hosts from sending list", null, "hosts", null, "sendingHosts", hashSet);
                    }
                }
                atomicBoolean = b.f15582f;
                if (atomicBoolean.get()) {
                    atomicBoolean.set(false);
                    ALog.f("awcn.AmdcThreadPoolExecutor", "first amdc request completed", null, new Object[0]);
                }
                throw th;
            }
        }

        public a() {
        }
    }
}
