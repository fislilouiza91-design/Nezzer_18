package com.aliexpress.android.placeorder.types;

import android.taobao.windvane.embed.a;
import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015¢\u0006\u0002\u0010\u0017J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\u0017\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u00104\u001a\u00020\tHÆ\u0003J\t\u00105\u001a\u00020\tHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¿\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015HÆ\u0001J\u0013\u0010;\u001a\u00020\t2\b\u0010<\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0013\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u001f\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019¨\u0006@"}, d2 = {"Lcom/aliexpress/android/placeorder/types/RenderParams;", "Ljava/io/Serializable;", "shippingAddressId", InitSecurityBridge.BLANK_STRING, "orderFrom", "items", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/placeorder/types/BuyItem;", "semiDisplay", InitSecurityBridge.BLANK_STRING, "requestWithStream", "shippingMethodType", "pageId", "stepMode", "bundleId", "bundleItemsJsonStr", "needSemiDisplay", "enablePreloadFromCart", "enablePreloadFromDetail", "enablePreloadSemi", LoginRefererHolder.EXT_PARAM, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLjava/util/Map;)V", "getBundleId", "()Ljava/lang/String;", "getBundleItemsJsonStr", "getEnablePreloadFromCart", "()Z", "getEnablePreloadFromDetail", "getEnablePreloadSemi", "getExt", "()Ljava/util/Map;", "getItems", "()Ljava/util/List;", "getNeedSemiDisplay", "getOrderFrom", "getPageId", "getRequestWithStream", "getSemiDisplay", "getShippingAddressId", "getShippingMethodType", "getStepMode", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RenderParams implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final String bundleId;

    @Nullable
    private final String bundleItemsJsonStr;
    private final boolean enablePreloadFromCart;
    private final boolean enablePreloadFromDetail;
    private final boolean enablePreloadSemi;

    @NotNull
    private final Map<String, Object> ext;

    @NotNull
    private final List<BuyItem> items;
    private final boolean needSemiDisplay;

    @Nullable
    private final String orderFrom;

    @Nullable
    private final String pageId;
    private final boolean requestWithStream;
    private final boolean semiDisplay;

    @NotNull
    private final String shippingAddressId;

    @Nullable
    private final String shippingMethodType;

    @Nullable
    private final String stepMode;

    public RenderParams() {
        this(null, null, null, false, false, null, null, null, null, null, false, false, false, false, null, 32767, null);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-436271590") ? (String) iSurgeon.surgeon$dispatch("-436271590", new Object[]{this}) : this.shippingAddressId;
    }

    @Nullable
    public final String component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1538543732") ? (String) iSurgeon.surgeon$dispatch("-1538543732", new Object[]{this}) : this.bundleItemsJsonStr;
    }

    public final boolean component11() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1191226377") ? ((Boolean) iSurgeon.surgeon$dispatch("-1191226377", new Object[]{this})).booleanValue() : this.needSemiDisplay;
    }

    public final boolean component12() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1191196586") ? ((Boolean) iSurgeon.surgeon$dispatch("-1191196586", new Object[]{this})).booleanValue() : this.enablePreloadFromCart;
    }

    public final boolean component13() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1191166795") ? ((Boolean) iSurgeon.surgeon$dispatch("-1191166795", new Object[]{this})).booleanValue() : this.enablePreloadFromDetail;
    }

    public final boolean component14() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1191137004") ? ((Boolean) iSurgeon.surgeon$dispatch("-1191137004", new Object[]{this})).booleanValue() : this.enablePreloadSemi;
    }

    @NotNull
    public final Map<String, Object> component15() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2056156828") ? (Map) iSurgeon.surgeon$dispatch("-2056156828", new Object[]{this}) : this.ext;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-224920677") ? (String) iSurgeon.surgeon$dispatch("-224920677", new Object[]{this}) : this.orderFrom;
    }

    @NotNull
    public final List<BuyItem> component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1211515453") ? (List) iSurgeon.surgeon$dispatch("-1211515453", new Object[]{this}) : this.items;
    }

    public final boolean component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-869629849") ? ((Boolean) iSurgeon.surgeon$dispatch("-869629849", new Object[]{this})).booleanValue() : this.semiDisplay;
    }

    public final boolean component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-869600058") ? ((Boolean) iSurgeon.surgeon$dispatch("-869600058", new Object[]{this})).booleanValue() : this.requestWithStream;
    }

    @Nullable
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "620482975") ? (String) iSurgeon.surgeon$dispatch("620482975", new Object[]{this}) : this.shippingMethodType;
    }

    @Nullable
    public final String component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "831833888") ? (String) iSurgeon.surgeon$dispatch("831833888", new Object[]{this}) : this.pageId;
    }

    @Nullable
    public final String component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1043184801") ? (String) iSurgeon.surgeon$dispatch("1043184801", new Object[]{this}) : this.stepMode;
    }

    @Nullable
    public final String component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1254535714") ? (String) iSurgeon.surgeon$dispatch("1254535714", new Object[]{this}) : this.bundleId;
    }

    @NotNull
    public final RenderParams copy(@NotNull String shippingAddressId, @Nullable String orderFrom, @NotNull List<BuyItem> items, boolean semiDisplay, boolean requestWithStream, @Nullable String shippingMethodType, @Nullable String pageId, @Nullable String stepMode, @Nullable String bundleId, @Nullable String bundleItemsJsonStr, boolean needSemiDisplay, boolean enablePreloadFromCart, boolean enablePreloadFromDetail, boolean enablePreloadSemi, @NotNull Map<String, ? extends Object> ext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "393996721")) {
            return (RenderParams) iSurgeon.surgeon$dispatch("393996721", new Object[]{this, shippingAddressId, orderFrom, items, Boolean.valueOf(semiDisplay), Boolean.valueOf(requestWithStream), shippingMethodType, pageId, stepMode, bundleId, bundleItemsJsonStr, Boolean.valueOf(needSemiDisplay), Boolean.valueOf(enablePreloadFromCart), Boolean.valueOf(enablePreloadFromDetail), Boolean.valueOf(enablePreloadSemi), ext});
        }
        i.f(shippingAddressId, "shippingAddressId");
        i.f(items, "items");
        i.f(ext, LoginRefererHolder.EXT_PARAM);
        return new RenderParams(shippingAddressId, orderFrom, items, semiDisplay, requestWithStream, shippingMethodType, pageId, stepMode, bundleId, bundleItemsJsonStr, needSemiDisplay, enablePreloadFromCart, enablePreloadFromDetail, enablePreloadSemi, ext);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "426286107")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("426286107", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof RenderParams)) {
            return false;
        }
        RenderParams renderParams = (RenderParams) other;
        return i.a(this.shippingAddressId, renderParams.shippingAddressId) && i.a(this.orderFrom, renderParams.orderFrom) && i.a(this.items, renderParams.items) && this.semiDisplay == renderParams.semiDisplay && this.requestWithStream == renderParams.requestWithStream && i.a(this.shippingMethodType, renderParams.shippingMethodType) && i.a(this.pageId, renderParams.pageId) && i.a(this.stepMode, renderParams.stepMode) && i.a(this.bundleId, renderParams.bundleId) && i.a(this.bundleItemsJsonStr, renderParams.bundleItemsJsonStr) && this.needSemiDisplay == renderParams.needSemiDisplay && this.enablePreloadFromCart == renderParams.enablePreloadFromCart && this.enablePreloadFromDetail == renderParams.enablePreloadFromDetail && this.enablePreloadSemi == renderParams.enablePreloadSemi && i.a(this.ext, renderParams.ext);
    }

    @Nullable
    public final String getBundleId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2067162339") ? (String) iSurgeon.surgeon$dispatch("2067162339", new Object[]{this}) : this.bundleId;
    }

    @Nullable
    public final String getBundleItemsJsonStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1209482031") ? (String) iSurgeon.surgeon$dispatch("-1209482031", new Object[]{this}) : this.bundleItemsJsonStr;
    }

    public final boolean getEnablePreloadFromCart() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-355483068") ? ((Boolean) iSurgeon.surgeon$dispatch("-355483068", new Object[]{this})).booleanValue() : this.enablePreloadFromCart;
    }

    public final boolean getEnablePreloadFromDetail() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-154960717") ? ((Boolean) iSurgeon.surgeon$dispatch("-154960717", new Object[]{this})).booleanValue() : this.enablePreloadFromDetail;
    }

    public final boolean getEnablePreloadSemi() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1766832320") ? ((Boolean) iSurgeon.surgeon$dispatch("1766832320", new Object[]{this})).booleanValue() : this.enablePreloadSemi;
    }

    @NotNull
    public final Map<String, Object> getExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1093364156") ? (Map) iSurgeon.surgeon$dispatch("-1093364156", new Object[]{this}) : this.ext;
    }

    @NotNull
    public final List<BuyItem> getItems() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1681770825") ? (List) iSurgeon.surgeon$dispatch("-1681770825", new Object[]{this}) : this.items;
    }

    public final boolean getNeedSemiDisplay() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-705143850") ? ((Boolean) iSurgeon.surgeon$dispatch("-705143850", new Object[]{this})).booleanValue() : this.needSemiDisplay;
    }

    @Nullable
    public final String getOrderFrom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "6220520") ? (String) iSurgeon.surgeon$dispatch("6220520", new Object[]{this}) : this.orderFrom;
    }

    @Nullable
    public final String getPageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1112390128") ? (String) iSurgeon.surgeon$dispatch("1112390128", new Object[]{this}) : this.pageId;
    }

    public final boolean getRequestWithStream() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1931338975") ? ((Boolean) iSurgeon.surgeon$dispatch("1931338975", new Object[]{this})).booleanValue() : this.requestWithStream;
    }

    public final boolean getSemiDisplay() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1984564000") ? ((Boolean) iSurgeon.surgeon$dispatch("1984564000", new Object[]{this})).booleanValue() : this.semiDisplay;
    }

    @NotNull
    public final String getShippingAddressId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1507837583") ? (String) iSurgeon.surgeon$dispatch("-1507837583", new Object[]{this}) : this.shippingAddressId;
    }

    @Nullable
    public final String getShippingMethodType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1940691985") ? (String) iSurgeon.surgeon$dispatch("-1940691985", new Object[]{this}) : this.shippingMethodType;
    }

    @Nullable
    public final String getStepMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2501323") ? (String) iSurgeon.surgeon$dispatch("-2501323", new Object[]{this}) : this.stepMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v21, types: [int] */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    /* JADX WARN: Type inference failed for: r2v25, types: [int] */
    /* JADX WARN: Type inference failed for: r2v27, types: [int] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v8, types: [int] */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2058233298")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2058233298", new Object[]{this})).intValue();
        }
        int iHashCode = this.shippingAddressId.hashCode() * 31;
        String str = this.orderFrom;
        int iB = a.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.items);
        boolean z = this.semiDisplay;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        int i = (iB + r4) * 31;
        boolean z2 = this.requestWithStream;
        ?? r5 = z2;
        if (z2) {
            r5 = 1;
        }
        int i2 = (i + r5) * 31;
        String str2 = this.shippingMethodType;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pageId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.stepMode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bundleId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.bundleItemsJsonStr;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        boolean z3 = this.needSemiDisplay;
        ?? r0 = z3;
        if (z3) {
            r0 = 1;
        }
        int i3 = (iHashCode6 + r0) * 31;
        boolean z4 = this.enablePreloadFromCart;
        ?? r1 = z4;
        if (z4) {
            r1 = 1;
        }
        int i4 = (i3 + r1) * 31;
        boolean z5 = this.enablePreloadFromDetail;
        ?? r2 = z5;
        if (z5) {
            r2 = 1;
        }
        int i5 = (i4 + r2) * 31;
        boolean z6 = this.enablePreloadSemi;
        return this.ext.hashCode() + ((i5 + (z6 ? 1 : z6)) * 31);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1441643634")) {
            return (String) iSurgeon.surgeon$dispatch("1441643634", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RenderParams(shippingAddressId=");
        sb.append(this.shippingAddressId);
        sb.append(", orderFrom=");
        sb.append(this.orderFrom);
        sb.append(", items=");
        sb.append(this.items);
        sb.append(", semiDisplay=");
        sb.append(this.semiDisplay);
        sb.append(", requestWithStream=");
        sb.append(this.requestWithStream);
        sb.append(", shippingMethodType=");
        sb.append(this.shippingMethodType);
        sb.append(", pageId=");
        sb.append(this.pageId);
        sb.append(", stepMode=");
        sb.append(this.stepMode);
        sb.append(", bundleId=");
        sb.append(this.bundleId);
        sb.append(", bundleItemsJsonStr=");
        sb.append(this.bundleItemsJsonStr);
        sb.append(", needSemiDisplay=");
        sb.append(this.needSemiDisplay);
        sb.append(", enablePreloadFromCart=");
        sb.append(this.enablePreloadFromCart);
        sb.append(", enablePreloadFromDetail=");
        sb.append(this.enablePreloadFromDetail);
        sb.append(", enablePreloadSemi=");
        sb.append(this.enablePreloadSemi);
        sb.append(", ext=");
        return m.b(sb, this.ext, ')');
    }

    public RenderParams(@NotNull String str, @Nullable String str2, @NotNull List<BuyItem> list, boolean z, boolean z2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, boolean z3, boolean z4, boolean z5, boolean z6, @NotNull Map<String, ? extends Object> map) {
        i.f(str, "shippingAddressId");
        i.f(list, "items");
        i.f(map, LoginRefererHolder.EXT_PARAM);
        this.shippingAddressId = str;
        this.orderFrom = str2;
        this.items = list;
        this.semiDisplay = z;
        this.requestWithStream = z2;
        this.shippingMethodType = str3;
        this.pageId = str4;
        this.stepMode = str5;
        this.bundleId = str6;
        this.bundleItemsJsonStr = str7;
        this.needSemiDisplay = z3;
        this.enablePreloadFromCart = z4;
        this.enablePreloadFromDetail = z5;
        this.enablePreloadSemi = z6;
        this.ext = map;
    }

    public RenderParams(String str, String str2, List list, boolean z, boolean z2, String str3, String str4, String str5, String str6, String str7, boolean z3, boolean z4, boolean z5, boolean z6, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "0" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? EmptyList.INSTANCE : list, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) == 0 ? str7 : null, (i & 1024) != 0 ? false : z3, (i & 2048) != 0 ? false : z4, (i & 4096) != 0 ? false : z5, (i & 8192) == 0 ? z6 : false, (i & 16384) != 0 ? i0.e() : map);
    }
}
