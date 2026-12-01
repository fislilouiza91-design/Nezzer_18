package nt;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Object a;

    @Nullable
    public final Object b;

    @Nullable
    public final List<IAncItemModel> c;

    public f(List list, ArrayList arrayList) {
        EmptyList emptyList = EmptyList.INSTANCE;
        i.f(list, "dataList");
        this.a = list;
        this.b = arrayList;
        this.c = emptyList;
    }

    @Nullable
    public final List a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "269401766")) {
            return (List) iSurgeon.surgeon$dispatch("269401766", new Object[]{this});
        }
        Object obj = this.b;
        if (obj == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DynamicTemplate dynamicTemplate : (Iterable) obj) {
            if (dynamicTemplate instanceof GalaxyTemplate) {
                GalaxyTemplate galaxyTemplate = (GalaxyTemplate) dynamicTemplate;
                if (i.a(galaxyTemplate.engineType, IGlobalHouyiService.Constant.TYPE_AHE)) {
                    jt.d.a.a(galaxyTemplate);
                }
            } else if (i.a(dynamicTemplate.containerType, IGlobalHouyiService.Constant.TYPE_AHE)) {
                lt.b.a.a(dynamicTemplate);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<com.taobao.android.ultron.common.model.IDMComponent>] */
    @NotNull
    public final List<IDMComponent> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-466864164") ? (List) iSurgeon.surgeon$dispatch("-466864164", new Object[]{this}) : this.a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<com.taobao.android.ultron.common.model.DynamicTemplate>] */
    @Nullable
    public final List<DynamicTemplate> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1410312108") ? (List) iSurgeon.surgeon$dispatch("1410312108", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "398590210")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("398590210", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof f) {
                f fVar = (f) obj;
                if (i.a(this.a, fVar.a) && i.a(this.b, fVar.b) && i.a(this.c, fVar.c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1780758713")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1780758713", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        Object obj = this.b;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        List<IAncItemModel> list = this.c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "583070827")) {
            return (String) iSurgeon.surgeon$dispatch("583070827", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SnapShotData(dataList=");
        sb.append(this.a);
        sb.append(", templateList=");
        sb.append(this.b);
        sb.append(", modelList=");
        return d20.c.a(sb, this.c, ')');
    }
}
