package dp;

import com.alibaba.ut.abtest.internal.ABContext;
import com.alibaba.ut.abtest.internal.util.Analytics;
import com.alibaba.ut.abtest.internal.util.LogUtils;
import com.alibaba.ut.abtest.internal.util.TaskExecutor;
import com.taobao.augecore.AugeSdkManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    public static a a;

    /* JADX INFO: renamed from: dp.a$a, reason: collision with other inner class name */
    public class RunnableC0099a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                LogUtils.logDAndReport("ABAugeService", "执行同步人群");
                AugeSdkManager.instance().updateInfo();
            } catch (Throwable th) {
                LogUtils.logE("ABAugeService", th.getMessage(), th);
            }
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                LogUtils.logDAndReport("ABAugeService", "执行同步人群");
                AugeSdkManager.instance().updateInfo();
            } catch (Throwable th) {
                LogUtils.logE("ABAugeService", th.getMessage(), th);
            }
        }
    }

    public static void a() {
        try {
            LogUtils.logDAndReport("ABAugeService", "取消同步人群。");
            TaskExecutor.removeBackgroundCallbacks(1001);
        } catch (Throwable th) {
            LogUtils.logE("ABAugeService", th.getMessage(), th);
        }
    }

    public static a b() {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public static void c() {
        try {
            AugeSdkManager.instance().init(ABContext.getInstance().getContext());
            Analytics.registerCrowdStat();
        } catch (Throwable th) {
            LogUtils.logE("ABAugeService", th.getMessage(), th);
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

    public final synchronized void e(long j) {
        try {
            LogUtils.logDAndReport("ABAugeService", "准备同步人群，延时" + j + "毫秒执行。");
            if (j <= 0) {
                TaskExecutor.executeBackground(new b());
            } else if (TaskExecutor.hasBackgroundCallbacks(1001)) {
                LogUtils.logDAndReport("ABAugeService", "同步人群已有任务待运行，取消本次任务。");
            } else {
                TaskExecutor.executeBackgroundDelayed(1001, new RunnableC0099a(), j);
            }
        } catch (Throwable th) {
            LogUtils.logE("ABAugeService", th.getMessage(), th);
        }
    }
}
