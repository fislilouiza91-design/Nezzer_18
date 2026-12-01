package com.taobao.analysis.fulltrace;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Keep;
import anet.channel.g;
import anet.channel.util.ALog;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.analysis.IFullTraceAnalysis;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.stat.FullTraceMonitor;
import com.taobao.analysis.stat.FullTraceStatistic;
import com.taobao.analysis.util.Switcher;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.tlog.adapter.AdapterForTLog;
import com.taobao.tlog.adapter.AdapterForTraceLog;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class FullTraceAnalysis implements IFullTraceAnalysis {
    private static final String FALCO_LOG_TAG = "FalcoEye";
    private static final long MAX_HISTORY_SIZE = 512;
    private static final long MAX_TIME_OUT = 60000;
    public static final String SEPARATOR = "|";
    public static final String TAG = "analysis.FullTraceAnalysis";
    private Map<String, Object> extraInfos;
    private List<String> importantApis;
    private List<String> importantNetworkUrls;
    private volatile boolean isImportantUser;
    private boolean mIsTLogTraceEnable;
    private boolean mIsTlogTraceError;
    private ConcurrentHashMap<String, FullTraceStatistic> requestMap;

    public static class Holder {
        private static final FullTraceAnalysis INSTANCE = new FullTraceAnalysis();

        private Holder() {
        }
    }

    public interface Module {
        public static final String FULL_TRACE = "fulltrace";
        public static final String MTOP = "mtop";
        public static final String NETWORK = "network";
        public static final String PICTURE = "picture";
    }

    public interface RequestType {
        public static final String MTOP = "mtop";
        public static final String NETWORK = "network";
        public static final String PICTURE = "picture";

        @Retention(RetentionPolicy.SOURCE)
        public @interface Definition {
        }
    }

    public interface Stage {
        public static final String BIZ_FINISH = "bizFinish";
        public static final String BIZ_REQ_PROCESS_START = "bizReqProcessStart";
        public static final String BIZ_REQ_START = "bizReqStart";
        public static final String BIZ_RSP_CB_DISPATCH = "bizRspCbDispatch";
        public static final String BIZ_RSP_CB_END = "bizRspCbEnd";
        public static final String BIZ_RSP_CB_START = "bizRspCbStart";
        public static final String BIZ_RSP_PROCESS_START = "bizRspProcessStart";
        public static final String NET_FINISH = "netFinish";
        public static final String NET_REQ_PROCESS_START = "netReqProcessStart";
        public static final String NET_REQ_SEND_START = "netReqSendStart";
        public static final String NET_REQ_START = "netReqStart";
        public static final String NET_RSP_CB_DISPATCH = "netRspCbDispatch";
        public static final String NET_RSP_CB_END = "netRspCbEnd";
        public static final String NET_RSP_CB_START = "netRspCbStart";
        public static final String NET_RSP_RECV_END = "netRspRecvEnd";
        public static final String PAGE_IN = "pageIn";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndCommit(FullTraceStatistic fullTraceStatistic) {
        if (fullTraceStatistic.isTargetFinished) {
            if (TextUtils.isEmpty(fullTraceStatistic.bizId) || (!(fullTraceStatistic.bizId.equals("TNode") || fullTraceStatistic.bizId.equals("82")) || fullTraceStatistic.modules.size() > 0)) {
                Iterator<ModuleTrace> it = fullTraceStatistic.modules.values().iterator();
                while (it.hasNext()) {
                    if (!it.next().isFinished()) {
                        return;
                    }
                }
                fullTraceStatistic.moduleTrace = fullTraceStatistic.buildModuleTrace();
                if (TextUtils.isEmpty(fullTraceStatistic.url)) {
                    return;
                }
                if (Switcher.isAnalysisEnable()) {
                    fullTraceStatistic.toString();
                } else {
                    ALog.e(TAG, fullTraceStatistic.toString(), (String) null, new Object[0]);
                }
                reportTraceLog(fullTraceStatistic.falcoId, fullTraceStatistic.pTraceId, fullTraceStatistic.ret, fullTraceStatistic.netErrorCode, fullTraceStatistic.bizErrorCode, fullTraceStatistic.toTraceLog());
                a.a.commitStat(fullTraceStatistic);
                if (isImportantMtopUrl(fullTraceStatistic.url) || isImportantUser() || isImportantNetworkUrl(fullTraceStatistic.url)) {
                    a.a.commitStat(new FullTraceMonitor(fullTraceStatistic));
                }
                this.requestMap.remove(fullTraceStatistic.falcoId);
            }
        }
    }

    private String generateFalcoId() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    }

    public static FullTraceAnalysis getInstance() {
        return Holder.INSTANCE;
    }

    private void reportTraceLog(String str, String str2, int i, String str3, String str4, String str5) {
        String strValueOf;
        if (!this.mIsTLogTraceEnable || this.mIsTlogTraceError) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = "empty";
            }
            String str6 = str2;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (i == 0) {
                strValueOf = "1";
            } else {
                strValueOf = i == 1 ? ConnectionServiceManager.TYPE_NONE : String.valueOf(i);
            }
            String str7 = strValueOf;
            String string = "";
            if (i != 1) {
                StringBuilder sb = new StringBuilder();
                sb.append(TextUtils.isEmpty(str3) ? "" : str3);
                sb.append("_");
                if (!TextUtils.isEmpty(str4)) {
                    string = str4;
                }
                sb.append(string);
                string = sb.toString();
            }
            AdapterForTraceLog.event(str, str6, "AliFulltraceSDK", jCurrentTimeMillis, "request_finish", str7, string, str5);
        } catch (Throwable unused) {
            ALog.e(TAG, "[reportTraceLog]error.", (String) null, new Object[0]);
            this.mIsTlogTraceError = true;
        }
    }

    public void addExtraInfo(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.extraInfos.put(str, obj);
    }

    public void commitModuleTrace(final String str, final String str2, final String str3, final Map<String, Pair<Long, Long>> map) {
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.5
            @Override // java.lang.Runnable
            public void run() {
                Map map2;
                FullTraceStatistic fullTraceStatistic;
                ALog.f(FullTraceAnalysis.TAG, "[commitModuleTrace]", str, new Object[]{"module", str2, "tag", str3, NWFullTracePlugin.FullTraceJSParam.STAGES, map});
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (map2 = map) == null || map2.size() <= 0 || (fullTraceStatistic = (FullTraceStatistic) FullTraceAnalysis.this.requestMap.get(str)) == null) {
                    return;
                }
                ModuleTrace moduleTrace = fullTraceStatistic.modules.get(str2);
                if (moduleTrace == null) {
                    moduleTrace = new ModuleTrace(str2);
                    fullTraceStatistic.modules.put(str2, moduleTrace);
                }
                if (!TextUtils.isEmpty(str3)) {
                    moduleTrace.tag = str3;
                }
                moduleTrace.stages.putAll(map);
                moduleTrace.forceCommit = true;
                FullTraceAnalysis.this.checkAndCommit(fullTraceStatistic);
            }
        });
    }

    public void commitRequest(final String str, final String str2, final RequestInfo requestInfo) {
        if (!g.o() || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.7
            @Override // java.lang.Runnable
            public void run() {
                String jumpUrl;
                FullTraceStatistic fullTraceStatistic = (FullTraceStatistic) FullTraceAnalysis.this.requestMap.get(str);
                if (fullTraceStatistic == null) {
                    return;
                }
                boolean zEquals = str2.equals(fullTraceStatistic.reqType);
                RequestInfo requestInfo2 = requestInfo;
                if (requestInfo2 == null) {
                    return;
                }
                if (zEquals) {
                    fullTraceStatistic.falcoId = str;
                    fullTraceStatistic.bizId = requestInfo2.bizId;
                    fullTraceStatistic.ret = requestInfo2.ret;
                    fullTraceStatistic.topic = requestInfo2.topic;
                    fullTraceStatistic.pageIndex = requestInfo2.pageIndex;
                    fullTraceStatistic.isReqMain = requestInfo2.isReqMain ? 1 : 0;
                    fullTraceStatistic.isReqSync = requestInfo2.isReqSync ? 1 : 0;
                }
                if (str2.equals("network")) {
                    RequestInfo requestInfo3 = requestInfo;
                    fullTraceStatistic.url = requestInfo3.url;
                    fullTraceStatistic.host = requestInfo3.host;
                    fullTraceStatistic.protocolType = requestInfo3.protocolType;
                    fullTraceStatistic.retryTimes = requestInfo3.retryTimes;
                    fullTraceStatistic.netType = requestInfo3.netType;
                    fullTraceStatistic.netReqStart = requestInfo3.netReqStart;
                    fullTraceStatistic.netReqServiceBindEnd = requestInfo3.netReqServiceBindEnd;
                    fullTraceStatistic.netReqProcessStart = requestInfo3.netReqProcessStart;
                    fullTraceStatistic.netReqSendStart = requestInfo3.netReqSendStart;
                    fullTraceStatistic.netRspRecvEnd = requestInfo3.netRspRecvEnd;
                    fullTraceStatistic.netRspCbDispatch = requestInfo3.netRspCbDispatch;
                    fullTraceStatistic.netRspCbStart = requestInfo3.netRspCbStart;
                    fullTraceStatistic.netRspCbEnd = requestInfo3.netRspCbEnd;
                    fullTraceStatistic.reqInflateSize = requestInfo3.reqInflateSize;
                    fullTraceStatistic.reqDeflateSize = requestInfo3.reqDeflateSize;
                    fullTraceStatistic.rspDeflateSize = requestInfo3.rspDeflateSize;
                    fullTraceStatistic.rspInflateSize = requestInfo3.rspInflateSize;
                    fullTraceStatistic.serverRT = requestInfo3.serverRT;
                    fullTraceStatistic.sendDataTime = requestInfo3.sendDataTime;
                    fullTraceStatistic.firstDataTime = requestInfo3.firstDataTime;
                    fullTraceStatistic.recvDataTime = requestInfo3.recvDataTime;
                    fullTraceStatistic.isCbMain = 0;
                    fullTraceStatistic.netErrorCode = requestInfo3.netErrorCode;
                    fullTraceStatistic.multiNetworkStatus = requestInfo3.multiNetworkStatus;
                    fullTraceStatistic.useMultiPath = requestInfo3.useMultiPath;
                    fullTraceStatistic.pageReferer = requestInfo3.pageReferer;
                } else {
                    if ("cache".equalsIgnoreCase(requestInfo.protocolType)) {
                        RequestInfo requestInfo4 = requestInfo;
                        fullTraceStatistic.url = requestInfo4.url;
                        fullTraceStatistic.host = requestInfo4.host;
                        fullTraceStatistic.protocolType = requestInfo4.protocolType;
                        fullTraceStatistic.rspInflateSize = requestInfo4.rspInflateSize;
                    }
                    if (str2.equals("mtop")) {
                        fullTraceStatistic.isCbMain = requestInfo.isCbMain ? 1 : 0;
                    } else if (str2.equals("picture")) {
                        fullTraceStatistic.isCbMain = 1;
                    }
                    RequestInfo requestInfo5 = requestInfo;
                    fullTraceStatistic.serverTraceId = requestInfo5.serverTraceId;
                    fullTraceStatistic.bizReqStart = requestInfo5.bizReqStart;
                    fullTraceStatistic.bizReqProcessStart = requestInfo5.bizReqProcessStart;
                    fullTraceStatistic.bizRspProcessStart = requestInfo5.bizRspProcessStart;
                    fullTraceStatistic.bizRspCbDispatch = requestInfo5.bizRspCbDispatch;
                    fullTraceStatistic.bizRspCbStart = requestInfo5.bizRspCbStart;
                    fullTraceStatistic.bizRspCbEnd = requestInfo5.bizRspCbEnd;
                    fullTraceStatistic.deserializeTime = requestInfo5.deserializeTime;
                    fullTraceStatistic.bizErrorCode = requestInfo5.bizErrorCode;
                }
                if (zEquals) {
                    fullTraceStatistic.startType = SceneIdentifier.getStartType();
                    fullTraceStatistic.isFromExternal = SceneIdentifier.isUrlLaunch() ? 1 : 0;
                    fullTraceStatistic.appLaunch = SceneIdentifier.getAppLaunchTime();
                    fullTraceStatistic.lastAppLaunch = SceneIdentifier.getLastLaunchTime();
                    fullTraceStatistic.homeCreate = SceneIdentifier.getHomeCreateTime();
                    fullTraceStatistic.deviceLevel = SceneIdentifier.getDeviceLevel();
                    fullTraceStatistic.pageName = SceneIdentifier.getCurrentPageName();
                    fullTraceStatistic.isBg = SceneIdentifier.isAppBackground() ? 1 : 0;
                    fullTraceStatistic.pageResumeTime = SceneIdentifier.getPageResumeTime();
                    fullTraceStatistic.pageCreateTime = SceneIdentifier.getPageCreateTime();
                    fullTraceStatistic.speedBucket = SceneIdentifier.getBucketInfo();
                    fullTraceStatistic.userType = SceneIdentifier.getUserType();
                    if (fullTraceStatistic.isFromExternal == 1) {
                        fullTraceStatistic.landingUrl = SceneIdentifier.getLandingUrl();
                        fullTraceStatistic.landingCreate = SceneIdentifier.getLandingCreateTime();
                        fullTraceStatistic.landingCompletion = SceneIdentifier.getLandingCompletionTime();
                        jumpUrl = SceneIdentifier.getJumpUrl();
                    } else {
                        jumpUrl = null;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (!TextUtils.isEmpty(jumpUrl)) {
                            jSONObject.put("jumpUrl", jumpUrl);
                        }
                        for (Map.Entry entry : FullTraceAnalysis.this.extraInfos.entrySet()) {
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    fullTraceStatistic.extra = jSONObject.toString();
                    fullTraceStatistic.pTraceId = requestInfo.pTraceId;
                    fullTraceStatistic.isTargetFinished = true;
                    FullTraceAnalysis.this.checkAndCommit(fullTraceStatistic);
                }
            }
        });
    }

    public String createRequest(final String str) {
        final String strGenerateFalcoId = generateFalcoId();
        if (!g.o()) {
            return strGenerateFalcoId;
        }
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.6
            @Override // java.lang.Runnable
            public void run() {
                FullTraceAnalysis.this.requestMap.put(strGenerateFalcoId, new FullTraceStatistic(str));
                if (FullTraceAnalysis.this.requestMap.size() > FullTraceAnalysis.MAX_HISTORY_SIZE) {
                    ALog.e(FullTraceAnalysis.TAG, "requestMap record check.", (String) null, new Object[]{"size", Integer.valueOf(FullTraceAnalysis.this.requestMap.size())});
                    Iterator it = FullTraceAnalysis.this.requestMap.entrySet().iterator();
                    while (it.hasNext()) {
                        if (System.currentTimeMillis() - ((FullTraceStatistic) ((Map.Entry) it.next()).getValue()).createTimestamp > FullTraceAnalysis.MAX_TIME_OUT) {
                            it.remove();
                        }
                    }
                }
            }
        });
        return strGenerateFalcoId;
    }

    @Override // com.taobao.analysis.IFullTraceAnalysis
    public void end(final String str, final String str2, final String str3, final String str4) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.3
            @Override // java.lang.Runnable
            public void run() {
                FullTraceStatistic fullTraceStatistic;
                ModuleTrace moduleTrace;
                Pair<Long, Long> pair;
                ALog.f(FullTraceAnalysis.TAG, "[end]", str, new Object[]{"module", str2, "tag", str3, "stage", str4, CrashHianalyticsData.TIME, Long.valueOf(jCurrentTimeMillis)});
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str4) || (fullTraceStatistic = (FullTraceStatistic) FullTraceAnalysis.this.requestMap.get(str)) == null || (moduleTrace = fullTraceStatistic.modules.get(str2)) == null || (pair = moduleTrace.stages.get(str4)) == null || ((Long) pair.first).longValue() <= 0) {
                    return;
                }
                if (moduleTrace.isStageValid(str4)) {
                    moduleTrace.stages.put(str4, new Pair<>(pair.first, Long.valueOf(jCurrentTimeMillis)));
                }
                FullTraceAnalysis.this.checkAndCommit(fullTraceStatistic);
            }
        });
    }

    @Override // com.taobao.analysis.IFullTraceAnalysis
    public void forceCommit(final String str, final String str2) {
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.4
            @Override // java.lang.Runnable
            public void run() {
                ModuleTrace moduleTrace;
                ALog.f(FullTraceAnalysis.TAG, "[forceCommit]", str, new Object[]{"module", str2});
                FullTraceStatistic fullTraceStatistic = (FullTraceStatistic) FullTraceAnalysis.this.requestMap.get(str);
                if (fullTraceStatistic == null || (moduleTrace = fullTraceStatistic.modules.get(str2)) == null) {
                    return;
                }
                moduleTrace.forceCommit = true;
                FullTraceAnalysis.this.checkAndCommit(fullTraceStatistic);
            }
        });
    }

    @Override // com.taobao.analysis.IFullTraceAnalysis
    public String getFalcoId() {
        return createRequest("mtop");
    }

    @Override // com.taobao.analysis.IFullTraceAnalysis
    @Deprecated
    public String getTraceId() {
        return getFalcoId();
    }

    public boolean isImportantMtopApi(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.importantApis.contains(str);
    }

    public boolean isImportantMtopUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (int i = 0; i < this.importantApis.size(); i++) {
            String str2 = this.importantApis.get(i);
            if (!TextUtils.isEmpty(str2) && str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public boolean isImportantNetworkUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (int i = 0; i < this.importantNetworkUrls.size(); i++) {
            try {
                String str2 = this.importantNetworkUrls.get(i);
                if (!TextUtils.isEmpty(str2) && str.toLowerCase().contains(str2)) {
                    return true;
                }
            } catch (Exception unused) {
                ALog.e(TAG, "[isImportantNetworkUrl]error", (String) null, new Object[0]);
            }
        }
        return false;
    }

    public boolean isImportantUser() {
        return this.isImportantUser || SceneIdentifier.getUserType() == 2 || SceneIdentifier.getUserType() == 1;
    }

    public void log(String str, String str2, String str3, String str4) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("|");
            sb.append(str2);
            sb.append("|");
            sb.append(str3);
            sb.append("|");
            if (!TextUtils.isEmpty(str4)) {
                sb.append(str4);
            }
            AdapterForTLog.loge(FALCO_LOG_TAG, sb.toString());
        } catch (Throwable unused) {
            ALog.e(TAG, "log error.", (String) null, new Object[0]);
        }
    }

    @Override // com.taobao.analysis.IFullTraceAnalysis
    public void registerStages(final String str, final List<String> list) {
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.1
            @Override // java.lang.Runnable
            public void run() {
                List list2;
                ALog.f(FullTraceAnalysis.TAG, "[registerStages]", (String) null, new Object[]{"module", str, NWFullTracePlugin.FullTraceJSParam.STAGES, list.toString()});
                if (TextUtils.isEmpty(str) || (list2 = list) == null || list2.size() <= 0) {
                    return;
                }
                ModuleTrace.addModuleStages(str, list);
            }
        });
    }

    public void setImportantMtopApi(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                copyOnWriteArrayList.add(jSONArray.getString(i));
            }
        } catch (Exception unused) {
            ALog.e(TAG, "parse important mtop apis error", (String) null, new Object[0]);
        }
        this.importantApis = copyOnWriteArrayList;
    }

    public void setImportantNetworkUrl(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                copyOnWriteArrayList.add(jSONArray.getString(i));
            }
        } catch (Exception unused) {
            ALog.e(TAG, "parse important network urls error", (String) null, new Object[0]);
        }
        this.importantNetworkUrls = copyOnWriteArrayList;
    }

    public void setImportantUser(boolean z) {
        this.isImportantUser = z;
    }

    public void setTLogTraceEnable(boolean z) {
        this.mIsTLogTraceEnable = z;
    }

    @Override // com.taobao.analysis.IFullTraceAnalysis
    public void start(final String str, final String str2, final String str3, final String str4) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.2
            @Override // java.lang.Runnable
            public void run() {
                FullTraceStatistic fullTraceStatistic;
                ALog.f(FullTraceAnalysis.TAG, "[start]", str, new Object[]{"module", str2, "tag", str3, "stage", str4, CrashHianalyticsData.TIME, Long.valueOf(jCurrentTimeMillis)});
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str4) || (fullTraceStatistic = (FullTraceStatistic) FullTraceAnalysis.this.requestMap.get(str)) == null) {
                    return;
                }
                ModuleTrace moduleTrace = fullTraceStatistic.modules.get(str2);
                if (moduleTrace == null) {
                    moduleTrace = new ModuleTrace(str2);
                    fullTraceStatistic.modules.put(str2, moduleTrace);
                }
                if (!TextUtils.isEmpty(str3)) {
                    moduleTrace.tag = str3;
                }
                if (moduleTrace.isStageValid(str4)) {
                    moduleTrace.stages.put(str4, new Pair<>(Long.valueOf(jCurrentTimeMillis), 0L));
                }
            }
        });
    }

    private FullTraceAnalysis() {
        this.requestMap = new ConcurrentHashMap<>();
        this.extraInfos = new ConcurrentHashMap();
        this.importantApis = new CopyOnWriteArrayList();
        this.importantNetworkUrls = new CopyOnWriteArrayList();
        this.isImportantUser = false;
        this.mIsTLogTraceEnable = false;
        this.mIsTlogTraceError = false;
    }
}
