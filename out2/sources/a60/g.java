package a60;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final List<String> c;

    @Nullable
    public final String d;

    public g(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull List list) {
        i.f(str, "propertyValueId");
        i.f(str2, "propertyValueName");
        i.f(list, "imgPathList");
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1970508294") ? (String) iSurgeon.surgeon$dispatch("1970508294", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-351223946") ? (String) iSurgeon.surgeon$dispatch("-351223946", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069249572")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1069249572", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return i.a(this.a, gVar.a) && i.a(this.b, gVar.b) && i.a(this.c, gVar.c) && i.a(this.d, gVar.d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725895277")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-725895277", new Object[]{this})).intValue();
        }
        int iB = android.taobao.windvane.embed.a.b(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return iB + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970289455")) {
            return (String) iSurgeon.surgeon$dispatch("-1970289455", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SelectedImgPropInfo(propertyValueId=");
        sb.append(this.a);
        sb.append(", propertyValueName=");
        sb.append(this.b);
        sb.append(", imgPathList=");
        sb.append(this.c);
        sb.append(", imgPath=");
        return z0.b(sb, this.d, ')');
    }
}
