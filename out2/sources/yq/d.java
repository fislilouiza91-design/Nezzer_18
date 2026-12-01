package yq;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.adc.monitor.printer.model.ItemInfo;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nPreRenderPerformancePrinter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreRenderPerformancePrinter.kt\ncom/aliexpress/adc/monitor/printer/PreRenderPerformancePrinter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1855#2,2:50\n1855#2,2:52\n1855#2,2:54\n*S KotlinDebug\n*F\n+ 1 PreRenderPerformancePrinter.kt\ncom/aliexpress/adc/monitor/printer/PreRenderPerformancePrinter\n*L\n27#1:50,2\n37#1:52,2\n44#1:54,2\n*E\n"})
public final class d extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject b;

    @Nullable
    public final mr.a c;

    @NotNull
    public final ArrayList d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull JSONObject jSONObject, @Nullable mr.a aVar) {
        super(jSONObject);
        i.f(jSONObject, PerformanceApi.NAME);
        this.b = jSONObject;
        this.c = aVar;
        this.d = r.i(new List[]{r.g(new String[]{"stage0-容器加载", "navigationStartTimestamp", "pageNavigationStart"}), r.g(new String[]{"[stage0] c1", "startLoadHtml", "pageNavigationStart"}), r.g(new String[]{"[stage0] c2", "navigationStartTimestamp", "startLoadHtml"}), r.g(new String[]{"TTI", "fsp", "pageNavigationStart"})});
    }

    @Override // yq.b
    @NotNull
    public final List<ItemInfo> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-897453370")) {
            return (List) iSurgeon.surgeon$dispatch("-897453370", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ItemInfo itemInfoA = a((List) it.next());
            if (itemInfoA != null) {
                arrayList.add(itemInfoA);
            }
        }
        return arrayList;
    }

    @Override // yq.b
    public final void f(@NotNull List<ItemInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-768365352")) {
            iSurgeon.surgeon$dispatch("-768365352", new Object[]{this, list});
            return;
        }
        i.f(list, PhotoPickerActivity.PHOTO_PICKER_LIST);
        for (ItemInfo itemInfo : list) {
            com.aliexpress.adc.utils.d.B(itemInfo.getKey() + " : " + itemInfo.getData());
        }
        String jSONString = this.b.toJSONString();
        i.e(jSONString, "performance.toJSONString()");
        com.aliexpress.adc.utils.d.B(jSONString);
    }
}
