package com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model;

import android.util.Base64;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.model.PageFlashExtParam;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPInputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.g;
import kotlin.io.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\fJ>\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenFlashData;", "Ljava/io/Serializable;", "firstScreenSavingFlashData", "Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenSavingFlashData;", "pageFlashBizCode", InitSecurityBridge.BLANK_STRING, "extParams", "Lcom/aliexpress/aepageflash/model/PageFlashExtParam;", "IOTime", InitSecurityBridge.BLANK_STRING, "(Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenSavingFlashData;Ljava/lang/String;Lcom/aliexpress/aepageflash/model/PageFlashExtParam;Ljava/lang/Long;)V", "getIOTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExtParams", "()Lcom/aliexpress/aepageflash/model/PageFlashExtParam;", "setExtParams", "(Lcom/aliexpress/aepageflash/model/PageFlashExtParam;)V", "getFirstScreenSavingFlashData", "()Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenSavingFlashData;", "getPageFlashBizCode", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenSavingFlashData;Ljava/lang/String;Lcom/aliexpress/aepageflash/model/PageFlashExtParam;Ljava/lang/Long;)Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenFlashData;", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "Companion", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class FirstScreenFlashData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String LOCAL_FLASH_GALAXY = "localFlashGalaxy";

    @NotNull
    public static final String LOCAL_FLASH_MINI_DETAIL = "localFlashMiniDetail";

    @Nullable
    private final Long IOTime;

    @Nullable
    private PageFlashExtParam extParams;

    @Nullable
    private final FirstScreenSavingFlashData firstScreenSavingFlashData;

    @Nullable
    private final String pageFlashBizCode;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenFlashData$Companion;", InitSecurityBridge.BLANK_STRING, "()V", "LOCAL_FLASH_GALAXY", InitSecurityBridge.BLANK_STRING, "LOCAL_FLASH_MINI_DETAIL", "generateFlashData", "Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/data/pageflash/model/FirstScreenFlashData;", AHEWrapperView.DATA, "pageFlashBizCode", "extParam", "Lcom/aliexpress/aepageflash/model/PageFlashExtParam;", "getSkuImageListString", "gzipData", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FirstScreenFlashData generateFlashData$default(Companion companion, Object obj, String str, PageFlashExtParam pageFlashExtParam, int i, Object obj2) {
            if ((i & 4) != 0) {
                pageFlashExtParam = null;
            }
            return companion.generateFlashData(obj, str, pageFlashExtParam);
        }

        @Nullable
        public final FirstScreenFlashData generateFlashData(@Nullable Object data, @Nullable String pageFlashBizCode, @Nullable PageFlashExtParam extParam) {
            String string;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-834878458")) {
                return (FirstScreenFlashData) iSurgeon.surgeon$dispatch("-834878458", new Object[]{this, data, pageFlashBizCode, extParam});
            }
            if ((data instanceof FirstScreenSavingFlashData ? (FirstScreenSavingFlashData) data : null) != null) {
                return new FirstScreenFlashData((FirstScreenSavingFlashData) data, pageFlashBizCode, extParam, null, 8, null);
            }
            JSONObject jSONObject = data instanceof JSONObject ? (JSONObject) data : null;
            if (jSONObject == null || (string = jSONObject.getString("imageUrl")) == null || string.length() <= 0) {
                return null;
            }
            if (!t.t(string, "http", false) && t.t(string, "//", false)) {
                string = "https:".concat(string);
            }
            String str = string;
            String string2 = jSONObject.getString("title");
            String string3 = jSONObject.getString("reviewStar");
            String string4 = jSONObject.getString("priceString");
            String string5 = jSONObject.getString("priceExpression");
            String string6 = jSONObject.getString("priceConfig");
            String string7 = jSONObject.getString("isChoice");
            String string8 = jSONObject.getString("categoryId");
            if (string8 == null) {
                string8 = jSONObject.getString("categoryIdList");
            }
            String str2 = string8;
            String string9 = jSONObject.getString("productId");
            String string10 = jSONObject.getString("imageWidth");
            if (string10 == null) {
                string10 = jSONObject.getString("mainImgWidth");
            }
            String str3 = string10;
            String string11 = jSONObject.getString("imageHeight");
            if (string11 == null) {
                string11 = jSONObject.getString("mainImgHeight");
            }
            return new FirstScreenFlashData(new FirstScreenSavingFlashData(string9, str, str3, string11, string2, string3, string4, string6, string5, i.a(string7, "true"), str2, getSkuImageListString(jSONObject.getString("skuImages")), "old_json_data", null, 8192, null), pageFlashBizCode, extParam, null, 8, null);
        }

        /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
        @Nullable
        public final String getSkuImageListString(@Nullable String gzipData) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1393836007")) {
                return (String) iSurgeon.surgeon$dispatch("-1393836007", new Object[]{this, gzipData});
            }
            if (!z.a.y() || gzipData == null) {
                return null;
            }
            if (gzipData.length() == 0) {
                return InitSecurityBridge.BLANK_STRING;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(Base64.decode(gzipData, 2)));
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = gZIPInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                        obj = Result.constructor-impl(g.a(th));
                        return (String) (Result.isFailure-impl(obj) ? null : obj);
                    }
                    l lVar = l.a;
                    gZIPInputStream.close();
                    String string = byteArrayOutputStream.toString();
                    i.e(string, "byteArrayOutputStream.toString()");
                    List listM = w.M(string, new String[]{";"}, 0, 6);
                    ArrayList arrayList = new ArrayList(s.m(listM));
                    Iterator it = listM.iterator();
                    while (it.hasNext()) {
                        String str = (String) y.P(w.M((String) it.next(), new String[]{":"}, 0, 6));
                        if (!w.u(str, "http", false)) {
                            str = "https://ae-pic-a1.aliexpress-media.com/kf/" + str;
                        }
                        arrayList.add(str);
                    }
                    obj = Result.constructor-impl(y.N(arrayList, "|", (String) null, (String) null, (kv1.l) null, 62));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        b.a(gZIPInputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                obj = Result.constructor-impl(g.a(th3));
            }
            return (String) (Result.isFailure-impl(obj) ? null : obj);
        }

        private Companion() {
        }
    }

    public FirstScreenFlashData(@Nullable FirstScreenSavingFlashData firstScreenSavingFlashData, @Nullable String str, @Nullable PageFlashExtParam pageFlashExtParam, @Nullable Long l) {
        this.firstScreenSavingFlashData = firstScreenSavingFlashData;
        this.pageFlashBizCode = str;
        this.extParams = pageFlashExtParam;
        this.IOTime = l;
    }

    public static /* synthetic */ FirstScreenFlashData copy$default(FirstScreenFlashData firstScreenFlashData, FirstScreenSavingFlashData firstScreenSavingFlashData, String str, PageFlashExtParam pageFlashExtParam, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            firstScreenSavingFlashData = firstScreenFlashData.firstScreenSavingFlashData;
        }
        if ((i & 2) != 0) {
            str = firstScreenFlashData.pageFlashBizCode;
        }
        if ((i & 4) != 0) {
            pageFlashExtParam = firstScreenFlashData.extParams;
        }
        if ((i & 8) != 0) {
            l = firstScreenFlashData.IOTime;
        }
        return firstScreenFlashData.copy(firstScreenSavingFlashData, str, pageFlashExtParam, l);
    }

    @Nullable
    public final FirstScreenSavingFlashData component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2041302860") ? (FirstScreenSavingFlashData) iSurgeon.surgeon$dispatch("-2041302860", new Object[]{this}) : this.firstScreenSavingFlashData;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-873016701") ? (String) iSurgeon.surgeon$dispatch("-873016701", new Object[]{this}) : this.pageFlashBizCode;
    }

    @Nullable
    public final PageFlashExtParam component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1278384803") ? (PageFlashExtParam) iSurgeon.surgeon$dispatch("1278384803", new Object[]{this}) : this.extParams;
    }

    @Nullable
    public final Long component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1177270074") ? (Long) iSurgeon.surgeon$dispatch("1177270074", new Object[]{this}) : this.IOTime;
    }

    @NotNull
    public final FirstScreenFlashData copy(@Nullable FirstScreenSavingFlashData firstScreenSavingFlashData, @Nullable String pageFlashBizCode, @Nullable PageFlashExtParam extParams, @Nullable Long IOTime) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "883480919") ? (FirstScreenFlashData) iSurgeon.surgeon$dispatch("883480919", new Object[]{this, firstScreenSavingFlashData, pageFlashBizCode, extParams, IOTime}) : new FirstScreenFlashData(firstScreenSavingFlashData, pageFlashBizCode, extParams, IOTime);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "474705459")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("474705459", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirstScreenFlashData)) {
            return false;
        }
        FirstScreenFlashData firstScreenFlashData = (FirstScreenFlashData) other;
        return i.a(this.firstScreenSavingFlashData, firstScreenFlashData.firstScreenSavingFlashData) && i.a(this.pageFlashBizCode, firstScreenFlashData.pageFlashBizCode) && i.a(this.extParams, firstScreenFlashData.extParams) && i.a(this.IOTime, firstScreenFlashData.IOTime);
    }

    @Nullable
    public final PageFlashExtParam getExtParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-229411554") ? (PageFlashExtParam) iSurgeon.surgeon$dispatch("-229411554", new Object[]{this}) : this.extParams;
    }

    @Nullable
    public final FirstScreenSavingFlashData getFirstScreenSavingFlashData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "673887540") ? (FirstScreenSavingFlashData) iSurgeon.surgeon$dispatch("673887540", new Object[]{this}) : this.firstScreenSavingFlashData;
    }

    @Nullable
    public final Long getIOTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1156151590") ? (Long) iSurgeon.surgeon$dispatch("1156151590", new Object[]{this}) : this.IOTime;
    }

    @Nullable
    public final String getPageFlashBizCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-819404419") ? (String) iSurgeon.surgeon$dispatch("-819404419", new Object[]{this}) : this.pageFlashBizCode;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307060202")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1307060202", new Object[]{this})).intValue();
        }
        FirstScreenSavingFlashData firstScreenSavingFlashData = this.firstScreenSavingFlashData;
        int iHashCode = (firstScreenSavingFlashData == null ? 0 : firstScreenSavingFlashData.hashCode()) * 31;
        String str = this.pageFlashBizCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        PageFlashExtParam pageFlashExtParam = this.extParams;
        int iHashCode3 = (iHashCode2 + (pageFlashExtParam == null ? 0 : pageFlashExtParam.hashCode())) * 31;
        Long l = this.IOTime;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final void setExtParams(@Nullable PageFlashExtParam pageFlashExtParam) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659058570")) {
            iSurgeon.surgeon$dispatch("-1659058570", new Object[]{this, pageFlashExtParam});
        } else {
            this.extParams = pageFlashExtParam;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1352323750")) {
            return (String) iSurgeon.surgeon$dispatch("-1352323750", new Object[]{this});
        }
        return "FirstScreenFlashData(firstScreenSavingFlashData=" + this.firstScreenSavingFlashData + ", pageFlashBizCode=" + this.pageFlashBizCode + ", extParams=" + this.extParams + ", IOTime=" + this.IOTime + ')';
    }

    public /* synthetic */ FirstScreenFlashData(FirstScreenSavingFlashData firstScreenSavingFlashData, String str, PageFlashExtParam pageFlashExtParam, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(firstScreenSavingFlashData, str, (i & 4) != 0 ? null : pageFlashExtParam, (i & 8) != 0 ? null : l);
    }
}
