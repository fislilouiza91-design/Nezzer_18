package com.aliexpress.adc.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.pojo.UrlResourceRequest;
import com.aliexpress.adc.cache.pojo.UrlResourceResponse;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nResourceParallelLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceParallelLoader.kt\ncom/aliexpress/adc/cache/ResourceParallelLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,47:1\n1747#2,3:48\n288#2,2:51\n*S KotlinDebug\n*F\n+ 1 ResourceParallelLoader.kt\ncom/aliexpress/adc/cache/ResourceParallelLoader\n*L\n41#1:48,3\n43#1:51,2\n*E\n"})
public final class ResourceParallelLoader {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final z a;

    public ResourceParallelLoader() {
        ax1.a aVar = q0.b;
        kotlin.jvm.internal.i.f(aVar, "dispatcher");
        this.a = aVar;
    }

    public static final String a(ResourceParallelLoader resourceParallelLoader, List list, String str) {
        Object next;
        byte[] bArrA;
        resourceParallelLoader.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-38582264")) {
            return (String) iSurgeon.surgeon$dispatch("-38582264", new Object[]{resourceParallelLoader, list, str});
        }
        List list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((c) it.next()).c(str)) {
                    Iterator it2 = list2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!((c) next).c(str));
                    c cVar = (c) next;
                    if (cVar != null && (bArrA = cVar.a(str)) != null) {
                        return t.k(bArrA);
                    }
                    break;
                    break;
                }
            }
        }
        return null;
    }

    public static final Object b(ResourceParallelLoader resourceParallelLoader, UrlResourceRequest urlResourceRequest, List list, ResourceParallelLoader$load$1 resourceParallelLoader$load$1) {
        resourceParallelLoader.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-820166406") ? iSurgeon.surgeon$dispatch("-820166406", new Object[]{resourceParallelLoader, urlResourceRequest, list, resourceParallelLoader$load$1}) : f0.c(new ResourceParallelLoader$loadResources$2(urlResourceRequest, resourceParallelLoader, list, null), resourceParallelLoader$load$1);
    }

    @NotNull
    public final UrlResourceResponse c(@NotNull UrlResourceRequest urlResourceRequest, @NotNull List<? extends c> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707745870")) {
            return (UrlResourceResponse) iSurgeon.surgeon$dispatch("707745870", new Object[]{this, urlResourceRequest, list});
        }
        kotlin.jvm.internal.i.f(list, PhotoPickerActivity.PHOTO_PICKER_LIST);
        return (UrlResourceResponse) kotlinx.coroutines.f.b(new ResourceParallelLoader$load$1(this, urlResourceRequest, list, null));
    }
}
