package com.aliexpress.android.aesearch.recommend.common.testhost;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public final String a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "112986412")) {
                return (b) iSurgeon.surgeon$dispatch("112986412", new Object[]{this, str});
            }
            String str2 = null;
            String string = str != null ? w.X(str).toString() : null;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            if (string.length() > 0 && string.length() <= 64) {
                str2 = string;
            }
            if (str2 == null) {
                str2 = "appMyAeRecommend";
            }
            return new b(str2);
        }
    }

    public b() {
        this.a = "appMyAeRecommend";
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1604720900") ? (String) iSurgeon.surgeon$dispatch("1604720900", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1269929716")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1269929716", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && i.a(this.a, ((b) obj).a);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "370274987") ? ((Integer) iSurgeon.surgeon$dispatch("370274987", new Object[]{this})).intValue() : this.a.hashCode();
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1824791737") ? (String) iSurgeon.surgeon$dispatch("1824791737", new Object[]{this}) : z0.b(new StringBuilder("CommonRecommendTestHostArgs(bizType="), this.a, ')');
    }

    public b(@NotNull String str) {
        this.a = str;
    }
}
