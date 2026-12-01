package com.aliexpress.adc.prefetch.html;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.SnapshotApi;
import com.aliexpress.adc.ssr.chunk.CacheItemType;
import com.aliexpress.adc.utils.TaskUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CdnHtmlCache a;

    @NotNull
    public final b b = new b();

    @NotNull
    public final cr.g c = new cr.g();

    @NotNull
    public final l d = new l();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ f b;
        public final /* synthetic */ Uri c;

        public a(String str, f fVar, Uri uri) {
            this.a = str;
            this.b = fVar;
            this.c = uri;
        }

        public final void a(@NotNull b.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "202924383")) {
                iSurgeon.surgeon$dispatch("202924383", new Object[]{this, aVar});
                return;
            }
            if (aVar.d()) {
                com.aliexpress.adc.utils.d.e("downloadCdnHtml success, cacheKey = " + this.a);
                String strA = aVar.a();
                if (strA == null || strA.length() == 0) {
                    return;
                }
                f fVar = this.b;
                Uri uri = this.c;
                f.d(fVar, uri, strA, aVar);
                f.c(fVar, uri, aVar);
            }
        }
    }

    public f(@NotNull CdnHtmlCache cdnHtmlCache) {
        this.a = cdnHtmlCache;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void a(ArrayList arrayList, f fVar) {
        List<? extends Uri> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "962263335")) {
            iSurgeon.surgeon$dispatch("962263335", new Object[]{arrayList, fVar});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "this$0");
        com.aliexpress.adc.config.e eVar = com.aliexpress.adc.config.e.d;
        if (!eVar.z()) {
            com.aliexpress.adc.utils.d.e("startPrefetchPages enable = false");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        com.aliexpress.adc.utils.d.e("startPrefetchPages，urlList size = " + arrayList.size());
        if (!arrayList.isEmpty()) {
            arrayList2.addAll(arrayList);
        }
        List<String> listB = eVar.B();
        com.aliexpress.adc.utils.d.e("startPrefetchPages configPrefetchUrlList size = " + listB.size());
        if (!listB.isEmpty()) {
            arrayList2.addAll(listB);
        }
        if (arrayList2.isEmpty()) {
            com.aliexpress.adc.utils.d.e("startPrefetchPages prefetchUrlList is empty");
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1955224236")) {
            list = (List) iSurgeon2.surgeon$dispatch("-1955224236", new Object[]{fVar, arrayList2});
        } else {
            ArrayList arrayList3 = new ArrayList();
            try {
                HashSet hashSet = new HashSet();
                for (String str : y.m0(arrayList2)) {
                    if (er.a.O(str)) {
                        dr.a aVar = dr.a.a;
                        Uri uri = Uri.parse(str);
                        kotlin.jvm.internal.i.e(uri, "parse(url)");
                        dr.g gVarB = aVar.b(uri, null);
                        String strG = gVarB.g();
                        if (!hashSet.contains(strG)) {
                            arrayList3.add(gVarB.e());
                            hashSet.add(strG);
                        }
                    }
                }
                Result.constructor-impl(kotlin.l.a);
                list = arrayList3;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                list = arrayList3;
            }
        }
        fVar.d.b(list);
    }

    public static void b(String str, f fVar, Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2058578998")) {
            iSurgeon.surgeon$dispatch("2058578998", new Object[]{str, fVar, uri});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "this$0");
        kotlin.jvm.internal.i.f(uri, "$uri");
        try {
            j.a.f();
            com.aliexpress.adc.utils.d.e("CdnHtmlPrefetchManager startPrefetchTabPage url = ".concat(str));
            fVar.f(uri, false, null);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static final void c(f fVar, Uri uri, b.a aVar) {
        fVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2020620774")) {
            iSurgeon.surgeon$dispatch("2020620774", new Object[]{fVar, uri, aVar});
            return;
        }
        try {
            com.aliexpress.adc.ssr.chunk.b.a aVar2 = com.aliexpress.adc.ssr.chunk.b.d;
            String strB = aVar2.b("x-hash-tag", aVar.c());
            String strB2 = aVar2.b("x-fcc-key", aVar.c());
            String string = uri.toString();
            kotlin.jvm.internal.i.e(string, "uri.toString()");
            com.aliexpress.adc.utils.d.e("saveHashTagAndFccKey, pageId = " + er.a.m(uri) + ", hasTag = " + strB + " , fccKey = " + strB2);
            if (strB != null && strB.length() != 0) {
                com.aliexpress.adc.ssr.chunk.i.a.b(string, strB);
            }
            if (strB2 != null && strB2.length() != 0) {
                com.aliexpress.adc.ssr.chunk.d.a.d(com.aliexpress.adc.ssr.chunk.a.a.a(string), strB2);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static final void d(f fVar, Uri uri, String str, b.a aVar) {
        fVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1384255652")) {
            iSurgeon.surgeon$dispatch("-1384255652", new Object[]{fVar, uri, str, aVar});
            return;
        }
        try {
            int iC = w.C(str, "<!--first_chunk_end-->", 0, false, 6);
            if (iC >= 0) {
                String strSubstring = str.substring(0, iC);
                kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                if (!TextUtils.isEmpty(strSubstring)) {
                    String strConcat = strSubstring.concat("<!--first_chunk_end-->");
                    Uri uriF = com.aliexpress.adc.utils.w.f(uri, r.i(new String[]{"adc_strategy"}), i0.k(new Pair[]{new Pair("adc_strategy", SnapshotApi.NAME)}));
                    com.aliexpress.adc.utils.d.e("saveSnapShot, url : " + uriF);
                    fVar.a.o(uriF, strConcat, CacheItemType.TYPE_CDN_SNP, com.aliexpress.adc.ssr.chunk.b.d.c("eagleeye-traceid", aVar.c()));
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1514901870")) {
            iSurgeon.surgeon$dispatch("-1514901870", new Object[]{this, str});
            return;
        }
        com.aliexpress.adc.utils.d.e("clearCache , source = " + str);
        this.a.b();
        this.b.a();
    }

    public final void f(@NotNull Uri uri, boolean z, @Nullable String str) {
        b bVar = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1219154859")) {
            iSurgeon.surgeon$dispatch("1219154859", new Object[]{this, uri, Boolean.valueOf(z), str});
            return;
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        try {
            String string = uri.toString();
            kotlin.jvm.internal.i.e(string, "uri.toString()");
            String strM = er.a.m(uri);
            String strA = CdnHtmlCache.f.a(uri);
            if (!z && this.a.c(uri)) {
                com.aliexpress.adc.utils.d.e("cache exist, cacheKey = " + strA);
            } else if (bVar.c(strM)) {
                com.aliexpress.adc.utils.d.e("downloading, cacheKey = " + strA);
            } else {
                bVar.d(strM, string, new a(strA, this, uri), str);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void g(@NotNull ArrayList arrayList) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-677581213")) {
            iSurgeon.surgeon$dispatch("-677581213", new Object[]{this, arrayList});
        } else {
            TaskUtil.h(new d(arrayList, this, i), "HtmlPrefetchManager");
        }
    }

    public final void h(@NotNull final Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183696299")) {
            iSurgeon.surgeon$dispatch("-1183696299", new Object[]{this, uri});
            return;
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        final String string = uri.toString();
        kotlin.jvm.internal.i.e(string, "uri.toString()");
        this.c.b(new cr.g.a(string, new Runnable() { // from class: com.aliexpress.adc.prefetch.html.e
            @Override // java.lang.Runnable
            public final void run() {
                f.b(string, this, uri);
            }
        }));
    }

    public final void i(@NotNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1286310042")) {
            iSurgeon.surgeon$dispatch("1286310042", new Object[]{this, arrayList});
            return;
        }
        com.aliexpress.adc.utils.d.e("updateUrlList size = " + arrayList.size());
        arrayList.isEmpty();
    }
}
