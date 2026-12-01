package com.taobao.orange;

import a4.c;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;
import com.ta.utdid2.device.UTDevice;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.message.sync.statis.ReachClientUtils;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.orange.accssupport.OrangeAccsService;
import com.taobao.orange.aidl.OrangeConfigListenerStub;
import com.taobao.orange.aidl.ParcelableConfigListener;
import com.taobao.orange.cache.ConfigCache;
import com.taobao.orange.cache.IndexCache;
import com.taobao.orange.candidate.MultiAnalyze;
import com.taobao.orange.inner.OInitListener;
import com.taobao.orange.model.CandidateDO;
import com.taobao.orange.model.ConfigAckDO;
import com.taobao.orange.model.ConfigDO;
import com.taobao.orange.model.CustomConfigDO;
import com.taobao.orange.model.IndexAckDO;
import com.taobao.orange.model.IndexDO;
import com.taobao.orange.model.NameSpaceDO;
import com.taobao.orange.receiver.OrangeReceiver;
import com.taobao.orange.sync.BaseAuthRequest;
import com.taobao.orange.sync.BaseCdnRequest;
import com.taobao.orange.sync.BaseRequest;
import com.taobao.orange.sync.IndexUpdateHandler;
import com.taobao.orange.sync.NetworkInterceptor;
import com.taobao.orange.util.FileUtil;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeMonitor;
import com.taobao.orange.util.OrangeMonitorData;
import com.taobao.orange.util.OrangeUtils;
import com.taobao.orange.util.ReportAckUtils;
import com.taobao.orange.util.SPUtil;
import com.taobao.orange.util.StringUtil;
import com.taobao.process.interaction.utils.MonitorContants;
import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import i.a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ConfigCenter {
    static final int BASE_ACKDELAY_INTERVAL = 10;
    public static final int DEFAULT_BIND_TIMEOUT = 3;
    private static final long FAIL_LOAD_INDEX_UPD_INTERVAL = 180000;
    private static final long FAIL_LOAD_INDEX_UPD_NUM = 10;
    private static final long MAX_LISTENER_NUM = 10;
    private static final String NULL_VALUE = "null";
    static final String TAG = "ConfigCenter";
    private static volatile long failLastIndexUpdTime;
    static ConfigCenter mInstance = new ConfigCenter();
    public AtomicBoolean mIsOrangeInit = new AtomicBoolean(false);
    final Map<String, Long> mLoadingConfigMap = new ConcurrentHashMap();
    final Set<String> mFailRequestsSet = new HashSet();
    final Map<String, Set<ParcelableConfigListener>> mListeners = new HashMap();
    final Set<ParcelableConfigListener> mGlobalListeners = Collections.synchronizedSet(new HashSet());
    final ConcurrentLinkedQueue<NameSpaceDO> mConfigWaitingNetworkQueue = new ConcurrentLinkedQueue<>();
    volatile OInitListener mInitListener = null;
    public AtomicBoolean isAfterIdle = new AtomicBoolean(false);
    public AtomicBoolean isAfterForeground = new AtomicBoolean(false);
    volatile boolean mIsFirstInstall = false;
    private AtomicInteger mRequestCount = new AtomicInteger(0);
    private Map<String, Long> mDowngradeConfigMap = new ConcurrentHashMap();
    private boolean channelIndexUpdate = false;
    public AtomicBoolean isWaitingIdle = new AtomicBoolean(false);
    Set<String> failCandidateSet = new HashSet();
    IndexCache mIndexCache = new IndexCache();
    ConfigCache mConfigCache = new ConfigCache();

    /* JADX INFO: renamed from: com.taobao.orange.ConfigCenter$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ OConfig val$config;
        final /* synthetic */ Context val$context;

        public AnonymousClass1(Context context, OConfig oConfig) {
            this.val$context = context;
            this.val$config = oConfig;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConfigCenter.this) {
                try {
                    if (ConfigCenter.this.mIsOrangeInit.get()) {
                        OLog.w(ConfigCenter.TAG, "already init", new Object[0]);
                    } else {
                        GlobalOrange.deviceId = UTDevice.getUtdid(this.val$context);
                        if (OLog.isPrintLog(2)) {
                            SimplePropertyPreFilter simplePropertyPreFilter = new SimplePropertyPreFilter(OConfig.class, new String[0]);
                            simplePropertyPreFilter.getExcludes().add("appSecret");
                            OLog.i(ConfigCenter.TAG, "init start", "sdkVersion", "1.6.29.4-ae", "utdid", GlobalOrange.deviceId, "config", JSON.toJSONString(this.val$config, simplePropertyPreFilter, new SerializerFeature[]{SerializerFeature.PrettyFormat, SerializerFeature.WriteMapNullValue, SerializerFeature.SortField}));
                        }
                        GlobalOrange.context = this.val$context.getApplicationContext();
                        OConfig oConfig = this.val$config;
                        GlobalOrange.appKey = oConfig.appKey;
                        GlobalOrange.appVersion = oConfig.appVersion;
                        GlobalOrange.userId = oConfig.userId;
                        GlobalOrange.appSecret = oConfig.appSecret;
                        GlobalOrange.authCode = oConfig.authCode;
                        GlobalOrange.reportUpdateAck = oConfig.reportAck;
                        OConfig oConfig2 = this.val$config;
                        GlobalOrange.statUsedConfig = oConfig2.statUsedConfig;
                        GlobalOrange.indexUpdMode = OConstant.UPDMODE.valueOf(oConfig2.indexUpdateMode);
                        GlobalOrange.env = OConstant.ENV.valueOf(this.val$config.env);
                        GlobalOrange.randomDelayAckInterval = ConfigCenter.this.updateRandomDelayAckInterval(10L);
                        GlobalOrange.probeHosts.addAll(Arrays.asList(this.val$config.probeHosts));
                        OConfig oConfig3 = this.val$config;
                        GlobalOrange.dcHost = oConfig3.dcHost;
                        String[] strArr = oConfig3.dcVips;
                        if (strArr != null) {
                            GlobalOrange.dcVips.addAll(Arrays.asList(strArr));
                        }
                        OConfig oConfig4 = this.val$config;
                        GlobalOrange.ackHost = oConfig4.ackHost;
                        String[] strArr2 = oConfig4.ackVips;
                        if (strArr2 != null) {
                            GlobalOrange.ackVips.addAll(Arrays.asList(strArr2));
                        }
                        if (this.val$config.enableDiffIndex) {
                            GlobalOrange.indexDiff = 2;
                        }
                        ConfigCenter.this.channelIndexUpdate = this.val$config.channelIndexUpdate;
                        ConfigCenter.this.mListeners.put(OConstant.ORANGE, new HashSet<ParcelableConfigListener>() { // from class: com.taobao.orange.ConfigCenter.1.1
                            {
                                add(new ParcelableConfigListener.Stub() { // from class: com.taobao.orange.ConfigCenter.1.1.1
                                    @Override // com.taobao.orange.aidl.ParcelableConfigListener
                                    public void onConfigUpdate(String str, Map map) throws RemoteException {
                                        ConfigCenter.this.updateSystemConfig(map);
                                    }
                                });
                            }
                        });
                        MultiAnalyze.initBuildInCandidates();
                        ConfigCenter.this.loadCaches();
                        ConfigCenter.this.mIsFirstInstall = !new File(FileUtil.getOrangeConfigDir(), IndexCache.INDEX_STORE_NAME).exists();
                        OrangeMonitor.init();
                        try {
                            CopyOnWriteArrayList copyOnWriteArrayList = c.a;
                            c.a(new NetworkInterceptor());
                            OLog.i(ConfigCenter.TAG, "init", "add orange interceptor success to networksdk");
                        } catch (ClassNotFoundException e) {
                            OLog.w(ConfigCenter.TAG, "init", e, "add orange interceptor fail as not found networksdk");
                        }
                        ConfigCenter.this.mIsOrangeInit.set(true);
                        ConfigCenter.this.forceCheckUpdate();
                        OrangeAccsService.complete();
                        if (ConfigCenter.this.mInitListener != null) {
                            ConfigCenter.this.mInitListener.complete();
                        }
                        if (this.val$config.time >= 0) {
                            OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ConfigCenter.this.delayLoadConfigForeground();
                                    ConfigCenter.this.delayLoadConfig();
                                }
                            }, this.val$config.time);
                        }
                        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.1.3
                            @Override // java.lang.Runnable
                            public void run() {
                                OrangeMonitorData orangeMonitorData = new OrangeMonitorData();
                                orangeMonitorData.performance.bootType = ConfigCenter.this.mIsFirstInstall;
                                orangeMonitorData.performance.downgradeType = GlobalOrange.downgrade;
                                OrangeMonitorData.PerformanceStat performanceStat = orangeMonitorData.performance;
                                performanceStat.monitorType = 2;
                                performanceStat.requestCount = ConfigCenter.this.mRequestCount.get();
                                orangeMonitorData.performance.persistCount = FileUtil.persistCount.get();
                                orangeMonitorData.performance.restoreCount = FileUtil.restoreCount.get();
                                orangeMonitorData.performance.persistTime = FileUtil.persistTime.get();
                                orangeMonitorData.performance.restoreTime = FileUtil.restoreTime.get();
                                orangeMonitorData.performance.ioTime = FileUtil.ioTime.get();
                                OrangeMonitor.commitBootPerformanceInfo(orangeMonitorData);
                                OrangeMonitor.mPerformanceInfoRecordDone = true;
                            }
                        }, 90000L);
                        OLog.i(ConfigCenter.TAG, "init completed", new Object[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private ConfigCenter() {
    }

    private void addFail(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.mFailRequestsSet) {
            try {
                if (this.mFailRequestsSet.add(str) && OLog.isPrintLog(2)) {
                    OLog.i(TAG, "addFail", OfficialTabModelKey.NAMESPACE, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean checkLoading(String str, boolean z) {
        if (this.mLoadingConfigMap.get(str) != null) {
            OLog.d(TAG, "config", str, "is loading");
            return true;
        }
        if (z) {
            this.mLoadingConfigMap.put(str, Long.valueOf(System.currentTimeMillis()));
        }
        return false;
    }

    private <T> T getConfigObj(final String str) {
        if (TextUtils.isEmpty(str)) {
            OLog.e(TAG, "getConfigObj error, namespace is empty", new Object[0]);
            return null;
        }
        if (OConstant.ORANGE.equals(str) || IndexCache.INDEX_STORE_NAME.equals(str)) {
            OLog.e(TAG, "getConfigObj error, namespace is occupied by sdk", new Object[0]);
            return null;
        }
        T t = (T) this.mConfigCache.getConfigObj(str);
        if (t == null) {
            if (OLog.isPrintLog(0)) {
                OLog.v(TAG, "getConfigObj", OfficialTabModelKey.NAMESPACE, str, "...null");
            }
            final NameSpaceDO nameSpace = this.mIndexCache.getNameSpace(str);
            if (nameSpace == null || !this.mIsOrangeInit.get()) {
                if (GlobalOrange.channelMemoryOptimize && nameSpace == null && this.mIsOrangeInit.get()) {
                    OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.ConfigCenter.3
                        @Override // java.lang.Runnable
                        public void run() {
                            ConfigCenter.this.mIndexCache.reloadAllNameSpaces();
                            NameSpaceDO nameSpace2 = ConfigCenter.this.mIndexCache.getNameSpace(str);
                            if (nameSpace2 != null && ConfigCenter.this.mIsOrangeInit.get()) {
                                ConfigCenter.this.loadConfig(nameSpace2);
                            }
                            ConfigCenter.this.mIndexCache.clearNotUsedNameSpaces();
                        }
                    });
                    return t;
                }
                addFail(str);
            } else if (!checkLoading(str, false)) {
                OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (OLog.isPrintLog(0)) {
                            OLog.d(ConfigCenter.TAG, "getConfigObj force to load", OfficialTabModelKey.NAMESPACE, nameSpace.name);
                        }
                        ConfigCenter.this.loadConfigLazy(nameSpace);
                    }
                });
                return t;
            }
        }
        return t;
    }

    public static ConfigCenter getInstance() {
        return mInstance;
    }

    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v3 */
    private boolean loadIndex(final IndexUpdateHandler.IndexUpdateInfo indexUpdateInfo) {
        String str;
        char c;
        ?? r20;
        if (indexUpdateInfo == null || !indexUpdateInfo.checkValid()) {
            OLog.e(TAG, "updateIndex param is null", new Object[0]);
            return false;
        }
        if (!TextUtils.isEmpty(this.mIndexCache.getIndex().md5) && this.mIndexCache.getIndex().md5.equals(indexUpdateInfo.md5)) {
            OLog.w(TAG, "loadIndex fail", "cdnMd5 is match");
            return false;
        }
        if (GlobalOrange.indexContinueFailsNum.get() >= 10) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (failLastIndexUpdTime == 0) {
                failLastIndexUpdTime = jCurrentTimeMillis;
                if (OLog.isPrintLog(3)) {
                    OLog.w(TAG, "updateIndex continuous fail numbers exceed 10", new Object[0]);
                }
                return false;
            }
            if (jCurrentTimeMillis - failLastIndexUpdTime <= FAIL_LOAD_INDEX_UPD_INTERVAL) {
                return false;
            }
            GlobalOrange.indexContinueFailsNum.set(0);
            failLastIndexUpdTime = 0L;
            if (OLog.isPrintLog(3)) {
                OLog.w(TAG, "updateIndex continuous fail already wait 100s", new Object[0]);
            }
        }
        GlobalOrange.indexContinueFailsNum.incrementAndGet();
        if (OLog.isPrintLog(2)) {
            OLog.i(TAG, "loadIndex start", "cdn", indexUpdateInfo.cdn, "resource", indexUpdateInfo.resourceId, "md5", indexUpdateInfo.md5);
        }
        try {
            BaseRequest baseRequest = new BaseCdnRequest<IndexDO>(GlobalOrange.schema + "://" + indexUpdateInfo.cdn + File.separator + indexUpdateInfo.resourceId, indexUpdateInfo.md5) { // from class: com.taobao.orange.ConfigCenter.9
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.taobao.orange.sync.BaseCdnRequest
                public IndexDO parseResContent(String str2) {
                    return (IndexDO) JSON.parseObject(str2, IndexDO.class);
                }
            };
            IndexDO indexDOSyncRequest = (IndexDO) baseRequest.syncRequest();
            if (!OrangeMonitor.mPerformanceInfoRecordDone) {
                this.mRequestCount.incrementAndGet();
            }
            if (GlobalOrange.fallbackAvoid) {
                str = OConstant.MONITOR_PRIVATE_MODULE;
                c = 3;
                OrangeMonitor.commitCount(str, OConstant.POINT_FALLBACK_AVOID, indexUpdateInfo.resourceId, 1.0d);
            } else if (indexDOSyncRequest == null || !indexDOSyncRequest.checkValid()) {
                if (OLog.isPrintLog(0)) {
                    c = 3;
                    OLog.v(TAG, "loadIndex cdnReq fail downgrade to authReq", "code", baseRequest.getCode(), ReachClientUtils.KEY_TYPE_MSG, baseRequest.getMessage());
                } else {
                    c = 3;
                }
                String str2 = indexUpdateInfo.md5;
                String str3 = OConstant.REQTYPE_DOWNLOAD_RESOURCE;
                str = OConstant.MONITOR_PRIVATE_MODULE;
                BaseAuthRequest<IndexDO> baseAuthRequest = new BaseAuthRequest<IndexDO>(str2, false, str3) { // from class: com.taobao.orange.ConfigCenter.10
                    @Override // com.taobao.orange.sync.BaseAuthRequest
                    public Map<String, String> getReqParams() {
                        HashMap map = new HashMap();
                        map.put("resourceId", indexUpdateInfo.resourceId);
                        return map;
                    }

                    @Override // com.taobao.orange.sync.BaseAuthRequest
                    public String getReqPostBody() {
                        return null;
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.taobao.orange.sync.BaseAuthRequest
                    public IndexDO parseResContent(String str4) {
                        return (IndexDO) JSON.parseObject(str4, IndexDO.class);
                    }
                };
                baseRequest = baseAuthRequest;
                indexDOSyncRequest = baseAuthRequest.syncRequest();
            } else {
                str = OConstant.MONITOR_PRIVATE_MODULE;
                c = 3;
            }
            if (indexDOSyncRequest != null && indexDOSyncRequest.checkValid()) {
                GlobalOrange.indexContinueFailsNum.set(0);
                if (indexDOSyncRequest.id.equals(this.mIndexCache.getIndex().id) || indexDOSyncRequest.version.equals(this.mIndexCache.getIndex().version)) {
                    OLog.w(TAG, "loadIndex fail", "id or version is match");
                    return false;
                }
                indexDOSyncRequest.md5 = indexUpdateInfo.md5;
                List<String> listCache = this.mIndexCache.cache(indexDOSyncRequest);
                OrangeMonitor.commitSuccess(OConstant.MONITOR_MODULE, OConstant.POINT_INDEX_RATE, indexUpdateInfo.resourceId);
                OrangeMonitor.commitIndexUpdateMonitor(indexDOSyncRequest.appIndexVersion, indexDOSyncRequest.baseVersion, GlobalOrange.indexResponseHeader);
                if (OLog.isPrintLog(1)) {
                    r20 = 1;
                    OLog.d(TAG, "loadIndex success", "indexDO", OrangeUtils.formatIndexDO(indexDOSyncRequest));
                } else {
                    r20 = 1;
                }
                try {
                    ReportAckUtils.reportIndexAck(new IndexAckDO(indexDOSyncRequest.id, OrangeUtils.getCurFormatTime(), indexUpdateInfo.md5));
                } catch (Exception e) {
                    OLog.w(TAG, "loadIndex", e, new Object[0]);
                }
                if (listCache.size() > 0) {
                    if (OLog.isPrintLog(2)) {
                        Object[] objArr = new Object[2];
                        objArr[0] = "removeNamespaces";
                        objArr[r20] = listCache;
                        OLog.i(TAG, "loadIndex remove diff namespace", objArr);
                    }
                    for (String str4 : listCache) {
                        OrangeMonitor.commitCount(str, OConstant.POINT_CONFIG_REMOVE_COUNTS, str4, 1.0d);
                        this.mConfigCache.remove(str4);
                    }
                }
                return r20;
            }
            if (!"-200".equals(baseRequest.getCode())) {
                if (indexDOSyncRequest != null && !indexDOSyncRequest.checkValid()) {
                    baseRequest.setCode(-5);
                    baseRequest.setMessage("index is invaild");
                }
                OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_INDEX_RATE, indexUpdateInfo.resourceId, baseRequest.getCode(), baseRequest.getMessage());
            }
            String code = baseRequest.getCode();
            String message = baseRequest.getMessage();
            Object[] objArr2 = new Object[4];
            objArr2[0] = "code";
            objArr2[1] = code;
            objArr2[2] = ReachClientUtils.KEY_TYPE_MSG;
            objArr2[c] = message;
            OLog.e(TAG, "loadIndex fail", objArr2);
        } catch (Throwable th) {
            OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_INDEX_RATE, indexUpdateInfo.resourceId, "0", th.getMessage());
            OLog.e(TAG, "loadIndex fail", th, new Object[0]);
        }
        return false;
    }

    private void removeLoading(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mLoadingConfigMap.remove(str);
    }

    private void reportNullValue(String str, String str2, String str3) {
        ConfigDO configDO;
        try {
            if (!TextUtils.equals(NULL_VALUE, str3) || (configDO = this.mConfigCache.getConfigMap().get(str)) == null) {
                return;
            }
            OrangeMonitor.commitConfigMonitor(OConstant.POINT_CONFIG_USE_DETAIL, str, configDO.version, configDO.getChangeVersion(), str2);
        } catch (Throwable th) {
            OLog.e(TAG, a.a(th, new StringBuilder("reportNullValue ")), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreConfigs(Set<NameSpaceDO> set) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        OLog.i(TAG, "restoreConfigs", "start restore configs", Integer.valueOf(set.size()));
        Set<NameSpaceDO> setLoadByUseNamespacesFilter = this.channelIndexUpdate ? this.mConfigCache.loadByUseNamespacesFilter(set) : this.mConfigCache.load(set);
        OLog.i(TAG, "restoreConfigs", "finish restore configs", Integer.valueOf(set.size()), "cost(ms)", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        if (setLoadByUseNamespacesFilter == null || setLoadByUseNamespacesFilter.isEmpty()) {
            return;
        }
        OLog.i(TAG, "restoreConfigs", "start load notMatchNamespaces", Integer.valueOf(setLoadByUseNamespacesFilter.size()));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        for (NameSpaceDO nameSpaceDO : setLoadByUseNamespacesFilter) {
            OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_CONFIG_NOTMATCH_COUNTS, nameSpaceDO.name, 1.0d);
            loadConfig(nameSpaceDO);
            setLoadByUseNamespacesFilter = setLoadByUseNamespacesFilter;
        }
        OLog.i(TAG, "restoreConfigs", "finish load notMatchNamespaces", Integer.valueOf(setLoadByUseNamespacesFilter.size()), "cost(ms)", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLocalEnvironment(boolean z) {
        if (!this.isAfterIdle.get() && !this.isWaitingIdle.get()) {
            this.isWaitingIdle.set(true);
            return;
        }
        if (z || this.isWaitingIdle.get()) {
            String str = (String) SPUtil.getFromSharePreference(GlobalOrange.context, "appVersion", "");
            String str2 = (String) SPUtil.getFromSharePreference(GlobalOrange.context, OConstant.SYSKEY_OS_VERSION, "");
            if (!TextUtils.equals(str, GlobalOrange.appVersion)) {
                SPUtil.saveToSharePreference(GlobalOrange.context, "appVersion", GlobalOrange.appVersion);
            }
            int i = Build.VERSION.SDK_INT;
            if (TextUtils.equals(str2, String.valueOf(i))) {
                return;
            }
            SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.SYSKEY_OS_VERSION, String.valueOf(i));
        }
    }

    public void addFails(String[] strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        synchronized (this.mFailRequestsSet) {
            try {
                if (this.mFailRequestsSet.addAll(arrayList) && OLog.isPrintLog(2)) {
                    OLog.i(TAG, "addFails", "namespaces", arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean addGlobalListener(OConfigListener oConfigListener) {
        if (oConfigListener != null) {
            return this.mGlobalListeners.add(new OrangeConfigListenerStub(oConfigListener));
        }
        return false;
    }

    public void delayLoadConfig() {
        OLog.d(TAG, "delayLoadConfig", new Object[0]);
        if (!this.mIsOrangeInit.get()) {
            this.isAfterIdle.compareAndSet(false, true);
            OLog.w(TAG, "delayLoadConfig fail as not finish orange init", new Object[0]);
            return;
        }
        if (this.isAfterIdle.compareAndSet(false, true)) {
            OrangeMonitorData orangeMonitorData = new OrangeMonitorData();
            orangeMonitorData.performance.bootType = this.mIsFirstInstall;
            orangeMonitorData.performance.downgradeType = GlobalOrange.downgrade;
            OrangeMonitorData.PerformanceStat performanceStat = orangeMonitorData.performance;
            performanceStat.monitorType = 0;
            performanceStat.requestCount = this.mRequestCount.get();
            orangeMonitorData.performance.persistCount = FileUtil.persistCount.get();
            orangeMonitorData.performance.restoreCount = FileUtil.restoreCount.get();
            orangeMonitorData.performance.persistTime = FileUtil.persistTime.get();
            orangeMonitorData.performance.restoreTime = FileUtil.restoreTime.get();
            orangeMonitorData.performance.ioTime = FileUtil.ioTime.get();
            if (getConfigWaitingNetworkQueue() != null) {
                OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.13
                    @Override // java.lang.Runnable
                    public void run() {
                        HashSet<NameSpaceDO> hashSet = new HashSet();
                        while (!ConfigCenter.this.getConfigWaitingNetworkQueue().isEmpty()) {
                            NameSpaceDO nameSpaceDOPoll = ConfigCenter.this.getConfigWaitingNetworkQueue().poll();
                            if (nameSpaceDOPoll != null) {
                                hashSet.add(nameSpaceDOPoll);
                            }
                        }
                        for (NameSpaceDO nameSpaceDO : hashSet) {
                            if (nameSpaceDO != null) {
                                if (OLog.isPrintLog(0)) {
                                    OLog.d(ConfigCenter.TAG, "idle load config", OfficialTabModelKey.NAMESPACE, nameSpaceDO.name);
                                }
                                ConfigCenter.this.loadConfig(nameSpaceDO);
                            }
                        }
                    }
                });
            }
            Iterator<String> it = getConfigCache().getConfigMap().keySet().iterator();
            while (it.hasNext()) {
                final ConfigDO configDO = getConfigCache().getConfigMap().get(it.next());
                if (configDO != null && !configDO.persisted) {
                    OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.ConfigCenter.14
                        @Override // java.lang.Runnable
                        public void run() {
                            if (OLog.isPrintLog(0)) {
                                OLog.d(ConfigCenter.TAG, "idle persist config", OfficialTabModelKey.NAMESPACE, configDO.name);
                            }
                            ConfigDO configDO2 = configDO;
                            configDO2.persisted = true;
                            FileUtil.persistObject(configDO2, configDO2.name);
                        }
                    });
                }
            }
            if (!GlobalOrange.loadConfigOptimize) {
                updateLocalEnvironment(false);
            }
            OrangeMonitor.commitBootPerformanceInfo(orangeMonitorData);
        }
    }

    public void delayLoadConfigForeground() {
        if (GlobalOrange.loadConfigOptimize) {
            OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.12
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (ConfigCenter.this) {
                        try {
                            if (!ConfigCenter.this.mIsOrangeInit.get()) {
                                ConfigCenter.this.isAfterForeground.compareAndSet(false, true);
                                OLog.w(ConfigCenter.TAG, "delayLoadConfigForeground skip as not finish orange init", new Object[0]);
                                return;
                            }
                            if (ConfigCenter.this.isAfterForeground.compareAndSet(false, true)) {
                                Set<NameSpaceDO> notHighInitNameSpaces = ConfigCenter.this.mIndexCache.getNotHighInitNameSpaces();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                ConfigCenter.this.restoreConfigs(notHighInitNameSpaces);
                                OLog.e(ConfigCenter.TAG, "delayLoadConfigForeground", "size", Integer.valueOf(notHighInitNameSpaces.size()), "time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                MultiAnalyze.initBuildInCandidates();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }
    }

    public void forceCheckUpdate() {
        if (!this.mIsOrangeInit.get()) {
            OLog.w(TAG, "forceCheckUpdate fail as not finish orange init", new Object[0]);
        } else if (GlobalOrange.indexUpdMode == OConstant.UPDMODE.O_XMD) {
            OLog.w(TAG, "forceCheckUpdate fail as not allow in O_XMD mode", new Object[0]);
        } else {
            OLog.i(TAG, "forceCheckUpdate start", new Object[0]);
            IndexUpdateHandler.checkIndexUpdate(this.mIndexCache.getAppIndexVersion(), this.mIndexCache.getVersionIndexVersion());
        }
    }

    public JSONObject getAllConfigs() {
        try {
            return new JSONObject(JSON.toJSONString(OrangeUtils.sortMapByKey(this.mConfigCache.getConfigMap(), true)));
        } catch (Exception e) {
            OLog.e(TAG, "getAllConfigs", e, new Object[0]);
            return null;
        }
    }

    public String getConfig(String str, String str2, String str3) {
        String str4;
        Map<String, String> configs = getConfigs(str);
        if (configs == null || (str4 = configs.get(str2)) == null) {
            reportNullValue(str, str2, str3);
            return str3;
        }
        reportNullValue(str, str2, str4);
        return str4;
    }

    public ConfigCache getConfigCache() {
        return this.mConfigCache;
    }

    public ConcurrentLinkedQueue<NameSpaceDO> getConfigWaitingNetworkQueue() {
        return this.mConfigWaitingNetworkQueue;
    }

    public Map<String, String> getConfigs(String str) {
        try {
            return (Map) getConfigObj(str);
        } catch (Throwable th) {
            OLog.w(TAG, "getConfigs error", th, OfficialTabModelKey.NAMESPACE, str);
            return null;
        }
    }

    public String getCustomConfig(String str, String str2) {
        try {
            String str3 = (String) getConfigObj(str);
            return str3 == null ? str2 : str3;
        } catch (Throwable th) {
            OLog.w(TAG, "getCustomConfig error", th, OfficialTabModelKey.NAMESPACE, str);
            return str2;
        }
    }

    public JSONObject getIndex() {
        try {
            IndexDO indexDO = new IndexDO(this.mIndexCache.getIndex());
            Collections.sort(indexDO.mergedNamespaces, new Comparator<NameSpaceDO>() { // from class: com.taobao.orange.ConfigCenter.15
                @Override // java.util.Comparator
                public int compare(NameSpaceDO nameSpaceDO, NameSpaceDO nameSpaceDO2) {
                    return nameSpaceDO.name.compareTo(nameSpaceDO2.name);
                }
            });
            return new JSONObject(JSON.toJSONString(indexDO));
        } catch (Exception e) {
            OLog.e(TAG, "getIndex", e, new Object[0]);
            return null;
        }
    }

    public JSONObject getIndexAndConfigs() {
        try {
            HashMap map = new HashMap();
            map.put(PowerMsg4WW.KEY_INDEX, getIndex());
            map.put("config", getAllConfigs());
            return new JSONObject(map);
        } catch (Exception e) {
            OLog.e(TAG, "getIndexAndConfigs", e, new Object[0]);
            return null;
        }
    }

    public void init(Context context, OConfig oConfig) {
        if (context == null || TextUtils.isEmpty(oConfig.appKey) || TextUtils.isEmpty(oConfig.appVersion)) {
            OLog.e(TAG, "init start", "input param error");
        } else {
            OThreadFactory.execute(new AnonymousClass1(context, oConfig));
        }
    }

    public void loadCaches() {
        Set<NameSpaceDO> allNameSpaces;
        try {
            OLog.i(TAG, "loadCaches", "start index");
            this.mIndexCache.load();
            if (!GlobalOrange.loadConfigOptimize || this.isAfterForeground.get()) {
                allNameSpaces = this.mIndexCache.getAllNameSpaces();
                OLog.e(TAG, "loadCaches, getAllNameSpaces", new Object[0]);
            } else {
                allNameSpaces = this.mIndexCache.getHighInitNameSpaces();
                OLog.e(TAG, "loadCaches, getHighInitNameSpaces", new Object[0]);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            restoreConfigs(allNameSpaces);
            if (GlobalOrange.channelMemoryOptimize) {
                this.mIndexCache.clearNotUsedNameSpaces();
            }
            OLog.e(TAG, "loadCaches", "size", Integer.valueOf(allNameSpaces.size()), "time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            GlobalOrange.context.registerReceiver(new OrangeReceiver(), intentFilter);
        } catch (Throwable th) {
            OLog.e(TAG, "loadCaches", th, new Object[0]);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            th.printStackTrace(new PrintStream(byteArrayOutputStream));
            OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_EXCEPTION, "0", OConstant.CODE_POINT_EXP_LOAD_CACHE, byteArrayOutputStream.toString());
        }
    }

    public void loadConfig(NameSpaceDO nameSpaceDO) {
        loadConfig(nameSpaceDO, false);
    }

    public void loadConfigLazy(NameSpaceDO nameSpaceDO) {
        if (nameSpaceDO == null) {
            OLog.e(TAG, "loadConfigLazy fail", "nameSpaceDO is null");
            return;
        }
        if (OConstant.ORANGE.equals(nameSpaceDO.name)) {
            loadConfig(nameSpaceDO);
            return;
        }
        if (GlobalOrange.downgrade > 0) {
            OLog.w(TAG, "loadConfigLazy downgrade, back to old strategy", nameSpaceDO.name, nameSpaceDO.loadLevel, Integer.valueOf(GlobalOrange.downgrade));
            loadConfig(nameSpaceDO);
            if (OrangeMonitor.mAppMonitorValid && this.mDowngradeConfigMap.get(nameSpaceDO.name) == null) {
                this.mDowngradeConfigMap.put(nameSpaceDO.name, Long.valueOf(System.currentTimeMillis()));
                OrangeMonitor.commitCount(OConstant.MONITOR_MODULE, OConstant.POINT_DOWNGRADE, nameSpaceDO.name, 1.0d);
                return;
            }
            return;
        }
        OLog.d(TAG, "loadConfigLazy", nameSpaceDO.name, nameSpaceDO.loadLevel, nameSpaceDO.highLazy);
        if (nameSpaceDO.highLazy.intValue() == 0 || !this.mIsFirstInstall) {
            loadConfig(nameSpaceDO);
        } else if (this.isAfterIdle.get()) {
            loadConfig(nameSpaceDO);
        } else {
            getConfigWaitingNetworkQueue().offer(nameSpaceDO);
            OLog.d(TAG, "offer a namespace", nameSpaceDO.name, "to network queue");
        }
    }

    public void notifyListeners(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("fromCache", String.valueOf(z));
        map.put("configVersion", str2);
        if (!z && !this.mGlobalListeners.isEmpty()) {
            Iterator<ParcelableConfigListener> it = this.mGlobalListeners.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onConfigUpdate(str, map);
                } catch (Throwable th) {
                    OLog.w(TAG, "notifyGlobalListeners", th, new Object[0]);
                }
            }
        }
        HashSet hashSet = new HashSet();
        synchronized (this.mListeners) {
            try {
                Set<ParcelableConfigListener> set = this.mListeners.get(str);
                if (set != null && set.size() > 0) {
                    hashSet.addAll(set);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (hashSet.size() > 0) {
            if (OLog.isPrintLog(1)) {
                OLog.d(TAG, "notifyListeners ", OfficialTabModelKey.NAMESPACE, str, UTDataCollectorNodeColumn.ARGS, map, "listenerSet.size", Integer.valueOf(hashSet.size()));
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                try {
                    ((ParcelableConfigListener) it2.next()).onConfigUpdate(str, map);
                } catch (Throwable th3) {
                    OLog.w(TAG, "notifyListeners", th3, new Object[0]);
                }
            }
        }
    }

    public void registerListener(final String str, ParcelableConfigListener parcelableConfigListener, boolean z) {
        if (TextUtils.isEmpty(str) || parcelableConfigListener == null) {
            return;
        }
        synchronized (this.mListeners) {
            try {
                Set<ParcelableConfigListener> setNewSetFromMap = this.mListeners.get(str);
                if (setNewSetFromMap == null) {
                    setNewSetFromMap = Collections.newSetFromMap(new LinkedHashMap<ParcelableConfigListener, Boolean>() { // from class: com.taobao.orange.ConfigCenter.6
                        @Override // java.util.LinkedHashMap
                        public boolean removeEldestEntry(Map.Entry<ParcelableConfigListener, Boolean> entry) {
                            return ((long) size()) > 10;
                        }
                    });
                    this.mListeners.put(str, setNewSetFromMap);
                }
                if (setNewSetFromMap.contains(parcelableConfigListener)) {
                    return;
                }
                if (z) {
                    setNewSetFromMap.add(parcelableConfigListener);
                    if (OLog.isPrintLog(1)) {
                        OLog.d(TAG, "registerListener append", OfficialTabModelKey.NAMESPACE, str, "size", Integer.valueOf(setNewSetFromMap.size()));
                    }
                } else {
                    if (OLog.isPrintLog(1)) {
                        OLog.d(TAG, "registerListener cover", OfficialTabModelKey.NAMESPACE, str);
                    }
                    setNewSetFromMap.clear();
                    setNewSetFromMap.add(parcelableConfigListener);
                }
                ConfigDO configDO = this.mConfigCache.getConfigMap().get(str);
                if (configDO != null) {
                    String curVersion = configDO.getCurVersion();
                    if (OLog.isPrintLog(0)) {
                        OLog.v(TAG, "registerListener onConfigUpdate", OfficialTabModelKey.NAMESPACE, str, "version", curVersion);
                    }
                    try {
                        HashMap map = new HashMap();
                        map.put("fromCache", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                        map.put("configVersion", curVersion);
                        parcelableConfigListener.onConfigUpdate(str, map);
                        return;
                    } catch (Throwable th) {
                        OLog.w(TAG, "registerListener", th, new Object[0]);
                        return;
                    }
                }
                final NameSpaceDO nameSpace = this.mIndexCache.getNameSpace(str);
                if (this.mIndexCache != null && nameSpace != null && this.mIsOrangeInit.get()) {
                    if (checkLoading(str, false)) {
                        return;
                    }
                    OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.7
                        @Override // java.lang.Runnable
                        public void run() {
                            ConfigCenter.this.loadConfigLazy(nameSpace);
                        }
                    });
                } else if (GlobalOrange.channelMemoryOptimize && nameSpace == null && this.mIsOrangeInit.get()) {
                    OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.ConfigCenter.8
                        @Override // java.lang.Runnable
                        public void run() {
                            ConfigCenter.this.mIndexCache.reloadAllNameSpaces();
                            NameSpaceDO nameSpace2 = ConfigCenter.this.mIndexCache.getNameSpace(str);
                            if (nameSpace2 != null && ConfigCenter.this.mIsOrangeInit.get()) {
                                ConfigCenter.this.loadConfig(nameSpace2);
                            }
                            ConfigCenter.this.mIndexCache.clearNotUsedNameSpaces();
                        }
                    });
                } else {
                    addFail(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void rematchNamespace(final Set<String> set, final boolean z) {
        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.11
            @Override // java.lang.Runnable
            public void run() {
                Map<String, Set<String>> map;
                synchronized (ConfigCenter.this) {
                    try {
                        Set set2 = set;
                        if (set2 != null && !set2.isEmpty() && (map = ConfigCenter.this.mIndexCache.candidateNamespace) != null && !map.isEmpty()) {
                            set.addAll(ConfigCenter.this.failCandidateSet);
                            ConfigCenter.this.failCandidateSet.clear();
                            if (OLog.isPrintLog(1)) {
                                OLog.d(ConfigCenter.TAG, "rematchNamespace", "<<<<<<<<<<<<<< START >>>>>>>>>>>>>>");
                            }
                            if (OLog.isPrintLog(1)) {
                                OLog.d(ConfigCenter.TAG, "rematchNamespace", "candidateKeys", set);
                            }
                            HashSet<String> hashSet = new HashSet();
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                Set<String> set3 = ConfigCenter.this.mIndexCache.candidateNamespace.get((String) it.next());
                                if (set3 != null) {
                                    hashSet.addAll(set3);
                                }
                            }
                            if (OLog.isPrintLog(1)) {
                                OLog.d(ConfigCenter.TAG, "rematchNamespace", "specialNamespaces", hashSet);
                            }
                            for (String str : hashSet) {
                                if (ConfigCenter.this.mConfigCache.getConfigMap().containsKey(str)) {
                                    ConfigCenter configCenter = ConfigCenter.this;
                                    configCenter.loadConfig(configCenter.mIndexCache.getNameSpace(str), z);
                                } else {
                                    OLog.w(ConfigCenter.TAG, "rematchNamespace break as not used DEFAULT", OfficialTabModelKey.NAMESPACE, str);
                                }
                            }
                            ConfigCenter.this.updateLocalEnvironment(true);
                            if (OLog.isPrintLog(1)) {
                                OLog.d(ConfigCenter.TAG, "rematchNamespace", "<<<<<<<<<<<<<< END >>>>>>>>>>>>>>");
                            }
                            return;
                        }
                        if (OLog.isPrintLog(3)) {
                            OLog.w(ConfigCenter.TAG, "rematchNamespace fail", new Object[0]);
                        }
                        ConfigCenter.this.failCandidateSet.addAll(set);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    public void removeFail(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.mFailRequestsSet) {
            try {
                if (this.mFailRequestsSet.remove(str) && OLog.isPrintLog(2)) {
                    OLog.i(TAG, "removeFail", OfficialTabModelKey.NAMESPACE, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean removeGlobalListener(OConfigListener oConfigListener) {
        if (oConfigListener != null) {
            return this.mGlobalListeners.remove(new OrangeConfigListenerStub(oConfigListener));
        }
        return false;
    }

    public synchronized void retryFailRequests() {
        try {
            HashSet hashSet = new HashSet();
            synchronized (this.mFailRequestsSet) {
                try {
                    Iterator<String> it = this.mFailRequestsSet.iterator();
                    while (it.hasNext()) {
                        NameSpaceDO nameSpace = this.mIndexCache.getNameSpace(it.next());
                        if (nameSpace != null) {
                            hashSet.add(nameSpace);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!hashSet.isEmpty()) {
                OLog.i(TAG, "retryFailRequests", "start load retryNamespaces", Integer.valueOf(hashSet.size()));
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    loadConfig((NameSpaceDO) it2.next());
                }
                OLog.i(TAG, "retryFailRequests", "finish load retryNamespaces", Integer.valueOf(hashSet.size()), "cost(ms)", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } else if (OLog.isPrintLog(1)) {
                OLog.d(TAG, "retryFailRequests no any", new Object[0]);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Deprecated
    public void setGlobalListener(OConfigListener oConfigListener) {
        this.mGlobalListeners.add(new OrangeConfigListenerStub(oConfigListener));
    }

    public void setInitListener(OInitListener oInitListener) {
        this.mInitListener = oInitListener;
    }

    public void unregisterListener(String str, ParcelableConfigListener parcelableConfigListener) {
        if (TextUtils.isEmpty(str) || parcelableConfigListener == null) {
            return;
        }
        synchronized (this.mListeners) {
            try {
                Set<ParcelableConfigListener> set = this.mListeners.get(str);
                if (set != null && set.size() > 0 && set.remove(parcelableConfigListener) && OLog.isPrintLog(1)) {
                    OLog.d(TAG, "unregisterListener", OfficialTabModelKey.NAMESPACE, str, "size", Integer.valueOf(set.size()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unregisterListeners(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.mListeners) {
            this.mListeners.remove(str);
        }
    }

    public synchronized void updateIndex(IndexUpdateHandler.IndexUpdateInfo indexUpdateInfo) {
        if (!loadIndex(indexUpdateInfo)) {
            if (OLog.isPrintLog(0)) {
                OLog.v(TAG, "updateIndex", "no need update or update fail index file");
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashSet hashSet = new HashSet((int) (((double) (this.mConfigCache.getConfigMap().size() + this.mFailRequestsSet.size())) * 1.4d));
        hashSet.addAll(this.mConfigCache.getConfigMap().keySet());
        synchronized (this.mFailRequestsSet) {
            hashSet.addAll(this.mFailRequestsSet);
        }
        Set<NameSpaceDO> updateNameSpacesByUsedList = this.channelIndexUpdate ? this.mIndexCache.getUpdateNameSpacesByUsedList(hashSet) : this.mIndexCache.getUpdateNameSpaces(hashSet);
        OLog.i(TAG, "updateIndex", "start load updateNameSpaces", Integer.valueOf(updateNameSpacesByUsedList.size()));
        Iterator<NameSpaceDO> it = updateNameSpacesByUsedList.iterator();
        while (it.hasNext()) {
            loadConfigLazy(it.next());
        }
        OLog.i(TAG, "updateIndex", "finish load updateNameSpaces", Integer.valueOf(updateNameSpacesByUsedList.size()), "cost(ms)", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public long updateRandomDelayAckInterval(long j) {
        if (j == 0) {
            return 0L;
        }
        return OrangeUtils.hash(GlobalOrange.deviceId) % (j * 1000);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02d8 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0362 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:123:0x036a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0380 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:130:0x039b A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:133:0x03b7 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:136:0x03d2 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:138:0x03da A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0401 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:144:0x042c A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0434 A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0152 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0174 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0196 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01b8 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x01de A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:75:0x020a A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0222 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:80:0x024a A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0270 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:85:0x027a A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:86:0x027e  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ba A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:99:0x02ca A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:3:0x003a, B:5:0x0048, B:10:0x0065, B:12:0x006b, B:14:0x0079, B:19:0x0088, B:21:0x0096, B:26:0x00a6, B:28:0x00b4, B:33:0x00c4, B:35:0x00d2, B:40:0x00e2, B:42:0x00f0, B:48:0x0102, B:50:0x0110, B:51:0x0146, B:53:0x0152, B:54:0x0168, B:56:0x0174, B:57:0x018a, B:59:0x0196, B:60:0x01ac, B:62:0x01b8, B:65:0x01c0, B:66:0x01d2, B:68:0x01de, B:72:0x01e8, B:73:0x01fc, B:75:0x020a, B:77:0x0222, B:78:0x023c, B:80:0x024a, B:81:0x0264, B:83:0x0270, B:85:0x027a, B:87:0x027f, B:88:0x0290, B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:95:0x02b4, B:97:0x02ba, B:99:0x02ca, B:100:0x02cd, B:101:0x02d2, B:103:0x02d8, B:104:0x02f2, B:107:0x0300, B:109:0x0306, B:111:0x030c, B:112:0x0324, B:114:0x0330, B:116:0x0336, B:118:0x033c, B:119:0x0354, B:121:0x0362, B:124:0x036b, B:125:0x0372, B:127:0x0380, B:128:0x038d, B:130:0x039b, B:131:0x03a9, B:133:0x03b7, B:134:0x03c4, B:136:0x03d2, B:138:0x03da, B:139:0x03f3, B:141:0x0401, B:142:0x041e, B:144:0x042c, B:146:0x0434), top: B:150:0x003a }] */
    public void updateSystemConfig(Map map) {
        String str;
        boolean z;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        long j;
        long j2;
        int i;
        List array;
        List array2;
        JSONArray array3;
        ArrayList arrayList;
        int i2;
        String string;
        int i3;
        long j3;
        boolean z2;
        int i4;
        ConfigDO configDO;
        try {
            Map map2 = (Map) this.mConfigCache.getConfigObj(OConstant.ORANGE);
            if (OLog.isPrintLog(2)) {
                OLog.i(TAG, "updateSystemConfig", UTDataCollectorNodeColumn.ARGS, map, "orangeConfigs", map2);
            }
            if (map2 == null || map2.isEmpty()) {
                return;
            }
            String str22 = (String) map2.get("processIsolated");
            if (!TextUtils.isEmpty(str22)) {
                boolean z3 = Boolean.parseBoolean(str22);
                str = OConstant.SYSKEY_BIND_TIMEOUT;
                boolean z4 = z3 != GlobalOrange.processIsolated;
                String str23 = (String) map2.get(OConstant.SYSKEY_PROCESS_QUERY);
                boolean z5 = (!TextUtils.isEmpty(str23) || Boolean.parseBoolean(str23) == GlobalOrange.processQuery) ? z4 : true;
                String str24 = (String) map2.get(OConstant.SYSKEY_PROCESS_QUERY_FORBID_TIME);
                boolean z6 = (!TextUtils.isEmpty(str24) || GlobalOrange.processQueryForbidTime.equals(str24)) ? z5 : true;
                String str25 = (String) map2.get(OConstant.SYSKEY_PROCESS_QUERY_STRATEGY);
                z = (!TextUtils.isEmpty(str25) || GlobalOrange.processQueryStrategy.equals(str25)) ? z6 : true;
                str2 = (String) map2.get(OConstant.SYSKEY_PROCESS_MEMORY_OPTIMIZE);
                if (((!TextUtils.isEmpty(str2) || Boolean.parseBoolean(str2) == GlobalOrange.channelMemoryOptimize) ? z : true) && (configDO = this.mConfigCache.getConfigMap().get(OConstant.ORANGE)) != null) {
                    ConfigDO configDO2 = new ConfigDO();
                    configDO2.appKey = configDO.appKey;
                    configDO2.appVersion = configDO.appVersion;
                    configDO2.id = configDO.id;
                    configDO2.name = configDO.name;
                    configDO2.resourceId = configDO.resourceId;
                    configDO2.type = configDO.type;
                    configDO2.loadLevel = configDO.loadLevel;
                    configDO2.version = configDO.version;
                    HashMap map3 = new HashMap();
                    configDO2.content = map3;
                    map3.putAll(configDO.content);
                    FileUtil.persistObjectLocked(configDO2, OConstant.PROCESS_ISOLATED_LOCAL_CONFIG);
                }
                str3 = (String) map2.get("indexDiff");
                if (!TextUtils.isEmpty(str3)) {
                    GlobalOrange.indexDiff = Integer.parseInt(str3);
                    OLog.i(TAG, "updateSystemConfig", "indexDiff", Integer.valueOf(GlobalOrange.indexDiff));
                }
                str4 = (String) map2.get(OConstant.SYSKEY_FALLBACK_AVOID);
                if (!TextUtils.isEmpty(str4)) {
                    GlobalOrange.fallbackAvoid = Boolean.parseBoolean(str4);
                    OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_FALLBACK_AVOID, Boolean.valueOf(GlobalOrange.fallbackAvoid));
                }
                str5 = (String) map2.get(OConstant.SYSKEY_INDEX_ENV_CHECK);
                if (!TextUtils.isEmpty(str5)) {
                    GlobalOrange.indexEnvCheck = Boolean.parseBoolean(str5);
                    OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_INDEX_ENV_CHECK, Boolean.valueOf(GlobalOrange.indexEnvCheck));
                }
                str6 = (String) map2.get(OConstant.SYSKEY_REQ_RETRY_NUM);
                if (!TextUtils.isEmpty(str6)) {
                    i4 = Integer.parseInt(str6);
                    if (i4 > 5) {
                        i4 = 5;
                    }
                    GlobalOrange.reqRetryNum = i4;
                    OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_REQ_RETRY_NUM, Integer.valueOf(GlobalOrange.reqRetryNum));
                }
                str7 = (String) map2.get(OConstant.SYSKEY_REPORT_UPDACK);
                if (!TextUtils.isEmpty(str7)) {
                    if (Integer.parseInt(str7) == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    GlobalOrange.reportUpdateAck = z2;
                    OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_REPORT_UPDACK, Boolean.valueOf(GlobalOrange.reportUpdateAck));
                }
                str8 = (String) map2.get(OConstant.SYSKEY_DELAYACK_INTERVAL);
                if (!TextUtils.isEmpty(str8)) {
                    j3 = Long.parseLong(str8);
                    OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_DELAYACK_INTERVAL, Long.valueOf(j3));
                    if (j3 > 0) {
                        GlobalOrange.randomDelayAckInterval = updateRandomDelayAckInterval(j3);
                        OLog.i(TAG, "updateSystemConfig", "randomDelayAckInterval", Long.valueOf(GlobalOrange.randomDelayAckInterval));
                    }
                }
                str9 = (String) map2.get(OConstant.SYSKEY_INDEXUPD_MODE);
                if (!TextUtils.isEmpty(str9)) {
                    GlobalOrange.indexUpdMode = OConstant.UPDMODE.valueOf(Integer.parseInt(str9));
                    OLog.i(TAG, "updateSystemConfig", "indexUpdMode", GlobalOrange.indexUpdMode);
                }
                str10 = (String) map2.get(OConstant.SYSKEY_DOWNGRADE);
                if (!TextUtils.isEmpty(str10)) {
                    if (Boolean.valueOf(str10).booleanValue()) {
                        i3 = 2;
                        GlobalOrange.downgrade = 2;
                    } else {
                        i3 = 2;
                    }
                    Integer numValueOf = Integer.valueOf(GlobalOrange.downgrade);
                    Object[] objArr = new Object[i3];
                    objArr[0] = OConstant.SYSKEY_DOWNGRADE;
                    objArr[1] = numValueOf;
                    OLog.i(TAG, "updateSystemConfig", objArr);
                }
                str11 = (String) map2.get(OConstant.SYSKEY_PROBE_HOSTS);
                if (!TextUtils.isEmpty(str11) && (array3 = JSON.parseArray(str11)) != null && array3.size() >= 0) {
                    arrayList = new ArrayList(array3.size());
                    for (i2 = 0; i2 < array3.size(); i2++) {
                        string = array3.getJSONObject(i2).getString("host");
                        if (!TextUtils.isEmpty(string)) {
                            arrayList.add(string);
                        }
                    }
                    if (arrayList.size() > 0) {
                        GlobalOrange.probeHosts.clear();
                        GlobalOrange.probeHosts.addAll(arrayList);
                        OLog.i(TAG, "updateSystemConfig", "probeHosts", GlobalOrange.probeHosts);
                    }
                }
                str12 = (String) map2.get(OConstant.SYSKEY_DCVIPS);
                if (!TextUtils.isEmpty(str12) && (array2 = JSON.parseArray(str12, String.class)) != null && array2.size() > 0) {
                    GlobalOrange.dcVips.clear();
                    GlobalOrange.dcVips.addAll(array2);
                    OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_DCVIPS, GlobalOrange.dcVips);
                }
                str13 = (String) map2.get(OConstant.SYSKEY_ACKVIPS);
                if (!TextUtils.isEmpty(str13) && (array = JSON.parseArray(str13, String.class)) != null && array.size() > 0) {
                    GlobalOrange.ackVips.clear();
                    GlobalOrange.ackVips.addAll(array);
                    OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_ACKVIPS, GlobalOrange.ackVips);
                }
                str14 = str;
                str15 = (String) map2.get(str14);
                if (!TextUtils.isEmpty(str15)) {
                    i = StringUtil.parseInt(str15);
                    Context context = GlobalOrange.context;
                    if (i == 0) {
                        i = 3;
                    }
                    SPUtil.saveToSharePreference(context, str14, Integer.valueOf(i));
                }
                str16 = (String) map2.get(OConstant.SYSKEY_RECOVERY_SERVICE_STATE);
                if (!TextUtils.isEmpty(str16)) {
                    SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.SYSKEY_RECOVERY_SERVICE_STATE, Integer.valueOf(StringUtil.parseInt(str16)));
                }
                str17 = (String) map2.get(OConstant.SYSKEY_CHANNEL_CONFIGS);
                if (!TextUtils.isEmpty(str17)) {
                    SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.SYSKEY_CHANNEL_CONFIGS, new HashSet(JSON.parseArray(str17, String.class)));
                }
                str18 = (String) map2.get(OConstant.SYSKEY_INDEX_CHECK_ENABLE);
                if (!TextUtils.isEmpty(str18)) {
                    SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.SYSKEY_INDEX_CHECK_ENABLE, Boolean.valueOf(Boolean.parseBoolean(str18)));
                }
                str19 = (String) map2.get(OConstant.SYSKEY_REINIT_SERVICE_DELAY_TIME);
                if (!TextUtils.isEmpty(str19)) {
                    j2 = Long.parseLong(str19);
                    if (j2 > 0) {
                        SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.SYSKEY_REINIT_SERVICE_DELAY_TIME, Long.valueOf(j2));
                        OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_REINIT_SERVICE_DELAY_TIME, Long.valueOf(j2));
                    }
                }
                str20 = (String) map2.get(OConstant.SYSKEY_SERVICE_DELAY_BIND);
                if (!TextUtils.isEmpty(str20)) {
                    boolean z7 = Boolean.parseBoolean(str20);
                    SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.SYSKEY_SERVICE_DELAY_BIND, Boolean.valueOf(z7));
                    OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_SERVICE_DELAY_BIND, Boolean.valueOf(z7));
                }
                str21 = (String) map2.get(OConstant.SYSKEY_MAIN_BIND_SERVICE_DELAY_TIME);
                if (TextUtils.isEmpty(str21)) {
                }
                j = Long.parseLong(str21);
                if (j > 0) {
                    SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.SYSKEY_MAIN_BIND_SERVICE_DELAY_TIME, Long.valueOf(j));
                    OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_MAIN_BIND_SERVICE_DELAY_TIME, Long.valueOf(j));
                }
            }
            str = OConstant.SYSKEY_BIND_TIMEOUT;
            String str26 = (String) map2.get(OConstant.SYSKEY_PROCESS_QUERY);
            if (TextUtils.isEmpty(str26)) {
            }
            String str27 = (String) map2.get(OConstant.SYSKEY_PROCESS_QUERY_FORBID_TIME);
            if (TextUtils.isEmpty(str27)) {
            }
            String str28 = (String) map2.get(OConstant.SYSKEY_PROCESS_QUERY_STRATEGY);
            if (TextUtils.isEmpty(str28)) {
            }
            str2 = (String) map2.get(OConstant.SYSKEY_PROCESS_MEMORY_OPTIMIZE);
            if ((!TextUtils.isEmpty(str2) || Boolean.parseBoolean(str2) == GlobalOrange.channelMemoryOptimize) ? z : true) {
                ConfigDO configDO3 = new ConfigDO();
                configDO3.appKey = configDO.appKey;
                configDO3.appVersion = configDO.appVersion;
                configDO3.id = configDO.id;
                configDO3.name = configDO.name;
                configDO3.resourceId = configDO.resourceId;
                configDO3.type = configDO.type;
                configDO3.loadLevel = configDO.loadLevel;
                configDO3.version = configDO.version;
                HashMap map4 = new HashMap();
                configDO3.content = map4;
                map4.putAll(configDO.content);
                FileUtil.persistObjectLocked(configDO3, OConstant.PROCESS_ISOLATED_LOCAL_CONFIG);
            }
            str3 = (String) map2.get("indexDiff");
            if (!TextUtils.isEmpty(str3)) {
                GlobalOrange.indexDiff = Integer.parseInt(str3);
                OLog.i(TAG, "updateSystemConfig", "indexDiff", Integer.valueOf(GlobalOrange.indexDiff));
            }
            str4 = (String) map2.get(OConstant.SYSKEY_FALLBACK_AVOID);
            if (!TextUtils.isEmpty(str4)) {
                GlobalOrange.fallbackAvoid = Boolean.parseBoolean(str4);
                OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_FALLBACK_AVOID, Boolean.valueOf(GlobalOrange.fallbackAvoid));
            }
            str5 = (String) map2.get(OConstant.SYSKEY_INDEX_ENV_CHECK);
            if (!TextUtils.isEmpty(str5)) {
                GlobalOrange.indexEnvCheck = Boolean.parseBoolean(str5);
                OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_INDEX_ENV_CHECK, Boolean.valueOf(GlobalOrange.indexEnvCheck));
            }
            str6 = (String) map2.get(OConstant.SYSKEY_REQ_RETRY_NUM);
            if (!TextUtils.isEmpty(str6)) {
                i4 = Integer.parseInt(str6);
                if (i4 > 5) {
                    i4 = 5;
                }
                GlobalOrange.reqRetryNum = i4;
                OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_REQ_RETRY_NUM, Integer.valueOf(GlobalOrange.reqRetryNum));
            }
            str7 = (String) map2.get(OConstant.SYSKEY_REPORT_UPDACK);
            if (!TextUtils.isEmpty(str7)) {
                if (Integer.parseInt(str7) == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                GlobalOrange.reportUpdateAck = z2;
                OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_REPORT_UPDACK, Boolean.valueOf(GlobalOrange.reportUpdateAck));
            }
            str8 = (String) map2.get(OConstant.SYSKEY_DELAYACK_INTERVAL);
            if (!TextUtils.isEmpty(str8)) {
                j3 = Long.parseLong(str8);
                OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_DELAYACK_INTERVAL, Long.valueOf(j3));
                if (j3 > 0) {
                    GlobalOrange.randomDelayAckInterval = updateRandomDelayAckInterval(j3);
                    OLog.i(TAG, "updateSystemConfig", "randomDelayAckInterval", Long.valueOf(GlobalOrange.randomDelayAckInterval));
                }
            }
            str9 = (String) map2.get(OConstant.SYSKEY_INDEXUPD_MODE);
            if (!TextUtils.isEmpty(str9)) {
                GlobalOrange.indexUpdMode = OConstant.UPDMODE.valueOf(Integer.parseInt(str9));
                OLog.i(TAG, "updateSystemConfig", "indexUpdMode", GlobalOrange.indexUpdMode);
            }
            str10 = (String) map2.get(OConstant.SYSKEY_DOWNGRADE);
            if (!TextUtils.isEmpty(str10)) {
                if (Boolean.valueOf(str10).booleanValue()) {
                    i3 = 2;
                    GlobalOrange.downgrade = 2;
                } else {
                    i3 = 2;
                }
                Integer numValueOf2 = Integer.valueOf(GlobalOrange.downgrade);
                Object[] objArr2 = new Object[i3];
                objArr2[0] = OConstant.SYSKEY_DOWNGRADE;
                objArr2[1] = numValueOf2;
                OLog.i(TAG, "updateSystemConfig", objArr2);
            }
            str11 = (String) map2.get(OConstant.SYSKEY_PROBE_HOSTS);
            if (!TextUtils.isEmpty(str11)) {
                arrayList = new ArrayList(array3.size());
                while (i2 < array3.size()) {
                    string = array3.getJSONObject(i2).getString("host");
                    if (!TextUtils.isEmpty(string)) {
                        arrayList.add(string);
                    }
                }
                if (arrayList.size() > 0) {
                    GlobalOrange.probeHosts.clear();
                    GlobalOrange.probeHosts.addAll(arrayList);
                    OLog.i(TAG, "updateSystemConfig", "probeHosts", GlobalOrange.probeHosts);
                }
            }
            str12 = (String) map2.get(OConstant.SYSKEY_DCVIPS);
            if (!TextUtils.isEmpty(str12)) {
                GlobalOrange.dcVips.clear();
                GlobalOrange.dcVips.addAll(array2);
                OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_DCVIPS, GlobalOrange.dcVips);
            }
            str13 = (String) map2.get(OConstant.SYSKEY_ACKVIPS);
            if (!TextUtils.isEmpty(str13)) {
                GlobalOrange.ackVips.clear();
                GlobalOrange.ackVips.addAll(array);
                OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_ACKVIPS, GlobalOrange.ackVips);
            }
            str14 = str;
            str15 = (String) map2.get(str14);
            if (!TextUtils.isEmpty(str15)) {
                i = StringUtil.parseInt(str15);
                Context context2 = GlobalOrange.context;
                if (i == 0) {
                    i = 3;
                }
                SPUtil.saveToSharePreference(context2, str14, Integer.valueOf(i));
            }
            str16 = (String) map2.get(OConstant.SYSKEY_RECOVERY_SERVICE_STATE);
            if (!TextUtils.isEmpty(str16)) {
                SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.SYSKEY_RECOVERY_SERVICE_STATE, Integer.valueOf(StringUtil.parseInt(str16)));
            }
            str17 = (String) map2.get(OConstant.SYSKEY_CHANNEL_CONFIGS);
            if (!TextUtils.isEmpty(str17)) {
                SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.SYSKEY_CHANNEL_CONFIGS, new HashSet(JSON.parseArray(str17, String.class)));
            }
            str18 = (String) map2.get(OConstant.SYSKEY_INDEX_CHECK_ENABLE);
            if (!TextUtils.isEmpty(str18)) {
                SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.SYSKEY_INDEX_CHECK_ENABLE, Boolean.valueOf(Boolean.parseBoolean(str18)));
            }
            str19 = (String) map2.get(OConstant.SYSKEY_REINIT_SERVICE_DELAY_TIME);
            if (!TextUtils.isEmpty(str19)) {
                j2 = Long.parseLong(str19);
                if (j2 > 0) {
                    SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.SYSKEY_REINIT_SERVICE_DELAY_TIME, Long.valueOf(j2));
                    OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_REINIT_SERVICE_DELAY_TIME, Long.valueOf(j2));
                }
            }
            str20 = (String) map2.get(OConstant.SYSKEY_SERVICE_DELAY_BIND);
            if (!TextUtils.isEmpty(str20)) {
                boolean z8 = Boolean.parseBoolean(str20);
                SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.SYSKEY_SERVICE_DELAY_BIND, Boolean.valueOf(z8));
                OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_SERVICE_DELAY_BIND, Boolean.valueOf(z8));
            }
            str21 = (String) map2.get(OConstant.SYSKEY_MAIN_BIND_SERVICE_DELAY_TIME);
            if (TextUtils.isEmpty(str21)) {
                j = Long.parseLong(str21);
                if (j > 0) {
                    SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.SYSKEY_MAIN_BIND_SERVICE_DELAY_TIME, Long.valueOf(j));
                    OLog.i(TAG, "updateSystemConfig", OConstant.SYSKEY_MAIN_BIND_SERVICE_DELAY_TIME, Long.valueOf(j));
                }
            }
        } catch (Throwable th) {
            OLog.e(TAG, "updateSystemConfig", th, new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x029f A[Catch: all -> 0x01d1, TryCatch #1 {all -> 0x01d1, blocks: (B:96:0x0207, B:98:0x020d, B:100:0x0215, B:102:0x021f, B:104:0x022c, B:106:0x0233, B:107:0x0237, B:109:0x025e, B:112:0x026c, B:114:0x0272, B:115:0x027e, B:111:0x0266, B:118:0x0294, B:120:0x029b, B:122:0x029f, B:123:0x02a5, B:124:0x02aa, B:127:0x02c2, B:129:0x02c8, B:130:0x02d1, B:87:0x01c5, B:93:0x01e4), top: B:161:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02a5 A[Catch: all -> 0x01d1, TryCatch #1 {all -> 0x01d1, blocks: (B:96:0x0207, B:98:0x020d, B:100:0x0215, B:102:0x021f, B:104:0x022c, B:106:0x0233, B:107:0x0237, B:109:0x025e, B:112:0x026c, B:114:0x0272, B:115:0x027e, B:111:0x0266, B:118:0x0294, B:120:0x029b, B:122:0x029f, B:123:0x02a5, B:124:0x02aa, B:127:0x02c2, B:129:0x02c8, B:130:0x02d1, B:87:0x01c5, B:93:0x01e4), top: B:161:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:126:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:134:0x02f2 A[Catch: all -> 0x02fb, TRY_ENTER, TryCatch #8 {all -> 0x02fb, blocks: (B:131:0x02e5, B:134:0x02f2, B:140:0x0317, B:137:0x02ff, B:139:0x0303), top: B:173:0x02e5 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x02ff A[Catch: all -> 0x02fb, TryCatch #8 {all -> 0x02fb, blocks: (B:131:0x02e5, B:134:0x02f2, B:140:0x0317, B:137:0x02ff, B:139:0x0303), top: B:173:0x02e5 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0303 A[Catch: all -> 0x02fb, TryCatch #8 {all -> 0x02fb, blocks: (B:131:0x02e5, B:134:0x02f2, B:140:0x0317, B:137:0x02ff, B:139:0x0303), top: B:173:0x02e5 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x035c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.taobao.orange.ConfigCenter$4, com.taobao.orange.sync.BaseCdnRequest, com.taobao.orange.sync.BaseRequest] */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.taobao.orange.sync.BaseRequest] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public void loadConfig(final NameSpaceDO nameSpaceDO, boolean z) {
        final Class cls;
        String str;
        String cdnUrl;
        char c;
        String str2;
        String str3;
        String str4;
        String str5;
        ?? r4;
        ConfigDO configDOSyncRequest;
        HashMap map;
        String str6 = "code";
        String str7 = OfficialTabModelKey.NAMESPACE;
        str6 = OConstant.POINT_CFG_RATE;
        String str8 = "loadConfig fail";
        if (nameSpaceDO == null) {
            OLog.e(TAG, "loadConfig fail", "nameSpaceDO is null");
            return;
        }
        if (NameSpaceDO.TYPE_STANDARD.equals(nameSpaceDO.type)) {
            cls = ConfigDO.class;
        } else {
            if (!NameSpaceDO.TYPE_CUSTOM.equals(nameSpaceDO.type)) {
                OLog.e(TAG, "loadConfig fail not support type", OfficialTabModelKey.NAMESPACE, nameSpaceDO.name, "type", nameSpaceDO.type);
                return;
            }
            cls = CustomConfigDO.class;
        }
        if (checkLoading(nameSpaceDO.name, true)) {
            if (OLog.isPrintLog(3)) {
                OLog.w(TAG, "loadConfig break as is loading", OfficialTabModelKey.NAMESPACE, nameSpaceDO.name);
                return;
            }
            return;
        }
        if (GlobalOrange.isMainProcess) {
            str = "main_process";
        } else {
            str = GlobalOrange.isChannelProcess ? "channel_process" : "unknow";
        }
        try {
            cdnUrl = this.mIndexCache.getCdnUrl();
            if (TextUtils.isEmpty(cdnUrl)) {
                OLog.e(TAG, "loadConfig fail", "cdnUrl is null");
                addFail(nameSpaceDO.name);
                removeLoading(nameSpaceDO.name);
                return;
            }
            if (OLog.isPrintLog(1)) {
                cdnUrl = OConstant.POINT_CONFIG_LOAD;
                try {
                    OLog.d(TAG, "loadConfig start", nameSpaceDO);
                } catch (Throwable th) {
                    th = th;
                    str6 = OConstant.POINT_CFG_RATE;
                    cdnUrl = cdnUrl;
                    str7 = OConstant.MONITOR_MODULE;
                    addFail(nameSpaceDO.name);
                    removeLoading(nameSpaceDO.name);
                    OrangeMonitor.commitFail(str7, str6, str, "0", th.getMessage());
                    OrangeMonitor.commitConfigLoadMonitor(cdnUrl, nameSpaceDO.name, MonitorContants.IpcPhaseFail, -1);
                    OLog.e(TAG, str8, th, str7, nameSpaceDO.name);
                    return;
                }
            } else {
                cdnUrl = OConstant.POINT_CONFIG_LOAD;
            }
            ConfigDO configDO = this.mConfigCache.getConfigMap().get(nameSpaceDO.name);
            if (!nameSpaceDO.checkValid(configDO, z)) {
                removeFail(nameSpaceDO.name);
                removeLoading(nameSpaceDO.name);
                return;
            }
            CandidateDO candidateDO = nameSpaceDO.curCandidateDO;
            try {
                if (candidateDO != null) {
                    c = 1;
                    try {
                        str2 = candidateDO.resourceId;
                        str3 = candidateDO.md5;
                        str4 = candidateDO.version;
                    } catch (Throwable th2) {
                        th = th2;
                        String str9 = OConstant.POINT_CFG_RATE;
                        cdnUrl = cdnUrl;
                        str6 = str9;
                        str7 = OConstant.MONITOR_MODULE;
                        addFail(nameSpaceDO.name);
                        removeLoading(nameSpaceDO.name);
                        OrangeMonitor.commitFail(str7, str6, str, "0", th.getMessage());
                        OrangeMonitor.commitConfigLoadMonitor(cdnUrl, nameSpaceDO.name, MonitorContants.IpcPhaseFail, -1);
                        OLog.e(TAG, str8, th, str7, nameSpaceDO.name);
                        return;
                    }
                } else {
                    c = 1;
                    str2 = nameSpaceDO.resourceId;
                    str3 = nameSpaceDO.md5;
                    str4 = nameSpaceDO.version;
                }
                String str10 = str2;
                String str11 = str4;
                String str12 = str10;
                if (OLog.isPrintLog(0)) {
                    str7 = OConstant.MONITOR_MODULE;
                    str5 = "loadConfig fail";
                    try {
                        String str13 = nameSpaceDO.name;
                        Object[] objArr = new Object[4];
                        objArr[0] = "config";
                        objArr[c] = str13;
                        objArr[2] = "version";
                        objArr[3] = str11;
                        OLog.v(TAG, "loadConfig check", objArr);
                    } catch (Throwable th3) {
                        th = th3;
                        str7 = OfficialTabModelKey.NAMESPACE;
                        cdnUrl = cdnUrl;
                        str6 = str6;
                        str7 = str7;
                        str8 = str5;
                        addFail(nameSpaceDO.name);
                        removeLoading(nameSpaceDO.name);
                        OrangeMonitor.commitFail(str7, str6, str, "0", th.getMessage());
                        OrangeMonitor.commitConfigLoadMonitor(cdnUrl, nameSpaceDO.name, MonitorContants.IpcPhaseFail, -1);
                        OLog.e(TAG, str8, th, str7, nameSpaceDO.name);
                        return;
                    }
                } else {
                    str7 = OConstant.MONITOR_MODULE;
                    str5 = "loadConfig fail";
                }
                String str14 = cdnUrl + File.separator + str12;
                ?? r5 = new BaseCdnRequest<ConfigDO>(str14, str3) { // from class: com.taobao.orange.ConfigCenter.4
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.taobao.orange.sync.BaseCdnRequest
                    public ConfigDO parseResContent(String str15) {
                        return (ConfigDO) JSON.parseObject(str15, cls);
                    }
                };
                ConfigDO configDO2 = (ConfigDO) r5.syncRequest();
                if (!OrangeMonitor.mPerformanceInfoRecordDone) {
                    this.mRequestCount.incrementAndGet();
                }
                try {
                    try {
                        if (!GlobalOrange.fallbackAvoid) {
                            if (configDO2 == null || !configDO2.checkValid()) {
                                try {
                                    if (OLog.isPrintLog(0)) {
                                        String code = r5.getCode();
                                        String message = r5.getMessage();
                                        Object[] objArr2 = new Object[4];
                                        objArr2[0] = "code";
                                        objArr2[c] = code;
                                        objArr2[2] = ReachClientUtils.KEY_TYPE_MSG;
                                        objArr2[3] = message;
                                        OLog.v(TAG, "loadConfig cdnReq fail downgrade to authReq", objArr2);
                                    }
                                    String str15 = nameSpaceDO.md5;
                                    String str16 = OConstant.REQTYPE_DOWNLOAD_RESOURCE;
                                    boolean z2 = false;
                                    str12 = str12;
                                    cdnUrl = cdnUrl;
                                    str5 = str5;
                                    final Class cls2 = cls;
                                    str6 = "code";
                                    str6 = str6;
                                    str7 = OfficialTabModelKey.NAMESPACE;
                                    str7 = str7;
                                    BaseAuthRequest<ConfigDO> baseAuthRequest = new BaseAuthRequest<ConfigDO>(str15, z2, str16) { // from class: com.taobao.orange.ConfigCenter.5
                                        @Override // com.taobao.orange.sync.BaseAuthRequest
                                        public Map<String, String> getReqParams() {
                                            HashMap map2 = new HashMap();
                                            map2.put("resourceId", nameSpaceDO.resourceId);
                                            return map2;
                                        }

                                        @Override // com.taobao.orange.sync.BaseAuthRequest
                                        public String getReqPostBody() {
                                            return null;
                                        }

                                        /* JADX WARN: Can't rename method to resolve collision */
                                        @Override // com.taobao.orange.sync.BaseAuthRequest
                                        public ConfigDO parseResContent(String str17) {
                                            return (ConfigDO) JSON.parseObject(str17, cls2);
                                        }
                                    };
                                    configDOSyncRequest = baseAuthRequest.syncRequest();
                                    r4 = baseAuthRequest;
                                } catch (Throwable th4) {
                                    th = th4;
                                    cdnUrl = cdnUrl;
                                    str6 = str6;
                                    str5 = str5;
                                    str6 = OfficialTabModelKey.NAMESPACE;
                                    str7 = str7;
                                    str7 = str6;
                                    str8 = str5;
                                    addFail(nameSpaceDO.name);
                                    removeLoading(nameSpaceDO.name);
                                    OrangeMonitor.commitFail(str7, str6, str, "0", th.getMessage());
                                    OrangeMonitor.commitConfigLoadMonitor(cdnUrl, nameSpaceDO.name, MonitorContants.IpcPhaseFail, -1);
                                    OLog.e(TAG, str8, th, str7, nameSpaceDO.name);
                                    return;
                                }
                            }
                            if (configDOSyncRequest == null && configDOSyncRequest.checkValid() && configDOSyncRequest.version.equals(str11) && configDOSyncRequest.name.equals(nameSpaceDO.name)) {
                                configDOSyncRequest.candidate = nameSpaceDO.curCandidateDO;
                                configDOSyncRequest.setChangeVersion(nameSpaceDO.getChangeVersion());
                                if (configDO != null && configDO.getConfigStatus() == 2) {
                                    configDOSyncRequest.setConfigStatus(0);
                                }
                                removeFail(nameSpaceDO.name);
                                removeLoading(nameSpaceDO.name);
                                OrangeMonitor.commitSuccess(str7, str6, str);
                                OrangeMonitor.commitConfigMonitor(OConstant.POINT_CONFIG_UPDATE, nameSpaceDO.name, str11, configDOSyncRequest.getChangeVersion());
                                OrangeMonitor.commitConfigLoadMonitor(cdnUrl, nameSpaceDO.name, "success", r4.getHttpCode());
                                if (this.channelIndexUpdate) {
                                    this.mConfigCache.cacheAndUpdateUsedNamespaceFilterToLocal(configDOSyncRequest);
                                } else {
                                    this.mConfigCache.cache(configDOSyncRequest);
                                }
                                if (OLog.isPrintLog(2)) {
                                    OLog.i(TAG, "loadConfig success", configDOSyncRequest);
                                }
                                try {
                                    ReportAckUtils.reportConfigAck(new ConfigAckDO(configDOSyncRequest.name, configDOSyncRequest.id, OrangeUtils.getCurFormatTime(), configDOSyncRequest.version));
                                    return;
                                } catch (Exception unused) {
                                    return;
                                }
                            }
                            if (configDO != null && configDO.getConfigStatus() == 2) {
                                if (this.channelIndexUpdate) {
                                    this.mConfigCache.cacheAndUpdateUsedNamespaceFilterToLocal(configDO);
                                } else {
                                    this.mConfigCache.cache(configDO);
                                }
                            }
                            addFail(nameSpaceDO.name);
                            removeLoading(nameSpaceDO.name);
                            if ("-200".equals(r4.getCode())) {
                                str7 = str7;
                            } else {
                                if (configDOSyncRequest != null && !configDOSyncRequest.checkValid()) {
                                    r4.setCode(-5);
                                    r4.setMessage("config is invaild");
                                }
                                OrangeMonitor.commitFail(str7, str6, str, r4.getCode(), r4.getMessage());
                                OrangeMonitor.commitConfigLoadMonitor(cdnUrl, nameSpaceDO.name, MonitorContants.IpcPhaseFail, r4.getHttpCode());
                                try {
                                    map = new HashMap();
                                    if (r4 instanceof BaseCdnRequest) {
                                        map.put(ANetBridge.KEY_URL, str14);
                                        map.put("reqType", "cdn_request");
                                    } else if (r4 instanceof BaseAuthRequest) {
                                        map.put(ANetBridge.KEY_URL, str14);
                                        map.put("reqType", "auth_request");
                                        map.put("authUrl", ((BaseAuthRequest) r4).getReqUrl());
                                    }
                                    map.put("configResourceId", str12);
                                    str7 = str7;
                                    try {
                                        map.put(str7, nameSpaceDO.name);
                                        map.put("errorCode", r4.getCode());
                                        map.put("errorMsg", r4.getMessage());
                                        map.put("httpCode", String.valueOf(r4.getHttpCode()));
                                        map.put("process", str);
                                        OrangeMonitor.commitCustomFail("orange_config_rate_fail", map);
                                    } catch (Throwable th5) {
                                        th = th5;
                                        try {
                                            OLog.e(TAG, "loadConfig commitCustomFail exception", th, new Object[0]);
                                        } catch (Throwable th6) {
                                            th = th6;
                                            str8 = str5;
                                            addFail(nameSpaceDO.name);
                                            removeLoading(nameSpaceDO.name);
                                            OrangeMonitor.commitFail(str7, str6, str, "0", th.getMessage());
                                            OrangeMonitor.commitConfigLoadMonitor(cdnUrl, nameSpaceDO.name, MonitorContants.IpcPhaseFail, -1);
                                            OLog.e(TAG, str8, th, str7, nameSpaceDO.name);
                                            return;
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    str7 = str7;
                                }
                            }
                            str8 = str5;
                            OLog.e(TAG, str8, str7, nameSpaceDO.name, str6, r4.getCode(), r7, r4.getMessage());
                            return;
                        }
                        OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_FALLBACK_AVOID, nameSpaceDO.name, 1.0d);
                        OLog.e(TAG, str8, str7, nameSpaceDO.name, str6, r4.getCode(), r7, r4.getMessage());
                        return;
                    } catch (Throwable th8) {
                        th = th8;
                        addFail(nameSpaceDO.name);
                        removeLoading(nameSpaceDO.name);
                        OrangeMonitor.commitFail(str7, str6, str, "0", th.getMessage());
                        OrangeMonitor.commitConfigLoadMonitor(cdnUrl, nameSpaceDO.name, MonitorContants.IpcPhaseFail, -1);
                        OLog.e(TAG, str8, th, str7, nameSpaceDO.name);
                        return;
                    }
                    configDOSyncRequest = configDO2;
                    r4 = r5;
                    if (configDOSyncRequest == null) {
                    }
                    if (configDO != null) {
                        if (this.channelIndexUpdate) {
                            this.mConfigCache.cacheAndUpdateUsedNamespaceFilterToLocal(configDO);
                        } else {
                            this.mConfigCache.cache(configDO);
                        }
                    }
                    addFail(nameSpaceDO.name);
                    removeLoading(nameSpaceDO.name);
                    if ("-200".equals(r4.getCode())) {
                        if (configDOSyncRequest != null) {
                            r4.setCode(-5);
                            r4.setMessage("config is invaild");
                        }
                        OrangeMonitor.commitFail(str7, str6, str, r4.getCode(), r4.getMessage());
                        OrangeMonitor.commitConfigLoadMonitor(cdnUrl, nameSpaceDO.name, MonitorContants.IpcPhaseFail, r4.getHttpCode());
                        map = new HashMap();
                        if (r4 instanceof BaseCdnRequest) {
                            map.put(ANetBridge.KEY_URL, str14);
                            map.put("reqType", "cdn_request");
                        } else if (r4 instanceof BaseAuthRequest) {
                            map.put(ANetBridge.KEY_URL, str14);
                            map.put("reqType", "auth_request");
                            map.put("authUrl", ((BaseAuthRequest) r4).getReqUrl());
                        }
                        map.put("configResourceId", str12);
                        str7 = str7;
                        map.put(str7, nameSpaceDO.name);
                        map.put("errorCode", r4.getCode());
                        map.put("errorMsg", r4.getMessage());
                        map.put("httpCode", String.valueOf(r4.getHttpCode()));
                        map.put("process", str);
                        OrangeMonitor.commitCustomFail("orange_config_rate_fail", map);
                    } else {
                        str7 = str7;
                    }
                    str8 = str5;
                } catch (Throwable th9) {
                    th = th9;
                }
            } catch (Throwable th10) {
                th = th10;
            }
        } catch (Throwable th11) {
            th = th11;
            cdnUrl = OConstant.POINT_CONFIG_LOAD;
            str6 = OConstant.POINT_CFG_RATE;
        }
    }
}
