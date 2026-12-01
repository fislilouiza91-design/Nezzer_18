package xv;

import aa0.z0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aehome.modules.base.b;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<IAncItemModel> a;

    @NotNull
    public final List<AHETemplateItem> b;

    @NotNull
    public final List<IAncItemModel> c;

    @NotNull
    public final String d;

    public a(@NotNull String str, @NotNull List list, @NotNull List list2, @NotNull List list3) {
        i.f(list, "floors");
        i.f(list2, "aheTemplates");
        i.f(list3, "topSticky");
        i.f(str, "traceId");
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = str;
    }

    @NotNull
    public final List<AHETemplateItem> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1571312293") ? (List) iSurgeon.surgeon$dispatch("-1571312293", new Object[]{this}) : this.b;
    }

    @NotNull
    public final List<IAncItemModel> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2112502009") ? (List) iSurgeon.surgeon$dispatch("-2112502009", new Object[]{this}) : this.a;
    }

    @NotNull
    public final List<IAncItemModel> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1699201250") ? (List) iSurgeon.surgeon$dispatch("1699201250", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "321769885") ? (String) iSurgeon.surgeon$dispatch("321769885", new Object[]{this}) : this.d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "200489710")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("200489710", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c) && i.a(this.d, aVar.d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1090598235") ? ((Integer) iSurgeon.surgeon$dispatch("-1090598235", new Object[]{this})).intValue() : this.d.hashCode() + android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1263077377")) {
            return (String) iSurgeon.surgeon$dispatch("-1263077377", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("FloorListData(floors=");
        sb.append(this.a);
        sb.append(", aheTemplates=");
        sb.append(this.b);
        sb.append(", topSticky=");
        sb.append(this.c);
        sb.append(", traceId=");
        return z0.b(sb, this.d, ')');
    }
}
