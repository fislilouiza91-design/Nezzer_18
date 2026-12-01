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
@SourceDebugExtension({"SMAP\nSSRPerformancePrinter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SSRPerformancePrinter.kt\ncom/aliexpress/adc/monitor/printer/SSRPerformancePrinter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1855#2,2:59\n1855#2,2:61\n1855#2,2:63\n*S KotlinDebug\n*F\n+ 1 SSRPerformancePrinter.kt\ncom/aliexpress/adc/monitor/printer/SSRPerformancePrinter\n*L\n32#1:59,2\n46#1:61,2\n53#1:63,2\n*E\n"})
public final class e extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject b;

    @Nullable
    public final mr.a c;

    @NotNull
    public final ArrayList d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull JSONObject jSONObject, @Nullable mr.a aVar) {
        super(jSONObject);
        i.f(jSONObject, PerformanceApi.NAME);
        this.b = jSONObject;
        this.c = aVar;
        this.d = r.i(new List[]{r.g(new String[]{"stage0-容器加载", "navigationStartTimestamp", "pageNavigationStart"}), r.g(new String[]{"[stage0] c1", "startLoadHtml", "pageNavigationStart"}), r.g(new String[]{"[stage0] c2", "navigationStartTimestamp", "startLoadHtml"}), r.g(new String[]{"DIM: ssrDocTime", "ssrDocTime"}), r.g(new String[]{"$DIM: fspTime", "fsp", "pageNavigationStart"}), r.g(new String[]{"$DIM: 可视时间", "docResponseEnd", "pageNavigationStart"})});
    }

    @Override // yq.b
    @NotNull
    public final List<ItemInfo> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038398273")) {
            return (List) iSurgeon.surgeon$dispatch("-2038398273", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ItemInfo itemInfoA = a((List) it.next());
            if (itemInfoA != null) {
                arrayList.add(itemInfoA);
            }
        }
        JSONObject jSONObject = this.b;
        if (jSONObject.containsKey("c6")) {
            arrayList.add(new ItemInfo("DIM: docSize(KB)", String.valueOf(jSONObject.getDouble("c6").doubleValue() / ((double) 512))));
        }
        return arrayList;
    }

    @Override // yq.b
    public final void f(@NotNull List<ItemInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1999756655")) {
            iSurgeon.surgeon$dispatch("-1999756655", new Object[]{this, list});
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
