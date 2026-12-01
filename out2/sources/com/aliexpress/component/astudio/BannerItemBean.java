package com.aliexpress.component.astudio;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 _2\u00020\u0001:\u0001_Bé\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jí\u0001\u0010X\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001J\u0013\u0010Y\u001a\u00020Z2\b\u0010[\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\\\u001a\u00020]HÖ\u0001J\t\u0010^\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001cR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u0010\u001cR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001a\"\u0004\b8\u0010\u001cR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001a\"\u0004\b:\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001a\"\u0004\b<\u0010\u001cR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001a\"\u0004\b>\u0010\u001cR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u001a\"\u0004\bD\u0010\u001c¨\u0006`"}, d2 = {"Lcom/aliexpress/component/astudio/BannerItemBean;", InitSecurityBridge.BLANK_STRING, "mainPicHeight", InitSecurityBridge.BLANK_STRING, "product", "Lcom/aliexpress/component/astudio/Product;", "likeCount", "title", "liveId", "subscribed", "pullStreamUrl", "hostSubscribed", "startTime", "endTime", "viewCount", "mainPicWidth", "targetUrl", "pos", TrackConst.TRACK, "coverName", "desc", INoCaptchaComponent.status, "upComingLiveVideo", "Lcom/aliexpress/component/astudio/UpComingLiveVideo;", "(Ljava/lang/String;Lcom/aliexpress/component/astudio/Product;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/component/astudio/UpComingLiveVideo;)V", "getCoverName", "()Ljava/lang/String;", "setCoverName", "(Ljava/lang/String;)V", "getDesc", "setDesc", "getEndTime", "setEndTime", "getHostSubscribed", "setHostSubscribed", "getLikeCount", "setLikeCount", "getLiveId", "setLiveId", "getMainPicHeight", "setMainPicHeight", "getMainPicWidth", "setMainPicWidth", "getPos", "setPos", "getProduct", "()Lcom/aliexpress/component/astudio/Product;", "setProduct", "(Lcom/aliexpress/component/astudio/Product;)V", "getPullStreamUrl", "setPullStreamUrl", "getStartTime", "setStartTime", "getStatus", "setStatus", "getSubscribed", "setSubscribed", "getTargetUrl", "setTargetUrl", "getTitle", "setTitle", "getTrack", "setTrack", "getUpComingLiveVideo", "()Lcom/aliexpress/component/astudio/UpComingLiveVideo;", "setUpComingLiveVideo", "(Lcom/aliexpress/component/astudio/UpComingLiveVideo;)V", "getViewCount", "setViewCount", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "Companion", "component-a_studio_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class BannerItemBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String LIVE_STATUS_LIVING = "17";

    @Nullable
    private String coverName;

    @Nullable
    private String desc;

    @Nullable
    private String endTime;

    @Nullable
    private String hostSubscribed;

    @Nullable
    private String likeCount;

    @Nullable
    private String liveId;

    @Nullable
    private String mainPicHeight;

    @Nullable
    private String mainPicWidth;

    @Nullable
    private String pos;

    @Nullable
    private Product product;

    @Nullable
    private String pullStreamUrl;

    @Nullable
    private String startTime;

    @Nullable
    private String status;

    @Nullable
    private String subscribed;

    @Nullable
    private String targetUrl;

    @Nullable
    private String title;

    @Nullable
    private String track;

    @Nullable
    private UpComingLiveVideo upComingLiveVideo;

    @Nullable
    private String viewCount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String LIVE_STATUS_PRELIVE = "16";

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/component/astudio/BannerItemBean$Companion;", InitSecurityBridge.BLANK_STRING, "()V", "LIVE_STATUS_LIVING", InitSecurityBridge.BLANK_STRING, "LIVE_STATUS_PRELIVE", "getLIVE_STATUS_PRELIVE", "()Ljava/lang/String;", "component-a_studio_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        private Companion() {
        }

        @NotNull
        public final String getLIVE_STATUS_PRELIVE() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-619930007") ? (String) iSurgeon.surgeon$dispatch("-619930007", new Object[]{this}) : BannerItemBean.LIVE_STATUS_PRELIVE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BannerItemBean() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
    }

    public static /* synthetic */ BannerItemBean copy$default(BannerItemBean bannerItemBean, String str, Product product, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, UpComingLiveVideo upComingLiveVideo, int i, Object obj) {
        UpComingLiveVideo upComingLiveVideo2;
        String str18;
        String str19 = (i & 1) != 0 ? bannerItemBean.mainPicHeight : str;
        Product product2 = (i & 2) != 0 ? bannerItemBean.product : product;
        String str20 = (i & 4) != 0 ? bannerItemBean.likeCount : str2;
        String str21 = (i & 8) != 0 ? bannerItemBean.title : str3;
        String str22 = (i & 16) != 0 ? bannerItemBean.liveId : str4;
        String str23 = (i & 32) != 0 ? bannerItemBean.subscribed : str5;
        String str24 = (i & 64) != 0 ? bannerItemBean.pullStreamUrl : str6;
        String str25 = (i & 128) != 0 ? bannerItemBean.hostSubscribed : str7;
        String str26 = (i & 256) != 0 ? bannerItemBean.startTime : str8;
        String str27 = (i & 512) != 0 ? bannerItemBean.endTime : str9;
        String str28 = (i & 1024) != 0 ? bannerItemBean.viewCount : str10;
        String str29 = (i & 2048) != 0 ? bannerItemBean.mainPicWidth : str11;
        String str30 = (i & 4096) != 0 ? bannerItemBean.targetUrl : str12;
        String str31 = (i & 8192) != 0 ? bannerItemBean.pos : str13;
        String str32 = str19;
        String str33 = (i & 16384) != 0 ? bannerItemBean.track : str14;
        String str34 = (i & 32768) != 0 ? bannerItemBean.coverName : str15;
        String str35 = (i & 65536) != 0 ? bannerItemBean.desc : str16;
        String str36 = (i & 131072) != 0 ? bannerItemBean.status : str17;
        if ((i & 262144) != 0) {
            str18 = str36;
            upComingLiveVideo2 = bannerItemBean.upComingLiveVideo;
        } else {
            upComingLiveVideo2 = upComingLiveVideo;
            str18 = str36;
        }
        return bannerItemBean.copy(str32, product2, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str33, str34, str35, str18, upComingLiveVideo2);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-946076618") ? (String) iSurgeon.surgeon$dispatch("-946076618", new Object[]{this}) : this.mainPicHeight;
    }

    @Nullable
    public final String component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-162630416") ? (String) iSurgeon.surgeon$dispatch("-162630416", new Object[]{this}) : this.endTime;
    }

    @Nullable
    public final String component11() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "48720497") ? (String) iSurgeon.surgeon$dispatch("48720497", new Object[]{this}) : this.viewCount;
    }

    @Nullable
    public final String component12() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "260071410") ? (String) iSurgeon.surgeon$dispatch("260071410", new Object[]{this}) : this.mainPicWidth;
    }

    @Nullable
    public final String component13() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "471422323") ? (String) iSurgeon.surgeon$dispatch("471422323", new Object[]{this}) : this.targetUrl;
    }

    @Nullable
    public final String component14() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "682773236") ? (String) iSurgeon.surgeon$dispatch("682773236", new Object[]{this}) : this.pos;
    }

    @Nullable
    public final String component15() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "894124149") ? (String) iSurgeon.surgeon$dispatch("894124149", new Object[]{this}) : this.track;
    }

    @Nullable
    public final String component16() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1105475062") ? (String) iSurgeon.surgeon$dispatch("1105475062", new Object[]{this}) : this.coverName;
    }

    @Nullable
    public final String component17() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1316825975") ? (String) iSurgeon.surgeon$dispatch("1316825975", new Object[]{this}) : this.desc;
    }

    @Nullable
    public final String component18() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1528176888") ? (String) iSurgeon.surgeon$dispatch("1528176888", new Object[]{this}) : this.status;
    }

    @Nullable
    public final UpComingLiveVideo component19() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "682749124") ? (UpComingLiveVideo) iSurgeon.surgeon$dispatch("682749124", new Object[]{this}) : this.upComingLiveVideo;
    }

    @Nullable
    public final Product component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1157483354") ? (Product) iSurgeon.surgeon$dispatch("-1157483354", new Object[]{this}) : this.product;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-523374792") ? (String) iSurgeon.surgeon$dispatch("-523374792", new Object[]{this}) : this.likeCount;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-312023879") ? (String) iSurgeon.surgeon$dispatch("-312023879", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-100672966") ? (String) iSurgeon.surgeon$dispatch("-100672966", new Object[]{this}) : this.liveId;
    }

    @Nullable
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "110677947") ? (String) iSurgeon.surgeon$dispatch("110677947", new Object[]{this}) : this.subscribed;
    }

    @Nullable
    public final String component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "322028860") ? (String) iSurgeon.surgeon$dispatch("322028860", new Object[]{this}) : this.pullStreamUrl;
    }

    @Nullable
    public final String component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "533379773") ? (String) iSurgeon.surgeon$dispatch("533379773", new Object[]{this}) : this.hostSubscribed;
    }

    @Nullable
    public final String component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "744730686") ? (String) iSurgeon.surgeon$dispatch("744730686", new Object[]{this}) : this.startTime;
    }

    @NotNull
    public final BannerItemBean copy(@Nullable String mainPicHeight, @Nullable Product product, @Nullable String likeCount, @Nullable String title, @Nullable String liveId, @Nullable String subscribed, @Nullable String pullStreamUrl, @Nullable String hostSubscribed, @Nullable String startTime, @Nullable String endTime, @Nullable String viewCount, @Nullable String mainPicWidth, @Nullable String targetUrl, @Nullable String pos, @Nullable String track, @Nullable String coverName, @Nullable String desc, @Nullable String status, @Nullable UpComingLiveVideo upComingLiveVideo) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-538343798") ? (BannerItemBean) iSurgeon.surgeon$dispatch("-538343798", new Object[]{this, mainPicHeight, product, likeCount, title, liveId, subscribed, pullStreamUrl, hostSubscribed, startTime, endTime, viewCount, mainPicWidth, targetUrl, pos, track, coverName, desc, status, upComingLiveVideo}) : new BannerItemBean(mainPicHeight, product, likeCount, title, liveId, subscribed, pullStreamUrl, hostSubscribed, startTime, endTime, viewCount, mainPicWidth, targetUrl, pos, track, coverName, desc, status, upComingLiveVideo);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "474854271")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("474854271", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof BannerItemBean) {
                BannerItemBean bannerItemBean = (BannerItemBean) other;
                if (!i.a(this.mainPicHeight, bannerItemBean.mainPicHeight) || !i.a(this.product, bannerItemBean.product) || !i.a(this.likeCount, bannerItemBean.likeCount) || !i.a(this.title, bannerItemBean.title) || !i.a(this.liveId, bannerItemBean.liveId) || !i.a(this.subscribed, bannerItemBean.subscribed) || !i.a(this.pullStreamUrl, bannerItemBean.pullStreamUrl) || !i.a(this.hostSubscribed, bannerItemBean.hostSubscribed) || !i.a(this.startTime, bannerItemBean.startTime) || !i.a(this.endTime, bannerItemBean.endTime) || !i.a(this.viewCount, bannerItemBean.viewCount) || !i.a(this.mainPicWidth, bannerItemBean.mainPicWidth) || !i.a(this.targetUrl, bannerItemBean.targetUrl) || !i.a(this.pos, bannerItemBean.pos) || !i.a(this.track, bannerItemBean.track) || !i.a(this.coverName, bannerItemBean.coverName) || !i.a(this.desc, bannerItemBean.desc) || !i.a(this.status, bannerItemBean.status) || !i.a(this.upComingLiveVideo, bannerItemBean.upComingLiveVideo)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final String getCoverName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1255908402") ? (String) iSurgeon.surgeon$dispatch("-1255908402", new Object[]{this}) : this.coverName;
    }

    @Nullable
    public final String getDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1454034203") ? (String) iSurgeon.surgeon$dispatch("1454034203", new Object[]{this}) : this.desc;
    }

    @Nullable
    public final String getEndTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1461445516") ? (String) iSurgeon.surgeon$dispatch("-1461445516", new Object[]{this}) : this.endTime;
    }

    @Nullable
    public final String getHostSubscribed() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-118143636") ? (String) iSurgeon.surgeon$dispatch("-118143636", new Object[]{this}) : this.hostSubscribed;
    }

    @Nullable
    public final String getLikeCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1413668260") ? (String) iSurgeon.surgeon$dispatch("1413668260", new Object[]{this}) : this.likeCount;
    }

    @Nullable
    public final String getLiveId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-25230607") ? (String) iSurgeon.surgeon$dispatch("-25230607", new Object[]{this}) : this.liveId;
    }

    @Nullable
    public final String getMainPicHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "763836164") ? (String) iSurgeon.surgeon$dispatch("763836164", new Object[]{this}) : this.mainPicHeight;
    }

    @Nullable
    public final String getMainPicWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1515652929") ? (String) iSurgeon.surgeon$dispatch("-1515652929", new Object[]{this}) : this.mainPicWidth;
    }

    @Nullable
    public final String getPos() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1143128320") ? (String) iSurgeon.surgeon$dispatch("-1143128320", new Object[]{this}) : this.pos;
    }

    @Nullable
    public final Product getProduct() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-868060022") ? (Product) iSurgeon.surgeon$dispatch("-868060022", new Object[]{this}) : this.product;
    }

    @Nullable
    public final String getPullStreamUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1924640118") ? (String) iSurgeon.surgeon$dispatch("1924640118", new Object[]{this}) : this.pullStreamUrl;
    }

    @Nullable
    public final String getStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1533976901") ? (String) iSurgeon.surgeon$dispatch("-1533976901", new Object[]{this}) : this.startTime;
    }

    @Nullable
    public final String getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1111314492") ? (String) iSurgeon.surgeon$dispatch("1111314492", new Object[]{this}) : this.status;
    }

    @Nullable
    public final String getSubscribed() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-928960220") ? (String) iSurgeon.surgeon$dispatch("-928960220", new Object[]{this}) : this.subscribed;
    }

    @Nullable
    public final String getTargetUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1766720246") ? (String) iSurgeon.surgeon$dispatch("-1766720246", new Object[]{this}) : this.targetUrl;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "481546436") ? (String) iSurgeon.surgeon$dispatch("481546436", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String getTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "133539895") ? (String) iSurgeon.surgeon$dispatch("133539895", new Object[]{this}) : this.track;
    }

    @Nullable
    public final UpComingLiveVideo getUpComingLiveVideo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "931095370") ? (UpComingLiveVideo) iSurgeon.surgeon$dispatch("931095370", new Object[]{this}) : this.upComingLiveVideo;
    }

    @Nullable
    public final String getViewCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1161609642") ? (String) iSurgeon.surgeon$dispatch("-1161609642", new Object[]{this}) : this.viewCount;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1104577846")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1104577846", new Object[]{this})).intValue();
        }
        String str = this.mainPicHeight;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Product product = this.product;
        int iHashCode2 = (iHashCode + (product != null ? product.hashCode() : 0)) * 31;
        String str2 = this.likeCount;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.title;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.liveId;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.subscribed;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.pullStreamUrl;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.hostSubscribed;
        int iHashCode8 = (iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.startTime;
        int iHashCode9 = (iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.endTime;
        int iHashCode10 = (iHashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.viewCount;
        int iHashCode11 = (iHashCode10 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.mainPicWidth;
        int iHashCode12 = (iHashCode11 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.targetUrl;
        int iHashCode13 = (iHashCode12 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.pos;
        int iHashCode14 = (iHashCode13 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.track;
        int iHashCode15 = (iHashCode14 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.coverName;
        int iHashCode16 = (iHashCode15 + (str15 != null ? str15.hashCode() : 0)) * 31;
        String str16 = this.desc;
        int iHashCode17 = (iHashCode16 + (str16 != null ? str16.hashCode() : 0)) * 31;
        String str17 = this.status;
        int iHashCode18 = (iHashCode17 + (str17 != null ? str17.hashCode() : 0)) * 31;
        UpComingLiveVideo upComingLiveVideo = this.upComingLiveVideo;
        return iHashCode18 + (upComingLiveVideo != null ? upComingLiveVideo.hashCode() : 0);
    }

    public final void setCoverName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2051307624")) {
            iSurgeon.surgeon$dispatch("2051307624", new Object[]{this, str});
        } else {
            this.coverName = str;
        }
    }

    public final void setDesc(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1832630563")) {
            iSurgeon.surgeon$dispatch("1832630563", new Object[]{this, str});
        } else {
            this.desc = str;
        }
    }

    public final void setEndTime(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323575682")) {
            iSurgeon.surgeon$dispatch("323575682", new Object[]{this, str});
        } else {
            this.endTime = str;
        }
    }

    public final void setHostSubscribed(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1515407858")) {
            iSurgeon.surgeon$dispatch("1515407858", new Object[]{this, str});
        } else {
            this.hostSubscribed = str;
        }
    }

    public final void setLikeCount(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1091161774")) {
            iSurgeon.surgeon$dispatch("-1091161774", new Object[]{this, str});
        } else {
            this.likeCount = str;
        }
    }

    public final void setLiveId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2117726477")) {
            iSurgeon.surgeon$dispatch("2117726477", new Object[]{this, str});
        } else {
            this.liveId = str;
        }
    }

    public final void setMainPicHeight(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "335420914")) {
            iSurgeon.surgeon$dispatch("335420914", new Object[]{this, str});
        } else {
            this.mainPicHeight = str;
        }
    }

    public final void setMainPicWidth(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "657280511")) {
            iSurgeon.surgeon$dispatch("657280511", new Object[]{this, str});
        } else {
            this.mainPicWidth = str;
        }
    }

    public final void setPos(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "341308534")) {
            iSurgeon.surgeon$dispatch("341308534", new Object[]{this, str});
        } else {
            this.pos = str;
        }
    }

    public final void setProduct(@Nullable Product product) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1253408406")) {
            iSurgeon.surgeon$dispatch("-1253408406", new Object[]{this, product});
        } else {
            this.product = product;
        }
    }

    public final void setPullStreamUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1960605120")) {
            iSurgeon.surgeon$dispatch("1960605120", new Object[]{this, str});
        } else {
            this.pullStreamUrl = str;
        }
    }

    public final void setStartTime(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2021118747")) {
            iSurgeon.surgeon$dispatch("2021118747", new Object[]{this, str});
        } else {
            this.startTime = str;
        }
    }

    public final void setStatus(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304081118")) {
            iSurgeon.surgeon$dispatch("-1304081118", new Object[]{this, str});
        } else {
            this.status = str;
        }
    }

    public final void setSubscribed(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-842879174")) {
            iSurgeon.surgeon$dispatch("-842879174", new Object[]{this, str});
        } else {
            this.subscribed = str;
        }
    }

    public final void setTargetUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898957652")) {
            iSurgeon.surgeon$dispatch("-898957652", new Object[]{this, str});
        } else {
            this.targetUrl = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "239437874")) {
            iSurgeon.surgeon$dispatch("239437874", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setTrack(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1958830305")) {
            iSurgeon.surgeon$dispatch("-1958830305", new Object[]{this, str});
        } else {
            this.track = str;
        }
    }

    public final void setUpComingLiveVideo(@Nullable UpComingLiveVideo upComingLiveVideo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1579291870")) {
            iSurgeon.surgeon$dispatch("-1579291870", new Object[]{this, upComingLiveVideo});
        } else {
            this.upComingLiveVideo = upComingLiveVideo;
        }
    }

    public final void setViewCount(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "679601888")) {
            iSurgeon.surgeon$dispatch("679601888", new Object[]{this, str});
        } else {
            this.viewCount = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1347710578")) {
            return (String) iSurgeon.surgeon$dispatch("-1347710578", new Object[]{this});
        }
        return "BannerItemBean(mainPicHeight=" + this.mainPicHeight + ", product=" + this.product + ", likeCount=" + this.likeCount + ", title=" + this.title + ", liveId=" + this.liveId + ", subscribed=" + this.subscribed + ", pullStreamUrl=" + this.pullStreamUrl + ", hostSubscribed=" + this.hostSubscribed + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", viewCount=" + this.viewCount + ", mainPicWidth=" + this.mainPicWidth + ", targetUrl=" + this.targetUrl + ", pos=" + this.pos + ", track=" + this.track + ", coverName=" + this.coverName + ", desc=" + this.desc + ", status=" + this.status + ", upComingLiveVideo=" + this.upComingLiveVideo + ")";
    }

    public BannerItemBean(@Nullable String str, @Nullable Product product, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable UpComingLiveVideo upComingLiveVideo) {
        this.mainPicHeight = str;
        this.product = product;
        this.likeCount = str2;
        this.title = str3;
        this.liveId = str4;
        this.subscribed = str5;
        this.pullStreamUrl = str6;
        this.hostSubscribed = str7;
        this.startTime = str8;
        this.endTime = str9;
        this.viewCount = str10;
        this.mainPicWidth = str11;
        this.targetUrl = str12;
        this.pos = str13;
        this.track = str14;
        this.coverName = str15;
        this.desc = str16;
        this.status = str17;
        this.upComingLiveVideo = upComingLiveVideo;
    }

    public /* synthetic */ BannerItemBean(String str, Product product, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, UpComingLiveVideo upComingLiveVideo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : product, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10, (i & 2048) != 0 ? null : str11, (i & 4096) != 0 ? null : str12, (i & 8192) != 0 ? null : str13, (i & 16384) != 0 ? null : str14, (i & 32768) != 0 ? null : str15, (i & 65536) != 0 ? null : str16, (i & 131072) != 0 ? null : str17, (i & 262144) != 0 ? null : upComingLiveVideo);
    }
}
