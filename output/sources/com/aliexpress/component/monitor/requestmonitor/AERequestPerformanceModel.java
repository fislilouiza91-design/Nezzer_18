package com.aliexpress.component.monitor.requestmonitor;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.analysis.fulltrace.NWFullTracePlugin;
import com.taobao.tao.powermsg.model.ReportInfo;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010!\n\u0002\b\u0019\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\r\u001a\u00020\f*\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\r\u001a\u00020\f*\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000fJ\u001b\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R$\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010!\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R*\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010+\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0012\u001a\u0004\b,\u0010\u0014\"\u0004\b-\u0010.R$\u0010/\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0012\u001a\u0004\b0\u0010\u0014\"\u0004\b1\u0010.R$\u00102\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0012\u001a\u0004\b3\u0010\u0014\"\u0004\b4\u0010.R$\u00105\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\u001c\u001a\u0004\b6\u0010\u001e\"\u0004\b7\u0010 R0\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u0011\"\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/aliexpress/component/monitor/requestmonitor/AERequestPerformanceModel;", "Ljava/io/Serializable;", "", ReportInfo.COL_BTAG, NWFullTracePlugin.FullTraceJSParam.TRACE_ID, "", "allDataTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "", "key", "value", "Lkotlin/l;", "addParamIfValid", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;)V", "toTrackData", "()Ljava/util/Map;", "Ljava/lang/String;", "getBizTag", "()Ljava/lang/String;", "getTraceId", "J", "getAllDataTime", "()J", DictionaryKeys.V2_PAGENAME, "getPageName", "bizParseTime", "Ljava/lang/Long;", "getBizParseTime", "()Ljava/lang/Long;", "setBizParseTime", "(Ljava/lang/Long;)V", "uiRenderTime", "getUiRenderTime", "setUiRenderTime", "", "requestToChunkTimeList", "Ljava/util/List;", "getRequestToChunkTimeList", "()Ljava/util/List;", "setRequestToChunkTimeList", "(Ljava/util/List;)V", "mtopName", "getMtopName", "setMtopName", "(Ljava/lang/String;)V", "renderType", "getRenderType", "setRenderType", "subBiz", "getSubBiz", "setSubBiz", "TTI", "getTTI", "setTTI", "customBizParams", "Ljava/util/Map;", "getCustomBizParams", "setCustomBizParams", "(Ljava/util/Map;)V", "component-monitor_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AERequestPerformanceModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Long TTI;
    private final long allDataTime;

    @Nullable
    private Long bizParseTime;

    @NotNull
    private final String bizTag;

    @Nullable
    private Map<String, String> customBizParams;

    @Nullable
    private String mtopName;

    @Nullable
    private final String pageName;

    @Nullable
    private String renderType;

    @Nullable
    private List<Long> requestToChunkTimeList;

    @Nullable
    private String subBiz;

    @NotNull
    private final String traceId;

    @Nullable
    private Long uiRenderTime;

    public AERequestPerformanceModel(@NotNull String bizTag, @NotNull String traceId, long j12) {
        i.f(bizTag, "bizTag");
        i.f(traceId, "traceId");
        this.bizTag = bizTag;
        this.traceId = traceId;
        this.allDataTime = j12;
    }

    private final void addParamIfValid(Map<String, String> map, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1564381777")) {
            iSurgeon.surgeon$dispatch("1564381777", new Object[]{this, map, str, str2});
        } else {
            if (x.e(str2)) {
                return;
            }
            i.c(str2);
            map.put(str, str2);
        }
    }

    public final long getAllDataTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-355539135") ? ((Long) iSurgeon.surgeon$dispatch("-355539135", new Object[]{this})).longValue() : this.allDataTime;
    }

    @Nullable
    public final Long getBizParseTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1780748995") ? (Long) iSurgeon.surgeon$dispatch("-1780748995", new Object[]{this}) : this.bizParseTime;
    }

    @NotNull
    public final String getBizTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1087739650") ? (String) iSurgeon.surgeon$dispatch("1087739650", new Object[]{this}) : this.bizTag;
    }

    @Nullable
    public final Map<String, String> getCustomBizParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "688602898") ? (Map) iSurgeon.surgeon$dispatch("688602898", new Object[]{this}) : this.customBizParams;
    }

    @Nullable
    public final String getMtopName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "397682670") ? (String) iSurgeon.surgeon$dispatch("397682670", new Object[]{this}) : this.mtopName;
    }

    @Nullable
    public final String getPageName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-331016267") ? (String) iSurgeon.surgeon$dispatch("-331016267", new Object[]{this}) : this.pageName;
    }

    @Nullable
    public final String getRenderType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1641452309") ? (String) iSurgeon.surgeon$dispatch("-1641452309", new Object[]{this}) : this.renderType;
    }

    @Nullable
    public final List<Long> getRequestToChunkTimeList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1714715952") ? (List) iSurgeon.surgeon$dispatch("1714715952", new Object[]{this}) : this.requestToChunkTimeList;
    }

    @Nullable
    public final String getSubBiz() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-563242450") ? (String) iSurgeon.surgeon$dispatch("-563242450", new Object[]{this}) : this.subBiz;
    }

    @Nullable
    public final Long getTTI() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1149002887") ? (Long) iSurgeon.surgeon$dispatch("-1149002887", new Object[]{this}) : this.TTI;
    }

    @NotNull
    public final String getTraceId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1943366693") ? (String) iSurgeon.surgeon$dispatch("-1943366693", new Object[]{this}) : this.traceId;
    }

    @Nullable
    public final Long getUiRenderTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1887576665") ? (Long) iSurgeon.surgeon$dispatch("-1887576665", new Object[]{this}) : this.uiRenderTime;
    }

    public final void setBizParseTime(@Nullable Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-186254709")) {
            iSurgeon.surgeon$dispatch("-186254709", new Object[]{this, l12});
        } else {
            this.bizParseTime = l12;
        }
    }

    public final void setCustomBizParams(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1662316220")) {
            iSurgeon.surgeon$dispatch("1662316220", new Object[]{this, map});
        } else {
            this.customBizParams = map;
        }
    }

    public final void setMtopName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-439066960")) {
            iSurgeon.surgeon$dispatch("-439066960", new Object[]{this, str});
        } else {
            this.mtopName = str;
        }
    }

    public final void setRenderType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455297453")) {
            iSurgeon.surgeon$dispatch("-1455297453", new Object[]{this, str});
        } else {
            this.renderType = str;
        }
    }

    public final void setRequestToChunkTimeList(@Nullable List<Long> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1579823004")) {
            iSurgeon.surgeon$dispatch("1579823004", new Object[]{this, list});
        } else {
            this.requestToChunkTimeList = list;
        }
    }

    public final void setSubBiz(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675738768")) {
            iSurgeon.surgeon$dispatch("-1675738768", new Object[]{this, str});
        } else {
            this.subBiz = str;
        }
    }

    public final void setTTI(@Nullable Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-654672281")) {
            iSurgeon.surgeon$dispatch("-654672281", new Object[]{this, l12});
        } else {
            this.TTI = l12;
        }
    }

    public final void setUiRenderTime(@Nullable Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "797054817")) {
            iSurgeon.surgeon$dispatch("797054817", new Object[]{this, l12});
        } else {
            this.uiRenderTime = l12;
        }
    }

    @NotNull
    public final Map<String, String> toTrackData() {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1994536022")) {
            return (Map) iSurgeon.surgeon$dispatch("1994536022", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        addParamIfValid(linkedHashMap, "shipTo", e.q().g());
        addParamIfValid(linkedHashMap, ReportInfo.COL_BTAG, this.bizTag);
        addParamIfValid(linkedHashMap, "subBiz", this.subBiz);
        addParamIfValid(linkedHashMap, NWFullTracePlugin.FullTraceJSParam.TRACE_ID, this.traceId);
        addParamIfValid(linkedHashMap, "allDataTime", Long.valueOf(this.allDataTime));
        addParamIfValid(linkedHashMap, "bizParseTime", this.bizParseTime);
        addParamIfValid(linkedHashMap, "uiRenderTime", this.uiRenderTime);
        addParamIfValid(linkedHashMap, "TTI", this.TTI);
        addParamIfValid(linkedHashMap, "mtopName", this.mtopName);
        addParamIfValid(linkedHashMap, "renderType", this.renderType);
        Map<String, String> map = this.customBizParams;
        if (map != null) {
            if (map.get("renderType") != null) {
                addParamIfValid(linkedHashMap, "renderType", map.get("renderType"));
            }
            if (map.get("TTI") != null) {
                addParamIfValid(linkedHashMap, "TTI", map.get("TTI"));
            }
            if (map.get("subBiz") != null) {
                addParamIfValid(linkedHashMap, "subBiz", map.get("subBiz"));
            }
            addParamIfValid(linkedHashMap, "bizData", JSON.toJSONString(map));
        }
        List<Long> list = this.requestToChunkTimeList;
        if (list != null) {
            for (Object obj : list) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    r.l();
                    throw null;
                }
                long jLongValue = ((Number) obj).longValue();
                if (i12 == 0) {
                    addParamIfValid(linkedHashMap, "requestToChunkTime", Long.valueOf(jLongValue));
                } else {
                    addParamIfValid(linkedHashMap, i.l(Integer.valueOf(i13), "requestToChunkTime"), Long.valueOf(jLongValue));
                }
                i12 = i13;
            }
        }
        return linkedHashMap;
    }

    private final void addParamIfValid(Map<String, String> map, String str, Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2075661958")) {
            iSurgeon.surgeon$dispatch("2075661958", new Object[]{this, map, str, l12});
        } else {
            if (l12 == null || l12.longValue() <= 0) {
                return;
            }
            map.put(str, l12.toString());
        }
    }
}
