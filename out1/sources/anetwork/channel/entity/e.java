package anetwork.channel.entity;

import anet.channel.statist.NetErrorDetect;
import anet.channel.util.ALog;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NetErrorDetect f4299a = new NetErrorDetect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f4300b = new ConcurrentHashMap();

    public static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f4304d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicBoolean f4301a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CountDownLatch f4302b = new CountDownLatch(2);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CountDownLatch f4303c = new CountDownLatch(3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f4305e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f4306f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f4307g = null;

        public a(String str) {
            this.f4304d = str;
        }
    }

    public static void a(a aVar) {
        CountDownLatch countDownLatch = aVar.f4303c;
        countDownLatch.countDown();
        if (countDownLatch.getCount() == 0) {
            NetErrorDetect netErrorDetect = f4299a;
            netErrorDetect.detectResultMap.put("google", aVar.f4307g);
            netErrorDetect.detectResultMap.put("aserver", aVar.f4305e);
            netErrorDetect.detectResultMap.put("googledns", aVar.f4306f);
            ALog.e("anet.ProbeTaskInfo", "[handleTcpPingAllCompleted] 探测结果: " + netErrorDetect.detectResultMap.toString(), null, new Object[0]);
            ALog.e("anet.ProbeTaskInfo", "[handleProbeTaskFinished] 探测任务完成", null, new Object[0]);
            aVar.f4302b.countDown();
            c(aVar);
        }
    }

    public static void b(String str, String str2) {
        try {
            ALog.e("anet.ProbeTaskInfo", "[startMtrDetect] 开始MTR探测: ".concat(str), null, new Object[0]);
            com.aidc.netdetect.a.b(str, str2, new c(str));
        } catch (Throwable th2) {
            ALog.e("anet.ProbeTaskInfo", i.a.a(th2, new StringBuilder("[startMtrDetect] error: ")), String.valueOf(th2), new Object[0]);
        }
    }

    public static void c(a aVar) {
        if (aVar.f4302b.getCount() != 0 || !aVar.f4301a.compareAndSet(false, true)) {
            ALog.e("anet.ProbeTaskInfo", "[checkAndCompleteTask] 等待另一个任务完成, 剩余任务数: " + aVar.f4302b.getCount(), null, new Object[0]);
            return;
        }
        ALog.e("anet.ProbeTaskInfo", "[checkAndCompleteTask] 两个任务都已完成，开始上报结果", null, new Object[0]);
        try {
            NetErrorDetect netErrorDetect = f4299a;
            netErrorDetect.falcoIds = netErrorDetect.getFalcoIdsStr();
            netErrorDetect.detectResult = netErrorDetect.getDetectResultStr();
            ALog.e("anet.ProbeTaskInfo", "[checkAndCompleteTask] 埋点数据准备完成 - falcoIds: " + netErrorDetect.falcoIds + ", detectResult: " + netErrorDetect.detectResult, null, new Object[0]);
            y2.a.f17057a.commitStat(netErrorDetect);
        } catch (Throwable th2) {
            ALog.e("anet.ProbeTaskInfo", i.a.a(th2, new StringBuilder("[reportProbeResult] error: ")), String.valueOf(th2), new Object[0]);
        }
        f4300b.remove(aVar.f4304d);
    }
}
