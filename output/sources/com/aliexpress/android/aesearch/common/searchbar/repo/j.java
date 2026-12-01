package com.aliexpress.android.aesearch.common.searchbar.repo;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class j {

    public static final class a extends j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final g f18814a;

        public a(@NotNull g errorInfo) {
            kotlin.jvm.internal.i.f(errorInfo, "errorInfo");
            this.f18814a = errorInfo;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1177264475")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1177264475", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.f18814a, ((a) obj).f18814a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1383349340") ? ((Integer) iSurgeon.surgeon$dispatch("1383349340", new Object[]{this})).intValue() : this.f18814a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1023784152")) {
                return (String) iSurgeon.surgeon$dispatch("-1023784152", new Object[]{this});
            }
            return "Failure(errorInfo=" + this.f18814a + ')';
        }
    }

    public static final class b extends j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final JSONObject f18815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f18816b;

        public b(@NotNull JSONObject data, @NotNull String str) {
            kotlin.jvm.internal.i.f(data, "data");
            this.f18815a = data;
            this.f18816b = str;
        }

        @NotNull
        public final JSONObject a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1747205791") ? (JSONObject) iSurgeon.surgeon$dispatch("1747205791", new Object[]{this}) : this.f18815a;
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
            return kotlin.jvm.internal.i.a(this.f18815a, bVar.f18815a) && kotlin.jvm.internal.i.a(this.f18816b, bVar.f18816b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1349925507") ? ((Integer) iSurgeon.surgeon$dispatch("1349925507", new Object[]{this})).intValue() : this.f18816b.hashCode() + (this.f18815a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "397246433")) {
                return (String) iSurgeon.surgeon$dispatch("397246433", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("Success(data=");
            sb2.append(this.f18815a);
            sb2.append(", traceId=");
            return z0.b(sb2, this.f18816b, ')');
        }
    }
}
