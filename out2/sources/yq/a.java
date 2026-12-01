package yq;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.adc.monitor.printer.model.ItemInfo;
import com.aliexpress.adc.utils.m;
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
@SourceDebugExtension({"SMAP\nCsrPerformancePrinter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CsrPerformancePrinter.kt\ncom/aliexpress/adc/monitor/printer/CsrPerformancePrinter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n1855#2,2:127\n1855#2,2:129\n1855#2,2:131\n*S KotlinDebug\n*F\n+ 1 CsrPerformancePrinter.kt\ncom/aliexpress/adc/monitor/printer/CsrPerformancePrinter\n*L\n95#1:127,2\n113#1:129,2\n120#1:131,2\n*E\n"})
public final class a extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject b;

    @Nullable
    public final mr.a c;

    @NotNull
    public final ArrayList d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull JSONObject jSONObject, @Nullable mr.a aVar) {
        super(jSONObject);
        i.f(jSONObject, PerformanceApi.NAME);
        this.b = jSONObject;
        this.c = aVar;
        this.d = r.i(new List[]{r.g(new String[]{"stage0-容器加载", "navigationStartTimestamp", "pageNavigationStart"}), r.g(new String[]{"[stage0] c1", "startLoadHtml", "pageNavigationStart"}), r.g(new String[]{"[stage0] c2", "navigationStartTimestamp", "startLoadHtml"}), r.g(new String[]{"stage1-主文档解析执行", "cfServiceStart", "navigationStartTimestamp"}), r.g(new String[]{"[stage1] f1_0", "cfServiceStart", "navigationStartTimestamp"}), r.g(new String[]{"[stage1] f1_1_service", "cfServiceEnd", "cfServiceStart"}), r.g(new String[]{"[stage1] f1_2_module", "cfModuleEnd", "cfModuleStart"}), r.g(new String[]{"[stage1] f1_3_execute", "cfRequireEnd", "cfRequireStart"}), r.g(new String[]{"[stage1] f1_3_pre_require", "fsPreRequireEnd", "fsPreRequireStart"}), r.g(new String[]{"[stage1] f1_4_start", "fsDataRequestStart", "cfRequireEnd"}), r.g(new String[]{"stage2 - 数据加载", "fsDataRequestEnd", "fsDataRequestStart"}), r.g(new String[]{"[stage2] f2_0_bridgeStart", "fcStarRequest", "fsDataRequestStart"}), r.g(new String[]{"[stage2] f2_1_mtop", "fcEndRequest", "fcStarRequest"}), r.g(new String[]{"[stage2] f2_2_bridgeEnd", "fsDataRequestEnd", "fcEndRequest"}), r.g(new String[]{"stage3 - 二段加载执行", "fsModuleRequireEnd", "fsDataRequestEnd"}), r.g(new String[]{"[stage3] f3_0", "fsModuleLoadStart", "fsDataRequestEnd"}), r.g(new String[]{"[stage3] f3_1_load", "fsModuleLoadEnd", "fsModuleLoadStart"}), r.g(new String[]{"[stage3] f3_2_execute", "fsModuleRequireEnd", "fsModuleLoadStart"}), r.g(new String[]{"stage4 - 渲染上屏", "fspTimestamp", "fsModuleRequireEnd"}), r.g(new String[]{"[stage4] f4_0", "fsRenderStart", "fsModuleRequireEnd"}), r.g(new String[]{"[stage4] f4_1_render", "fsRenderEnd", "fsRenderStart"}), r.g(new String[]{"[stage4] f4_2_diff", "fspTimestamp", "fsRenderEnd"}), r.g(new String[]{"DIM: loadList", "fsModuleLoadList"}), r.g(new String[]{"DIM: uprPrefetch", "hitUPRPreload"}), r.g(new String[]{"DIM: webViewGetType", "webViewGetType"}), r.g(new String[]{"DIM: dataPrefetchSuccessCount", "dataPrefetchSuccessCount"}), r.g(new String[]{"DIM: dataPrefetchFailCount", "dataPrefetchFailCount"}), r.g(new String[]{"DIM: data", "prefetchDataEnd", "prefetchDataStart"}), r.g(new String[]{"DIM: 足屏率", "fsHeightRatio"}), r.g(new String[]{"DIM: dataSize", "requestDataSize"}), r.g(new String[]{"DIM: renderType", "fsRenderType"}), r.g(new String[]{"DIM: ssrDoc", "ssrDocTime"}), r.g(new String[]{"tti", "fsRenderEnd", "pageNavigationStart"}), r.g(new String[]{"tti_fsp", "fspTimestamp", "pageNavigationStart"}), r.g(new String[]{"tti_骨架屏", "fsSkeletonRemove", "pageNavigationStart"})});
    }

    @Override // yq.b
    @NotNull
    public final List<ItemInfo> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-548639057")) {
            return (List) iSurgeon.surgeon$dispatch("-548639057", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ItemInfo itemInfoA = a((List) it.next());
            if (itemInfoA != null) {
                arrayList.add(itemInfoA);
            }
        }
        m mVar = m.a;
        arrayList.add(new ItemInfo("DIM: deviceLevel", String.valueOf(mVar.a())));
        arrayList.add(new ItemInfo("DIM: deviceScore", String.valueOf(mVar.b())));
        return arrayList;
    }

    @Override // yq.b
    public final void f(@NotNull List<ItemInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-565259647")) {
            iSurgeon.surgeon$dispatch("-565259647", new Object[]{this, list});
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
