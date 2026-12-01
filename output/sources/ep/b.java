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
import com.aliexpress.module.launcher.biz.task.s;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.downloader.request.DownloadListener;
import com.taobao.downloader.request.Param;
import java.io.File;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements DownloadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Charset f52333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f52334b;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f52335a;

        public a(String str) {
            this.f52335a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                String string = FileUtils.toString(new File(this.f52335a), b.this.f52333a);
                if (TextUtils.isEmpty(string)) {
                    LogUtils.logWAndReport("ExpFileDownloadListener", "实验数据文件内容为空！filePath=" + this.f52335a);
                } else {
                    ABContext.getInstance().getEventService().publishEvent(new Event(EventType.ExperimentData, new ExperimentData(string, dp.b.a().f51455a)));
                    if (string.contains("service.crowd")) {
                        dp.a.b().e(Utils.nextRandomInt(ABContext.getInstance().getConfigService().getSyncCrowdDelayed()));
                    }
                }
            } catch (Throwable th2) {
                LogUtils.logEAndReport("ExpFileDownloadListener", i.a.a(th2, new StringBuilder("解析实验文件过程中出现错误，")), th2);
            }
        }
    }

    public static String a() {
        StatFsHelper statFsHelper;
        try {
            StatFsHelper statFsHelper2 = StatFsHelper.f14951h;
            synchronized (StatFsHelper.class) {
                try {
                    if (StatFsHelper.f14951h == null) {
                        StatFsHelper.f14951h = new StatFsHelper();
                    }
                    statFsHelper = StatFsHelper.f14951h;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return Formatter.formatFileSize(ABContext.getInstance().getContext(), statFsHelper.a(StatFsHelper.StorageType.INTERNAL));
        } catch (Exception e12) {
            LogUtils.logE("ExpFileDownloadListener", e12.getMessage(), e12);
            return "";
        }
    }

    @Override // com.taobao.downloader.request.DownloadListener
    public final void onDownloadError(String str, int i12, String str2) {
        if (LogUtils.isLogDebugEnable()) {
            StringBuilder sbB = s.b(i12, "实验数据文件下载失败, errorCode=", ", msg=", str2, ", url=");
            sbB.append(str);
            sbB.append(", availableSpace=");
            sbB.append(a());
            LogUtils.logWAndReport("ExpFileDownloadListener", sbB.toString());
        } else {
            StringBuilder sbB2 = s.b(i12, "实验数据文件下载失败, errorCode=", ", msg=", str2, ", url=");
            sbB2.append(str);
            LogUtils.logWAndReport("ExpFileDownloadListener", sbB2.toString());
        }
        Analytics.commitFail("DownloadAlarm", "Experiment", String.valueOf(i12), str2, true);
    }

    @Override // com.taobao.downloader.request.DownloadListener
    public final void onDownloadFinish(String str, String str2) {
        StringBuilder sbC = i.c("实验数据文件下载完成, url=", str, ", filePath=", str2, ", fileSize=");
        sbC.append(new File(str2).length());
        sbC.append(AVFSCacheConstants.COMMA_SEP);
        sbC.append(this);
        LogUtils.logDAndReport("ExpFileDownloadListener", sbC.toString());
        Analytics.commitCounter("ExperimentDataReachFile", String.valueOf(this.f52334b));
        Analytics.commitSuccess("DownloadAlarm", "Experiment");
        TaskExecutor.executeBackground(new a(str2));
    }

    @Override // com.taobao.downloader.request.DownloadListener
    public final void onDownloadProgress(int i12) {
        LogUtils.logD("ExpFileDownloadListener", "onDownloadProgress, progress=" + i12 + AVFSCacheConstants.COMMA_SEP + this);
    }

    @Override // com.taobao.downloader.request.DownloadListener
    public final void onDownloadStateChange(String str, boolean z12) {
        LogUtils.logD("ExpFileDownloadListener", "onDownloadStateChange, url=" + str + ", isDownloading=" + z12 + AVFSCacheConstants.COMMA_SEP + this);
    }

    @Override // com.taobao.downloader.request.DownloadListener
    public final void onFinish(boolean z12) {
        LogUtils.logD("ExpFileDownloadListener", "onFinish, allSuccess=" + z12 + AVFSCacheConstants.COMMA_SEP + this);
    }

    @Override // com.taobao.downloader.request.DownloadListener
    public final void onNetworkLimit(int i12, Param param, DownloadListener.NetworkLimitCallback networkLimitCallback) {
        LogUtils.logD("ExpFileDownloadListener", "onNetworkLimit, netType=" + i12 + ", downloadParam=" + param + ", networkLimitCallback=" + networkLimitCallback + AVFSCacheConstants.COMMA_SEP + this);
    }
}
