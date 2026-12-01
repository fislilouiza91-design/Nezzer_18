package ep;

import ag0.i;
import android.text.TextUtils;
import android.text.format.Formatter;
import com.alibaba.ut.abtest.event.Event;
import com.alibaba.ut.abtest.event.EventType;
import com.alibaba.ut.abtest.event.internal.ExperimentData;
import com.alibaba.ut.abtest.internal.ABContext;
import com.alibaba.ut.abtest.internal.util.Analytics;
import com.alibaba.ut.abtest.internal.util.FileUtils;
import com.alibaba.ut.abtest.internal.util.LogUtils;
import com.alibaba.ut.abtest.internal.util.TaskExecutor;
import com.alibaba.ut.abtest.internal.util.Utils;
import com.alibaba.ut.abtest.push.util.StatFsHelper;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.launcher.biz.task.s;
import com.taobao.downloader.request.DownloadListener;
import com.taobao.downloader.request.Param;
import java.io.File;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements DownloadListener {
    public Charset a;
    public long b;

    public class a implements Runnable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                String string = FileUtils.toString(new File(this.a), b.this.a);
                if (TextUtils.isEmpty(string)) {
                    LogUtils.logWAndReport("ExpFileDownloadListener", "实验数据文件内容为空！filePath=" + this.a);
                } else {
                    ABContext.getInstance().getEventService().publishEvent(new Event(EventType.ExperimentData, new ExperimentData(string, dp.b.a().a)));
                    if (string.contains("service.crowd")) {
                        dp.a.b().e(Utils.nextRandomInt(ABContext.getInstance().getConfigService().getSyncCrowdDelayed()));
                    }
                }
            } catch (Throwable th) {
                LogUtils.logEAndReport("ExpFileDownloadListener", i.a.a(th, new StringBuilder("解析实验文件过程中出现错误，")), th);
            }
        }
    }

    public static String a() {
        StatFsHelper statFsHelper;
        try {
            StatFsHelper statFsHelper2 = StatFsHelper.h;
            synchronized (StatFsHelper.class) {
                try {
                    if (StatFsHelper.h == null) {
                        StatFsHelper.h = new StatFsHelper();
                    }
                    statFsHelper = StatFsHelper.h;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return Formatter.formatFileSize(ABContext.getInstance().getContext(), statFsHelper.a(StatFsHelper.StorageType.INTERNAL));
        } catch (Exception e) {
            LogUtils.logE("ExpFileDownloadListener", e.getMessage(), e);
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public final void onDownloadError(String str, int i, String str2) {
        if (LogUtils.isLogDebugEnable()) {
            StringBuilder sbB = s.b(i, "实验数据文件下载失败, errorCode=", ", msg=", str2, ", url=");
            sbB.append(str);
            sbB.append(", availableSpace=");
            sbB.append(a());
            LogUtils.logWAndReport("ExpFileDownloadListener", sbB.toString());
        } else {
            StringBuilder sbB2 = s.b(i, "实验数据文件下载失败, errorCode=", ", msg=", str2, ", url=");
            sbB2.append(str);
            LogUtils.logWAndReport("ExpFileDownloadListener", sbB2.toString());
        }
        Analytics.commitFail("DownloadAlarm", "Experiment", String.valueOf(i), str2, true);
    }

    public final void onDownloadFinish(String str, String str2) {
        StringBuilder sbC = i.c("实验数据文件下载完成, url=", str, ", filePath=", str2, ", fileSize=");
        sbC.append(new File(str2).length());
        sbC.append(", ");
        sbC.append(this);
        LogUtils.logDAndReport("ExpFileDownloadListener", sbC.toString());
        Analytics.commitCounter("ExperimentDataReachFile", String.valueOf(this.b));
        Analytics.commitSuccess("DownloadAlarm", "Experiment");
        TaskExecutor.executeBackground(new a(str2));
    }

    public final void onDownloadProgress(int i) {
        LogUtils.logD("ExpFileDownloadListener", "onDownloadProgress, progress=" + i + ", " + this);
    }

    public final void onDownloadStateChange(String str, boolean z) {
        LogUtils.logD("ExpFileDownloadListener", "onDownloadStateChange, url=" + str + ", isDownloading=" + z + ", " + this);
    }

    public final void onFinish(boolean z) {
        LogUtils.logD("ExpFileDownloadListener", "onFinish, allSuccess=" + z + ", " + this);
    }

    public final void onNetworkLimit(int i, Param param, DownloadListener.NetworkLimitCallback networkLimitCallback) {
        LogUtils.logD("ExpFileDownloadListener", "onNetworkLimit, netType=" + i + ", downloadParam=" + param + ", networkLimitCallback=" + networkLimitCallback + ", " + this);
    }
}
