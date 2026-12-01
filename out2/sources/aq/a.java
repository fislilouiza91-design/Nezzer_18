package aq;

import android.taobao.windvane.extra.uc.WVUCWebView;
import anetwork.channel.entity.j;
import anetwork.channel.k;
import anetwork.channel.l;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.systemwebview.net.adapter.WebResponseFuture$1;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.io.net.akita.net.NetType;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ur.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAdcAliNetService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcAliNetService.kt\ncom/aliexpress/adc/bridge/systemwebview/net/impl/AdcAliNetService\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,81:1\n215#2,2:82\n*S KotlinDebug\n*F\n+ 1 AdcAliNetService.kt\ncom/aliexpress/adc/bridge/systemwebview/net/impl/AdcAliNetService\n*L\n70#1:82,2\n*E\n"})
public final class a extends com.aliexpress.adc.bridge.systemwebview.net.adapter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public Future<l> a;

    @NotNull
    public final g b;

    public a() {
        AEApp aEApp = com.aidc.immortal.a.a;
        i.e(aEApp, "getContext()");
        this.b = new g(aEApp);
    }

    @Override // com.aliexpress.adc.bridge.systemwebview.net.adapter.a
    public final void a(@NotNull String str, @Nullable Map map, @NotNull zp.a aVar, @NotNull WebResponseFuture$1 webResponseFuture$1) {
        k kVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "669808082")) {
            iSurgeon.surgeon$dispatch("669808082", new Object[]{this, str, map, aVar, webResponseFuture$1});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "859558850")) {
            kVar = (k) iSurgeon2.surgeon$dispatch("859558850", new Object[]{this, str, map, aVar});
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            linkedHashMap.putAll(ur.c.a.b(str));
            linkedHashMap.put("accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,image/apng,*/*,image/avif;q=0.8");
            linkedHashMap.put("user-agent", com.aliexpress.adc.prefetch.html.k.b());
            k jVar = new j(str);
            ((j) jVar).b = false;
            ((j) jVar).k = aVar.b();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                jVar.addHeader((String) entry.getKey(), (String) entry.getValue());
            }
            ((j) jVar).f = 1;
            ((j) jVar).i = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL;
            ((j) jVar).j = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL;
            jVar.c("EnableCookie", WVUCWebView.isNeedCookie(str) ? "true" : "false");
            ((j) jVar).d = NetType.GET;
            kVar = jVar;
        }
        this.a = this.b.a(kVar, null, new c(aVar, webResponseFuture$1));
    }
}
