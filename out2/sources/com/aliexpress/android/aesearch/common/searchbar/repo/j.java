package com.aliexpress.android.aesearch.common.searchbar.repo;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class j {

    public static final class a extends j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final g a;

        public a(@NotNull g gVar) {
            kotlin.jvm.internal.i.f(gVar, "errorInfo");
            this.a = gVar;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1177264475")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1177264475", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1383349340") ? ((Integer) iSurgeon.surgeon$dispatch("1383349340", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1023784152")) {
                return (String) iSurgeon.surgeon$dispatch("-1023784152", new Object[]{this});
            }
            return "Failure(errorInfo=" + this.a + ')';
        }
    }

    public static final class b extends j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final JSONObject a;

        @NotNull
        public final String b;

        public b(@NotNull JSONObject jSONObject, @NotNull String str) {
            kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
            this.a = jSONObject;
            this.b = str;
        }

        @NotNull
        public final JSONObject a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1747205791") ? (JSONObject) iSurgeon.surgeon$dispatch("1747205791", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1778069196")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1778069196", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1349925507") ? ((Integer) iSurgeon.surgeon$dispatch("1349925507", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "397246433")) {
                return (String) iSurgeon.surgeon$dispatch("397246433", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Success(data=");
            sb.append(this.a);
            sb.append(", traceId=");
            return z0.b(sb, this.b, ')');
        }
    }
}
