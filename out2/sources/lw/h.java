package lw;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.types.TopBarItemType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TopBarItemType a;

    @Nullable
    public final String b;

    @Nullable
    public final String c;

    @Nullable
    public final String d;

    public h(@NotNull TopBarItemType topBarItemType, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        kotlin.jvm.internal.i.f(topBarItemType, "type");
        this.a = topBarItemType;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2042014769") ? (String) iSurgeon.surgeon$dispatch("2042014769", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1343779830") ? (String) iSurgeon.surgeon$dispatch("-1343779830", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "957021219") ? (String) iSurgeon.surgeon$dispatch("957021219", new Object[]{this}) : this.d;
    }

    @NotNull
    public final TopBarItemType d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "20761484") ? (TopBarItemType) iSurgeon.surgeon$dispatch("20761484", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726869357")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-726869357", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.a == hVar.a && kotlin.jvm.internal.i.a(this.b, hVar.b) && kotlin.jvm.internal.i.a(this.c, hVar.c) && kotlin.jvm.internal.i.a(this.d, hVar.d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1617843274")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1617843274", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "53562618")) {
            return (String) iSurgeon.surgeon$dispatch("53562618", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("TopBarItem(type=");
        sb.append(this.a);
        sb.append(", imgUrl=");
        sb.append(this.b);
        sb.append(", actionUrl=");
        sb.append(this.c);
        sb.append(", itemBgColor=");
        return z0.b(sb, this.d, ')');
    }
}
