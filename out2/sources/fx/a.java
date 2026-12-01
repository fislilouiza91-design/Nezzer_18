package fx;

import aa0.z0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: fx.a$a, reason: collision with other inner class name */
    public static final class C0118a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AHETemplateItem a;

        @Nullable
        public final String b;

        public C0118a(@NotNull AHETemplateItem aHETemplateItem, @Nullable String str) {
            this.a = aHETemplateItem;
            this.b = str;
        }

        @NotNull
        public final AHETemplateItem a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "762517851") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("762517851", new Object[]{this}) : this.a;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1197734034") ? (String) iSurgeon.surgeon$dispatch("-1197734034", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1465010911")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1465010911", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0118a)) {
                return false;
            }
            C0118a c0118a = (C0118a) obj;
            return i.a(this.a, c0118a.a) && i.a(this.b, c0118a.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "548789398")) {
                return ((Integer) iSurgeon.surgeon$dispatch("548789398", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-717625810")) {
                return (String) iSurgeon.surgeon$dispatch("-717625810", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Template(item=");
            sb.append(this.a);
            sb.append(", publishPlatform=");
            return z0.b(sb, this.b, ')');
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Object a;

        @NotNull
        public final Object b;

        public b(@NotNull Map<String, ? extends AHETemplateItem> map, @NotNull List<C0118a> list) {
            i.f(list, "all");
            this.a = map;
            this.b = list;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<fx.a$a>] */
        @NotNull
        public final List<C0118a> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-654875333") ? (List) iSurgeon.surgeon$dispatch("-654875333", new Object[]{this}) : this.b;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, com.ahe.android.hybridengine.template.download.AHETemplateItem>] */
        @NotNull
        public final Map<String, AHETemplateItem> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1066644070") ? (Map) iSurgeon.surgeon$dispatch("1066644070", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1818751080")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1818751080", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    if (this.a.equals(bVar.a) && i.a(this.b, bVar.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-509201585") ? ((Integer) iSurgeon.surgeon$dispatch("-509201585", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "564967573")) {
                return (String) iSurgeon.surgeon$dispatch("564967573", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Templates(map=");
            sb.append(this.a);
            sb.append(", all=");
            return anet.channel.session.h.c(sb, this.b, ')');
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    @NotNull
    public final b a(@Nullable JSONArray jSONArray) {
        String string;
        Object obj;
        long jLongValue;
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214572742")) {
            return (b) iSurgeon.surgeon$dispatch("-214572742", new Object[]{this, jSONArray});
        }
        if (jSONArray == null || jSONArray.isEmpty()) {
            return new b(i0.e(), EmptyList.INSTANCE);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        int size = jSONArray.size();
        for (int i = 0; i < size; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (jSONObject != null) {
                String string2 = jSONObject.getString("name");
                if (string2 == null) {
                    string2 = jSONObject.getString("templateName");
                } else {
                    if (string2.length() <= 0) {
                        string2 = null;
                    }
                    if (string2 == null) {
                        string2 = jSONObject.getString("templateName");
                    }
                }
                String str = string2;
                String string3 = jSONObject.getString("templateUrl");
                if (string3 == null) {
                    string = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
                } else {
                    string = string3.length() > 0 ? string3 : null;
                    if (string == null) {
                        string = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
                    }
                }
                if (str != null && str.length() != 0 && string != null && string.length() != 0) {
                    AHETemplateItem aHETemplateItem = new AHETemplateItem();
                    aHETemplateItem.name = str;
                    aHETemplateItem.templateUrl = string;
                    a aVar = a;
                    aVar.getClass();
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "673652008")) {
                        jLongValue = ((Long) iSurgeon2.surgeon$dispatch("673652008", new Object[]{aVar, jSONObject})).longValue();
                    } else {
                        try {
                            long longValue = jSONObject.getLongValue("version");
                            if (longValue == 0) {
                                String string4 = jSONObject.getString("version");
                                longValue = (string4 == null || (lI = s.i(string4)) == null) ? 0L : lI.longValue();
                            }
                            obj = Result.constructor-impl(Long.valueOf(longValue));
                        } catch (Throwable th) {
                            obj = Result.constructor-impl(kotlin.g.a(th));
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = 0L;
                        }
                        jLongValue = ((Number) obj).longValue();
                    }
                    aHETemplateItem.version = jLongValue;
                    linkedHashMap.put(str, aHETemplateItem);
                    arrayList.add(new C0118a(aHETemplateItem, jSONObject.getString("publishPlatform")));
                }
            }
        }
        return new b(linkedHashMap, arrayList);
    }
}
