package com.aliexpress.android.aehome.page.repo;

import android.util.Log;
import aq0.a0;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.CurrencyUtil;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.service.task.task.BusinessResult;
import com.taobao.tao.stream.MtopStreamResponse;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class RemoteHomeDataSource implements q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kotlin.e a = kotlin.f.b(new RemoteHomeDataSource$streamMerger$2(this));

    public static final class a implements HomeStreamMergeSession.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final f a;

        @NotNull
        public final HomeRepositoryImpl$executeStreamInternal$2 b;

        @Nullable
        public p c;

        @Nullable
        public HomeStreamAttachState d;

        /* JADX INFO: renamed from: com.aliexpress.android.aehome.page.repo.RemoteHomeDataSource$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0038a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[HomeStreamAttachState.values().length];
                iArr[HomeStreamAttachState.INITIATED.ordinal()] = 1;
                iArr[HomeStreamAttachState.RIDE_IN_FLIGHT.ordinal()] = 2;
                iArr[HomeStreamAttachState.REUSE_COMPLETED.ordinal()] = 3;
                a = iArr;
            }
        }

        public a(@NotNull f fVar, @NotNull HomeRepositoryImpl$executeStreamInternal$2 homeRepositoryImpl$executeStreamInternal$2) {
            kotlin.jvm.internal.i.f(fVar, "request");
            this.a = fVar;
            this.b = homeRepositoryImpl$executeStreamInternal$2;
        }

        @Override // com.aliexpress.android.aehome.page.repo.HomeStreamMergeSession.b
        public final void a(@NotNull GdmMtopStreamResponse gdmMtopStreamResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1761837819")) {
                iSurgeon.surgeon$dispatch("1761837819", new Object[]{this, gdmMtopStreamResponse});
                return;
            }
            p pVar = this.c;
            if (pVar != null) {
                pVar.d(gdmMtopStreamResponse);
            }
            JSONObject jSONObject = gdmMtopStreamResponse.jsonObject;
            if (jSONObject == null) {
                return;
            }
            MtopStreamResponse mtopStreamResponse = gdmMtopStreamResponse.response;
            String str = mtopStreamResponse != null ? mtopStreamResponse.currentId : null;
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("[DataSource] merge stream onReceiveData streamId=");
                f fVar = this.a;
                sb.append(fVar.g());
                sb.append(" state=");
                sb.append(this.d);
                sb.append(" currentId=");
                sb.append(str);
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                sb2.append("[DataSource] merge stream onReceiveData streamId=" + fVar.g() + " state=" + this.d + " currentId=" + str);
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(string);
                }
            }
            if (str == null) {
                str = "full";
            }
            this.b.a(jSONObject, str);
        }

        @Override // com.aliexpress.android.aehome.page.repo.HomeStreamMergeSession.b
        public final void b(@Nullable GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse, @Nullable Throwable th) {
            String message;
            p pVar;
            Exception exc;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1422472431")) {
                iSurgeon.surgeon$dispatch("1422472431", new Object[]{this, gdmMtopStreamErrorResponse, th});
                return;
            }
            if (gdmMtopStreamErrorResponse == null || (exc = gdmMtopStreamErrorResponse.exception) == null || (message = exc.getMessage()) == null) {
                message = th != null ? th.getMessage() : null;
                if (message == null) {
                    message = "unknown stream error";
                }
            }
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("[DataSource] merge stream onError streamId=");
                f fVar = this.a;
                sb.append(fVar.g());
                sb.append(" state=");
                sb.append(this.d);
                sb.append(" msg=");
                sb.append(message);
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                sb2.append("[DataSource] merge stream onError streamId=" + fVar.g() + " state=" + this.d + " msg=" + message);
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(string);
                }
            }
            if (gdmMtopStreamErrorResponse != null) {
                p pVar2 = this.c;
                if (pVar2 != null) {
                    pVar2.b(gdmMtopStreamErrorResponse);
                }
            } else if (th != null && (pVar = this.c) != null) {
                pVar.a(th);
            }
            this.b.onError("mtop_stream_error", message);
        }

        @Override // com.aliexpress.android.aehome.page.repo.HomeStreamMergeSession.b
        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1787671273")) {
                iSurgeon.surgeon$dispatch("-1787671273", new Object[]{this});
                return;
            }
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("[DataSource] merge stream onFinish streamId=");
                f fVar = this.a;
                sb.append(fVar.g());
                sb.append(" state=");
                sb.append(this.d);
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                sb2.append("[DataSource] merge stream onFinish streamId=" + fVar.g() + " state=" + this.d);
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(string);
                }
            }
            p pVar = this.c;
            if (pVar != null) {
                pVar.c();
            }
            this.b.onFinish();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void d(@NotNull HomeStreamAttachState homeStreamAttachState) throws NoWhenBranchMatchedException {
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "726982938")) {
                iSurgeon.surgeon$dispatch("726982938", new Object[]{this, homeStreamAttachState});
                return;
            }
            kotlin.jvm.internal.i.f(homeStreamAttachState, "state");
            this.d = homeStreamAttachState;
            int i = C0038a.a[homeStreamAttachState.ordinal()];
            if (i == 1) {
                str = "0";
            } else if (i == 2) {
                str = "1";
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "2";
            }
            f fVar = this.a;
            this.c = new p(fVar, str);
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                String str2 = "[DataSource] merge stream onAttached streamId=" + fVar.g() + " state=" + homeStreamAttachState;
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[DataSource] merge stream onAttached streamId=" + fVar.g() + " state=" + homeStreamAttachState);
                System.out.println((Object) sb.toString());
                if (eVar.g()) {
                    eVar.a().add(str2);
                }
            }
        }
    }

    public static void c(d dVar, long j, RemoteHomeDataSource remoteHomeDataSource, e eVar, f fVar, BusinessResult businessResult) {
        JSONObject jSONObject;
        String message;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1193408645")) {
            iSurgeon.surgeon$dispatch("-1193408645", new Object[]{dVar, Long.valueOf(j), remoteHomeDataSource, eVar, fVar, businessResult});
            return;
        }
        kotlin.jvm.internal.i.f(remoteHomeDataSource, "this$0");
        kotlin.jvm.internal.i.f(fVar, "$request");
        dVar.b(businessResult);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        String strG = fVar.g();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "308718996")) {
            iSurgeon2.surgeon$dispatch("308718996", new Object[]{remoteHomeDataSource, businessResult, eVar, strG, Long.valueOf(jCurrentTimeMillis)});
            return;
        }
        if (businessResult == null || !businessResult.isSuccessful()) {
            Object data = businessResult != null ? businessResult.getData() : null;
            jSONObject = data instanceof Exception ? (Exception) data : null;
            if (jSONObject == null || (message = jSONObject.getMessage()) == null) {
                message = "unknown mtop error";
            }
            vw.e eVar2 = vw.e.a;
            if (eVar2.f()) {
                StringBuilder sb = new StringBuilder("[DataSource] failure streamId=");
                sb.append(strG);
                sb.append(" cost=");
                sb.append(jCurrentTimeMillis);
                String strB = a0.b(sb, "ms code=mtop_network_error msg=", message);
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                sb2.append("[DataSource] failure streamId=" + strG + " cost=" + jCurrentTimeMillis + "ms code=mtop_network_error msg=" + message);
                System.out.println((Object) sb2.toString());
                if (eVar2.g()) {
                    eVar2.a().add(strB);
                }
            }
            eVar.a(new HomeResult.a("mtop_network_error", message));
            return;
        }
        Object data2 = businessResult.getData();
        jSONObject = data2 instanceof JSONObject ? (JSONObject) data2 : null;
        if (jSONObject == null) {
            vw.e eVar3 = vw.e.a;
            if (eVar3.f()) {
                String str = "[DataSource] empty streamId=" + strG + " cost=" + jCurrentTimeMillis + "ms code=mtop_empty_body";
                StringBuilder sb3 = new StringBuilder("HomeFlowLog_New: ");
                sb3.append("[DataSource] empty streamId=" + strG + " cost=" + jCurrentTimeMillis + "ms code=mtop_empty_body");
                System.out.println((Object) sb3.toString());
                if (eVar3.g()) {
                    eVar3.a().add(str);
                }
            }
            eVar.a(new HomeResult.a("mtop_empty_body", "empty mtop body"));
            return;
        }
        vw.e eVar4 = vw.e.a;
        if (eVar4.f()) {
            String str2 = "[DataSource] success streamId=" + strG + " cost=" + jCurrentTimeMillis + "ms bytes=" + jSONObject.toJSONString().length();
            StringBuilder sb4 = new StringBuilder("HomeFlowLog_New: ");
            sb4.append("[DataSource] success streamId=" + strG + " cost=" + jCurrentTimeMillis + "ms bytes=" + jSONObject.toJSONString().length());
            System.out.println((Object) sb4.toString());
            if (eVar4.g()) {
                eVar4.a().add(str2);
            }
        }
        eVar.a(new HomeResult.b(jSONObject, HomeResult.DataSource.NETWORK));
    }

    public static final k d(RemoteHomeDataSource remoteHomeDataSource) {
        remoteHomeDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1098011448")) {
            return (k) iSurgeon.surgeon$dispatch("-1098011448", new Object[]{remoteHomeDataSource});
        }
        try {
            return new k(tg0.e.q().g(), Env.findLocale(), CurrencyUtil.getAppCurrencyCode());
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[DataSource] captureMergeEnv threw: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                System.out.println((Object) sb.toString());
            }
            return k.d.a();
        }
    }

    public static final void e(RemoteHomeDataSource remoteHomeDataSource, f fVar, HomeStreamMergeSession homeStreamMergeSession) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1240009109")) {
            iSurgeon.surgeon$dispatch("1240009109", new Object[]{remoteHomeDataSource, fVar, homeStreamMergeSession});
            return;
        }
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            String str = "[DataSource] merge session fire real request streamId=" + fVar.g();
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[DataSource] merge session fire real request streamId=" + fVar.g());
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
        new j(fVar.g(), fVar.d(), fVar.f(), fVar.h(), fVar.b(), fVar.c()).asyncStreamModeRequest(new v(homeStreamMergeSession));
    }

    @Override // com.aliexpress.android.aehome.page.repo.q
    public final void a(@NotNull final f fVar, @NotNull e eVar) {
        final e eVar2;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1793801158")) {
            iSurgeon.surgeon$dispatch("1793801158", new Object[]{this, fVar, eVar});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "request");
        vw.e eVar3 = vw.e.a;
        if (eVar3.f()) {
            StringBuilder sb = new StringBuilder("[DataSource] sendRecommend streamId=");
            sb.append(fVar.g());
            sb.append(" tpp=");
            sb.append(fVar.h() != null);
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            StringBuilder sb3 = new StringBuilder("[DataSource] sendRecommend streamId=");
            sb3.append(fVar.g());
            sb3.append(" tpp=");
            System.out.println((Object) a8.a.b(sb3, fVar.h() != null, sb2));
            if (eVar3.g()) {
                eVar3.a().add(string);
            }
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String strG = fVar.g();
        String strH = fVar.h();
        String strB = fVar.b();
        kotlin.jvm.internal.i.f(strG, "streamId");
        c cVar = new c("getGopRecommendData", "mtop.ae.gop.recommended", "1.0", NetType.GET);
        cVar.putRequest("platform", "android");
        cVar.putRequest(PhotoPickerActivity.BIZ_CODE, "aliexpress");
        cVar.putRequest("clientAppVersion", String.valueOf(wa0.b.b()));
        cVar.putRequest("locale", Env.findLocale());
        cVar.putRequest("currency", CurrencyUtil.getAppCurrencyCode());
        cVar.putRequest("country", tg0.e.q().g());
        cVar.putRequest("hasSetCurrency", bb0.b.j().n() ? "Y" : "N");
        cVar.putRequest("sceneId", "recommended");
        cVar.putRequest("streamId", strG);
        if (strH != null && strH.length() != 0) {
            cVar.putRequest("tppParams", strH);
        }
        if (strB != null && strB.length() != 0) {
            cVar.putRequest("categoryNavTppParams", strB);
        }
        cVar.securitySignDegraded(true);
        final d dVar = new d(fVar);
        try {
            eVar2 = eVar;
            try {
                cVar.asyncRequest(new b61.b() { // from class: com.aliexpress.android.aehome.page.repo.t
                    public final void onBusinessResult(BusinessResult businessResult) {
                        RemoteHomeDataSource.c(dVar, jCurrentTimeMillis, this, eVar2, fVar, businessResult);
                    }
                });
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                th = th;
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } catch (Throwable th2) {
            th = th2;
            eVar2 = eVar;
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            if (vw.e.a.f()) {
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th3, new StringBuilder("[DataSource] recommend asyncRequest threw: "), new StringBuilder("HomeFlowLog_New: ")));
            }
            dVar.a(th3);
            String message = th3.getMessage();
            if (message == null) {
                message = "asyncRequest threw";
            }
            eVar2.a(new HomeResult.a("mtop_network_error", message));
        }
    }

    @Override // com.aliexpress.android.aehome.page.repo.q
    public final void b(@NotNull f fVar, @NotNull HomeRepositoryImpl$executeStreamInternal$2 homeRepositoryImpl$executeStreamInternal$2) {
        boolean zBooleanValue;
        Object obj;
        boolean zBooleanValue2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1740995527")) {
            iSurgeon.surgeon$dispatch("1740995527", new Object[]{this, fVar, homeRepositoryImpl$executeStreamInternal$2});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "request");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1255399921")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1255399921", new Object[]{this})).booleanValue();
        } else {
            zBooleanValue = !Log.isLoggable("disMergeReq", 2) && x40.c.a.i("enableHomeStreamRequestMerge", true);
        }
        if (zBooleanValue) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "283446551")) {
                zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("283446551", new Object[]{this, fVar, homeRepositoryImpl$executeStreamInternal$2})).booleanValue();
            } else {
                try {
                    vw.e eVar = vw.e.a;
                    if (eVar.f()) {
                        String str = "[DataSource] sendStream(merge) enter streamId=" + fVar.g() + " moduleId=" + fVar.d();
                        StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                        sb.append("[DataSource] sendStream(merge) enter streamId=" + fVar.g() + " moduleId=" + fVar.d());
                        System.out.println((Object) sb.toString());
                        if (eVar.g()) {
                            eVar.a().add(str);
                        }
                    }
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    boolean zC = (InstrumentAPI.support(iSurgeon4, "-2031104744") ? (o) iSurgeon4.surgeon$dispatch("-2031104744", new Object[]{this}) : (o) this.a.getValue()).c(fVar, new a(fVar, homeRepositoryImpl$executeStreamInternal$2));
                    if (eVar.f()) {
                        String str2 = "[DataSource] sendStream(merge) handled streamId=" + fVar.g() + " merged=" + zC;
                        StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                        sb2.append("[DataSource] sendStream(merge) handled streamId=" + fVar.g() + " merged=" + zC);
                        System.out.println((Object) sb2.toString());
                        if (eVar.g()) {
                            eVar.a().add(str2);
                        }
                    }
                    zBooleanValue2 = true;
                } catch (Throwable th) {
                    if (vw.e.a.f()) {
                        StringBuilder sb3 = new StringBuilder("HomeFlowLog_New: ");
                        sb3.append("[DataSource] merge path threw, fallback to direct: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                        System.out.println((Object) sb3.toString());
                    }
                    q40.b.a.a("dataFlow", "streamMergeFallback", th.getClass().getSimpleName() + ':' + th.getMessage());
                    zBooleanValue2 = false;
                }
            }
            if (zBooleanValue2) {
                return;
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1982490960")) {
            iSurgeon5.surgeon$dispatch("1982490960", new Object[]{this, fVar, homeRepositoryImpl$executeStreamInternal$2});
            return;
        }
        vw.e eVar2 = vw.e.a;
        if (eVar2.f()) {
            String str3 = "[DataSource] sendStream streamId=" + fVar.g() + " moduleId=" + fVar.d();
            StringBuilder sb4 = new StringBuilder("HomeFlowLog_New: ");
            sb4.append("[DataSource] sendStream streamId=" + fVar.g() + " moduleId=" + fVar.d());
            System.out.println((Object) sb4.toString());
            if (eVar2.g()) {
                eVar2.a().add(str3);
            }
        }
        j jVar = new j(fVar.g(), fVar.d(), fVar.f(), fVar.h(), fVar.b(), fVar.c());
        p pVar = new p(fVar, "0");
        try {
            jVar.asyncStreamModeRequest(new u(pVar, homeRepositoryImpl$executeStreamInternal$2));
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            if (vw.e.a.f()) {
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th3, new StringBuilder("[DataSource] stream asyncRequest threw: "), new StringBuilder("HomeFlowLog_New: ")));
            }
            pVar.a(th3);
            homeRepositoryImpl$executeStreamInternal$2.onError("mtop_stream_error", th3.getMessage());
        }
    }
}
