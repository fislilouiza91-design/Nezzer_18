package ca;

import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpress.android.search.core.net.bean.error.NetError;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamFinishResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.newloginandregister.view.SNSLoginView;
import com.taobao.tao.stream.MtopBaseStreamEvent;
import com.taobao.tao.stream.MtopStreamResponse;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements nc.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f4689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f4690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ aa.a f4691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ da.a f4692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f4693e;

    public c(e eVar, h hVar, f fVar, aa.a aVar, da.a aVar2) {
        this.f4693e = eVar;
        this.f4689a = hVar;
        this.f4690b = fVar;
        this.f4691c = aVar;
        this.f4692d = aVar2;
    }

    @Override // nc.a
    public final void onError(@NonNull GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "146228862")) {
            iSurgeon.surgeon$dispatch("146228862", new Object[]{this, gdmMtopStreamErrorResponse});
            return;
        }
        ba.d dVar = new ba.d();
        try {
            NetError netError = new NetError(((MtopBaseStreamEvent) gdmMtopStreamErrorResponse.event).netErrorCode, this.f4693e.g(null, gdmMtopStreamErrorResponse.exception), gdmMtopStreamErrorResponse.exception);
            netError.setMtopCode(((MtopBaseStreamEvent) gdmMtopStreamErrorResponse.event).retCode);
            dVar.k(netError);
            da.a aVar = this.f4692d;
            aVar.a(dVar);
            aVar.b();
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, gdmMtopStreamErrorResponse.exception.getMessage());
            ke.i.t(CodeInputView.EMPTY_TEXT, "AESearchStreamRequestExceptions", map);
        } catch (Exception e10) {
            l.b("AEMtopAdapterV2", "onError", e10, new Object[0]);
        }
    }

    @Override // nc.a
    public final void onFinish(@NonNull GdmMtopStreamFinishResponse gdmMtopStreamFinishResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1944773372")) {
            iSurgeon.surgeon$dispatch("-1944773372", new Object[]{this, gdmMtopStreamFinishResponse});
            return;
        }
        da.a aVar = this.f4692d;
        aa.a aVar2 = this.f4691c;
        if (Objects.equals(aVar2.d(), "1")) {
            ab.b.f103a.b(200L, new a5.c(aVar, 2));
        } else {
            aVar.b();
        }
        aVar2.i();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // nc.a
    public final void onReceiveData(@NonNull GdmMtopStreamResponse gdmMtopStreamResponse) {
        final int i10 = 0;
        e eVar = this.f4693e;
        final da.a aVar = this.f4692d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068996931")) {
            iSurgeon.surgeon$dispatch("2068996931", new Object[]{this, gdmMtopStreamResponse});
            return;
        }
        MtopStreamResponse mtopStreamResponse = gdmMtopStreamResponse.response;
        if (mtopStreamResponse == null || mtopStreamResponse.bytedata == null) {
            return;
        }
        final ba.d dVar = new ba.d();
        try {
            boolean zEquals = gdmMtopStreamResponse.response.currentId.equals("1");
            aa.a aVar2 = this.f4691c;
            va0.c cVar = this.f4690b;
            if (zEquals) {
                dVar.m(System.currentTimeMillis());
                dVar.p(gdmMtopStreamResponse.statisticData.f13161n);
                e.e(eVar, this.f4689a, cVar, gdmMtopStreamResponse, aVar2);
                if (!gdmMtopStreamResponse.isSuccess) {
                    MtopStreamResponse mtopStreamResponse2 = gdmMtopStreamResponse.response;
                    NetError netError = new NetError(mtopStreamResponse2.responseCode, mtopStreamResponse2.retMsg);
                    netError.setMtopCode(gdmMtopStreamResponse.response.getRetCode());
                    dVar.k(netError);
                }
            } else {
                try {
                    com.alibaba.aliexpress.gundam.ocean.netscene.c cVar2 = cVar.rr.f7836a;
                    if (cVar2 != null && "999".equals(cVar2.a("appId"))) {
                        aVar2.c(gdmMtopStreamResponse.statisticData);
                    }
                } catch (Exception e10) {
                    l.b("AEMtopAdapterV2", "onError", e10, new Object[0]);
                }
            }
            dVar.i(gdmMtopStreamResponse.response.currentId);
            String str = new String(gdmMtopStreamResponse.response.bytedata);
            JSONObject jSONObject = gdmMtopStreamResponse.jsonObject;
            if (jSONObject != null) {
                dVar.l(jSONObject);
            } else if (x.f(str)) {
                dVar.j(str.getBytes());
            } else {
                NetError netError2 = new NetError(6, eVar.g(cVar, null));
                netError2.setMtopCode(gdmMtopStreamResponse.response.getRetCode());
                dVar.k(netError2);
            }
            if (GdmNetConfig.e().l()) {
                hc.c cVar3 = new hc.c();
                cVar3.g(gdmMtopStreamResponse.jsonObject);
                cVar3.h(cVar.getResponseHeader());
                com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPostExecute((com.alibaba.aliexpress.gundam.ocean.netscene.e) cVar, (Object) cVar3);
            }
            if (!Objects.equals(aVar2.d(), "1") || gdmMtopStreamResponse.response.currentId.equals("1")) {
                aVar.a(dVar);
            } else {
                ab.b.f103a.b(200L, new Runnable() { // from class: ca.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i10) {
                            case 0:
                                ((da.a) aVar).a((ba.d) dVar);
                                break;
                            default:
                                SNSLoginView.c.a((SNSLoginView) dVar, (String) aVar);
                                break;
                        }
                    }
                });
            }
        } catch (Exception e11) {
            dVar.k(new NetError(2, eVar.g(null, e11), e11));
            aVar.a(dVar);
        }
    }
}
