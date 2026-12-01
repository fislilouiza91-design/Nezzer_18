package com.taobao.orange;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import aq0.a0;
import com.aliexpress.android.aesearch.category.module.categorynav.d;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.orange.aidl.IOrangeApiService;
import com.taobao.orange.aidl.OrangeApiServiceStub;
import com.taobao.orange.aidl.OrangeConfigListenerStub;
import com.taobao.orange.inner.INetConnection;
import com.taobao.orange.model.ConfigDO;
import com.taobao.orange.service.OrangeApiService;
import com.taobao.orange.service.OrangeBindService;
import com.taobao.orange.util.AndroidUtil;
import com.taobao.orange.util.FileUtil;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeMonitor;
import com.taobao.orange.util.SPUtil;
import com.taobao.process.interaction.utils.MonitorContants;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.wireless.security.sdk.nocaptcha.INoCaptchaComponent;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OrangeConfigImpl extends OrangeConfig {
    private static final int SECONDS_IN_DAY = 86400;
    static final String TAG = "OrangeConfigImpl";
    static OrangeConfigImpl mInstance = new OrangeConfigImpl();
    private static final String orangeService = "com.taobao.orange.service.OrangeApiService";
    volatile CountDownLatch mBindServiceLock;
    volatile OConfig mConfig;
    volatile Context mContext;
    volatile IOrangeApiService mRemoteService;
    volatile double mStartBindServiceTime;
    AtomicBoolean mIsBindingService = new AtomicBoolean(false);
    volatile String mFailUserId = null;
    final Set<String> mFailNamespaces = Collections.synchronizedSet(new HashSet());
    final Map<String, Set<OrangeConfigListenerStub>> mFailListeners = new ConcurrentHashMap();
    final Map<String, Set<OrangeConfigListenerStub>> mAllListeners = new ConcurrentHashMap();
    final List<OCandidate> mFailCandidates = d.b();
    final Set<String> mBlackNamespaces = new HashSet<String>() { // from class: com.taobao.orange.OrangeConfigImpl.1
        {
            add("android_download_task");
            add("flow_customs_config");
            add("custom_out_config");
        }
    };
    private ServiceConnection mConnection = new ServiceConnection() { // from class: com.taobao.orange.OrangeConfigImpl.9
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            OLog.e(OrangeConfigImpl.TAG, "mConnection onServiceConnected " + Process.myPid() + ", " + OrangeConfigImpl.this.mConnection.hashCode(), new Object[0]);
            OrangeConfigImpl.this.mRemoteService = IOrangeApiService.Stub.asInterface(iBinder);
            OrangeConfigImpl.this.mIsBindingService.set(false);
            double dCurrentTimeMillis = ((double) System.currentTimeMillis()) - OrangeConfigImpl.this.mStartBindServiceTime;
            OLog.e(OrangeConfigImpl.TAG, "bindService duration = " + dCurrentTimeMillis, new Object[0]);
            OrangeMonitor.commitBindServiceMonitor(OConstant.POINT_CONFIG_BIND_SERVICE_TIME, dCurrentTimeMillis);
            if (OrangeConfigImpl.this.mBindServiceLock != null) {
                OrangeConfigImpl.this.mBindServiceLock.countDown();
            }
            try {
                if (((Boolean) SPUtil.getFromSharePreference(GlobalOrange.context, OConstant.SYSKEY_SERVICE_DELAY_BIND, Boolean.FALSE)).booleanValue()) {
                    OLog.e(OrangeConfigImpl.TAG, "mConnection serviceDelayBind is true, already execute bind OrangeBindService. isMainProcess:" + GlobalOrange.isMainProcess + ", isChannelProcess:" + GlobalOrange.isChannelProcess + ", isMainProcessAlive:" + GlobalOrange.isMainProcessAlive + ", isChannelProcessAlive:" + GlobalOrange.isChannelProcessAlive, new Object[0]);
                    return;
                }
                OLog.e(OrangeConfigImpl.TAG, "mConnection onServiceConnected: " + GlobalOrange.isChannelProcess + ", " + GlobalOrange.isMainProcess + ", " + GlobalOrange.isChannelProcessAlive, new Object[0]);
                if (GlobalOrange.isMainProcess && GlobalOrange.isChannelProcessAlive) {
                    OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.OrangeConfigImpl.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (OrangeConfigImpl.this.mContext != null) {
                                    Intent intent = new Intent(OrangeConfigImpl.this.mContext, (Class<?>) OrangeBindService.class);
                                    intent.setAction(OrangeBindService.class.getName());
                                    intent.addCategory("android.intent.category.DEFAULT");
                                    OrangeConfigImpl.this.mContext.bindService(intent, OrangeConfigImpl.this.mBindChannelConnection, 1);
                                    OLog.e(OrangeConfigImpl.TAG, "bind OrangeBindService", new Object[0]);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                OLog.e(OrangeConfigImpl.TAG, "bind service exception" + th.toString(), new Object[0]);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            OLog.e(OrangeConfigImpl.TAG, "mConnection onServiceDisconnected " + Process.myPid() + ", " + OrangeConfigImpl.this.mConnection.hashCode(), new Object[0]);
            OrangeConfigImpl.this.mRemoteService = null;
            OrangeConfigImpl.this.mIsBindingService.set(false);
            if (OrangeConfigImpl.this.mBindServiceLock != null) {
                OrangeConfigImpl.this.mBindServiceLock.countDown();
            }
            if (GlobalOrange.isChannelProcess) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                GlobalOrange.isMainProcessAlive = false;
                OLog.e(OrangeConfigImpl.TAG, "binderDied: " + Process.myPid(), new Object[0]);
                if (OrangeConfigImpl.this.mContext != null) {
                    try {
                        OLog.e(OrangeConfigImpl.TAG, "binderDied: unbindService " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                        OrangeConfigImpl.this.mContext.unbindService(OrangeConfigImpl.this.mConnection);
                        OrangeMonitor.commitSuccess(OConstant.MONITOR_MODULE, OConstant.POINT_PROCESS_BIND_MODE, "unbind");
                    } catch (Throwable th) {
                        try {
                            OLog.e(OrangeConfigImpl.TAG, "unbindService exception" + th, new Object[0]);
                            OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_PROCESS_BIND_MODE, "unbind", "0", th.getMessage());
                        } catch (Throwable th2) {
                            OrangeConfigImpl.this.reInitRemoteService();
                            throw th2;
                        }
                    }
                    OrangeConfigImpl.this.reInitRemoteService();
                }
                OLog.e(OrangeConfigImpl.TAG, "binderDied: channel " + GlobalOrange.isChannelProcess + ", mainProcess alive " + GlobalOrange.isMainProcessAlive + ", duration = " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            }
        }
    };
    private ServiceConnection mBindChannelConnection = new ServiceConnection() { // from class: com.taobao.orange.OrangeConfigImpl.10
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            OLog.e(OrangeConfigImpl.TAG, "mBindChannelConnection onServiceConnected: " + Process.myPid() + ", " + OrangeConfigImpl.this.mBindChannelConnection.hashCode(), new Object[0]);
            OrangeMonitor.commitSuccess(OConstant.MONITOR_MODULE, OConstant.POINT_PROCESS_BIND_MODE, MonitorContants.IpcTypeBind);
            if (OrangeConfigImpl.this.mContext != null) {
                OrangeConfigImpl.this.mContext.unbindService(OrangeConfigImpl.this.mBindChannelConnection);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            OLog.e(OrangeConfigImpl.TAG, "mBindChannelConnection onServiceDisconnected: " + Process.myPid() + ", " + OrangeConfigImpl.this.mBindChannelConnection.hashCode(), new Object[0]);
        }
    };

    private OrangeConfigImpl() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void bindRemoteService(final Context context) {
        Object objValueOf;
        String str;
        String str2;
        boolean z;
        ConfigDO configDO;
        Map<String, String> map;
        if (context == null || this.mRemoteService != null || !this.mIsBindingService.compareAndSet(false, true)) {
            return;
        }
        try {
            GlobalOrange.isChannelProcess = AndroidUtil.isTaobaoChannelProcess(context);
            objValueOf = Boolean.valueOf(GlobalOrange.isChannelProcess);
            OLog.e(TAG, "current process is channel", objValueOf);
            try {
                if (GlobalOrange.isChannelProcess) {
                    ConfigDO configDO2 = (ConfigDO) FileUtil.restoreObjectLocked(OConstant.PROCESS_ISOLATED_LOCAL_CONFIG);
                    if (configDO2 != null) {
                        objValueOf = OConstant.CODE_POINT_EXP_SERVICE_DISABLED;
                        Map<String, String> map2 = configDO2.content;
                        if (map2 != null) {
                            String str3 = map2.get("processIsolated");
                            if (!TextUtils.isEmpty(str3)) {
                                GlobalOrange.processIsolated = Boolean.parseBoolean(str3);
                            }
                            String str4 = configDO2.content.get(OConstant.SYSKEY_PROCESS_QUERY);
                            if (!TextUtils.isEmpty(str4)) {
                                GlobalOrange.processQuery = Boolean.parseBoolean(str4);
                            }
                            String str5 = configDO2.content.get(OConstant.SYSKEY_PROCESS_QUERY_FORBID_TIME);
                            if (!TextUtils.isEmpty(str5)) {
                                GlobalOrange.processQueryForbidTime = str5;
                            }
                            String str6 = configDO2.content.get(OConstant.SYSKEY_PROCESS_QUERY_STRATEGY);
                            if (!TextUtils.isEmpty(str6)) {
                                GlobalOrange.processQueryStrategy = str6;
                            }
                            String str7 = configDO2.content.get(OConstant.SYSKEY_PROCESS_MEMORY_OPTIMIZE);
                            if (!TextUtils.isEmpty(str7) && "OPPO".equalsIgnoreCase(Build.BRAND)) {
                                GlobalOrange.channelMemoryOptimize = Boolean.parseBoolean(str7);
                            }
                            FileUtil.persistObjectLocked(configDO2, OConstant.ORANGE_LOCAL_FILE);
                        }
                    } else {
                        objValueOf = OConstant.CODE_POINT_EXP_SERVICE_DISABLED;
                    }
                    OLog.e(TAG, "channelMemoryOptimize", "enable", Boolean.valueOf(GlobalOrange.channelMemoryOptimize));
                } else {
                    objValueOf = OConstant.CODE_POINT_EXP_SERVICE_DISABLED;
                    if (GlobalOrange.isMainProcess && (configDO = (ConfigDO) FileUtil.restoreObjectLocked(OConstant.ORANGE_LOCAL_FILE)) != null && (map = configDO.content) != null) {
                        String str8 = map.get("processIsolated");
                        if (!TextUtils.isEmpty(str8)) {
                            GlobalOrange.processIsolated = Boolean.parseBoolean(str8);
                        }
                    }
                }
                if (GlobalOrange.processIsolated) {
                    OLog.i(TAG, "create local service at channel process start", new Object[0]);
                    if (GlobalOrange.isChannelProcess && !GlobalOrange.isMainProcessAlive) {
                        this.mRemoteService = new OrangeApiServiceStub(context);
                        this.mIsBindingService.set(false);
                        if (this.mBindServiceLock != null) {
                            this.mBindServiceLock.countDown();
                        }
                        OLog.e(TAG, "create local service at channel process done", new Object[0]);
                        return;
                    }
                }
            } catch (Throwable th) {
                th = th;
                OLog.e(TAG, "parse from local process isolated result failed", th.toString());
            }
        } catch (Throwable th2) {
            th = th2;
            objValueOf = OConstant.CODE_POINT_EXP_SERVICE_DISABLED;
        }
        if (((Boolean) SPUtil.getFromSharePreference(context, OConstant.SYSKEY_SERVICE_DELAY_BIND, Boolean.FALSE)).booleanValue() && GlobalOrange.isMainProcess) {
            OLog.e(TAG, "main process init, not bind service. channel process alive = " + GlobalOrange.isChannelProcessAlive, new Object[0]);
            this.mRemoteService = new OrangeApiServiceStub(context);
            if (GlobalOrange.isChannelProcessAlive) {
                try {
                    OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.OrangeConfigImpl.8
                        @Override // java.lang.Runnable
                        public void run() {
                            OLog.e(OrangeConfigImpl.TAG, "bind OrangeBindService", new Object[0]);
                            Intent intent = new Intent(context, (Class<?>) OrangeBindService.class);
                            intent.setAction(OrangeBindService.class.getName());
                            intent.addCategory("android.intent.category.DEFAULT");
                            if (context.bindService(intent, OrangeConfigImpl.this.mBindChannelConnection, 1)) {
                                return;
                            }
                            OLog.e(OrangeConfigImpl.TAG, "bind OrangeBindService fail", new Object[0]);
                        }
                    }, ((Long) SPUtil.getFromSharePreference(GlobalOrange.context, OConstant.SYSKEY_MAIN_BIND_SERVICE_DELAY_TIME, 3000L)).longValue());
                    return;
                } catch (Throwable th3) {
                    OLog.e(TAG, "bind OrangeBindService exception ", th3, new Object[0]);
                    return;
                }
            }
            return;
        }
        OLog.i(TAG, "bindRemoteService start", new Object[0]);
        try {
            this.mStartBindServiceTime = System.currentTimeMillis();
            OLog.e(TAG, "bindOrangeApiService: " + GlobalOrange.isChannelProcess + ", " + GlobalOrange.isMainProcess + ", " + GlobalOrange.isChannelProcessAlive, new Object[0]);
            Intent intent = new Intent(context, (Class<?>) OrangeApiService.class);
            intent.setAction(OrangeApiService.class.getName());
            intent.addCategory("android.intent.category.DEFAULT");
            if (context.bindService(intent, this.mConnection, GlobalOrange.isChannelProcess ? 33 : 1)) {
                z = true;
            } else {
                OLog.e(TAG, "bindRemoteService fail", new Object[0]);
                z = false;
            }
            OLog.i(TAG, "bindRemoteService", "serviceEnabled", Boolean.valueOf(z));
            if (z) {
                return;
            }
            int iIntValue = GlobalOrange.isMainProcess ? ((Integer) SPUtil.getFromSharePreference(context, OConstant.SYSKEY_RECOVERY_SERVICE_STATE, 1)).intValue() : 1;
            if (iIntValue == 0) {
                recoverComponentState(context);
            }
            OLog.e(TAG, "recovery component", "state", Integer.valueOf(iIntValue));
            str = "service disabled";
            str2 = objValueOf;
        } catch (Throwable th4) {
            str = "service disabled";
            String str9 = objValueOf;
            try {
                OLog.e(TAG, "bindRemoteService", th4, new Object[0]);
                int iIntValue2 = GlobalOrange.isMainProcess ? ((Integer) SPUtil.getFromSharePreference(context, OConstant.SYSKEY_RECOVERY_SERVICE_STATE, 1)).intValue() : 1;
                if (iIntValue2 == 0) {
                    recoverComponentState(context);
                }
                OLog.e(TAG, "recovery component", "state", Integer.valueOf(iIntValue2));
                str2 = str9;
            } finally {
                int iIntValue3 = GlobalOrange.isMainProcess ? ((Integer) SPUtil.getFromSharePreference(context, OConstant.SYSKEY_RECOVERY_SERVICE_STATE, 1)).intValue() : 1;
                if (iIntValue3 == 0) {
                    recoverComponentState(context);
                }
                OLog.e(TAG, "recovery component", "state", Integer.valueOf(iIntValue3));
                OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_SERVICE_ENABLED, "bindService", str9, str);
            }
        }
    }

    private Set<OrangeConfigListenerStub> getFailListenerStubByKey(String str) {
        Set<OrangeConfigListenerStub> set = this.mFailListeners.get(str);
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        this.mFailListeners.put(str, hashSet);
        return hashSet;
    }

    private String getIndexQueryUrl() {
        return a0.b(new StringBuilder("http://"), OConstant.SUB_PROCESS_INDEX_QUERY_HOSTS[GlobalOrange.env.getEnvMode()], OConstant.SUB_PROCESS_INDEX_QUERY_URL);
    }

    public static boolean isSameDay(long j, long j2, TimeZone timeZone) {
        long j3 = j - j2;
        return j3 < 86400 && j3 > -86400 && millis2Days(j, timeZone) == millis2Days(j2, timeZone);
    }

    private static long millis2Days(long j, TimeZone timeZone) {
        return (((long) timeZone.getOffset(j)) + j) / 86400;
    }

    private static void recoverComponentState(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            ComponentName componentName = new ComponentName(context.getPackageName(), orangeService);
            if (packageManager.getComponentEnabledSetting(componentName) == 2) {
                packageManager.setComponentEnabledSetting(componentName, 1, 1);
            }
        } catch (Throwable th) {
            OLog.e(TAG, "try to change component state failed, component:com.taobao.orange.service.OrangeApiService", th, new Object[0]);
        }
    }

    private <T extends OBaseListener> void regCommonListener(final String[] strArr, T t, boolean z) {
        if (strArr == null || strArr.length == 0 || t == null) {
            OLog.e(TAG, "registerListener error as param null", new Object[0]);
            return;
        }
        final OrangeConfigListenerStub orangeConfigListenerStub = new OrangeConfigListenerStub(t, z);
        if (GlobalOrange.isChannelProcess) {
            recordAllListener(strArr, orangeConfigListenerStub);
        }
        if (this.mRemoteService != null) {
            OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.OrangeConfigImpl.7
                @Override // java.lang.Runnable
                public void run() {
                    OrangeConfigImpl.this.registerListener(strArr, orangeConfigListenerStub);
                }
            });
            return;
        }
        OLog.w(TAG, "registerListener wait", "namespaces", Arrays.asList(strArr));
        for (String str : strArr) {
            getFailListenerStubByKey(str).add(orangeConfigListenerStub);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void triggerIndexUpdate(int i) {
        INetConnection iNetConnection = null;
        try {
            INetConnection iNetConnectionNewInstance = GlobalOrange.netConnection.newInstance();
            try {
                String indexQueryUrl = getIndexQueryUrl();
                if (TextUtils.isEmpty(indexQueryUrl)) {
                    OLog.e(TAG, "triggerIndexUpdate", "get request url failed");
                    if (iNetConnectionNewInstance != null) {
                        iNetConnectionNewInstance.disconnect();
                        return;
                    }
                    return;
                }
                iNetConnectionNewInstance.openConnection(indexQueryUrl);
                iNetConnectionNewInstance.setMethod("GET");
                iNetConnectionNewInstance.connect();
                int responseCode = iNetConnectionNewInstance.getResponseCode();
                OLog.e(TAG, "triggerIndexUpdate", "send success", Integer.valueOf(responseCode));
                if (200 == responseCode) {
                    SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.PROCESS_QUERY_SENT_COUNT, Integer.valueOf(i + 1));
                    SPUtil.saveToSharePreference(GlobalOrange.context, OConstant.PROCESS_QUERY_SENT_LAST_TIME_SECONDS, Long.valueOf(System.currentTimeMillis() / 1000));
                }
                iNetConnectionNewInstance.disconnect();
            } catch (Throwable th) {
                th = th;
                iNetConnection = iNetConnectionNewInstance;
                try {
                    OLog.e(TAG, "triggerIndexUpdate", "send failed", th.getMessage());
                } finally {
                    if (iNetConnection != null) {
                        iNetConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void trySendIndexTriggerQuery(Context context) {
        int iRandom;
        final int iIntValue;
        OLog.e(TAG, "processQuery ", Boolean.valueOf(GlobalOrange.processQuery));
        if (GlobalOrange.processQuery) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (!TextUtils.isEmpty(GlobalOrange.processQueryForbidTime)) {
                String[] strArrSplit = GlobalOrange.processQueryForbidTime.split("#");
                long j = Long.parseLong(strArrSplit[0]);
                long j2 = Long.parseLong(strArrSplit[1]);
                if (jCurrentTimeMillis > j && jCurrentTimeMillis < j2) {
                    OLog.e(TAG, "hit query forbid time", new Object[0]);
                    return;
                }
            }
            long jLongValue = ((Long) SPUtil.getFromSharePreference(context, OConstant.PROCESS_QUERY_SENT_LAST_TIME_SECONDS, 0L)).longValue();
            if (!TextUtils.isEmpty(GlobalOrange.processQueryStrategy)) {
                String[] strArrSplit2 = GlobalOrange.processQueryStrategy.split("#");
                iRandom = (int) ((Math.random() * ((double) Integer.parseInt(strArrSplit2[0]))) + 1.0d);
                if (jLongValue > 0) {
                    long j3 = jCurrentTimeMillis - jLongValue;
                    if (j3 < Long.parseLong(strArrSplit2[1])) {
                        OLog.e(TAG, "last query time send too near ", Long.valueOf(j3));
                        return;
                    }
                    int i = Integer.parseInt(strArrSplit2[2]);
                    Integer num = (Integer) SPUtil.getFromSharePreference(context, OConstant.PROCESS_QUERY_SENT_COUNT, 5);
                    iIntValue = num.intValue();
                    if (iIntValue >= i && isSameDay(jCurrentTimeMillis, jLongValue, TimeZone.getDefault())) {
                        OLog.e(TAG, "exceed sent count limit ", num, Integer.valueOf(i));
                        return;
                    }
                }
                OLog.e(TAG, "ready to send query at delay time", Integer.valueOf(iRandom));
                OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.OrangeConfigImpl.4
                    @Override // java.lang.Runnable
                    public void run() {
                        OLog.e(OrangeConfigImpl.TAG, "trigger index update", new Object[0]);
                        OrangeConfigImpl.this.triggerIndexUpdate(iIntValue);
                    }
                }, iRandom * 1000);
            }
            iRandom = INoCaptchaComponent.SG_ERROR_NOCAPTCHA;
            iIntValue = 0;
            OLog.e(TAG, "ready to send query at delay time", Integer.valueOf(iRandom));
            OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.OrangeConfigImpl.4
                @Override // java.lang.Runnable
                public void run() {
                    OLog.e(OrangeConfigImpl.TAG, "trigger index update", new Object[0]);
                    OrangeConfigImpl.this.triggerIndexUpdate(iIntValue);
                }
            }, iRandom * 1000);
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public void addCandidate(@NonNull OCandidate oCandidate) {
        if (oCandidate == null) {
            OLog.e(TAG, "addCandidate error as candidate is null", new Object[0]);
            return;
        }
        String key = oCandidate.getKey();
        if (OConstant.CANDIDATE_APPVER.equals(key) || OConstant.CANDIDATE_OSVER.equals(key) || OConstant.CANDIDATE_MANUFACTURER.equals(key) || OConstant.CANDIDATE_BRAND.equals(key) || OConstant.CANDIDATE_MODEL.equals(key) || "did_hash".equals(key)) {
            OLog.e(TAG, "addCandidate fail as not allow override build-in candidate", "key", key);
            return;
        }
        if (this.mRemoteService == null) {
            if (this.mFailCandidates.add(oCandidate)) {
                OLog.w(TAG, "addCandidate wait", "candidate", oCandidate);
            }
        } else {
            try {
                if (GlobalOrange.isMainProcess) {
                    this.mRemoteService.addCandidate(oCandidate.getKey(), oCandidate.getClientVal(), oCandidate.getCompare());
                }
            } catch (Throwable th) {
                OLog.e(TAG, "addCandidate", th, new Object[0]);
            }
        }
    }

    public void asyncGetRemoteService(Context context, boolean z) {
        if (this.mRemoteService != null) {
            return;
        }
        bindRemoteService(context);
        if (z) {
            if (this.mBindServiceLock == null) {
                this.mBindServiceLock = new CountDownLatch(1);
            }
            if (this.mRemoteService != null) {
                return;
            }
            try {
                int iIntValue = GlobalOrange.isMainProcess ? ((Integer) SPUtil.getFromSharePreference(GlobalOrange.context, OConstant.SYSKEY_BIND_TIMEOUT, 3)).intValue() : 3;
                OLog.i(TAG, "syncGetBindService bindTimeout", Integer.valueOf(iIntValue));
                this.mBindServiceLock.await(iIntValue, TimeUnit.SECONDS);
            } catch (Throwable th) {
                OLog.e(TAG, "syncGetBindService", th, new Object[0]);
            }
            if (this.mRemoteService != null || context == null || !GlobalOrange.isMainProcess) {
                OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_EXCEPTION, String.valueOf(System.currentTimeMillis()), OConstant.CODE_POINT_EXP_BIND_SERVICE, "bind fail in other process");
                return;
            }
            OLog.w(TAG, "syncGetBindService", "bind service timeout local stub in main process");
            this.mRemoteService = new OrangeApiServiceStub(context);
            OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_EXCEPTION, String.valueOf(System.currentTimeMillis()), OConstant.CODE_POINT_EXP_BIND_SERVICE, "bind fail and start local stub");
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public void enterBackground() {
        OLog.e(TAG, "enterBackground api is @Deprecated", new Object[0]);
    }

    @Override // com.taobao.orange.OrangeConfig
    public void enterForeground() {
        forceCheckUpdate();
    }

    @Override // com.taobao.orange.OrangeConfig
    public void forceCheckUpdate() {
        if (this.mRemoteService == null) {
            OLog.w(TAG, "forceCheckUpdate fail", new Object[0]);
            return;
        }
        try {
            this.mRemoteService.forceCheckUpdate();
        } catch (Throwable th) {
            OLog.e(TAG, "forceCheckUpdate", th, new Object[0]);
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public String getConfig(@NonNull String str, @NonNull String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            OLog.e(TAG, "getConfig error as param is empty", new Object[0]);
            return str3;
        }
        asyncGetRemoteService(this.mContext, false);
        if (this.mRemoteService == null) {
            if (this.mFailNamespaces.add(str)) {
                OLog.w(TAG, "getConfig wait", OfficialTabModelKey.NAMESPACE, str);
            }
        } else if (!GlobalOrange.isTaobaoPackage || GlobalOrange.isMainProcess || !this.mBlackNamespaces.contains(str)) {
            try {
                return this.mRemoteService.getConfig(str, str2, str3);
            } catch (Throwable th) {
                OLog.e(TAG, "getConfig", th, new Object[0]);
            }
        }
        return str3;
    }

    @Override // com.taobao.orange.OrangeConfig
    public Map<String, String> getConfigs(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            OLog.e(TAG, "getConfig error as param is empty", new Object[0]);
            return null;
        }
        asyncGetRemoteService(this.mContext, false);
        if (this.mRemoteService == null) {
            if (this.mFailNamespaces.add(str)) {
                OLog.w(TAG, "getConfigs wait", OfficialTabModelKey.NAMESPACE, str);
            }
        } else {
            if (GlobalOrange.isTaobaoPackage && !GlobalOrange.isMainProcess && this.mBlackNamespaces.contains(str)) {
                return null;
            }
            try {
                return this.mRemoteService.getConfigs(str);
            } catch (Throwable th) {
                OLog.e(TAG, "getConfigs", th, new Object[0]);
            }
        }
        return null;
    }

    @Override // com.taobao.orange.OrangeConfig
    public String getCustomConfig(@NonNull String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            OLog.e(TAG, "getCustomConfig error as param is empty", new Object[0]);
            return null;
        }
        asyncGetRemoteService(this.mContext, false);
        if (this.mRemoteService == null) {
            if (this.mFailNamespaces.add(str)) {
                OLog.w(TAG, "getCustomConfig wait", OfficialTabModelKey.NAMESPACE, str);
                return str2;
            }
        } else {
            if (GlobalOrange.isTaobaoPackage && !GlobalOrange.isMainProcess && this.mBlackNamespaces.contains(str)) {
                return null;
            }
            try {
                return this.mRemoteService.getCustomConfig(str, str2);
            } catch (Throwable th) {
                OLog.e(TAG, "getCustomConfig", th, new Object[0]);
            }
        }
        return str2;
    }

    public Map<String, String> getSyncConfigs(@NonNull String str, long j) {
        final Map<String, String> configs = getConfigs(str);
        if (configs == null) {
            configs = new HashMap<>();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                OLog.e(TAG, "getSyncConfigs in main thread", OfficialTabModelKey.NAMESPACE, str, "timeout", Long.valueOf(j));
            } else if (OLog.isPrintLog(0)) {
                OLog.v(TAG, "getSyncConfigs", OfficialTabModelKey.NAMESPACE, str, "timeout", Long.valueOf(j));
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            registerListener(new String[]{str}, new OConfigListener() { // from class: com.taobao.orange.OrangeConfigImpl.5
                @Override // com.taobao.orange.OConfigListener
                public void onConfigUpdate(String str2, Map<String, String> map) {
                    countDownLatch.countDown();
                    configs.putAll(OrangeConfigImpl.this.getConfigs(str2));
                }
            }, false);
            try {
                if (j > 0) {
                    countDownLatch.await(j, TimeUnit.MILLISECONDS);
                    return configs;
                }
                countDownLatch.await();
                return configs;
            } catch (InterruptedException e) {
                OLog.w(TAG, "getSyncConfigs", e, new Object[0]);
            }
        }
        return configs;
    }

    public String getSyncCustomConfig(@NonNull String str, final String str2, long j) {
        final StringBuilder sb = new StringBuilder(str2);
        getCustomConfig(str, str2);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        registerListener(new String[]{str}, new OConfigListener() { // from class: com.taobao.orange.OrangeConfigImpl.6
            @Override // com.taobao.orange.OConfigListener
            public void onConfigUpdate(String str3, Map<String, String> map) {
                countDownLatch.countDown();
                sb.setLength(0);
                sb.append(OrangeConfigImpl.this.getCustomConfig(str3, str2));
            }
        }, false);
        try {
            if (j > 0) {
                countDownLatch.await(j, TimeUnit.MILLISECONDS);
            } else {
                countDownLatch.await();
            }
        } catch (InterruptedException e) {
            OLog.w(TAG, "getSyncCustomConfig", e, new Object[0]);
        }
        return sb.toString();
    }

    @Override // com.taobao.orange.OrangeConfig
    public void init(@NonNull final Context context, @NonNull final OConfig oConfig) {
        if (context == null) {
            OLog.e(TAG, "init error as ctx is null", new Object[0]);
            return;
        }
        String packageName = context.getPackageName();
        GlobalOrange.isTaobaoPackage = !TextUtils.isEmpty(packageName) && packageName.equals(AgooConstants.TAOBAO_PACKAGE);
        GlobalOrange.isMainProcess = AndroidUtil.isMainProcess(context);
        boolean z = (context.getApplicationInfo().flags & 2) != 0;
        if (z) {
            OLog.isUseTlog = false;
        } else {
            OLog.isUseTlog = true;
        }
        OLog.i(TAG, "init", TLogEventConst.PARAM_IS_DEBUG, Boolean.valueOf(z), "isMainProcess", Boolean.valueOf(GlobalOrange.isMainProcess));
        if (TextUtils.isEmpty(oConfig.appKey) || TextUtils.isEmpty(oConfig.appVersion)) {
            OLog.e(TAG, "init error as appKey or appVersion is empty", new Object[0]);
            return;
        }
        if (this.mContext == null) {
            this.mContext = context.getApplicationContext();
        }
        GlobalOrange.context = this.mContext;
        GlobalOrange.env = OConstant.ENV.valueOf(oConfig.env);
        GlobalOrange.appKey = oConfig.appKey;
        GlobalOrange.appVersion = oConfig.appVersion;
        this.mConfig = oConfig;
        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.OrangeConfigImpl.2
            @Override // java.lang.Runnable
            public void run() {
                OrangeConfigImpl.this.initRemoteService(context, oConfig);
            }
        });
    }

    public void initRemoteService(Context context, OConfig oConfig) {
        asyncGetRemoteService(context, true);
        if (this.mRemoteService != null) {
            if (GlobalOrange.isChannelProcess && (this.mRemoteService instanceof OrangeApiServiceStub)) {
                try {
                    sendFailItems();
                    oConfig.time = 0L;
                    oConfig.channelIndexUpdate = true;
                    this.mRemoteService.init(oConfig);
                    OLog.e(TAG, "init local stub on channel process", new Object[0]);
                    trySendIndexTriggerQuery(context);
                    return;
                } catch (Throwable th) {
                    OLog.e(TAG, "int local stub failed", th.toString());
                }
            }
            try {
                sendFailItems();
                this.mRemoteService.init(oConfig);
            } catch (Throwable th2) {
                OLog.e(TAG, "asyncInit", th2, new Object[0]);
            }
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public void reInitRemoteService() {
        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.OrangeConfigImpl.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (OrangeConfigImpl.this.mContext == null || OrangeConfigImpl.this.mConfig == null || !AndroidUtil.isTaobaoChannelProcess(OrangeConfigImpl.this.mContext, true)) {
                        return;
                    }
                    boolean z = OrangeConfigImpl.this.mRemoteService instanceof OrangeApiServiceStub;
                    OrangeConfigImpl.this.mRemoteService = null;
                    OrangeConfigImpl orangeConfigImpl = OrangeConfigImpl.this;
                    orangeConfigImpl.initRemoteService(orangeConfigImpl.mContext, OrangeConfigImpl.this.mConfig);
                    if (!(OrangeConfigImpl.this.mRemoteService instanceof OrangeApiServiceStub) || OrangeConfigImpl.this.mAllListeners.size() == 0) {
                        return;
                    }
                    for (Map.Entry<String, Set<OrangeConfigListenerStub>> entry : OrangeConfigImpl.this.mAllListeners.entrySet()) {
                        for (OrangeConfigListenerStub orangeConfigListenerStub : entry.getValue()) {
                            OrangeConfigImpl.this.mRemoteService.registerListener(entry.getKey(), orangeConfigListenerStub, orangeConfigListenerStub.isAppend());
                        }
                    }
                } catch (Throwable th) {
                    OLog.e(OrangeConfigImpl.TAG, "reInitRemoteService failed", th.toString());
                }
            }
        }, ((Long) SPUtil.getFromSharePreference(GlobalOrange.context, OConstant.SYSKEY_REINIT_SERVICE_DELAY_TIME, 0L)).longValue());
    }

    public void recordAllListener(String[] strArr, OrangeConfigListenerStub orangeConfigListenerStub) {
        if (strArr == null || strArr.length == 0 || orangeConfigListenerStub == null) {
            return;
        }
        for (String str : strArr) {
            Set<OrangeConfigListenerStub> hashSet = this.mAllListeners.get(str);
            if (hashSet == null) {
                hashSet = new HashSet<>();
                this.mAllListeners.put(str, hashSet);
            }
            hashSet.add(orangeConfigListenerStub);
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public void registerListener(@NonNull String[] strArr, @NonNull OrangeConfigListener orangeConfigListener) {
        regCommonListener(strArr, orangeConfigListener, true);
    }

    public void sendFailItems() {
        if (this.mRemoteService != null) {
            try {
                OLog.i(TAG, "sendFailItems start", new Object[0]);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.mFailUserId != null) {
                    this.mRemoteService.setUserId(this.mFailUserId);
                    this.mFailUserId = null;
                }
                if (this.mFailNamespaces.size() > 0) {
                    IOrangeApiService iOrangeApiService = this.mRemoteService;
                    Set<String> set = this.mFailNamespaces;
                    iOrangeApiService.addFails((String[]) set.toArray(new String[set.size()]));
                }
                this.mFailNamespaces.clear();
                for (Map.Entry<String, Set<OrangeConfigListenerStub>> entry : this.mFailListeners.entrySet()) {
                    for (OrangeConfigListenerStub orangeConfigListenerStub : entry.getValue()) {
                        this.mRemoteService.registerListener(entry.getKey(), orangeConfigListenerStub, orangeConfigListenerStub.isAppend());
                    }
                }
                this.mFailListeners.clear();
                if (GlobalOrange.isMainProcess) {
                    for (OCandidate oCandidate : this.mFailCandidates) {
                        this.mRemoteService.addCandidate(oCandidate.getKey(), oCandidate.getClientVal(), oCandidate.getCompare());
                    }
                }
                this.mFailCandidates.clear();
                OLog.i(TAG, "sendFailItems end", OConstant.MEASURE_FILE_COST_TIME, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                OLog.e(TAG, "sendFailItems", th, new Object[0]);
            }
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public void setAppSecret(String str) {
        OLog.e(TAG, "setAppSecret api is @Deprecated, please set appSecret in init(OConfig config) api", new Object[0]);
    }

    @Override // com.taobao.orange.OrangeConfig
    public void setEnableDiffIndex(boolean z) {
        GlobalOrange.indexDiff = z ? 2 : 0;
    }

    @Override // com.taobao.orange.OrangeConfig
    public void setHosts(List<String> list) {
        OLog.e(TAG, "setHosts api is @Deprecated, please set probeHosts in init(OConfig config) api", new Object[0]);
    }

    @Override // com.taobao.orange.OrangeConfig
    public void setIndexUpdateMode(int i) {
        OLog.e(TAG, "setIndexUpdateMode api is @Deprecated, please set indexUpdateMode in init(OConfig config) api", new Object[0]);
    }

    @Override // com.taobao.orange.OrangeConfig
    public void setUserId(String str) {
        if (str == null) {
            str = "";
        }
        if (this.mRemoteService == null) {
            this.mFailUserId = str;
            return;
        }
        try {
            this.mRemoteService.setUserId(str);
        } catch (Throwable th) {
            OLog.e(TAG, "setUserId", th, new Object[0]);
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public void unregisterListener(@NonNull String[] strArr, OrangeConfigListenerV1 orangeConfigListenerV1) {
        if (strArr == null || strArr.length == 0 || orangeConfigListenerV1 == null) {
            OLog.e(TAG, "unregisterListenerV1 error as param null", new Object[0]);
            return;
        }
        if (this.mRemoteService == null) {
            OLog.w(TAG, "unregisterListenerV1 fail", new Object[0]);
            return;
        }
        try {
            for (String str : strArr) {
                this.mRemoteService.unregisterListener(str, new OrangeConfigListenerStub(orangeConfigListenerV1));
            }
        } catch (Throwable th) {
            OLog.e(TAG, "unregisterListenerV1", th, new Object[0]);
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public void registerListener(@NonNull String[] strArr, @NonNull OrangeConfigListenerV1 orangeConfigListenerV1) {
        regCommonListener(strArr, orangeConfigListenerV1, true);
    }

    @Override // com.taobao.orange.OrangeConfig
    public void registerListener(@NonNull String[] strArr, @NonNull OConfigListener oConfigListener, boolean z) {
        regCommonListener(strArr, oConfigListener, z);
    }

    public void registerListener(String[] strArr, OrangeConfigListenerStub orangeConfigListenerStub) {
        if (this.mRemoteService == null || strArr == null || strArr.length == 0 || orangeConfigListenerStub == null) {
            return;
        }
        for (String str : strArr) {
            try {
                this.mRemoteService.registerListener(str, orangeConfigListenerStub, orangeConfigListenerStub.isAppend());
            } catch (Throwable th) {
                OLog.w(TAG, "registerListener", th, new Object[0]);
            }
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public void unregisterListener(@NonNull String[] strArr, OConfigListener oConfigListener) {
        if (strArr == null || strArr.length == 0 || oConfigListener == null) {
            OLog.e(TAG, "unregisterListener error as param null", new Object[0]);
            return;
        }
        if (this.mRemoteService == null) {
            OLog.w(TAG, "unregisterListener fail", new Object[0]);
            return;
        }
        try {
            for (String str : strArr) {
                this.mRemoteService.unregisterListener(str, new OrangeConfigListenerStub(oConfigListener));
            }
        } catch (Throwable th) {
            OLog.e(TAG, "unregisterListener", th, new Object[0]);
        }
    }

    @Override // com.taobao.orange.OrangeConfig
    public void unregisterListener(@NonNull String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            OLog.e(TAG, "unregisterListeners error as namespaces is null", new Object[0]);
            return;
        }
        if (this.mRemoteService == null) {
            OLog.w(TAG, "unregisterListeners fail", new Object[0]);
            return;
        }
        try {
            for (String str : strArr) {
                this.mRemoteService.unregisterListeners(str);
            }
        } catch (Throwable th) {
            OLog.e(TAG, "unregisterListeners", th, new Object[0]);
        }
    }
}
