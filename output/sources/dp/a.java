package dp;

import com.alibaba.ut.abtest.internal.ABContext;
import com.alibaba.ut.abtest.internal.util.Analytics;
import com.alibaba.ut.abtest.internal.util.LogUtils;
import com.alibaba.ut.abtest.internal.util.TaskExecutor;
import com.taobao.augecore.AugeSdkManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f51453a;

    /* JADX INFO: renamed from: dp.a$a, reason: collision with other inner class name */
    public class RunnableC0494a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                LogUtils.logDAndReport("ABAugeService", "执行同步人群");
                AugeSdkManager.instance().updateInfo();
            } catch (Throwable th2) {
                LogUtils.logE("ABAugeService", th2.getMessage(), th2);
            }
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                LogUtils.logDAndReport("ABAugeService", "执行同步人群");
                AugeSdkManager.instance().updateInfo();
            } catch (Throwable th2) {
                LogUtils.logE("ABAugeService", th2.getMessage(), th2);
            }
        }
    }

    public static void a() {
        try {
            LogUtils.logDAndReport("ABAugeService", "取消同步人群。");
            TaskExecutor.removeBackgroundCallbacks(1001);
        } catch (Throwable th2) {
            LogUtils.logE("ABAugeService", th2.getMessage(), th2);
        }
    }

    public static a b() {
        if (f51453a == null) {
            synchronized (a.class) {
                try {
                    if (f51453a == null) {
                        f51453a = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f51453a;
    }

    public static void c() {
        try {
            AugeSdkManager.instance().init(ABContext.getInstance().getContext());
            Analytics.registerCrowdStat();
        } catch (Throwable th2) {
            LogUtils.logE("ABAugeService", th2.getMessage(), th2);
        }
    }

    public static boolean d(String str) {
        try {
            long jNanoTime = System.nanoTime();
            boolean crowdIdSyn = AugeSdkManager.instance().getCrowdIdSyn(str, "dT1hbnQ");
            long jNanoTime2 = System.nanoTime();
            Analytics.trackAuge(str, crowdIdSyn);
            Analytics.commitCrowdStat(str, jNanoTime2 - jNanoTime);
            if (crowdIdSyn) {
                Analytics.commitCounter("CrowdEffectiveCounter", str);
            }
            Analytics.commitCounter("CrowdInvokeCounter", str);
            return crowdIdSyn;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final synchronized void e(long j12) {
        try {
            LogUtils.logDAndReport("ABAugeService", "准备同步人群，延时" + j12 + "毫秒执行。");
            if (j12 <= 0) {
                TaskExecutor.executeBackground(new b());
            } else if (TaskExecutor.hasBackgroundCallbacks(1001)) {
                LogUtils.logDAndReport("ABAugeService", "同步人群已有任务待运行，取消本次任务。");
            } else {
                TaskExecutor.executeBackgroundDelayed(1001, new RunnableC0494a(), j12);
            }
        } catch (Throwable th2) {
            LogUtils.logE("ABAugeService", th2.getMessage(), th2);
        }
    }
}
