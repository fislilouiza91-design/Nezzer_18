package com.aliexpress.android.downgrade.rule;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0014\u0015\u0016\u0017B\u0005¢\u0006\u0002\u0010\u0002R&\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR&\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/android/downgrade/rule/BusinessRule;", "Ljava/io/Serializable;", "()V", "bizDegradeFilters", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/downgrade/rule/BusinessRule$Rule;", "getBizDegradeFilters", "()Ljava/util/List;", "setBizDegradeFilters", "(Ljava/util/List;)V", "businessRuleName", InitSecurityBridge.BLANK_STRING, "getBusinessRuleName", "()Ljava/lang/String;", "setBusinessRuleName", "(Ljava/lang/String;)V", "scoreTacticsMappingFilters", "Lcom/aliexpress/android/downgrade/rule/BusinessRule$ScoreTacticsMappingFilter;", "getScoreTacticsMappingFilters", "setScoreTacticsMappingFilters", "Filter", "Rule", "ScoreTacticsMappingFilter", "Time", "ae-android-downgrade_release"}, k = 1, mv = {1, 1, 16})
public final class BusinessRule implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(name = "bizDegradeFilters")
    @Nullable
    private List<Rule> bizDegradeFilters;

    @JSONField(name = "businessRuleName")
    @Nullable
    private String businessRuleName;

    @JSONField(name = "scoreTacticsMappingFilters")
    @Nullable
    private List<ScoreTacticsMappingFilter> scoreTacticsMappingFilters;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/aliexpress/android/downgrade/rule/BusinessRule$Filter;", "Ljava/io/Serializable;", "()V", "compare", InitSecurityBridge.BLANK_STRING, "getCompare", "()Ljava/lang/String;", "setCompare", "(Ljava/lang/String;)V", "value", "getValue", "setValue", "ae-android-downgrade_release"}, k = 1, mv = {1, 1, 16})
    public static final class Filter implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JSONField(name = "compare")
        @Nullable
        private String compare;

        @JSONField(name = "value")
        @Nullable
        private String value;

        @Nullable
        public final String getCompare() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1504135904") ? (String) iSurgeon.surgeon$dispatch("-1504135904", new Object[]{this}) : this.compare;
        }

        @Nullable
        public final String getValue() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "262686636") ? (String) iSurgeon.surgeon$dispatch("262686636", new Object[]{this}) : this.value;
        }

        public final void setCompare(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-999826346")) {
                iSurgeon.surgeon$dispatch("-999826346", new Object[]{this, str});
            } else {
                this.compare = str;
            }
        }

        public final void setValue(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2044718666")) {
                iSurgeon.surgeon$dispatch("2044718666", new Object[]{this, str});
            } else {
                this.value = str;
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R&\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR&\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR&\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\tR&\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR&\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR&\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\tR \u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR&\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR&\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\tR,\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R&\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0007\"\u0004\b.\u0010\t¨\u0006/"}, d2 = {"Lcom/aliexpress/android/downgrade/rule/BusinessRule$Rule;", "Ljava/io/Serializable;", "()V", "appVersionFilters", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/downgrade/rule/BusinessRule$Filter;", "getAppVersionFilters", "()Ljava/util/List;", "setAppVersionFilters", "(Ljava/util/List;)V", "availableTime", "Lcom/aliexpress/android/downgrade/rule/BusinessRule$Time;", "getAvailableTime", "setAvailableTime", "brandFilters", "getBrandFilters", "setBrandFilters", "cpuFilters", "getCpuFilters", "setCpuFilters", "deviceFilters", "getDeviceFilters", "setDeviceFilters", "deviceScoreFilters", "getDeviceScoreFilters", "setDeviceScoreFilters", "forceTactics", InitSecurityBridge.BLANK_STRING, "getForceTactics", "()Ljava/lang/String;", "setForceTactics", "(Ljava/lang/String;)V", "memFilters", "getMemFilters", "setMemFilters", "osFilters", "getOsFilters", "setOsFilters", "paramMap", InitSecurityBridge.BLANK_STRING, "getParamMap", "()Ljava/util/Map;", "setParamMap", "(Ljava/util/Map;)V", "percentFilters", "getPercentFilters", "setPercentFilters", "ae-android-downgrade_release"}, k = 1, mv = {1, 1, 16})
    public static final class Rule implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JSONField(name = "appVersionFilters")
        @Nullable
        private List<Filter> appVersionFilters;

        @JSONField(name = "availableTime")
        @Nullable
        private List<Time> availableTime;

        @JSONField(name = "brandFilters")
        @Nullable
        private List<Filter> brandFilters;

        @JSONField(name = "cpuFilters")
        @Nullable
        private List<Filter> cpuFilters;

        @JSONField(name = "deviceFilters")
        @Nullable
        private List<Filter> deviceFilters;

        @JSONField(name = "deviceScoreFilters")
        @Nullable
        private List<Filter> deviceScoreFilters;

        @JSONField(name = "forceTactics")
        @Nullable
        private String forceTactics;

        @JSONField(name = "memFilters")
        @Nullable
        private List<Filter> memFilters;

        @JSONField(name = "osFilters")
        @Nullable
        private List<Filter> osFilters;

        @JSONField(name = "paramMap")
        @Nullable
        private Map<String, String> paramMap;

        @JSONField(name = "percentFilters")
        @Nullable
        private List<Filter> percentFilters;

        @Nullable
        public final List<Filter> getAppVersionFilters() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1836103530") ? (List) iSurgeon.surgeon$dispatch("1836103530", new Object[]{this}) : this.appVersionFilters;
        }

        @Nullable
        public final List<Time> getAvailableTime() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-177833572") ? (List) iSurgeon.surgeon$dispatch("-177833572", new Object[]{this}) : this.availableTime;
        }

        @Nullable
        public final List<Filter> getBrandFilters() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1213897358") ? (List) iSurgeon.surgeon$dispatch("-1213897358", new Object[]{this}) : this.brandFilters;
        }

        @Nullable
        public final List<Filter> getCpuFilters() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1293986161") ? (List) iSurgeon.surgeon$dispatch("1293986161", new Object[]{this}) : this.cpuFilters;
        }

        @Nullable
        public final List<Filter> getDeviceFilters() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1851850901") ? (List) iSurgeon.surgeon$dispatch("-1851850901", new Object[]{this}) : this.deviceFilters;
        }

        @Nullable
        public final List<Filter> getDeviceScoreFilters() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1825917885") ? (List) iSurgeon.surgeon$dispatch("1825917885", new Object[]{this}) : this.deviceScoreFilters;
        }

        @Nullable
        public final String getForceTactics() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1132707175") ? (String) iSurgeon.surgeon$dispatch("1132707175", new Object[]{this}) : this.forceTactics;
        }

        @Nullable
        public final List<Filter> getMemFilters() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "805609956") ? (List) iSurgeon.surgeon$dispatch("805609956", new Object[]{this}) : this.memFilters;
        }

        @Nullable
        public final List<Filter> getOsFilters() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2134443421") ? (List) iSurgeon.surgeon$dispatch("2134443421", new Object[]{this}) : this.osFilters;
        }

        @Nullable
        public final Map<String, String> getParamMap() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1200926191") ? (Map) iSurgeon.surgeon$dispatch("1200926191", new Object[]{this}) : this.paramMap;
        }

        @Nullable
        public final List<Filter> getPercentFilters() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-930301068") ? (List) iSurgeon.surgeon$dispatch("-930301068", new Object[]{this}) : this.percentFilters;
        }

        public final void setAppVersionFilters(@Nullable List<Filter> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2022972614")) {
                iSurgeon.surgeon$dispatch("-2022972614", new Object[]{this, list});
            } else {
                this.appVersionFilters = list;
            }
        }

        public final void setAvailableTime(@Nullable List<Time> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1682689352")) {
                iSurgeon.surgeon$dispatch("1682689352", new Object[]{this, list});
            } else {
                this.availableTime = list;
            }
        }

        public final void setBrandFilters(@Nullable List<Filter> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-180449126")) {
                iSurgeon.surgeon$dispatch("-180449126", new Object[]{this, list});
            } else {
                this.brandFilters = list;
            }
        }

        public final void setCpuFilters(@Nullable List<Filter> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1812883077")) {
                iSurgeon.surgeon$dispatch("-1812883077", new Object[]{this, list});
            } else {
                this.cpuFilters = list;
            }
        }

        public final void setDeviceFilters(@Nullable List<Filter> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1327759705")) {
                iSurgeon.surgeon$dispatch("1327759705", new Object[]{this, list});
            } else {
                this.deviceFilters = list;
            }
        }

        public final void setDeviceScoreFilters(@Nullable List<Filter> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "502631599")) {
                iSurgeon.surgeon$dispatch("502631599", new Object[]{this, list});
            } else {
                this.deviceScoreFilters = list;
            }
        }

        public final void setForceTactics(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1152065111")) {
                iSurgeon.surgeon$dispatch("1152065111", new Object[]{this, str});
            } else {
                this.forceTactics = str;
            }
        }

        public final void setMemFilters(@Nullable List<Filter> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "227323752")) {
                iSurgeon.surgeon$dispatch("227323752", new Object[]{this, list});
            } else {
                this.memFilters = list;
            }
        }

        public final void setOsFilters(@Nullable List<Filter> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1032529767")) {
                iSurgeon.surgeon$dispatch("1032529767", new Object[]{this, list});
            } else {
                this.osFilters = list;
            }
        }

        public final void setParamMap(@Nullable Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1837011689")) {
                iSurgeon.surgeon$dispatch("-1837011689", new Object[]{this, map});
            } else {
                this.paramMap = map;
            }
        }

        public final void setPercentFilters(@Nullable List<Filter> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1766101544")) {
                iSurgeon.surgeon$dispatch("-1766101544", new Object[]{this, list});
            } else {
                this.percentFilters = list;
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/aliexpress/android/downgrade/rule/BusinessRule$ScoreTacticsMappingFilter;", "Ljava/io/Serializable;", "()V", "high", InitSecurityBridge.BLANK_STRING, "getHigh", "()Ljava/lang/String;", "setHigh", "(Ljava/lang/String;)V", "low", "getLow", "setLow", "ae-android-downgrade_release"}, k = 1, mv = {1, 1, 16})
    public static final class ScoreTacticsMappingFilter implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JSONField(name = "high")
        @Nullable
        private String high;

        @JSONField(name = "low")
        @Nullable
        private String low;

        @Nullable
        public final String getHigh() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1384221614") ? (String) iSurgeon.surgeon$dispatch("-1384221614", new Object[]{this}) : this.high;
        }

        @Nullable
        public final String getLow() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1632712550") ? (String) iSurgeon.surgeon$dispatch("-1632712550", new Object[]{this}) : this.low;
        }

        public final void setHigh(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-253953844")) {
                iSurgeon.surgeon$dispatch("-253953844", new Object[]{this, str});
            } else {
                this.high = str;
            }
        }

        public final void setLow(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1950900708")) {
                iSurgeon.surgeon$dispatch("-1950900708", new Object[]{this, str});
            } else {
                this.low = str;
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/aliexpress/android/downgrade/rule/BusinessRule$Time;", "Ljava/io/Serializable;", "()V", "endTime", InitSecurityBridge.BLANK_STRING, "getEndTime", "()Ljava/lang/String;", "setEndTime", "(Ljava/lang/String;)V", "startTime", "getStartTime", "setStartTime", "ae-android-downgrade_release"}, k = 1, mv = {1, 1, 16})
    public static final class Time implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JSONField(name = "endTime")
        @Nullable
        private String endTime;

        @JSONField(name = "startTime")
        @Nullable
        private String startTime;

        @Nullable
        public final String getEndTime() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "306041240") ? (String) iSurgeon.surgeon$dispatch("306041240", new Object[]{this}) : this.endTime;
        }

        @Nullable
        public final String getStartTime() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "508713695") ? (String) iSurgeon.surgeon$dispatch("508713695", new Object[]{this}) : this.startTime;
        }

        public final void setEndTime(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-718909730")) {
                iSurgeon.surgeon$dispatch("-718909730", new Object[]{this, str});
            } else {
                this.endTime = str;
            }
        }

        public final void setStartTime(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "920017783")) {
                iSurgeon.surgeon$dispatch("920017783", new Object[]{this, str});
            } else {
                this.startTime = str;
            }
        }
    }

    @Nullable
    public final List<Rule> getBizDegradeFilters() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "673227436") ? (List) iSurgeon.surgeon$dispatch("673227436", new Object[]{this}) : this.bizDegradeFilters;
    }

    @Nullable
    public final String getBusinessRuleName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-69332816") ? (String) iSurgeon.surgeon$dispatch("-69332816", new Object[]{this}) : this.businessRuleName;
    }

    @Nullable
    public final List<ScoreTacticsMappingFilter> getScoreTacticsMappingFilters() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-80901498") ? (List) iSurgeon.surgeon$dispatch("-80901498", new Object[]{this}) : this.scoreTacticsMappingFilters;
    }

    public final void setBizDegradeFilters(@Nullable List<Rule> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "582574136")) {
            iSurgeon.surgeon$dispatch("582574136", new Object[]{this, list});
        } else {
            this.bizDegradeFilters = list;
        }
    }

    public final void setBusinessRuleName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "973855278")) {
            iSurgeon.surgeon$dispatch("973855278", new Object[]{this, str});
        } else {
            this.businessRuleName = str;
        }
    }

    public final void setScoreTacticsMappingFilters(@Nullable List<ScoreTacticsMappingFilter> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-88247546")) {
            iSurgeon.surgeon$dispatch("-88247546", new Object[]{this, list});
        } else {
            this.scoreTacticsMappingFilters = list;
        }
    }
}
