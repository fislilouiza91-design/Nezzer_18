package com.aliexpress.channel.hybrid.multitab.model;

import android.text.TextUtils;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.channel.hybrid.multitab.view.MultiTabTitle;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ra0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0086\b\u0018\u0000 C2\u00020\u0001:\u0001CB1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\fJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010\u001f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010\fJB\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010\fJ\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010%\"\u0004\b-\u0010.R\"\u0010/\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u000f\"\u0004\b2\u00103R\"\u00104\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00100\u001a\u0004\b5\u0010\u000f\"\u0004\b6\u00103R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u00107\u001a\u0004\b8\u0010\u001c\"\u0004\b9\u0010:R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010;\u001a\u0004\b<\u0010\f\"\u0004\b=\u0010>R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010;\u001a\u0004\b?\u0010\f\"\u0004\b@\u0010>R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010;\u001a\u0004\bA\u0010\f\"\u0004\bB\u0010>¨\u0006D"}, d2 = {"Lcom/aliexpress/channel/hybrid/multitab/model/HybridMultiTabs;", "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/channel/hybrid/multitab/model/HybridMultiTabModel;", "items", InitSecurityBridge.BLANK_STRING, "osf", "sg_search_params", "showSearch", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSearchParam", "()Ljava/lang/String;", InitSecurityBridge.BLANK_STRING, "needShowSearchIcon", "()Z", "code", "selectUrl", "Lkotlin/l;", "reSortedItems", "(Ljava/lang/String;Ljava/lang/String;)V", "Lra0/b;", "getUITabLayoutData", "()Lra0/b;", "tabs", "isSameData", "(Lcom/aliexpress/channel/hybrid/multitab/model/HybridMultiTabs;)Z", "component1", "()Ljava/util/List;", "component2", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/aliexpress/channel/hybrid/multitab/model/HybridMultiTabs;", "toString", InitSecurityBridge.BLANK_STRING, "hashCode", "()I", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "equals", "(Ljava/lang/Object;)Z", "selectedIndex", "I", "getSelectedIndex", "setSelectedIndex", "(I)V", "matchOrigin", "Z", "getMatchOrigin", "setMatchOrigin", "(Z)V", "fromCache", "getFromCache", "setFromCache", "Ljava/util/List;", "getItems", "setItems", "(Ljava/util/List;)V", "Ljava/lang/String;", "getOsf", "setOsf", "(Ljava/lang/String;)V", "getSg_search_params", "setSg_search_params", "getShowSearch", "setShowSearch", "Companion", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class HybridMultiTabs implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private boolean fromCache;

    @NotNull
    private List<HybridMultiTabModel> items;
    private boolean matchOrigin;

    @Nullable
    private String osf;
    private int selectedIndex;

    @Nullable
    private String sg_search_params;

    @NotNull
    private String showSearch;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/channel/hybrid/multitab/model/HybridMultiTabs$Companion;", InitSecurityBridge.BLANK_STRING, "()V", "match", InitSecurityBridge.BLANK_STRING, "code", InitSecurityBridge.BLANK_STRING, "tabs", "Lcom/aliexpress/channel/hybrid/multitab/model/HybridMultiTabs;", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:20:0x005c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x005d A[RETURN] */
        public final boolean match(@Nullable String code, @NotNull HybridMultiTabs tabs) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1882627080")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1882627080", new Object[]{this, code, tabs})).booleanValue();
            }
            i.f(tabs, "tabs");
            if (i.a(code, InitSecurityBridge.BLANK_STRING)) {
                return true;
            }
            if (TextUtils.isEmpty(code)) {
                return false;
            }
            for (Object obj : tabs.getItems()) {
                if (i.a(((HybridMultiTabModel) obj).getCode(), code)) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            obj = null;
            if (obj != null) {
                return true;
            }
            return false;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public HybridMultiTabs(@NotNull List<HybridMultiTabModel> list, @Nullable String str, @Nullable String str2, @NotNull String str3) {
        i.f(list, "items");
        i.f(str3, "showSearch");
        this.items = list;
        this.osf = str;
        this.sg_search_params = str2;
        this.showSearch = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HybridMultiTabs copy$default(HybridMultiTabs hybridMultiTabs, List list, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = hybridMultiTabs.items;
        }
        if ((i & 2) != 0) {
            str = hybridMultiTabs.osf;
        }
        if ((i & 4) != 0) {
            str2 = hybridMultiTabs.sg_search_params;
        }
        if ((i & 8) != 0) {
            str3 = hybridMultiTabs.showSearch;
        }
        return hybridMultiTabs.copy(list, str, str2, str3);
    }

    @NotNull
    public final List<HybridMultiTabModel> component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1586341331") ? (List) iSurgeon.surgeon$dispatch("1586341331", new Object[]{this}) : this.items;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "288623277") ? (String) iSurgeon.surgeon$dispatch("288623277", new Object[]{this}) : this.osf;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "499974190") ? (String) iSurgeon.surgeon$dispatch("499974190", new Object[]{this}) : this.sg_search_params;
    }

    @NotNull
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "711325103") ? (String) iSurgeon.surgeon$dispatch("711325103", new Object[]{this}) : this.showSearch;
    }

    @NotNull
    public final HybridMultiTabs copy(@NotNull List<HybridMultiTabModel> items, @Nullable String osf, @Nullable String sg_search_params, @NotNull String showSearch) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "863590441")) {
            return (HybridMultiTabs) iSurgeon.surgeon$dispatch("863590441", new Object[]{this, items, osf, sg_search_params, showSearch});
        }
        i.f(items, "items");
        i.f(showSearch, "showSearch");
        return new HybridMultiTabs(items, osf, sg_search_params, showSearch);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2124625481")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2124625481", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof HybridMultiTabs) {
                HybridMultiTabs hybridMultiTabs = (HybridMultiTabs) other;
                if (!i.a(this.items, hybridMultiTabs.items) || !i.a(this.osf, hybridMultiTabs.osf) || !i.a(this.sg_search_params, hybridMultiTabs.sg_search_params) || !i.a(this.showSearch, hybridMultiTabs.showSearch)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean getFromCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "98831882") ? ((Boolean) iSurgeon.surgeon$dispatch("98831882", new Object[]{this})).booleanValue() : this.fromCache;
    }

    @NotNull
    public final List<HybridMultiTabModel> getItems() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-657154359") ? (List) iSurgeon.surgeon$dispatch("-657154359", new Object[]{this}) : this.items;
    }

    public final boolean getMatchOrigin() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-50282601") ? ((Boolean) iSurgeon.surgeon$dispatch("-50282601", new Object[]{this})).booleanValue() : this.matchOrigin;
    }

    @Nullable
    public final String getOsf() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-488106844") ? (String) iSurgeon.surgeon$dispatch("-488106844", new Object[]{this}) : this.osf;
    }

    @Nullable
    public final String getSearchParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1078678809")) {
            return (String) iSurgeon.surgeon$dispatch("-1078678809", new Object[]{this});
        }
        String sg_search_params = null;
        try {
            sg_search_params = this.items.get(this.selectedIndex).getSg_search_params();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        return !TextUtils.isEmpty(sg_search_params) ? sg_search_params : this.sg_search_params;
    }

    public final int getSelectedIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "516866074") ? ((Integer) iSurgeon.surgeon$dispatch("516866074", new Object[]{this})).intValue() : this.selectedIndex;
    }

    @Nullable
    public final String getSg_search_params() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1398031014") ? (String) iSurgeon.surgeon$dispatch("1398031014", new Object[]{this}) : this.sg_search_params;
    }

    @NotNull
    public final String getShowSearch() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "438787993") ? (String) iSurgeon.surgeon$dispatch("438787993", new Object[]{this}) : this.showSearch;
    }

    @NotNull
    public final b getUITabLayoutData() {
        String textColor;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1660841379")) {
            return (b) iSurgeon.surgeon$dispatch("-1660841379", new Object[]{this});
        }
        try {
            textColor = this.items.get(this.selectedIndex).getTextColor();
            try {
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                th = th;
                Result.constructor-impl(g.a(th));
            }
        } catch (Throwable th2) {
            th = th2;
            textColor = null;
        }
        b bVar = new b();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : this.items) {
            int i2 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            HybridMultiTabModel hybridMultiTabModel = (HybridMultiTabModel) obj;
            MultiTabTitle multiTabTitle = new MultiTabTitle(hybridMultiTabModel.getTitle(), hybridMultiTabModel.getTitle(), textColor != null ? textColor : hybridMultiTabModel.getTextColor(), hybridMultiTabModel.getSelectedTextColor(), i.a(hybridMultiTabModel.getDarkMode(), "true"));
            multiTabTitle.setSelected(i == this.selectedIndex);
            l lVar = l.a;
            arrayList.add(multiTabTitle);
            i = i2;
        }
        bVar.c(this.selectedIndex);
        bVar.a().addAll(arrayList);
        return bVar;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1569643520")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1569643520", new Object[]{this})).intValue();
        }
        List<HybridMultiTabModel> list = this.items;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.osf;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.sg_search_params;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.showSearch;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isSameData(@Nullable HybridMultiTabs tabs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "586257319")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("586257319", new Object[]{this, tabs})).booleanValue();
        }
        if (tabs == null || tabs.items.size() != this.items.size()) {
            return false;
        }
        int size = tabs.items.size();
        for (int i = 0; i < size; i++) {
            if (!i.a(tabs.items.get(i).getUrl(), this.items.get(i).getUrl())) {
                return false;
            }
        }
        return true;
    }

    public final boolean needShowSearchIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-294175112") ? ((Boolean) iSurgeon.surgeon$dispatch("-294175112", new Object[]{this})).booleanValue() : i.a(this.showSearch, "true");
    }

    public final void reSortedItems(@Nullable String code, @Nullable String selectUrl) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1610165254")) {
            iSurgeon.surgeon$dispatch("1610165254", new Object[]{this, code, selectUrl});
            return;
        }
        Iterator<HybridMultiTabModel> it = this.items.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (i.a(it.next().getCode(), code)) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        HybridMultiTabModel hybridMultiTabModel = this.items.get(i);
        if (selectUrl != null && !TextUtils.isEmpty(selectUrl)) {
            hybridMultiTabModel.setUrl(selectUrl);
            this.selectedIndex = 0;
            this.matchOrigin = true;
        }
        this.items.remove(i);
        this.items.add(0, hybridMultiTabModel);
    }

    public final void setFromCache(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1232391170")) {
            iSurgeon.surgeon$dispatch("1232391170", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.fromCache = z;
        }
    }

    public final void setItems(@NotNull List<HybridMultiTabModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-867821125")) {
            iSurgeon.surgeon$dispatch("-867821125", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.items = list;
        }
    }

    public final void setMatchOrigin(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638681323")) {
            iSurgeon.surgeon$dispatch("-638681323", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.matchOrigin = z;
        }
    }

    public final void setOsf(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-827862190")) {
            iSurgeon.surgeon$dispatch("-827862190", new Object[]{this, str});
        } else {
            this.osf = str;
        }
    }

    public final void setSelectedIndex(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1767914448")) {
            iSurgeon.surgeon$dispatch("-1767914448", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.selectedIndex = i;
        }
    }

    public final void setSg_search_params(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-782506248")) {
            iSurgeon.surgeon$dispatch("-782506248", new Object[]{this, str});
        } else {
            this.sg_search_params = str;
        }
    }

    public final void setShowSearch(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1392357531")) {
            iSurgeon.surgeon$dispatch("-1392357531", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.showSearch = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744410620")) {
            return (String) iSurgeon.surgeon$dispatch("-1744410620", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("HybridMultiTabs(items=");
        sb.append(this.items);
        sb.append(", osf=");
        sb.append(this.osf);
        sb.append(", sg_search_params=");
        sb.append(this.sg_search_params);
        sb.append(", showSearch=");
        return a0.b(sb, this.showSearch, ")");
    }
}
