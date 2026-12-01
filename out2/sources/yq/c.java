package yq;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.adc.monitor.printer.model.ItemInfo;
import com.aliexpress.adc.utils.m;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nPerformancePrinterV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PerformancePrinterV2.kt\ncom/aliexpress/adc/monitor/printer/PerformancePrinterV2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,425:1\n1855#2,2:426\n1855#2,2:428\n*S KotlinDebug\n*F\n+ 1 PerformancePrinterV2.kt\ncom/aliexpress/adc/monitor/printer/PerformancePrinterV2\n*L\n413#1:426,2\n420#1:428,2\n*E\n"})
public final class c extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject b;

    @Nullable
    public final mr.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull JSONObject jSONObject, @Nullable mr.a aVar) {
        super(jSONObject);
        i.f(jSONObject, PerformanceApi.NAME);
        this.b = jSONObject;
        this.c = aVar;
    }

    @Override // yq.b
    @NotNull
    public final List<ItemInfo> c() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2117177965")) {
            return (List) iSurgeon.surgeon$dispatch("-2117177965", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ItemInfo("stage0-容器加载", Long.valueOf(b("navigationStartTimestamp", "pageNavigationStart"))));
        arrayList.add(new ItemInfo("[stage0] c1", Long.valueOf(b("startLoadHtml", "pageNavigationStart"))));
        arrayList.add(new ItemInfo("[stage0] c2", Long.valueOf(b("navigationStartTimestamp", "startLoadHtml"))));
        arrayList.add(new ItemInfo("stage1-主文档解析执行", Long.valueOf(b("cfServiceStart", "navigationStartTimestamp"))));
        arrayList.add(new ItemInfo("[stage1] f1_0", Long.valueOf(b("cfServiceStart", "navigationStartTimestamp"))));
        arrayList.add(new ItemInfo("[stage1] f1_1_service", Long.valueOf(b("cfServiceEnd", "cfServiceStart"))));
        arrayList.add(new ItemInfo("[stage1] f1_2_module", Long.valueOf(b("cfModuleEnd", "cfModuleStart"))));
        arrayList.add(new ItemInfo("[stage1] f1_3_execute", Long.valueOf(b("cfRequireEnd", "cfRequireStart"))));
        arrayList.add(new ItemInfo("[stage1] f1_3_pre_require", Long.valueOf(b("fsPreRequireEnd", "fsPreRequireStart"))));
        arrayList.add(new ItemInfo("[stage1] f1_4_start", Long.valueOf(b("fsDataRequestStart", "cfRequireEnd"))));
        arrayList.add(new ItemInfo("stage2 - 数据加载", Long.valueOf(b("fsDataRequestEnd", "fsDataRequestStart"))));
        arrayList.add(new ItemInfo("[stage2] f2_0_bridgeStart", Long.valueOf(b("fcStarRequest", "fsDataRequestStart"))));
        arrayList.add(new ItemInfo("[stage2] f2_1_mtop", Long.valueOf(b("fcEndRequest", "fcStarRequest"))));
        arrayList.add(new ItemInfo("[stage2] f2_2_bridgeEnd", Long.valueOf(b("fsDataRequestEnd", "fcEndRequest"))));
        arrayList.add(new ItemInfo("stage3 - 二段加载执行", Long.valueOf(b("fsModuleRequireEnd", "fsDataRequestEnd"))));
        arrayList.add(new ItemInfo("[stage3] f3_0", Long.valueOf(b("fsModuleLoadStart", "fsDataRequestEnd"))));
        arrayList.add(new ItemInfo("[stage3] f3_1_load", Long.valueOf(b("fsModuleLoadEnd", "fsModuleLoadStart"))));
        arrayList.add(new ItemInfo("[stage3] f3_2_execute", Long.valueOf(b("fsModuleRequireEnd", "fsModuleLoadStart"))));
        arrayList.add(new ItemInfo("stage4 - 渲染上屏", Long.valueOf(b("fspTimestamp", "fsModuleRequireEnd"))));
        arrayList.add(new ItemInfo("[stage4] f4_0", Long.valueOf(b("fsRenderStart", "fsModuleRequireEnd"))));
        arrayList.add(new ItemInfo("[stage4] f4_1_render", Long.valueOf(b("fsRenderEnd", "fsRenderStart"))));
        arrayList.add(new ItemInfo("[stage4] f4_2_diff", Long.valueOf(b("fspTimestamp", "fsRenderEnd"))));
        JSONObject jSONObject = this.b;
        arrayList.add(new ItemInfo("DIM: loadList", String.valueOf(jSONObject.get("fsModuleLoadList"))));
        arrayList.add(new ItemInfo("DIM: uprPrefetch", String.valueOf(jSONObject.get("hitUPRPreload"))));
        arrayList.add(new ItemInfo("DIM: webViewGetType", String.valueOf(jSONObject.get("webViewGetType"))));
        arrayList.add(new ItemInfo("DIM: dataPrefetch", "success: " + jSONObject.get("dataPrefetchSuccessCount") + ", failed:" + jSONObject.get("dataPrefetchFailCount") + ' '));
        arrayList.add(new ItemInfo("DIM: 足屏率", String.valueOf(jSONObject.get("fsHeightRatio"))));
        arrayList.add(new ItemInfo("DIM: createViewTime", String.valueOf(jSONObject.get("createViewTime"))));
        arrayList.add(new ItemInfo("DIM: dataSize", String.valueOf(jSONObject.get("requestDataSize"))));
        m mVar = m.a;
        arrayList.add(new ItemInfo("DIM: deviceLevel", String.valueOf(mVar.a())));
        arrayList.add(new ItemInfo("DIM: deviceScore", String.valueOf(mVar.b())));
        arrayList.add(new ItemInfo("DIM: data", Long.valueOf(b("prefetchDataEnd", "prefetchDataStart"))));
        arrayList.add(new ItemInfo("DIM: 可视时间", Long.valueOf(b("fsRenderEnd", "pageNavigationStart"))));
        arrayList.add(new ItemInfo("DIM: 可视时间(骨架屏)", Long.valueOf(b("fsSkeletonRemove", "pageNavigationStart"))));
        arrayList.add(new ItemInfo("DIM: TTI", Long.valueOf(b("fspTimestamp", "pageNavigationStart"))));
        arrayList.add(new ItemInfo("DIM: renderType", String.valueOf(jSONObject.get("fsRenderType"))));
        arrayList.add(new ItemInfo("DIM: ssrDoc", String.valueOf(jSONObject.get("ssrDocTime"))));
        arrayList.add(new ItemInfo("DIM: domElement", String.valueOf(jSONObject.get("c9"))));
        arrayList.add(new ItemInfo("整体耗时", Long.valueOf(b(PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END, "pageNavigationStart"))));
        arrayList.add(new ItemInfo("serverRT", Long.valueOf(b("serverexecuteend", "serverexecutestart"))));
        arrayList.add(new ItemInfo("ServerRT:Chunk0", Long.valueOf(b("chunk1resultend", "serverexecutestart"))));
        arrayList.add(new ItemInfo("ServerRT:Chunk0:21669", jSONObject.get("chunk1_21669time")));
        arrayList.add(new ItemInfo("ServerRT:Chunk0:21892", Long.valueOf(b("chunk1_21892time", "chunk1_21669time"))));
        arrayList.add(new ItemInfo("ServerRT:Chunk0:request", Long.valueOf(b("firstChunkLayoutRenderStart", "chunk1requeststart"))));
        arrayList.add(new ItemInfo("ServerRT:Chunk0:render", Long.valueOf(b("chunk1resultend", "firstChunkLayoutRenderStart"))));
        arrayList.add(new ItemInfo("ServerRT:Chunk1", Long.valueOf(b("chunk2resultend", "chunk2requeststart"))));
        arrayList.add(new ItemInfo("ServerRT:Chunk1:21669", jSONObject.get("chunk2_21669time")));
        arrayList.add(new ItemInfo("ServerRT:Chunk1:21892", Long.valueOf(b("chunk2_21892time", "chunk2_21669time"))));
        arrayList.add(new ItemInfo("ServerRT:Chunk1:request", Long.valueOf(b("chunk2modulerenderstart", "chunk2requeststart"))));
        arrayList.add(new ItemInfo("ServerRT:Chunk1:render", Long.valueOf(b("chunk2resultend", "chunk2modulerenderstart"))));
        arrayList.add(new ItemInfo("ServerRT:Chunk2", Long.valueOf(b("chunk3resultend", "chunk3requeststart"))));
        arrayList.add(new ItemInfo("ServerRT:Chunk2:21669", jSONObject.get("chunk3_21669time")));
        arrayList.add(new ItemInfo("ServerRT:Chunk2:21892", Long.valueOf(b("chunk3_21892time", "chunk3_21669time"))));
        arrayList.add(new ItemInfo("ServerRT:Chunk2:request", Long.valueOf(b("chunk3modulerenderstart", "chunk3requeststart"))));
        arrayList.add(new ItemInfo("ServerRT:Chunk2:render", Long.valueOf(b("chunk3resultend", "chunk3modulerenderstart"))));
        arrayList.add(new ItemInfo("ClientRender:chunk0", Long.valueOf(b("clientChunk1RenderEnd", "clientChunk1RenderStart"))));
        arrayList.add(new ItemInfo("ClientRender:chunk1", Long.valueOf(b("clientChunk2RenderEnd", "clientChunk2RenderStart"))));
        arrayList.add(new ItemInfo("ClientRender:chunk2", Long.valueOf(b(PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END, "clientChunk3RenderStart"))));
        if (d("chunk2resultend") > d("chunk3resultend")) {
            arrayList.add(new ItemInfo("hsfSendCallBackTime", Long.valueOf(d("chunk2_hsftransmissiontime"))));
            arrayList.add(new ItemInfo("serverRenderTime", Long.valueOf(b("chunk2resultend", "chunk2modulerenderstart"))));
            arrayList.add(new ItemInfo("chunk21892", Long.valueOf(b("chunk2_21892time", "chunk2_21669time"))));
            arrayList.add(new ItemInfo("chunk21669", Long.valueOf(d("chunk2_21669time"))));
        } else {
            arrayList.add(new ItemInfo("hsfSendCallBackTime", Long.valueOf(d("chunk3_hsftransmissiontime"))));
            arrayList.add(new ItemInfo("serverRenderTime", Long.valueOf(b("chunk3resultend", "chunk3modulerenderstart"))));
            arrayList.add(new ItemInfo("chunk21892", Long.valueOf(b("chunk3_21892time", "chunk3_21669time"))));
            arrayList.add(new ItemInfo("chunk21669", Long.valueOf(d("chunk3_21669time"))));
        }
        boolean z = d("clientChunk2RenderEnd") > d(PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END);
        if (z) {
            arrayList.add(new ItemInfo("clientRenderTime", Long.valueOf(b("clientChunk2RenderEnd", "clientChunk2RenderStart"))));
            str = "clientChunk3RenderStart";
        } else {
            str = "clientChunk3RenderStart";
            arrayList.add(new ItemInfo("clientRenderTime", Long.valueOf(b(PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END, str))));
        }
        long jD = d("docResponseEndSsr");
        long jD2 = d("pageNavigationStart");
        long jD3 = (z ? d("clientChunk2RenderStart") : d(str)) - jD2;
        arrayList.add(new ItemInfo("sendCallbackV1(render)", Long.valueOf(jD3)));
        long j = jD - jD2;
        arrayList.add(new ItemInfo("sendCallbackV2(responseEnd)", Long.valueOf(j)));
        if (z) {
            arrayList.add(new ItemInfo("整体耗时", Long.valueOf(b("clientChunk2RenderEnd", "pageNavigationStart"))));
        } else {
            arrayList.add(new ItemInfo("整体耗时", Long.valueOf(b(PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END, "pageNavigationStart"))));
        }
        long jB = b("serverexecuteend", "serverexecutestart");
        arrayList.add(new ItemInfo("transfer", Long.valueOf(jD3 - jB)));
        arrayList.add(new ItemInfo("transferV2(responseEnd)", Long.valueOf(j - jB)));
        return arrayList;
    }

    @Override // yq.b
    public final void f(@NotNull List<ItemInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-397629339")) {
            iSurgeon.surgeon$dispatch("-397629339", new Object[]{this, list});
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
