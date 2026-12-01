package com.lazada.msg.ui.component.messageflow.message.ahe;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.message.kit.util.MessageLog;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\u001f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0003J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0003J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0003J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001bJ\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u0003J\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u0003J\r\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u0003J\r\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010\u0003J\r\u0010 \u001a\u00020\n¢\u0006\u0004\b \u0010\u0003J\r\u0010!\u001a\u00020\n¢\u0006\u0004\b!\u0010\u0003J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010\u000fJ\r\u0010#\u001a\u00020\r¢\u0006\u0004\b#\u0010\u000fJ+\u0010'\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u00102\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010%¢\u0006\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010.R\u0017\u0010/\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u00103\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102R\u0017\u00105\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00102R\u0017\u00107\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b7\u00100\u001a\u0004\b8\u00102R\u0017\u00109\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b9\u00100\u001a\u0004\b:\u00102R\u0017\u0010;\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b;\u00100\u001a\u0004\b<\u00102R\u0017\u0010=\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b=\u00100\u001a\u0004\b>\u00102R\u0017\u0010?\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b?\u00100\u001a\u0004\b@\u00102R\u0016\u0010A\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010.R\u0016\u0010B\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010.R\u0016\u0010C\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010.¨\u0006D"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/PageStageRecorder;", "Ljava/io/Serializable;", "<init>", "()V", "", "getCurTimeMs", "()J", "Lcom/lazada/msg/ui/component/messageflow/message/ahe/PageStageInfo;", "pageStageInfo", "occurTimeMs", "Lkotlin/l;", "updateStageTime", "(Lcom/lazada/msg/ui/component/messageflow/message/ahe/PageStageInfo;J)V", "", "isDataValid", "()Z", "", "buildInvalidStagesInfoStr", "()Ljava/lang/String;", "isCanceled", "recordPageAppear", "(Ljava/lang/Long;)V", "updatePageInitStart", "recordPageInitEnd", "recordLoadDataStart", "recordLoadDataEnd", "duration", "(J)V", "recordRenderStartByLogic", "recordRenderStart", "updateRenderEnd", "updatePageInteraction", "cancelRecord", "markRecordFinish", "isRecordFinished", "needRecord", DictionaryKeys.V2_PAGENAME, "", "outerDataMap", "report", "(Ljava/lang/String;Ljava/util/Map;)V", "defaultTimeMs", "J", "TAG", "Ljava/lang/String;", "SHOW_DEBUG_LOG", "Z", "pageAppear", "Lcom/lazada/msg/ui/component/messageflow/message/ahe/PageStageInfo;", "getPageAppear", "()Lcom/lazada/msg/ui/component/messageflow/message/ahe/PageStageInfo;", "pageInitStart", "getPageInitStart", "pageInitEnd", "getPageInitEnd", "pageLoadDataStart", "getPageLoadDataStart", "pageLoadDataEnd", "getPageLoadDataEnd", "pageRenderStart", "getPageRenderStart", "pageRenderEnd", "getPageRenderEnd", "userInteraction", "getUserInteraction", "recordFinished", "canceled", "uploaded", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PageStageRecorder implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final boolean SHOW_DEBUG_LOG;
    private boolean canceled;
    private boolean recordFinished;
    private boolean uploaded;
    private final long defaultTimeMs = -1;

    @NotNull
    private final String TAG = "PageStageRecorder";

    @NotNull
    private final PageStageInfo pageAppear = new PageStageInfo(PageStage.PageAppearAction, -1);

    @NotNull
    private final PageStageInfo pageInitStart = new PageStageInfo(PageStage.PageInitStart, -1);

    @NotNull
    private final PageStageInfo pageInitEnd = new PageStageInfo(PageStage.PageInitEnd, -1);

    @NotNull
    private final PageStageInfo pageLoadDataStart = new PageStageInfo(PageStage.LoadDataStart, -1);

    @NotNull
    private final PageStageInfo pageLoadDataEnd = new PageStageInfo(PageStage.LoadDataEnd, -1);

    @NotNull
    private final PageStageInfo pageRenderStart = new PageStageInfo(PageStage.RenderStart, -1);

    @NotNull
    private final PageStageInfo pageRenderEnd = new PageStageInfo(PageStage.RenderEnd, -1);

    @NotNull
    private final PageStageInfo userInteraction = new PageStageInfo(PageStage.UserInteraction, -1);

    private final String buildInvalidStagesInfoStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "499386712")) {
            return (String) iSurgeon.surgeon$dispatch("499386712", new Object[]{this});
        }
        if (isDataValid()) {
            return "";
        }
        StringBuilder sb = new StringBuilder("");
        if (!this.pageAppear.isOccurTimeValid()) {
            sb.append(this.pageAppear.toString());
        }
        if (!this.pageInitStart.isOccurTimeValid()) {
            sb.append(this.pageInitStart.toString());
        }
        if (!this.pageInitEnd.isOccurTimeValid()) {
            sb.append(this.pageInitEnd.toString());
        }
        if (!this.pageLoadDataStart.isOccurTimeValid()) {
            sb.append(this.pageLoadDataStart.toString());
        }
        if (!this.pageLoadDataEnd.isOccurTimeValid()) {
            sb.append(this.pageLoadDataEnd.toString());
        }
        if (!this.pageRenderStart.isOccurTimeValid()) {
            sb.append(this.pageRenderStart.toString());
        }
        if (!this.pageRenderEnd.isOccurTimeValid()) {
            sb.append(this.pageRenderEnd.toString());
        }
        if (!this.userInteraction.isOccurTimeValid()) {
            sb.append(this.userInteraction.toString());
        }
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "sb.toString()");
        return string;
    }

    private final long getCurTimeMs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "431643860") ? ((Long) iSurgeon.surgeon$dispatch("431643860", new Object[]{this})).longValue() : System.currentTimeMillis();
    }

    private final boolean isCanceled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1123634750") ? ((Boolean) iSurgeon.surgeon$dispatch("1123634750", new Object[]{this})).booleanValue() : this.canceled;
    }

    private final boolean isDataValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1699699081")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1699699081", new Object[]{this})).booleanValue();
        }
        return this.pageAppear.isOccurTimeValid() && this.pageInitStart.isOccurTimeValid() && this.pageInitEnd.isOccurTimeValid() && this.pageLoadDataStart.isOccurTimeValid() && this.pageLoadDataEnd.isOccurTimeValid() && this.pageRenderStart.isOccurTimeValid() && this.pageRenderEnd.isOccurTimeValid() && this.userInteraction.isOccurTimeValid();
    }

    private final void updateStageTime(PageStageInfo pageStageInfo, long occurTimeMs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1859438561")) {
            iSurgeon.surgeon$dispatch("1859438561", new Object[]{this, pageStageInfo, Long.valueOf(occurTimeMs)});
            return;
        }
        if (needRecord()) {
            pageStageInfo.setOccurMs(occurTimeMs);
            if (this.SHOW_DEBUG_LOG) {
                MessageLog.d(this.TAG, "updateStageTime, pageStageInfo:" + pageStageInfo);
            }
        }
    }

    public final void cancelRecord() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1141151822")) {
            iSurgeon.surgeon$dispatch("-1141151822", new Object[]{this});
        } else {
            this.canceled = true;
        }
    }

    @NotNull
    public final PageStageInfo getPageAppear() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1916316689") ? (PageStageInfo) iSurgeon.surgeon$dispatch("1916316689", new Object[]{this}) : this.pageAppear;
    }

    @NotNull
    public final PageStageInfo getPageInitEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-823603787") ? (PageStageInfo) iSurgeon.surgeon$dispatch("-823603787", new Object[]{this}) : this.pageInitEnd;
    }

    @NotNull
    public final PageStageInfo getPageInitStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-442318002") ? (PageStageInfo) iSurgeon.surgeon$dispatch("-442318002", new Object[]{this}) : this.pageInitStart;
    }

    @NotNull
    public final PageStageInfo getPageLoadDataEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1863626709") ? (PageStageInfo) iSurgeon.surgeon$dispatch("1863626709", new Object[]{this}) : this.pageLoadDataEnd;
    }

    @NotNull
    public final PageStageInfo getPageLoadDataStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "710843758") ? (PageStageInfo) iSurgeon.surgeon$dispatch("710843758", new Object[]{this}) : this.pageLoadDataStart;
    }

    @NotNull
    public final PageStageInfo getPageRenderEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1040810757") ? (PageStageInfo) iSurgeon.surgeon$dispatch("-1040810757", new Object[]{this}) : this.pageRenderEnd;
    }

    @NotNull
    public final PageStageInfo getPageRenderStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1275181332") ? (PageStageInfo) iSurgeon.surgeon$dispatch("1275181332", new Object[]{this}) : this.pageRenderStart;
    }

    @NotNull
    public final PageStageInfo getUserInteraction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "879658090") ? (PageStageInfo) iSurgeon.surgeon$dispatch("879658090", new Object[]{this}) : this.userInteraction;
    }

    public final boolean isRecordFinished() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1439100980") ? ((Boolean) iSurgeon.surgeon$dispatch("1439100980", new Object[]{this})).booleanValue() : this.recordFinished;
    }

    public final void markRecordFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1253655980")) {
            iSurgeon.surgeon$dispatch("1253655980", new Object[]{this});
        } else {
            this.recordFinished = true;
        }
    }

    public final boolean needRecord() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1465708314")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1465708314", new Object[]{this})).booleanValue();
        }
        return (isCanceled() || isRecordFinished() || this.uploaded) ? false : true;
    }

    public final void recordLoadDataEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2125181261")) {
            iSurgeon.surgeon$dispatch("-2125181261", new Object[]{this});
        } else {
            updateStageTime(this.pageLoadDataEnd, getCurTimeMs());
        }
    }

    public final void recordLoadDataStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1749481356")) {
            iSurgeon.surgeon$dispatch("1749481356", new Object[]{this});
        } else {
            updateStageTime(this.pageLoadDataStart, getCurTimeMs());
        }
    }

    public final void recordPageAppear(@Nullable Long occurTimeMs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934829849")) {
            iSurgeon.surgeon$dispatch("-1934829849", new Object[]{this, occurTimeMs});
        } else {
            updateStageTime(this.pageAppear, occurTimeMs != null ? occurTimeMs.longValue() : getCurTimeMs());
        }
    }

    public final void recordPageInitEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2080244222")) {
            iSurgeon.surgeon$dispatch("-2080244222", new Object[]{this});
        } else {
            updateStageTime(this.pageInitEnd, getCurTimeMs());
        }
    }

    public final void recordRenderStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-293071950")) {
            iSurgeon.surgeon$dispatch("-293071950", new Object[]{this});
        } else {
            updateStageTime(this.pageRenderStart, getCurTimeMs());
        }
    }

    public final void recordRenderStartByLogic() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722057711")) {
            iSurgeon.surgeon$dispatch("-722057711", new Object[]{this});
        } else {
            updateStageTime(this.pageRenderStart, this.pageLoadDataEnd.getOccurMs());
        }
    }

    public final void report(@NotNull String pageName, @Nullable Map<String, String> outerDataMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1184131502")) {
            iSurgeon.surgeon$dispatch("-1184131502", new Object[]{this, pageName, outerDataMap});
            return;
        }
        kotlin.jvm.internal.i.f(pageName, DictionaryKeys.V2_PAGENAME);
        if (isCanceled()) {
            MessageLog.e(this.TAG, "record canceled, ignore");
            return;
        }
        if (!isRecordFinished()) {
            MessageLog.e(this.TAG, "record not finish, ignore");
            cancelRecord();
            return;
        }
        if (this.uploaded) {
            MessageLog.e(this.TAG, "record uploaded, ignore");
            return;
        }
        this.uploaded = true;
        if (!isDataValid()) {
            MessageLog.e(this.TAG, "page stage has invalid data, info:" + buildInvalidStagesInfoStr());
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (outerDataMap != null) {
            linkedHashMap.putAll(outerDataMap);
        }
        linkedHashMap.put("costPageInit", String.valueOf(this.pageInitEnd.getOccurMs() - this.pageInitStart.getOccurMs()));
        linkedHashMap.put("costWaitLoadData", String.valueOf(this.pageLoadDataStart.getOccurMs() - this.pageInitEnd.getOccurMs()));
        linkedHashMap.put("costLoadData", String.valueOf(this.pageLoadDataEnd.getOccurMs() - this.pageLoadDataStart.getOccurMs()));
        linkedHashMap.put("costWaitRender", String.valueOf(this.pageRenderStart.getOccurMs() - this.pageLoadDataEnd.getOccurMs()));
        linkedHashMap.put("costRender", String.valueOf(this.pageRenderEnd.getOccurMs() - this.pageRenderStart.getOccurMs()));
        linkedHashMap.put("costUpToScreen", String.valueOf(this.userInteraction.getOccurMs() - this.pageRenderEnd.getOccurMs()));
        linkedHashMap.put("costUserFeel", String.valueOf(this.userInteraction.getOccurMs() - this.pageAppear.getOccurMs()));
        try {
            MessageLog.d(this.TAG, "page stage collected, info:" + JSON.toJSONString(linkedHashMap));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        long occurMs = this.userInteraction.getOccurMs() - this.pageInitStart.getOccurMs();
        long occurMs2 = this.pageLoadDataEnd.getOccurMs() - this.pageLoadDataStart.getOccurMs();
        long occurMs3 = this.userInteraction.getOccurMs() - this.pageLoadDataEnd.getOccurMs();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (outerDataMap != null) {
            linkedHashMap2.putAll(outerDataMap);
        }
        linkedHashMap2.put("bizParseTime", String.valueOf(occurMs2));
        linkedHashMap2.put("uiRenderTime", String.valueOf(occurMs3));
        gd0.e.a.a().k(pageName, String.valueOf(occurMs), 1L, linkedHashMap2);
    }

    public final void updatePageInitStart(@Nullable Long occurTimeMs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1415799342")) {
            iSurgeon.surgeon$dispatch("-1415799342", new Object[]{this, occurTimeMs});
        } else {
            updateStageTime(this.pageInitStart, occurTimeMs != null ? occurTimeMs.longValue() : getCurTimeMs());
        }
    }

    public final void updatePageInteraction() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300407117")) {
            iSurgeon.surgeon$dispatch("-300407117", new Object[]{this});
        } else {
            updateStageTime(this.userInteraction, getCurTimeMs());
        }
    }

    public final void updateRenderEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1613567185")) {
            iSurgeon.surgeon$dispatch("1613567185", new Object[]{this});
        } else {
            updateStageTime(this.pageRenderEnd, getCurTimeMs());
        }
    }

    public final void recordLoadDataEnd(long duration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1456079247")) {
            iSurgeon.surgeon$dispatch("-1456079247", new Object[]{this, Long.valueOf(duration)});
        } else {
            updateStageTime(this.pageLoadDataEnd, this.pageLoadDataStart.getOccurMs() + duration);
        }
    }
}
