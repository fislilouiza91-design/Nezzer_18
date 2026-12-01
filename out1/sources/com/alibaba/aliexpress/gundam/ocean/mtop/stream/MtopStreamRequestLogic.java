package com.alibaba.aliexpress.gundam.ocean.mtop.stream;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.g0;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.netengine.config.GdmEngineMode;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.aliexpress.gundam.ocean.mtop.g;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.MtopStreamRequestLogic;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamFinishResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.pageflashservice.IPageFlashService;
import com.aliexpress.service.task.task.TaskStats;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.taobao.tao.remotebusiness.IInteractingListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.stream.IMtopStreamListener;
import com.taobao.tao.stream.MtopBaseStreamEvent;
import com.taobao.tao.stream.MtopStreamErrorEvent;
import com.taobao.tao.stream.MtopStreamFinishEvent;
import com.taobao.tao.stream.MtopStreamResponse;
import d61.e;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import kc.c;
import ke.i;
import mc.b;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.util.f;
import mtopsdk.network.domain.NetworkStats;
import nh1.j;
import sc.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"LongLogTag"})
public final class MtopStreamRequestLogic {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f7820c = dn.a.a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Handler f7821d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MtopBusiness f7822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GdmOceanNetScene f7823b;

    public static class MtopListenerImpl implements IMtopStreamListener, IInteractingListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private final nc.a callback;
        private final MtopBusiness mtopBusiness;
        private final GdmOceanNetScene netScene;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ MtopStreamErrorEvent f7824a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ boolean f7825b;

