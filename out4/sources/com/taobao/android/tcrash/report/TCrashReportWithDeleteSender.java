package com.taobao.android.tcrash.report;

import com.taobao.android.tcrash.config.Consts;
import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.tcrash.monitor.TCrashMonitor;
import com.taobao.android.tcrash.storage.TbFileManager;
import com.taobao.android.tcrash.tlog.TLogAdapter;
import com.taobao.android.tcrash.utils.FileUtils;
import com.taobao.android.tcrash.utils.Uc2TbUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TCrashReportWithDeleteSender implements ReportSender {
    private static final String TAG = "FileSender";
    private final TCrashEnv mEnv;
    private final Interceptor mInterceptor;
    private final List<ReportSender.Lifecycle> mLifecycles;
    private final FileSender mSender;
    private final TbFileManager mTbFileManager;

    public interface CallbackWithLifecycle extends FileSender.Callback, FileSender.Lifecycle {
    }

    public interface Interceptor {
        boolean intercept(TCrashReport tCrashReport);
    }

    public TCrashReportWithDeleteSender(TCrashEnv tCrashEnv) {
        this(tCrashEnv, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchLifecycle(TCrashReport tCrashReport, boolean z, boolean z2) {
        synchronized (this.mLifecycles) {
            try {
                for (ReportSender.Lifecycle lifecycle : this.mLifecycles) {
                    if (z) {
                        lifecycle.beforeSend(tCrashReport);
                    } else {
                        lifecycle.afterSend(tCrashReport, z2);
                    }
                }
            } catch (Throwable th) {
                Logger.printThrowable(th);
            }
        }
    }

    private void innerSendReport(final TCrashReport tCrashReport) {
        this.mSender.send(tCrashReport.getFile(), tCrashReport.getReportType(), new CallbackWithLifecycle() { // from class: com.taobao.android.tcrash.report.TCrashReportWithDeleteSender.1
            @Override // com.taobao.android.tcrash.report.FileSender.Lifecycle
            public void afterSend(boolean z) {
                TCrashReportWithDeleteSender.this.dispatchLifecycle(tCrashReport, false, z);
            }

            @Override // com.taobao.android.tcrash.report.FileSender.Lifecycle
            public void beforeSend() {
                TCrashReportWithDeleteSender.this.dispatchLifecycle(tCrashReport, true, false);
            }

            @Override // com.taobao.android.tcrash.report.FileSender.Callback
            public void onCompleted(File file, boolean z) {
                TLogAdapter.log(TCrashReportWithDeleteSender.TAG, Boolean.valueOf(z), file.getAbsolutePath());
                if (z) {
                    TCrashMonitor.instance().commit(Consts.STAGE_ANR_HAPPENED_SEND_SUCC, "TCrash", tCrashReport.getReportType());
                    FileUtils.tryDelete(file);
                } else {
                    TCrashMonitor.instance().commit(Consts.STAGE_ANR_HAPPENED_SEND_FAIL, "TCrash", tCrashReport.getReportType());
                    Logger.e("send failed", file.getAbsolutePath());
                }
            }
        });
    }

    private TCrashReport transferReport(TCrashReport tCrashReport) {
        if (this.mTbFileManager.isInMineTombstone(tCrashReport.getFile())) {
            return tCrashReport;
        }
        return new TCrashReport(Uc2TbUtils.toTbFile(this.mEnv, tCrashReport.getFile(), tCrashReport.getReportType()), tCrashReport.getReportType());
    }

    @Override // com.taobao.android.tcrash.report.ReportSender
    public void addLifecycle(ReportSender.Lifecycle lifecycle) {
        if (lifecycle == null) {
            Logger.e(TAG, "lifecycle is null");
            return;
        }
        synchronized (this.mLifecycles) {
            try {
                if (!this.mLifecycles.contains(lifecycle)) {
                    this.mLifecycles.add(lifecycle);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.android.tcrash.report.ReportSender
    public void removeLifecycle(ReportSender.Lifecycle lifecycle) {
        if (lifecycle == null) {
            Logger.e(TAG, "lifecycle is null");
            return;
        }
        synchronized (this.mLifecycles) {
            this.mLifecycles.remove(lifecycle);
        }
    }

    @Override // com.taobao.android.tcrash.report.ReportSender
    public void sendReport(TCrashReport tCrashReport) {
        File file = tCrashReport.getFile();
        if (file == null || !file.exists()) {
            Logger.e(TAG, "invalid file");
            return;
        }
        if (file.length() <= 0) {
            Logger.e(TAG, "empty file");
            FileUtils.tryDelete(file);
            return;
        }
        Interceptor interceptor = this.mInterceptor;
        if (interceptor == null || !interceptor.intercept(tCrashReport)) {
            innerSendReport(transferReport(tCrashReport));
        } else {
            TCrashMonitor.instance().commit(Consts.STAGE_ANR_SEND_INTERRUPT, "TCrash", tCrashReport.getReportType());
        }
    }

    public TCrashReportWithDeleteSender(TCrashEnv tCrashEnv, Interceptor interceptor) {
        this.mSender = new TCrashFileSender();
        this.mLifecycles = new ArrayList();
        this.mEnv = tCrashEnv;
        this.mInterceptor = interceptor;
        this.mTbFileManager = new TbFileManager(tCrashEnv.context(), tCrashEnv.processName());
    }
}
