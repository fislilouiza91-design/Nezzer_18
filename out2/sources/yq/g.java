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
@SourceDebugExtension({"SMAP\nStreamSSRPerformancePrinter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamSSRPerformancePrinter.kt\ncom/aliexpress/adc/monitor/printer/StreamSSRPerformancePrinter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n1855#2,2:173\n1855#2,2:175\n1855#2,2:177\n*S KotlinDebug\n*F\n+ 1 StreamSSRPerformancePrinter.kt\ncom/aliexpress/adc/monitor/printer/StreamSSRPerformancePrinter\n*L\n133#1:173,2\n160#1:175,2\n167#1:177,2\n*E\n"})
public final class g extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject b;

    @Nullable
    public final mr.a c;

    @NotNull
    public final ArrayList d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull JSONObject jSONObject, @Nullable mr.a aVar) {
        super(jSONObject);
        i.f(jSONObject, PerformanceApi.NAME);
        this.b = jSONObject;
        this.c = aVar;
        this.d = r.i(new List[]{r.g(new String[]{"stage0-容器加载", "pageNavigationStart", "navigationStartTimestamp"}), r.g(new String[]{"[stage0] c1", "startLoadHtml", "pageNavigationStart"}), r.g(new String[]{"[stage0] c2", "navigationStartTimestamp", "startLoadHtml"}), r.g(new String[]{"serverRT", "serverexecuteend", "serverexecutestart"}), r.g(new String[]{"serverRT:Chunk0", "chunk1resultend", "serverexecutestart"}), r.g(new String[]{"ServerRT:Chunk0:21892", "chunk1_21892time"}), r.g(new String[]{"ServerRT:Chunk0:request", "firstChunkLayoutRenderStart", "chunk1requeststart"}), r.g(new String[]{"ServerRT:Chunk0:render", "chunk1resultend", "firstChunkLayoutRenderStart"}), r.g(new String[]{"ServerRT:Chunk1", "chunk2resultend", "chunk2requeststart"}), r.g(new String[]{"ServerRT:Chunk1:21669", "chunk2_21669time"}), r.g(new String[]{"ServerRT:Chunk1:21892", "chunk2_21892time"}), r.g(new String[]{"ServerRT:Chunk1:request", "chunk2modulerenderstart", "chunk2requeststart"}), r.g(new String[]{"ServerRT:Chunk1:render", "chunk2modulerenderend", "chunk2modulerenderstart"}), r.g(new String[]{"ServerRT:Chunk2", "chunk3resultend", "chunk3requeststart"}), r.g(new String[]{"ServerRT:Chunk2:21669", "chunk3_21669time"}), r.g(new String[]{"ServerRT:Chunk2:21892", "chunk3_21892time"}), r.g(new String[]{"ServerRT:Chunk2:request", "chunk3modulerenderstart", "chunk3requeststart"}), r.g(new String[]{"ServerRT:Chunk2:render", "chunk3modulerenderend", "chunk3modulerenderstart"}), r.g(new String[]{"Transfer:chunk1", "chunk1"}), r.g(new String[]{"Transfer:chunk2", "chunk2"}), r.g(new String[]{"Transfer:chunk3", "chunk3"}), r.g(new String[]{"Transfer:adc_response", "adc_response"}), r.g(new String[]{"Transfer:chunk1Delta", "chunk1Delta"}), r.g(new String[]{"Transfer:chunk2Delta", "chunk2Delta"}), r.g(new String[]{"Transfer:chunk3Delta", "chunk3Delta"}), r.g(new String[]{"Transfer:flag", "flag"}), r.g(new String[]{"Transfer:gapChunk2Chunk3", "gapChunk2Chunk3"}), r.g(new String[]{"Transfer:totalChunkTime", "totalChunkTime"}), r.g(new String[]{"Transfer:totalTimeEnd", "totalTimeEnd"}), r.g(new String[]{"Transfer:traceId", "traceId"}), r.g(new String[]{"Gap:chunk2RenderStart", "clientChunk2RenderStart", "transChunk2Start"}), r.g(new String[]{"Gap:chunk3RenderStart", "clientChunk3RenderStart", "transChunk3Start"}), r.g(new String[]{"Gap:chunk2RenderEnd", "clientChunk2RenderEnd", "transChunk2End"}), r.g(new String[]{"Gap:chunk3RenderEnd", PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END, "transChunk3End"}), r.g(new String[]{"ClientRender:chunk1", "clientChunk1RenderEnd", "clientChunk1RenderStart"}), r.g(new String[]{"ClientRender:chunk2", "clientChunk2RenderEnd", "clientChunk2RenderStart"}), r.g(new String[]{"ClientRender:chunk3", PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END, "clientChunk3RenderStart"}), r.g(new String[]{"Net:oneWayTime", "oneWayTime"}), r.g(new String[]{"Net:firstDataTime", "firstDataTime"}), r.g(new String[]{"Net:recDataTime", "recDataTime"}), r.g(new String[]{"Net:processTime", "processTime"}), r.g(new String[]{"Net:serverRT", "serverRT"}), r.g(new String[]{"Net:sendSize", "sendSize"}), r.g(new String[]{"Net:recvSize", "recvSize"}), r.g(new String[]{"Net:dataSpeed", "dataSpeed"}), r.g(new String[]{"Net:requestPocTime", "requestPocTime"}), r.g(new String[]{"Net:callbackPocTime", "callbackPocTime"}), r.g(new String[]{"Net:waitExecute2BuildParamTime", "waitExecute2BuildParamTime"}), r.g(new String[]{"Net:buildParams2NetworkTime", "buildParams2NetworkTime"}), r.g(new String[]{"Net:adcRequestDeltaTime", "netSendStartTime", "adcRequestTime"}), r.g(new String[]{"Net:adcResponseDeltaTime", "adcResponseTime", "firstResponseStart"}), r.g(new String[]{"chunkCacheType", "firstChunkCacheType"})});
    }

    @Override // yq.b
    @NotNull
    public final List<ItemInfo> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1259926239")) {
            return (List) iSurgeon.surgeon$dispatch("1259926239", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        boolean z = d("chunk2resultend") > d("chunk3resultend");
        boolean z2 = d("clientChunk2RenderEnd") > d(PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END);
        ArrayList arrayList2 = this.d;
        if (z2) {
            arrayList2.add(r.g(new String[]{"clientRenderTime", "clientChunk2RenderEnd", "clientChunk2RenderStart"}));
        } else {
            arrayList2.add(r.g(new String[]{"clientRenderTime", PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END, "clientChunk3RenderStart"}));
        }
        if (z2) {
            arrayList2.add(r.g(new String[]{"hsfSendCallBackTime", "chunk2_hsftransmissiontime"}));
            arrayList2.add(r.g(new String[]{"serverRenderTime", "chunk2resultend", "chunk2modulerenderstart"}));
            arrayList2.add(r.g(new String[]{"chunk21892", "chunk2_21892time"}));
            arrayList2.add(r.g(new String[]{"chunk21669", "chunk2_21669time"}));
            arrayList2.add(r.g(new String[]{"整体耗时", "clientChunk2RenderEnd", "pageNavigationStart"}));
        } else {
            arrayList2.add(r.g(new String[]{"hsfSendCallBackTime", "chunk3_hsftransmissiontime"}));
            arrayList2.add(r.g(new String[]{"serverRenderTime", "chunk3resultend", "chunk3modulerenderstart"}));
            arrayList2.add(r.g(new String[]{"chunk21892", "chunk3_21892time"}));
            arrayList2.add(r.g(new String[]{"chunk21669", "chunk3_21669time"}));
            arrayList2.add(r.g(new String[]{"整体耗时", PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END, "pageNavigationStart"}));
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ItemInfo itemInfoA = a((List) it.next());
            if (itemInfoA != null) {
                arrayList.add(itemInfoA);
            }
        }
        long jB = z ? b("clientChunk2RenderEnd", "pageNavigationStart") : b("clientChunk3RenderStart", "pageNavigationStart");
        long jB2 = z ? b("docResponseEndSsr", "pageNavigationStart") : b("docResponseEndSsr", "pageNavigationStart");
        long jB3 = b("serverexecuteend", "serverexecutestart");
        arrayList.add(new ItemInfo("transfer", Long.valueOf(jB - jB3)));
        arrayList.add(new ItemInfo("transferV2", Long.valueOf(jB2 - jB3)));
        return arrayList;
    }

    @Override // yq.b
    public final void f(@NotNull List<ItemInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1995765071")) {
            iSurgeon.surgeon$dispatch("-1995765071", new Object[]{this, list});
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
