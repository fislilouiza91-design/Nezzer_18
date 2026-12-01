package com.aliexpress.module.imsdk;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Deprecated
public abstract class a<T> extends GdmOceanNetScene<T> implements wo1.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f32079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public wo1.h f32081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public wo1.f f32082d;

    public a(String str, String str2) {
        super(str, str, str2, "POST");
        this.f32079a = false;
        this.f32080b = true;
    }

    @Override // wo1.c
    public final void a(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1624060784")) {
            iSurgeon.surgeon$dispatch("1624060784", new Object[]{this, Boolean.TRUE});
        } else {
            this.f32079a = true;
        }
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public final void asyncRequest(b61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1345580865")) {
            iSurgeon.surgeon$dispatch("-1345580865", new Object[]{this, bVar});
            return;
        }
        if (y51.c.b().a().b() && this.apiName != null && TextUtils.equals("mtop.ae.im.receiver.app.buyer.imMessage.batchSendImMessage".toLowerCase(), this.apiName.toLowerCase())) {
            return;
        }
        this.f32081c = null;
        wo1.h hVarC = wo1.h.c(this);
        this.f32081c = hVarC;
        wo1.f fVarA = wo1.f.a(this, hVarC);
        this.f32082d = fVarA;
        super.asyncRequest(fVarA.g(bVar));
    }

    public final wo1.h b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1665771312") ? (wo1.h) iSurgeon.surgeon$dispatch("-1665771312", new Object[]{this}) : this.f32081c;
    }

    public final JSONObject c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1837261477")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1837261477", new Object[]{this, str});
        }
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("body")) {
                return jSONObject.getJSONObject("body");
            }
            return null;
        } catch (Throwable th2) {
            com.aliexpress.service.utils.l.d("AdapteImNetScene", th2, new Object[0]);
            return null;
        }
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "591701322")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("591701322", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.e
    public final ec.g getExtraHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893988555")) {
            return (ec.g) iSurgeon.surgeon$dispatch("-1893988555", new Object[]{this});
        }
        wo1.h hVar = this.f32081c;
        return hVar != null ? hVar.f72283b : new ec.g.a().a("x-i18n-language", tg0.i.e().getAppLanguage()).c();
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, com.alibaba.aliexpress.gundam.ocean.netscene.e
    public final boolean isNeedAddMteeHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "144262770") ? ((Boolean) iSurgeon.surgeon$dispatch("144262770", new Object[]{this})).booleanValue() : this.f32079a;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-375116124") ? ((Boolean) iSurgeon.surgeon$dispatch("-375116124", new Object[]{this})).booleanValue() : this.f32080b;
    }
}
