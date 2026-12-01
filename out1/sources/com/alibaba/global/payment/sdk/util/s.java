package com.alibaba.global.payment.sdk.util;

import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.utils.UnifyLog;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.x;
import okhttp3.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final okhttp3.v f11174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f11175c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f11176a;

    static {
        okhttp3.v.f.getClass();
        f11174b = okhttp3.v.a.b("application/json; charset=utf-8");
        f11175c = new s();
    }

    public static s a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "361441964") ? (s) iSurgeon.surgeon$dispatch("361441964", new Object[0]) : f11175c;
    }

    public final synchronized x b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2135379784")) {
            return (x) iSurgeon.surgeon$dispatch("-2135379784", new Object[]{this});
        }
        if (this.f11176a == null) {
            x.a aVarB = new x().b();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            aVarB.b(8000L, timeUnit);
            aVarB.f(8000L, timeUnit);
            aVarB.h(8000L, timeUnit);
            this.f11176a = new x(aVarB);
        }
        return this.f11176a;
    }

    public final String c(long j10, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2120966876")) {
            return (String) iSurgeon.surgeon$dispatch("-2120966876", new Object[]{this, Long.valueOf(j10), str, str2});
        }
        UnifyLog.d("RequestWithAlipayUtil", new String[]{"sendRequest:timeOutMillis:" + j10 + ",requestUrl:" + str2});
        try {
            okhttp3.v vVar = f11174b;
            c0.a.getClass();
            b0 b0VarA = c0.a.a(str, vVar);
            y.a aVar = new y.a();
            aVar.g(str2);
            aVar.e("POST", b0VarA);
            y yVarB = aVar.b();
            x.a aVarB = b().b();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            aVarB.b(j10, timeUnit);
            aVarB.f(j10, timeUnit);
            aVarB.h(j10, timeUnit);
            d0 d0VarExecute = new x(aVarB).a(yVarB).execute();
            boolean zH = d0VarExecute.h();
            e0 e0Var = d0VarExecute.h;
            if (zH) {
                return e0Var.r();
            }
            if (e0Var == null) {
                UnifyLog.e("RequestWithAlipayUtil", new String[]{"sendRequest: url:" + str2 + " unknown error:"});
                return null;
            }
            String string = e0Var.toString();
            HashMap map = new HashMap();
            map.put("request", SplashScreen.track.spmD);
            map.put("error", string);
            p.e("AlipayRequestError", map);
            return null;
        } catch (Exception e10) {
            UnifyLog.e("RequestWithAlipayUtil", new String[]{ah1.d.a(e10, androidx.appcompat.view.a.a("sendRequest: url:", str2, " exception:"))});
            e10.printStackTrace();
            return null;
        }
    }

    public final String d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774627024")) {
            return (String) iSurgeon.surgeon$dispatch("-1774627024", new Object[]{this, str, str2});
        }
        UnifyLog.d("RequestWithAlipayUtil", new String[]{android.taobao.windvane.embed.a.c("sendRequest:timeOutMillis:default,requestUrl:", str2)});
        try {
            okhttp3.v vVar = f11174b;
            c0.a.getClass();
            kotlin.jvm.internal.i.f(str, "content");
            b0 b0VarA = c0.a.a(str, vVar);
            y.a aVar = new y.a();
            aVar.g(str2);
            aVar.e("POST", b0VarA);
            d0 d0VarExecute = b().a(aVar.b()).execute();
            boolean zH = d0VarExecute.h();
            e0 e0Var = d0VarExecute.h;
            if (zH) {
                return e0Var.r();
            }
            if (e0Var == null) {
                UnifyLog.e("RequestWithAlipayUtil", new String[]{"sendRequest: url:" + str2 + " unknown error:"});
                return null;
            }
            String string = e0Var.toString();
            HashMap map = new HashMap();
            map.put("request", Log.DEFAULT_PRIORITY);
            map.put("error", string);
            p.e("AlipayRequestError", map);
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            StringBuilder sb2 = new StringBuilder("sendRequest: url:");
            sb2.append(str2);
            sb2.append(" exception:");
            UnifyLog.e("RequestWithAlipayUtil", new String[]{ah1.d.a(e10, sb2)});
            return null;
        }
    }

    public final String e(String str, String str2, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2002853675")) {
            return (String) iSurgeon.surgeon$dispatch("2002853675", new Object[]{this, str, str2, map});
        }
        UnifyLog.d("RequestWithAlipayUtil", new String[]{com.facebook.m.c("sendRequest,requestUrl:", str2, " ,requestStr:", str)});
        try {
            okhttp3.v vVar = f11174b;
            c0.a.getClass();
            kotlin.jvm.internal.i.f(str, "content");
            b0 b0VarA = c0.a.a(str, vVar);
            y.a aVar = new y.a();
            aVar.g(str2);
            if (!map.isEmpty()) {
                aVar.d(okhttp3.s.g(map));
            }
            aVar.e("POST", b0VarA);
            d0 d0VarExecute = b().a(aVar.b()).execute();
            boolean zH = d0VarExecute.h();
            e0 e0Var = d0VarExecute.h;
            if (zH) {
                String strR = e0Var.r();
                UnifyLog.i("RequestWithAlipayUtil", new String[]{"sendRequest response:".concat(strR)});
                return strR;
            }
            if (e0Var == null) {
                UnifyLog.e("RequestWithAlipayUtil", new String[]{"sendRequest: url:" + str2 + " unknown error:"});
                return null;
            }
            String string = e0Var.toString();
            HashMap map2 = new HashMap();
            map2.put("request", "1");
            map2.put("error", string);
            p.e("AlipayRequestError", map2);
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            StringBuilder sb2 = new StringBuilder("sendRequest: url:");
            sb2.append(str2);
            sb2.append(" exception:");
            UnifyLog.e("RequestWithAlipayUtil", new String[]{ah1.d.a(e10, sb2)});
            return null;
        }
    }
}
