package com.aliexpress.adc.prefetch.html;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.model.TabHeaderModel;
import com.aliexpress.adc.utils.w;
import com.aliexpress.adc.utils.x;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ConcurrentHashMap<String, C0022b> a = new ConcurrentHashMap<>();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public boolean a;

        @Nullable
        public String b;

        @Nullable
        public TreeMap c;

        public a() {
            throw null;
        }

        public a(int i) {
            this.a = false;
            this.b = null;
            this.c = null;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-235523829") ? (String) iSurgeon.surgeon$dispatch("-235523829", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1043568954")) {
                return (String) iSurgeon.surgeon$dispatch("1043568954", new Object[]{this});
            }
            return null;
        }

        @Nullable
        public final Map<String, List<String>> c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1734505146") ? (Map) iSurgeon.surgeon$dispatch("1734505146", new Object[]{this}) : this.c;
        }

        public final boolean d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-946854361")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-946854361", new Object[]{this})).booleanValue();
            }
            return this.a && !TextUtils.isEmpty(this.b);
        }

        public final void e(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "995939123")) {
                iSurgeon.surgeon$dispatch("995939123", new Object[]{this, str});
            } else {
                this.b = str;
            }
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1930144982")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1930144982", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a == aVar.a && kotlin.jvm.internal.i.a(this.b, aVar.b) && kotlin.jvm.internal.i.a(this.c, aVar.c)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final void f(@Nullable TreeMap treeMap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-965090284")) {
                iSurgeon.surgeon$dispatch("-965090284", new Object[]{this, treeMap});
            } else {
                this.c = treeMap;
            }
        }

        public final void g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-223241312")) {
                iSurgeon.surgeon$dispatch("-223241312", new Object[]{this, Boolean.TRUE});
            } else {
                this.a = true;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1664611187")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1664611187", new Object[]{this})).intValue();
            }
            boolean z = this.a;
            int i = (z ? 1 : z) * 31;
            String str = this.b;
            int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 961;
            TreeMap treeMap = this.c;
            return iHashCode + (treeMap != null ? treeMap.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "816628503")) {
                return (String) iSurgeon.surgeon$dispatch("816628503", new Object[]{this});
            }
            return "HtmlDownLoadResult(success=" + this.a + ", data=" + this.b + ", errorMsg=null, headers=" + this.c + ')';
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.adc.prefetch.html.b$b, reason: collision with other inner class name */
    public static final class C0022b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public String a;
        public int b;

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1763156787") ? ((Integer) iSurgeon.surgeon$dispatch("-1763156787", new Object[]{this})).intValue() : this.b;
        }

        public final void b(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-582012043")) {
                iSurgeon.surgeon$dispatch("-582012043", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.b = i;
            }
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-924331743")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-924331743", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof C0022b) {
                    C0022b c0022b = (C0022b) obj;
                    if (kotlin.jvm.internal.i.a(this.a, c0022b.a) && this.b == c0022b.b) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1470880040") ? ((Integer) iSurgeon.surgeon$dispatch("-1470880040", new Object[]{this})).intValue() : ((this.a.hashCode() * 31) + this.b) * 31;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1772804052")) {
                return (String) iSurgeon.surgeon$dispatch("-1772804052", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("HtmlDownLoadStatus(pageId=");
            sb.append(this.a);
            sb.append(", downloadStatus=");
            return com.alibaba.fastjson.serializer.b.c(this.b, ", errorMsg=null)", sb);
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "625276362")) {
            iSurgeon.surgeon$dispatch("625276362", new Object[]{this});
        } else {
            this.a.clear();
        }
    }

    public final void b(String str, String str2, c cVar) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1702392160")) {
            iSurgeon.surgeon$dispatch("-1702392160", new Object[]{this, str, str2, cVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1369830515")) {
            string = (String) iSurgeon2.surgeon$dispatch("-1369830515", new Object[]{this, str});
        } else {
            try {
                Uri uriB = x.b(str);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("adc_strategy", "cdn");
                linkedHashMap.put(TabHeaderModel.POSITION_STATIC, "true");
                linkedHashMap.put("adc_direct_ssr", "true");
                string = w.f(uriB, r.g(new String[]{"adc_strategy", TabHeaderModel.POSITION_STATIC, "adc_direct_ssr", "wh_html"}), linkedHashMap).toString();
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                string = null;
            }
        }
        com.aliexpress.adc.utils.d.e("CdnHtmlDownLoadHelper convertOriginUrl url = " + str + " , prefetchUrl = " + string);
        if (string == null || string.length() == 0) {
            cVar.a(new a(0));
        } else {
            sr.h.a.e(string, str2, cVar);
        }
    }

    public final boolean c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "627888073")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("627888073", new Object[]{this, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, "pageId");
        C0022b c0022b = this.a.get(str);
        return c0022b != null && c0022b.a() == 1;
    }

    public final void d(@NotNull String str, @NotNull String str2, @NotNull f.a aVar, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076469989")) {
            iSurgeon.surgeon$dispatch("1076469989", new Object[]{this, str, str2, aVar, str3});
            return;
        }
        kotlin.jvm.internal.i.f(str, "pageId");
        try {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ConcurrentHashMap<String, C0022b> concurrentHashMap = this.a;
            C0022b c0022b = concurrentHashMap.get(str);
            objectRef.element = c0022b;
            if (c0022b == null) {
                C0022b c0022b2 = new C0022b();
                c0022b2.a = str;
                c0022b2.b = 1;
                objectRef.element = c0022b2;
                concurrentHashMap.put(str, c0022b2);
            }
            com.aliexpress.adc.utils.d.e("CdnHtmlDownLoadHelper startPrefetch url = " + str2 + " , fccKey = " + str3);
            b(str2, str3, new c(str, objectRef, aVar));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
