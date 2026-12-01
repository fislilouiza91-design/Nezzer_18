package com.alibaba.aliexpress.android.search.core.tab;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.service.utils.x;
import com.google.android.material.tabs.TabLayout;
import dh0.f;
import ia.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.Regex;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;
import ua.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/tab/TabViewHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabViewHolder.kt\ncom/alibaba/aliexpress/android/search/core/tab/TabViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,160:1\n731#2,9:161\n1855#2,2:172\n37#3,2:170\n*S KotlinDebug\n*F\n+ 1 TabViewHolder.kt\ncom/alibaba/aliexpress/android/search/core/tab/TabViewHolder\n*L\n117#1:161,9\n130#1:172,2\n117#1:170,2\n*E\n"})
public final class TabViewHolder extends BaseViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public LinearLayout f7183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public TextView f7184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public TabLayout f7185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f7186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public d f7187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public a f7188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public RecyclerView f7189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public b f7190h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7191i;

    public final void S(@NotNull d dVar) {
        List listF0;
        boolean zBooleanValue;
        RcmdTabBean rcmdTabBeanN0;
        RcmdTabData data;
        JSONObject jSONObject;
        b bVar;
        RcmdTabData.TabType tabType;
        RcmdTabData.TabType tabType2;
        RcmdTabBean rcmdTabBeanN1;
        RcmdTabData data2;
        a aVar;
        ia.d dVarO0;
        RcmdTabBean rcmdTabBeanN2;
        RcmdTabData data3;
        RcmdTabBean rcmdTabBeanN3;
        RcmdTabBean rcmdTabBeanN4;
        RcmdTabData data4;
        RcmdTabBean rcmdTabBeanN5;
        RcmdTabData data5;
        String str;
        RcmdTabBean rcmdTabBeanN6;
        RcmdTabData data6;
        RcmdTabBean rcmdTabBeanN7;
        RcmdTabBean rcmdTabBeanN8;
        RcmdTabData data7;
        RcmdTabBean rcmdTabBeanN9;
        RcmdTabData data8;
        JSONObject pageInfo;
        boolean zBooleanValue2 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "934309860")) {
            iSurgeon.surgeon$dispatch("934309860", new Object[]{this, dVar});
            return;
        }
        i.f(dVar, "tabViewModel");
        ia.d dVarO1 = dVar.O0();
        this.f7186d = (dVarO1 == null || (pageInfo = dVarO1.getPageInfo()) == null) ? null : pageInfo.getString("RN");
        this.f7187e = dVar;
        RcmdTabBean rcmdTabBeanN10 = dVar.N0();
        if ((rcmdTabBeanN10 != null ? rcmdTabBeanN10.getData() : null) != null) {
            d dVar2 = this.f7187e;
            if (x.f((dVar2 == null || (rcmdTabBeanN9 = dVar2.N0()) == null || (data8 = rcmdTabBeanN9.getData()) == null) ? null : data8.header)) {
                TextView textView = this.f7184b;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = this.f7184b;
                if (textView2 != null) {
                    d dVar3 = this.f7187e;
                    textView2.setText((dVar3 == null || (rcmdTabBeanN8 = dVar3.N0()) == null || (data7 = rcmdTabBeanN8.getData()) == null) ? null : data7.header);
                }
            }
        }
        try {
            d dVar4 = this.f7187e;
            if (((dVar4 == null || (rcmdTabBeanN7 = dVar4.N0()) == null) ? null : rcmdTabBeanN7.getData()) != null) {
                d dVar5 = this.f7187e;
                if (x.f((dVar5 == null || (rcmdTabBeanN6 = dVar5.N0()) == null || (data6 = rcmdTabBeanN6.getData()) == null) ? null : data6.textColor)) {
                    d dVar6 = this.f7187e;
                    if (dVar6 == null || (rcmdTabBeanN5 = dVar6.N0()) == null || (data5 = rcmdTabBeanN5.getData()) == null || (str = data5.textColor) == null || !t.t(str, Constants.Prefix.COLOR_PREFIX, false)) {
                        d dVar7 = this.f7187e;
                        RcmdTabData data9 = (dVar7 == null || (rcmdTabBeanN3 = dVar7.N0()) == null) ? null : rcmdTabBeanN3.getData();
                        if (data9 != null) {
                            StringBuilder sb2 = new StringBuilder(Constants.Prefix.COLOR_PREFIX);
                            d dVar8 = this.f7187e;
                            sb2.append((dVar8 == null || (rcmdTabBeanN2 = dVar8.N0()) == null || (data3 = rcmdTabBeanN2.getData()) == null) ? null : data3.textColor);
                            data9.textColor = sb2.toString();
                        }
                    }
                    TextView textView3 = this.f7184b;
                    if (textView3 != null) {
                        d dVar9 = this.f7187e;
                        textView3.setTextColor(Color.parseColor((dVar9 == null || (rcmdTabBeanN4 = dVar9.N0()) == null || (data4 = rcmdTabBeanN4.getData()) == null) ? null : data4.textColor));
                    }
                }
            }
        } catch (Exception unused) {
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "-2038219802")) {
            d dVar10 = this.f7187e;
            String string = (dVar10 == null || (rcmdTabBeanN0 = dVar10.N0()) == null || (data = rcmdTabBeanN0.getData()) == null || (jSONObject = data.styleInfo) == null) ? null : jSONObject.getString("imageStyle");
            if (string == null) {
                string = CodeInputView.EMPTY_TEXT;
            }
            if (!string.equals("big")) {
                List listSplit = new Regex(",").split("KR,JP", 0);
                if (!listSplit.isEmpty()) {
                    ListIterator listIterator = listSplit.listIterator(listSplit.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            listF0 = EmptyList.INSTANCE;
                            break;
                        } else if (((String) listIterator.previous()).length() != 0) {
                            listF0 = y.f0(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                } else {
                    listF0 = EmptyList.INSTANCE;
                    break;
                }
                String[] strArr = (String[]) listF0.toArray(new String[0]);
                int length = strArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        zBooleanValue = true;
                        break;
                    } else {
                        if (i.a(strArr[i10], e.q().g())) {
                            zBooleanValue = false;
                            break;
                        }
                        i10++;
                    }
                }
            } else {
                zBooleanValue = false;
                break;
            }
        } else {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-2038219802", new Object[]{this})).booleanValue();
        }
        if (zBooleanValue) {
            d dVar11 = this.f7187e;
            RcmdTabBean rcmdTabBeanN11 = dVar11 != null ? dVar11.N0() : null;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon3, "-1898496869")) {
                if ((rcmdTabBeanN11 != null ? rcmdTabBeanN11.getData() : null) != null) {
                    RcmdTabData data10 = rcmdTabBeanN11.getData();
                    if ((data10 != null ? data10.items : null) != null) {
                        d dVar12 = this.f7187e;
                        List<RcmdTabData.TabItems> list = (dVar12 == null || (rcmdTabBeanN1 = dVar12.N0()) == null || (data2 = rcmdTabBeanN1.getData()) == null) ? null : data2.items;
                        if (list == null) {
                            zBooleanValue2 = false;
                            break;
                        }
                        Iterator<T> it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                zBooleanValue2 = false;
                                break;
                            }
                            RcmdTabData.TabItems tabItems = (RcmdTabData.TabItems) it.next();
                            if (((tabItems == null || (tabType2 = tabItems.tabType) == null) ? null : tabType2.selected) == null) {
                                break;
                            } else {
                                tabType = tabItems.tabType;
                            }
                        } while ((tabType != null ? tabType.unSelected : null) != null);
                    }
                }
            } else {
                zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("-1898496869", new Object[]{this, rcmdTabBeanN11})).booleanValue();
            }
            if (!zBooleanValue2 && (aVar = this.f7188f) != null) {
                d dVar13 = this.f7187e;
                aVar.b(dVar13 != null ? dVar13.N0() : null);
                TabLayout tabLayout = this.f7185c;
                if (tabLayout != null) {
                    tabLayout.setVisibility(0);
                    a aVar2 = this.f7188f;
                    if (aVar2 != null) {
                        d dVar14 = this.f7187e;
                        y9.b<?> dataSource = (dVar14 == null || (dVarO0 = dVar14.O0()) == null) ? null : dVarO0.getDataSource();
                        aVar2.g(dVar14, dataSource instanceof c ? (c) dataSource : null, this.f7186d);
                    }
                }
                RecyclerView recyclerView = this.f7189g;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                    return;
                }
                return;
            }
        }
        b bVar2 = this.f7190h;
        if (bVar2 == null) {
            RcmdTabBean rcmdTabBeanN12 = dVar.N0();
            d dVar15 = this.f7187e;
            b bVar3 = new b();
            bVar3.f7201b = 0;
            bVar3.f7200a = rcmdTabBeanN12;
            bVar3.f7203d = dVar15.getFormat();
            this.f7190h = bVar3;
        } else if (i.a(bVar2.q(dVar.N0(), this.f7187e), Boolean.TRUE) && (bVar = this.f7190h) != null) {
            bVar.notifyDataSetChanged();
        }
        b bVar4 = this.f7190h;
        if (bVar4 != null) {
            bVar4.s();
        }
        b bVar5 = this.f7190h;
        if (bVar5 != null) {
            bVar5.f7202c = this.f7186d;
        }
        RecyclerView recyclerView2 = this.f7189g;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.setAdapter(bVar5);
    }

    @Nullable
    public final LinearLayout T() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-148476029") ? (LinearLayout) iSurgeon.surgeon$dispatch("-148476029", new Object[]{this}) : this.f7183a;
    }

    public final void U() {
        TabLayout tabLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1146825556")) {
            iSurgeon.surgeon$dispatch("-1146825556", new Object[]{this});
            return;
        }
        View viewFindViewById = this.itemView.findViewById(2131364635);
        this.f7183a = viewFindViewById instanceof LinearLayout ? (LinearLayout) viewFindViewById : null;
        View viewFindViewById2 = this.itemView.findViewById(2131367798);
        this.f7184b = viewFindViewById2 instanceof TextView ? (TextView) viewFindViewById2 : null;
        View viewFindViewById3 = this.itemView.findViewById(2131366677);
        this.f7185c = viewFindViewById3 instanceof TabLayout ? (TabLayout) viewFindViewById3 : null;
        if (f.d() && (tabLayout = this.f7185c) != null) {
            tabLayout.setSelectedTabIndicatorColor(-1);
        }
        View viewFindViewById4 = this.itemView.findViewById(2131365718);
        RecyclerView recyclerView = viewFindViewById4 instanceof RecyclerView ? (RecyclerView) viewFindViewById4 : null;
        this.f7189g = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
        }
        TabLayout tabLayout2 = this.f7185c;
        d dVar = this.f7187e;
        this.f7188f = new a(tabLayout2, dVar != null ? dVar.getFormat() : null);
        if (com.aliexpress.service.utils.a.p(this.itemView.getContext())) {
            this.itemView.setLayoutDirection(1);
        } else {
            this.itemView.setLayoutDirection(0);
        }
    }

    public final boolean isStaggered() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1047136496") ? ((Boolean) iSurgeon.surgeon$dispatch("-1047136496", new Object[]{this})).booleanValue() : this.f7191i;
    }

    public final void onAttachedStateChange(boolean z10) {
        d dVar;
        RcmdTabBean rcmdTabBeanN0;
        RcmdTabBean rcmdTabBeanN1;
        RcmdTabData data;
        RcmdTabBean rcmdTabBeanN2;
        RcmdTabData data2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "366613124")) {
            iSurgeon.surgeon$dispatch("366613124", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        super/*com.aliexpress.anc.adapter.base.AbstractVH*/.onAttachedStateChange(z10);
        if (!z10 || (dVar = this.f7187e) == null || dVar == null || (rcmdTabBeanN0 = dVar.N0()) == null || rcmdTabBeanN0.isExposured()) {
            return;
        }
        d dVar2 = this.f7187e;
        RcmdTabBean rcmdTabBeanN3 = dVar2 != null ? dVar2.N0() : null;
        if (rcmdTabBeanN3 != null) {
            rcmdTabBeanN3.setExposured(true);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1060383189")) {
            iSurgeon2.surgeon$dispatch("1060383189", new Object[]{this});
            return;
        }
        HashMap map = new HashMap();
        String str = this.f7186d;
        if (str != null) {
            map.put("pvid", str);
        }
        d dVar3 = this.f7187e;
        if (dVar3 != null) {
            RcmdTabBean rcmdTabBeanN4 = dVar3.N0();
            if ((rcmdTabBeanN4 != null ? rcmdTabBeanN4.getData() : null) != null) {
                d dVar4 = this.f7187e;
                if (((dVar4 == null || (rcmdTabBeanN2 = dVar4.N0()) == null || (data2 = rcmdTabBeanN2.getData()) == null) ? null : data2.getUtlogMap()) != null) {
                    d dVar5 = this.f7187e;
                    map.put("utLogMap", String.valueOf((dVar5 == null || (rcmdTabBeanN1 = dVar5.N0()) == null || (data = rcmdTabBeanN1.getData()) == null) ? null : data.getUtlogMap()));
                }
            }
        }
        ke.i.f(null, "XRcmd-TabExposure", map);
    }

    public final void setStaggered(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1543893150")) {
            iSurgeon.surgeon$dispatch("-1543893150", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f7191i = z10;
        }
    }
}
