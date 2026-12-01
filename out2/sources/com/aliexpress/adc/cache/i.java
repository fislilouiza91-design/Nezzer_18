package com.aliexpress.adc.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.pojo.ResourceItem;
import com.aliexpress.adc.cache.pojo.UrlResourceRequest;
import com.aliexpress.adc.cache.pojo.UrlResourceResponse;
import com.aliexpress.adc.cache.pojo.WebResourceRequestBean;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.EmptyList;
import kotlin.collections.q;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nResourceRequestManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceRequestManager.kt\ncom/aliexpress/adc/cache/ResourceRequestManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1855#2,2:107\n*S KotlinDebug\n*F\n+ 1 ResourceRequestManager.kt\ncom/aliexpress/adc/cache/ResourceRequestManager\n*L\n79#1:107,2\n*E\n"})
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a a = new a();

    @NotNull
    public final e b = new e();

    @Nullable
    public final ResourceItem a(@NotNull WebResourceRequestBean webResourceRequestBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-932972987")) {
            return (ResourceItem) iSurgeon.surgeon$dispatch("-932972987", new Object[]{this, webResourceRequestBean});
        }
        String url = webResourceRequestBean.getUrl();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-457921830") ? ((Boolean) iSurgeon2.surgeon$dispatch("-457921830", new Object[]{this, url})).booleanValue() : t.l(url, ".js", false) || t.l(url, ".css", false)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String sandboxNamespace = webResourceRequestBean.getSandboxNamespace();
            boolean zIsSupportOfflineResource = webResourceRequestBean.isSupportOfflineResource();
            UrlResourceRequest urlResourceRequest = new UrlResourceRequest(url, null, zIsSupportOfflineResource, sandboxNamespace, webResourceRequestBean.getRequest(), 2, null);
            UrlResourceResponse urlResourceResponseC = this.a.c(urlResourceRequest);
            if (urlResourceResponseC.isValid()) {
                String content = urlResourceResponseC.getContent();
                if (content != null) {
                    com.aliexpress.adc.utils.d.r("load Total cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms from cache, url = " + url);
                    return new ResourceItem(true, content, EmptyList.INSTANCE);
                }
            } else {
                if (sandboxNamespace == null || sandboxNamespace.length() == 0) {
                    if (!zIsSupportOfflineResource) {
                        com.aliexpress.adc.utils.d.r("not support offline resource " + url);
                        return null;
                    }
                } else if (com.aliexpress.adc.utils.g.d(url)) {
                }
                CopyOnWriteArrayList<String> invalidUrlList = urlResourceResponseC.getInvalidUrlList();
                int size = invalidUrlList.size();
                e eVar = this.b;
                if (size == 1) {
                    String str = invalidUrlList.get(0);
                    kotlin.jvm.internal.i.e(str, "notHitCacheUrlList[0]");
                    UrlResourceResponse urlResourceResponseA = eVar.a(new UrlResourceRequest(str, null, true, sandboxNamespace, webResourceRequestBean.getRequest(), 2, null));
                    if (urlResourceResponseA != null) {
                        if (urlResourceResponseA.isValid()) {
                            ConcurrentHashMap<String, String> comboContents = urlResourceResponseC.getComboContents();
                            ConcurrentHashMap<String, String> comboContents2 = urlResourceResponseA.getComboContents();
                            StringBuilder sb = new StringBuilder();
                            for (String str2 : urlResourceRequest.getReqUrlList()) {
                                if (comboContents.containsKey(str2)) {
                                    sb.append(comboContents.get(str2));
                                } else if (comboContents2.containsKey(str2)) {
                                    sb.append(comboContents2.get(str2));
                                }
                            }
                            String string = sb.toString();
                            kotlin.jvm.internal.i.e(string, "resultBuilder.toString()");
                            ResourceItem resourceItem = new ResourceItem(true, string, urlResourceResponseA.getRequest().getComboPaths());
                            com.aliexpress.adc.utils.d.r("load Total cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms from cache and net, cacheSize: " + comboContents.size() + ", netSize:" + comboContents2.size() + " , url = " + url);
                            return resourceItem;
                        }
                        com.aliexpress.adc.utils.d.r("load failed, url = " + url);
                        return null;
                    }
                } else {
                    UrlResourceResponse urlResourceResponseA2 = eVar.a(new UrlResourceRequest(url, null, true, sandboxNamespace, webResourceRequestBean.getRequest(), 2, null));
                    if (urlResourceResponseA2 != null) {
                        if (urlResourceResponseA2.isValid()) {
                            String content2 = urlResourceResponseA2.getContent();
                            if (content2 != null) {
                                com.aliexpress.adc.utils.d.r("load Total cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms from net, url = " + url);
                                return new ResourceItem(false, content2, q.b(url));
                            }
                        }
                        com.aliexpress.adc.utils.d.r("load failed, url = " + url);
                        return null;
                    }
                }
            }
        }
        return null;
    }
}
