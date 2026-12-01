package com.aliexpress.component.countrypickerv3.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.component.countrypickerv3.weight.HeaderTreeView;
import com.aliexpress.component.countrypickerv3.weight.RegionListView;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002\u0012$\b\u0002\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\nj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001`\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J,\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\nj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001`\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b \u0010\u0018J\u009c\u0001\u0010!\u001a\u00020\u00002\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00022$\b\u0002\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\nj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001`\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b#\u0010\u0018J\u0010\u0010$\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b$\u0010\u001fJ\u001a\u0010&\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R,\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010(\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010+R,\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010(\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010+R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u0018\"\u0004\b0\u00101R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010(\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010+R3\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\nj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001`\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b5\u0010\u001bR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00106\u001a\u0004\b7\u0010\u001d\"\u0004\b8\u00109R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010:\u001a\u0004\b;\u0010\u001f\"\u0004\b<\u0010=R$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010.\u001a\u0004\b>\u0010\u0018\"\u0004\b?\u00101¨\u0006@"}, d2 = {"Lcom/aliexpress/component/countrypickerv3/pojo/RenderData;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/component/countrypickerv3/weight/RegionListView$c;", "hotRenderList", "commonRenderListData", InitSecurityBridge.BLANK_STRING, "selectCode", "Lcom/aliexpress/component/countrypickerv3/weight/HeaderTreeView$a;", "headerNodes", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "pageParams", InitSecurityBridge.BLANK_STRING, "hasChild", InitSecurityBridge.BLANK_STRING, "countryFlagRes", "countryHeaderName", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/HashMap;ZILjava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "()Ljava/util/HashMap;", "component6", "()Z", "component7", "()I", "component8", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/HashMap;ZILjava/lang/String;)Lcom/aliexpress/component/countrypickerv3/pojo/RenderData;", "toString", "hashCode", CyPrCtPickerV2ResultParams.TYPE_OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getHotRenderList", "setHotRenderList", "(Ljava/util/List;)V", "getCommonRenderListData", "setCommonRenderListData", "Ljava/lang/String;", "getSelectCode", "setSelectCode", "(Ljava/lang/String;)V", "getHeaderNodes", "setHeaderNodes", "Ljava/util/HashMap;", "getPageParams", "Z", "getHasChild", "setHasChild", "(Z)V", "I", "getCountryFlagRes", "setCountryFlagRes", "(I)V", "getCountryHeaderName", "setCountryHeaderName", "library_release"}, k = 1, mv = {1, 4, 0})
public final /* data */ class RenderData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<? extends RegionListView.c> commonRenderListData;
    private int countryFlagRes;

    @Nullable
    private String countryHeaderName;
    private boolean hasChild;

    @Nullable
    private List<HeaderTreeView.a> headerNodes;

    @Nullable
    private List<? extends RegionListView.c> hotRenderList;

    @NotNull
    private final HashMap<String, Object> pageParams;

    @Nullable
    private String selectCode;

    public RenderData() {
        this(null, null, null, null, null, false, 0, null, CommonSearchBar.STROKE_ALPHA_OPAQUE, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static /* synthetic */ RenderData copy$default(RenderData renderData, List list, List list2, String str, List list3, HashMap map, boolean z, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = renderData.hotRenderList;
        }
        if ((i2 & 2) != 0) {
            list2 = renderData.commonRenderListData;
        }
        if ((i2 & 4) != 0) {
            str = renderData.selectCode;
        }
        if ((i2 & 8) != 0) {
            list3 = renderData.headerNodes;
        }
        if ((i2 & 16) != 0) {
            map = renderData.pageParams;
        }
        if ((i2 & 32) != 0) {
            z = renderData.hasChild;
        }
        if ((i2 & 64) != 0) {
            i = renderData.countryFlagRes;
        }
        if ((i2 & 128) != 0) {
            str2 = renderData.countryHeaderName;
        }
        int i3 = i;
        String str3 = str2;
        HashMap map2 = map;
        boolean z2 = z;
        return renderData.copy(list, list2, str, list3, map2, z2, i3, str3);
    }

    @Nullable
    public final List<RegionListView.c> component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2065857452") ? (List) iSurgeon.surgeon$dispatch("-2065857452", new Object[]{this}) : this.hotRenderList;
    }

    @Nullable
    public final List<RegionListView.c> component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1384637973") ? (List) iSurgeon.surgeon$dispatch("1384637973", new Object[]{this}) : this.commonRenderListData;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-274775441") ? (String) iSurgeon.surgeon$dispatch("-274775441", new Object[]{this}) : this.selectCode;
    }

    @Nullable
    public final List<HeaderTreeView.a> component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-304305769") ? (List) iSurgeon.surgeon$dispatch("-304305769", new Object[]{this}) : this.headerNodes;
    }

    @NotNull
    public final HashMap<String, Object> component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2132076878") ? (HashMap) iSurgeon.surgeon$dispatch("-2132076878", new Object[]{this}) : this.pageParams;
    }

    public final boolean component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2116002958") ? ((Boolean) iSurgeon.surgeon$dispatch("-2116002958", new Object[]{this})).booleanValue() : this.hasChild;
    }

    public final int component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2115973184") ? ((Integer) iSurgeon.surgeon$dispatch("-2115973184", new Object[]{this})).intValue() : this.countryFlagRes;
    }

    @Nullable
    public final String component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "781979124") ? (String) iSurgeon.surgeon$dispatch("781979124", new Object[]{this}) : this.countryHeaderName;
    }

    @NotNull
    public final RenderData copy(@Nullable List<? extends RegionListView.c> hotRenderList, @Nullable List<? extends RegionListView.c> commonRenderListData, @Nullable String selectCode, @Nullable List<HeaderTreeView.a> headerNodes, @NotNull HashMap<String, Object> pageParams, boolean hasChild, int countryFlagRes, @Nullable String countryHeaderName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1612391540")) {
            return (RenderData) iSurgeon.surgeon$dispatch("-1612391540", new Object[]{this, hotRenderList, commonRenderListData, selectCode, headerNodes, pageParams, Boolean.valueOf(hasChild), Integer.valueOf(countryFlagRes), countryHeaderName});
        }
        i.g(pageParams, "pageParams");
        return new RenderData(hotRenderList, commonRenderListData, selectCode, headerNodes, pageParams, hasChild, countryFlagRes, countryHeaderName);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898433960")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("898433960", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof RenderData) {
                RenderData renderData = (RenderData) other;
                if (!i.a(this.hotRenderList, renderData.hotRenderList) || !i.a(this.commonRenderListData, renderData.commonRenderListData) || !i.a(this.selectCode, renderData.selectCode) || !i.a(this.headerNodes, renderData.headerNodes) || !i.a(this.pageParams, renderData.pageParams) || this.hasChild != renderData.hasChild || this.countryFlagRes != renderData.countryFlagRes || !i.a(this.countryHeaderName, renderData.countryHeaderName)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final List<RegionListView.c> getCommonRenderListData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-746888381") ? (List) iSurgeon.surgeon$dispatch("-746888381", new Object[]{this}) : this.commonRenderListData;
    }

    public final int getCountryFlagRes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1129349342") ? ((Integer) iSurgeon.surgeon$dispatch("-1129349342", new Object[]{this})).intValue() : this.countryFlagRes;
    }

    @Nullable
    public final String getCountryHeaderName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-738751663") ? (String) iSurgeon.surgeon$dispatch("-738751663", new Object[]{this}) : this.countryHeaderName;
    }

    public final boolean getHasChild() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1391924527") ? ((Boolean) iSurgeon.surgeon$dispatch("1391924527", new Object[]{this})).booleanValue() : this.hasChild;
    }

    @Nullable
    public final List<HeaderTreeView.a> getHeaderNodes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "980823790") ? (List) iSurgeon.surgeon$dispatch("980823790", new Object[]{this}) : this.headerNodes;
    }

    @Nullable
    public final List<RegionListView.c> getHotRenderList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "276691723") ? (List) iSurgeon.surgeon$dispatch("276691723", new Object[]{this}) : this.hotRenderList;
    }

    @NotNull
    public final HashMap<String, Object> getPageParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1637667675") ? (HashMap) iSurgeon.surgeon$dispatch("1637667675", new Object[]{this}) : this.pageParams;
    }

    @Nullable
    public final String getSelectCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1115783748") ? (String) iSurgeon.surgeon$dispatch("-1115783748", new Object[]{this}) : this.selectCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "296044383")) {
            return ((Integer) iSurgeon.surgeon$dispatch("296044383", new Object[]{this})).intValue();
        }
        List<? extends RegionListView.c> list = this.hotRenderList;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        List<? extends RegionListView.c> list2 = this.commonRenderListData;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str = this.selectCode;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        List<HeaderTreeView.a> list3 = this.headerNodes;
        int iHashCode4 = (iHashCode3 + (list3 != null ? list3.hashCode() : 0)) * 31;
        HashMap<String, Object> map = this.pageParams;
        int iHashCode5 = (iHashCode4 + (map != null ? map.hashCode() : 0)) * 31;
        boolean z = this.hasChild;
        int i = (((iHashCode5 + (z ? 1 : z)) * 31) + this.countryFlagRes) * 31;
        String str2 = this.countryHeaderName;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setCommonRenderListData(@Nullable List<? extends RegionListView.c> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815163159")) {
            iSurgeon.surgeon$dispatch("-815163159", new Object[]{this, list});
        } else {
            this.commonRenderListData = list;
        }
    }

    public final void setCountryFlagRes(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1886149568")) {
            iSurgeon.surgeon$dispatch("1886149568", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.countryFlagRes = i;
        }
    }

    public final void setCountryHeaderName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-415470267")) {
            iSurgeon.surgeon$dispatch("-415470267", new Object[]{this, str});
        } else {
            this.countryHeaderName = str;
        }
    }

    public final void setHasChild(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110785557")) {
            iSurgeon.surgeon$dispatch("1110785557", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.hasChild = z;
        }
    }

    public final void setHeaderNodes(@Nullable List<HeaderTreeView.a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-718891722")) {
            iSurgeon.surgeon$dispatch("-718891722", new Object[]{this, list});
        } else {
            this.headerNodes = list;
        }
    }

    public final void setHotRenderList(@Nullable List<? extends RegionListView.c> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1406895687")) {
            iSurgeon.surgeon$dispatch("-1406895687", new Object[]{this, list});
        } else {
            this.hotRenderList = list;
        }
    }

    public final void setSelectCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1955526050")) {
            iSurgeon.surgeon$dispatch("1955526050", new Object[]{this, str});
        } else {
            this.selectCode = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1101642107")) {
            return (String) iSurgeon.surgeon$dispatch("-1101642107", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RenderData(hotRenderList=");
        sb.append(this.hotRenderList);
        sb.append(", commonRenderListData=");
        sb.append(this.commonRenderListData);
        sb.append(", selectCode=");
        sb.append(this.selectCode);
        sb.append(", headerNodes=");
        sb.append(this.headerNodes);
        sb.append(", pageParams=");
        sb.append(this.pageParams);
        sb.append(", hasChild=");
        sb.append(this.hasChild);
        sb.append(", countryFlagRes=");
        sb.append(this.countryFlagRes);
        sb.append(", countryHeaderName=");
        return a0.b(sb, this.countryHeaderName, ")");
    }

    public RenderData(@Nullable List<? extends RegionListView.c> list, @Nullable List<? extends RegionListView.c> list2, @Nullable String str, @Nullable List<HeaderTreeView.a> list3, @NotNull HashMap<String, Object> map, boolean z, int i, @Nullable String str2) {
        i.g(map, "pageParams");
        this.hotRenderList = list;
        this.commonRenderListData = list2;
        this.selectCode = str;
        this.headerNodes = list3;
        this.pageParams = map;
        this.hasChild = z;
        this.countryFlagRes = i;
        this.countryHeaderName = str2;
    }

    public /* synthetic */ RenderData(List list, List list2, String str, List list3, HashMap map, boolean z, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? null : list2, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : list3, (i2 & 16) != 0 ? new HashMap() : map, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? 0 : i, (i2 & 128) != 0 ? null : str2);
    }
}
