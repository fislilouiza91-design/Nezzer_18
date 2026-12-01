package com.aliexpress.android.aehome.page.repo;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.CurrencyUtil;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.service.config.IAppConfig;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aehome/page/repo/j;", "Lva0/c;", "Lcom/alibaba/fastjson/JSONObject;", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class j extends va0.c<JSONObject> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @NotNull Map map) {
        IAppConfig iAppConfigA;
        IAppConfig iAppConfigA2;
        super("getGopHomeData", "mtop.ae.gop.render", "1.0", NetType.GET);
        kotlin.jvm.internal.i.f(str, "streamId");
        kotlin.jvm.internal.i.f(str2, "moduleId");
        kotlin.jvm.internal.i.f(str3, "sceneId");
        kotlin.jvm.internal.i.f(map, "extraParams");
        putRequest("platform", "android");
        putRequest("page", "1");
        putRequest("sceneId", str3);
        putRequest("moduleId", str2);
        putRequest(PhotoPickerActivity.BIZ_CODE, "aliexpress");
        putRequest("clientAppVersion", String.valueOf(wa0.b.b()));
        putRequest("locale", Env.findLocale());
        putRequest("currency", CurrencyUtil.getAppCurrencyCode());
        putRequest("country", tg0.e.q().g());
        putRequest("hasSetCurrency", bb0.b.j().n() ? "Y" : "N");
        putRequest("streamId", str);
        JSONObject jSONObject = new JSONObject();
        if (x40.d.a.e()) {
            jSONObject.put("enableGalaxyProtocol", Boolean.TRUE);
        }
        jSONObject.put("userid_algo", j61.a.b().e());
        putRequest("recommendConfig", jSONObject.toString());
        if (str4 != null && str4.length() != 0) {
            putRequest("tppParams", str4);
        }
        if (str5 != null && str5.length() != 0) {
            putRequest("categoryNavTppParams", str5);
        }
        for (Map.Entry entry : map.entrySet()) {
            putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        if (Log.isLoggable("disableNewAPI", 2)) {
            setApiName("mtop.ae.gop.render.plus");
        } else {
            setApiName("mtop.ae.gop.render.stream");
        }
        y51.c cVarB = y51.c.b();
        if (cVarB != null && (iAppConfigA2 = cVarB.a()) != null && iAppConfigA2.isDebug()) {
            com.aliexpress.android.home.base.debug.f fVar = com.aliexpress.android.home.base.debug.f.a;
            String strK = fVar.k();
            if (!TextUtils.isEmpty(strK) && !"null".equals(strK)) {
                putRequest("mockCurrentTime", strK);
            }
            if (!TextUtils.isEmpty(fVar.l())) {
                putRequest("moduleId", fVar.l());
            }
            if (!TextUtils.isEmpty(fVar.m())) {
                putRequest("clientAppVersion", fVar.m());
            }
            if (!TextUtils.isEmpty(fVar.h())) {
                putRequest("beta", fVar.h());
            }
            fVar.j().g(tg0.e.q().g());
            fVar.j().h(String.valueOf(fVar.l()));
        }
        securitySignDegraded(true);
        setStreamModeSocketTimeout(15000, 15000);
        y51.c cVarB2 = y51.c.b();
        if (cVarB2 == null || (iAppConfigA = cVarB2.a()) == null || !iAppConfigA.isDebug()) {
            return;
        }
        com.aliexpress.android.home.base.debug.f fVar2 = com.aliexpress.android.home.base.debug.f.a;
        String strK2 = fVar2.k();
        if (!TextUtils.isEmpty(strK2) && !"null".equals(strK2)) {
            putRequest("mockCurrentTime", strK2);
        }
        if (!TextUtils.isEmpty(fVar2.l())) {
            putRequest("moduleId", fVar2.l());
        }
        if (!TextUtils.isEmpty(fVar2.m())) {
            putRequest("clientAppVersion", fVar2.m());
        }
        if (!TextUtils.isEmpty(fVar2.h())) {
            putRequest("beta", fVar2.h());
        }
        fVar2.j().g(tg0.e.q().g());
        fVar2.j().h(String.valueOf(fVar2.l()));
    }

    @NotNull
    public final String getCombineRequestKey() {
        com.alibaba.aliexpress.gundam.ocean.netscene.c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "169837139")) {
            return (String) iSurgeon.surgeon$dispatch("169837139", new Object[]{this});
        }
        com.alibaba.aliexpress.gundam.ocean.netscene.b bVar = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) this).rr;
        String strA = (bVar == null || (cVar = bVar.a) == null) ? null : cVar.a("streamId");
        return strA == null ? "defaultKey" : strA;
    }

    @NotNull
    public final ec.g getExtraHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-265070666")) {
            return (ec.g) iSurgeon.surgeon$dispatch("-265070666", new Object[]{this});
        }
        ec.g gVarC = new ec.g.a().a("x-accept-stream", "true").c();
        kotlin.jvm.internal.i.e(gVarC, "Builder()\n            .a…ue\")\n            .build()");
        return gVarC;
    }
}