            public a(MtopStreamErrorEvent mtopStreamErrorEvent, boolean z10) {
                this.f7824a = mtopStreamErrorEvent;
                this.f7825b = z10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                f fVar;
                String strValueOf;
                MtopListenerImpl mtopListenerImpl = MtopListenerImpl.this;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1070977000")) {
                    iSurgeon.surgeon$dispatch("-1070977000", new Object[]{this});
                    return;
                }
                MtopStreamErrorEvent mtopStreamErrorEvent = this.f7824a;
                if (mtopStreamErrorEvent != null) {
                    try {
                        fVar = ((MtopBaseStreamEvent) mtopStreamErrorEvent).mtopStat;
                    } catch (Throwable th2) {
                        l.c("Network.MtopStreamRequestLogic", d8.b.a("trackError error: ", th2), new Object[0]);
                        return;
                    }
                } else {
                    fVar = null;
                }
                ec.l lVarA = MtopStreamRequestLogic.a(mtopListenerImpl.netScene, fVar, mtopStreamErrorEvent != null ? ((MtopBaseStreamEvent) mtopStreamErrorEvent).headerFields : null);
                String customUrl = lVarA.f13148a;
                if (customUrl == null) {
                    customUrl = mtopListenerImpl.netScene.getCustomUrl();
                }
                if (this.f7825b) {
                    strValueOf = String.valueOf(com.alibaba.aliexpress.gundam.ocean.mtop.b.a());
                } else {
                    strValueOf = String.valueOf(mtopStreamErrorEvent != null ? Integer.valueOf(((MtopBaseStreamEvent) mtopStreamErrorEvent).responseCode) : "GUNDAM_EMPTY");
                }
                String str = mtopStreamErrorEvent != null ? ((MtopBaseStreamEvent) mtopStreamErrorEvent).retMsg : "GUNDAM_EMPTY";
                Properties properties = new Properties();
                properties.put(AHECanIUseDataParser.AHE_API_TYPE, customUrl);
                properties.put("errorCode", strValueOf);
                if (!TextUtils.isEmpty(str)) {
                    properties.put(AHESnapshotModel.KEY_ERROR_MSG, str);
                }
                String str2 = lVarA.f13150c;
                if (!TextUtils.isEmpty(str2)) {
                    properties.put("connectionType", str2);
                }
                mtopListenerImpl.appendJsonError(properties, mtopStreamErrorEvent);
                properties.put("streamMode", Boolean.TRUE.toString());
                d.a(properties, mtopListenerImpl.netScene);
                i.d("Network_Error", properties);
            }
        }

        public class b implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ MtopStreamErrorEvent f7827a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f7828b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f7829c;

            public b(MtopStreamErrorEvent mtopStreamErrorEvent, int i10, Object obj) {
                this.f7827a = mtopStreamErrorEvent;
                this.f7828b = i10;
                this.f7829c = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1416535833")) {
                    iSurgeon.surgeon$dispatch("1416535833", new Object[]{this});
                } else {
                    MtopListenerImpl.this.invokeOnError(this.f7827a, this.f7828b, this.f7829c);
                }
            }
        }

        public MtopListenerImpl(GdmOceanNetScene gdmOceanNetScene, nc.a aVar, MtopBusiness mtopBusiness) {
            this.netScene = gdmOceanNetScene;
            this.callback = aVar;
            this.mtopBusiness = mtopBusiness;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void appendJsonError(Properties properties, MtopBaseStreamEvent mtopBaseStreamEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1015471171")) {
                iSurgeon.surgeon$dispatch("1015471171", new Object[]{this, properties, mtopBaseStreamEvent});
                return;
            }
            if (mtopBaseStreamEvent != null) {
                String str = mtopBaseStreamEvent.retCode;
                f fVar = mtopBaseStreamEvent.mtopStat;
                String str2 = fVar != null ? fVar.j1 : "GUNDAM_EMPTY";
                if (!TextUtils.isEmpty(str)) {
                    properties.put("mtopRetCode", str);
                }
                if (!TextUtils.isEmpty(str2)) {
                    properties.put("eagleEyeTraceId", str2);
                }
                properties.put("netErrorCode", String.valueOf(mtopBaseStreamEvent.netErrorCode));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void invokeOnError(MtopStreamErrorEvent mtopStreamErrorEvent, int i10, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1263110476")) {
                iSurgeon.surgeon$dispatch("-1263110476", new Object[]{this, mtopStreamErrorEvent, Integer.valueOf(i10), obj});
            } else if (this.callback != null) {
                this.callback.onError(new GdmMtopStreamErrorResponse(mtopStreamErrorEvent, i10, obj, wrapException(mtopStreamErrorEvent), MtopStreamRequestLogic.a(this.netScene, mtopStreamErrorEvent != null ? ((MtopBaseStreamEvent) mtopStreamErrorEvent).mtopStat : null, mtopStreamErrorEvent != null ? ((MtopBaseStreamEvent) mtopStreamErrorEvent).headerFields : null)));
            }
        }

        private boolean isStatusSuccessful(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "383607337")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("383607337", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
            }
            return i10 >= 200 && i10 < 300;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$1(MtopStreamErrorEvent mtopStreamErrorEvent, int i10, Object obj) {
            boolean zRefreshAccessToken = refreshAccessToken(mtopStreamErrorEvent, i10, obj);
            MtopStreamRequestLogic.c(mtopStreamErrorEvent);
            com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPostExecuteForStream(this.netScene);
            trackError(mtopStreamErrorEvent, zRefreshAccessToken);
            if (zRefreshAccessToken) {
                return;
            }
            invokeOnError(mtopStreamErrorEvent, i10, obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFinish$2(MtopStreamFinishEvent mtopStreamFinishEvent, int i10, Object obj) {
            MtopStreamRequestLogic.c(mtopStreamFinishEvent);
            com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPostExecuteForStream(this.netScene);
            if (this.callback != null) {
                this.callback.onFinish(new GdmMtopStreamFinishResponse(mtopStreamFinishEvent, i10, obj, MtopStreamRequestLogic.a(this.netScene, mtopStreamFinishEvent != null ? ((MtopBaseStreamEvent) mtopStreamFinishEvent).mtopStat : null, mtopStreamFinishEvent != null ? ((MtopBaseStreamEvent) mtopStreamFinishEvent).headerFields : null)));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceiveData$0(MtopStreamResponse mtopStreamResponse, int i10, Object obj) {
            JSONObject jSONObject;
            boolean z10 = mtopStreamResponse != null && mtopStreamResponse.isApiSuccess();
            if (z10) {
                try {
                    jSONObject = JSON.parseObject(new String(mtopStreamResponse.bytedata)).getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
                } catch (Exception e10) {
                    l.d("Network.MtopStreamRequestLogic", e10, new Object[0]);
                    jSONObject = null;
                }
            } else {
                jSONObject = null;
            }
            if (this.callback != null) {
                GdmMtopStreamResponse gdmMtopStreamResponse = new GdmMtopStreamResponse(mtopStreamResponse, i10, obj, z10, jSONObject, MtopStreamRequestLogic.a(this.netScene, mtopStreamResponse != null ? mtopStreamResponse.mtopStat : null, mtopStreamResponse != null ? mtopStreamResponse.headerFields : null));
                com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPostExecuteForStream(this.netScene, gdmMtopStreamResponse);
                this.callback.onReceiveData(gdmMtopStreamResponse);
                MtopStreamRequestLogic.d(mtopStreamResponse, gdmMtopStreamResponse);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$refreshAccessToken$3(MtopStreamErrorEvent mtopStreamErrorEvent, int i10, Object obj, d61.f.b bVar) {
            try {
                boolean zC = com.alibaba.aliexpress.gundam.ocean.mtop.b.c();
                l.c("Network.MtopStreamRequestLogic", "refreshAccessToken, success: %s, apiName: %s", new Object[]{Boolean.valueOf(zC), this.netScene.getApiName()});
                if (!zC) {
                    MtopStreamRequestLogic.f7821d.post(new b(mtopStreamErrorEvent, i10, obj));
                } else if (com.alibaba.aliexpress.gundam.init.b.c() && !mc.a.a().c(this.netScene)) {
                    mc.a.a().d(this.netScene);
                    l.c("Network.MtopStreamRequestLogic", "refreshAccessToken success and retry asyncStreamModeRequest, netScene: %s", new Object[]{this.netScene});
                    this.netScene.asyncStreamModeRequest(this.callback);
                }
                return null;
            } catch (Exception e10) {
                l.d("Network.MtopStreamRequestLogic", e10, new Object[0]);
                return null;
            }
        }

        private boolean refreshAccessToken(final MtopStreamErrorEvent mtopStreamErrorEvent, final int i10, final Object obj) {
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "440937955")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("440937955", new Object[]{this, mtopStreamErrorEvent, Integer.valueOf(i10), obj})).booleanValue();
            }
            if (mtopStreamErrorEvent == null || (str = ((MtopBaseStreamEvent) mtopStreamErrorEvent).retCode) == null || !mtopsdk.mtop.util.a.c(str)) {
                return false;
            }
            e.b().f(new d61.f.a() { // from class: mc.g
                public final Object run(d61.f.b bVar) {
                    return this.f14722a.lambda$refreshAccessToken$3(mtopStreamErrorEvent, i10, obj, (d61.f.e) bVar);
                }
            }, d61.d.a.e);
            return true;
        }

        private void trackError(MtopStreamErrorEvent mtopStreamErrorEvent, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1688007177")) {
                iSurgeon.surgeon$dispatch("-1688007177", new Object[]{this, mtopStreamErrorEvent, Boolean.valueOf(z10)});
            } else {
                com.alibaba.aliexpress.gundam.ocean.a.a().b(new a(mtopStreamErrorEvent, z10));
            }
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0090  */
        private Exception wrapException(MtopBaseStreamEvent mtopBaseStreamEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1728030188")) {
                return (Exception) iSurgeon.surgeon$dispatch("-1728030188", new Object[]{this, mtopBaseStreamEvent});
            }
            try {
                String str = mtopBaseStreamEvent.retCode;
                String str2 = mtopBaseStreamEvent.retMsg;
                int i10 = mtopBaseStreamEvent.responseCode;
                int iA = com.alibaba.aliexpress.gundam.ocean.mtop.b.b(i10) ? com.alibaba.aliexpress.gundam.ocean.mtop.b.a() : i10;
                if (!MtopStreamRequestLogic.b(str) && !isStatusSuccessful(iA)) {
                    GdmServerStatusException gdmServerStatusException = new GdmServerStatusException(i10, str2, this.netScene.getApiName());
                    if (com.alibaba.aliexpress.gundam.ocean.mtop.b.b(i10)) {
                        gdmServerStatusException.setNeedRefreshToken(true);
                    }
                    return gdmServerStatusException;
                }
            } catch (Exception e10) {
                l.d("Network.MtopStreamRequestLogic", e10, new Object[0]);
            }
            GdmOceanServerHeaderException gdmOceanServerHeaderException = new GdmOceanServerHeaderException(null, null, null, null, null);
            try {
                String str3 = mtopBaseStreamEvent.retCode;
                String str4 = mtopBaseStreamEvent.retMsg;
                if (mtopsdk.mtop.util.a.b(str3) || MtopStreamRequestLogic.b(str3)) {
                    str4 = null;
                } else {
                    l.e("Network.MtopStreamRequestLogic", "error message " + str4, new Object[0]);
                    if (x.a(str4, "AE_DEFAULT_BIZ_ERROR_MSG")) {
                        str4 = null;
                    }
                }
                return new GdmOceanServerHeaderException(String.valueOf(MtopStreamRequestLogic.b(str3) ? "200" : g.c(str3)), str4, MtopStreamRequestLogic.b(str3) ? "200" : g.b(str3), null, null);
            } catch (Exception e11) {
                l.d("Network.MtopStreamRequestLogic", e11, new Object[0]);
                return gdmOceanServerHeaderException;
            }
        }

        private void wrapperStreamCallback(Runnable runnable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1498627620")) {
                iSurgeon.surgeon$dispatch("-1498627620", new Object[]{this, runnable});
                return;
            }
            if (runnable == null) {
                return;
            }
            if (!this.netScene.isEnableThreadSwitchOpt()) {
                runnable.run();
                return;
            }
            int i10 = a.f7831a[this.netScene.mtopStreamCallbackThreadType().ordinal()];
            if (i10 == 1) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    runnable.run();
                    return;
                } else {
                    MtopStreamRequestLogic.f7821d.post(runnable);
                    return;
                }
            }
            if (i10 == 2) {
                Handler handlerB = mc.b.a().b();
                if (handlerB == null || !mc.b.a().c()) {
                    runnable.run();
                    return;
                } else {
                    handlerB.post(runnable);
                    return;
                }
            }
            if (i10 != 3) {
                if (i10 == 4) {
                    runnable.run();
                }
                runnable.run();
            } else {
                Handler threadSwitchOptCustomHandler = this.netScene.getThreadSwitchOptCustomHandler();
                if (threadSwitchOptCustomHandler != null) {
                    threadSwitchOptCustomHandler.post(runnable);
                } else {
                    runnable.run();
                }
            }
        }

        public void onError(final MtopStreamErrorEvent mtopStreamErrorEvent, final int i10, final Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1329248140")) {
                iSurgeon.surgeon$dispatch("1329248140", new Object[]{this, mtopStreamErrorEvent, Integer.valueOf(i10), obj});
            } else {
                final int i11 = 0;
                wrapperStreamCallback(new Runnable() { // from class: mc.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i11) {
                            case 0:
                                ((MtopStreamRequestLogic.MtopListenerImpl) this).lambda$onError$1((MtopStreamErrorEvent) mtopStreamErrorEvent, i10, obj);
                                return;
                            default:
                                j jVar = (j) mtopStreamErrorEvent;
                                int i12 = i10;
                                Runnable runnable = (Runnable) obj;
                                sh1.f fVar = (sh1.f) this;
                                uh1.a aVar = fVar.f;
                                try {
                                    try {
                                        th1.d dVar = fVar.c;
                                        Objects.requireNonNull(dVar);
                                        aVar.f(new com.aliexpress.android.tracking.ui.render.b(dVar, 3));
                                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) fVar.a.getSystemService("connectivity")).getActiveNetworkInfo();
                                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                                            aVar.f(new sh1.b(fVar, jVar, i12));
                                        } else {
                                            fVar.a(jVar, i12);
                                        }
                                        break;
                                    } catch (SynchronizationException unused) {
                                        fVar.d.a(jVar, i12 + 1);
                                        break;
                                    }
                                    return;
                                } finally {
                                    runnable.run();
                                }
                        }
                    }
                });
            }
        }

        public void onFinish(final MtopStreamFinishEvent mtopStreamFinishEvent, final int i10, final Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-252968560")) {
                iSurgeon.surgeon$dispatch("-252968560", new Object[]{this, mtopStreamFinishEvent, Integer.valueOf(i10), obj});
            } else {
                wrapperStreamCallback(new Runnable() { // from class: mc.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14726a.lambda$onFinish$2(mtopStreamFinishEvent, i10, obj);
                    }
                });
            }
        }

        public void onInteract(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-493886583")) {
                iSurgeon.surgeon$dispatch("-493886583", new Object[]{this, str});
            } else if (((MtopBuilder) this.mtopBusiness).mtopProp.disableCookie && "retry".equals(str)) {
                ((MtopBuilder) this.mtopBusiness).mtopProp.disableCookie = false;
            }
        }

        public void onReceiveData(final MtopStreamResponse mtopStreamResponse, BaseOutDo baseOutDo, final int i10, final Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1281064260")) {
                iSurgeon.surgeon$dispatch("1281064260", new Object[]{this, mtopStreamResponse, baseOutDo, Integer.valueOf(i10), obj});
            } else {
                wrapperStreamCallback(new Runnable() { // from class: mc.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14713a.lambda$onReceiveData$0(mtopStreamResponse, i10, obj);
                    }
                });
            }
        }
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7831a;

        static {
            int[] iArr = new int[GdmOceanNetScene.MtopStreamCallbackThreadType.values().length];
            f7831a = iArr;
            try {
                iArr[GdmOceanNetScene.MtopStreamCallbackThreadType.MAIN_THREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7831a[GdmOceanNetScene.MtopStreamCallbackThreadType.ASYNC_HANDLER_THREAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7831a[GdmOceanNetScene.MtopStreamCallbackThreadType.CUSTOM_ASYNC_HANDLER_THREAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7831a[GdmOceanNetScene.MtopStreamCallbackThreadType.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public MtopStreamRequestLogic(GdmOceanNetScene gdmOceanNetScene) {
        char c10;
        String apiName;
        String apiVersion;
        String[] strArrSplit;
        long jUptimeMillis;
        long jUptimeMillis2;
        String strA;
        int i10;
        MtopBusiness mtopBusiness;
        boolean z10 = f7820c;
        long jUptimeMillis3 = z10 ? SystemClock.uptimeMillis() : 0L;
        this.f7823b = gdmOceanNetScene;
        long jUptimeMillis4 = z10 ? SystemClock.uptimeMillis() : 0L;
        c.b(gdmOceanNetScene);
        if (z10) {
            l.e("Network.MtopStreamRequestLogic", a50.a.d(new StringBuilder("GdmMteeUtil.addSecurityDataForMtop cost "), SystemClock.uptimeMillis() - jUptimeMillis4, "ms"), new Object[0]);
        }
        jUptimeMillis4 = z10 ? SystemClock.uptimeMillis() : jUptimeMillis4;
        com.alibaba.aliexpress.gundam.ocean.mtop.f fVar = new com.alibaba.aliexpress.gundam.ocean.mtop.f();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-870946040")) {
            iSurgeon.surgeon$dispatch("-870946040", new Object[]{this});
            c10 = 1;
        } else {
            String strB = com.alibaba.aliexpress.gundam.ocean.mtop.a.c().b(gdmOceanNetScene.getApiName(), gdmOceanNetScene.getApiVersion());
            if (strB != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-538352095")) {
                    c10 = 1;
                    strArrSplit = (String[]) iSurgeon2.surgeon$dispatch("-538352095", new Object[]{this, strB});
                } else {
                    c10 = 1;
                    if (!strB.contains("/")) {
                        l.c("Network.MtopStreamRequestLogic", "error for orange api config", new Object[0]);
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
            l.e("Network.MtopStreamRequestLogic", a50.a.d(new StringBuilder("mapNewMtopApi cost "), SystemClock.uptimeMillis() - jUptimeMillis4, "ms"), new Object[0]);
        }
        com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPreExecute(gdmOceanNetScene);
        jUptimeMillis4 = z10 ? SystemClock.uptimeMillis() : jUptimeMillis4;
        MtopRequest mtopRequestA = fVar.a(gdmOceanNetScene);
        if (z10) {
            long jUptimeMillis5 = SystemClock.uptimeMillis();
            l.e("Network.MtopStreamRequestLogic", a50.a.d(new StringBuilder("netScene2MtopRequest cost "), jUptimeMillis5 - jUptimeMillis4, "ms"), new Object[0]);
            jUptimeMillis4 = jUptimeMillis5;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1688521402")) {
            Object[] objArr = new Object[3];
            objArr[0] = this;
            objArr[c10] = gdmOceanNetScene;
            objArr[2] = mtopRequestA;
            mtopBusiness = (MtopBusiness) iSurgeon3.surgeon$dispatch("1688521402", objArr);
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
                l.e("Network.MtopStreamRequestLogic", a50.a.d(new StringBuilder("Mtop.instance cost "), SystemClock.uptimeMillis() - jUptimeMillis2, "ms"), new Object[0]);
            }
            MethodEnum methodEnum = x.a(gdmOceanNetScene.getNetType(), "POST") ? MethodEnum.POST : MethodEnum.GET;
            jUptimeMillis2 = z10 ? SystemClock.uptimeMillis() : jUptimeMillis2;
            MtopBusiness mtopBusinessReqMethod = MtopBusiness.build(mtopInstance, mtopRequestA, anet.channel.g.j()).streamMode(true).headers(com.alibaba.aliexpress.gundam.ocean.mtop.c.d().a(gdmOceanNetScene)).reqMethod(methodEnum);
            int streamModeFirstStageTimeout = gdmOceanNetScene.getStreamModeFirstStageTimeout();
            int streamModeSubsequentStageTimeout = gdmOceanNetScene.getStreamModeSubsequentStageTimeout();
            if (streamModeFirstStageTimeout > 0 && streamModeSubsequentStageTimeout > 0) {
                mtopBusinessReqMethod.setSocketTimeoutMilliSecond(streamModeFirstStageTimeout, streamModeSubsequentStageTimeout);
            }
            if (gdmOceanNetScene.getHandlerForMtop() != null) {
                mtopBusinessReqMethod.handler(gdmOceanNetScene.getHandlerForMtop());
            } else if (gdmOceanNetScene.isAsyncCallbackInStreamMode()) {
                mtopBusinessReqMethod.handler(b.a().b());
            }
            if (gdmOceanNetScene.isEnableThreadSwitchOpt()) {
                mtopBusinessReqMethod.useThreadSwitchOpt(true);
            }
            if (!gdmOceanNetScene.isEnableCookie()) {
                mtopBusinessReqMethod.disableCookie(true);
            }
            if (z10) {
                l.e("Network.MtopStreamRequestLogic", a50.a.d(new StringBuilder("mtopInstance.build cost "), SystemClock.uptimeMillis() - jUptimeMillis2, "ms"), new Object[0]);
            }
            if (TextUtils.isEmpty(gdmOceanNetScene.getHost())) {
                tx1.a aVar = mtopInstance.d;
                strA = aVar.F.a(aVar.c);
            } else {
                strA = gdmOceanNetScene.getHost();
                mtopBusinessReqMethod.setCustomDomain(strA);
            }
            jUptimeMillis2 = z10 ? SystemClock.uptimeMillis() : jUptimeMillis2;
            String strB2 = com.alibaba.aliexpress.gundam.ocean.mtop.c.d().b(gdmOceanNetScene, strA);
            if (z10) {
                l.e("Network.MtopStreamRequestLogic", a50.a.d(new StringBuilder("getHeaderStr cost "), SystemClock.uptimeMillis() - jUptimeMillis2, "ms"), new Object[0]);
            }
            mtopBusinessReqMethod.setReqBizExt(strB2);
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
                l.e("Network.MtopStreamRequestLogic", a50.a.d(new StringBuilder("generateMtopBusiness cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
            } else {
                i10 = 0;
            }
            mtopBusiness = mtopBusinessReqMethod;
        }
        this.f7822a = mtopBusiness;
        if (z10) {
            long jUptimeMillis6 = SystemClock.uptimeMillis();
            l.e("Network.MtopStreamRequestLogic", a50.a.d(com.alibaba.sky.auth.user.pojo.a.b("Network.MtopStreamRequestLogic", a50.a.d(new StringBuilder("generateMtopBusiness cost "), jUptimeMillis6 - jUptimeMillis4, "ms"), "MtopRequestBusinessUpgrade() cost ", new Object[i10]), jUptimeMillis6 - jUptimeMillis3, "ms"), new Object[i10]);
        }
    }

    public static ec.l a(GdmOceanNetScene gdmOceanNetScene, f fVar, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1462826394")) {
            return (ec.l) iSurgeon.surgeon$dispatch("-1462826394", new Object[]{gdmOceanNetScene, fVar, map});
        }
        ec.l lVar = new ec.l();
        lVar.f13148a = gdmOceanNetScene.getMtopApiName();
        if (fVar != null) {
            long jE = f.e();
            long jCurrentTimeMillis = System.currentTimeMillis();
            lVar.f13164q = jCurrentTimeMillis - (jE - fVar.E);
            lVar.f13165r = jCurrentTimeMillis - (jE - fVar.L);
            lVar.f13153f = fVar.c;
            lVar.f13169v = fVar.S;
            lVar.f13170w = fVar.T;
            lVar.f13152e = fVar.d;
            NetworkStats networkStats = fVar.Z0;
            if (networkStats != null) {
                lVar.f13150c = networkStats.connectionType;
                lVar.f13154g = networkStats.ip_port;
                lVar.f13158k = networkStats.recvSize;
                lVar.f13157j = networkStats.sendSize;
                lVar.f13156i = networkStats.firstDataTime;
                lVar.f13171x = networkStats.oneWayTime_ANet;
            }
            if (map != null) {
                try {
                    if (map.containsKey("eagleeye-traceid")) {
                        lVar.f13161n = (String) ((List) map.get("eagleeye-traceid")).get(0);
                    } else if (map.containsKey("x-eagleeye-id")) {
                        lVar.f13161n = (String) ((List) map.get("x-eagleeye-id")).get(0);
                    } else if (map.containsKey("EagleEye-TraceId")) {
                        lVar.f13161n = (String) ((List) map.get("EagleEye-TraceId")).get(0);
                    }
                    lVar.f13162o = (String) ((List) map.get("s-rt")).get(0);
                    List list = (List) map.get("s-rt2");
                    if (list != null) {
                        if (list.size() == 1) {
                            lVar.f13163p = (String) list.get(0);
                            lVar.f13167t = (String) list.get(0);
                        } else if (list.size() == 2) {
                            lVar.f13163p = ((String) list.get(0)) + "," + ((String) list.get(1));
                            lVar.f13167t = (String) list.get(0);
                            lVar.f13168u = (String) list.get(1);
                        }
                    }
                } catch (Exception e10) {
                    l.d("Network.MtopStreamRequestLogic", e10, new Object[0]);
                }
            }
        }
        lVar.f13151d = GdmEngineMode.MtopEngine;
        lVar.f13159l = false;
        return lVar;
    }

    public static boolean b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "444104303")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("444104303", new Object[]{str})).booleanValue();
        }
        HashMap map = mtopsdk.mtop.util.a.a;
        return "SUCCESS".equals(str);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0059 -> B:20:0x005a). Please report as a decompilation issue!!! */
    public static void c(MtopBaseStreamEvent mtopBaseStreamEvent) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-53045518")) {
            iSurgeon.surgeon$dispatch("-53045518", new Object[]{mtopBaseStreamEvent});
            return;
        }
        try {
            if (g0.b(mtopBaseStreamEvent)) {
                Map map = mtopBaseStreamEvent.headerFields;
                if (map.get("Date") != null) {
                    i10 = Date.parse((String) ((List) map.get("Date")).get(0));
                } else if (map.get("date") != null) {
                    i10 = Date.parse((String) ((List) map.get("date")).get(0));
                } else {
                    i10 = -1;
                }
            } else {
                i10 = -1;
            }
        } catch (Exception e10) {
            l.d("Network.MtopStreamRequestLogic", e10, new Object[i10]);
        }
        if (i10 == -1) {
            return;
        }
        com.alibaba.aliexpress.gundam.ocean.a.a().b(new mc.c(i10));
    }

    public static void d(MtopStreamResponse mtopStreamResponse, GdmMtopStreamResponse gdmMtopStreamResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "670151692")) {
            iSurgeon.surgeon$dispatch("670151692", new Object[]{mtopStreamResponse, gdmMtopStreamResponse});
            return;
        }
        try {
            boolean z10 = f7820c;
            long jNanoTime = z10 ? System.nanoTime() : 0L;
            IPageFlashService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IPageFlashService.class);
            if (serviceInstance != null && serviceInstance.enableLocalDataFromNet() && mtopStreamResponse != null) {
                ec.l lVar = gdmMtopStreamResponse.statisticData;
                serviceInstance.saveLocalDataFromNetIfNeed(gdmMtopStreamResponse.jsonObject, mtopStreamResponse.api, lVar != null ? lVar.f13161n : null);
            }
            if (z10) {
                l.e("PFApiTime_Stream", (System.nanoTime() - jNanoTime) + "ns", new Object[0]);
            }
        } catch (Throwable th2) {
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, th2.toString());
            i.u("PageFlashNetStreamAPi", map);
        }
    }

    public static String e(MtopStreamRequestLogic mtopStreamRequestLogic) {
        String str;
        mtopStreamRequestLogic.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-46922780")) {
            return (String) iSurgeon.surgeon$dispatch("-46922780", new Object[]{mtopStreamRequestLogic});
        }
        MtopBusiness mtopBusiness = mtopStreamRequestLogic.f7822a;
        if (mtopBusiness != null) {
            try {
                MtopNetworkProp mtopNetworkProp = ((MtopBuilder) mtopBusiness).mtopProp;
                if (mtopNetworkProp != null && (str = mtopNetworkProp.customDomain) != null) {
                    return str;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        tx1.a aVar = Mtop.g("INNER").d;
        return aVar.F.a(aVar.c);
    }

    public final void f(nc.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "271775167")) {
            iSurgeon.surgeon$dispatch("271775167", new Object[]{this, aVar});
            return;
        }
        GdmOceanNetScene gdmOceanNetScene = this.f7823b;
        l.e("Network.MtopStreamRequestLogic", "asyncRequestMtop, netScene: %s", new Object[]{gdmOceanNetScene});
        MtopBusiness mtopBusiness = this.f7822a;
        mtopBusiness.registerListener(new MtopListenerImpl(gdmOceanNetScene, aVar, mtopBusiness));
        mtopBusiness.startRequest();
    }

    public final void g(nc.a aVar) {
        char c10;
        Object obj;
        MtopNetworkProp mtopNetworkProp;
        GdmOceanNetScene gdmOceanNetScene = this.f7823b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206693531")) {
            iSurgeon.surgeon$dispatch("1206693531", new Object[]{this, aVar});
            return;
        }
        try {
            TaskStats taskStats = gdmOceanNetScene.getTaskStats();
            if (taskStats != null) {
                taskStats.mtopRequestTime = SystemClock.uptimeMillis();
            }
            boolean z10 = f7820c;
            if (z10) {
                l.e("Network.MtopStreamRequestLogic", "[" + gdmOceanNetScene.getReqId() + "] mtopApi " + gdmOceanNetScene.getApiName(), new Object[0]);
                StringBuilder sb2 = new StringBuilder("[");
                sb2.append(gdmOceanNetScene.getReqId());
                sb2.append("] header begin:=====================");
                l.e("Network.MtopStreamRequestLogic", sb2.toString(), new Object[0]);
                MtopBusiness mtopBusiness = this.f7822a;
                Map map = (mtopBusiness == null || (mtopNetworkProp = ((MtopBuilder) mtopBusiness).mtopProp) == null) ? null : mtopNetworkProp.requestHeaders;
                if (map != null) {
                    for (String str : map.keySet()) {
                        l.e("Network.MtopStreamRequestLogic", "[" + gdmOceanNetScene.getReqId() + "]    " + str + ":  " + ((String) map.get(str)), new Object[0]);
                    }
                }
                l.e("Network.MtopStreamRequestLogic", "[" + gdmOceanNetScene.getReqId() + "] header end:=====================", new Object[0]);
            }
            long jUptimeMillis = z10 ? SystemClock.uptimeMillis() : 0L;
            f(aVar);
            if (z10) {
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                c10 = 2;
                try {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("[");
                    obj = null;
                    try {
                        sb3.append(gdmOceanNetScene.getReqId());
                        sb3.append("] request api ");
                        sb3.append(gdmOceanNetScene.getApiName());
                        sb3.append(" asyncRequestMtop cost ");
                        sb3.append(jUptimeMillis2 - jUptimeMillis);
                        sb3.append("ms");
                        l.e("Network.MtopStreamRequestLogic", sb3.toString(), new Object[0]);
                    } catch (Exception e10) {
                        e = e10;
                        l.c("Network.MtopStreamRequestLogic", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " exception: " + e, new Object[0]);
                    } catch (NoClassDefFoundError e11) {
                        e = e11;
                        l.c("Network.MtopStreamRequestLogic", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " exception: " + e, new Object[0]);
                    } catch (NoSuchFieldError e12) {
                        e = e12;
                        l.c("Network.MtopStreamRequestLogic", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " exception: " + e, new Object[0]);
                    }
                } catch (Exception e13) {
                    e = e13;
                    obj = null;
                    l.c("Network.MtopStreamRequestLogic", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " exception: " + e, new Object[0]);
                } catch (NoClassDefFoundError e14) {
                    e = e14;
                    obj = null;
                    l.c("Network.MtopStreamRequestLogic", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " exception: " + e, new Object[0]);
                } catch (NoSuchFieldError e15) {
                    e = e15;
                    obj = null;
                    l.c("Network.MtopStreamRequestLogic", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " exception: " + e, new Object[0]);
                }
            } else {
                c10 = 2;
                obj = null;
            }
            if (z10) {
                jUptimeMillis = SystemClock.uptimeMillis();
            }
            if (z10) {
                l.e("Network.MtopStreamRequestLogic", "[" + gdmOceanNetScene.getReqId() + "]request api " + gdmOceanNetScene.getApiName() + " generateGundamResponse cost " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms", new Object[0]);
            }
        } catch (Exception e16) {
            e = e16;
            c10 = 2;
        } catch (NoClassDefFoundError e17) {
            e = e17;
            c10 = 2;
        } catch (NoSuchFieldError e18) {
            e = e18;
            c10 = 2;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-252397385")) {
            iSurgeon2.surgeon$dispatch("-252397385", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "1154824270")) {
            com.alibaba.aliexpress.gundam.ocean.a.a().b(new mc.d(this, gdmOceanNetScene));
            return;
        }
        Object[] objArr = new Object[4];
        objArr[0] = this;
        objArr[1] = gdmOceanNetScene;
        objArr[c10] = "mtop";
        objArr[3] = obj;
        iSurgeon3.surgeon$dispatch("1154824270", objArr);
    }
}
