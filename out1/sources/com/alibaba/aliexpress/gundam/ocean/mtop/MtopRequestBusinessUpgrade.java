package com.alibaba.aliexpress.gundam.ocean.mtop;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.p004work.WorkRequest;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.aliexpress.gundam.ocean.netscene.i;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.TaskStats;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.facebook.m;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import com.taobao.tao.remotebusiness.IInteractingListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.lang.reflect.Field;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopCallback;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.network.domain.NetworkStats;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class MtopRequestBusinessUpgrade implements lc.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f7804e = dn.a.a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MtopListenerImpl f7805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MtopBusiness f7806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GdmOceanNetScene f7807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7808d;

    public enum MtopCallbackType {
        NONE,
        OnCached,
        OnFinished
    }

    public class MtopListenerImpl implements MtopCallback.MtopFinishListener, MtopCallback.MtopCacheListener, IInteractingListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public Boolean hasCallbackAlready = Boolean.FALSE;
        private MtopCallbackType lastCallbackType = MtopCallbackType.NONE;
        public MtopResponse mtopResponse;
        public Boolean useCache;

        public MtopListenerImpl(boolean z10) {
            this.useCache = Boolean.valueOf(z10);
        }

        public void onCached(MtopCacheEvent mtopCacheEvent, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "5744926")) {
                iSurgeon.surgeon$dispatch("5744926", new Object[]{this, mtopCacheEvent, obj});
                return;
            }
            l.e("Network.MtopRequestBusinessUpgrade", "AsyncReq: [onCached]lastCallbackType: " + this.lastCallbackType, new Object[0]);
            if (!this.useCache.booleanValue()) {
                l.c("Network.MtopRequestBusinessUpgrade", "AsyncReq: [onCached] don't use cache", new Object[0]);
                this.hasCallbackAlready = Boolean.FALSE;
                this.lastCallbackType = MtopCallbackType.NONE;
                this.mtopResponse = null;
                return;
            }
            if (this.hasCallbackAlready.booleanValue() && this.lastCallbackType == MtopCallbackType.OnFinished) {
                l.c("Network.MtopRequestBusinessUpgrade", "AsyncReq: [onCached] hasCallbackAlready", new Object[0]);
                this.hasCallbackAlready = Boolean.FALSE;
                this.lastCallbackType = MtopCallbackType.NONE;
                this.mtopResponse = null;
                return;
            }
            this.mtopResponse = mtopCacheEvent.getMtopResponse();
            synchronized (this) {
                try {
                    try {
                        l.e("Network.MtopRequestBusinessUpgrade", "AsyncReq: [onCached] notify[fromCache] " + this.mtopResponse.getSource(), new Object[0]);
                        notifyAll();
                        MtopCallbackType mtopCallbackType = this.lastCallbackType;
                        if (mtopCallbackType == MtopCallbackType.OnFinished || mtopCallbackType == MtopCallbackType.NONE) {
                            this.hasCallbackAlready = Boolean.TRUE;
                        }
                        this.lastCallbackType = MtopCallbackType.OnCached;
                    } catch (Exception unused) {
                        l.c("Network.MtopRequestBusinessUpgrade", "AsyncReq: [onCached] notify error", new Object[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void onFinished(MtopFinishEvent mtopFinishEvent, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1799340133")) {
                iSurgeon.surgeon$dispatch("-1799340133", new Object[]{this, mtopFinishEvent, obj});
                return;
            }
            l.e("Network.MtopRequestBusinessUpgrade", "AsyncReq: [onFinished]lastCallbackType: " + this.lastCallbackType, new Object[0]);
            if (this.hasCallbackAlready.booleanValue() && this.lastCallbackType == MtopCallbackType.OnCached) {
                l.c("Network.MtopRequestBusinessUpgrade", "AsyncReq: [onFinished] hasCallbackAlready", new Object[0]);
                this.hasCallbackAlready = Boolean.FALSE;
                this.lastCallbackType = MtopCallbackType.NONE;
                this.mtopResponse = null;
                return;
            }
            this.mtopResponse = mtopFinishEvent.getMtopResponse();
            synchronized (this) {
                try {
                    try {
                        l.e("Network.MtopRequestBusinessUpgrade", "AsyncReq: [onFinished] notify from: " + this.mtopResponse.getSource(), new Object[0]);
                        notifyAll();
                        MtopCallbackType mtopCallbackType = this.lastCallbackType;
                        if (mtopCallbackType == MtopCallbackType.OnCached || mtopCallbackType == MtopCallbackType.NONE) {
                            this.hasCallbackAlready = Boolean.TRUE;
                        }
                        this.lastCallbackType = MtopCallbackType.OnFinished;
                    } catch (Exception unused) {
                        l.c("Network.MtopRequestBusinessUpgrade", "AsyncReq: [onFinished] notify error", new Object[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void onInteract(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1046819683")) {
                iSurgeon.surgeon$dispatch("1046819683", new Object[]{this, str});
            } else if (((MtopBuilder) MtopRequestBusinessUpgrade.this.f7806b).mtopProp.disableCookie && "retry".equals(str)) {
                ((MtopBuilder) MtopRequestBusinessUpgrade.this.f7806b).mtopProp.disableCookie = false;
            }
        }
    }

    public class SyncRequestMtopListenerImpl implements IInteractingListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public SyncRequestMtopListenerImpl() {
        }

        public void onInteract(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1078705475")) {
                iSurgeon.surgeon$dispatch("1078705475", new Object[]{this, str});
            } else if (((MtopBuilder) MtopRequestBusinessUpgrade.this.f7806b).mtopProp.disableCookie && "retry".equals(str)) {
                ((MtopBuilder) MtopRequestBusinessUpgrade.this.f7806b).mtopProp.disableCookie = false;
            }
        }
    }

    public class a extends mx1.a {
    }

    public MtopRequestBusinessUpgrade(GdmOceanNetScene gdmOceanNetScene) {
        char c10;
        String apiName;
        String apiVersion;
        String[] strArrSplit;
        long jUptimeMillis;
        long jUptimeMillis2;
        String strA;
        int i10;
        MtopBusiness mtopBusiness;
        boolean z10 = f7804e;
        long jUptimeMillis3 = z10 ? SystemClock.uptimeMillis() : 0L;
        this.f7808d = false;
        this.f7807c = gdmOceanNetScene;
        long jUptimeMillis4 = z10 ? SystemClock.uptimeMillis() : 0L;
        kc.c.b(gdmOceanNetScene);
        if (z10) {
            l.e("Network.MtopRequestBusinessUpgrade", a50.a.d(new StringBuilder("GdmMteeUtil.addSecurityDataForMtop cost "), SystemClock.uptimeMillis() - jUptimeMillis4, "ms"), new Object[0]);
        }
        jUptimeMillis4 = z10 ? SystemClock.uptimeMillis() : jUptimeMillis4;
        f fVar = new f();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355916002")) {
            iSurgeon.surgeon$dispatch("1355916002", new Object[]{this});
            c10 = 1;
        } else {
            String strB = com.alibaba.aliexpress.gundam.ocean.mtop.a.c().b(gdmOceanNetScene.getApiName(), gdmOceanNetScene.getApiVersion());
            if (strB != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1367394053")) {
                    c10 = 1;
                    strArrSplit = (String[]) iSurgeon2.surgeon$dispatch("-1367394053", new Object[]{this, strB});
                } else {
                    c10 = 1;
                    if (!strB.contains("/")) {
                        l.c("Network.MtopRequestBusinessUpgrade", "error for orange api config", new Object[0]);
                        throw new IllegalArgumentException("api config value not with /");
                    }
                    strArrSplit = strB.split("/");
                }
                apiName = strArrSplit[0];
                apiVersion = strArrSplit[c10];
                rc.a.a(gdmOceanNetScene.getApiName(), gdmOceanNetScene.getApiVersion(), apiName, apiVersion);
            } else {
                c10 = 1;
                apiName = gdmOceanNetScene.getApiName();
                apiVersion = gdmOceanNetScene.getApiVersion();
            }
            apiVersion = x.c(apiVersion) ? "1.0" : apiVersion;
            TaskStats taskStats = gdmOceanNetScene.getTaskStats();
            if (taskStats != null) {
                taskStats.setName(apiName + "$" + apiVersion);
            }
            gdmOceanNetScene.setMtopApiName(apiName);
            gdmOceanNetScene.setMtopApiVersion(apiVersion);
        }
        if (z10) {
            l.e("Network.MtopRequestBusinessUpgrade", a50.a.d(new StringBuilder("mapNewMtopApi cost "), SystemClock.uptimeMillis() - jUptimeMillis4, "ms"), new Object[0]);
        }
        i.b().onPreExecute(gdmOceanNetScene);
        jUptimeMillis4 = z10 ? SystemClock.uptimeMillis() : jUptimeMillis4;
        MtopRequest mtopRequestA = fVar.a(gdmOceanNetScene);
        if (z10) {
            long jUptimeMillis5 = SystemClock.uptimeMillis();
            l.e("Network.MtopRequestBusinessUpgrade", a50.a.d(new StringBuilder("netScene2MtopRequest cost "), jUptimeMillis5 - jUptimeMillis4, "ms"), new Object[0]);
            jUptimeMillis4 = jUptimeMillis5;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-7872492")) {
            Object[] objArr = new Object[3];
            objArr[0] = this;
            objArr[c10] = gdmOceanNetScene;
            objArr[2] = mtopRequestA;
            mtopBusiness = (MtopBusiness) iSurgeon3.surgeon$dispatch("-7872492", objArr);
            i10 = 0;
        } else {
            if (z10) {
                jUptimeMillis = SystemClock.uptimeMillis();
                jUptimeMillis2 = jUptimeMillis;
            } else {
                jUptimeMillis = 0;
                jUptimeMillis2 = 0;
            }
            Mtop mtopInstance = Mtop.instance("INNER", anet.channel.g.d(), anet.channel.g.j());
            if (z10) {
                l.e("Network.MtopRequestBusinessUpgrade", a50.a.d(new StringBuilder("Mtop.instance cost "), SystemClock.uptimeMillis() - jUptimeMillis2, "ms"), new Object[0]);
            }
            MethodEnum methodEnum = x.a(gdmOceanNetScene.getNetType(), "POST") ? MethodEnum.POST : MethodEnum.GET;
            jUptimeMillis2 = z10 ? SystemClock.uptimeMillis() : jUptimeMillis2;
            MtopBusiness mtopBusinessReqMethod = MtopBusiness.build(mtopInstance, mtopRequestA, anet.channel.g.j()).headers(c.d().a(gdmOceanNetScene)).reqMethod(methodEnum);
            if (gdmOceanNetScene.getHandlerForMtop() != null) {
                mtopBusinessReqMethod.handler(gdmOceanNetScene.getHandlerForMtop());
            }
            if (gdmOceanNetScene.isEnableThreadSwitchOpt()) {
                mtopBusinessReqMethod.useThreadSwitchOpt(true);
            }
            if (z10) {
                l.e("Network.MtopRequestBusinessUpgrade", a50.a.d(new StringBuilder("mtopInstance.build cost "), SystemClock.uptimeMillis() - jUptimeMillis2, "ms"), new Object[0]);
            }
            if (gdmOceanNetScene.getCachePolicyType().equals(GdmOceanNetScene.GdmOceanNetSceneCachePolicyTypeEnum.SERVER_SETTING)) {
                mtopBusinessReqMethod.useCache();
            }
            if (TextUtils.isEmpty(gdmOceanNetScene.getHost())) {
                tx1.a aVar = mtopInstance.d;
                strA = aVar.F.a(aVar.c);
            } else {
                strA = gdmOceanNetScene.getHost();
                mtopBusinessReqMethod.setCustomDomain(strA);
            }
            jUptimeMillis2 = z10 ? SystemClock.uptimeMillis() : jUptimeMillis2;
            String strB2 = c.d().b(gdmOceanNetScene, strA);
            if (z10) {
                l.e("Network.MtopRequestBusinessUpgrade", a50.a.d(new StringBuilder("getHeaderStr cost "), SystemClock.uptimeMillis() - jUptimeMillis2, "ms"), new Object[0]);
            }
            mtopBusinessReqMethod.setReqBizExt(strB2);
            if (!gdmOceanNetScene.isEnableCookie()) {
                mtopBusinessReqMethod.disableCookie(true);
            }
            if (gdmOceanNetScene.getRequestCallbackTimeout() > 0) {
                mtopBusinessReqMethod.setRequestCallbackTimeout(gdmOceanNetScene.getRequestCallbackTimeout());
            }
            if (gdmOceanNetScene.getBizId() != null) {
                mtopBusinessReqMethod.setBizId(gdmOceanNetScene.getBizId());
            }
            if (gdmOceanNetScene.isSecuritySignDegraded()) {
                mtopBusinessReqMethod.securitySignDegraded(true);
            }
            if (gdmOceanNetScene.isDataImportApi()) {
                mtopBusinessReqMethod.retryTime(3);
            }
            if (GdmNetConfig.e().l() && GdmNetConfig.e().f() != null && !GdmNetConfig.e().f().isOnline()) {
                Map<String, String> mapH = GdmNetConfig.e().h();
                if (mapH != null && !mapH.isEmpty()) {
                    for (Map.Entry<String, String> entry : mapH.entrySet()) {
                        if (entry != null) {
                            mtopBusinessReqMethod.addHttpQueryParameter(entry.getKey(), entry.getValue());
                        }
                    }
                }
                Map<String, String> mapJ = GdmNetConfig.e().j();
                if (mapJ != null && !mapJ.isEmpty()) {
                    mtopBusinessReqMethod.headers(mapJ);
                }
            }
            if (z10) {
                i10 = 0;
                l.e("Network.MtopRequestBusinessUpgrade", a50.a.d(new StringBuilder("generateMtopBusiness cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
            } else {
                i10 = 0;
            }
            mtopBusiness = mtopBusinessReqMethod;
        }
        this.f7806b = mtopBusiness;
        if (z10) {
            long jUptimeMillis6 = SystemClock.uptimeMillis();
            l.e("Network.MtopRequestBusinessUpgrade", a50.a.d(com.alibaba.sky.auth.user.pojo.a.b("Network.MtopRequestBusinessUpgrade", a50.a.d(new StringBuilder("generateMtopBusiness cost "), jUptimeMillis6 - jUptimeMillis4, "ms"), "MtopRequestBusinessUpgrade() cost ", new Object[i10]), jUptimeMillis6 - jUptimeMillis3, "ms"), new Object[i10]);
        }
    }

    @Override // lc.a
    public final boolean a() {
        String strA;
        boolean zRemoveObjectForKey = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1482417066")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1482417066", new Object[]{this})).booleanValue();
        }
        MtopBusiness mtopBusiness = this.f7806b;
        if (mtopBusiness != null) {
            hx1.a aVarCreateMtopContext = mtopBusiness.createMtopContext(this.f7805a);
            a aVar = new a();
            aVar.b(new kx1.d(new rm0.a()));
            aVar.b(new kx1.c(new xx1.b()));
            aVar.d((String) null, aVarCreateMtopContext);
            d4.a aVar2 = aVarCreateMtopContext.a.d.q;
            if (aVar2 != null) {
                px1.b bVar = new px1.b(aVar2);
                String strA2 = bVar.a(aVarCreateMtopContext);
                String strB = bVar.b(aVarCreateMtopContext.b.getKey());
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    AVFSCache aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule(d4.a.b(strB));
                    if (aVFSCacheCacheForModule != null) {
                        strA = d4.a.a(strA2);
                        try {
                            zRemoveObjectForKey = mtopsdk.common.util.d.b().i ? aVFSCacheCacheForModule.getSQLiteCache().removeObjectForKey(strA) : aVFSCacheCacheForModule.getFileCache().removeObjectForKey(strA);
                        } catch (Throwable th2) {
                            th = th2;
                            TBSdkLog.e("mtopsdk.AVFSApiCache", (String) null, m.c("remove cache failed! ModuleName=", strB, " cacheKey=", strA2), th);
                        }
                    } else {
                        strA = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    strA = null;
                }
                if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                    StringBuilder sb2 = new StringBuilder(64);
                    sb2.append("[remove]remove cache result=");
                    sb2.append(zRemoveObjectForKey);
                    sb2.append(" ,time cost(ms):");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb2.append(",cacheKey=");
                    sb2.append(strA2);
                    TBSdkLog.b("mtopsdk.AVFSApiCache", (String) null, android.taobao.windvane.jsbridge.a.a(sb2, ",md5key=", strA, ",cacheBlockName=", strB));
                }
            }
        }
        return zRemoveObjectForKey;
    }

    @Override // lc.a
    public final MtopBuilder b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1234903991") ? (MtopBuilder) iSurgeon.surgeon$dispatch("-1234903991", new Object[]{this}) : this.f7806b;
    }

    @Override // lc.a
    public final ec.f c() {
        String string;
        long jUptimeMillis;
        MtopResponse mtopResponseD;
        boolean z10;
        String str;
        mtopsdk.mtop.util.f mtopStat;
        MtopNetworkProp mtopNetworkProp;
        GdmOceanNetScene gdmOceanNetScene = this.f7807c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572690486")) {
            return (ec.f) iSurgeon.surgeon$dispatch("-1572690486", new Object[]{this});
        }
        try {
            try {
                TaskStats taskStats = gdmOceanNetScene.getTaskStats();
                if (taskStats != null) {
                    taskStats.mtopRequestTime = SystemClock.uptimeMillis();
                }
                MtopBusiness mtopBusiness = this.f7806b;
                boolean z11 = f7804e;
                if (z11) {
                    StringBuilder sb2 = new StringBuilder("[");
                    try {
                        sb2.append(gdmOceanNetScene.getReqId());
                        sb2.append("] mtopApi ");
                        sb2.append(gdmOceanNetScene.getApiName());
                        l.e("Network.MtopRequestBusinessUpgrade", sb2.toString(), new Object[0]);
                        l.e("Network.MtopRequestBusinessUpgrade", "[" + gdmOceanNetScene.getReqId() + "] header begin:=====================", new Object[0]);
                        Map map = (mtopBusiness == null || (mtopNetworkProp = ((MtopBuilder) mtopBusiness).mtopProp) == null) ? null : mtopNetworkProp.requestHeaders;
                        if (map != null) {
                            for (String str2 : map.keySet()) {
                                l.e("Network.MtopRequestBusinessUpgrade", "[" + gdmOceanNetScene.getReqId() + "]    " + str2 + ":  " + ((String) map.get(str2)), new Object[0]);
                            }
                        }
                        l.e("Network.MtopRequestBusinessUpgrade", "[" + gdmOceanNetScene.getReqId() + "] header end:=====================", new Object[0]);
                    } catch (Exception e10) {
                        e = e10;
                        l.c("Network.MtopRequestBusinessUpgrade", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " exception: " + e, new Object[0]);
                        String string2 = e.toString();
                        if (TextUtils.isEmpty(string2)) {
                            string2 = "EMPTY";
                        } else if (string2.length() > 180) {
                            string2 = string2.substring(0, 180);
                        }
                        try {
                            StackTraceElement[] stackTrace = e.getStackTrace();
                            if (stackTrace == null || stackTrace.length <= 0) {
                                string = null;
                            } else {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(stackTrace[0]);
                                int length = stackTrace.length;
                                if (stackTrace.length >= 4) {
                                    length = 4;
                                }
                                for (int i10 = 1; i10 < length; i10++) {
                                    sb3.append("_");
                                    sb3.append(stackTrace[i10]);
                                }
                                if (sb3.length() > 500) {
                                    sb3.substring(0, 500);
                                }
                                string = sb3.toString();
                            }
                        } catch (Throwable unused) {
                        }
                        ec.f fVar = new ec.f();
                        fVar.f13131f = null;
                        fVar.f13126a = 8;
                        fVar.f13127b = CodeInputView.EMPTY_TEXT;
                        fVar.f13129d = 1000;
                        fVar.f13130e = 500;
                        fVar.f13138m = string2;
                        fVar.f13139n = string;
                        return fVar;
                    }
                }
                String str3 = "ms";
                if (gdmOceanNetScene.getCachePolicyType().equals(GdmOceanNetScene.GdmOceanNetSceneCachePolicyTypeEnum.SERVER_SETTING) || gdmOceanNetScene.isNeedCombineDuplicatedReqs()) {
                    jUptimeMillis = z11 ? SystemClock.uptimeMillis() : 0L;
                    mtopResponseD = d(mtopBusiness);
                    if (z11) {
                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("[");
                        sb4.append(gdmOceanNetScene.getReqId());
                        sb4.append("] request api ");
                        sb4.append(gdmOceanNetScene.getApiName());
                        sb4.append(" asyncRequestMtop cost ");
                        sb4.append(jUptimeMillis2 - jUptimeMillis);
                        str3 = "ms";
                        sb4.append(str3);
                        l.e("Network.MtopRequestBusinessUpgrade", sb4.toString(), new Object[0]);
                    }
                    z10 = false;
                } else {
                    jUptimeMillis = z11 ? SystemClock.uptimeMillis() : 0L;
                    MtopResponse mtopResponseH = h(mtopBusiness);
                    if (z11) {
                        l.e("Network.MtopRequestBusinessUpgrade", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " syncRequestMtop cost " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms", new Object[0]);
                    }
                    mtopResponseD = mtopResponseH;
                    z10 = true;
                }
                if (taskStats != null) {
                    taskStats.isSyncRequestMtop = z10;
                    str = str3;
                    taskStats.mtopRequestEndTime = SystemClock.uptimeMillis();
                    if (mtopResponseD != null && (mtopStat = mtopResponseD.getMtopStat()) != null) {
                        taskStats.mtopTotalTime = mtopStat.c;
                        taskStats.mtopNetTotalTime = mtopStat.d;
                        taskStats.mtopWaitExecuteTime = mtopStat.e;
                        taskStats.mtopComputeWuaTime = mtopStat.n;
                        taskStats.mtopComputeMiniWuaTime = mtopStat.o;
                        NetworkStats networkStats = mtopStat.Z0;
                        if (networkStats != null) {
                            taskStats.firstDataTime = networkStats.firstDataTime;
                            taskStats.serverRT = networkStats.serverRT;
                            taskStats.recDataTime = networkStats.recDataTime;
                            taskStats.host = networkStats.host;
                            taskStats.ip_port = networkStats.ip_port;
                            taskStats.isSSL = networkStats.isSSL;
                            taskStats.connectionType = networkStats.connectionType;
                            taskStats.oneWayTime_ANet = networkStats.oneWayTime_ANet;
                            taskStats.sendWaitTime = networkStats.sendWaitTime;
                            taskStats.processTime = networkStats.processTime;
                            taskStats.sendSize = networkStats.sendSize;
                            taskStats.recvSize = networkStats.recvSize;
                            taskStats.dataSpeed = networkStats.dataSpeed;
                            taskStats.retryTimes = networkStats.retryTimes;
                        }
                    }
                } else {
                    str = str3;
                }
                if (z11) {
                    jUptimeMillis = SystemClock.uptimeMillis();
                }
                ec.f fVarE = e(gdmOceanNetScene, mtopResponseD, mtopBusiness);
                if (z11) {
                    l.e("Network.MtopRequestBusinessUpgrade", "[" + gdmOceanNetScene.getReqId() + "]request api " + gdmOceanNetScene.getApiName() + " generateGundamResponse cost " + (SystemClock.uptimeMillis() - jUptimeMillis) + str, new Object[0]);
                }
                return fVarE;
            } catch (Exception e11) {
                e = e11;
            }
        } catch (NoClassDefFoundError e12) {
            l.c("Network.MtopRequestBusinessUpgrade", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " NoClassDefFoundError exception: " + e12, new Object[0]);
            return new ec.f(8, 1000, 500, CodeInputView.EMPTY_TEXT);
        } catch (NoSuchFieldError e13) {
            l.c("Network.MtopRequestBusinessUpgrade", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " NoSuchFieldError exception: " + e13, new Object[0]);
            return new ec.f(8, 1000, 500, CodeInputView.EMPTY_TEXT);
        }
    }

    public final MtopResponse d(MtopBusiness mtopBusiness) {
        boolean z10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-182500386")) {
            return (MtopResponse) iSurgeon.surgeon$dispatch("-182500386", new Object[]{this, mtopBusiness});
        }
        l.e("Network.MtopRequestBusinessUpgrade", "AsyncReq: start", new Object[0]);
        if (this.f7805a == null) {
            l.e("Network.MtopRequestBusinessUpgrade", "AsyncReq: new mtopListener", new Object[0]);
            if (this.f7807c.isNeedCombineDuplicatedReqs()) {
                l.e("Network.MtopRequestBusinessUpgrade", "AsyncReq: Need Combine Duplicated Requests", new Object[0]);
                MtopListenerImpl mtopListenerImplB = e.a().b(this.f7807c);
                this.f7805a = mtopListenerImplB;
                if (mtopListenerImplB == null) {
                    this.f7805a = new MtopListenerImpl(((MtopBuilder) mtopBusiness).mtopProp.useCache);
                    e.a().c(this.f7807c, this.f7805a);
                    l.e("Network.MtopRequestBusinessUpgrade", "AsyncReq: new mtopListener from local", new Object[0]);
                } else {
                    l.e("Network.MtopRequestBusinessUpgrade", "AsyncReq: has mtopListener already", new Object[0]);
                    z10 = false;
                }
            } else {
                this.f7805a = new MtopListenerImpl(((MtopBuilder) mtopBusiness).mtopProp.useCache);
                l.e("Network.MtopRequestBusinessUpgrade", "AsyncReq: new mtopListener from local", new Object[0]);
            }
            z10 = true;
        } else {
            z10 = true;
        }
        if (z10) {
            l.e("Network.MtopRequestBusinessUpgrade", "AsyncReq: start asyncRequest", new Object[0]);
            MtopListenerImpl mtopListenerImpl = this.f7805a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1533340383")) {
                iSurgeon2.surgeon$dispatch("-1533340383", new Object[]{this, "listener", mtopBusiness, mtopListenerImpl});
            } else {
                try {
                    Field declaredField = mtopBusiness.getClass().getSuperclass().getDeclaredField("listener");
                    declaredField.setAccessible(true);
                    declaredField.set(mtopBusiness, mtopListenerImpl);
                } catch (Exception e10) {
                    l.d("Network.MtopRequestBusinessUpgrade", e10, new Object[]{"setSuperClassField error"});
                }
            }
            mtopBusiness.startRequest();
            this.f7808d = true;
        }
        synchronized (this.f7805a) {
            try {
                try {
                    if (this.f7805a.mtopResponse == null) {
                        GdmOceanNetScene gdmOceanNetScene = this.f7807c;
                        long requestCallbackTimeout = gdmOceanNetScene != null ? gdmOceanNetScene.getRequestCallbackTimeout() : 0L;
                        if (requestCallbackTimeout <= 0) {
                            requestCallbackTimeout = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
                        }
                        this.f7805a.wait(requestCallbackTimeout);
                    }
                } catch (Exception e11) {
                    l.d("Network.MtopRequestBusinessUpgrade", e11, new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        MtopResponse mtopResponse = this.f7805a.mtopResponse;
        if (!this.f7807c.isDelayUnregisterLister()) {
            e.a().d(this.f7807c);
        }
        if (!z10) {
            mtopResponse.setSource(MtopResponse.ResponseSource.FRESH_CACHE);
        }
        l.e("Network.MtopRequestBusinessUpgrade", "AsyncReq: [callback] from: " + mtopResponse.getSource(), new Object[0]);
        return mtopResponse;
    }

    public final ec.f e(GdmOceanNetScene gdmOceanNetScene, MtopResponse mtopResponse, MtopBusiness mtopBusiness) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1230971898")) {
            return (ec.f) iSurgeon.surgeon$dispatch("1230971898", new Object[]{this, gdmOceanNetScene, mtopResponse, mtopBusiness});
        }
        try {
            if (y51.c.b().a().isDebug()) {
                JSONObject dataJsonObject = mtopResponse.getDataJsonObject();
                String string = CodeInputView.EMPTY_TEXT;
                if (dataJsonObject != null) {
                    string = dataJsonObject.toString();
                }
                l.e("Network.MtopRequestBusinessUpgrade", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " mtop response retCode: " + mtopResponse.getRetCode() + " retMsg: " + mtopResponse.getRetMsg() + " data: " + string, new Object[0]);
            }
        } catch (Throwable unused) {
        }
        try {
            l.e("Network.MtopRequestBusinessUpgrade", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " mtop response retCode " + mtopResponse.getRetCode(), new Object[0]);
            if (x.a(mtopResponse.getRetCode(), "ANDROID_SYS_NETWORK_ERROR")) {
                if (gdmOceanNetScene.getRetryInterval() > 0 && Looper.getMainLooper() != Looper.myLooper()) {
                    boolean z10 = f7804e;
                    if (z10) {
                        l.e("Network.MtopRequestBusinessUpgrade", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " sleep " + gdmOceanNetScene.getRetryInterval(), new Object[0]);
                    }
                    Thread.sleep(gdmOceanNetScene.getRetryInterval());
                    if (z10) {
                        l.e("Network.MtopRequestBusinessUpgrade", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " sleep end", new Object[0]);
                    }
                }
                return g(gdmOceanNetScene, mtopBusiness);
            }
        } catch (Exception e10) {
            l.d("Network.MtopRequestBusinessUpgrade", e10, new Object[0]);
        }
        ec.f fVarA = f(gdmOceanNetScene).a(mtopResponse, gdmOceanNetScene);
        fVarA.f13128c.f13160m = this.f7808d;
        return fVarA;
    }

    public final lc.b f(GdmOceanNetScene gdmOceanNetScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1320615432")) {
            return (lc.b) iSurgeon.surgeon$dispatch("1320615432", new Object[]{this, gdmOceanNetScene});
        }
        return gdmOceanNetScene.isOptimizeParseResponse() ? new h() : new g();
    }

    public final ec.f g(GdmOceanNetScene gdmOceanNetScene, MtopBusiness mtopBusiness) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879975298")) {
            return (ec.f) iSurgeon.surgeon$dispatch("-879975298", new Object[]{this, gdmOceanNetScene, mtopBusiness});
        }
        try {
            mtopBusiness.setConnectionTimeoutMilliSecond(15);
            mtopBusiness.setSocketTimeoutMilliSecond(15);
            return f(gdmOceanNetScene).a(mtopBusiness.syncRequest(), gdmOceanNetScene);
        } catch (Exception e10) {
            l.d("Network.MtopRequestBusinessUpgrade", e10, new Object[0]);
            return new ec.f(8, 1000, 500, CodeInputView.EMPTY_TEXT);
        } catch (NoClassDefFoundError unused) {
            return new ec.f(8, 1000, 500, CodeInputView.EMPTY_TEXT);
        } catch (NoSuchFieldError unused2) {
            return new ec.f(8, 1000, 500, CodeInputView.EMPTY_TEXT);
        }
    }

    public final MtopResponse h(MtopBusiness mtopBusiness) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-571189047")) {
            return (MtopResponse) iSurgeon.surgeon$dispatch("-571189047", new Object[]{this, mtopBusiness});
        }
        mtopBusiness.registerListener(new SyncRequestMtopListenerImpl());
        MtopResponse mtopResponseSyncRequest = mtopBusiness.syncRequest();
        this.f7808d = true;
        return mtopResponseSyncRequest;
    }
}
