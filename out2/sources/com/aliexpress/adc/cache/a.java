package com.aliexpress.adc.cache;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.pojo.UrlResourceRequest;
import com.aliexpress.adc.cache.pojo.UrlResourceResponse;
import com.aliexpress.adc.cache.upr.UprManager;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAdcCacheLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcCacheLoader.kt\ncom/aliexpress/adc/cache/AdcCacheLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n1855#2,2:113\n1855#2,2:115\n288#2,2:117\n*S KotlinDebug\n*F\n+ 1 AdcCacheLoader.kt\ncom/aliexpress/adc/cache/AdcCacheLoader\n*L\n70#1:113,2\n89#1:115,2\n110#1:117,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final f a = f.a;

    @NotNull
    public final c b = UprManager.a.i();

    @NotNull
    public final d c = new d();

    @NotNull
    public final b d = new b();

    @NotNull
    public final ResourceParallelLoader e = new ResourceParallelLoader();

    public final List<c> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "894557813")) {
            return (List) iSurgeon.surgeon$dispatch("894557813", new Object[]{this});
        }
        b bVar = this.d;
        return r.g(new c[]{this.c, this.b, this.a, bVar});
    }

    public final String b(String str, List list) {
        Object next;
        byte[] bArrA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1489614992")) {
            return (String) iSurgeon.surgeon$dispatch("-1489614992", new Object[]{this, list, str});
        }
        if (list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((c) next).c(str));
        c cVar = (c) next;
        if (cVar == null || (bArrA = cVar.a(str)) == null) {
            return null;
        }
        return t.k(bArrA);
    }

    @NotNull
    public final UrlResourceResponse c(@NotNull UrlResourceRequest urlResourceRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "423596272")) {
            return (UrlResourceResponse) iSurgeon.surgeon$dispatch("423596272", new Object[]{this, urlResourceRequest});
        }
        List<c> listA = a();
        String sandboxNamespace = urlResourceRequest.getSandboxNamespace();
        String strB = null;
        if (!urlResourceRequest.isCombo()) {
            if (sandboxNamespace != null && sandboxNamespace.length() != 0) {
                byte[] bArrB = l.a.b(urlResourceRequest.getSandboxNamespace(), urlResourceRequest.getUrl());
                strB = bArrB != null ? new String(bArrB, kotlin.text.d.b) : null;
                if (strB != null && strB.length() != 0) {
                    com.aliexpress.adc.utils.d.r("sandbox load success: " + urlResourceRequest.getUrl());
                }
            }
            if (strB == null || strB.length() == 0) {
                strB = b(urlResourceRequest.getUrl(), listA);
            }
            UrlResourceResponse urlResourceResponse = new UrlResourceResponse(urlResourceRequest);
            if (strB == null || TextUtils.isEmpty(strB)) {
                urlResourceResponse.addInvalidUrl(urlResourceRequest.getUrl());
                return urlResourceResponse;
            }
            urlResourceResponse.addComboContent(urlResourceRequest.getUrl(), strB);
            return urlResourceResponse;
        }
        if (sandboxNamespace == null || sandboxNamespace.length() == 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1125058947")) {
                return (UrlResourceResponse) iSurgeon2.surgeon$dispatch("-1125058947", new Object[]{this, listA, urlResourceRequest});
            }
            List<String> reqUrlList = urlResourceRequest.getReqUrlList();
            if (reqUrlList.size() > 10) {
                return this.e.c(urlResourceRequest, a());
            }
            UrlResourceResponse urlResourceResponse2 = new UrlResourceResponse(urlResourceRequest);
            for (String str : reqUrlList) {
                String strB2 = b(str, listA);
                if (strB2 == null || TextUtils.isEmpty(strB2)) {
                    urlResourceResponse2.addInvalidUrl(str);
                } else {
                    urlResourceResponse2.addComboContent(str, strB2);
                }
            }
            return urlResourceResponse2;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1006988644")) {
            return (UrlResourceResponse) iSurgeon3.surgeon$dispatch("-1006988644", new Object[]{this, listA, urlResourceRequest, sandboxNamespace});
        }
        List<String> reqUrlList2 = urlResourceRequest.getReqUrlList();
        UrlResourceResponse urlResourceResponse3 = new UrlResourceResponse(urlResourceRequest);
        try {
            for (String str2 : reqUrlList2) {
                byte[] bArrB2 = l.a.b(sandboxNamespace, str2);
                String str3 = bArrB2 != null ? new String(bArrB2, kotlin.text.d.b) : null;
                if (str3 == null || str3.length() == 0) {
                    str3 = b(str2, listA);
                }
                if (str3 == null || TextUtils.isEmpty(str3)) {
                    urlResourceResponse3.addInvalidUrl(str2);
                } else {
                    urlResourceResponse3.addComboContent(str2, str3);
                }
            }
            Result.constructor-impl(kotlin.l.a);
            return urlResourceResponse3;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return urlResourceResponse3;
        }
    }
}
