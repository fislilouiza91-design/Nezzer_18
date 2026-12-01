package com.aliexpress.component.astudio;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006%"}, d2 = {"Lcom/aliexpress/component/astudio/UpComingLiveVideo;", InitSecurityBridge.BLANK_STRING, "coverPicture", InitSecurityBridge.BLANK_STRING, "fileId", "ldPlayUrl", "liveId", "originPlayUrl", "sdPlayUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCoverPicture", "()Ljava/lang/String;", "setCoverPicture", "(Ljava/lang/String;)V", "getFileId", "setFileId", "getLdPlayUrl", "setLdPlayUrl", "getLiveId", "setLiveId", "getOriginPlayUrl", "setOriginPlayUrl", "getSdPlayUrl", "setSdPlayUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "component-a_studio_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class UpComingLiveVideo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String coverPicture;

    @Nullable
    private String fileId;

    @Nullable
    private String ldPlayUrl;

    @Nullable
    private String liveId;

    @Nullable
    private String originPlayUrl;

    @Nullable
    private String sdPlayUrl;

    public UpComingLiveVideo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ UpComingLiveVideo copy$default(UpComingLiveVideo upComingLiveVideo, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = upComingLiveVideo.coverPicture;
        }
        if ((i & 2) != 0) {
            str2 = upComingLiveVideo.fileId;
        }
        if ((i & 4) != 0) {
            str3 = upComingLiveVideo.ldPlayUrl;
        }
        if ((i & 8) != 0) {
            str4 = upComingLiveVideo.liveId;
        }
        if ((i & 16) != 0) {
            str5 = upComingLiveVideo.originPlayUrl;
        }
        if ((i & 32) != 0) {
            str6 = upComingLiveVideo.sdPlayUrl;
        }
        String str7 = str5;
        String str8 = str6;
        return upComingLiveVideo.copy(str, str2, str3, str4, str7, str8);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1323295564") ? (String) iSurgeon.surgeon$dispatch("1323295564", new Object[]{this}) : this.coverPicture;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1534646477") ? (String) iSurgeon.surgeon$dispatch("1534646477", new Object[]{this}) : this.fileId;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1745997390") ? (String) iSurgeon.surgeon$dispatch("1745997390", new Object[]{this}) : this.ldPlayUrl;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1957348303") ? (String) iSurgeon.surgeon$dispatch("1957348303", new Object[]{this}) : this.liveId;
    }

    @Nullable
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2126268080") ? (String) iSurgeon.surgeon$dispatch("-2126268080", new Object[]{this}) : this.originPlayUrl;
    }

    @Nullable
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1914917167") ? (String) iSurgeon.surgeon$dispatch("-1914917167", new Object[]{this}) : this.sdPlayUrl;
    }

    @NotNull
    public final UpComingLiveVideo copy(@Nullable String coverPicture, @Nullable String fileId, @Nullable String ldPlayUrl, @Nullable String liveId, @Nullable String originPlayUrl, @Nullable String sdPlayUrl) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1029612996") ? (UpComingLiveVideo) iSurgeon.surgeon$dispatch("-1029612996", new Object[]{this, coverPicture, fileId, ldPlayUrl, liveId, originPlayUrl, sdPlayUrl}) : new UpComingLiveVideo(coverPicture, fileId, ldPlayUrl, liveId, originPlayUrl, sdPlayUrl);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1654529065")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1654529065", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof UpComingLiveVideo) {
                UpComingLiveVideo upComingLiveVideo = (UpComingLiveVideo) other;
                if (!i.a(this.coverPicture, upComingLiveVideo.coverPicture) || !i.a(this.fileId, upComingLiveVideo.fileId) || !i.a(this.ldPlayUrl, upComingLiveVideo.ldPlayUrl) || !i.a(this.liveId, upComingLiveVideo.liveId) || !i.a(this.originPlayUrl, upComingLiveVideo.originPlayUrl) || !i.a(this.sdPlayUrl, upComingLiveVideo.sdPlayUrl)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final String getCoverPicture() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1963662459") ? (String) iSurgeon.surgeon$dispatch("1963662459", new Object[]{this}) : this.coverPicture;
    }

    @Nullable
    public final String getFileId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "254828971") ? (String) iSurgeon.surgeon$dispatch("254828971", new Object[]{this}) : this.fileId;
    }

    @Nullable
    public final String getLdPlayUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "741301509") ? (String) iSurgeon.surgeon$dispatch("741301509", new Object[]{this}) : this.ldPlayUrl;
    }

    @Nullable
    public final String getLiveId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-229119717") ? (String) iSurgeon.surgeon$dispatch("-229119717", new Object[]{this}) : this.liveId;
    }

    @Nullable
    public final String getOriginPlayUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "618031895") ? (String) iSurgeon.surgeon$dispatch("618031895", new Object[]{this}) : this.originPlayUrl;
    }

    @Nullable
    public final String getSdPlayUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1298046092") ? (String) iSurgeon.surgeon$dispatch("1298046092", new Object[]{this}) : this.sdPlayUrl;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-187596320")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-187596320", new Object[]{this})).intValue();
        }
        String str = this.coverPicture;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.fileId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.ldPlayUrl;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.liveId;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.originPlayUrl;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.sdPlayUrl;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final void setCoverPicture(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1141875139")) {
            iSurgeon.surgeon$dispatch("1141875139", new Object[]{this, str});
        } else {
            this.coverPicture = str;
        }
    }

    public final void setFileId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2085328493")) {
            iSurgeon.surgeon$dispatch("-2085328493", new Object[]{this, str});
        } else {
            this.fileId = str;
        }
    }

    public final void setLdPlayUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-459694575")) {
            iSurgeon.surgeon$dispatch("-459694575", new Object[]{this, str});
        } else {
            this.ldPlayUrl = str;
        }
    }

    public final void setLiveId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "92131363")) {
            iSurgeon.surgeon$dispatch("92131363", new Object[]{this, str});
        } else {
            this.liveId = str;
        }
    }

    public final void setOriginPlayUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "110455871")) {
            iSurgeon.surgeon$dispatch("110455871", new Object[]{this, str});
        } else {
            this.originPlayUrl = str;
        }
    }

    public final void setSdPlayUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-380481686")) {
            iSurgeon.surgeon$dispatch("-380481686", new Object[]{this, str});
        } else {
            this.sdPlayUrl = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "862469668")) {
            return (String) iSurgeon.surgeon$dispatch("862469668", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("UpComingLiveVideo(coverPicture=");
        sb.append(this.coverPicture);
        sb.append(", fileId=");
        sb.append(this.fileId);
        sb.append(", ldPlayUrl=");
        sb.append(this.ldPlayUrl);
        sb.append(", liveId=");
        sb.append(this.liveId);
        sb.append(", originPlayUrl=");
        sb.append(this.originPlayUrl);
        sb.append(", sdPlayUrl=");
        return a0.b(sb, this.sdPlayUrl, ")");
    }

    public UpComingLiveVideo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.coverPicture = str;
        this.fileId = str2;
        this.ldPlayUrl = str3;
        this.liveId = str4;
        this.originPlayUrl = str5;
        this.sdPlayUrl = str6;
    }

    public /* synthetic */ UpComingLiveVideo(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }
}
