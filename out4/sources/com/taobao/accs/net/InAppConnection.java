package com.taobao.accs.net;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import anet.channel.SessionCenter;
import anet.channel.e;
import anet.channel.entity.ConnType;
import anet.channel.g;
import anet.channel.h;
import anet.channel.i;
import anet.channel.j;
import anet.channel.k;
import anet.channel.o;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.ConnProtocol;
import aq0.a0;
import com.aliexpress.module.launcher.biz.task.s;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.DataflowMonitorModel;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.asp.APreferencesManager;
import com.taobao.accs.base.AccsConnectStateListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.accs.data.Message;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.init.Launcher_InitAgooLifecycle;
import com.taobao.accs.ut.monitor.AccsForegroundMonitor;
import com.taobao.accs.ut.monitor.ConnectionMonitor;
import com.taobao.accs.ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.ut.monitor.TrafficsMonitor;
import com.taobao.accs.ut.statistics.MonitorStatistic;
import com.taobao.accs.ut.statistics.ReceiveMsgStat;
import com.taobao.accs.utl.ABAdapter;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.ForeBackManager;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.analysis.StageType;
import com.taobao.analysis.v3.FalcoSpanStatus;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.utils.IPCUtils;
import e3.b;
import e3.c;
import h3.d;
import java.net.URL;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import y2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class InAppConnection extends BaseConnection implements e {
    private static final int RESEND_CONNECTED_DELAY = 0;
    private static final int RESEND_DELAY = 2000;
    private static final String TAG = "InAppConn_";
    public static long lastPingTimeMill;
    private ScheduledFuture accsHeartBeatFuture;
    private Runnable accsHeartBeatTask;
    private long accsHeartbeatInterval;
    private volatile boolean connected;
    private d heartbeatWrapper;
    private volatile boolean innerConnected;
    private boolean isErrorConnectionCommitted;
    private long lastCheckConnectTimeInMill;
    private boolean mRunning;
    private Set<String> mSessionRegistered;
    private Runnable mTryStartServiceRunable;
    private i sessionListener;
    private SmartHeartbeatImpl smartHeartbeat;
    private ScheduledFuture wcTask;
    private static final Map<String, String> retryIdMap = new LinkedHashMap<String, String>() { // from class: com.taobao.accs.net.InAppConnection.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, String> entry) {
            return size() > 200;
        }
    };
    private static c sessionEventCb = new c() { // from class: com.taobao.accs.net.InAppConnection.12
        public void onEvent(k kVar, int i, b bVar) {
            if (i == 128) {
                ALog.e(InAppConnection.TAG, "ping succ", new Object[0]);
                long unused = InAppConnection.lastReceiveTimeInMill = SystemClock.elapsedRealtime();
                InAppConnection.lastPingTimeMill = 0L;
            } else if (i == 2048) {
                ALog.e(InAppConnection.TAG, "ping timeout", new Object[0]);
            }
        }
    };
    private static long onForeTimeInMill = 0;
    private static long foreOnlineTotalTimesInMill = 0;
    private static long lastOnlineTimeInMill = 0;
    private static long lastReceiveTimeInMill = 0;

    public static class Auth implements h {
        private String TAG;
        private String authUrl;
        private BaseConnection connection;
        private String host;

        public Auth(BaseConnection baseConnection, String str) {
            this.TAG = baseConnection.getTag();
            this.connection = baseConnection;
            this.host = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void startAuthRequest(final k kVar, final h.a aVar) {
            if (!ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
                if (kVar != null) {
                    kVar.close();
                }
                ALog.e(this.TAG, "current process is not allowed to startAuthRequest", new Object[0]);
                return;
            }
            this.connection.start();
            final ConnectionMonitor connectionMonitor = new ConnectionMonitor();
            connectionMonitor.startAuth();
            this.authUrl = this.connection.buildAuthUrl("https://" + this.host + "/accs/");
            if (OrangeAdapter.isChannelModeEnable()) {
                StringBuilder sb = new StringBuilder();
                String str = this.authUrl;
                sb.append(str.substring(0, str.indexOf("&21=")));
                sb.append("&21=");
                sb.append(BaseConnection.state);
                this.authUrl = sb.toString();
            }
            ALog.e(this.TAG, BaseMonitor.ALARM_POINT_AUTH, "utdid", UtilityImpl.getDeviceId(this.connection.mContext), "hash", Integer.valueOf(hashCode()), MonitorItemConstants.KEY_URL, this.authUrl);
            connectionMonitor.authUrlGenerated();
            final int i = BaseConnection.state;
            l3.c.a aVar2 = new l3.c.a();
            aVar2.g(this.authUrl);
            final l3.c cVarB = aVar2.b();
            kVar.request(cVarB, new j() { // from class: com.taobao.accs.net.InAppConnection.Auth.2
                public void onFinish(int i2, String str2, RequestStatistic requestStatistic) {
                    if (i2 < 0) {
                        ALog.e(Auth.this.TAG, "auth onFinish", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, Integer.valueOf(i2));
                        aVar.a(i2, "onFinish auth fail");
                    }
                }

                public void onResponseCode(int i2, Map<String, List<String>> map) {
                    ALog.e(Auth.this.TAG, BaseMonitor.ALARM_POINT_AUTH, "httpStatusCode", Integer.valueOf(i2));
                    if (i2 == 200) {
                        ConnectionMonitor connectionMonitor2 = connectionMonitor;
                        RequestStatistic requestStatistic = cVarB.r;
                        connectionMonitor2.authFinish(requestStatistic == null ? 0L : requestStatistic.serverRT);
                        a.a.commitStat(connectionMonitor);
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_FAKE_CONN, BaseMonitor.ALARM_POINT_AUTH, 0.0d);
                        aVar.b();
                        if (OrangeAdapter.isChannelModeEnable()) {
                            int i3 = i;
                            int i4 = BaseConnection.state;
                            if (i3 == i4 && i4 == 0 && (Auth.this.connection instanceof InAppConnection)) {
                                ((InAppConnection) Auth.this.connection).setSendBackState(true);
                            }
                        }
                        if (Auth.this.connection instanceof InAppConnection) {
                            ((InAppConnection) Auth.this.connection).startAccsHeartBeat();
                        }
                        kVar.registerEventcb(2176, InAppConnection.sessionEventCb);
                    } else {
                        aVar.a(i2, "auth fail");
                    }
                    Map<String, String> header = UtilityImpl.getHeader(map);
                    ALog.d(Auth.this.TAG, BaseMonitor.ALARM_POINT_AUTH, ProtocolConst.VAL_POSITION_HEADER, header);
                    String str2 = header.get("x-at");
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    Auth.this.connection.mConnToken = str2;
                }

                public void onDataReceive(a3.a aVar3, boolean z) {
                }
            });
        }

        public void auth(final k kVar, final h.a aVar) {
            if (!OrangeAdapter.isRegIdSwitchEnable(this.connection.mContext) || !OrangeAdapter.isRegIdNotExists(this.connection.mContext)) {
                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_REGID_DISABLE, "regId disable", 0.0d);
                startAuthRequest(kVar, aVar);
                return;
            }
            String strBuildCreateRegIdUrl = this.connection.buildCreateRegIdUrl("https://" + this.host + "/");
            l3.c.a aVar2 = new l3.c.a();
            aVar2.g(strBuildCreateRegIdUrl);
            kVar.request(aVar2.b(), new j() { // from class: com.taobao.accs.net.InAppConnection.Auth.1
                public void onFinish(int i, String str, RequestStatistic requestStatistic) {
                }

                /* JADX WARN: Code duplicated, block: B:11:0x004b  */
                /* JADX WARN: Code duplicated, block: B:14:0x0052 A[Catch: all -> 0x0045, Exception -> 0x0048, TryCatch #3 {Exception -> 0x0048, blocks: (B:4:0x0020, B:6:0x0032, B:12:0x004c, B:14:0x0052, B:15:0x005f, B:18:0x0067, B:27:0x0087, B:28:0x0088, B:30:0x008e, B:32:0x0094, B:34:0x00a2, B:39:0x00e0), top: B:51:0x0020, outer: #2 }] */
                /* JADX WARN: Code duplicated, block: B:17:0x0065  */
                /* JADX WARN: Code duplicated, block: B:21:0x0076 A[Catch: all -> 0x0082, TryCatch #1 {all -> 0x0082, blocks: (B:19:0x0068, B:21:0x0076, B:24:0x0084), top: B:48:0x0068 }] */
                /* JADX WARN: Code duplicated, block: B:48:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                public void onResponseCode(int i, Map<String, List<String>> map) {
                    String strCreateRegId;
                    ALog.e(Auth.this.TAG, "getRegId resp", "httpStatusCode", Integer.valueOf(i));
                    try {
                        if (i == 200) {
                            try {
                                Map<String, String> header = UtilityImpl.getHeader(map);
                                if (OrangeAdapter.isRegIdNotExists(Auth.this.connection.mContext)) {
                                    strCreateRegId = header.get(Constants.KEY_X_REGID);
                                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_REGID_ONLINE, "get regId by online", 0.0d);
                                } else {
                                    strCreateRegId = null;
                                }
                                if (TextUtils.isEmpty(strCreateRegId)) {
                                    strCreateRegId = UtilityImpl.createRegId();
                                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_REGID_NATIVE, "get regId by native", 0.0d);
                                }
                                if (!TextUtils.isEmpty(strCreateRegId)) {
                                    synchronized (InAppConnection.class) {
                                        try {
                                            if (OrangeAdapter.isRegIdNotExists(Auth.this.connection.mContext)) {
                                                OrangeAdapter.saveRegId(Auth.this.connection.mContext, strCreateRegId);
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                                if (!TextUtils.isEmpty(strCreateRegId) && !OrangeAdapter.isChannelModeEnable() && UtilityImpl.isMainProcess(Auth.this.connection.mContext) && UtilityImpl.isChannelProcessAlive(Auth.this.connection.mContext)) {
                                    try {
                                        ALog.e(Auth.this.TAG, "start channel service for reset regId", new Object[0]);
                                        Intent intent = new Intent(Constants.ACTION_RESET_REG_ID);
                                        intent.putExtra("regId", strCreateRegId);
                                        intent.setClassName(GlobalClientInfo.getContext().getPackageName(), AdapterUtilityImpl.channelService);
                                        IntentDispatch.dispatchIntent(GlobalClientInfo.getContext(), intent);
                                    } catch (Exception e) {
                                        ALog.e(Auth.this.TAG, "reset channel regId error", e, new Object[0]);
                                    }
                                }
                            } catch (Exception e2) {
                                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_REGID_EXCEPTION, "get regId exception: " + e2.getMessage(), 0.0d);
                                ALog.e(Auth.this.TAG, "get regId error", e2, new Object[0]);
                            }
                        } else {
                            strCreateRegId = null;
                            if (TextUtils.isEmpty(strCreateRegId)) {
                                strCreateRegId = UtilityImpl.createRegId();
                                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_REGID_NATIVE, "get regId by native", 0.0d);
                            }
                            if (!TextUtils.isEmpty(strCreateRegId)) {
                                synchronized (InAppConnection.class) {
                                    if (OrangeAdapter.isRegIdNotExists(Auth.this.connection.mContext)) {
                                        OrangeAdapter.saveRegId(Auth.this.connection.mContext, strCreateRegId);
                                    }
                                }
                            }
                            if (!TextUtils.isEmpty(strCreateRegId)) {
                                ALog.e(Auth.this.TAG, "start channel service for reset regId", new Object[0]);
                                Intent intent2 = new Intent(Constants.ACTION_RESET_REG_ID);
                                intent2.putExtra("regId", strCreateRegId);
                                intent2.setClassName(GlobalClientInfo.getContext().getPackageName(), AdapterUtilityImpl.channelService);
                                IntentDispatch.dispatchIntent(GlobalClientInfo.getContext(), intent2);
                            }
                        }
                        Auth.this.startAuthRequest(kVar, aVar);
                    } catch (Throwable th2) {
                        Auth.this.startAuthRequest(kVar, aVar);
                        throw th2;
                    }
                }

                public void onDataReceive(a3.a aVar3, boolean z) {
                }
            });
        }
    }

    public InAppConnection(Context context, int i, String str) {
        super(context, i, str);
        this.mRunning = true;
        this.accsHeartbeatInterval = 3600000L;
        this.connected = true;
        this.innerConnected = false;
        this.accsHeartBeatTask = new Runnable() { // from class: com.taobao.accs.net.InAppConnection.2
            @Override // java.lang.Runnable
            public void run() {
                ALog.d(InAppConnection.this.getTag(), "sendAccsHeartbeatMessage", new Object[0]);
                try {
                    ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, null, new JsonUtility.JsonObjectBuilder().put("dataType", "pingreq").put("timeInterval", Long.valueOf(InAppConnection.this.accsHeartbeatInterval)).build().toString().getBytes("utf-8"), UUID.randomUUID().toString());
                    accsRequest.setTarget("accs-iot");
                    accsRequest.setTargetServiceName("sal");
                    InAppConnection inAppConnection = InAppConnection.this;
                    InAppConnection.this.sendMessage(Message.buildRequest(inAppConnection.mContext, inAppConnection.getHost(null), InAppConnection.this.getTag(), InAppConnection.this.mConfig.getStoreId(), InAppConnection.this.mContext.getPackageName(), Constants.TARGET_SERVICE, accsRequest, true), true);
                } catch (Exception e) {
                    ALog.e(InAppConnection.this.getTag(), "send accs heartbeat message", e, new Object[0]);
                }
            }
        };
        this.sessionListener = new i() { // from class: com.taobao.accs.net.InAppConnection.3
            private void innerConnChanged(Context context2, boolean z) {
                if (z) {
                    anet.channel.b.v1(10000);
                    long unused = InAppConnection.lastReceiveTimeInMill = InAppConnection.lastOnlineTimeInMill = SystemClock.elapsedRealtime();
                    Collection<Message> unhandledMessages = InAppConnection.this.mMessageHandler.getUnhandledMessages();
                    List<String> upRetryServiceIds = OrangeAdapter.getUpRetryServiceIds(context2);
                    if (unhandledMessages != null && upRetryServiceIds != null && !upRetryServiceIds.isEmpty()) {
                        for (Message message : unhandledMessages) {
                            if (!message.isAck && !message.isTimeOut()) {
                                String str2 = message.serviceId;
                                if (!TextUtils.isEmpty(str2) && upRetryServiceIds.contains(str2) && !InAppConnection.retryIdMap.containsKey(message.getDataId()) && SystemClock.elapsedRealtime() - message.getSendTime() >= 3000) {
                                    InAppConnection.this.reSend(message, 0);
                                    InAppConnection.retryIdMap.put(message.getDataId(), null);
                                }
                            }
                        }
                    }
                } else {
                    long unused2 = InAppConnection.foreOnlineTotalTimesInMill = (InAppConnection.lastReceiveTimeInMill - InAppConnection.lastOnlineTimeInMill) + InAppConnection.foreOnlineTotalTimesInMill;
                    long unused3 = InAppConnection.lastReceiveTimeInMill = InAppConnection.lastOnlineTimeInMill = 0L;
                }
                if (z && UtilityImpl.isMainProcess(context2)) {
                    Launcher_InitAgooLifecycle.monitorConnected();
                }
            }

            private void onConnectionChangedImpl(Context context2, boolean z, Intent intent) {
                boolean z2;
                if (OrangeAdapter.isChannelModeEnable() && UtilityImpl.isMainProcessAlive(InAppConnection.this.mContext) && !anet.channel.b.a1()) {
                    z2 = true;
                    anet.channel.b.d3(true);
                } else {
                    z2 = false;
                }
                innerConnChanged(context2, z);
                String stringExtra = intent.getStringExtra("host");
                int intExtra = intent.getIntExtra("errorCode", -1);
                String stringExtra2 = intent.getStringExtra(Constants.KEY_ERROR_DETAIL);
                boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
                boolean booleanExtra2 = intent.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
                TaoBaseService.ConnectInfo connectInfo = z ? new TaoBaseService.ConnectInfo(stringExtra, booleanExtra, booleanExtra2) : new TaoBaseService.ConnectInfo(stringExtra, booleanExtra, booleanExtra2, intExtra, stringExtra2);
                connectInfo.connected = z;
                InAppConnection.this.notifyConnectionChanged2Main(context2, z);
                if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
                    InAppConnection.this.notifyConnectionChangedListener(connectInfo, z2);
                } else {
                    ALog.e(InAppConnection.this.getTag(), "onConnectionChanged not allow to notify", new Object[0]);
                    SessionCenter.getInstance(InAppConnection.this.mConfig.getAppKey()).unregisterAccsSessionListener(InAppConnection.this.sessionListener);
                }
            }

            public void onConnectionChanged(Intent intent) {
                if (intent == null) {
                    ALog.e(InAppConnection.this.getTag(), "onConnectionChanged", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "null");
                    return;
                }
                Context context2 = GlobalClientInfo.getContext();
                boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
                String stringExtra = intent.getStringExtra("host");
                ALog.e(InAppConnection.this.getTag(), "onConnectionChanged", "currentHost", "https://" + InAppConnection.this.mConfig.getInappHost(), "changeHost", stringExtra, CommonConstant.ReqAccessTokenParam.STATE_LABEL, Boolean.valueOf(booleanExtra), StageType.PROCESS, IPCUtils.getCurrentProcessName(), "hash", Integer.valueOf(InAppConnection.this.hashCode()));
                if (("https://" + InAppConnection.this.mConfig.getInappHost()).equals(stringExtra)) {
                    InAppConnection inAppConnection = InAppConnection.this;
                    inAppConnection.innerConnected = inAppConnection.connected = booleanExtra;
                    HeartbeatManager.getInstance(context2).set();
                    InAppConnection.this.monitorFakeConn();
                    InAppConnection.this.monitorWrongConn(booleanExtra);
                    onConnectionChangedImpl(context2, booleanExtra, intent);
                }
            }
        };
        this.isErrorConnectionCommitted = false;
        this.wcTask = null;
        this.mTryStartServiceRunable = new Runnable() { // from class: com.taobao.accs.net.InAppConnection.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InAppConnection inAppConnection = InAppConnection.this;
                    if (inAppConnection.mContext != null && !TextUtils.isEmpty(inAppConnection.getAppkey())) {
                        ALog.i(InAppConnection.this.getTag(), "mTryStartServiceRunable bindapp", new Object[0]);
                        InAppConnection.this.startChannelService();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        this.mSessionRegistered = Collections.synchronizedSet(new HashSet());
        this.heartbeatWrapper = new d() { // from class: com.taobao.accs.net.InAppConnection.11
            public void reSchedule() {
            }

            public void start(k kVar) {
                if (InAppConnection.this.smartHeartbeat != null) {
                    InAppConnection.this.smartHeartbeat.start(kVar);
                }
            }

            public void stop() {
                if (InAppConnection.this.smartHeartbeat != null) {
                    InAppConnection.this.smartHeartbeat.stop();
                }
            }
        };
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(this.mTryStartServiceRunable, 120000L, TimeUnit.MILLISECONDS);
    }

    private boolean checkCurProcessIsAllowed2SendMessage(Message message, boolean z) {
        if (!ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
            if (UtilityImpl.isChannelProcess(this.mContext)) {
                ALog.e(getTag(), "send in main", new Object[0]);
                Intent intent = new Intent(Constants.ACTION_SENDMESSAGE_INMAIN);
                intent.setClassName(this.mContext.getPackageName(), AdapterUtilityImpl.msgService);
                intent.putExtra("m", message);
                intent.putExtra("c", z);
                IntentDispatch.dispatchIntent(this.mContext, intent);
                return false;
            }
            if (UtilityImpl.isMainProcess(this.mContext)) {
                ConnectionServiceManager connectionServiceManager = ConnectionServiceManager.getInstance();
                if (!connectionServiceManager.isProxyConnection() && connectionServiceManager.isAllWeather()) {
                    ALog.e(getTag(), "force-proxy conn", new Object[0]);
                    connectionServiceManager.onChannelConnectionChanged(true);
                }
                try {
                    ALog.e(getTag(), "send in channel", new Object[0]);
                    connectionServiceManager.getConnectionWrapper().send(message, z);
                    return false;
                } catch (IPCException unused) {
                    ALog.e(getTag(), "not running or msg null! " + this.mRunning, new Object[0]);
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void monitorFakeConn() {
        if (this.connected || BaseConnection.state != 1 || !UtilityImpl.isNetworkConnected(this.mContext) || lastPingTimeMill <= 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - lastPingTimeMill;
        if (jElapsedRealtime < Constants.TIMEOUT_PING || jElapsedRealtime > 11000) {
            return;
        }
        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_FAKE_CONN, MonitorItemConstants.WS_MONITOR_TITLE_CONN.concat(ConnectionServiceManager.getInstance().isAllWeather() ? "_aw" : ""), 0.0d);
        ALog.e(getTag(), "fake connection", "isAllWeather", Boolean.valueOf(ConnectionServiceManager.getInstance().isAllWeather()));
    }

    private void monitorForegroundOnline(boolean z) {
        if (z) {
            onForeTimeInMill = SystemClock.elapsedRealtime();
            long j = this.innerConnected ? onForeTimeInMill : 0L;
            lastOnlineTimeInMill = j;
            lastReceiveTimeInMill = j;
            return;
        }
        if (onForeTimeInMill > 0) {
            foreOnlineTotalTimesInMill = (lastReceiveTimeInMill - lastOnlineTimeInMill) + foreOnlineTotalTimesInMill;
            AccsForegroundMonitor accsForegroundMonitor = new AccsForegroundMonitor();
            accsForegroundMonitor.aliveTime = SystemClock.elapsedRealtime() - onForeTimeInMill;
            accsForegroundMonitor.onlineTime = foreOnlineTotalTimesInMill;
            a.a.commitStat(accsForegroundMonitor);
            onForeTimeInMill = 0L;
            foreOnlineTotalTimesInMill = 0L;
            lastOnlineTimeInMill = 0L;
            lastReceiveTimeInMill = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void monitorWrongConn(boolean z) {
        if (this.isErrorConnectionCommitted) {
            return;
        }
        if (!z) {
            try {
                if (ForeBackManager.getManager().getState() != 0) {
                    if (UtilityImpl.isNetworkConnected(GlobalClientInfo.getContext())) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (this.lastCheckConnectTimeInMill == 0) {
                            this.lastCheckConnectTimeInMill = jElapsedRealtime;
                            this.wcTask = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (!InAppConnection.this.mRunning || InAppConnection.this.isConnected() || InAppConnection.this.lastCheckConnectTimeInMill <= 0 || SystemClock.elapsedRealtime() - InAppConnection.this.lastCheckConnectTimeInMill <= 12000) {
                                        return;
                                    }
                                    ALog.e(InAppConnection.TAG, "connection error ", new Object[0]);
                                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_FAKE_CONN, BaseMonitor.ARG_NET_FINE_NO_CONNECT, 0.0d);
                                    InAppConnection.this.isErrorConnectionCommitted = true;
                                }
                            }, 10L, TimeUnit.SECONDS);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } catch (Exception e) {
                ALog.e(getTag(), "monitorWrongConn error", e, new Object[0]);
                return;
            }
        }
        this.lastCheckConnectTimeInMill = 0L;
        ScheduledFuture scheduledFuture = this.wcTask;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.wcTask = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyConnectionChanged2Main(Context context, boolean z) {
        if (UtilityImpl.isChannelProcess(context) && UtilityImpl.isMainProcessAlive(context)) {
            ALog.e(getTag(), "notifyConnectionChanged2Main", new Object[0]);
            Intent intent = new Intent(Constants.ACTION_CHANNEL_CONNECTION_CHANGED);
            intent.setClassName(context.getPackageName(), AdapterUtilityImpl.msgService);
            intent.putExtra("c", z);
            IntentDispatch.dispatchIntent(context, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyConnectionChangedListener(TaoBaseService.ConnectInfo connectInfo, boolean z) {
        for (AccsConnectStateListener accsConnectStateListener : getAccsConnectStateListenerArrayList()) {
            try {
                if (connectInfo.connected) {
                    accsConnectStateListener.onConnected(connectInfo);
                } else {
                    accsConnectStateListener.onDisconnected(connectInfo);
                }
            } catch (Exception e) {
                ALog.e(getTag(), "onConnectionChanged callback error", e, new Object[0]);
            }
        }
        if (z) {
            ALog.d(TAG, "handBroadCastMsg ACTION_CONNECT_INFO in sessionListener", connectInfo);
            Intent intent = new Intent(Constants.ACTION_CONNECT_INFO);
            intent.setPackage(this.mContext.getPackageName());
            intent.putExtra(Constants.KEY_CONNECT_INFO, connectInfo);
            this.mContext.sendBroadcast(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startAccsHeartBeat() {
        if (this.mConfig.isAccsHeartbeatEnable()) {
            ALog.e(getTag(), "startAccsHeartBeat", new Object[0]);
            ScheduledFuture scheduledFuture = this.accsHeartBeatFuture;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            ScheduledThreadPoolExecutor scheduledExecutor = ThreadPoolExecutorFactory.getScheduledExecutor();
            Runnable runnable = this.accsHeartBeatTask;
            long j = this.accsHeartbeatInterval;
            this.accsHeartBeatFuture = scheduledExecutor.scheduleAtFixedRate(runnable, j, j, TimeUnit.MILLISECONDS);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public boolean cancel(String str) {
        if (str == null) {
            return false;
        }
        ScheduledFuture<?> scheduledFuture = this.mMessageHandler.reqTasks.get(str);
        boolean zCancel = scheduledFuture != null ? scheduledFuture.cancel(false) : false;
        if (zCancel) {
            ALog.e(getTag(), FalcoSpanStatus.CANCEL, "customDataId", str);
        }
        return zCancel;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void close() {
        ALog.e(getTag(), DataflowMonitorModel.METHOD_NAME_CLOSE, new Object[0]);
        try {
            if (ConnectionServiceManager.getInstance().isEnabled(this.mContext)) {
                SessionCenter.getInstance(this.mConfig.getAppKey()).unregisterAccsSessionListener(this.sessionListener);
            }
        } catch (Exception e) {
            ALog.e(getTag(), "close error", e, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public int getChannelState() {
        return 1;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public String getTag() {
        return TAG + this.mConfigTag;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void initAwcn(Context context) {
        boolean z;
        try {
            if (this.mAwcnInited) {
                return;
            }
            super.initAwcn(context);
            if (OrangeAdapter.isChannelModeEnable() && !UtilityImpl.isMainProcessAlive(context)) {
                anet.channel.b.d3(false);
            }
            ALog.e(getTag(), "register accs session listener", new Object[0]);
            SessionCenter.getInstance(this.mConfig.getAppKey()).registerAccsSessionListener(this.sessionListener);
            String inappHost = this.mConfig.getInappHost();
            if (isKeepAlive() && this.mConfig.isKeepalive()) {
                z = true;
            } else {
                ALog.d(getTag(), "initAwcn close keepalive", new Object[0]);
                z = false;
            }
            anet.channel.b.w1(OrangeAdapter.isInAppBgForbiddenConnect());
            registerSessionInfo(SessionCenter.getInstance(this.mConfig.getAppKey()), inappHost, z);
            this.mAwcnInited = true;
            ALog.e(getTag(), "initAwcn success!", new Object[0]);
        } catch (Throwable th) {
            ALog.e(getTag(), "initAwcn", th, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public boolean isAlive() {
        return this.mRunning;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public boolean isConnected() {
        ALog.e(TAG, "isConnected", CommonConstant.ReqAccessTokenParam.STATE_LABEL, Boolean.valueOf(this.connected));
        return this.connected;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void notifyNetWorkChange(String str) {
        this.mTimeoutMsgNum = 0;
    }

    public void onDataReceive(final TnetSpdySession tnetSpdySession, final byte[] bArr, final int i, final int i2) {
        SmartHeartbeatImpl smartHeartbeatImpl;
        if (ALog.isPrintLog(ALog.Level.E)) {
            ALog.e(getTag(), "onDataReceive", "type", Integer.valueOf(i2), "dataid", Integer.valueOf(i));
        }
        if (ABAdapter.isFeatureOpened(Constants.AB.KEY_ACCS_HEARTBEAT) && (smartHeartbeatImpl = this.smartHeartbeat) != null) {
            smartHeartbeatImpl.reSchedule();
        }
        lastReceiveTimeInMill = SystemClock.elapsedRealtime();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.8
            @Override // java.lang.Runnable
            public void run() {
                if (i2 != 200) {
                    ALog.e(InAppConnection.this.getTag(), "drop frame len:" + bArr.length + " frameType" + i2, new Object[0]);
                    return;
                }
                try {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    ALog.e(InAppConnection.this.getTag(), "onDataScheduled", "dataid", Integer.valueOf(i));
                    InAppConnection.this.mMessageHandler.onMessage(bArr, tnetSpdySession.getHost(), jCurrentTimeMillis);
                    ReceiveMsgStat receiveMsgStat = InAppConnection.this.mMessageHandler.getReceiveMsgStat();
                    if (receiveMsgStat != null) {
                        receiveMsgStat.receiveDate = String.valueOf(jCurrentTimeMillis2);
                        receiveMsgStat.messageType = InAppConnection.this.mConnectionType == 0 ? "service" : "inapp";
                        receiveMsgStat.commitUT();
                    }
                } catch (Throwable th) {
                    ALog.e(InAppConnection.this.getTag(), "onDataReceive ", th, new Object[0]);
                    UTMini.getInstance().commitEvent(66001, "DATA_RECEIVE", UtilityImpl.getStackMsg(th));
                }
            }
        });
    }

    public void onException(final int i, final int i2, final boolean z, String str) {
        String tag = getTag();
        StringBuilder sbB = s.b(i2, "errorId:", "detail:", str, " dataId:");
        sbB.append(i);
        sbB.append(" needRetry:");
        sbB.append(z);
        ALog.e(tag, sbB.toString(), new Object[0]);
        ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.9
            @Override // java.lang.Runnable
            public void run() {
                Message.Id next;
                Message messageRemoveUnhandledMessage;
                int i3 = i;
                if (i3 > 0) {
                    Message.Id id = new Message.Id(i3, "");
                    Iterator<Message.Id> it = InAppConnection.this.mMessageHandler.getUnhandledMessageIds().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!next.equals(id));
                    if (next != null && (messageRemoveUnhandledMessage = InAppConnection.this.mMessageHandler.removeUnhandledMessage(next.getDataId())) != null) {
                        if (z) {
                            if (!InAppConnection.this.reSend(messageRemoveUnhandledMessage, 2000)) {
                                InAppConnection.this.mMessageHandler.onResult(messageRemoveUnhandledMessage, i2);
                            }
                            if (messageRemoveUnhandledMessage.getNetPermanceMonitor() != null) {
                                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "total_tnet", 0.0d);
                            }
                        } else {
                            InAppConnection.this.mMessageHandler.onResult(messageRemoveUnhandledMessage, i2);
                        }
                    }
                }
                int i4 = i;
                if (i4 >= 0 || !z) {
                    return;
                }
                InAppConnection.this.reSendAck(i4);
            }
        });
    }

    public void onReceiveAccsHeartbeatResp(JSONObject jSONObject) {
        if (jSONObject == null) {
            ALog.e(getTag(), "onReceiveAccsHeartbeatResp response data is null", new Object[0]);
            return;
        }
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.i(getTag(), "onReceiveAccsHeartbeatResp", "data", jSONObject);
        }
        try {
            int i = jSONObject.getInt("timeInterval");
            if (i == -1) {
                ScheduledFuture scheduledFuture = this.accsHeartBeatFuture;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    return;
                }
                return;
            }
            long j = i * 1000;
            if (this.accsHeartbeatInterval != j) {
                if (i == 0) {
                    j = 3600000;
                }
                this.accsHeartbeatInterval = j;
                ScheduledFuture scheduledFuture2 = this.accsHeartBeatFuture;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(true);
                }
                ScheduledThreadPoolExecutor scheduledExecutor = ThreadPoolExecutorFactory.getScheduledExecutor();
                Runnable runnable = this.accsHeartBeatTask;
                long j2 = this.accsHeartbeatInterval;
                this.accsHeartBeatFuture = scheduledExecutor.scheduleAtFixedRate(runnable, j2, j2, TimeUnit.MILLISECONDS);
            }
        } catch (JSONException e) {
            ALog.e(getTag(), "onReceiveAccsHeartbeatResp", "e", e.getMessage());
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void onTimeOut(String str, boolean z, String str2) {
        k kVar;
        try {
            Message messageRemoveUnhandledMessage = this.mMessageHandler.removeUnhandledMessage(str);
            if (messageRemoveUnhandledMessage == null || messageRemoveUnhandledMessage.host == null || (kVar = AccsSessionCenter.get(SessionCenter.getInstance(this.mConfig.getAppKey()), messageRemoveUnhandledMessage.host.toString(), 0L)) == null) {
                return;
            }
            if (!z) {
                kVar.ping(true);
            } else {
                ALog.e(getTag(), "close session by time out", new Object[0]);
                kVar.close(true);
            }
        } catch (Exception e) {
            ALog.e(getTag(), "onTimeOut", e, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void ping(boolean z, boolean z2) {
        ThreadPoolExecutorFactory.getSendScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.7
            @Override // java.lang.Runnable
            public void run() {
                if (InAppConnection.this.mAwcnInited) {
                    try {
                        String inappHost = ABAdapter.isFeatureOpened(Constants.AB.KEY_INAPP_PING) ? InAppConnection.this.mConfig.getInappHost() : InAppConnection.this.getHost(null);
                        InAppConnection inAppConnection = InAppConnection.this;
                        inAppConnection.registerSessionInfo(SessionCenter.getInstance(inAppConnection.mConfig.getAppKey()), inappHost, InAppConnection.this.mConfig.isKeepalive());
                        k kVar = AccsSessionCenter.get(SessionCenter.getInstance(InAppConnection.this.mConfig.getAppKey()), InAppConnection.this.getHost(null), ConnType.TypeLevel.SPDY, 0L);
                        if (kVar != null) {
                            ALog.e(InAppConnection.this.getTag(), "try session ping", new Object[0]);
                            int pingTimeout = InAppConnection.this.mConfig.getPingTimeout();
                            if (pingTimeout > 0) {
                                kVar.ping(true, pingTimeout);
                            } else {
                                kVar.ping(true);
                            }
                        }
                    } catch (Exception e) {
                        ALog.e(InAppConnection.this.getTag(), "ping error", e, new Object[0]);
                    }
                }
            }
        });
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void reConnect() {
        try {
            if (isConnected()) {
                k kVar = AccsSessionCenter.get(SessionCenter.getInstance(this.mConfig.getAppKey()), getHost(null), 0L);
                ALog.e(getTag(), "reConnecting", "appkey", this.mConfig.getAppKey(), "host", this.mConfig.getInappHost(), "session", kVar);
                if (kVar != null) {
                    anet.channel.b.v1(0);
                    kVar.close(true);
                }
            }
        } catch (Exception e) {
            ALog.e(getTag(), "reConnect error", e, new Object[0]);
        }
    }

    public void registerSessionInfo(SessionCenter sessionCenter, String str, boolean z) {
        if (!ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
            ALog.e(getTag(), "current process is not allowed to connect", new Object[0]);
            return;
        }
        if (this.mSessionRegistered.contains(str)) {
            return;
        }
        if (!OrangeAdapter.useAccsHeartBeat()) {
            this.smartHeartbeat = null;
        } else if (this.smartHeartbeat == null) {
            this.smartHeartbeat = new SmartHeartbeatImpl(this, BaseConnection.state);
        }
        sessionCenter.registerSessionInfo(o.b(str, z, true, new Auth(this, str), ABAdapter.isFeatureOpened(Constants.AB.KEY_ACCS_HEARTBEAT) ? this.heartbeatWrapper : this.smartHeartbeat, this));
        sessionCenter.registerPublicKey(str, this.mConfig.getInappPubKey());
        this.mSessionRegistered.add(str);
        ALog.i(getTag(), "registerSessionInfo", "host", str);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void sendMessage(final Message message, boolean z) {
        if (checkCurProcessIsAllowed2SendMessage(message, z)) {
            if (!this.mRunning || message == null) {
                ALog.e(getTag(), "not running or msg null! " + this.mRunning, new Object[0]);
                return;
            }
            start();
            try {
                if (ThreadPoolExecutorFactory.getSendScheduledExecutor().getQueue().size() > 1000) {
                    throw new RejectedExecutionException("accs");
                }
                if (ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(message.serviceId)) {
                    ALog.e(getTag(), "sendMessage schedule", Constants.KEY_DATA_ID, message.getDataId());
                }
                ScheduledFuture<?> scheduledFutureSchedule = ThreadPoolExecutorFactory.getSendScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.5
                    /* JADX WARN: Code duplicated, block: B:93:0x027c  */
                    /* JADX WARN: Code duplicated, block: B:97:0x0290  */
                    /* JADX WARN: Code duplicated, block: B:99:0x02a1  */
                    @Override // java.lang.Runnable
                    public void run() throws Exception {
                        char c;
                        char c2;
                        String string;
                        char c3;
                        boolean z2;
                        Message message2;
                        if (message.getNetPermanceMonitor() != null) {
                            message.getNetPermanceMonitor().onTakeFromQueue();
                        }
                        int type = message.getType();
                        try {
                            if (ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(message.serviceId)) {
                                c = 3;
                                try {
                                    c2 = 2;
                                    ALog.e(InAppConnection.this.getTag(), "sendMessage start", Constants.KEY_DATA_ID, message.getDataId(), "type", Message.MsgType.name(type));
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, message.serviceId, "", InAppConnection.this.mConnectionType + th.toString());
                                        ALog.e(InAppConnection.this.getTag(), "sendMessage", th, new Object[0]);
                                        String tag = InAppConnection.this.getTag();
                                        String dataId = message.getDataId();
                                        Object[] objArr = new Object[4];
                                        objArr[0] = Constants.KEY_DATA_ID;
                                        objArr[1] = dataId;
                                        objArr[2] = com.huawei.hms.support.feature.result.CommonConstant.KEY_STATUS;
                                        objArr[c] = Boolean.TRUE;
                                        ALog.e(tag, "sendMessage end", objArr);
                                        return;
                                    } catch (Throwable th2) {
                                        String tag2 = InAppConnection.this.getTag();
                                        String dataId2 = message.getDataId();
                                        Object[] objArr2 = new Object[4];
                                        objArr2[0] = Constants.KEY_DATA_ID;
                                        objArr2[1] = dataId2;
                                        objArr2[2] = com.huawei.hms.support.feature.result.CommonConstant.KEY_STATUS;
                                        objArr2[c] = Boolean.TRUE;
                                        ALog.e(tag2, "sendMessage end", objArr2);
                                        throw th2;
                                    }
                                }
                            } else {
                                c = 3;
                                c2 = 2;
                            }
                            String throwsException = null;
                            try {
                                if (type == 1) {
                                    try {
                                        Message message3 = message;
                                        if (message3.host == null) {
                                            InAppConnection.this.mMessageHandler.onResult(message3, -5);
                                            c3 = 0;
                                        } else {
                                            SessionCenter sessionCenter = SessionCenter.getInstance(InAppConnection.this.mConfig.getAppKey());
                                            try {
                                                InAppConnection.this.registerSessionInfo(sessionCenter, message.host.getHost(), InAppConnection.this.mConfig.isKeepalive());
                                                try {
                                                    throwsException = AccsSessionCenter.getThrowsException(sessionCenter, message.host.toString(), ConnType.TypeLevel.SPDY, OrangeAdapter.getConnectTimeout(InAppConnection.this.mContext));
                                                    string = null;
                                                } catch (Exception e) {
                                                    ALog.e(InAppConnection.this.getTag(), "get session null", e, new Object[0]);
                                                    string = e.toString();
                                                }
                                                if (throwsException != null) {
                                                    Message message4 = message;
                                                    InAppConnection inAppConnection = InAppConnection.this;
                                                    byte[] bArrBuild = message4.build(inAppConnection.mContext, inAppConnection.mConnectionType, Boolean.valueOf(BaseConnection.state == 1));
                                                    if ("accs".equals(message.serviceId) || Constants.IMPAAS.equals(message.serviceId) || message.isForeBgMessage()) {
                                                        String tag3 = InAppConnection.this.getTag();
                                                        String dataId3 = message.getDataId();
                                                        Message message5 = message;
                                                        Integer num = message5.command;
                                                        URL url = message5.host;
                                                        Integer numValueOf = Integer.valueOf(bArrBuild == null ? 0 : bArrBuild.length);
                                                        c3 = 0;
                                                        try {
                                                            String str = InAppConnection.this.mUtdid;
                                                            Object[] objArr3 = new Object[10];
                                                            objArr3[0] = Constants.KEY_DATA_ID;
                                                            objArr3[1] = dataId3;
                                                            objArr3[c2] = Constants.KEY_COMMAND;
                                                            objArr3[c] = num;
                                                            objArr3[4] = "host";
                                                            objArr3[5] = url;
                                                            objArr3[6] = "len";
                                                            objArr3[7] = numValueOf;
                                                            objArr3[8] = "utdid";
                                                            objArr3[9] = str;
                                                            ALog.e(tag3, "sendMessage", objArr3);
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, message.serviceId, "", InAppConnection.this.mConnectionType + th.toString());
                                                            ALog.e(InAppConnection.this.getTag(), "sendMessage", th, new Object[0]);
                                                            String tag4 = InAppConnection.this.getTag();
                                                            String dataId4 = message.getDataId();
                                                            Object[] objArr4 = new Object[4];
                                                            objArr4[0] = Constants.KEY_DATA_ID;
                                                            objArr4[1] = dataId4;
                                                            objArr4[2] = com.huawei.hms.support.feature.result.CommonConstant.KEY_STATUS;
                                                            objArr4[c] = Boolean.TRUE;
                                                            ALog.e(tag4, "sendMessage end", objArr4);
                                                            return;
                                                        }
                                                    } else {
                                                        c3 = 0;
                                                    }
                                                    message.setSendTime(SystemClock.elapsedRealtime());
                                                    Objects.requireNonNull(bArrBuild);
                                                    if (bArrBuild.length <= 49152 || message.command.intValue() == 102) {
                                                        InAppConnection.this.mMessageHandler.onSend(message);
                                                        Message message6 = message;
                                                        int id = message6.isAck ? -message6.getMsgId().getId() : message6.getMsgId().getId();
                                                        if (message.isAck) {
                                                            InAppConnection.this.mAckMessage.put(Integer.valueOf(id), message);
                                                        }
                                                        throwsException.sendCustomFrame(id, bArrBuild, 200);
                                                        if (OrangeAdapter.normalChangesEnabled() && message.isForeBgMessage()) {
                                                            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_FORE_BG, message.getTarget(), 0.0d);
                                                        }
                                                        if (message.getNetPermanceMonitor() != null) {
                                                            message.getNetPermanceMonitor().onSendData();
                                                            message.getNetPermanceMonitor().setServiceType(IPCUtils.getCurrentProcessName());
                                                        }
                                                        InAppConnection.this.setTimeOut(message.getDataId(), InAppConnection.this.mConfig.isQuickReconnect(), message.timeout);
                                                        InAppConnection.this.mMessageHandler.addTrafficsInfo(new TrafficsMonitor.TrafficInfo(message.serviceId, g.m(), message.host.toString(), bArrBuild.length));
                                                    } else {
                                                        InAppConnection.this.mMessageHandler.onResult(message, -4);
                                                    }
                                                    z2 = true;
                                                } else {
                                                    c3 = 0;
                                                    z2 = false;
                                                }
                                                throwsException = string;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, message.serviceId, "", InAppConnection.this.mConnectionType + th.toString());
                                                ALog.e(InAppConnection.this.getTag(), "sendMessage", th, new Object[0]);
                                                String tag5 = InAppConnection.this.getTag();
                                                String dataId5 = message.getDataId();
                                                Object[] objArr5 = new Object[4];
                                                objArr5[0] = Constants.KEY_DATA_ID;
                                                objArr5[1] = dataId5;
                                                objArr5[2] = com.huawei.hms.support.feature.result.CommonConstant.KEY_STATUS;
                                                objArr5[c] = Boolean.TRUE;
                                                ALog.e(tag5, "sendMessage end", objArr5);
                                                return;
                                            }
                                        }
                                        if (!z2) {
                                            if (message.isTimeOut() || !InAppConnection.this.reSend(message, 2000)) {
                                                InAppConnection.this.mMessageHandler.onResult(message, -11);
                                                String str2 = message.serviceId;
                                                if (throwsException == null) {
                                                    throwsException = "conn time out";
                                                }
                                                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.COUNT_SESSION_ERROR, str2, throwsException, String.valueOf(-11));
                                            }
                                            message2 = message;
                                            if (message2.retryTimes == 1 && message2.getNetPermanceMonitor() != null) {
                                                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "total_accs", 0.0d);
                                            }
                                        }
                                        String tag6 = InAppConnection.this.getTag();
                                        String dataId6 = message.getDataId();
                                        Boolean boolValueOf = Boolean.valueOf(z2);
                                        Object[] objArr6 = new Object[4];
                                        objArr6[c3] = Constants.KEY_DATA_ID;
                                        objArr6[1] = dataId6;
                                        objArr6[2] = com.huawei.hms.support.feature.result.CommonConstant.KEY_STATUS;
                                        objArr6[c] = boolValueOf;
                                        ALog.e(tag6, "sendMessage end", objArr6);
                                    } catch (Throwable th5) {
                                        th = th5;
                                    }
                                } else {
                                    c3 = 0;
                                    ALog.e(InAppConnection.this.getTag(), "sendMessage skip", "type", Message.MsgType.name(type));
                                }
                                z2 = true;
                                if (!z2) {
                                    if (message.isTimeOut()) {
                                        InAppConnection.this.mMessageHandler.onResult(message, -11);
                                        String str3 = message.serviceId;
                                        if (throwsException == null) {
                                            throwsException = "conn time out";
                                        }
                                        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.COUNT_SESSION_ERROR, str3, throwsException, String.valueOf(-11));
                                    } else {
                                        InAppConnection.this.mMessageHandler.onResult(message, -11);
                                        String str4 = message.serviceId;
                                        if (throwsException == null) {
                                            throwsException = "conn time out";
                                        }
                                        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.COUNT_SESSION_ERROR, str4, throwsException, String.valueOf(-11));
                                    }
                                    message2 = message;
                                    if (message2.retryTimes == 1) {
                                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "total_accs", 0.0d);
                                    }
                                }
                                String tag7 = InAppConnection.this.getTag();
                                String dataId7 = message.getDataId();
                                Boolean boolValueOf2 = Boolean.valueOf(z2);
                                Object[] objArr7 = new Object[4];
                                objArr7[c3] = Constants.KEY_DATA_ID;
                                objArr7[1] = dataId7;
                                objArr7[2] = com.huawei.hms.support.feature.result.CommonConstant.KEY_STATUS;
                                objArr7[c] = boolValueOf2;
                                ALog.e(tag7, "sendMessage end", objArr7);
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            c = 3;
                        }
                    }
                }, message.delyTime, TimeUnit.MILLISECONDS);
                if (message.getType() == 1 && message.cunstomDataId != null) {
                    if (message.isControlFrame() && cancel(message.cunstomDataId)) {
                        this.mMessageHandler.cancelControlMessage(message);
                    }
                    this.mMessageHandler.reqTasks.put(message.cunstomDataId, scheduledFutureSchedule);
                }
                NetPerformanceMonitor netPermanceMonitor = message.getNetPermanceMonitor();
                if (netPermanceMonitor != null) {
                    netPermanceMonitor.setConnType(this.mConnectionType);
                    netPermanceMonitor.onEnterQueueData();
                }
            } catch (RejectedExecutionException unused) {
                this.mMessageHandler.onResult(message, ErrorCode.MESSAGE_QUEUE_FULL);
                ALog.e(getTag(), "send queue full count:" + ThreadPoolExecutorFactory.getSendScheduledExecutor().getQueue().size(), new Object[0]);
            } catch (Throwable th) {
                this.mMessageHandler.onResult(message, -8);
                ALog.e(getTag(), "send error", th, new Object[0]);
            }
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void setForeBackState(int i) {
        ALog.e(getTag(), "setForeBackStateInApp", CommonConstant.ReqAccessTokenParam.STATE_LABEL, Integer.valueOf(i), "smartHeartbeat", Boolean.valueOf(this.smartHeartbeat != null));
        super.setForeBackState(i);
        SmartHeartbeatImpl smartHeartbeatImpl = this.smartHeartbeat;
        if (smartHeartbeatImpl != null) {
            smartHeartbeatImpl.setState(i);
        }
        setSendBackState(i == 0);
        monitorForegroundOnline(i == 1);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void setTimeOut(final String str, final boolean z, long j) {
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.6
            @Override // java.lang.Runnable
            public void run() {
                Message unhandledMessage = InAppConnection.this.mMessageHandler.getUnhandledMessage(str);
                if (unhandledMessage != null) {
                    InAppConnection.this.mMessageHandler.onResult(unhandledMessage, -9);
                    InAppConnection.this.onTimeOut(str, z, "receive data time out");
                    ALog.e(InAppConnection.this.getTag(), a0.b(new StringBuilder(), str, "-> receive data time out!"), new Object[0]);
                }
            }
        }, j, TimeUnit.MILLISECONDS);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void shutdown() {
        ALog.e(getTag(), "shut down", new Object[0]);
        this.mRunning = false;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public synchronized void start() {
        ALog.e(getTag(), Constants.KEY_START, new Object[0]);
        if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
            this.mRunning = true;
            initAwcn(this.mContext);
        }
    }

    public void unRegisterSessionInfo() {
        String inappHost = this.mConfig.getInappHost();
        SessionCenter sessionCenter = SessionCenter.getInstance(this.mConfig.getAppKey());
        if (sessionCenter == null) {
            ALog.w(getTag(), "updateConfig not need update", new Object[0]);
            return;
        }
        sessionCenter.unregisterSessionInfo(inappHost);
        ALog.w(getTag(), "updateConfig unregisterSessionInfo", "host", inappHost);
        if (this.mSessionRegistered.contains(inappHost)) {
            this.mSessionRegistered.remove(inappHost);
            ALog.w(getTag(), "updateConfig removeSessionRegistered", "oldHost", inappHost);
        }
    }

    public void updateConfig(AccsClientConfig accsClientConfig) {
        boolean z = true;
        if (accsClientConfig == null) {
            ALog.i(getTag(), "updateConfig null", new Object[0]);
            return;
        }
        if (accsClientConfig.equals(this.mConfig)) {
            ALog.w(getTag(), "updateConfig not any changed", new Object[0]);
            return;
        }
        if (!AdapterUtilityImpl.isTaobao(this.mContext)) {
            boolean zIsRegidEnable = accsClientConfig.isRegidEnable();
            boolean zIsChannelModeEnable = accsClientConfig.isChannelModeEnable();
            ALog.e(TAG, "updateAppConfig", "regidEnable", Boolean.valueOf(zIsRegidEnable), "channelModeEnable", Boolean.valueOf(zIsChannelModeEnable));
            APreferencesManager.getSharedPreferences(this.mContext, Constants.SP_FILE_NAME, 4).edit().putBoolean(Constants.SP_KEY_REG_ID_ENABLE, zIsRegidEnable).putBoolean(Constants.SP_KEY_GLOBAL_CHANNEL_ENABLE, zIsChannelModeEnable).apply();
        }
        if (!this.mAwcnInited) {
            if (OrangeAdapter.isChannelModeEnable() || UtilityImpl.isMainProcess(this.mContext)) {
                this.mConfig = accsClientConfig;
                initAwcn(this.mContext);
                return;
            }
            return;
        }
        try {
            ALog.w(getTag(), "updateConfig", "old", this.mConfig, "new", accsClientConfig);
            String inappHost = accsClientConfig.getInappHost();
            SessionCenter sessionCenter = SessionCenter.getInstance(this.mConfig.getAppKey());
            if (sessionCenter == null) {
                ALog.w(getTag(), "updateConfig not need update", new Object[0]);
                return;
            }
            unRegisterSessionInfo();
            this.mConfig = accsClientConfig;
            if (!TextUtils.isEmpty(this.mAppkey) && !this.mAppkey.equals(this.mConfig.getAppKey())) {
                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_APPKEY_CHANGED, "", 0.0d);
            }
            this.mAppkey = this.mConfig.getAppKey();
            this.mConfigTag = this.mConfig.getTag();
            String str = (this.mConfig.getInappPubKey() == 10 || this.mConfig.getInappPubKey() == 11) ? "open" : "acs";
            ALog.i(getTag(), "update config register new conn protocol host:", this.mConfig.getInappHost());
            anet.channel.strategy.s.c().f(this.mConfig.getInappHost(), ConnProtocol.valueOf("http2", "0rtt", str, false));
            if (!isKeepAlive() || !this.mConfig.isKeepalive()) {
                ALog.i(getTag(), "updateConfig close keepalive", new Object[0]);
                z = false;
            }
            registerSessionInfo(sessionCenter, inappHost, z);
        } catch (Throwable th) {
            ALog.e(getTag(), "updateConfig", th, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public MonitorStatistic updateMonitorInfo() {
        return null;
    }

    public InAppConnection(Context context, int i, String str, int i2) {
        super(context, i, str);
        this.mRunning = true;
        this.accsHeartbeatInterval = 3600000L;
        this.connected = true;
        this.innerConnected = false;
        this.accsHeartBeatTask = new Runnable() { // from class: com.taobao.accs.net.InAppConnection.2
            @Override // java.lang.Runnable
            public void run() {
                ALog.d(InAppConnection.this.getTag(), "sendAccsHeartbeatMessage", new Object[0]);
                try {
                    ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, null, new JsonUtility.JsonObjectBuilder().put("dataType", "pingreq").put("timeInterval", Long.valueOf(InAppConnection.this.accsHeartbeatInterval)).build().toString().getBytes("utf-8"), UUID.randomUUID().toString());
                    accsRequest.setTarget("accs-iot");
                    accsRequest.setTargetServiceName("sal");
                    InAppConnection inAppConnection = InAppConnection.this;
                    InAppConnection.this.sendMessage(Message.buildRequest(inAppConnection.mContext, inAppConnection.getHost(null), InAppConnection.this.getTag(), InAppConnection.this.mConfig.getStoreId(), InAppConnection.this.mContext.getPackageName(), Constants.TARGET_SERVICE, accsRequest, true), true);
                } catch (Exception e) {
                    ALog.e(InAppConnection.this.getTag(), "send accs heartbeat message", e, new Object[0]);
                }
            }
        };
        this.sessionListener = new i() { // from class: com.taobao.accs.net.InAppConnection.3
            private void innerConnChanged(Context context2, boolean z) {
                if (z) {
                    anet.channel.b.v1(10000);
                    long unused = InAppConnection.lastReceiveTimeInMill = InAppConnection.lastOnlineTimeInMill = SystemClock.elapsedRealtime();
                    Collection<Message> unhandledMessages = InAppConnection.this.mMessageHandler.getUnhandledMessages();
                    List<String> upRetryServiceIds = OrangeAdapter.getUpRetryServiceIds(context2);
                    if (unhandledMessages != null && upRetryServiceIds != null && !upRetryServiceIds.isEmpty()) {
                        for (Message message : unhandledMessages) {
                            if (!message.isAck && !message.isTimeOut()) {
                                String str2 = message.serviceId;
                                if (!TextUtils.isEmpty(str2) && upRetryServiceIds.contains(str2) && !InAppConnection.retryIdMap.containsKey(message.getDataId()) && SystemClock.elapsedRealtime() - message.getSendTime() >= 3000) {
                                    InAppConnection.this.reSend(message, 0);
                                    InAppConnection.retryIdMap.put(message.getDataId(), null);
                                }
                            }
                        }
                    }
                } else {
                    long unused2 = InAppConnection.foreOnlineTotalTimesInMill = (InAppConnection.lastReceiveTimeInMill - InAppConnection.lastOnlineTimeInMill) + InAppConnection.foreOnlineTotalTimesInMill;
                    long unused3 = InAppConnection.lastReceiveTimeInMill = InAppConnection.lastOnlineTimeInMill = 0L;
                }
                if (z && UtilityImpl.isMainProcess(context2)) {
                    Launcher_InitAgooLifecycle.monitorConnected();
                }
            }

            private void onConnectionChangedImpl(Context context2, boolean z, Intent intent) {
                boolean z2;
                if (OrangeAdapter.isChannelModeEnable() && UtilityImpl.isMainProcessAlive(InAppConnection.this.mContext) && !anet.channel.b.a1()) {
                    z2 = true;
                    anet.channel.b.d3(true);
                } else {
                    z2 = false;
                }
                innerConnChanged(context2, z);
                String stringExtra = intent.getStringExtra("host");
                int intExtra = intent.getIntExtra("errorCode", -1);
                String stringExtra2 = intent.getStringExtra(Constants.KEY_ERROR_DETAIL);
                boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
                boolean booleanExtra2 = intent.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
                TaoBaseService.ConnectInfo connectInfo = z ? new TaoBaseService.ConnectInfo(stringExtra, booleanExtra, booleanExtra2) : new TaoBaseService.ConnectInfo(stringExtra, booleanExtra, booleanExtra2, intExtra, stringExtra2);
                connectInfo.connected = z;
                InAppConnection.this.notifyConnectionChanged2Main(context2, z);
                if (ConnectionServiceManager.getInstance().isCurProcessAllow2Connect()) {
                    InAppConnection.this.notifyConnectionChangedListener(connectInfo, z2);
                } else {
                    ALog.e(InAppConnection.this.getTag(), "onConnectionChanged not allow to notify", new Object[0]);
                    SessionCenter.getInstance(InAppConnection.this.mConfig.getAppKey()).unregisterAccsSessionListener(InAppConnection.this.sessionListener);
                }
            }

            public void onConnectionChanged(Intent intent) {
                if (intent == null) {
                    ALog.e(InAppConnection.this.getTag(), "onConnectionChanged", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "null");
                    return;
                }
                Context context2 = GlobalClientInfo.getContext();
                boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
                String stringExtra = intent.getStringExtra("host");
                ALog.e(InAppConnection.this.getTag(), "onConnectionChanged", "currentHost", "https://" + InAppConnection.this.mConfig.getInappHost(), "changeHost", stringExtra, CommonConstant.ReqAccessTokenParam.STATE_LABEL, Boolean.valueOf(booleanExtra), StageType.PROCESS, IPCUtils.getCurrentProcessName(), "hash", Integer.valueOf(InAppConnection.this.hashCode()));
                if (("https://" + InAppConnection.this.mConfig.getInappHost()).equals(stringExtra)) {
                    InAppConnection inAppConnection = InAppConnection.this;
                    inAppConnection.innerConnected = inAppConnection.connected = booleanExtra;
                    HeartbeatManager.getInstance(context2).set();
                    InAppConnection.this.monitorFakeConn();
                    InAppConnection.this.monitorWrongConn(booleanExtra);
                    onConnectionChangedImpl(context2, booleanExtra, intent);
                }
            }
        };
        this.isErrorConnectionCommitted = false;
        this.wcTask = null;
        this.mTryStartServiceRunable = new Runnable() { // from class: com.taobao.accs.net.InAppConnection.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InAppConnection inAppConnection = InAppConnection.this;
                    if (inAppConnection.mContext != null && !TextUtils.isEmpty(inAppConnection.getAppkey())) {
                        ALog.i(InAppConnection.this.getTag(), "mTryStartServiceRunable bindapp", new Object[0]);
                        InAppConnection.this.startChannelService();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        this.mSessionRegistered = Collections.synchronizedSet(new HashSet());
        this.heartbeatWrapper = new d() { // from class: com.taobao.accs.net.InAppConnection.11
            public void reSchedule() {
            }

            public void start(k kVar) {
                if (InAppConnection.this.smartHeartbeat != null) {
                    InAppConnection.this.smartHeartbeat.start(kVar);
                }
            }

            public void stop() {
                if (InAppConnection.this.smartHeartbeat != null) {
                    InAppConnection.this.smartHeartbeat.stop();
                }
            }
        };
        setForeBackState(i2);
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(this.mTryStartServiceRunable, 120000L, TimeUnit.MILLISECONDS);
    }
}
