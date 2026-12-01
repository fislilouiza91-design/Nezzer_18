package com.aliexpress.android.globalhouyi.trigger;

import aa0.z0;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import aq0.a0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class BaseConfigItem implements Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final Parcelable.Creator<BaseConfigItem> CREATOR;
    public static final String TAG = "BaseConfigItem";
    private static final SimpleDateFormat sFormat;
    private static String sTimeZoneId;
    public String abGroupID;
    public String abModule;
    public String activityUuid;
    public boolean allShow;
    public String appVersions;
    public boolean appear;
    public String bizId;
    public String bizType;
    public String clientPreCheckType;
    public int closeOnTime;
    public String configVersion;
    public String debugInfo;
    public String disableDevice;
    public String[] disableDeviceArray;
    public String disableTime;
    public DisableTimeParam[] disableTimeConfigs;
    public boolean embed;
    public String embedToContainer;
    public boolean enableFullScreenInImmersive;
    public boolean enableHardwareAcceleration;
    public int enablePercent;
    public boolean enableSpecialViewTouchIntercept;
    public String endTime;
    private long endTimeStamp;
    public boolean enqueue;
    public String entityId;
    public boolean exclusive;
    public String extra;
    public boolean forcePopRespectingPriority;
    public boolean forceUpdateUT;
    public FrequencyConfigInfo freq;
    public GlobalExtension globalExtension;
    public String indexID;
    public String json;
    public String layerType;
    public String localCrowd;
    public double modalThreshold;
    public boolean oneTimePerDay;
    public String osVersions;
    public long pageFreqIntervalSecs;
    public PageInfo pageInfo;
    public String paramContains;
    public String params;
    public String popPreCheckParams;
    public String preCheckGroupId;
    public int priority;
    public String protocolCheck;
    public ProtocolCheck protocolCheckInfo;
    public String sceneId;
    public long sequence;
    public boolean showCloseBtn;
    public boolean skipGlobalIntervalControl;
    public int sourceType;
    public String startTime;
    private long startTimeStamp;
    public String templateParams;
    public TemplateParams templateParamsConfig;
    public int times;
    public String trackUuid;
    public String type;
    public String uri;
    public String[] uris;
    public String url;
    public String uuid;
    public int viewLoadDelayTime;

    public static class DisableTimeParam implements Serializable, Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<DisableTimeParam> CREATOR = new a();
        public String endTime;
        private long endTimeStamp;
        public String startTime;
        private long startTimeStamp;

        public class a implements Parcelable.Creator<DisableTimeParam> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.os.Parcelable.Creator
            public final DisableTimeParam createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2002933061") ? (DisableTimeParam) iSurgeon.surgeon$dispatch("2002933061", new Object[]{this, parcel}) : new DisableTimeParam(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final DisableTimeParam[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-221373700") ? (DisableTimeParam[]) iSurgeon.surgeon$dispatch("-221373700", new Object[]{this, Integer.valueOf(i12)}) : new DisableTimeParam[i12];
            }
        }

        public DisableTimeParam() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1931710131")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1931710131", new Object[]{this})).intValue();
            }
            return 0;
        }

        public long getEndTimeStamp() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1165926024")) {
                return ((Long) iSurgeon.surgeon$dispatch("1165926024", new Object[]{this})).longValue();
            }
            try {
                if (BaseConfigItem.isTimeZoneSame()) {
                    long j12 = this.endTimeStamp;
                    if (j12 > 0) {
                        return j12;
                    }
                }
                this.endTimeStamp = BaseConfigItem.parseTimeStringToTimeStamp(this.endTime);
            } catch (Throwable th2) {
                t30.f.h("BaseConfigItem.getEndTimeStamp.error.", th2);
            }
            return this.endTimeStamp;
        }

        public long getStartTimeStamp() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1643226865")) {
                return ((Long) iSurgeon.surgeon$dispatch("-1643226865", new Object[]{this})).longValue();
            }
            try {
                if (BaseConfigItem.isTimeZoneSame()) {
                    long j12 = this.startTimeStamp;
                    if (j12 > 0) {
                        return j12;
                    }
                }
                this.startTimeStamp = BaseConfigItem.parseTimeStringToTimeStamp(this.startTime);
            } catch (Throwable th2) {
                t30.f.h("BaseConfigItem.getStartTimeStamp.error.", th2);
            }
            return this.startTimeStamp;
        }

        public void parseDisableTimeParam() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-927948646")) {
                iSurgeon.surgeon$dispatch("-927948646", new Object[]{this});
            } else {
                this.startTimeStamp = BaseConfigItem.parseTimeStringToTimeStamp(this.startTime);
                this.endTimeStamp = BaseConfigItem.parseTimeStringToTimeStamp(this.endTime);
            }
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "976720504")) {
                iSurgeon.surgeon$dispatch("976720504", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeString(this.startTime);
            parcel.writeString(this.endTime);
            parcel.writeLong(this.startTimeStamp);
            parcel.writeLong(this.endTimeStamp);
        }

        public DisableTimeParam(Parcel parcel) {
            this.startTime = parcel.readString();
            this.endTime = parcel.readString();
            this.startTimeStamp = parcel.readLong();
            this.endTimeStamp = parcel.readLong();
        }
    }

    public static class FrequencyConfigInfo implements Serializable, Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<FrequencyConfigInfo> CREATOR = new a();
        public long freqEnableSection;
        public long freqFirstOffset;
        public long freqIntervalSecs;
        public int freqMaxCount;
        public long freqSecs;

        public class a implements Parcelable.Creator<FrequencyConfigInfo> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.os.Parcelable.Creator
            public final FrequencyConfigInfo createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1149240787") ? (FrequencyConfigInfo) iSurgeon.surgeon$dispatch("1149240787", new Object[]{this, parcel}) : new FrequencyConfigInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final FrequencyConfigInfo[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1441438896") ? (FrequencyConfigInfo[]) iSurgeon.surgeon$dispatch("1441438896", new Object[]{this, Integer.valueOf(i12)}) : new FrequencyConfigInfo[i12];
            }
        }

        public FrequencyConfigInfo() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1010041395")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1010041395", new Object[]{this})).intValue();
            }
            return 0;
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1739236883")) {
                return (String) iSurgeon.surgeon$dispatch("-1739236883", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("FrequencyConfigInfo{freqSecs=");
            sb2.append(this.freqSecs);
            sb2.append(", freqMaxCount=");
            sb2.append(this.freqMaxCount);
            sb2.append(", freqFirstOffset=");
            sb2.append(this.freqFirstOffset);
            sb2.append(", freqEnableSection=");
            sb2.append(this.freqEnableSection);
            sb2.append(", freqIntervalSecs=");
            return androidx.appcompat.view.menu.a.b(sb2, this.freqIntervalSecs, '}');
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2039743842")) {
                iSurgeon.surgeon$dispatch("-2039743842", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeLong(this.freqSecs);
            parcel.writeInt(this.freqMaxCount);
            parcel.writeLong(this.freqFirstOffset);
            parcel.writeLong(this.freqEnableSection);
            parcel.writeLong(this.freqIntervalSecs);
        }

        public FrequencyConfigInfo(Parcel parcel) {
            this.freqSecs = parcel.readLong();
            this.freqMaxCount = parcel.readInt();
            this.freqFirstOffset = parcel.readLong();
            this.freqEnableSection = parcel.readLong();
            this.freqIntervalSecs = parcel.readLong();
        }
    }

    public static class PageInfo implements Serializable, Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<PageInfo> CREATOR = new a();
        public String paramContains;
        public String uri;
        public String[] uris;
        public String uuid;

        public class a implements Parcelable.Creator<PageInfo> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.os.Parcelable.Creator
            public final PageInfo createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-634270533") ? (PageInfo) iSurgeon.surgeon$dispatch("-634270533", new Object[]{this, parcel}) : new PageInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final PageInfo[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1674662684") ? (PageInfo[]) iSurgeon.surgeon$dispatch("1674662684", new Object[]{this, Integer.valueOf(i12)}) : new PageInfo[i12];
            }
        }

        public PageInfo() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1077970094")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1077970094", new Object[]{this})).intValue();
            }
            return 0;
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "69468204")) {
                return (String) iSurgeon.surgeon$dispatch("69468204", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("{uri='");
            sb2.append(this.uri);
            sb2.append("', uris=");
            sb2.append(Arrays.toString(this.uris));
            sb2.append(", paramContains='");
            return a0.b(sb2, this.paramContains, "'}");
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "554430941")) {
                iSurgeon.surgeon$dispatch("554430941", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeString(this.uuid);
            parcel.writeString(this.uri);
            parcel.writeStringArray(this.uris);
            parcel.writeString(this.paramContains);
        }

        public PageInfo(Parcel parcel) {
            this.uuid = parcel.readString();
            this.uri = parcel.readString();
            this.uris = parcel.createStringArray();
            this.paramContains = parcel.readString();
        }
    }

    public static class ProtocolCheck implements Serializable, Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<ProtocolCheck> CREATOR = new a();
        public String paramContains;
        public String uri;
        public String[] uris;

        public class a implements Parcelable.Creator<ProtocolCheck> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.os.Parcelable.Creator
            public final ProtocolCheck createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-209584365") ? (ProtocolCheck) iSurgeon.surgeon$dispatch("-209584365", new Object[]{this, parcel}) : new ProtocolCheck(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final ProtocolCheck[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2132586456") ? (ProtocolCheck[]) iSurgeon.surgeon$dispatch("-2132586456", new Object[]{this, Integer.valueOf(i12)}) : new ProtocolCheck[i12];
            }
        }

        public ProtocolCheck() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "899628489")) {
                return ((Integer) iSurgeon.surgeon$dispatch("899628489", new Object[]{this})).intValue();
            }
            return 0;
        }

        public boolean isValid() {
            boolean z12;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-67273983")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-67273983", new Object[]{this})).booleanValue();
            }
            boolean zIsEmpty = TextUtils.isEmpty(this.uri);
            String[] strArr = this.uris;
            if (strArr != null && strArr.length > 0) {
                int length = strArr.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        z12 = false;
                        break;
                    }
                    if (!TextUtils.isEmpty(strArr[i12])) {
                        z12 = true;
                        break;
                    }
                    i12++;
                }
            } else {
                z12 = false;
                break;
            }
            return !zIsEmpty || z12;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-80137694")) {
                iSurgeon.surgeon$dispatch("-80137694", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeString(this.uri);
            parcel.writeStringArray(this.uris);
            parcel.writeString(this.paramContains);
        }

        public ProtocolCheck(Parcel parcel) {
            this.uri = parcel.readString();
            this.uris = parcel.createStringArray();
            this.paramContains = parcel.readString();
        }
    }

    public static class TemplateParams implements Serializable, Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<TemplateParams> CREATOR = new a();
        public String configUrl;
        public String pageVer;
        public List<String> precache;
        public List<String> prefetch;
        public List<String> preload;
        public TemplateResParams res;
        public String templateId;

        public class a implements Parcelable.Creator<TemplateParams> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.os.Parcelable.Creator
            public final TemplateParams createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-966214091") ? (TemplateParams) iSurgeon.surgeon$dispatch("-966214091", new Object[]{this, parcel}) : new TemplateParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final TemplateParams[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1888285188") ? (TemplateParams[]) iSurgeon.surgeon$dispatch("-1888285188", new Object[]{this, Integer.valueOf(i12)}) : new TemplateParams[i12];
            }
        }

        public TemplateParams() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2089411829")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-2089411829", new Object[]{this})).intValue();
            }
            return 0;
        }

        public boolean isConfigInfoValid() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1363742767")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1363742767", new Object[]{this})).booleanValue();
            }
            return (TextUtils.isEmpty(this.templateId) || TextUtils.isEmpty(this.configUrl)) ? false : true;
        }

        public boolean isPageInfoValid() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "32390268")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("32390268", new Object[]{this})).booleanValue();
            }
            return (TextUtils.isEmpty(this.templateId) || TextUtils.isEmpty(this.pageVer)) ? false : true;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-235650784")) {
                iSurgeon.surgeon$dispatch("-235650784", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeString(this.templateId);
            parcel.writeString(this.pageVer);
            parcel.writeString(this.configUrl);
            parcel.writeParcelable(this.res, i12);
            parcel.writeStringList(this.precache);
            parcel.writeStringList(this.preload);
            parcel.writeStringList(this.prefetch);
        }

        public TemplateParams(Parcel parcel) {
            this.templateId = parcel.readString();
            this.pageVer = parcel.readString();
            this.configUrl = parcel.readString();
            this.res = (TemplateResParams) parcel.readParcelable(TemplateResParams.class.getClassLoader());
            this.precache = parcel.createStringArrayList();
            this.preload = parcel.createStringArrayList();
            this.prefetch = parcel.createStringArrayList();
        }
    }

    public static class TemplateResParams implements Serializable, Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<TemplateResParams> CREATOR = new a();
        public List<String> images;
        public List<String> videos;

        public class a implements Parcelable.Creator<TemplateResParams> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.os.Parcelable.Creator
            public final TemplateResParams createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1203458797") ? (TemplateResParams) iSurgeon.surgeon$dispatch("-1203458797", new Object[]{this, parcel}) : new TemplateResParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final TemplateResParams[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2130938864") ? (TemplateResParams[]) iSurgeon.surgeon$dispatch("2130938864", new Object[]{this, Integer.valueOf(i12)}) : new TemplateResParams[i12];
            }
        }

        public TemplateResParams() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1462694355")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1462694355", new Object[]{this})).intValue();
            }
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2132953538")) {
                iSurgeon.surgeon$dispatch("-2132953538", new Object[]{this, parcel, Integer.valueOf(i12)});
            } else {
                parcel.writeStringList(this.images);
                parcel.writeStringList(this.videos);
            }
        }

        public TemplateResParams(Parcel parcel) {
            this.images = parcel.createStringArrayList();
            this.videos = parcel.createStringArrayList();
        }
    }

    public class a implements Parcelable.Creator<BaseConfigItem> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Parcelable.Creator
        public final BaseConfigItem createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2013413715") ? (BaseConfigItem) iSurgeon.surgeon$dispatch("2013413715", new Object[]{this, parcel}) : new BaseConfigItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final BaseConfigItem[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1324682816") ? (BaseConfigItem[]) iSurgeon.surgeon$dispatch("1324682816", new Object[]{this, Integer.valueOf(i12)}) : new BaseConfigItem[i12];
        }
    }

    static {
        Locale locale = Locale.CHINA;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        sFormat = simpleDateFormat;
        sTimeZoneId = "";
        simpleDateFormat.setCalendar(new GregorianCalendar(TimeZone.getTimeZone("GMT+8"), locale));
        CREATOR = new a();
    }

    public BaseConfigItem() {
        this.uuid = "Undefined";
        this.enablePercent = 1000;
        this.modalThreshold = 0.8d;
        this.startTimeStamp = 0L;
        this.endTimeStamp = 0L;
        this.sourceType = 0;
        this.activityUuid = "Undefined";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isTimeZoneSame() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1913125438")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1913125438", new Object[0])).booleanValue();
        }
        String strN = PopLayer.m().n();
        return TextUtils.isEmpty(strN) || strN.equals(sTimeZoneId);
    }

    private void parseDisableDevice() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "547083388")) {
            iSurgeon.surgeon$dispatch("547083388", new Object[]{this});
            return;
        }
        try {
            if (this.disableDeviceArray != null || TextUtils.isEmpty(this.disableDevice)) {
                return;
            }
            List array = JSON.parseArray(this.disableDevice, String.class);
            this.disableDeviceArray = (String[]) array.toArray(new String[array.size()]);
        } catch (Throwable th2) {
            t30.f.h("BaseConfigItem.parseDisableDevice.error.", th2);
        }
    }

    private void parseDisableTimeParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "304658559")) {
            iSurgeon.surgeon$dispatch("304658559", new Object[]{this});
            return;
        }
        if (this.disableTimeConfigs != null || TextUtils.isEmpty(this.disableTime)) {
            return;
        }
        try {
            List array = JSON.parseArray(this.disableTime, DisableTimeParam.class);
            DisableTimeParam[] disableTimeParamArr = (DisableTimeParam[]) array.toArray(new DisableTimeParam[array.size()]);
            this.disableTimeConfigs = disableTimeParamArr;
            for (DisableTimeParam disableTimeParam : disableTimeParamArr) {
                disableTimeParam.parseDisableTimeParam();
            }
        } catch (Throwable th2) {
            t30.f.b("BaseConfigItem.parseDisableTimeParams.error:currentIndexId:" + this.indexID);
            t30.j.b("BaseConfigItem.parseDisableTimeParams.error", th2);
        }
    }

    private void parseTemplateParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-174780336")) {
            iSurgeon.surgeon$dispatch("-174780336", new Object[]{this});
            return;
        }
        if (this.templateParamsConfig != null || TextUtils.isEmpty(this.templateParams)) {
            return;
        }
        try {
            this.templateParamsConfig = (TemplateParams) JSON.parseObject(this.templateParams, TemplateParams.class);
        } catch (Throwable th2) {
            t30.f.b("BaseConfigItem.parseTemplateParams.error:currentIndexId:" + this.indexID);
            t30.j.b("BaseConfigItem.parseTemplateParams.error", th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long parseTimeStringToTimeStamp(String str) {
        long time;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-629365157")) {
            return ((Long) iSurgeon.surgeon$dispatch("-629365157", new Object[]{str})).longValue();
        }
        if (TextUtils.isEmpty(str)) {
            return Long.MAX_VALUE;
        }
        try {
            SimpleDateFormat simpleDateFormat = sFormat;
            synchronized (simpleDateFormat) {
                try {
                    updateTimeZone();
                    time = simpleDateFormat.parse(str).getTime();
                } catch (NumberFormatException e12) {
                    t30.j.b("parseTimeStringToTimeStamp_error", e12);
                    return Long.MAX_VALUE;
                }
            }
            return time;
        } catch (ParseException unused) {
            return Long.parseLong(str);
        }
    }

    private static void updateTimeZone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2072338043")) {
            iSurgeon.surgeon$dispatch("-2072338043", new Object[0]);
            return;
        }
        try {
            String strN = PopLayer.m().n();
            if (TextUtils.isEmpty(strN)) {
                return;
            }
            sFormat.setTimeZone(TimeZone.getTimeZone(strN));
            sTimeZoneId = strN;
        } catch (Throwable th2) {
            t30.f.h("updateTimeZone error", th2);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1688868629")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1688868629", new Object[]{this})).intValue();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-736217976")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-736217976", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return ((BaseConfigItem) obj).uuid.equals(this.uuid);
        }
        return false;
    }

    public long getEndTimeStamp() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-88833562")) {
            return ((Long) iSurgeon.surgeon$dispatch("-88833562", new Object[]{this})).longValue();
        }
        try {
            if (isTimeZoneSame()) {
                long j12 = this.endTimeStamp;
                if (j12 > 0) {
                    return j12;
                }
            }
            this.endTimeStamp = parseTimeStringToTimeStamp(this.endTime);
        } catch (Throwable th2) {
            t30.f.h("BaseConfigItem.getEndTimeStamp.error.", th2);
        }
        return this.endTimeStamp;
    }

    public long getStartTimeStamp() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-581378835")) {
            return ((Long) iSurgeon.surgeon$dispatch("-581378835", new Object[]{this})).longValue();
        }
        try {
            if (isTimeZoneSame()) {
                long j12 = this.startTimeStamp;
                if (j12 > 0) {
                    return j12;
                }
            }
            this.startTimeStamp = parseTimeStringToTimeStamp(this.startTime);
        } catch (Throwable th2) {
            t30.f.h("BaseConfigItem.getStartTimeStamp.error.", th2);
        }
        return this.startTimeStamp;
    }

    public boolean isIncremental() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1534274153")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1534274153", new Object[]{this})).booleanValue();
        }
        return this.sourceType == 1;
    }

    public void parseConfigParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1194794312")) {
            iSurgeon.surgeon$dispatch("1194794312", new Object[]{this});
            return;
        }
        parseDisableDevice();
        parseProtocolCheck();
        parseTemplateParams();
        parseDisableTimeParams();
    }

    public void parseProtocolCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782651722")) {
            iSurgeon.surgeon$dispatch("782651722", new Object[]{this});
            return;
        }
        if (this.protocolCheckInfo != null) {
            return;
        }
        this.protocolCheckInfo = new ProtocolCheck();
        try {
            JSONObject object = JSON.parseObject(this.protocolCheck);
            if (object == null) {
                return;
            }
            this.protocolCheckInfo.uri = object.getString("uri");
            String string = object.getString("uris");
            if (!TextUtils.isEmpty(string)) {
                List array = JSON.parseArray(string, String.class);
                this.protocolCheckInfo.uris = (String[]) array.toArray(new String[array.size()]);
            }
            this.protocolCheckInfo.paramContains = object.getString("paramContains");
        } catch (Throwable th2) {
            t30.f.b("BaseConfigItem.parseProtocolCheck.error:currentIndexId:" + this.indexID);
            t30.j.b("BaseConfigItem.parseProtocolCheck.error", th2);
        }
    }

    public void parseTimeStamps() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675948781")) {
            iSurgeon.surgeon$dispatch("-1675948781", new Object[]{this});
        } else {
            this.startTimeStamp = parseTimeStringToTimeStamp(this.startTime);
            this.endTimeStamp = parseTimeStringToTimeStamp(this.endTime);
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-236244571")) {
            return (String) iSurgeon.surgeon$dispatch("-236244571", new Object[]{this});
        }
        if (!TextUtils.isEmpty(this.json)) {
            return this.json;
        }
        StringBuilder sb2 = new StringBuilder("{appear=");
        sb2.append(this.appear);
        sb2.append(", startTime='");
        sb2.append(this.startTime);
        sb2.append("', endTime='");
        sb2.append(this.endTime);
        sb2.append("', enablePercent=");
        sb2.append(this.enablePercent);
        sb2.append(", appVersions='");
        sb2.append(this.appVersions);
        sb2.append("', osVersions='");
        sb2.append(this.osVersions);
        sb2.append("', disableDevice='");
        sb2.append(this.disableDevice);
        sb2.append("', protocolCheck='");
        sb2.append(this.protocolCheck);
        sb2.append("', uuid='");
        sb2.append(this.uuid);
        sb2.append("', times=");
        sb2.append(this.times);
        sb2.append(", embed=");
        sb2.append(this.embed);
        sb2.append(", modalThreshold=");
        sb2.append(this.modalThreshold);
        sb2.append(", showCloseBtn=");
        sb2.append(this.showCloseBtn);
        sb2.append(", layerType='");
        sb2.append(this.layerType);
        sb2.append("', type='");
        sb2.append(this.type);
        sb2.append("', params='");
        sb2.append(this.params);
        sb2.append("', priority=");
        sb2.append(this.priority);
        sb2.append(", enqueue=");
        sb2.append(this.enqueue);
        sb2.append(", bizType='");
        sb2.append(this.bizType);
        sb2.append("', forcePopRespectingPriority=");
        sb2.append(this.forcePopRespectingPriority);
        sb2.append(", allShow=");
        sb2.append(this.allShow);
        sb2.append(", popPreCheckParams='");
        sb2.append(this.popPreCheckParams);
        sb2.append("', localCrowd='");
        sb2.append(this.localCrowd);
        sb2.append("', freq='");
        sb2.append(this.freq);
        sb2.append("', templateParams='");
        sb2.append(this.templateParams);
        sb2.append("', enableSpecialViewTouchIntercept=");
        sb2.append(this.enableSpecialViewTouchIntercept);
        sb2.append(", enableFullScreenInImmersive=");
        sb2.append(this.enableFullScreenInImmersive);
        sb2.append(", abModule=");
        sb2.append(this.abModule);
        sb2.append(", debugInfo='");
        sb2.append(this.debugInfo);
        sb2.append("', extra=");
        sb2.append(this.extra);
        sb2.append(", embedToContainer=");
        return z0.b(sb2, this.embedToContainer, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2056611242")) {
            iSurgeon.surgeon$dispatch("-2056611242", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        parcel.writeString(this.uuid);
        parcel.writeByte(this.appear ? (byte) 1 : (byte) 0);
        parcel.writeString(this.startTime);
        parcel.writeString(this.endTime);
        parcel.writeInt(this.times);
        parcel.writeParcelable(this.freq, i12);
        parcel.writeLong(this.pageFreqIntervalSecs);
        parcel.writeByte(this.allShow ? (byte) 1 : (byte) 0);
        parcel.writeString(this.protocolCheck);
        parcel.writeParcelable(this.protocolCheckInfo, i12);
        parcel.writeByte(this.embed ? (byte) 1 : (byte) 0);
        parcel.writeString(this.appVersions);
        parcel.writeString(this.osVersions);
        parcel.writeInt(this.enablePercent);
        parcel.writeString(this.disableDevice);
        parcel.writeStringArray(this.disableDeviceArray);
        parcel.writeDouble(this.modalThreshold);
        parcel.writeByte(this.showCloseBtn ? (byte) 1 : (byte) 0);
        parcel.writeString(this.layerType);
        parcel.writeString(this.type);
        parcel.writeString(this.params);
        parcel.writeString(this.url);
        parcel.writeByte(this.enableHardwareAcceleration ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.priority);
        parcel.writeByte(this.enqueue ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.forcePopRespectingPriority ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.exclusive ? (byte) 1 : (byte) 0);
        parcel.writeString(this.preCheckGroupId);
        parcel.writeString(this.popPreCheckParams);
        parcel.writeString(this.localCrowd);
        parcel.writeByte(this.enableSpecialViewTouchIntercept ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableFullScreenInImmersive ? (byte) 1 : (byte) 0);
        parcel.writeString(this.bizType);
        parcel.writeByte(this.forceUpdateUT ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.pageInfo, i12);
        parcel.writeString(this.debugInfo);
        parcel.writeString(this.extra);
        parcel.writeString(this.json);
        parcel.writeString(this.entityId);
        parcel.writeString(this.indexID);
        parcel.writeLong(this.startTimeStamp);
        parcel.writeLong(this.endTimeStamp);
        parcel.writeString(this.sceneId);
        parcel.writeString(this.bizId);
        parcel.writeString(this.trackUuid);
        parcel.writeLong(this.sequence);
        parcel.writeString(this.configVersion);
        parcel.writeString(this.abModule);
        parcel.writeString(this.abGroupID);
        parcel.writeString(this.uri);
        parcel.writeStringArray(this.uris);
        parcel.writeString(this.paramContains);
        parcel.writeString(this.templateParams);
        parcel.writeParcelable(this.templateParamsConfig, i12);
        parcel.writeString(this.disableTime);
        parcel.writeTypedArray(this.disableTimeConfigs, i12);
        parcel.writeInt(this.closeOnTime);
        parcel.writeInt(this.viewLoadDelayTime);
        parcel.writeInt(this.sourceType);
        parcel.writeString(this.activityUuid);
        parcel.writeString(this.embedToContainer);
    }

    public static class GlobalExtension implements Serializable, Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        public static final Parcelable.Creator<GlobalExtension> CREATOR = new a();
        public static final int FATIGUE_CONSUME_TYPE_CLOSE = 2;
        public static final int FATIGUE_CONSUME_TYPE_SHOW = 1;
        public String extBizParams;
        public int fatigueConsumeType;
        public String interactionType;

        public class a implements Parcelable.Creator<GlobalExtension> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.os.Parcelable.Creator
            public final GlobalExtension createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-777896365") ? (GlobalExtension) iSurgeon.surgeon$dispatch("-777896365", new Object[]{this, parcel}) : new GlobalExtension(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final GlobalExtension[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1408295920") ? (GlobalExtension[]) iSurgeon.surgeon$dispatch("-1408295920", new Object[]{this, Integer.valueOf(i12)}) : new GlobalExtension[i12];
            }
        }

        public GlobalExtension() {
            this.fatigueConsumeType = 1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "804472061")) {
                return ((Integer) iSurgeon.surgeon$dispatch("804472061", new Object[]{this})).intValue();
            }
            return 0;
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "338897085")) {
                return (String) iSurgeon.surgeon$dispatch("338897085", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("GlobalExtension{interactionType='");
            sb2.append(this.interactionType);
            sb2.append("'fatigueConsumeType='");
            sb2.append(this.fatigueConsumeType);
            sb2.append("', extBizParams='");
            return a0.b(sb2, this.extBizParams, "'}");
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1580595566")) {
                iSurgeon.surgeon$dispatch("1580595566", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeString(this.interactionType);
            parcel.writeString(this.extBizParams);
            parcel.writeInt(this.fatigueConsumeType);
        }

        public GlobalExtension(Parcel parcel) {
            this.fatigueConsumeType = 1;
            this.interactionType = parcel.readString();
            this.extBizParams = parcel.readString();
            this.fatigueConsumeType = parcel.readInt();
        }
    }

    public BaseConfigItem(Parcel parcel) {
        this.uuid = "Undefined";
        this.enablePercent = 1000;
        this.modalThreshold = 0.8d;
        this.startTimeStamp = 0L;
        this.endTimeStamp = 0L;
        this.sourceType = 0;
        this.activityUuid = "Undefined";
        this.uuid = parcel.readString();
        this.appear = parcel.readByte() != 0;
        this.startTime = parcel.readString();
        this.endTime = parcel.readString();
        this.times = parcel.readInt();
        this.freq = (FrequencyConfigInfo) parcel.readParcelable(FrequencyConfigInfo.class.getClassLoader());
        this.pageFreqIntervalSecs = parcel.readLong();
        this.allShow = parcel.readByte() != 0;
        this.protocolCheck = parcel.readString();
        this.protocolCheckInfo = (ProtocolCheck) parcel.readParcelable(ProtocolCheck.class.getClassLoader());
        this.embed = parcel.readByte() != 0;
        this.appVersions = parcel.readString();
        this.osVersions = parcel.readString();
        this.enablePercent = parcel.readInt();
        this.disableDevice = parcel.readString();
        this.disableDeviceArray = parcel.createStringArray();
        this.modalThreshold = parcel.readDouble();
        this.showCloseBtn = parcel.readByte() != 0;
        this.layerType = parcel.readString();
        this.type = parcel.readString();
        this.params = parcel.readString();
        this.url = parcel.readString();
        this.enableHardwareAcceleration = parcel.readByte() != 0;
        this.priority = parcel.readInt();
        this.enqueue = parcel.readByte() != 0;
        this.forcePopRespectingPriority = parcel.readByte() != 0;
        this.exclusive = parcel.readByte() != 0;
        this.preCheckGroupId = parcel.readString();
        this.popPreCheckParams = parcel.readString();
        this.localCrowd = parcel.readString();
        this.enableSpecialViewTouchIntercept = parcel.readByte() != 0;
        this.enableFullScreenInImmersive = parcel.readByte() != 0;
        this.bizType = parcel.readString();
        this.forceUpdateUT = parcel.readByte() != 0;
        this.pageInfo = (PageInfo) parcel.readParcelable(PageInfo.class.getClassLoader());
        this.debugInfo = parcel.readString();
        this.extra = parcel.readString();
        this.json = parcel.readString();
        this.entityId = parcel.readString();
        this.indexID = parcel.readString();
        this.startTimeStamp = parcel.readLong();
        this.endTimeStamp = parcel.readLong();
        this.sceneId = parcel.readString();
        this.bizId = parcel.readString();
        this.trackUuid = parcel.readString();
        this.sequence = parcel.readLong();
        this.configVersion = parcel.readString();
        this.abModule = parcel.readString();
        this.abGroupID = parcel.readString();
        this.uri = parcel.readString();
        this.uris = parcel.createStringArray();
        this.paramContains = parcel.readString();
        this.templateParams = parcel.readString();
        this.templateParamsConfig = (TemplateParams) parcel.readParcelable(TemplateParams.class.getClassLoader());
        this.disableTime = parcel.readString();
        this.disableTimeConfigs = (DisableTimeParam[]) parcel.createTypedArray(DisableTimeParam.CREATOR);
        this.closeOnTime = parcel.readInt();
        this.viewLoadDelayTime = parcel.readInt();
        this.sourceType = parcel.readInt();
        this.activityUuid = parcel.readString();
        this.embedToContainer = parcel.readString();
    }
}
