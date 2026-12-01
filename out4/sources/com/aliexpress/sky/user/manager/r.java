package com.aliexpress.sky.user.manager;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import bm.d0;
import bm.n0;
import bm.o0;
import bm.t0;
import com.ahe.jscore.sdk.AHEConfig;
import com.ahe.jscore.sdk.AHEEnvironment;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.SendEmailVerificationCodeResult;
import com.alibaba.sky.auth.user.pojo.SkyBindPhoneSendCodeResult;
import com.alibaba.sky.auth.user.pojo.SkyBindPhoneVerifyCodeResult;
import com.alibaba.sky.auth.user.pojo.SkyPhonePrecheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.s0;
import com.aliexpress.android.moduleaisku.util.g0;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.metrickit.event.config.ConfigEventSource;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final r a = new r();

    public static void a(m61.i iVar, SkyBindPhoneSendCodeResult skyBindPhoneSendCodeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1102501568")) {
            iSurgeon.surgeon$dispatch("-1102501568", new Object[]{iVar, skyBindPhoneSendCodeResult});
        } else {
            iVar.onSuccess(skyBindPhoneSendCodeResult.getReturnObject());
        }
    }

    public static Object b(String str, final m61.a aVar, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "8459208")) {
            return iSurgeon.surgeon$dispatch("8459208", new Object[]{str, aVar, eVar});
        }
        try {
            d0 d0Var = new d0();
            d0Var.b(str);
            final SkyPhonePrecheckResult skyPhonePrecheckResult = (SkyPhonePrecheckResult) d0Var.request();
            if (skyPhonePrecheckResult.isSuccess()) {
                aVar.b(skyPhonePrecheckResult);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.aliexpress.sky.user.manager.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        r.c(aVar, skyPhonePrecheckResult);
                    }
                });
            }
            return null;
        } catch (Exception e) {
            new Handler(Looper.getMainLooper()).post(new aq0.c0(aVar, 3));
            dm.j.a("SkyBindConfigManager.checkPhoneValid", e);
            return null;
        }
    }

    public static void c(m61.a aVar, SkyPhonePrecheckResult skyPhonePrecheckResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1721698894")) {
            iSurgeon.surgeon$dispatch("1721698894", new Object[]{aVar, skyPhonePrecheckResult});
        } else {
            aVar.a(skyPhonePrecheckResult.getCodeInfo());
        }
    }

    public static void d(m61.i iVar, SkyBindPhoneSendCodeResult skyBindPhoneSendCodeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576527551")) {
            iSurgeon.surgeon$dispatch("-1576527551", new Object[]{iVar, skyBindPhoneSendCodeResult});
        } else {
            iVar.a(skyBindPhoneSendCodeResult.getCodeInfo());
        }
    }

    public static void e(m61.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-438762387")) {
            iSurgeon.surgeon$dispatch("-438762387", new Object[]{iVar});
        } else {
            iVar.a(null);
        }
    }

    public static Object f(String str, final m61.i iVar, d61.f.e eVar) {
        boolean zPost;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1231177591")) {
            return iSurgeon.surgeon$dispatch("-1231177591", new Object[]{str, iVar, eVar});
        }
        try {
            n0 n0Var = new n0();
            n0Var.b(str);
            final SendEmailVerificationCodeResult sendEmailVerificationCodeResult = (SendEmailVerificationCodeResult) n0Var.request();
            if (sendEmailVerificationCodeResult != null) {
                zPost = (!kotlin.jvm.internal.i.a(sendEmailVerificationCodeResult.getCode(), ConnectionServiceManager.TYPE_NONE) || !kotlin.jvm.internal.i.a(sendEmailVerificationCodeResult.getCodeInfo(), "success") || sendEmailVerificationCodeResult.getReturnObject() == null || com.aliexpress.service.utils.x.c(sendEmailVerificationCodeResult.getReturnObject().getSecurityTicket())) ? new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.aliexpress.sky.user.manager.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                r.s((m61.i) iVar, (SendEmailVerificationCodeResult) sendEmailVerificationCodeResult);
                                break;
                            case 1:
                                AHEEnvironment.init(((Application) iVar).getApplicationContext(), (AHEConfig) sendEmailVerificationCodeResult);
                                break;
                            default:
                                ConfigEventSource.d((ConfigEventSource) iVar, (Map) sendEmailVerificationCodeResult);
                                break;
                        }
                    }
                }) : new Handler(Looper.getMainLooper()).post(new com.aliexpress.component.ahe.view.widgets.e(iVar, sendEmailVerificationCodeResult, 1));
            } else {
                zPost = new Handler(Looper.getMainLooper()).post(new com.aliexpress.android.aesearch.common.searchbar.repo.n(iVar, 2));
            }
            return Boolean.valueOf(zPost);
        } catch (Exception e) {
            new Handler(Looper.getMainLooper()).post(new com.aliexpress.module.home.v4.viewholder.g(iVar, 2));
            dm.j.a("SkyEmailConfigManager.sendVerificationCode", e);
            return kotlin.l.a;
        }
    }

    public static Object g(String str, String str2, String str3, m61.k kVar, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1974995347")) {
            return iSurgeon.surgeon$dispatch("1974995347", new Object[]{str, str2, str3, kVar, eVar});
        }
        try {
            bm.i iVar = new bm.i();
            iVar.b(str);
            iVar.d("sns_register_bind_phone");
            iVar.c(str2);
            iVar.e(str3);
            new Handler(Looper.getMainLooper()).post(new com.aliexpress.android.globalhouyiadapter.n((SkyBindPhoneVerifyCodeResult) iVar.request(), kVar, 2));
            return null;
        } catch (Exception e) {
            dm.j.a("checkBindVerificationCodeRequest", e);
            new Handler(Looper.getMainLooper()).post(new com.aliexpress.module.cart.anc.biz.components.anc_recomend.addon.c(kVar, 2));
            return null;
        }
    }

    public static void h(m61.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14703298")) {
            iSurgeon.surgeon$dispatch("-14703298", new Object[]{iVar});
        } else {
            iVar.a(null);
        }
    }

    public static void i(m61.j jVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1486165961")) {
            iSurgeon.surgeon$dispatch("1486165961", new Object[]{jVar, jSONObject});
        } else {
            jVar.onFailed(jSONObject.getString("code"), jSONObject.getString("codeInfo"));
        }
    }

    public static void j(m61.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1079771010")) {
            iSurgeon.surgeon$dispatch("-1079771010", new Object[]{kVar});
        } else {
            kVar.onFailed(null, null);
        }
    }

    public static void k(m61.j jVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1116297296")) {
            iSurgeon.surgeon$dispatch("-1116297296", new Object[]{jVar, str});
        } else {
            jVar.onSuccess(str);
        }
    }

    public static Object l(String str, String str2, String str3, m61.j jVar, d61.f.e eVar) {
        boolean zPost;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1803788134")) {
            return iSurgeon.surgeon$dispatch("-1803788134", new Object[]{str, str2, str3, jVar, eVar});
        }
        try {
            t0 t0Var = new t0();
            t0Var.c(str);
            t0Var.d(str2);
            t0Var.b(str3);
            String str4 = (String) t0Var.request();
            if (str4 != null) {
                JSONObject object = JSON.parseObject(str4);
                zPost = (object.getIntValue("code") == 0 && kotlin.jvm.internal.i.a(object.getString("codeInfo"), "success") && kotlin.jvm.internal.i.a(object.getBoolean("success"), Boolean.TRUE)) ? new Handler(Looper.getMainLooper()).post(new com.aliexpress.android.globalhouyiadapter.j(2, str4, jVar)) : new Handler(Looper.getMainLooper()).post(new com.aliexpress.component.ahe.view.c(jVar, object, 1));
            } else {
                zPost = new Handler(Looper.getMainLooper()).post(new g0(jVar, 2));
            }
            return Boolean.valueOf(zPost);
        } catch (Exception e) {
            new Handler(Looper.getMainLooper()).post(new s0(jVar, 2));
            dm.j.a("SkyEmailConfigManager.verifyEmailCode", e);
            return kotlin.l.a;
        }
    }

    public static void m(m61.i iVar, SendEmailVerificationCodeResult sendEmailVerificationCodeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122595773")) {
            iSurgeon.surgeon$dispatch("-122595773", new Object[]{iVar, sendEmailVerificationCodeResult});
        } else {
            iVar.onSuccess(sendEmailVerificationCodeResult.getReturnObject().getSecurityTicket());
        }
    }

    public static void n(m61.j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "787669540")) {
            iSurgeon.surgeon$dispatch("787669540", new Object[]{jVar});
        } else {
            jVar.onFailed(null, null);
        }
    }

    public static void o(SkyBindPhoneVerifyCodeResult skyBindPhoneVerifyCodeResult, m61.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "185615676")) {
            iSurgeon.surgeon$dispatch("185615676", new Object[]{skyBindPhoneVerifyCodeResult, kVar});
            return;
        }
        if (skyBindPhoneVerifyCodeResult.isSuccess() && skyBindPhoneVerifyCodeResult.getCode() == 0 && "success".equals(skyBindPhoneVerifyCodeResult.getCodeInfo())) {
            new HashMap().put("Type", "sns_register");
            kVar.a(skyBindPhoneVerifyCodeResult);
        } else if (com.aliexpress.service.utils.x.f(skyBindPhoneVerifyCodeResult.getCodeInfo())) {
            kVar.onFailed(String.valueOf(skyBindPhoneVerifyCodeResult.getCode()), skyBindPhoneVerifyCodeResult.getCodeInfo());
        }
    }

    public static void p(m61.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "515466508")) {
            iSurgeon.surgeon$dispatch("515466508", new Object[]{iVar});
        } else {
            iVar.a(null);
        }
    }

    public static void q(m61.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555962140")) {
            iSurgeon.surgeon$dispatch("-555962140", new Object[]{aVar});
        } else {
            aVar.a(null);
        }
    }

    public static Object r(String str, m61.i iVar, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1925257494")) {
            return iSurgeon.surgeon$dispatch("-1925257494", new Object[]{str, iVar, eVar});
        }
        try {
            o0 o0Var = new o0();
            o0Var.b(str);
            o0Var.c("sns_register_bind_phone");
            SkyBindPhoneSendCodeResult skyBindPhoneSendCodeResult = (SkyBindPhoneSendCodeResult) o0Var.request();
            if (skyBindPhoneSendCodeResult.isSuccess() && skyBindPhoneSendCodeResult.getCode() == 0 && "success".equals(skyBindPhoneSendCodeResult.getCodeInfo()) && com.aliexpress.service.utils.x.f(skyBindPhoneSendCodeResult.getReturnObject())) {
                new Handler(Looper.getMainLooper()).post(new com.alibaba.aliexpresshd.home.manager.l(iVar, skyBindPhoneSendCodeResult, 2));
            } else {
                new Handler(Looper.getMainLooper()).post(new bn0.t(iVar, skyBindPhoneSendCodeResult, 2));
            }
            return null;
        } catch (Exception e) {
            new Handler(Looper.getMainLooper()).post(new k(iVar, 0));
            dm.j.a("SkyBindConfigManager.sendPhoneVerificationCode", e);
            return null;
        }
    }

    public static void s(m61.i iVar, SendEmailVerificationCodeResult sendEmailVerificationCodeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1461359196")) {
            iSurgeon.surgeon$dispatch("-1461359196", new Object[]{iVar, sendEmailVerificationCodeResult});
        } else {
            iVar.a(sendEmailVerificationCodeResult.getCodeInfo());
        }
    }

    public static void t(m61.j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "686757573")) {
            iSurgeon.surgeon$dispatch("686757573", new Object[]{jVar});
        } else {
            jVar.onFailed(null, null);
        }
    }

    public final void u(@Nullable final String str, @Nullable final m61.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-507567679")) {
            iSurgeon.surgeon$dispatch("-507567679", new Object[]{this, str, aVar});
        } else {
            d61.e.b().b(new d61.f.a() { // from class: com.aliexpress.sky.user.manager.l
                public final Object run(d61.f.b bVar) {
                    return r.b(str, aVar, (d61.f.e) bVar);
                }
            });
        }
    }

    public final void v(@Nullable final String str, @Nullable final m61.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1274757661")) {
            iSurgeon.surgeon$dispatch("-1274757661", new Object[]{this, str, iVar});
        } else {
            d61.e.b().b(new d61.f.a() { // from class: com.aliexpress.sky.user.manager.n
                public final Object run(d61.f.b bVar) {
                    return r.r(str, iVar, (d61.f.e) bVar);
                }
            });
        }
    }

    public final void w(@Nullable final String str, @Nullable final m61.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662912491")) {
            iSurgeon.surgeon$dispatch("-1662912491", new Object[]{this, str, iVar});
        } else {
            d61.e.b().b(new d61.f.a() { // from class: com.aliexpress.sky.user.manager.o
                public final Object run(d61.f.b bVar) {
                    return r.f(str, iVar, (d61.f.e) bVar);
                }
            });
        }
    }

    public final void x(@Nullable final String str, @Nullable final String str2, @Nullable final String str3, @Nullable final m61.j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403134625")) {
            iSurgeon.surgeon$dispatch("403134625", new Object[]{this, str, str2, str3, jVar});
        } else {
            d61.e.b().b(new d61.f.a() { // from class: com.aliexpress.sky.user.manager.p
                public final Object run(d61.f.b bVar) {
                    m61.j jVar2 = jVar;
                    return r.l(str, str2, str3, jVar2, (d61.f.e) bVar);
                }
            });
        }
    }

    public final void y(@Nullable final String str, @Nullable final String str2, @Nullable final String str3, @Nullable final m61.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065523715")) {
            iSurgeon.surgeon$dispatch("-1065523715", new Object[]{this, str, str2, str3, kVar});
        } else {
            d61.e.b().b(new d61.f.a() { // from class: com.aliexpress.sky.user.manager.j
                public final Object run(d61.f.b bVar) {
                    String str4 = str3;
                    m61.k kVar2 = kVar;
                    return r.g(str, str2, str4, kVar2, (d61.f.e) bVar);
                }
            });
        }
    }
}
