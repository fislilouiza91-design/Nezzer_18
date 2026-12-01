package com.aliexpress.adc.cache;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.pojo.UrlResourceRequest;
import com.aliexpress.adc.cache.pojo.UrlResourceResponse;
import com.aliexpress.adc.config.AdcConfigManager;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nNetworkLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkLoader.kt\ncom/aliexpress/adc/cache/NetworkLoader\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,108:1\n215#2,2:109\n*S KotlinDebug\n*F\n+ 1 NetworkLoader.kt\ncom/aliexpress/adc/cache/NetworkLoader\n*L\n65#1:109,2\n*E\n"})
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @SourceDebugExtension({"SMAP\nNetworkLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkLoader.kt\ncom/aliexpress/adc/cache/NetworkLoader$load$respMap$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1864#2,3:109\n1864#2,3:112\n*S KotlinDebug\n*F\n+ 1 NetworkLoader.kt\ncom/aliexpress/adc/cache/NetworkLoader$load$respMap$1\n*L\n49#1:109,3\n55#1:112,3\n*E\n"})
    public static final class a implements com.aliexpress.adc.utils.h.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ UrlResourceRequest a;

        public a(UrlResourceRequest urlResourceRequest) {
            this.a = urlResourceRequest;
        }

        @Override // com.aliexpress.adc.utils.h.a
        public final void a(@NotNull List<String> list, @NotNull List<String> list2) {
            int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1480770787")) {
                iSurgeon.surgeon$dispatch("1480770787", new Object[]{this, list, list2});
                return;
            }
            UrlResourceRequest urlResourceRequest = this.a;
            String sandboxNamespace = urlResourceRequest.getSandboxNamespace();
            if (sandboxNamespace != null && sandboxNamespace.length() != 0) {
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        r.l();
                        throw null;
                    }
                    String str = list2.get(i);
                    l lVar = l.a;
                    String sandboxNamespace2 = urlResourceRequest.getSandboxNamespace();
                    kotlin.jvm.internal.i.f(str, "<this>");
                    byte[] bytes = str.getBytes(kotlin.text.d.b);
                    kotlin.jvm.internal.i.e(bytes, "getBytes(...)");
                    lVar.d(sandboxNamespace2, (String) obj, bytes);
                    i = i2;
                }
                return;
            }
            if (urlResourceRequest.isOfflineResource()) {
                for (Object obj2 : list) {
                    int i3 = i + 1;
                    if (i < 0) {
                        r.l();
                        throw null;
                    }
                    String str2 = list2.get(i);
                    f fVar = f.a;
                    kotlin.jvm.internal.i.f(str2, "<this>");
                    byte[] bytes2 = str2.getBytes(kotlin.text.d.b);
                    kotlin.jvm.internal.i.e(bytes2, "getBytes(...)");
                    fVar.f((String) obj2, bytes2);
                    i = i3;
                }
            }
        }
    }

    @Nullable
    public final UrlResourceResponse a(@NotNull UrlResourceRequest urlResourceRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-207112202")) {
            return (UrlResourceResponse) iSurgeon.surgeon$dispatch("-207112202", new Object[]{this, urlResourceRequest});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        String str = null;
        if (InstrumentAPI.support(iSurgeon2, "-1893660061") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1893660061", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_resource_net_proxy", true)) {
            if (!urlResourceRequest.isCombo()) {
                String url = urlResourceRequest.getUrl();
                boolean zIsOfflineResource = urlResourceRequest.isOfflineResource();
                String sandboxNamespace = urlResourceRequest.getSandboxNamespace();
                Map<String, String> requestHeaders = urlResourceRequest.getRequestHeaders();
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "37481201")) {
                    str = (String) iSurgeon3.surgeon$dispatch("37481201", new Object[]{this, url, Boolean.valueOf(zIsOfflineResource), sandboxNamespace, requestHeaders});
                } else {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    String strG = InstrumentAPI.support(iSurgeon4, "235853288") ? (String) iSurgeon4.surgeon$dispatch("235853288", new Object[]{this, url, requestHeaders}) : or.c.g(url, "adc-runtime", requestHeaders);
                    if (strG == null || TextUtils.isEmpty(strG)) {
                        com.aliexpress.adc.utils.d.r("request: " + url + " failed");
                    } else {
                        if (sandboxNamespace != null && sandboxNamespace.length() != 0) {
                            l lVar = l.a;
                            byte[] bytes = strG.getBytes(kotlin.text.d.b);
                            kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
                            lVar.d(sandboxNamespace, url, bytes);
                        } else if (zIsOfflineResource) {
                            f fVar = f.a;
                            byte[] bytes2 = strG.getBytes(kotlin.text.d.b);
                            kotlin.jvm.internal.i.e(bytes2, "this as java.lang.String).getBytes(charset)");
                            fVar.f(url, bytes2);
                        } else {
                            com.aliexpress.adc.utils.d.r("request: " + url + " , not offline will not save");
                        }
                        str = strG;
                    }
                }
                UrlResourceResponse urlResourceResponse = new UrlResourceResponse(urlResourceRequest);
                if (str != null) {
                    urlResourceResponse.addComboContent(urlResourceRequest.getUrl(), str);
                    return urlResourceResponse;
                }
                urlResourceResponse.addInvalidUrl(urlResourceRequest.getUrl());
                return urlResourceResponse;
            }
            Map<String, String> mapB = com.aliexpress.adc.utils.h.b(urlResourceRequest.getUrl(), urlResourceRequest.getReqUrlList(), "adc-runtime", new a(urlResourceRequest));
            if (mapB != null) {
                UrlResourceResponse urlResourceResponse2 = new UrlResourceResponse(urlResourceRequest);
                for (Map.Entry<String, String> entry : mapB.entrySet()) {
                    String value = entry.getValue();
                    if (value != null) {
                        urlResourceResponse2.addComboContent(entry.getKey(), value);
                    } else {
                        urlResourceResponse2.addInvalidUrl(entry.getKey());
                    }
                }
                return urlResourceResponse2;
            }
        }
        return null;
    }
}
