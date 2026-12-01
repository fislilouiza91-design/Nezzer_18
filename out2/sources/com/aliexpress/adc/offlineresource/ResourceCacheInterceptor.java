package com.aliexpress.adc.offlineresource;

import android.text.TextUtils;
import ar.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.manifest.model.ManifestModel;
import com.aliexpress.adc.manifest.model.SandboxResourceConfigModel;
import ds.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import jq.c;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ResourceCacheInterceptor implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kotlin.e a = f.b(new kv1.a<a>() { // from class: com.aliexpress.adc.offlineresource.ResourceCacheInterceptor$mOfflineResourceRule$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ResourceCacheInterceptor.a m26invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1070931232") ? (ResourceCacheInterceptor.a) iSurgeon.surgeon$dispatch("-1070931232", new Object[]{this}) : new ResourceCacheInterceptor.a();
        }
    });

    @NotNull
    public final kotlin.e b = f.b(new kv1.a<ar.a>() { // from class: com.aliexpress.adc.offlineresource.ResourceCacheInterceptor$sandboxResourceRule$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a m27invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1025851726") ? (a) iSurgeon.surgeon$dispatch("-1025851726", new Object[]{this}) : new a();
        }
    });

    @SourceDebugExtension({"SMAP\nResourceCacheInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceCacheInterceptor.kt\ncom/aliexpress/adc/offlineresource/ResourceCacheInterceptor$OfflineResourceRule\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,165:1\n1855#2,2:166\n1747#2,3:168\n*S KotlinDebug\n*F\n+ 1 ResourceCacheInterceptor.kt\ncom/aliexpress/adc/offlineresource/ResourceCacheInterceptor$OfflineResourceRule\n*L\n87#1:166,2\n134#1:168,3\n*E\n"})
    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

        @Nullable
        public List<String> b;

        @Nullable
        public List<String> c;

        public final List<String> a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1879576967")) {
                return (List) iSurgeon.surgeon$dispatch("-1879576967", new Object[]{this, str});
            }
            try {
                String strH = AdcConfigManager.a.h(str, null);
                if (!TextUtils.isEmpty(strH)) {
                    return w.M(strH, new String[]{","}, 0, 6);
                }
                Result.constructor-impl(l.a);
                return null;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return null;
            }
        }

        @NotNull
        public final List<Pattern> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2066545457") ? (List) iSurgeon.surgeon$dispatch("2066545457", new Object[]{this}) : this.a;
        }

        public final void c(@NotNull List<String> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-83905012")) {
                iSurgeon.surgeon$dispatch("-83905012", new Object[]{this, list});
                return;
            }
            i.f(list, "rules");
            CopyOnWriteArrayList copyOnWriteArrayList = this.a;
            copyOnWriteArrayList.clear();
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    Pattern patternCompile = Pattern.compile(str);
                    i.e(patternCompile, "compile(it)");
                    copyOnWriteArrayList.add(patternCompile);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0067 A[EDGE_INSN: B:19:0x0067->B:31:0x0090 BREAK  A[LOOP:2: B:26:0x007d->B:74:?]] */
        public final boolean d(@NotNull String str) {
            List<String> listA;
            boolean zBooleanValue;
            List listI;
            boolean zBooleanValue2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2051336737")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2051336737", new Object[]{this, str})).booleanValue();
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.a;
            if (!copyOnWriteArrayList.isEmpty()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon2, "1380830714")) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1610534722")) {
                        listA = (List) iSurgeon3.surgeon$dispatch("-1610534722", new Object[]{this});
                    } else {
                        listA = this.c;
                        if (listA == null) {
                            listA = a("offline_resource_black_list");
                            this.c = listA;
                        }
                    }
                    if (listA != null) {
                        List<String> list = listA;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    zBooleanValue = false;
                                    break;
                                }
                                if (w.u(str, (String) it.next(), false)) {
                                    zBooleanValue = true;
                                    break;
                                }
                            }
                        } else {
                            zBooleanValue = false;
                            break;
                        }
                    } else {
                        zBooleanValue = false;
                        break;
                    }
                } else {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1380830714", new Object[]{this, str})).booleanValue();
                }
                if (!zBooleanValue) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon4, "-1055998988")) {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "1894394706")) {
                            listI = (List) iSurgeon5.surgeon$dispatch("1894394706", new Object[]{this});
                        } else {
                            if (this.b == null) {
                                this.b = a("offline_resource_url_suffix");
                            }
                            listI = this.b;
                            if (listI == null) {
                                listI = r.i(new String[]{"js", "css"});
                                this.b = listI;
                            }
                        }
                        if (listI != null) {
                            Iterator it2 = listI.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    zBooleanValue2 = false;
                                    break;
                                }
                                if (t.l(str, (String) it2.next(), false)) {
                                    zBooleanValue2 = true;
                                    break;
                                }
                            }
                        } else {
                            zBooleanValue2 = false;
                            break;
                        }
                    } else {
                        zBooleanValue2 = ((Boolean) iSurgeon4.surgeon$dispatch("-1055998988", new Object[]{this, str})).booleanValue();
                    }
                    if (zBooleanValue2) {
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "2043902730")) {
                            return ((Boolean) iSurgeon6.surgeon$dispatch("2043902730", new Object[]{this, str})).booleanValue();
                        }
                        Iterator it3 = copyOnWriteArrayList.iterator();
                        while (it3.hasNext()) {
                            if (((Pattern) it3.next()).matcher(str).find()) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }
    }

    @Override // ds.e
    public final void a(@NotNull as.g gVar, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-628961129")) {
            iSurgeon.surgeon$dispatch("-628961129", new Object[]{this, gVar, str});
        } else {
            e.a.a(this, gVar, str);
        }
    }

    @Override // ds.e
    @Nullable
    public final as.f b(@NotNull as.g gVar, @NotNull String str, @NotNull as.e eVar) {
        l lVar;
        c cVarA;
        ManifestModel manifestModelB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707693764")) {
            return (as.f) iSurgeon.surgeon$dispatch("707693764", new Object[]{this, gVar, str, eVar});
        }
        i.f(gVar, "view");
        i.f(eVar, "request");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1978380246")) {
            iSurgeon2.surgeon$dispatch("-1978380246", new Object[]{this, gVar});
        } else if (c().b().isEmpty()) {
            try {
                as.c pageView = gVar.getPageView();
                if (pageView == null || (cVarA = pageView.a()) == null || (manifestModelB = cVarA.b()) == null) {
                    lVar = null;
                } else {
                    ArrayList<String> arrayList = manifestModelB.offlineResources;
                    i.e(arrayList, "this.offlineResources");
                    d(arrayList);
                    lVar = l.a;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        boolean z = AdcConfigManager.a.e("enable_offline_resource", true) && c().d(str);
        Map<String, String> requestHeaders = eVar.getRequestHeaders();
        i.e(requestHeaders, "request.requestHeaders");
        requestHeaders.put("KEY_ENABLE_OFFLINE_RESOURCE", String.valueOf(z));
        ISurgeon iSurgeon3 = $surgeonFlag;
        String strA = (InstrumentAPI.support(iSurgeon3, "-846200934") ? (ar.a) iSurgeon3.surgeon$dispatch("-846200934", new Object[]{this}) : (ar.a) this.b.getValue()).a();
        if (strA != null && strA.length() != 0) {
            Map<String, String> requestHeaders2 = eVar.getRequestHeaders();
            i.e(requestHeaders2, "request.requestHeaders");
            requestHeaders2.put("KEY_SANDBOX_NAMESPACE", strA);
        }
        ir.g gVarN = ir.c.a().n();
        if (gVarN != null) {
            return gVarN.a(gVar.getView(), eVar);
        }
        return null;
    }

    public final a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1427128234") ? (a) iSurgeon.surgeon$dispatch("-1427128234", new Object[]{this}) : (a) this.a.getValue();
    }

    public final void d(@NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "603355910")) {
            iSurgeon.surgeon$dispatch("603355910", new Object[]{this, list});
            return;
        }
        i.f(list, "rules");
        try {
            c().c(list);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void e(@Nullable String str, @Nullable SandboxResourceConfigModel sandboxResourceConfigModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-19079763")) {
            iSurgeon.surgeon$dispatch("-19079763", new Object[]{this, str, sandboxResourceConfigModel});
        } else {
            if (str == null || str.length() == 0 || sandboxResourceConfigModel == null) {
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "-846200934") ? (ar.a) iSurgeon2.surgeon$dispatch("-846200934", new Object[]{this}) : (ar.a) this.b.getValue()).b(str, sandboxResourceConfigModel);
        }
    }
}
