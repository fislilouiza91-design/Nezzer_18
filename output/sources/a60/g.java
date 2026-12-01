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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<String> f235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f236d;

    public g(@NotNull String propertyValueId, @NotNull String propertyValueName, @Nullable String str, @NotNull List imgPathList) {
        i.f(propertyValueId, "propertyValueId");
        i.f(propertyValueName, "propertyValueName");
        i.f(imgPathList, "imgPathList");
        this.f233a = propertyValueId;
        this.f234b = propertyValueName;
        this.f235c = imgPathList;
        this.f236d = str;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1970508294") ? (String) iSurgeon.surgeon$dispatch("1970508294", new Object[]{this}) : this.f233a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-351223946") ? (String) iSurgeon.surgeon$dispatch("-351223946", new Object[]{this}) : this.f234b;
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
        return i.a(this.f233a, gVar.f233a) && i.a(this.f234b, gVar.f234b) && i.a(this.f235c, gVar.f235c) && i.a(this.f236d, gVar.f236d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725895277")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-725895277", new Object[]{this})).intValue();
        }
        int iB = android.taobao.windvane.embed.a.b(d1.a(this.f233a.hashCode() * 31, 31, this.f234b), 31, this.f235c);
        String str = this.f236d;
        return iB + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970289455")) {
            return (String) iSurgeon.surgeon$dispatch("-1970289455", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SelectedImgPropInfo(propertyValueId=");
        sb2.append(this.f233a);
        sb2.append(", propertyValueName=");
        sb2.append(this.f234b);
        sb2.append(", imgPathList=");
        sb2.append(this.f235c);
        sb2.append(", imgPath=");
        return z0.b(sb2, this.f236d, ')');
    }
}
