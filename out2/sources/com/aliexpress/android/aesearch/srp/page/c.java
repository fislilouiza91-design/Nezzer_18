package com.aliexpress.android.aesearch.srp.page;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.i0;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Set<String> a;

        @NotNull
        public final Map<String, String> b;

        @Nullable
        public final String c;

        @Nullable
        public final String d;

        public a() {
            this(0);
        }

        public static a a(a aVar, Set set, Map map, String str, String str2, int i) {
            if ((i & 1) != 0) {
                set = aVar.a;
            }
            if ((i & 2) != 0) {
                map = aVar.b;
            }
            if ((i & 4) != 0) {
                str = aVar.c;
            }
            if ((i & 8) != 0) {
                str2 = aVar.d;
            }
            aVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2083069412")) {
                return (a) iSurgeon.surgeon$dispatch("-2083069412", new Object[]{aVar, set, map, str, str2});
            }
            kotlin.jvm.internal.i.f(set, "previouslyInjectedKeys");
            kotlin.jvm.internal.i.f(map, "lastPassParams");
            return new a(set, map, str, str2);
        }

        @NotNull
        public final Map<String, String> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1838199047") ? (Map) iSurgeon.surgeon$dispatch("1838199047", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-507820143") ? (String) iSurgeon.surgeon$dispatch("-507820143", new Object[]{this}) : this.d;
        }

        @Nullable
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1290197678") ? (String) iSurgeon.surgeon$dispatch("-1290197678", new Object[]{this}) : this.c;
        }

        @NotNull
        public final Set<String> e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1029000550") ? (Set) iSurgeon.surgeon$dispatch("1029000550", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1885686058")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1885686058", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b) && kotlin.jvm.internal.i.a(this.c, aVar.c) && kotlin.jvm.internal.i.a(this.d, aVar.d);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1017845389")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1017845389", new Object[]{this})).intValue();
            }
            int iB = com.alibaba.aliexpresshd.home.ui.j.b(this.a.hashCode() * 31, 31, this.b);
            String str = this.c;
            int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.d;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1510016745")) {
                return (String) iSurgeon.surgeon$dispatch("-1510016745", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("State(previouslyInjectedKeys=");
            sb.append(this.a);
            sb.append(", lastPassParams=");
            sb.append(this.b);
            sb.append(", lastStreamId=");
            sb.append(this.c);
            sb.append(", lastResearched=");
            return z0.b(sb, this.d, ')');
        }

        public a(@NotNull Set<String> set, @NotNull Map<String, String> map, @Nullable String str, @Nullable String str2) {
            kotlin.jvm.internal.i.f(set, "previouslyInjectedKeys");
            this.a = set;
            this.b = map;
            this.c = str;
            this.d = str2;
        }

        public a(int i) {
            this(EmptySet.INSTANCE, i0.e(), null, null);
        }
    }

    @NotNull
    public final a a(@NotNull a aVar, @NotNull z10.i iVar, boolean z) {
        Set setM0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666310479")) {
            return (a) iSurgeon.surgeon$dispatch("-666310479", new Object[]{this, aVar, iVar, Boolean.valueOf(z)});
        }
        kotlin.jvm.internal.i.f(aVar, "state");
        if (!aVar.e().isEmpty()) {
            String[] strArr = (String[]) aVar.e().toArray(new String[0]);
            iVar.g((String[]) Arrays.copyOf(strArr, strArr.length));
        }
        if (!z || aVar.b().isEmpty()) {
            setM0 = EmptySet.INSTANCE;
        } else {
            for (Map.Entry<String, String> entry : aVar.b().entrySet()) {
                iVar.h(entry.getKey(), entry.getValue());
            }
            setM0 = y.m0(aVar.b().keySet());
        }
        Set set = setM0;
        String strD = aVar.d();
        if (strD != null) {
            iVar.h("streamId", strD);
        }
        String strC = aVar.c();
        if (strC != null) {
            iVar.h("researched", strC);
        }
        return a.a(aVar, set, null, null, null, 14);
    }

    @NotNull
    public final a b(@NotNull a aVar, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-913843390")) {
            return (a) iSurgeon.surgeon$dispatch("-913843390", new Object[]{this, aVar, jSONObject});
        }
        kotlin.jvm.internal.i.f(aVar, "state");
        if (jSONObject == null) {
            return aVar;
        }
        Map<String, String> mapB = aVar.b();
        JSONObject jSONObject2 = jSONObject.getJSONObject("passParams");
        if (jSONObject2 != null) {
            mapB = new LinkedHashMap<>();
            for (Map.Entry entry : jSONObject2.entrySet()) {
                mapB.put(((String) entry.getKey()).toString(), entry.getValue().toString());
            }
        }
        Map<String, String> map = mapB;
        String string = jSONObject.getString("streamId");
        if (string == null) {
            string = aVar.d();
        }
        String str = string;
        String string2 = jSONObject.getString("researched");
        if (string2 == null) {
            string2 = aVar.c();
        }
        return a.a(aVar, null, map, str, string2, 1);
    }
}
