package com.aliexpress.android.aehome.page.repo;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.init.image.OkHttpClient3Factory;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static kotlin.l a(HomeRepositoryImpl$executeCDNStream$3 homeRepositoryImpl$executeCDNStream$3, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1363384440")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("1363384440", new Object[]{homeRepositoryImpl$executeCDNStream$3, eVar});
        }
        try {
            vw.e eVar2 = vw.e.a;
            if (eVar2.f()) {
                System.out.println((Object) "HomeFlowLog_New: [CDN] load stream CDN data url=https://dida-bottom.aliexpress-media.com/gop/failover/new/pre/streaming_Home_ios_US_en_US_USD_870.json");
                if (eVar2.g()) {
                    eVar2.a().add("[CDN] load stream CDN data url=https://dida-bottom.aliexpress-media.com/gop/failover/new/pre/streaming_Home_ios_US_en_US_USD_870.json");
                }
            }
            y.a aVar = new y.a();
            aVar.g("https://dida-bottom.aliexpress-media.com/gop/failover/new/pre/streaming_Home_ios_US_en_US_USD_870.json");
            d0 d0VarExecute = new OkHttpClient3Factory().d().a(aVar.b()).execute();
            int i = d0VarExecute.e;
            if (eVar2.f()) {
                String str = "[CDN] response code=" + i;
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[CDN] response code=" + i);
                System.out.println((Object) sb.toString());
                if (eVar2.g()) {
                    eVar2.a().add(str);
                }
            }
            if (d0VarExecute.h()) {
                e0 e0Var = d0VarExecute.h;
                String strR = e0Var != null ? e0Var.r() : null;
                if (strR != null) {
                    JSONObject object = JSON.parseObject(strR);
                    kotlin.jvm.internal.i.e(object, AHEWrapperView.DATA);
                    object.put("success", Boolean.TRUE);
                    homeRepositoryImpl$executeCDNStream$3.b(object);
                } else {
                    homeRepositoryImpl$executeCDNStream$3.a();
                }
            } else {
                homeRepositoryImpl$executeCDNStream$3.a();
            }
        } catch (Exception e) {
            if (vw.e.a.f()) {
                System.out.println((Object) com.aliexpress.component.photopicker.m.a(e, new StringBuilder("[CDN] stream CDN download failed: "), new StringBuilder("HomeFlowLog_New: ")));
            }
            homeRepositoryImpl$executeCDNStream$3.a();
        }
        return kotlin.l.a;
    }

    public final void b(@NotNull HomeRepositoryImpl$executeCDNStream$3 homeRepositoryImpl$executeCDNStream$3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1175806287")) {
            iSurgeon.surgeon$dispatch("-1175806287", new Object[]{this, homeRepositoryImpl$executeCDNStream$3});
        } else {
            d61.e.b().b(new a(homeRepositoryImpl$executeCDNStream$3, 0));
        }
    }
}
