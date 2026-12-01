package yu;

import androidx.recyclerview.widget.c;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aeaicart.viewmodel.parser.PageConfig;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final List<IAncItemModel> a;

    @Nullable
    public final List<IAncItemModel> b;

    @Nullable
    public final List<IAncItemModel> c;

    @Nullable
    public final List<AHETemplateItem> d;

    @Nullable
    public final PageConfig e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@Nullable List<? extends IAncItemModel> list, @Nullable List<? extends IAncItemModel> list2, @Nullable List<? extends IAncItemModel> list3, @Nullable List<? extends AHETemplateItem> list4, @Nullable PageConfig pageConfig, boolean z) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = pageConfig;
        this.f = z;
    }

    @Nullable
    public final List<AHETemplateItem> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-813116570") ? (List) iSurgeon.surgeon$dispatch("-813116570", new Object[]{this}) : this.d;
    }

    @Nullable
    public final List<IAncItemModel> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-190215605") ? (List) iSurgeon.surgeon$dispatch("-190215605", new Object[]{this}) : this.b;
    }

    @Nullable
    public final List<IAncItemModel> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1770720068") ? (List) iSurgeon.surgeon$dispatch("1770720068", new Object[]{this}) : this.c;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2085855427") ? ((Boolean) iSurgeon.surgeon$dispatch("2085855427", new Object[]{this})).booleanValue() : this.f;
    }

    @Nullable
    public final List<IAncItemModel> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1323624778") ? (List) iSurgeon.surgeon$dispatch("-1323624778", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "642811193")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("642811193", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && i.a(this.c, bVar.c) && i.a(this.d, bVar.d) && i.a(this.e, bVar.e) && this.f == bVar.f;
    }

    @Nullable
    public final PageConfig f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1341829769") ? (PageConfig) iSurgeon.surgeon$dispatch("-1341829769", new Object[]{this}) : this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "303565552")) {
            return ((Integer) iSurgeon.surgeon$dispatch("303565552", new Object[]{this})).intValue();
        }
        List<IAncItemModel> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<IAncItemModel> list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<IAncItemModel> list3 = this.c;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<AHETemplateItem> list4 = this.d;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        PageConfig pageConfig = this.e;
        int iHashCode5 = (iHashCode4 + (pageConfig != null ? pageConfig.hashCode() : 0)) * 31;
        boolean z = this.f;
        return iHashCode5 + (z ? 1 : z);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-436013292")) {
            return (String) iSurgeon.surgeon$dispatch("-436013292", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("ParsedCartData(headerList=");
        sb.append(this.a);
        sb.append(", bodyList=");
        sb.append(this.b);
        sb.append(", footerList=");
        sb.append(this.c);
        sb.append(", aheTemplates=");
        sb.append(this.d);
        sb.append(", pageBg=");
        sb.append(this.e);
        sb.append(", hasMore=");
        return c.c(sb, this.f, ')');
    }
}
