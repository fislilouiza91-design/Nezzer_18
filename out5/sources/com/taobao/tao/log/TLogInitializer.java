package com.taobao.tao.log;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import aq0.a0;
import at0.b;
import com.taobao.android.tlog.protocol.TLogSecret;
import com.taobao.tao.log.interceptor.ITLogRealTimeUploader;
import com.taobao.tao.log.interceptor.RealTimeLogManager;
import com.taobao.tao.log.interceptor.RealTimeLogMessageManager;
import com.taobao.tao.log.interceptor.RealTimeLogMtopUploader;
import com.taobao.tao.log.message.MessageInfo;
import com.taobao.tao.log.message.MessageSender;
import com.taobao.tao.log.monitor.DefaultTLogMonitorImpl;
import com.taobao.tao.log.monitor.TLogMonitor;
import com.taobao.tao.log.statistics.DefaultTLogStatistics;
import com.taobao.tao.log.statistics.ITLogStatistics;
import com.taobao.tao.log.statistics.TLogStatisticsManager;
import com.taobao.tao.log.task.CommandManager;
import com.taobao.tao.log.task.PullTask;
import com.taobao.tao.log.task.StartUpRequestTask;
import com.taobao.tao.log.upload.FileUploadManager;
import com.taobao.tao.log.upload.LogUploader;
import com.taobao.tao.log.uploader.service.CommonUDFUploader;
import com.taobao.tao.log.uploader.service.TLogFileUploader;
import com.taobao.tao.log.utils.TLogFileManager;
import com.taobao.tao.log.utils.TLogMultiProcessTool;
import com.taobao.tao.log.utils.TLogThreadPool;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogInitializer {
    public static final int INIT_END = 2;
    public static final int INIT_ING = 1;
    public static final int INIT_NO = 0;
    private static final String TAG = "TLOG";
    public String accsServiceId;
    public String accsTag;
    private Application application;
    private Context context;
    public Map<String, TLogFileUploader> fileUploaderMap;
    private ITLogStatistics iTLogStatistics;
    private LogUploader logUploader;
    private volatile int mInitState;
    public String messageHostName;
    private MessageSender messageSender;
    public String ossBucketName;
    private ITLogRealTimeUploader realTimeUploader;
    public String realtimeAccsServiceId;
    private TLogMonitor tLogMonitor;

    public static class SingletonHolder {
        private static final TLogInitializer INSTANCE = new TLogInitializer();

        private SingletonHolder() {
        }
    }

    public static TLogInitializer getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public static ITLogController getTLogControler() {
        return TLogController.getInstance();
    }

    public static String getUTDID() {
        return TLogConfig.utdid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startUpAndPull$0() {
        try {
            if (TLogConfig.isMainProcess()) {
                RealTimeLogManager.checkOnceConfig(this.context);
                TLogStatisticsManager.statisticsFile(this.context);
                FileUploadManager.checkFailedUpload();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public TLogInitializer builder(Context context, LogLevel logLevel, String str, String str2, String str3, String str4) {
        if (this.mInitState == 0) {
            this.context = context;
            TLogConfig.isAppDebug = TLogUtils.isAPKDebug(context);
            TLogConfig.logLevel = logLevel;
            TLogConfig.appkey = str3;
            TLogConfig.appVersion = str4;
            if (!TextUtils.isEmpty(str2)) {
                TLogConfig.namePrefix = str2.replaceAll("[:*?<>|\"\\\\/]", "-");
            }
        }
        return this;
    }

    public TLogInitializer changeRsaPublishKey(String str) {
        if (str != null) {
            TLogSecret.getInstance().setRsapublickey(str);
        }
        return this;
    }

    public TLogInitializer disableToLogcat() {
        TLogConfig.isAppDebug = false;
        return this;
    }

    public TLogInitializer enableLogIntercept(boolean z, boolean z2) {
        TLogConfig.isInterceptEnable = z;
        TLogConfig.isRealTimeLogEnable = z2;
        return this;
    }

    public TLogInitializer enableSlice(boolean z) {
        TLogConfig.useSlice = z;
        return this;
    }

    public TLogInitializer enableZstd(boolean z) {
        TLogConfig.useZstd = z;
        return this;
    }

    public String getAppId() {
        if (TLogConfig.appId == null) {
            TLogConfig.appId = a0.b(new StringBuilder(), TLogConfig.appkey, "@android");
        }
        return TLogConfig.appId;
    }

    public String getAppVersion() {
        return TLogConfig.appVersion;
    }

    public String getAppkey() {
        return TLogConfig.appkey;
    }

    public Application getApplication() {
        return this.application;
    }

    public Context getContext() {
        return this.context;
    }

    public int getInitState() {
        return this.mInitState;
    }

    public LogUploader getLogUploader() {
        return this.logUploader;
    }

    public MessageSender getMessageSender() {
        return this.messageSender;
    }

    public String getNameprefix() {
        return TLogConfig.namePrefix;
    }

    public String getPackageName() {
        return TLogConfig.packageName;
    }

    public String getProcessName() {
        return TLogConfig.processName;
    }

    public ITLogRealTimeUploader getRealTimeUploader() {
        if (this.realTimeUploader == null) {
            this.realTimeUploader = new RealTimeLogMtopUploader();
        }
        return this.realTimeUploader;
    }

    public ITLogStatistics getTLogStatistics() {
        if (this.iTLogStatistics == null) {
            this.iTLogStatistics = new DefaultTLogStatistics();
        }
        return this.iTLogStatistics;
    }

    public String getTtid() {
        return TLogConfig.ttid;
    }

    public String getUserNick() {
        return TLogConfig.userNick;
    }

    public TLogMonitor gettLogMonitor() {
        if (this.tLogMonitor == null) {
            this.tLogMonitor = new DefaultTLogMonitorImpl();
        }
        return this.tLogMonitor;
    }

    public TLogInitializer init() {
        if (this.mInitState != 0) {
            return this;
        }
        this.mInitState = 1;
        TLogMultiProcessTool.registerMultiProcessReceiver(this.context);
        TLogConfig.load(this.context);
        TLogFileManager.init(this.context);
        TLogStatisticsManager.init(this.context, TLogConfig.utConfigRate, TLogConfig.fileSizeRate);
        RealTimeLogManager.init(this.context);
        TLogNative.appenderOpen(TLogConfig.logLevel.getIndex(), TLogFileManager.getLogCacheDir().getAbsolutePath(), TLogFileManager.getLogFileDir().getAbsolutePath(), TLogConfig.namePrefix, TLogFileManager.getLogSuffix(), TLogConfig.appkey, TLogConfig.logMaxSize, TLogConfig.logCacheSize, TLogConfig.useZstd, TLogConfig.zstdLevel, TLogConfig.maxLogDays, TLogConfig.useSlice, TLogConfig.sliceSize, TLogConfig.sliceTotalSize);
        if (TLogNative.isSoOpen()) {
            try {
                TLogNative.setConsoleLogOpen(false);
            } catch (Throwable unused) {
            }
        }
        TLogController.getInstance().updateLogLevel(TLogConfig.logLevel);
        TLogController.getInstance().updateAsyncConfig();
        CommandManager.getInstance().init();
        CommonUDFUploader commonUDFUploader = new CommonUDFUploader();
        setTLogUserDefineUploader(commonUDFUploader.getBizCode(), commonUDFUploader);
        this.mInitState = 2;
        TLog.loge("TLOG", "init", "tlog init end! Config: " + TLogConfig.dumpConfig());
        return this;
    }

    public boolean isDebugable() {
        return TLogConfig.isDebug || TLogConfig.isAppDebug;
    }

    public boolean isScanUploadEnable() {
        return TLogConfig.tlogScanUpload;
    }

    public TLogInitializer setAppId(String str) {
        TLogConfig.appId = str;
        return this;
    }

    public TLogInitializer setAppVersion(String str) {
        TLogConfig.appVersion = str;
        return this;
    }

    public TLogInitializer setApplication(Application application) {
        this.application = application;
        return this;
    }

    public TLogInitializer setBufferSize(int i) {
        TLogConfig.logCacheSize = i;
        TLogConfig.isUserSetBuffer = true;
        return this;
    }

    public TLogInitializer setCurrentLogUploadScope(int i) {
        TLogConfig.uploadSliceScope = i;
        return this;
    }

    public TLogInitializer setDebugMode(boolean z) {
        TLogConfig.isDebug = z;
        return this;
    }

    public TLogInitializer setDefaultFileRate(int i) {
        TLogConfig.fileSizeRate = i;
        return this;
    }

    public TLogInitializer setDefaultUTRate(int i) {
        TLogConfig.utConfigRate = i;
        return this;
    }

    @Deprecated
    public TLogInitializer setInitSync(boolean z) {
        return this;
    }

    public TLogInitializer setLogMaxSize(long j) {
        TLogConfig.logMaxSize = j;
        return this;
    }

    public TLogInitializer setLogUploader(LogUploader logUploader) {
        this.logUploader = logUploader;
        return this;
    }

    public TLogInitializer setMaxLogDays(int i) {
        TLogConfig.maxLogDays = i;
        return this;
    }

    public TLogInitializer setMessageSender(MessageSender messageSender) {
        this.messageSender = messageSender;
        if (messageSender != null) {
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.context = this.context;
            messageInfo.appKey = getInstance().getAppkey();
            messageInfo.accsServiceId = this.accsServiceId;
            this.messageSender.init(messageInfo);
            StartUpRequestTask.execute();
            PullTask.getInstance().start();
        }
        return this;
    }

    public TLogInitializer setPackageName(String str) {
        TLogConfig.packageName = str;
        return this;
    }

    public TLogInitializer setProcessName(String str) {
        TLogConfig.processName = str;
        return this;
    }

    public TLogInitializer setPthreadStackSize(int i) {
        if (i <= 2048) {
            TLogConfig.pthreadStackSize = i * 1024;
        }
        return this;
    }

    public TLogInitializer setRealTimeMessageSender(MessageSender messageSender) {
        RealTimeLogMessageManager.setMessageSender(messageSender);
        return this;
    }

    public TLogInitializer setRealTimeUploader(ITLogRealTimeUploader iTLogRealTimeUploader) {
        if (this.realTimeUploader == null) {
            this.realTimeUploader = iTLogRealTimeUploader;
        }
        return this;
    }

    public TLogInitializer setSecurityKey(String str) {
        TLogConfig.mRandomSecret = str;
        return this;
    }

    public TLogInitializer setSliceSize(long j) {
        TLogConfig.sliceSize = j;
        return this;
    }

    public TLogInitializer setSliceTotalSize(long j) {
        TLogConfig.sliceTotalSize = j;
        return this;
    }

    public TLogInitializer setTLogStatistics(ITLogStatistics iTLogStatistics) {
        this.iTLogStatistics = iTLogStatistics;
        return this;
    }

    public TLogInitializer setTLogUserDefineUploader(String str, TLogFileUploader tLogFileUploader) {
        try {
            this.fileUploaderMap.put(str, tLogFileUploader);
        } catch (Exception unused) {
        }
        return this;
    }

    public TLogInitializer setTTid(String str) {
        TLogConfig.ttid = str;
        return this;
    }

    public TLogInitializer setTaoBaoMessageSender(MessageSender messageSender) {
        this.messageSender = messageSender;
        if (messageSender != null) {
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.context = this.context;
            messageInfo.appKey = getInstance().getAppkey();
            messageInfo.accsServiceId = this.accsServiceId;
            this.messageSender.init(messageInfo);
        }
        return this;
    }

    public TLogInitializer setUserNick(String str) {
        TLogConfig.userNick = str;
        return this;
    }

    public TLogInitializer setUtdid(String str) {
        TLogConfig.utdid = str;
        return this;
    }

    public TLogInitializer setZstdLevel(int i) {
        TLogConfig.zstdLevel = i;
        return this;
    }

    public TLogInitializer setZstdLibPath(String str) {
        TLogConfig.zstdLibPath = str;
        return this;
    }

    public TLogInitializer settLogMonitor(TLogMonitor tLogMonitor) {
        this.tLogMonitor = tLogMonitor;
        return this;
    }

    public TLogInitializer startUpAndPull() {
        try {
            if (this.context == null) {
                return this;
            }
            if (this.messageSender != null) {
                StartUpRequestTask.execute();
                PullTask.getInstance().start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        TLogThreadPool.getInstance().execute(new b(this, 4));
        return this;
    }

    public void startUpSampling(Integer num) {
        StartUpRequestTask.updateSample(num);
    }

    public void updateLogLevel(String str) {
        try {
            TLogConfig.logLevel = TLogUtils.convertLogLevel(str);
            TLogController.getInstance().setLogLevel(TLogConfig.logLevel);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public TLogInitializer useDataStoreLog(boolean z) {
        TLogConfig.storeLogOnInternal = z;
        return this;
    }

    private TLogInitializer() {
        this.mInitState = 0;
        this.ossBucketName = "motu-debug-log";
        this.messageHostName = "adash.emas-ha.cn";
        this.accsServiceId = "ha-remote-debug";
        this.realtimeAccsServiceId = "real_time_log";
        this.accsTag = null;
        this.fileUploaderMap = new ConcurrentHashMap();
        this.logUploader = null;
        this.messageSender = null;
        this.tLogMonitor = null;
    }
}
