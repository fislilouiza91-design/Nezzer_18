package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class f1 {

    public static final class a extends f1 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final JSONObject f18571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Map<String, String> f18572b;

        public a(@Nullable JSONObject jSONObject, @NotNull Map<String, String> recommendParams) {
            kotlin.jvm.internal.i.f(recommendParams, "recommendParams");
            this.f18571a = jSONObject;
            this.f18572b = recommendParams;
        }

        @Nullable
        public final JSONObject a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "899191797") ? (JSONObject) iSurgeon.surgeon$dispatch("899191797", new Object[]{this}) : this.f18571a;
        }

        @NotNull
        public final Map<String, String> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1940944460") ? (Map) iSurgeon.surgeon$dispatch("-1940944460", new Object[]{this}) : this.f18572b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-230160852")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-230160852", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.f18571a, aVar.f18571a) && kotlin.jvm.internal.i.a(this.f18572b, aVar.f18572b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1793207837")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1793207837", new Object[]{this})).intValue();
            }
            JSONObject jSONObject = this.f18571a;
            return this.f18572b.hashCode() + ((jSONObject != null ? jSONObject.hashCode() : 0) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1728342911")) {
                return (String) iSurgeon.surgeon$dispatch("-1728342911", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("ChildFilterRefresh(appUrlParams=");
            sb2.append(this.f18571a);
            sb2.append(", recommendParams=");
            return android.taobao.windvane.extra.uc.m.b(sb2, this.f18572b, ')');
        }
    }

    public static final class b extends f1 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Map<String, String> f18573a;

        public b(@NotNull Map<String, String> recommendParams) {
            kotlin.jvm.internal.i.f(recommendParams, "recommendParams");
            this.f18573a = recommendParams;
        }

        @NotNull
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "287641506") ? (Map) iSurgeon.surgeon$dispatch("287641506", new Object[]{this}) : this.f18573a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1199482342")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1199482342", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && kotlin.jvm.internal.i.a(this.f18573a, ((b) obj).f18573a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "455655889") ? ((Integer) iSurgeon.surgeon$dispatch("455655889", new Object[]{this})).intValue() : this.f18573a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1712538029") ? (String) iSurgeon.surgeon$dispatch("-1712538029", new Object[]{this}) : android.taobao.windvane.extra.uc.m.b(new StringBuilder("FullPageRefresh(recommendParams="), this.f18573a, ')');
        }
    }
}
