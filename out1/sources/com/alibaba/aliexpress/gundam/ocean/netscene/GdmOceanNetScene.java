package com.alibaba.aliexpress.gundam.ocean.netscene;

import android.annotation.SuppressLint;
import android.os.Environment;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmNeedLoginException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.TaskStats;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import java.io.File;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"LongLogTag"})
public abstract class GdmOceanNetScene<T> extends e<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static boolean DEBUG = dn.a.a;
    private static final String TAG = "Network.GdmOceanNetScene";
    private static final String URL_STRING = "/openapi/param2/%s/aliexpress.mobile/%s/";
    protected String apiMethod;
    protected String apiName;
    protected String apiTag;
    protected String apiVersion;
    private boolean asyncCallbackInStreamMode;
    private GdmOceanNetSceneCachePolicyTypeEnum cachePolicyType;
    private Handler handlerForMtop;
    protected String host;
    private boolean isDelayUnregisterLister;
    private boolean isNeedAddMteeHeader;
    private boolean isNeedCombineDuplicatedReqs;
    private String mMiniWua;
    protected TaskStats mTaskStats;
    private String mWua;
    protected String mtopApiName;
    protected String mtopApiVersion;
    private boolean mtopForce;
    private MtopStreamCallbackThreadType mtopStreamCallbackThreadType;
    private boolean notDownCosmos;
    protected final boolean optimizeParseResponse;
    protected final boolean streamMode;
    private int streamModeFirstStageTimeout;
    private int streamModeSubsequentStageTimeout;
    protected String wholeUrl;

    public enum GdmOceanNetSceneCachePolicyTypeEnum {
        NONE(0),
        SERVER_SETTING(1),
        CLIENT_SETTING(2);

        private int policyType;

        GdmOceanNetSceneCachePolicyTypeEnum(int i10) {
            this.policyType = i10;
        }

        public int getPolicyType() {
            return this.policyType;
        }
    }

    public enum MtopStreamCallbackThreadType {
        MAIN_THREAD,
        ASYNC_HANDLER_THREAD,
        CUSTOM_ASYNC_HANDLER_THREAD,
        NONE
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1261408819")) {
                iSurgeon.surgeon$dispatch("1261408819", new Object[]{this});
            } else {
                sc.e.d(GdmOceanNetScene.this);
            }
        }
    }

    public GdmOceanNetScene(String str, String str2, String str3, String str4) {
        this.streamModeFirstStageTimeout = 0;
        this.streamModeSubsequentStageTimeout = 0;
        this.asyncCallbackInStreamMode = false;
        this.isDelayUnregisterLister = false;
        this.mtopStreamCallbackThreadType = MtopStreamCallbackThreadType.ASYNC_HANDLER_THREAD;
        this.streamMode = false;
        this.optimizeParseResponse = false;
        this.apiTag = str;
        this.apiName = str2;
        this.apiVersion = str3;
        this.apiMethod = str4;
        this.isNeedAddMteeHeader = false;
        this.isNeedCombineDuplicatedReqs = false;
        this.mtopForce = false;
        this.cachePolicyType = GdmOceanNetSceneCachePolicyTypeEnum.NONE;
        addCommonParam();
    }

    private void addHandleH5ApiTrack(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2049348546")) {
            iSurgeon.surgeon$dispatch("-2049348546", new Object[]{this, str, str2});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("apiName", str);
            map.put("apiVersion", str2);
            map.put("isApiMtopSupport", com.alibaba.aliexpress.gundam.ocean.mtop.a.c().e(str, "100") ? "true" : "false");
            ke.i.u("NetworkHandleH5Api", map);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void checkOceanHeaderStatus(MtopResponse mtopResponse) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1894201193")) {
            iSurgeon.surgeon$dispatch("1894201193", new Object[]{this, mtopResponse});
        } else if (this.optimizeParseResponse) {
            this.rr.f7837b.f7843d = com.alibaba.aliexpress.gundam.ocean.mtop.h.b(mtopResponse);
            if (getResultType().equals(GdmOceanParam2Result.class)) {
                f.b(this.rr.f7837b.f7843d, getApiTag());
            }
        }
    }

    private String getSystemLocale() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-875581106")) {
            return (String) iSurgeon.surgeon$dispatch("-875581106", new Object[]{this});
        }
        return tg0.i.i() + "_" + tg0.e.q().t();
    }

    private void handleH5Api() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1920600852")) {
            iSurgeon.surgeon$dispatch("-1920600852", new Object[]{this});
            return;
        }
        if (TextUtils.equals(getApiName(), "MobileApiService.callApiWithTokenH5") || TextUtils.equals(getApiName(), "MobileApiService.callApiWithoutTokenH5")) {
            String strA = this.rr.f7836a.a("apiName");
            String strA2 = this.rr.f7836a.a("apiVersion");
            if (x.c(strA)) {
                return;
            }
            addHandleH5ApiTrack(strA, strA2);
            if (x.f(strA2) || com.alibaba.aliexpress.gundam.ocean.mtop.a.c().e(strA, "100")) {
                this.apiName = strA;
                if (x.f(strA2)) {
                    this.apiVersion = strA2;
                }
                this.notDownCosmos = true;
                if (x.f(this.rr.f7836a.a("asac"))) {
                    this.isNeedAddMteeHeader = true;
                }
            }
        }
    }

    public void addCommonParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596194312")) {
            iSurgeon.surgeon$dispatch("-596194312", new Object[]{this});
            return;
        }
        putRequest("_lang", sc.c.a());
        putRequest("_currency", sc.a.a());
        putRequest("_saasRegion", d20.a.a.d());
        putRequest("_systemLang", getSystemLocale());
        putRequest("_isDarkMode", dh0.f.d() ? "1" : SplashScreen.track.spmD);
    }

    public void asyncRequest(b61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1560684403")) {
            iSurgeon.surgeon$dispatch("-1560684403", new Object[]{this, bVar});
        } else {
            if (this.streamMode) {
                throw new IllegalStateException("The streamMode is true, Use asyncStreamModeRequest method instead");
            }
            hc.f.d().k(this).h(bVar, true).f().u();
        }
    }

    public void asyncStreamModeRequest(nc.a aVar) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1443851183")) {
            iSurgeon.surgeon$dispatch("1443851183", new Object[]{this, aVar});
        } else {
            if (!this.streamMode) {
                throw new GdmBaseException("The streamMode should be true with asyncStreamModeRequest method");
            }
            tokenAndLoginCheck();
            mc.a.a().e(this, aVar);
        }
    }

    public boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-997449540")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-997449540", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public String getApiKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-168556726") ? (String) iSurgeon.surgeon$dispatch("-168556726", new Object[]{this}) : y51.c.b().c().c();
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.e
    public String getApiName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1415892938") ? (String) iSurgeon.surgeon$dispatch("-1415892938", new Object[]{this}) : this.apiName;
    }

    public String getApiTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1797636859") ? (String) iSurgeon.surgeon$dispatch("-1797636859", new Object[]{this}) : this.apiTag;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.e
    public String getApiVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "22626115") ? (String) iSurgeon.surgeon$dispatch("22626115", new Object[]{this}) : this.apiVersion;
    }

    public GdmOceanNetSceneCachePolicyTypeEnum getCachePolicyType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1695247877") ? (GdmOceanNetSceneCachePolicyTypeEnum) iSurgeon.surgeon$dispatch("-1695247877", new Object[]{this}) : this.cachePolicyType;
    }

    public String getCombineRequestKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "65142752") ? (String) iSurgeon.surgeon$dispatch("65142752", new Object[]{this}) : getCombineRequestKey(this.rr.f7836a.b());
    }

    public String getDomain() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1461549225")) {
            return (String) iSurgeon.surgeon$dispatch("1461549225", new Object[]{this});
        }
        String str = this.wholeUrl;
        if (str != null) {
            return str;
        }
        return getOceanDomain() + URL_STRING + getApiKey();
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.e
    public Class<T> getEntityClass() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "416228295")) {
            return (Class) iSurgeon.surgeon$dispatch("416228295", new Object[]{this});
        }
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (DEBUG) {
            System.out.println("Network.GdmOceanNetScene, into getEntityClass() method, getClass(): " + getClass() + ", getGenericSuperclass: " + genericSuperclass);
        }
        if (genericSuperclass instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        }
        return null;
    }

    public Handler getHandlerForMtop() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "842308882") ? (Handler) iSurgeon.surgeon$dispatch("842308882", new Object[]{this}) : this.handlerForMtop;
    }

    public String getHost() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1485929997") ? (String) iSurgeon.surgeon$dispatch("1485929997", new Object[]{this}) : this.host;
    }

    public String getMiniWua() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1821620131")) {
            return (String) iSurgeon.surgeon$dispatch("-1821620131", new Object[]{this});
        }
        if (TextUtils.isEmpty(this.mMiniWua)) {
            synchronized (this) {
                try {
                    if (TextUtils.isEmpty(this.mMiniWua)) {
                        this.mMiniWua = com.alibaba.aliexpress.gundam.ocean.h.d(com.aidc.immortal.a.f6247a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.mMiniWua;
    }

    public JSONObject getMtop2OceanHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1102470330") ? (JSONObject) iSurgeon.surgeon$dispatch("1102470330", new Object[]{this}) : this.rr.f7837b.f7843d;
    }

    public String getMtopApiName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1808307634") ? (String) iSurgeon.surgeon$dispatch("-1808307634", new Object[]{this}) : this.mtopApiName;
    }

    public String getMtopApiVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "497397291") ? (String) iSurgeon.surgeon$dispatch("497397291", new Object[]{this}) : this.mtopApiVersion;
    }

    public MtopResponse getMtopResponse() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2104208183") ? (MtopResponse) iSurgeon.surgeon$dispatch("-2104208183", new Object[]{this}) : this.rr.f7837b.f7842c;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.e
    public String getNetType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1632195096") ? (String) iSurgeon.surgeon$dispatch("-1632195096", new Object[]{this}) : this.apiMethod;
    }

    public String getOceanDomain() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1347111853") ? (String) iSurgeon.surgeon$dispatch("-1347111853", new Object[]{this}) : y51.c.b().c().a();
    }

    public String getProfile() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1889790950")) {
            return (String) iSurgeon.surgeon$dispatch("-1889790950", new Object[]{this});
        }
        return null;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.e
    public T getResponse() throws GdmRequestException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-788423752")) {
            return (T) iSurgeon.surgeon$dispatch("-788423752", new Object[]{this});
        }
        if (this.rr.f7837b.f7840a != null) {
            if (getResultType().equals(String.class)) {
                return (T) this.rr.f7837b.f7840a;
            }
            if (this.rr.f7837b.f7840a instanceof GdmOceanParam2Result) {
                if (getEntityClass() == null) {
                    if (DEBUG) {
                        System.err.println("Network.GdmOceanNetScenegetResponse, getEntityClass(): null");
                    }
                    return null;
                }
                if (DEBUG) {
                    System.out.println("Network.GdmOceanNetScenegetResponse, getEntityClass(): " + getEntityClass());
                }
                return (T) ((GdmOceanParam2Result) this.rr.f7837b.f7840a).getBody(getEntityClass());
            }
        }
        return null;
    }

    public GdmOceanParam2Result.Head getResponseHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1407035600")) {
            return (GdmOceanParam2Result.Head) iSurgeon.surgeon$dispatch("1407035600", new Object[]{this});
        }
        if (!this.optimizeParseResponse && this.rr.f7837b.f7840a != null && !getResultType().equals(String.class)) {
            Object obj = this.rr.f7837b.f7840a;
            if (obj instanceof GdmOceanParam2Result) {
                return ((GdmOceanParam2Result) obj).head;
            }
        }
        return null;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.e
    public Class<?> getResultType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2015312241") ? (Class) iSurgeon.surgeon$dispatch("2015312241", new Object[]{this}) : GdmOceanParam2Result.class;
    }

    public int getStreamModeFirstStageTimeout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-991158222") ? ((Integer) iSurgeon.surgeon$dispatch("-991158222", new Object[]{this})).intValue() : this.streamModeFirstStageTimeout;
    }

    public int getStreamModeSubsequentStageTimeout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "843320691") ? ((Integer) iSurgeon.surgeon$dispatch("843320691", new Object[]{this})).intValue() : this.streamModeSubsequentStageTimeout;
    }

    public TaskStats getTaskStats() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "182309791") ? (TaskStats) iSurgeon.surgeon$dispatch("182309791", new Object[]{this}) : this.mTaskStats;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.e
    public String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-111201312") ? (String) iSurgeon.surgeon$dispatch("-111201312", new Object[]{this}) : String.format(getDomain(), this.apiVersion, this.apiName);
    }

    public final String getWua() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1765733964")) {
            return (String) iSurgeon.surgeon$dispatch("-1765733964", new Object[]{this});
        }
        if (TextUtils.isEmpty(this.mWua)) {
            synchronized (this) {
                try {
                    if (TextUtils.isEmpty(this.mWua)) {
                        this.mWua = com.alibaba.aliexpress.gundam.ocean.h.g(com.aidc.immortal.a.f6247a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.mWua;
    }

    public boolean isAsyncCallbackInStreamMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "130341814") ? ((Boolean) iSurgeon.surgeon$dispatch("130341814", new Object[]{this})).booleanValue() : this.asyncCallbackInStreamMode;
    }

    public boolean isDataImportApi() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-652872812")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-652872812", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public boolean isDelayUnregisterLister() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1119208427") ? ((Boolean) iSurgeon.surgeon$dispatch("-1119208427", new Object[]{this})).booleanValue() : this.isDelayUnregisterLister;
    }

    public boolean isMock() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1345310537") ? ((Boolean) iSurgeon.surgeon$dispatch("1345310537", new Object[]{this})).booleanValue() : y51.c.b().a().c();
    }

    public boolean isMtopForce() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1075293500") ? ((Boolean) iSurgeon.surgeon$dispatch("1075293500", new Object[]{this})).booleanValue() : this.mtopForce;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.e
    public boolean isNeedAddMteeHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-113210560") ? ((Boolean) iSurgeon.surgeon$dispatch("-113210560", new Object[]{this})).booleanValue() : this.isNeedAddMteeHeader;
    }

    public boolean isNeedCombineDuplicatedReqs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-456248664") ? ((Boolean) iSurgeon.surgeon$dispatch("-456248664", new Object[]{this})).booleanValue() : this.isNeedCombineDuplicatedReqs;
    }

    public boolean isNotDownCosmos() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-43372512") ? ((Boolean) iSurgeon.surgeon$dispatch("-43372512", new Object[]{this})).booleanValue() : this.notDownCosmos;
    }

    public boolean isOptimizeParseResponse() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1418422904") ? ((Boolean) iSurgeon.surgeon$dispatch("-1418422904", new Object[]{this})).booleanValue() : this.optimizeParseResponse;
    }

    public MtopStreamCallbackThreadType mtopStreamCallbackThreadType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1411238673") ? (MtopStreamCallbackThreadType) iSurgeon.surgeon$dispatch("1411238673", new Object[]{this}) : this.mtopStreamCallbackThreadType;
    }

    public boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "681999602")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("681999602", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public T optimizeParseResponse(ec.f fVar) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1591445741")) {
            return (T) iSurgeon.surgeon$dispatch("1591445741", new Object[]{this, fVar});
        }
        long jUptimeMillis = DEBUG ? SystemClock.uptimeMillis() : 0L;
        if (DEBUG) {
            l.e(TAG, "[" + getReqId() + "] request api " + getApiName() + " " + getClass().getSimpleName() + ".parseResponse returnType:" + getResultType(), new Object[0]);
        }
        this.rr.f7837b.f7840a = fVar.f13136k;
        checkOceanHeaderStatus(fVar.f13137l);
        long jUptimeMillis2 = DEBUG ? SystemClock.uptimeMillis() : 0L;
        T t7 = (T) fVar.f13136k;
        if (DEBUG) {
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(getReqId());
            sb2.append("] request api ");
            sb2.append(getApiName());
            sb2.append(" ");
            sb2.append(getClass().getSimpleName());
            sb2.append(".getResponse cost ");
            l.e(TAG, a50.a.d(sb2, jUptimeMillis3 - jUptimeMillis2, "ms"), new Object[0]);
        }
        if (DEBUG) {
            long jUptimeMillis4 = SystemClock.uptimeMillis();
            StringBuilder sb3 = new StringBuilder("[");
            sb3.append(getReqId());
            sb3.append("] request api ");
            sb3.append(getApiName());
            sb3.append(" ");
            sb3.append(getClass().getSimpleName());
            sb3.append(".parseResponse cost ");
            l.e(TAG, a50.a.d(sb3, jUptimeMillis4 - jUptimeMillis, "ms"), new Object[0]);
        }
        return t7;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.e
    public final T parseResponse(ec.f fVar) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "578975050")) {
            return (T) iSurgeon.surgeon$dispatch("578975050", new Object[]{this, fVar});
        }
        return this.optimizeParseResponse ? optimizeParseResponse(fVar) : parseResponse(fVar.f13133h);
    }

    public boolean removeAPICache() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1651335153") ? ((Boolean) iSurgeon.surgeon$dispatch("1651335153", new Object[]{this})).booleanValue() : oc.b.a.b(getProfile()).a(this);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0105  */
    /* JADX WARN: Code duplicated, block: B:39:0x0109  */
    /* JADX WARN: Code duplicated, block: B:42:0x0111  */
    /* JADX WARN: Code duplicated, block: B:45:0x0125  */
    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.e
    public T request() throws GdmBaseException {
        T tB;
        boolean z10;
        TaskStats taskStats;
        String strC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1240493424")) {
            return (T) iSurgeon.surgeon$dispatch("-1240493424", new Object[]{this});
        }
        if (this.streamMode) {
            throw new IllegalStateException("The streamMode is true, Use asyncStreamModeRequest method instead");
        }
        long jUptimeMillis = DEBUG ? SystemClock.uptimeMillis() : 0L;
        long jUptimeMillis2 = DEBUG ? SystemClock.uptimeMillis() : 0L;
        tokenAndLoginCheck();
        if (DEBUG) {
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            StringBuilder sb2 = new StringBuilder(" request api ");
            sb2.append(getApiName());
            sb2.append(" tokenAndLoginCheck cost ");
            l.e(TAG, a50.a.d(sb2, jUptimeMillis3 - jUptimeMillis2, "ms"), new Object[0]);
        }
        handleH5Api();
        if (isMock()) {
            String str = "mock/" + getClass().getSimpleName() + ".json";
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Environment.getExternalStorageDirectory());
            sb3.append("/");
            sb3.append(str);
            tB = new File(sb3.toString()).exists() ? (T) oc.b.a.b("com.alibaba.aliexpress.gundam.ocean.net.mock.GdmMockNetImpl").b(this) : oc.b.a.b(getProfile()).b(this);
            z10 = false;
        } else {
            if (getCacheTTL() <= 0 || (strC = pc.a.d(com.aidc.immortal.a.f6247a).c(this)) == null) {
                tB = null;
            } else {
                long cacheTTL = getCacheTTL();
                setCacheTTL(0L);
                T response = parseResponse(strC);
                setCacheTTL(cacheTTL);
                if (response != null) {
                    l.e("GdmNetScene", "NS getFromCache: " + getUrl(), new Object[0]);
                    tB = response;
                    z10 = true;
                } else {
                    tB = response;
                }
                if (tB == null) {
                    if (DEBUG) {
                        jUptimeMillis2 = SystemClock.uptimeMillis();
                    }
                    taskStats = this.mTaskStats;
                    if (taskStats != null) {
                        taskStats.gdmnetRequestTime = SystemClock.uptimeMillis();
                    }
                    Object objB = oc.b.a.b(getProfile()).b(this);
                    if (taskStats != null) {
                        taskStats.gdmnetRequestEndTime = SystemClock.uptimeMillis();
                    }
                    if (DEBUG) {
                        long jUptimeMillis4 = SystemClock.uptimeMillis();
                        StringBuilder sb4 = new StringBuilder(" request api ");
                        sb4.append(getApiName());
                        sb4.append(" GdmINet.Factory.getNet(getProfile()).request cost ");
                        l.e(TAG, a50.a.d(sb4, jUptimeMillis4 - jUptimeMillis2, "ms"), new Object[0]);
                    }
                    tB = (T) objB;
                }
            }
            z10 = false;
            if (tB == null) {
                if (DEBUG) {
                    jUptimeMillis2 = SystemClock.uptimeMillis();
                }
                taskStats = this.mTaskStats;
                if (taskStats != null) {
                    taskStats.gdmnetRequestTime = SystemClock.uptimeMillis();
                }
                Object objB2 = oc.b.a.b(getProfile()).b(this);
                if (taskStats != null) {
                    taskStats.gdmnetRequestEndTime = SystemClock.uptimeMillis();
                }
                if (DEBUG) {
                    long jUptimeMillis5 = SystemClock.uptimeMillis();
                    StringBuilder sb5 = new StringBuilder(" request api ");
                    sb5.append(getApiName());
                    sb5.append(" GdmINet.Factory.getNet(getProfile()).request cost ");
                    l.e(TAG, a50.a.d(sb5, jUptimeMillis5 - jUptimeMillis2, "ms"), new Object[0]);
                }
                tB = (T) objB2;
            }
        }
        if (!z10) {
            com.alibaba.aliexpress.gundam.ocean.a.a().b(new a());
        }
        if (DEBUG) {
            long jUptimeMillis6 = SystemClock.uptimeMillis();
            StringBuilder sb6 = new StringBuilder("request api ");
            sb6.append(getApiName());
            sb6.append(" ");
            sb6.append(getClass().getSimpleName());
            sb6.append(".request cost ");
            l.e(TAG, a50.a.d(sb6, jUptimeMillis6 - jUptimeMillis, "ms"), new Object[0]);
        }
        return (T) tB;
    }

    public void setApiName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735705600")) {
            iSurgeon.surgeon$dispatch("1735705600", new Object[]{this, str});
        } else {
            this.apiName = str;
        }
    }

    public void setApiVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408473861")) {
            iSurgeon.surgeon$dispatch("-1408473861", new Object[]{this, str});
        } else {
            this.apiVersion = str;
        }
    }

    public void setAsyncCallbackInStreamMode(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605517154")) {
            iSurgeon.surgeon$dispatch("1605517154", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.asyncCallbackInStreamMode = z10;
        }
    }

    public void setCachePolicyType(GdmOceanNetSceneCachePolicyTypeEnum gdmOceanNetSceneCachePolicyTypeEnum) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1780959581")) {
            iSurgeon.surgeon$dispatch("1780959581", new Object[]{this, gdmOceanNetSceneCachePolicyTypeEnum});
        } else {
            this.cachePolicyType = gdmOceanNetSceneCachePolicyTypeEnum;
        }
    }

    public void setDelayUnregisterLister(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-769529117")) {
            iSurgeon.surgeon$dispatch("-769529117", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isDelayUnregisterLister = z10;
        }
    }

    public void setHandlerForMtop(Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484873432")) {
            iSurgeon.surgeon$dispatch("484873432", new Object[]{this, handler});
        } else {
            this.handlerForMtop = handler;
        }
    }

    public void setHost(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1473567119")) {
            iSurgeon.surgeon$dispatch("-1473567119", new Object[]{this, str});
        } else {
            this.host = str;
        }
    }

    public void setMtopApiName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1772054248")) {
            iSurgeon.surgeon$dispatch("1772054248", new Object[]{this, str});
        } else {
            this.mtopApiName = str;
        }
    }

    public void setMtopApiVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-877659885")) {
            iSurgeon.surgeon$dispatch("-877659885", new Object[]{this, str});
        } else {
            this.mtopApiVersion = str;
        }
    }

    public void setMtopForce(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1507696284")) {
            iSurgeon.surgeon$dispatch("1507696284", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.mtopForce = z10;
        }
    }

    public void setNeedCombineDuplicatedReqs(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "601081520")) {
            iSurgeon.surgeon$dispatch("601081520", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isNeedCombineDuplicatedReqs = z10;
        }
    }

    public void setNotDownCosmos(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-367888328")) {
            iSurgeon.surgeon$dispatch("-367888328", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.notDownCosmos = z10;
        }
    }

    public void setStreamCallbackThreadType(MtopStreamCallbackThreadType mtopStreamCallbackThreadType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-665652759")) {
            iSurgeon.surgeon$dispatch("-665652759", new Object[]{this, mtopStreamCallbackThreadType});
        } else {
            this.mtopStreamCallbackThreadType = mtopStreamCallbackThreadType;
        }
    }

    public void setStreamModeSocketTimeout(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1002608592")) {
            iSurgeon.surgeon$dispatch("-1002608592", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            this.streamModeFirstStageTimeout = i10;
            this.streamModeSubsequentStageTimeout = i11;
        }
    }

    public void setTaskStats(TaskStats taskStats) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-409591905")) {
            iSurgeon.surgeon$dispatch("-409591905", new Object[]{this, taskStats});
        } else {
            this.mTaskStats = taskStats;
        }
    }

    public void tokenAndLoginCheck() throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1593089948")) {
            iSurgeon.surgeon$dispatch("1593089948", new Object[]{this});
            return;
        }
        if (checkLogin() && com.aidc.immortal.a.f6248b == null) {
            throw new GdmNeedLoginException("Not logged in, please sign in first.");
        }
        if ((checkLogin() || needToken()) && com.aidc.immortal.a.f6248b != null) {
            putRequest("access_token", com.aidc.immortal.a.f6248b);
            try {
                long jUptimeMillis = DEBUG ? SystemClock.uptimeMillis() : 0L;
                GdmNetConfig.p(com.aidc.immortal.a.f6247a, com.aidc.immortal.a.f6248b, com.aidc.immortal.a.f6249c, null);
                if (DEBUG) {
                    l.e(TAG, " request api " + getApiName() + " GdmNetConfig.updateUserInfo cost " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms", new Object[0]);
                }
            } catch (Exception e10) {
                l.c("GdmOceanNetScene", "token " + com.aidc.immortal.a.f6248b, new Object[0]);
                l.d("GdmOceanNetScene", e10, new Object[0]);
            }
        }
    }

    public String getCombineRequestKey(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-761528197")) {
            return (String) iSurgeon.surgeon$dispatch("-761528197", new Object[]{this, map});
        }
        StringBuilder sb2 = new StringBuilder(256);
        sb2.append(this.apiName);
        sb2.append(this.apiVersion);
        sb2.append("{");
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && value != null) {
                    try {
                        sb2.append(key);
                        sb2.append(":");
                        sb2.append(value);
                        sb2.append(",");
                    } catch (Throwable th2) {
                        l.d(TAG, th2, new Object[0]);
                    }
                }
            }
            int length = sb2.length();
            if (length > 1) {
                sb2.deleteCharAt(length - 1);
            }
        }
        sb2.append("}");
        l.e(TAG, "GdmOceanNetScene.hash: " + sb2.toString(), new Object[0]);
        return com.aidc.immortal.b.b(sb2.toString());
    }

    /* JADX WARN: Code duplicated, block: B:42:0x013c  */
    /* JADX WARN: Code duplicated, block: B:45:0x014b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0185  */
    /* JADX WARN: Code duplicated, block: B:52:0x019a  */
    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.e
    public T parseResponse(String str) throws GdmBaseException {
        long j10;
        long jUptimeMillis;
        T response;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1498702155")) {
            return (T) iSurgeon.surgeon$dispatch("1498702155", new Object[]{this, str});
        }
        long jUptimeMillis2 = DEBUG ? SystemClock.uptimeMillis() : 0L;
        Class<?> resultType = getResultType();
        if (DEBUG) {
            l.e(TAG, "[" + getReqId() + "] request api " + getApiName() + " " + getClass().getSimpleName() + ".parseResponse returnType:" + resultType, new Object[0]);
        }
        if (String.class.equals(resultType)) {
            this.rr.f7837b.f7840a = str;
            jUptimeMillis = 0;
        } else {
            try {
                if (DEBUG) {
                    try {
                        jUptimeMillis = SystemClock.uptimeMillis();
                    } catch (JSONException e10) {
                        e = e10;
                        jUptimeMillis = 0;
                        j10 = 0;
                        try {
                            int i10 = ie.a.f14040a;
                            Map map = (Map) JSON.parseObject(str, HashMap.class);
                            map.put("body", "{serverexception}");
                            this.rr.f7837b.f7840a = JSON.parseObject(JSON.toJSONString(map).replace("\"body\":\"{serverexception}\"", "\"body\":{}").replace("\\\"", "\"").replace("\"head\":\"{", "\"head\":{").replace("}\"}", "}}"), resultType);
                        } catch (Exception unused) {
                            new GdmRequestException(GdmRequestException.CODE_JSONPROCESS_EXCEPTION, e.getMessage(), e, getApiName());
                        }
                        checkOceanHeaderStatus();
                        if (DEBUG) {
                            jUptimeMillis = SystemClock.uptimeMillis();
                        }
                        response = getResponse();
                        if (DEBUG) {
                            long jUptimeMillis3 = SystemClock.uptimeMillis();
                            StringBuilder sb2 = new StringBuilder("[");
                            sb2.append(getReqId());
                            sb2.append("] request api ");
                            sb2.append(getApiName());
                            sb2.append(" ");
                            sb2.append(getClass().getSimpleName());
                            sb2.append(".getResponse cost ");
                            l.e(TAG, a50.a.d(sb2, jUptimeMillis3 - jUptimeMillis, "ms"), new Object[0]);
                        }
                        if (response != null) {
                            pc.a.d(com.aidc.immortal.a.f6247a).f(this, str);
                        }
                        if (DEBUG) {
                            long jUptimeMillis4 = SystemClock.uptimeMillis();
                            StringBuilder sb3 = new StringBuilder("[");
                            sb3.append(getReqId());
                            sb3.append("] request api ");
                            sb3.append(getApiName());
                            sb3.append(" ");
                            sb3.append(getClass().getSimpleName());
                            sb3.append(".parseResponse cost ");
                            l.e(TAG, a50.a.d(sb3, jUptimeMillis4 - jUptimeMillis2, "ms"), new Object[0]);
                        }
                        return response;
                    }
                } else {
                    jUptimeMillis = 0;
                }
                try {
                    d dVar = this.rr.f7837b;
                    int i11 = ie.a.f14040a;
                    dVar.f7840a = JSON.parseObject(str, resultType);
                    if (DEBUG) {
                        long jUptimeMillis5 = SystemClock.uptimeMillis();
                        StringBuilder sb4 = new StringBuilder("[");
                        j10 = 0;
                        try {
                            sb4.append(getReqId());
                            sb4.append("] request api ");
                            sb4.append(getApiName());
                            sb4.append(" JsonUtil.json2pojo cost ");
                            sb4.append(jUptimeMillis5 - jUptimeMillis);
                            sb4.append("ms, returnType:");
                            sb4.append(resultType);
                            l.e(TAG, sb4.toString(), new Object[0]);
                        } catch (JSONException e11) {
                            e = e11;
                            int i12 = ie.a.f14040a;
                            Map map2 = (Map) JSON.parseObject(str, HashMap.class);
                            map2.put("body", "{serverexception}");
                            this.rr.f7837b.f7840a = JSON.parseObject(JSON.toJSONString(map2).replace("\"body\":\"{serverexception}\"", "\"body\":{}").replace("\\\"", "\"").replace("\"head\":\"{", "\"head\":{").replace("}\"}", "}}"), resultType);
                        }
                    }
                } catch (JSONException e12) {
                    e = e12;
                    j10 = 0;
                    int i13 = ie.a.f14040a;
                    Map map3 = (Map) JSON.parseObject(str, HashMap.class);
                    map3.put("body", "{serverexception}");
                    this.rr.f7837b.f7840a = JSON.parseObject(JSON.toJSONString(map3).replace("\"body\":\"{serverexception}\"", "\"body\":{}").replace("\\\"", "\"").replace("\"head\":\"{", "\"head\":{").replace("}\"}", "}}"), resultType);
                    checkOceanHeaderStatus();
                    if (DEBUG) {
                        jUptimeMillis = SystemClock.uptimeMillis();
                    }
                    response = getResponse();
                    if (DEBUG) {
                        long jUptimeMillis6 = SystemClock.uptimeMillis();
                        StringBuilder sb5 = new StringBuilder("[");
                        sb5.append(getReqId());
                        sb5.append("] request api ");
                        sb5.append(getApiName());
                        sb5.append(" ");
                        sb5.append(getClass().getSimpleName());
                        sb5.append(".getResponse cost ");
                        l.e(TAG, a50.a.d(sb5, jUptimeMillis6 - jUptimeMillis, "ms"), new Object[0]);
                    }
                    if (response != null) {
                        pc.a.d(com.aidc.immortal.a.f6247a).f(this, str);
                    }
                    if (DEBUG) {
                        long jUptimeMillis7 = SystemClock.uptimeMillis();
                        StringBuilder sb6 = new StringBuilder("[");
                        sb6.append(getReqId());
                        sb6.append("] request api ");
                        sb6.append(getApiName());
                        sb6.append(" ");
                        sb6.append(getClass().getSimpleName());
                        sb6.append(".parseResponse cost ");
                        l.e(TAG, a50.a.d(sb6, jUptimeMillis7 - jUptimeMillis2, "ms"), new Object[0]);
                    }
                    return response;
                }
            } catch (JSONException e13) {
                e = e13;
                j10 = 0;
                jUptimeMillis = 0;
            }
            checkOceanHeaderStatus();
            if (DEBUG) {
                jUptimeMillis = SystemClock.uptimeMillis();
            }
            response = getResponse();
            if (DEBUG) {
                long jUptimeMillis8 = SystemClock.uptimeMillis();
                StringBuilder sb7 = new StringBuilder("[");
                sb7.append(getReqId());
                sb7.append("] request api ");
                sb7.append(getApiName());
                sb7.append(" ");
                sb7.append(getClass().getSimpleName());
                sb7.append(".getResponse cost ");
                l.e(TAG, a50.a.d(sb7, jUptimeMillis8 - jUptimeMillis, "ms"), new Object[0]);
            }
            if (response != null && getCacheTTL() > j10) {
                pc.a.d(com.aidc.immortal.a.f6247a).f(this, str);
            }
            if (DEBUG) {
                long jUptimeMillis9 = SystemClock.uptimeMillis();
                StringBuilder sb8 = new StringBuilder("[");
                sb8.append(getReqId());
                sb8.append("] request api ");
                sb8.append(getApiName());
                sb8.append(" ");
                sb8.append(getClass().getSimpleName());
                sb8.append(".parseResponse cost ");
                l.e(TAG, a50.a.d(sb8, jUptimeMillis9 - jUptimeMillis2, "ms"), new Object[0]);
            }
            return response;
        }
        j10 = 0;
        checkOceanHeaderStatus();
        if (DEBUG) {
            jUptimeMillis = SystemClock.uptimeMillis();
        }
        response = getResponse();
        if (DEBUG) {
            long jUptimeMillis10 = SystemClock.uptimeMillis();
            StringBuilder sb9 = new StringBuilder("[");
            sb9.append(getReqId());
            sb9.append("] request api ");
            sb9.append(getApiName());
            sb9.append(" ");
            sb9.append(getClass().getSimpleName());
            sb9.append(".getResponse cost ");
            l.e(TAG, a50.a.d(sb9, jUptimeMillis10 - jUptimeMillis, "ms"), new Object[0]);
        }
        if (response != null) {
            pc.a.d(com.aidc.immortal.a.f6247a).f(this, str);
        }
        if (DEBUG) {
            long jUptimeMillis11 = SystemClock.uptimeMillis();
            StringBuilder sb10 = new StringBuilder("[");
            sb10.append(getReqId());
            sb10.append("] request api ");
            sb10.append(getApiName());
            sb10.append(" ");
            sb10.append(getClass().getSimpleName());
            sb10.append(".parseResponse cost ");
            l.e(TAG, a50.a.d(sb10, jUptimeMillis11 - jUptimeMillis2, "ms"), new Object[0]);
        }
        return response;
    }

    public void checkOceanHeaderStatus() throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "359195812")) {
            iSurgeon.surgeon$dispatch("359195812", new Object[]{this});
        } else {
            if (this.rr.f7837b.f7840a == null || !getResultType().equals(GdmOceanParam2Result.class)) {
                return;
            }
            f.a((GdmOceanParam2Result) this.rr.f7837b.f7840a, getApiTag());
        }
    }

    public GdmOceanNetScene(String str, String str2, String str3, String str4, boolean z10) {
        this.streamModeFirstStageTimeout = 0;
        this.streamModeSubsequentStageTimeout = 0;
        this.asyncCallbackInStreamMode = false;
        this.isDelayUnregisterLister = false;
        this.mtopStreamCallbackThreadType = MtopStreamCallbackThreadType.ASYNC_HANDLER_THREAD;
        this.streamMode = z10;
        this.optimizeParseResponse = false;
        this.apiTag = str;
        this.apiName = str2;
        this.apiVersion = str3;
        this.apiMethod = str4;
        this.isNeedAddMteeHeader = false;
        this.isNeedCombineDuplicatedReqs = false;
        this.mtopForce = false;
        this.cachePolicyType = GdmOceanNetSceneCachePolicyTypeEnum.NONE;
        addCommonParam();
    }

    public GdmOceanNetScene(boolean z10, String str, String str2, String str3, String str4) {
        this.streamModeFirstStageTimeout = 0;
        this.streamModeSubsequentStageTimeout = 0;
        this.asyncCallbackInStreamMode = false;
        this.isDelayUnregisterLister = false;
        this.mtopStreamCallbackThreadType = MtopStreamCallbackThreadType.ASYNC_HANDLER_THREAD;
        this.streamMode = false;
        this.optimizeParseResponse = z10;
        this.apiTag = str;
        this.apiName = str2;
        this.apiVersion = str3;
        this.apiMethod = str4;
        this.isNeedAddMteeHeader = false;
        this.isNeedCombineDuplicatedReqs = false;
        this.mtopForce = false;
        this.cachePolicyType = GdmOceanNetSceneCachePolicyTypeEnum.NONE;
        addCommonParam();
    }

    public GdmOceanNetScene(String str) {
        this.streamModeFirstStageTimeout = 0;
        this.streamModeSubsequentStageTimeout = 0;
        this.asyncCallbackInStreamMode = false;
        this.isDelayUnregisterLister = false;
        this.mtopStreamCallbackThreadType = MtopStreamCallbackThreadType.ASYNC_HANDLER_THREAD;
        this.streamMode = false;
        this.optimizeParseResponse = false;
        this.wholeUrl = str;
        this.isNeedAddMteeHeader = false;
        this.isNeedCombineDuplicatedReqs = false;
        this.mtopForce = false;
        this.cachePolicyType = GdmOceanNetSceneCachePolicyTypeEnum.NONE;
        addCommonParam();
    }
}
