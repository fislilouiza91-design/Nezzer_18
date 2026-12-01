package com.taobao.android.tcrash;

import android.content.SharedPreferences;
import com.aliexpress.module.global.payment.test.m;
import com.aliexpress.module.global.payment.test.n;
import com.aliexpress.module.home.kr.anc.tab.x;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.tcrash.annotation.FileType;
import com.taobao.android.tcrash.anr.LastAnrStatusManager;
import com.taobao.android.tcrash.common.Switcher;
import com.taobao.android.tcrash.config.Configuration;
import com.taobao.android.tcrash.config.Consts;
import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.core.OnCompletedListener;
import com.taobao.android.tcrash.core.TCrashManager;
import com.taobao.android.tcrash.extra.ActivityResExtra;
import com.taobao.android.tcrash.extra.AppDataExtra;
import com.taobao.android.tcrash.extra.AppLifecycleData;
import com.taobao.android.tcrash.extra.BidExtra;
import com.taobao.android.tcrash.extra.CastResExtra;
import com.taobao.android.tcrash.extra.ClassLoaderExtra;
import com.taobao.android.tcrash.extra.FlexaSoExtra;
import com.taobao.android.tcrash.extra.InstrumentationExtra;
import com.taobao.android.tcrash.extra.OOMDataExtra;
import com.taobao.android.tcrash.extra.ReceiverServiceExtra;
import com.taobao.android.tcrash.extra.TLogExtra;
import com.taobao.android.tcrash.ignore.FakeFinalizeExceptionIgnore;
import com.taobao.android.tcrash.ignore.NonSystemThreadIgnore;
import com.taobao.android.tcrash.launch.FileTask;
import com.taobao.android.tcrash.launch.TbAnrFilesFilter;
import com.taobao.android.tcrash.launch.TbCrashFilesFilter;
import com.taobao.android.tcrash.launch.UcAnrFilesFilter;
import com.taobao.android.tcrash.launch.UcCrashFilesFilter;
import com.taobao.android.tcrash.launch.UcOtherFileFilter;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.tcrash.monitor.TCrashLife;
import com.taobao.android.tcrash.monitor.TCrashLifecycle;
import com.taobao.android.tcrash.monitor.TCrashMonitor;
import com.taobao.android.tcrash.report.ReportSender;
import com.taobao.android.tcrash.report.TCrashReport;
import com.taobao.android.tcrash.report.TCrashReportFactory;
import com.taobao.android.tcrash.report.TCrashReportWithDeleteSender;
import com.taobao.android.tcrash.scheduler.Schedulers;
import com.taobao.android.tcrash.storage.TbFileManager;
import com.taobao.android.tcrash.utils.FileUtils;
import java.io.File;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TCrashAdapter {
    private static final int LEFT_COUNT = 20;
    private static final String TAG = "TCrashAdapter";
    private final TCrashLifecycle mLifecycle;
    private final UncaughtCrashManager mManager;
    private final ReportSender mReportSender;

    public static class AnrInterceptor implements TCrashReportWithDeleteSender.Interceptor {
        private final TCrashEnv env;

        public AnrInterceptor(TCrashEnv tCrashEnv) {
            this.env = tCrashEnv;
        }

        private boolean doInterceptAnrAction(TCrashReport tCrashReport) {
            try {
                if (new Random().nextFloat() > Float.parseFloat(this.env.context().getSharedPreferences("CRASH_SDK", 0).getString("SendPercent", "0.22"))) {
                    TCrashMonitor.instance().commit(Consts.STAGE_ANR_FILE_DELETED, "TCrash", tCrashReport.getReportType());
                    FileUtils.tryDelete(tCrashReport.getFile());
                    return true;
                }
            } catch (Exception e) {
                Logger.printThrowable(e);
            }
            return false;
        }

        @Override // com.taobao.android.tcrash.report.TCrashReportWithDeleteSender.Interceptor
        public boolean intercept(TCrashReport tCrashReport) {
            if (!FileType.ANR.equals(tCrashReport.getReportType())) {
                return false;
            }
            LastAnrStatusManager.create(this.env).clearIdle();
            return doInterceptAnrAction(tCrashReport);
        }
    }

    public class LocalFileTask implements Runnable {
        private final TCrashEnv mEnv;

        public LocalFileTask(TCrashEnv tCrashEnv) {
            this.mEnv = tCrashEnv;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0(File file) {
            TCrashReport tCrashReportCreate = TCrashReportFactory.create(file);
            if (tCrashReportCreate != null) {
                TCrashMonitor.instance().commit(Consts.STAGE_ANR_HAPPENED_LAUNCH_SEND, "TCrash", tCrashReportCreate.getReportType());
                TCrashAdapter.this.mReportSender.sendReport(tCrashReportCreate);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$run$1(File file) {
            String absolutePath = file.getAbsolutePath();
            if (absolutePath.endsWith("anr.log")) {
                TCrashMonitor.instance().commit(Consts.STAGE_ANR_FILE_LAUNCH_DELETED, "TCrash", FileType.ANR);
            } else if (absolutePath.endsWith("java.log")) {
                TCrashMonitor.instance().commit(Consts.STAGE_ANR_FILE_LAUNCH_DELETED, "TCrash", FileType.CRASH_JAVA);
            } else if (absolutePath.endsWith("jni.log") || absolutePath.endsWith("native.log")) {
                TCrashMonitor.instance().commit(Consts.STAGE_ANR_FILE_LAUNCH_DELETED, "TCrash", "native");
            }
            FileUtils.tryDelete(file);
        }

        @Override // java.lang.Runnable
        public void run() {
            int iClearOldestFiles = new TbFileManager(this.mEnv.context(), this.mEnv.processName()).clearOldestFiles(20);
            if (iClearOldestFiles > 0) {
                TCrashAdapter.this.mLifecycle.onAppDeleted("del", "" + iClearOldestFiles);
            }
            FileTask.FileAction fileAction = new FileTask.FileAction() { // from class: com.taobao.android.tcrash.i
                @Override // com.taobao.android.tcrash.launch.FileTask.FileAction
                public final void accept(File file) {
                    this.a.lambda$run$0(file);
                }
            };
            j jVar = new j();
            File[] fileArrFilter = new TbCrashFilesFilter(this.mEnv).filter();
            File[] fileArrFilter2 = new UcCrashFilesFilter(this.mEnv).filter();
            if (Switcher.value("delDupAnr", false)) {
                FileTask.with(new TbAnrFilesFilter(this.mEnv).filter(), jVar).execute();
            } else {
                FileTask.with(new TbAnrFilesFilter(this.mEnv).filter(), fileAction).execute();
            }
            FileTask.with(fileArrFilter, fileAction).execute();
            FileTask.with(fileArrFilter2, fileAction).execute();
            FileTask.with(new UcAnrFilesFilter(this.mEnv).filter(), fileAction).execute();
            FileTask.with(new UcOtherFileFilter(this.mEnv).filter(), jVar).execute();
        }
    }

    private TCrashAdapter(TCrashEnv tCrashEnv, Map<String, Object> map) {
        loadLocalConfigure(tCrashEnv);
        this.mReportSender = buildReportSender(tCrashEnv);
        this.mLifecycle = buildLifecycle(tCrashEnv);
        this.mManager = buildCrashManager(tCrashEnv);
        updateSwitcher(tCrashEnv);
    }

    private UncaughtCrashManager buildCrashManager(TCrashEnv tCrashEnv) {
        TCrashManager tCrashManagerCreateTCrashManager = createTCrashManager(tCrashEnv);
        TCrashSDK.instance().setUncaughtCrashManager(tCrashManagerCreateTCrashManager);
        return tCrashManagerCreateTCrashManager;
    }

    private TCrashLifecycle buildLifecycle(TCrashEnv tCrashEnv) {
        final TCrashLife tCrashLife = new TCrashLife(tCrashEnv.context(), tCrashEnv.processName());
        this.mReportSender.addLifecycle(new ReportSender.Lifecycle() { // from class: com.taobao.android.tcrash.TCrashAdapter.1
            @Override // com.taobao.android.tcrash.report.ReportSender.Lifecycle
            public void afterSend(TCrashReport tCrashReport, boolean z) {
                tCrashLife.onAppSend("afterSend:" + tCrashReport.getReportType() + Constants.Symbol.COLON + z, tCrashReport.getFile().getName());
            }

            @Override // com.taobao.android.tcrash.report.ReportSender.Lifecycle
            public void beforeSend(TCrashReport tCrashReport) {
                tCrashLife.onAppSend("beforeSend:" + tCrashReport.getReportType(), tCrashReport.getFile().getName());
            }
        });
        tCrashLife.onAppStarted();
        return tCrashLife;
    }

    private ReportSender buildReportSender(TCrashEnv tCrashEnv) {
        return new TCrashReportWithDeleteSender(tCrashEnv, new AnrInterceptor(tCrashEnv));
    }

    public static TCrashAdapter create(TCrashEnv tCrashEnv, Map<String, Object> map) {
        return new TCrashAdapter(tCrashEnv, map);
    }

    private TCrashManager createTCrashManager(TCrashEnv tCrashEnv) {
        TCrashManager tCrashManager = new TCrashManager(tCrashEnv);
        Configuration configurationInstance = Configuration.instance();
        if (configurationInstance.getBoolean(Configuration.enableFinalizeFake, true)) {
            tCrashManager.getJvmCatcher().addIgnore(new FakeFinalizeExceptionIgnore()).addIgnore(new NonSystemThreadIgnore());
        }
        BidExtra bidExtra = new BidExtra(tCrashEnv.context());
        TLogExtra tLogExtra = new TLogExtra();
        if (configurationInstance.getBoolean(Configuration.enableUncaughtExceptionCatch, true)) {
            tCrashManager.getJvmCatcher().redirectJvmFileBuilder(new TCrashFileBuilder(tCrashEnv)).addJvmUncaughtCrashListener(bidExtra).addJvmUncaughtCrashListener(new AppDataExtra(tCrashEnv.context())).addJvmUncaughtCrashListener(new OOMDataExtra(tCrashEnv.context())).addJvmUncaughtCrashListener(new ReceiverServiceExtra(tCrashEnv.context())).addJvmUncaughtCrashListener(new ClassLoaderExtra()).addJvmUncaughtCrashListener(new FlexaSoExtra(tCrashEnv)).addJvmUncaughtCrashListener(new ActivityResExtra(tCrashEnv)).addJvmUncaughtCrashListener(new InstrumentationExtra()).addJvmUncaughtCrashListener(new CastResExtra(tCrashEnv.context())).addJvmUncaughtCrashListener(tLogExtra).addFileCreatedListener(new OnFileCreatedListener() { // from class: com.taobao.android.tcrash.d
                @Override // com.taobao.android.tcrash.OnFileCreatedListener
                public final void onFileCreated(String str) {
                    this.a.lambda$createTCrashManager$0(str);
                }
            }).setOnCompletedListener(new OnCompletedListener() { // from class: com.taobao.android.tcrash.e
                @Override // com.taobao.android.tcrash.core.OnCompletedListener
                public final void onCompleted(String str) {
                    this.a.lambda$createTCrashManager$1(str);
                }
            });
        }
        if (configurationInstance.getBoolean(Configuration.enableNativeExceptionCatch, true)) {
            tCrashManager.getNativeCatcher().addNativeFileCreatedListener(new OnFileCreatedListener() { // from class: com.taobao.android.tcrash.f
                @Override // com.taobao.android.tcrash.OnFileCreatedListener
                public final void onFileCreated(String str) {
                    this.a.lambda$createTCrashManager$2(str);
                }
            }).setNativeCaughtCompletedListener(new x(tCrashEnv));
        }
        if (configurationInstance.getBoolean(Configuration.enableANRCatch, true)) {
            tCrashManager.getNativeCatcher().addAnrUncaughtListener(bidExtra).addAnrUncaughtListener(tLogExtra).addAnrFileCreatedListener(new OnFileCreatedListener() { // from class: com.taobao.android.tcrash.g
                @Override // com.taobao.android.tcrash.OnFileCreatedListener
                public final void onFileCreated(String str) {
                    this.a.lambda$createTCrashManager$4(str);
                }
            }).addAnrFileCreatedListener(new h()).setAnrCaughtCompletedListener(new AnrCompletedAction(tCrashEnv, new m(this, 2)));
        }
        UncaughtCrashHeader uncaughtCrashHeader = tCrashManager.getUncaughtCrashHeader();
        uncaughtCrashHeader.addHeaderInfo("lastVersion", getLastVersion(tCrashEnv));
        tCrashEnv.context().registerActivityLifecycleCallbacks(new AppLifecycleData(new n(uncaughtCrashHeader)));
        return tCrashManager;
    }

    private String getLastVersion(TCrashEnv tCrashEnv) {
        SharedPreferences sharedPreferences = tCrashEnv.context().getSharedPreferences("CRASH_SDK", 0);
        String string = sharedPreferences.getString("lastVersion", "null");
        String strAppVersion = tCrashEnv.appVersion();
        if (!strAppVersion.equals(string)) {
            sharedPreferences.edit().putString("lastVersion", strAppVersion).apply();
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createTCrashManager$0(String str) {
        this.mLifecycle.onAppExit(FileType.CRASH_JAVA, new File(str).getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createTCrashManager$1(String str) {
        this.mReportSender.sendReport(TCrashReportFactory.create(new File(str), FileType.CRASH_JAVA));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createTCrashManager$2(String str) {
        this.mLifecycle.onAppExit("native", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createTCrashManager$4(String str) {
        this.mLifecycle.onAppExit(FileType.ANR, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createTCrashManager$5(String str) {
        TCrashMonitor.instance().commit(Consts.STAGE_ANR_HAPPENED, "TCrash", FileType.ANR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createTCrashManager$6(File file, boolean z) {
        if (z) {
            this.mReportSender.sendReport(TCrashReportFactory.create(file, FileType.ANR));
            TCrashMonitor.instance().commit(Consts.STAGE_ANR_HAPPENED_SEND, "TCrash", FileType.ANR);
        }
    }

    private void loadLocalConfigure(TCrashEnv tCrashEnv) {
        try {
            Switcher.update(tCrashEnv.context().getSharedPreferences("CRASH_SDK", 0).getAll());
        } catch (Exception unused) {
        }
    }

    private void updateSwitcher(TCrashEnv tCrashEnv) {
        try {
            Switcher.update(tCrashEnv.context().getSharedPreferences("CRASH_SDK", 0).getAll());
        } catch (Exception unused) {
        }
    }

    public void addSendLifecycle(ReportSender.Lifecycle lifecycle) {
        if (lifecycle != null) {
            this.mReportSender.addLifecycle(lifecycle);
        }
    }

    public UncaughtCrashManager getManager() {
        return this.mManager;
    }

    public void removeSendLifecycle(ReportSender.Lifecycle lifecycle) {
        if (lifecycle != null) {
            this.mReportSender.removeLifecycle(lifecycle);
        }
    }

    public void sendLastCrashToEmas(TCrashEnv tCrashEnv) {
        Schedulers.with(new LocalFileTask(tCrashEnv)).workOn(Schedulers.sScheduler).schedule();
    }
}
