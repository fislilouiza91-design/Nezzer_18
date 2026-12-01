package com.aliexpress.android.aehome.page.repo;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a i = new a();

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final Map<String, String> d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;
    public final boolean g;
    public final boolean h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static f a(String str, String str2) {
            Map mapE = i0.e();
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-793068468") ? (f) iSurgeon.surgeon$dispatch("-793068468", new Object[]{f.i, mapE, str, str2}) : new f(str, SecExceptionCode.SEC_ERROR_INIT_DYNAMIC_UPDATE_ERROR, mapE, true, str2);
        }

        public static f c(String str, String str2) {
            Map mapE = i0.e();
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "264537515") ? (f) iSurgeon.surgeon$dispatch("264537515", new Object[]{f.i, mapE, str, str2}) : new f(str, SecExceptionCode.SEC_ERROR_INIT_DYNAMIC_UPDATE_ERROR, mapE, false, str2);
        }

        public static f d(String str, String str2) {
            Map mapE = i0.e();
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1761076524") ? (f) iSurgeon.surgeon$dispatch("-1761076524", new Object[]{f.i, mapE, str, str2}) : new f(str, 7, mapE, true, str2);
        }

        @NotNull
        public final f b(@Nullable String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1138498338") ? (f) iSurgeon.surgeon$dispatch("1138498338", new Object[]{this, str, str2}) : new f(str, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_MERGED_INIT_CONFIG_MODIFY_ERROR, null, false, str2);
        }
    }

    public f() {
        this(null, CommonSearchBar.STROKE_ALPHA_OPAQUE, null, false, null);
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1592338971") ? ((Boolean) iSurgeon.surgeon$dispatch("1592338971", new Object[]{this})).booleanValue() : this.g;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2021386383") ? (String) iSurgeon.surgeon$dispatch("2021386383", new Object[]{this}) : this.f;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1834248216") ? (Map) iSurgeon.surgeon$dispatch("1834248216", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1512395679") ? (String) iSurgeon.surgeon$dispatch("-1512395679", new Object[]{this}) : this.b;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "255925495") ? ((Boolean) iSurgeon.surgeon$dispatch("255925495", new Object[]{this})).booleanValue() : this.h;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-468597969")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-468597969", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.i.a(this.a, fVar.a) && kotlin.jvm.internal.i.a(this.b, fVar.b) && kotlin.jvm.internal.i.a(this.c, fVar.c) && kotlin.jvm.internal.i.a(this.d, fVar.d) && kotlin.jvm.internal.i.a(this.e, fVar.e) && kotlin.jvm.internal.i.a(this.f, fVar.f) && this.g == fVar.g && this.h == fVar.h;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1408942653") ? (String) iSurgeon.surgeon$dispatch("-1408942653", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1112568203") ? (String) iSurgeon.surgeon$dispatch("-1112568203", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1990983510") ? (String) iSurgeon.surgeon$dispatch("1990983510", new Object[]{this}) : this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140140774")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2140140774", new Object[]{this})).intValue();
        }
        int iB = com.alibaba.aliexpresshd.home.ui.j.b(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.g;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i2 = (iHashCode2 + r0) * 31;
        boolean z2 = this.h;
        return i2 + (z2 ? 1 : z2);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-529958946")) {
            return (String) iSurgeon.surgeon$dispatch("-529958946", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("HomeRequest(streamId=");
        sb.append(this.a);
        sb.append(", moduleId=");
        sb.append(this.b);
        sb.append(", sceneId=");
        sb.append(this.c);
        sb.append(", extras=");
        sb.append(this.d);
        sb.append(", tppParams=");
        sb.append(this.e);
        sb.append(", categoryNavTppParams=");
        sb.append(this.f);
        sb.append(", allowSnapshot=");
        sb.append(this.g);
        sb.append(", retainCompletedForReuse=");
        return androidx.recyclerview.widget.c.c(sb, this.h, ')');
    }

    public f(String str, int i2, Map map, boolean z, String str2) {
        String strB = ne.a.b(com.aidc.immortal.a.a);
        kotlin.jvm.internal.i.e(strB, "getUuid(ApplicationContext.getContext())");
        map = (i2 & 8) != 0 ? i0.e() : map;
        str = (i2 & 16) != 0 ? null : str;
        str2 = (i2 & 32) != 0 ? null : str2;
        z = (i2 & 64) != 0 ? false : z;
        boolean z2 = (i2 & 128) == 0;
        this.a = strB;
        this.b = "homepage";
        this.c = "Home";
        this.d = map;
        this.e = str;
        this.f = str2;
        this.g = z;
        this.h = z2;
    }
}
