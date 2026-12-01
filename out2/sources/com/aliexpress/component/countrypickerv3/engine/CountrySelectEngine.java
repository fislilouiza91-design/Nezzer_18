package com.aliexpress.component.countrypickerv3.engine;

import aa0.z0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.pojo.Country;
import com.aliexpress.component.countrypickerv2.AREA_LEVEL;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2Params;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.component.countrypickerv2.HierarchyNode;
import com.aliexpress.component.countrypickerv2.SelectedAddress;
import com.aliexpress.component.countrypickerv2.SelectedNodeInfo;
import com.aliexpress.component.countrypickerv2.ShippingAddressSelectV2Activity;
import com.aliexpress.component.countrypickerv2.pojo.AreaSearchItem;
import com.aliexpress.component.countrypickerv2.pojo.AreaSearchResult;
import com.aliexpress.component.countrypickerv2.pojo.PostcodeAutoCompleteItem;
import com.aliexpress.component.countrypickerv2.pojo.PostcodeAutoCompleteResult;
import com.aliexpress.component.countrypickerv2.pojo.SearchItemData;
import com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2;
import com.aliexpress.component.countrypickerv3.pojo.AreaNodeData;
import com.aliexpress.component.countrypickerv3.pojo.CountryRegionData;
import com.aliexpress.component.countrypickerv3.pojo.PostcodeRegionData;
import com.aliexpress.component.countrypickerv3.pojo.RenderData;
import com.aliexpress.component.countrypickerv3.pojo.SearchRegionData;
import com.aliexpress.component.countrypickerv3.pojo.ZipCodeRegionData;
import com.aliexpress.component.countrypickerv3.weight.HeaderTreeView;
import com.aliexpress.component.countrypickerv3.weight.RegionListView;
import com.aliexpress.framework.api.pojo.AddressNode;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.task.task.BusinessResult;
import hc.e;
import hc0.k;
import hc0.m;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.q;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import kotlin.ranges.h;
import kotlin.text.t;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CountrySelectEngine {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmField
    public boolean a;

    @JvmField
    public int e;

    @JvmField
    @Nullable
    public String f;

    @JvmField
    @Nullable
    public SelectCountryFragmentV2.a g;

    @JvmField
    @Nullable
    public String h;

    @JvmField
    @Nullable
    public String i;

    @JvmField
    @Nullable
    public String j;

    @JvmField
    @Nullable
    public String k;

    @JvmField
    @Nullable
    public HashMap<String, String> l;

    @Nullable
    public CyPrCtPickerV2Params m;
    public e o;

    @JvmField
    @Nullable
    public jc0.a p;
    public c s;
    public m t;
    public a w;

    @NotNull
    public final SelectCountryFragmentV2 x;

    @JvmField
    public boolean b = true;

    @JvmField
    public boolean c = true;

    @JvmField
    public boolean d = true;
    public final long n = System.currentTimeMillis();
    public String q = InitSecurityBridge.BLANK_STRING;
    public final Handler r = new Handler(Looper.getMainLooper());
    public final LinkedHashMap u = new LinkedHashMap();
    public final ArrayList v = new ArrayList();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        @Nullable
        public final String b;
        public final boolean c;

        public a(@Nullable String str, @Nullable String str2, boolean z) {
            this.a = str;
            this.b = str2;
            this.c = z;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-307961861") ? (String) iSurgeon.surgeon$dispatch("-307961861", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1191459545") ? (String) iSurgeon.surgeon$dispatch("-1191459545", new Object[]{this}) : this.a;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "937091100") ? ((Boolean) iSurgeon.surgeon$dispatch("937091100", new Object[]{this})).booleanValue() : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "970156499")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("970156499", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (!i.a(this.a, aVar.a) || !i.a(this.b, aVar.b) || this.c != aVar.c) {
                    }
                }
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r2v7, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1592040566")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1592040566", new Object[]{this})).intValue();
            }
            String str = this.a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            boolean z = this.c;
            return iHashCode2 + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1121756602")) {
                return (String) iSurgeon.surgeon$dispatch("1121756602", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("RegionRequestParams(targetLanguage=");
            sb.append(this.a);
            sb.append(", countryCode=");
            sb.append(this.b);
            sb.append(", useLocalAddress=");
            return z0.c(sb, ")", this.c);
        }
    }

    public static final class b implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;

        public b(String str) {
            this.b = str;
        }

        public final void onBusinessResult(@Nullable BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1007582503")) {
                iSurgeon.surgeon$dispatch("1007582503", new Object[]{this, businessResult});
                return;
            }
            CountrySelectEngine countrySelectEngine = CountrySelectEngine.this;
            if (i.a(this.b, countrySelectEngine.q)) {
                CountrySelectEngine.c(countrySelectEngine, businessResult);
            }
        }
    }

    public static final class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;

        public c(String str) {
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "314355308")) {
                iSurgeon.surgeon$dispatch("314355308", new Object[]{this});
            } else {
                CountrySelectEngine.this.p(this.b);
            }
        }
    }

    public CountrySelectEngine(@NotNull SelectCountryFragmentV2 selectCountryFragmentV2) {
        this.x = selectCountryFragmentV2;
    }

    public static final void a(CountrySelectEngine countrySelectEngine, BusinessResult businessResult, HierarchyNode hierarchyNode, a aVar, l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1267931447")) {
            iSurgeon.surgeon$dispatch("-1267931447", new Object[]{countrySelectEngine, businessResult, hierarchyNode, aVar, lVar});
            return;
        }
        Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.mResultCode) : null;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            if (numValueOf != null && numValueOf.intValue() == 1) {
                lVar.invoke((Object) null);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2035357517")) {
                    iSurgeon2.surgeon$dispatch("-2035357517", new Object[]{countrySelectEngine});
                    return;
                }
                FragmentActivity activity = countrySelectEngine.x.getActivity();
                if (activity != null) {
                    Toast.makeText((Context) activity, 2131890789, 0).show();
                    return;
                }
                return;
            }
            return;
        }
        Object data = businessResult.getData();
        if (!(data instanceof AddressNode)) {
            data = null;
        }
        AddressNode addressNode = (AddressNode) data;
        k kVar = new k(addressNode, addressNode != null);
        ISurgeon iSurgeon3 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon3, "-1645625312") ? (Map) iSurgeon3.surgeon$dispatch("-1645625312", new Object[]{countrySelectEngine}) : countrySelectEngine.u).put(hierarchyNode.getCode(), kVar);
        if (!kVar.c() || kVar.a() == null) {
            lVar.invoke((Object) null);
            return;
        }
        if (kVar.b()) {
            countrySelectEngine.r(hierarchyNode, kVar, lVar);
            return;
        }
        HierarchyNode hierarchyNodeJ = countrySelectEngine.j(hierarchyNode);
        if (hierarchyNodeJ != null) {
            countrySelectEngine.n(hierarchyNodeJ, aVar, lVar);
        }
    }

    public static final void b(CountrySelectEngine countrySelectEngine, BusinessResult businessResult) {
        jc0.a aVar;
        List<PostcodeAutoCompleteItem> data;
        countrySelectEngine.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935193062")) {
            iSurgeon.surgeon$dispatch("935193062", new Object[]{countrySelectEngine, businessResult});
            return;
        }
        Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.mResultCode) : null;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            if (numValueOf == null || numValueOf.intValue() != 1 || (aVar = countrySelectEngine.p) == null) {
                return;
            }
            aVar.invoke(EmptyList.INSTANCE);
            return;
        }
        Object data2 = businessResult.getData();
        PostcodeAutoCompleteResult postcodeAutoCompleteResult = (PostcodeAutoCompleteResult) (data2 instanceof PostcodeAutoCompleteResult ? data2 : null);
        ArrayList arrayList = new ArrayList();
        if (postcodeAutoCompleteResult != null && (data = postcodeAutoCompleteResult.getData()) != null) {
            Iterator<PostcodeAutoCompleteItem> it = data.iterator();
            while (it.hasNext()) {
                arrayList.add(new PostcodeRegionData(it.next()));
            }
        }
        jc0.a aVar2 = countrySelectEngine.p;
        if (aVar2 != null) {
            aVar2.invoke(arrayList);
        }
    }

    public static final void c(CountrySelectEngine countrySelectEngine, BusinessResult businessResult) {
        jc0.a aVar;
        List<AreaSearchItem> result;
        countrySelectEngine.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2093013703")) {
            iSurgeon.surgeon$dispatch("-2093013703", new Object[]{countrySelectEngine, businessResult});
            return;
        }
        Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.mResultCode) : null;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            if (numValueOf == null || numValueOf.intValue() != 1 || (aVar = countrySelectEngine.p) == null) {
                return;
            }
            aVar.invoke(EmptyList.INSTANCE);
            return;
        }
        Object data = businessResult.getData();
        AreaSearchResult areaSearchResult = (AreaSearchResult) (data instanceof AreaSearchResult ? data : null);
        ArrayList arrayList = new ArrayList();
        if (areaSearchResult != null && (result = areaSearchResult.getResult()) != null) {
            Iterator<AreaSearchItem> it = result.iterator();
            while (it.hasNext()) {
                arrayList.add(new SearchRegionData(it.next()));
            }
        }
        jc0.a aVar2 = countrySelectEngine.p;
        if (aVar2 != null) {
            aVar2.invoke(arrayList);
        }
    }

    public static final void d(final CountrySelectEngine countrySelectEngine, final l lVar, final List list, final List list2, final int i, final a aVar) {
        countrySelectEngine.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1989432319")) {
            iSurgeon.surgeon$dispatch("-1989432319", new Object[]{countrySelectEngine, list, Integer.valueOf(i), aVar, list2, lVar});
        } else if (i >= list.size()) {
            lVar.invoke(list2);
        } else {
            countrySelectEngine.n((HierarchyNode) list.get(i), aVar, new l<RenderData, kotlin.l>() { // from class: com.aliexpress.component.countrypickerv3.engine.CountrySelectEngine$loadMultipleLevelsRecursive$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((RenderData) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable RenderData renderData) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "780449684")) {
                        iSurgeon2.surgeon$dispatch("780449684", new Object[]{this, renderData});
                        return;
                    }
                    if (renderData == null) {
                        lVar.invoke(list2);
                        return;
                    }
                    list2.add(renderData);
                    CountrySelectEngine.d(this.this$0, lVar, list, list2, i + 1, aVar);
                }
            });
        }
    }

    public final String e(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "750710109") ? (String) iSurgeon.surgeon$dispatch("750710109", new Object[]{this, Integer.valueOf(i)}) : androidx.appcompat.view.menu.c.a(i, "respLevel");
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1080405875")) {
            iSurgeon.surgeon$dispatch("-1080405875", new Object[]{this});
            return;
        }
        c cVar = this.s;
        if (cVar != null) {
            this.r.removeCallbacks(cVar);
        }
        this.s = null;
        e eVar = this.o;
        if (eVar != null) {
            eVar.c();
        }
        this.o = null;
        this.q = InitSecurityBridge.BLANK_STRING;
    }

    public final Map<String, String> g(SelectedNodeInfo selectedNodeInfo, int i) {
        String code;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1995721605")) {
            return (Map) iSurgeon.surgeon$dispatch("-1995721605", new Object[]{this, selectedNodeInfo, Integer.valueOf(i)});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (selectedNodeInfo != null) {
            String strE = e(i);
            if (selectedNodeInfo.isValid()) {
                code = selectedNodeInfo.getCode();
                if (code == null) {
                    i.m();
                    throw null;
                }
            } else {
                code = "0";
            }
        }
        return linkedHashMap;
    }

    public final Map<String, String> h(SelectedNodeInfo selectedNodeInfo, int i) {
        String code;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238615533")) {
            return (Map) iSurgeon.surgeon$dispatch("-238615533", new Object[]{this, selectedNodeInfo, Integer.valueOf(i)});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (selectedNodeInfo != null) {
            String strA = androidx.appcompat.view.menu.c.a(i, "reqLevel");
            if (selectedNodeInfo.isValid()) {
                code = selectedNodeInfo.getCode();
                if (code == null) {
                    i.m();
                    throw null;
                }
            } else {
                code = "0";
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public final AEBasicFragment i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1630413930") ? (AEBasicFragment) iSurgeon.surgeon$dispatch("1630413930", new Object[]{this}) : this.x;
    }

    @Nullable
    public final HierarchyNode j(@NotNull HierarchyNode hierarchyNode) {
        m mVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1442432382")) {
            return (HierarchyNode) iSurgeon.surgeon$dispatch("1442432382", new Object[]{this, hierarchyNode});
        }
        i.g(hierarchyNode, "curDisplayNode");
        m mVar2 = this.t;
        HierarchyNode hierarchyNodeB = mVar2 != null ? mVar2.b(hierarchyNode.getAreaLevel()) : null;
        if (hierarchyNodeB == null || !TextUtils.equals(hierarchyNodeB.getCode(), hierarchyNode.getCode()) || (mVar = this.t) == null) {
            return null;
        }
        return mVar.e(hierarchyNode.getAreaLevel());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    public final void k(Bundle bundle, final jc0.b bVar) {
        CyPrCtPickerV2Params cyPrCtPickerV2Params;
        SelectedAddress selectedAddress;
        m mVarD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1796061422")) {
            iSurgeon.surgeon$dispatch("-1796061422", new Object[]{this, bundle, bVar});
            return;
        }
        Serializable serializable = bundle != null ? bundle.getSerializable(ShippingAddressSelectV2Activity.INSTANCE.a()) : null;
        if (!(serializable instanceof CyPrCtPickerV2Params)) {
            serializable = null;
        }
        CyPrCtPickerV2Params cyPrCtPickerV2Params2 = (CyPrCtPickerV2Params) serializable;
        this.m = cyPrCtPickerV2Params2;
        SelectCountryFragmentV2 selectCountryFragmentV2 = this.x;
        if (cyPrCtPickerV2Params2 == null) {
            selectCountryFragmentV2.finishActivity();
            return;
        }
        if (i.a(this.h, "RegionSelectWithSearch")) {
            CyPrCtPickerV2Params cyPrCtPickerV2Params3 = this.m;
            if (TextUtils.isEmpty(cyPrCtPickerV2Params3 != null ? cyPrCtPickerV2Params3.getShipToCountryCode() : null)) {
                m.a aVar = m.b;
                cyPrCtPickerV2Params = this.m;
                if (cyPrCtPickerV2Params != null) {
                    selectedAddress = cyPrCtPickerV2Params.getSelectedAddress();
                } else {
                    selectedAddress = null;
                }
                mVarD = aVar.d(selectedAddress);
            } else {
                m.a aVar2 = m.b;
                CyPrCtPickerV2Params cyPrCtPickerV2Params4 = this.m;
                String shipToCountryCode = cyPrCtPickerV2Params4 != null ? cyPrCtPickerV2Params4.getShipToCountryCode() : null;
                CyPrCtPickerV2Params cyPrCtPickerV2Params5 = this.m;
                mVarD = aVar2.b(shipToCountryCode, cyPrCtPickerV2Params5 != null ? cyPrCtPickerV2Params5.getShipToCountryName() : null);
            }
        } else {
            m.a aVar3 = m.b;
            cyPrCtPickerV2Params = this.m;
            if (cyPrCtPickerV2Params != null) {
                selectedAddress = cyPrCtPickerV2Params.getSelectedAddress();
            } else {
                selectedAddress = null;
            }
            mVarD = aVar3.d(selectedAddress);
        }
        this.t = mVarD;
        if (mVarD == null || !mVarD.h()) {
            selectCountryFragmentV2.finishActivity();
            return;
        }
        m mVar = this.t;
        HierarchyNode hierarchyNodeC = mVar != null ? mVar.c() : null;
        if (hierarchyNodeC == null) {
            selectCountryFragmentV2.finishActivity();
            return;
        }
        m mVar2 = this.t;
        HierarchyNode hierarchyNodeB = mVar2 != null ? mVar2.b(AREA_LEVEL.FIRST_LEVEL) : null;
        if (hierarchyNodeB == null) {
            selectCountryFragmentV2.finishActivity();
            return;
        }
        this.f = hierarchyNodeB.getCode();
        CyPrCtPickerV2Params cyPrCtPickerV2Params6 = this.m;
        if (cyPrCtPickerV2Params6 == null) {
            i.m();
            throw null;
        }
        String targetLanguage = cyPrCtPickerV2Params6.getTargetLanguage();
        String code = hierarchyNodeB.getCode();
        CyPrCtPickerV2Params cyPrCtPickerV2Params7 = this.m;
        if (cyPrCtPickerV2Params7 == null) {
            i.m();
            throw null;
        }
        a aVar4 = new a(targetLanguage, code, cyPrCtPickerV2Params7.getUseLocalAddress());
        this.w = aVar4;
        ArrayList arrayList = this.v;
        arrayList.clear();
        arrayList.add(hierarchyNodeB);
        AREA_LEVEL area_levelB = AREA_LEVEL.FIRST_LEVEL;
        while (true) {
            area_levelB = AREA_LEVEL.INSTANCE.b(area_levelB);
            if (area_levelB != null) {
                m mVar3 = this.t;
                HierarchyNode hierarchyNodeB2 = mVar3 != null ? mVar3.b(area_levelB) : null;
                if (hierarchyNodeB2 == null) {
                    break;
                } else {
                    arrayList.add(hierarchyNodeB2);
                }
            } else {
                break;
            }
        }
        CyPrCtPickerV2Params cyPrCtPickerV2Params8 = this.m;
        if (cyPrCtPickerV2Params8 == null) {
            i.m();
            throw null;
        }
        final int navIndex = cyPrCtPickerV2Params8.getNavIndex();
        int index = hierarchyNodeC.getAreaLevel().getIndex();
        if (navIndex > index) {
            navIndex = index;
        }
        n((HierarchyNode) arrayList.get(h.b(navIndex - 1, 0, arrayList.size() - 1)), aVar4, new l<RenderData, kotlin.l>() { // from class: com.aliexpress.component.countrypickerv3.engine.CountrySelectEngine$handleMultipleRegionSelect$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RenderData) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable RenderData renderData) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1076228283")) {
                    iSurgeon2.surgeon$dispatch("1076228283", new Object[]{this, renderData});
                } else if (renderData == null) {
                    bVar.invoke(EmptyList.INSTANCE, Integer.valueOf(navIndex));
                } else {
                    bVar.invoke(q.b(renderData), Integer.valueOf(navIndex));
                }
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:53:0x00ef  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-345352321")) {
            iSurgeon.surgeon$dispatch("-345352321", new Object[]{this});
            return;
        }
        Bundle arguments = this.x.getArguments();
        if (arguments != null) {
            String str = InitSecurityBridge.BLANK_STRING;
            this.f = arguments.getString("ARG_CURRENT_COUNTRY", InitSecurityBridge.BLANK_STRING);
            this.b = arguments.getBoolean("ARG_AUTO_SAVE_COUNTRY", true);
            this.c = arguments.getBoolean("ARG_SHOW_SEARCH_BAR", true);
            this.e = arguments.getInt("ARG_AUTO_FINISH_LEVEL", 0);
            this.d = arguments.getBoolean("ARG_SHOW_ALPHABET_INDEX", true);
            this.a = arguments.getBoolean("ARG_SHOW_HOT_COUNTRIES", false);
            this.h = arguments.getString("ARG_TYPE");
            this.i = arguments.getString("ARG_PLACE_HOLDER");
            String string = arguments.getString("ARG_BIZ_CODE");
            String str2 = "countrySelect";
            if (string == null) {
                String str3 = this.h;
                if (str3 != null) {
                    switch (str3.hashCode()) {
                        case -874242030:
                            if (str3.equals("CountrySelect")) {
                                str = "countrySelect";
                            }
                            break;
                        case -489321634:
                            if (str3.equals("RegionSelectWithSearch")) {
                                str = "regionSelectWithSearch";
                            }
                            break;
                        case 268399507:
                            if (str3.equals("CommonSearch")) {
                                str = "regionSearch";
                            }
                            break;
                        case 268714727:
                            if (str3.equals("CommonSelect")) {
                                str = "commonSelect";
                            }
                            break;
                        case 1673155336:
                            if (str3.equals("RegineSelect")) {
                                str = "regineSelect";
                            }
                            break;
                    }
                }
            } else {
                str = string;
            }
            this.j = str;
            String str4 = this.h;
            if (str4 != null) {
                switch (str4.hashCode()) {
                    case -874242030:
                        if (!str4.equals("CountrySelect")) {
                            str2 = this.j;
                        }
                        break;
                    case -489321634:
                        if (!str4.equals("RegionSelectWithSearch")) {
                            str2 = this.j;
                        } else {
                            str2 = "zipPreposition";
                        }
                        break;
                    case 268399507:
                        if (!str4.equals("CommonSearch")) {
                            str2 = this.j;
                        } else {
                            str2 = "regionSearch";
                        }
                        break;
                    case 268714727:
                        if (!str4.equals("CommonSelect")) {
                            str2 = this.j;
                        } else {
                            str2 = "commonSelect";
                        }
                        break;
                    case 1673155336:
                        if (!str4.equals("RegineSelect")) {
                            str2 = this.j;
                        } else {
                            str2 = "regionSelect";
                        }
                        break;
                    default:
                        str2 = this.j;
                        break;
                }
            } else {
                str2 = this.j;
            }
            this.k = str2;
            Serializable serializable = arguments.getSerializable(ShippingAddressSelectV2Activity.INSTANCE.a());
            if (!(serializable instanceof CyPrCtPickerV2Params)) {
                serializable = null;
            }
            CyPrCtPickerV2Params cyPrCtPickerV2Params = (CyPrCtPickerV2Params) serializable;
            if (cyPrCtPickerV2Params != null) {
                this.l = cyPrCtPickerV2Params.getExtTrackParams();
            }
            HashMap<String, String> map = this.l;
            if (map == null) {
                map = new HashMap<>();
            }
            if (!map.containsKey("isZipPreposition")) {
                map.put("isZipPreposition", "false");
            }
            this.l = map;
        }
    }

    public final void m(int i, @NotNull jc0.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223735319")) {
            iSurgeon.surgeon$dispatch("-1223735319", new Object[]{this, Integer.valueOf(i), eVar});
            return;
        }
        a aVar = this.w;
        if (aVar == null) {
            eVar.invoke(null);
            return;
        }
        if (i >= 0) {
            ArrayList arrayList = this.v;
            if (i < arrayList.size()) {
                n((HierarchyNode) arrayList.get(i), aVar, eVar);
                return;
            }
        }
        eVar.invoke(null);
    }

    public final void n(HierarchyNode hierarchyNode, a aVar, l<? super RenderData, kotlin.l> lVar) {
        HierarchyNode hierarchyNodeJ;
        gc0.a aVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1538789299")) {
            iSurgeon.surgeon$dispatch("-1538789299", new Object[]{this, hierarchyNode, aVar, lVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1913707758")) {
            hierarchyNodeJ = (HierarchyNode) iSurgeon2.surgeon$dispatch("1913707758", new Object[]{this, hierarchyNode});
        } else {
            hierarchyNodeJ = AREA_LEVEL.INSTANCE.b(hierarchyNode.getAreaLevel()) == null ? j(hierarchyNode) : hierarchyNode;
        }
        SelectCountryFragmentV2 selectCountryFragmentV2 = this.x;
        if (hierarchyNodeJ == null) {
            FragmentActivity activity = selectCountryFragmentV2.getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        k kVar = (k) (InstrumentAPI.support(iSurgeon3, "-1645625312") ? (Map) iSurgeon3.surgeon$dispatch("-1645625312", new Object[]{this}) : this.u).get(hierarchyNode.getCode());
        if (kVar != null) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "261608650")) {
                iSurgeon4.surgeon$dispatch("261608650", new Object[]{this, hierarchyNodeJ, kVar, aVar, lVar});
                return;
            }
            if (kVar.b()) {
                r(hierarchyNodeJ, kVar, lVar);
                return;
            }
            HierarchyNode hierarchyNodeJ2 = j(hierarchyNodeJ);
            if (hierarchyNodeJ2 != null) {
                n(hierarchyNodeJ2, aVar, lVar);
                return;
            }
            FragmentActivity activity2 = selectCountryFragmentV2.getActivity();
            if (activity2 != null) {
                activity2.finish();
                return;
            }
            return;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-448248841")) {
            iSurgeon5.surgeon$dispatch("-448248841", new Object[]{this, hierarchyNodeJ, aVar, lVar});
            return;
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1336010016")) {
            aVar2 = (gc0.a) iSurgeon6.surgeon$dispatch("-1336010016", new Object[]{this, hierarchyNodeJ, aVar});
        } else {
            aVar2 = new gc0.a();
            aVar2.c(aVar.a());
            if (hierarchyNodeJ.getAreaLevel() != AREA_LEVEL.FIRST_LEVEL) {
                aVar2.b(hierarchyNodeJ.getCode());
            }
            String strB = aVar.b();
            if (strB != null) {
                aVar2.d(strB);
            }
            aVar2.putRequest("useLocalAddress", aVar.c() ? "true" : "false");
        }
        aVar2.asyncRequest(new com.aliexpress.component.countrypickerv3.engine.a(this, hierarchyNodeJ, aVar, lVar));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void o(@NotNull RegionListView.c cVar, @NotNull Map<String, ? extends Object> map) {
        HierarchyNode hierarchyNodeB;
        HierarchyNode hierarchyNodeB2;
        m mVar;
        String displayName;
        HierarchyNode hierarchyNodeB3;
        String displayName2;
        HierarchyNode hierarchyNodeB4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2023204288")) {
            iSurgeon.surgeon$dispatch("2023204288", new Object[]{this, cVar, map});
            return;
        }
        i.g(cVar, "regionData");
        i.g(map, "pageParams");
        boolean zA = i.a(this.h, "CountrySelect");
        SelectCountryFragmentV2 selectCountryFragmentV2 = this.x;
        String code = InitSecurityBridge.BLANK_STRING;
        if (zA) {
            if (this.b) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1064956160")) {
                    iSurgeon2.surgeon$dispatch("1064956160", new Object[]{this, cVar});
                } else {
                    FragmentActivity activity = selectCountryFragmentV2.getActivity();
                    if (activity == null || !activity.isFinishing()) {
                        tg0.e eVarQ = tg0.e.q();
                        i.b(eVarQ, "CountryManager.getInstance()");
                        if (!t.m(eVarQ.g(), cVar.getC(), true)) {
                            tg0.k.a().d(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
                            tg0.b.c().d(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
                        }
                        tg0.e eVarQ2 = tg0.e.q();
                        i.b(eVarQ2, "CountryManager.getInstance()");
                        eVarQ2.H(cVar.getC());
                    }
                }
            }
            Intent intent = new Intent();
            intent.putExtra("country_code", cVar.getC());
            intent.putExtra("country_name", cVar.getN());
            String page = selectCountryFragmentV2.getPage();
            String str = this.k;
            if (str == null) {
                str = this.j;
            }
            LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("bizName", str)});
            HashMap<String, String> map2 = this.l;
            if (map2 != null) {
                linkedHashMapK.putAll(map2);
            }
            ke.i.F(page, "AddressSelectorResultClick", linkedHashMapK);
            SelectCountryFragmentV2.a aVar = this.g;
            if (aVar != null) {
                aVar.onCountryItemClickListener(1, intent);
                return;
            }
            return;
        }
        if (i.a(this.h, "RegineSelect") || (i.a(this.h, "RegionSelectWithSearch") && (cVar instanceof AreaNodeData))) {
            if (!(cVar instanceof AreaNodeData)) {
                cVar = null;
            }
            AreaNodeData areaNodeData = (AreaNodeData) cVar;
            AddressNode node = areaNodeData != null ? areaNodeData.getNode() : null;
            boolean z = node != null && node.hasChildren;
            if (node == null) {
                t(false, null);
                FragmentActivity activity2 = selectCountryFragmentV2.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                    return;
                }
                return;
            }
            Object obj = map.get("displayLevel");
            if (!(obj instanceof AREA_LEVEL)) {
                obj = null;
            }
            AREA_LEVEL area_level = (AREA_LEVEL) obj;
            if (area_level == null) {
                t(false, null);
                FragmentActivity activity3 = selectCountryFragmentV2.getActivity();
                if (activity3 != null) {
                    activity3.finish();
                    return;
                }
                return;
            }
            String str2 = node.code;
            i.b(str2, "node.code");
            String name = node.getName();
            i.b(name, "node.getName()");
            HierarchyNode hierarchyNode = new HierarchyNode(str2, name, area_level);
            boolean z2 = this.e > 0 && hierarchyNode.getAreaLevel().getIndex() >= this.e;
            AREA_LEVEL.Companion companion = AREA_LEVEL.INSTANCE;
            if (companion.b(hierarchyNode.getAreaLevel()) != null && z && !z2) {
                CyPrCtPickerV2Params cyPrCtPickerV2Params = this.m;
                if (cyPrCtPickerV2Params == null) {
                    i.m();
                    throw null;
                }
                String targetLanguage = cyPrCtPickerV2Params.getTargetLanguage();
                String str3 = this.f;
                CyPrCtPickerV2Params cyPrCtPickerV2Params2 = this.m;
                if (cyPrCtPickerV2Params2 != null) {
                    n(hierarchyNode, new a(targetLanguage, str3, cyPrCtPickerV2Params2.getUseLocalAddress()), new l<RenderData, kotlin.l>() { // from class: com.aliexpress.component.countrypickerv3.engine.CountrySelectEngine$onRegionItemClick$3
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((RenderData) obj2);
                            return kotlin.l.a;
                        }

                        public final void invoke(@Nullable RenderData renderData) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1743256643")) {
                                iSurgeon3.surgeon$dispatch("-1743256643", new Object[]{this, renderData});
                                return;
                            }
                            if (renderData != null) {
                                AEBasicFragment aEBasicFragmentI = this.this$0.i();
                                if (!(aEBasicFragmentI instanceof SelectCountryFragmentV2)) {
                                    aEBasicFragmentI = null;
                                }
                                SelectCountryFragmentV2 selectCountryFragmentV3 = (SelectCountryFragmentV2) aEBasicFragmentI;
                                if (selectCountryFragmentV3 != null) {
                                    selectCountryFragmentV3.I2(renderData);
                                }
                            }
                        }
                    });
                    return;
                } else {
                    i.m();
                    throw null;
                }
            }
            m mVar2 = this.t;
            HierarchyNode hierarchyNodeB5 = mVar2 != null ? mVar2.b(hierarchyNode.getAreaLevel()) : null;
            if (hierarchyNodeB5 == null) {
                if (companion.c(hierarchyNode.getAreaLevel()) != null && (mVar = this.t) != null) {
                    mVar.g(hierarchyNode.getAreaLevel(), hierarchyNode);
                }
            } else if (!i.a(hierarchyNodeB5.getCode(), hierarchyNode.getCode())) {
                m mVar3 = this.t;
                if (mVar3 != null) {
                    mVar3.i(hierarchyNodeB5.getAreaLevel());
                }
                m mVar4 = this.t;
                if (mVar4 != null) {
                    mVar4.g(hierarchyNode.getAreaLevel(), hierarchyNode);
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "219444758")) {
                iSurgeon3.surgeon$dispatch("219444758", new Object[]{this});
            } else {
                CyPrCtPickerV2Params cyPrCtPickerV2Params3 = this.m;
                if (cyPrCtPickerV2Params3 != null && cyPrCtPickerV2Params3.getAutoSave()) {
                    m mVar5 = this.t;
                    if (mVar5 != null && (hierarchyNodeB2 = mVar5.b(AREA_LEVEL.SECOND_LEVEL)) != null) {
                        tg0.k.a().d(hierarchyNodeB2.getCode(), hierarchyNodeB2.getDisplayName());
                    }
                    m mVar6 = this.t;
                    if (mVar6 != null && (hierarchyNodeB = mVar6.b(AREA_LEVEL.THIRD_LEVEL)) != null) {
                        tg0.b.c().d(hierarchyNodeB.getCode(), hierarchyNodeB.getDisplayName());
                    }
                }
            }
            t(false, null);
            FragmentActivity activity4 = selectCountryFragmentV2.getActivity();
            if (activity4 != null) {
                activity4.finish();
                return;
            }
            return;
        }
        if (i.a(this.h, "CommonSelect")) {
            Intent intent2 = new Intent();
            intent2.putExtra("commonPicker", cVar.getN());
            String page2 = selectCountryFragmentV2.getPage();
            String str4 = this.k;
            if (str4 == null) {
                str4 = this.j;
            }
            LinkedHashMap linkedHashMapK2 = i0.k(new Pair[]{new Pair("bizName", str4)});
            HashMap<String, String> map3 = this.l;
            if (map3 != null) {
                linkedHashMapK2.putAll(map3);
            }
            ke.i.F(page2, "AddressSelectorResultClick", linkedHashMapK2);
            SelectCountryFragmentV2.a aVar2 = this.g;
            if (aVar2 != null) {
                aVar2.onCountryItemClickListener(-1, intent2);
                return;
            }
            return;
        }
        if (i.a(this.h, "CommonSearch")) {
            if (!(cVar instanceof SearchRegionData)) {
                cVar = null;
            }
            SearchRegionData searchRegionData = (SearchRegionData) cVar;
            AreaSearchItem areaSearchItem = searchRegionData != null ? searchRegionData.getAreaSearchItem() : null;
            if (areaSearchItem != null) {
                m mVar7 = this.t;
                if (mVar7 == null || (hierarchyNodeB4 = mVar7.b(AREA_LEVEL.FIRST_LEVEL)) == null) {
                    displayName2 = InitSecurityBridge.BLANK_STRING;
                } else {
                    code = hierarchyNodeB4.getCode();
                    displayName2 = hierarchyNodeB4.getDisplayName();
                }
                m mVarA = m.b.a(code, displayName2, areaSearchItem);
                if (mVarA != null) {
                    this.t = mVarA;
                    SearchItemData data = areaSearchItem.getData();
                    if (data == null || !data.isLeaf()) {
                        return;
                    }
                    t(true, data);
                    FragmentActivity activity5 = selectCountryFragmentV2.getActivity();
                    if (activity5 != null) {
                        activity5.finish();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i.a(this.h, "RegionSelectWithSearch")) {
            if (!(cVar instanceof PostcodeRegionData)) {
                cVar = null;
            }
            PostcodeRegionData postcodeRegionData = (PostcodeRegionData) cVar;
            PostcodeAutoCompleteItem item = postcodeRegionData != null ? postcodeRegionData.getItem() : null;
            if (item != null) {
                m mVar8 = this.t;
                if (mVar8 == null || (hierarchyNodeB3 = mVar8.b(AREA_LEVEL.FIRST_LEVEL)) == null) {
                    displayName = InitSecurityBridge.BLANK_STRING;
                } else {
                    code = hierarchyNodeB3.getCode();
                    displayName = hierarchyNodeB3.getDisplayName();
                }
                m mVarC = m.b.c(code, displayName, item);
                if (mVarC != null) {
                    this.t = mVarC;
                    String provinceId = item.getProvinceId();
                    String provinceName = item.getProvinceName();
                    String cityId = item.getCityId();
                    String cityName = item.getCityName();
                    String postCode = item.getPostCode();
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-608727366")) {
                        iSurgeon4.surgeon$dispatch("-608727366", new Object[]{this, provinceId, provinceName, cityId, cityName, postCode});
                    } else {
                        CyPrCtPickerV2Params cyPrCtPickerV2Params4 = this.m;
                        if (cyPrCtPickerV2Params4 != null && cyPrCtPickerV2Params4.getAutoSave()) {
                            if (!TextUtils.isEmpty(provinceId) && !TextUtils.isEmpty(provinceName)) {
                                tg0.k.a().d(provinceId, provinceName);
                            }
                            if (!TextUtils.isEmpty(cityId) && !TextUtils.isEmpty(cityName)) {
                                tg0.b.c().d(cityId, cityName);
                            }
                            if (!TextUtils.isEmpty(postCode)) {
                                p.a().d(postCode);
                            }
                        }
                    }
                    SearchItemData searchItemData = new SearchItemData();
                    searchItemData.setPostCode(item.getPostCode());
                    t(true, searchItemData);
                    FragmentActivity activity6 = selectCountryFragmentV2.getActivity();
                    if (activity6 != null) {
                        activity6.finish();
                    }
                }
            }
        }
    }

    public final void p(@NotNull String str) {
        String targetLanguage;
        String targetLanguage2;
        HierarchyNode hierarchyNodeB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1295523535")) {
            iSurgeon.surgeon$dispatch("-1295523535", new Object[]{this, str});
            return;
        }
        i.g(str, "query");
        e eVar = this.o;
        if (eVar != null) {
            eVar.c();
        }
        this.o = null;
        this.q = w.X(str).toString();
        m mVar = this.t;
        String code = (mVar == null || (hierarchyNodeB = mVar.b(AREA_LEVEL.FIRST_LEVEL)) == null) ? InitSecurityBridge.BLANK_STRING : hierarchyNodeB.getCode();
        boolean zA = i.a(this.h, "RegionSelectWithSearch");
        SelectCountryFragmentV2 selectCountryFragmentV2 = this.x;
        if (!zA) {
            ic0.a aVar = new ic0.a();
            aVar.d(w.X(str).toString());
            CyPrCtPickerV2Params cyPrCtPickerV2Params = this.m;
            if (cyPrCtPickerV2Params != null && (targetLanguage = cyPrCtPickerV2Params.getTargetLanguage()) != null) {
                aVar.e(targetLanguage);
            }
            aVar.c(code);
            aVar.b("searchCityAndCode");
            this.o = new e(1001, selectCountryFragmentV2.getTaskManager(), aVar, new b(w.X(str).toString()));
            fb0.a.a().executeTask(this.o);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1310819865")) {
            iSurgeon2.surgeon$dispatch("1310819865", new Object[]{this, str, code});
            return;
        }
        String string = w.X(str).toString();
        ic0.b bVar = new ic0.b();
        bVar.b(code);
        bVar.c(string);
        bVar.e();
        CyPrCtPickerV2Params cyPrCtPickerV2Params2 = this.m;
        if (cyPrCtPickerV2Params2 != null && (targetLanguage2 = cyPrCtPickerV2Params2.getTargetLanguage()) != null) {
            bVar.d(targetLanguage2);
        }
        this.o = new e(SecExceptionCode.SEC_ERROR_ATLAS_ENC_DATA_FILE_MISMATCH, selectCountryFragmentV2.getTaskManager(), bVar, new com.aliexpress.component.countrypickerv3.engine.b(this, string));
        fb0.a.a().executeTask(this.o);
    }

    public final void q(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-142147886")) {
            iSurgeon.surgeon$dispatch("-142147886", new Object[]{this, str});
            return;
        }
        i.g(str, "query");
        String string = w.X(str).toString();
        this.q = string;
        e eVar = this.o;
        if (eVar != null) {
            eVar.c();
        }
        this.o = null;
        c cVar = this.s;
        Handler handler = this.r;
        if (cVar != null) {
            handler.removeCallbacks(cVar);
        }
        this.s = null;
        if (string.length() == 0) {
            return;
        }
        c cVar2 = new c(string);
        this.s = cVar2;
        handler.postDelayed(cVar2, 300L);
    }

    /* JADX WARN: Code duplicated, block: B:99:0x0218  */
    public final void r(HierarchyNode hierarchyNode, k kVar, l<? super RenderData, kotlin.l> lVar) {
        ArrayList arrayList;
        char c2;
        char c3;
        List<HeaderTreeView.a> list;
        boolean z;
        m mVar;
        HierarchyNode hierarchyNodeB;
        HierarchyNode hierarchyNodeB2;
        k kVar2;
        char c4;
        int countryFlagRes;
        String strN;
        HierarchyNode hierarchyNodeB3;
        List list2;
        m mVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308280182")) {
            iSurgeon.surgeon$dispatch("1308280182", new Object[]{this, hierarchyNode, kVar, lVar});
            return;
        }
        m mVar3 = this.t;
        Object obj = null;
        HierarchyNode hierarchyNodeB4 = mVar3 != null ? mVar3.b(hierarchyNode.getAreaLevel()) : null;
        if (hierarchyNodeB4 == null) {
            if (AREA_LEVEL.INSTANCE.c(hierarchyNode.getAreaLevel()) != null && (mVar2 = this.t) != null) {
                mVar2.g(hierarchyNode.getAreaLevel(), hierarchyNode);
            }
        } else if (!i.a(hierarchyNodeB4.getCode(), hierarchyNode.getCode())) {
            m mVar4 = this.t;
            if (mVar4 != null) {
                mVar4.i(hierarchyNodeB4.getAreaLevel());
            }
            m mVar5 = this.t;
            if (mVar5 != null) {
                mVar5.g(hierarchyNode.getAreaLevel(), hierarchyNode);
            }
        }
        AREA_LEVEL area_levelB = AREA_LEVEL.INSTANCE.b(hierarchyNode.getAreaLevel());
        if (area_levelB != null) {
            AddressNode addressNodeA = kVar.a();
            if (addressNodeA == null || (list2 = addressNodeA.children) == null) {
                arrayList = EmptyList.INSTANCE;
            } else {
                ArrayList arrayListE = y.E(list2);
                arrayList = new ArrayList(s.m(arrayListE));
                Iterator it = arrayListE.iterator();
                while (it.hasNext()) {
                    arrayList.add(new AreaNodeData((AddressNode) it.next()));
                }
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1275188568")) {
                list = (List) iSurgeon2.surgeon$dispatch("-1275188568", new Object[]{this, hierarchyNode});
                arrayList = arrayList;
                c2 = 0;
                c3 = 1;
            } else {
                AREA_LEVEL.Companion companion = AREA_LEVEL.INSTANCE;
                AREA_LEVEL[] area_levelArrD = companion.d();
                ArrayList arrayList2 = new ArrayList();
                AREA_LEVEL area_levelB2 = companion.b(hierarchyNode.getAreaLevel());
                m mVar6 = this.t;
                LinkedHashMap linkedHashMap = this.u;
                if (mVar6 != null && (hierarchyNodeB2 = mVar6.b(hierarchyNode.getAreaLevel())) != null && (kVar2 = (k) linkedHashMap.get(hierarchyNodeB2.getCode())) != null && !kVar2.b()) {
                    area_levelB2 = hierarchyNode.getAreaLevel();
                }
                int length = area_levelArrD.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        arrayList = arrayList;
                        c2 = 0;
                        c3 = 1;
                        break;
                    }
                    AREA_LEVEL area_level = area_levelArrD[i];
                    c2 = 0;
                    if (area_level != AREA_LEVEL.FIRST_LEVEL) {
                        AREA_LEVEL area_levelC = AREA_LEVEL.INSTANCE.c(area_level);
                        c3 = 1;
                        m mVar7 = this.t;
                        HierarchyNode hierarchyNodeB5 = mVar7 != null ? mVar7.b(area_level) : null;
                        if (area_levelC != null && (mVar = this.t) != null && (hierarchyNodeB = mVar.b(area_levelC)) != null) {
                            if (hierarchyNodeB5 == null) {
                                k kVar3 = (k) linkedHashMap.get(hierarchyNodeB.getCode());
                                if (kVar3 == null || !kVar3.b()) {
                                    arrayList = arrayList;
                                    z = true;
                                } else {
                                    arrayList2.add(new HeaderTreeView.a(area_level, null, hierarchyNodeB, area_level == area_levelB2));
                                }
                                if (hierarchyNodeB5 == null || z) {
                                    break;
                                }
                            } else {
                                arrayList2.add(new HeaderTreeView.a(area_level, hierarchyNodeB5, hierarchyNodeB, area_level == area_levelB2));
                            }
                        }
                        z = false;
                        if (hierarchyNodeB5 == null) {
                            break;
                        }
                        break;
                        break;
                    }
                    arrayList = arrayList;
                    i++;
                    arrayList = arrayList;
                }
                list = arrayList2;
            }
            RenderData renderData = new RenderData(null, null, null, null, null, false, 0, null, CommonSearchBar.STROKE_ALPHA_OPAQUE, null);
            renderData.setCommonRenderListData(y.j0(arrayList));
            m mVar8 = this.t;
            renderData.setSelectCode((mVar8 == null || (hierarchyNodeB3 = mVar8.b(area_levelB)) == null) ? null : hierarchyNodeB3.getCode());
            renderData.getPageParams().put("mDisplayNode", hierarchyNode);
            renderData.getPageParams().put("displayLevel", area_levelB);
            renderData.getPageParams().put("hasChild", Boolean.valueOf(kVar.b()));
            renderData.setHeaderNodes(list);
            if (i.a(this.h, "RegionSelectWithSearch")) {
                String str = this.f;
                ISurgeon iSurgeon3 = $surgeonFlag;
                boolean zSupport = InstrumentAPI.support(iSurgeon3, "-22294987");
                SelectCountryFragmentV2 selectCountryFragmentV2 = this.x;
                if (zSupport) {
                    Object[] objArr = new Object[2];
                    objArr[c2] = this;
                    objArr[c3] = str;
                    countryFlagRes = ((Integer) iSurgeon3.surgeon$dispatch("-22294987", objArr)).intValue();
                } else if (TextUtils.isEmpty(str)) {
                    countryFlagRes = 0;
                } else {
                    try {
                        List listE = tg0.e.q().e(selectCountryFragmentV2.getContext(), (String) null);
                        if (listE != null) {
                            for (Object obj2 : listE) {
                                Country country = (Country) obj2;
                                if (country != null && t.m(str, country.getC(), true)) {
                                    obj = obj2;
                                    break;
                                }
                            }
                            Country country2 = (Country) obj;
                            if (country2 != null) {
                                countryFlagRes = country2.getCountryFlagRes();
                            } else {
                                countryFlagRes = 0;
                            }
                        } else {
                            countryFlagRes = 0;
                        }
                    } catch (Exception e) {
                        c4 = 0;
                        com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
                        countryFlagRes = 0;
                    }
                }
                c4 = 0;
                renderData.setCountryFlagRes(countryFlagRes);
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "2077761619")) {
                    Object[] objArr2 = new Object[1];
                    objArr2[c4] = this;
                    strN = (String) iSurgeon4.surgeon$dispatch("2077761619", objArr2);
                } else {
                    CyPrCtPickerV2Params cyPrCtPickerV2Params = this.m;
                    if (cyPrCtPickerV2Params == null || (strN = cyPrCtPickerV2Params.getShipToCountryName()) == null || TextUtils.isEmpty(strN)) {
                        try {
                            strN = tg0.e.q().n(selectCountryFragmentV2.getContext(), this.f);
                        } catch (Exception unused) {
                            strN = this.f;
                        }
                    }
                }
                renderData.setCountryHeaderName(strN);
            }
            lVar.invoke(renderData);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(@Nullable Bundle bundle, @NotNull final jc0.b bVar) {
        ArrayList arrayList;
        List<? extends RegionListView.c> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1506935321")) {
            iSurgeon.surgeon$dispatch("1506935321", new Object[]{this, bundle, bVar});
            return;
        }
        boolean zA = i.a(this.h, "CountrySelect");
        SelectCountryFragmentV2 selectCountryFragmentV2 = this.x;
        if (zA) {
            l<RenderData, kotlin.l> lVar = new l<RenderData, kotlin.l>() { // from class: com.aliexpress.component.countrypickerv3.engine.CountrySelectEngine$requestMultipleLevelData$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((RenderData) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable RenderData renderData) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "756672084")) {
                        iSurgeon2.surgeon$dispatch("756672084", new Object[]{this, renderData});
                    } else {
                        bVar.invoke(q.b(renderData), 0);
                    }
                }
            };
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1173020407")) {
                iSurgeon2.surgeon$dispatch("-1173020407", new Object[]{this, bundle, lVar});
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "790592945")) {
                arrayList = (List) iSurgeon3.surgeon$dispatch("790592945", new Object[]{this, bundle});
            } else {
                arrayList = new ArrayList();
                try {
                    for (Country country : tg0.e.q().e(selectCountryFragmentV2.getContext(), (String) null)) {
                        if (country != null) {
                            arrayList.add(new CountryRegionData(country));
                        }
                    }
                } catch (Exception e) {
                    com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
                }
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "955081326")) {
                list = (List) iSurgeon4.surgeon$dispatch("955081326", new Object[]{this, bundle});
            } else {
                ArrayList arrayList2 = new ArrayList();
                try {
                    if (this.a) {
                        for (Country country2 : tg0.e.q().p(selectCountryFragmentV2.getContext())) {
                            if (country2 != null) {
                                arrayList2.add(new CountryRegionData(country2));
                            }
                        }
                    }
                } catch (Exception e2) {
                    com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
                }
                list = arrayList2;
            }
            RenderData renderData = new RenderData(null, null, null, null, null, false, 0, null, CommonSearchBar.STROKE_ALPHA_OPAQUE, null);
            renderData.setHotRenderList(list);
            renderData.setCommonRenderListData(arrayList);
            renderData.setSelectCode(this.f);
            lVar.invoke(renderData);
            return;
        }
        if (i.a(this.h, "RegineSelect")) {
            k(bundle, bVar);
            return;
        }
        if (i.a(this.h, "CommonSelect")) {
            l<RenderData, kotlin.l> lVar2 = new l<RenderData, kotlin.l>() { // from class: com.aliexpress.component.countrypickerv3.engine.CountrySelectEngine$requestMultipleLevelData$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((RenderData) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable RenderData renderData2) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "1710900979")) {
                        iSurgeon5.surgeon$dispatch("1710900979", new Object[]{this, renderData2});
                    } else {
                        bVar.invoke(q.b(renderData2), 0);
                    }
                }
            };
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1796355005")) {
                iSurgeon5.surgeon$dispatch("-1796355005", new Object[]{this, bundle, lVar2});
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            try {
                for (String str : (ArrayList) JSON.parseObject(bundle != null ? bundle.getString("ARG_SELECT_LIST") : null, new TypeReference<ArrayList<String>>() { // from class: com.aliexpress.component.countrypickerv3.engine.CountrySelectEngine$handleZipCodeList$1$pdList$1
                }, new Feature[0])) {
                    if (!TextUtils.isEmpty(str)) {
                        arrayList3.add(new ZipCodeRegionData(str));
                    }
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
            RenderData renderData2 = new RenderData(null, null, null, null, null, false, 0, null, CommonSearchBar.STROKE_ALPHA_OPAQUE, null);
            renderData2.setCommonRenderListData(arrayList3);
            renderData2.setSelectCode(this.f);
            lVar2.invoke(renderData2);
            return;
        }
        if (!i.a(this.h, "CommonSearch")) {
            if (i.a(this.h, "RegionSelectWithSearch")) {
                k(bundle, bVar);
                return;
            }
            return;
        }
        l<RenderData, kotlin.l> lVar3 = new l<RenderData, kotlin.l>() { // from class: com.aliexpress.component.countrypickerv3.engine.CountrySelectEngine$requestMultipleLevelData$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RenderData) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable RenderData renderData3) {
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-1629837422")) {
                    iSurgeon6.surgeon$dispatch("-1629837422", new Object[]{this, renderData3});
                } else {
                    bVar.invoke(q.b(renderData3), 0);
                }
            }
        };
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1883596634")) {
            iSurgeon6.surgeon$dispatch("-1883596634", new Object[]{this, bundle, lVar3});
            return;
        }
        Serializable serializable = bundle != null ? bundle.getSerializable(ShippingAddressSelectV2Activity.INSTANCE.a()) : null;
        if (!(serializable instanceof CyPrCtPickerV2Params)) {
            serializable = null;
        }
        CyPrCtPickerV2Params cyPrCtPickerV2Params = (CyPrCtPickerV2Params) serializable;
        this.m = cyPrCtPickerV2Params;
        if (cyPrCtPickerV2Params == null) {
            selectCountryFragmentV2.finishActivity();
            return;
        }
        m mVarD = m.b.d(cyPrCtPickerV2Params.getSelectedAddress());
        this.t = mVarD;
        if (mVarD == null || !mVarD.h()) {
            selectCountryFragmentV2.finishActivity();
            return;
        }
        m mVar = this.t;
        if ((mVar != null ? mVar.c() : null) == null) {
            selectCountryFragmentV2.finishActivity();
            return;
        }
        RenderData renderData3 = new RenderData(null, null, null, null, null, false, 0, null, CommonSearchBar.STROKE_ALPHA_OPAQUE, null);
        renderData3.setCommonRenderListData(new ArrayList());
        renderData3.setSelectCode(null);
        lVar3.invoke(renderData3);
    }

    public final void t(boolean z, @Nullable SearchItemData searchItemData) {
        String reqSource;
        String code;
        SelectedAddress selectedAddress;
        SelectedNodeInfo firstLevel;
        Map map;
        Map map2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948069388")) {
            iSurgeon.surgeon$dispatch("1948069388", new Object[]{this, Boolean.FALSE, Boolean.valueOf(z), searchItemData});
            return;
        }
        if (this.m == null) {
            return;
        }
        CyPrCtPickerV2ResultParams.a aVar = new CyPrCtPickerV2ResultParams.a();
        CyPrCtPickerV2Params cyPrCtPickerV2Params = this.m;
        if (cyPrCtPickerV2Params == null) {
            i.m();
            throw null;
        }
        aVar.b(cyPrCtPickerV2Params.getEcho()).e(CyPrCtPickerV2ResultParams.TYPE_NORMAL);
        m mVar = this.t;
        SelectedAddress selectedAddressA = mVar != null ? mVar.a() : null;
        aVar.d(selectedAddressA);
        aVar.c(searchItemData != null ? searchItemData.getPostCode() : null);
        int iCeil = (int) Math.ceil(((System.currentTimeMillis() - this.n) * 1.0d) / 1000);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CyPrCtPickerV2Params cyPrCtPickerV2Params2 = this.m;
        if (cyPrCtPickerV2Params2 == null) {
            i.m();
            throw null;
        }
        HashMap<String, String> customEventExtraStatisParams = cyPrCtPickerV2Params2.getCustomEventExtraStatisParams();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1665635447")) {
            iSurgeon2.surgeon$dispatch("-1665635447", new Object[]{this, linkedHashMap, customEventExtraStatisParams});
        } else if (customEventExtraStatisParams != null && !customEventExtraStatisParams.isEmpty()) {
            linkedHashMap.putAll(customEventExtraStatisParams);
        }
        linkedHashMap.put("pageStay", String.valueOf(iCeil));
        CyPrCtPickerV2Params cyPrCtPickerV2Params3 = this.m;
        if (cyPrCtPickerV2Params3 == null) {
            i.m();
            throw null;
        }
        if (TextUtils.isEmpty(cyPrCtPickerV2Params3.getReqSource())) {
            reqSource = CyPrCtPickerV2ResultParams.TYPE_OTHER;
        } else {
            CyPrCtPickerV2Params cyPrCtPickerV2Params4 = this.m;
            if (cyPrCtPickerV2Params4 == null) {
                i.m();
                throw null;
            }
            reqSource = cyPrCtPickerV2Params4.getReqSource();
            if (reqSource == null) {
                i.m();
                throw null;
            }
        }
        linkedHashMap.put("reqSource", reqSource);
        linkedHashMap.put("actionType", "OK");
        linkedHashMap.put("itemType", CyPrCtPickerV2ResultParams.TYPE_NORMAL);
        linkedHashMap.put("topType", z ? OrderSearchActivity.CLICK_CONTROL_SPM : "region");
        String strE = e(1);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "393540572")) {
            code = (String) iSurgeon3.surgeon$dispatch("393540572", new Object[]{this});
        } else {
            CyPrCtPickerV2Params cyPrCtPickerV2Params5 = this.m;
            if (cyPrCtPickerV2Params5 == null || (selectedAddress = cyPrCtPickerV2Params5.getSelectedAddress()) == null || (firstLevel = selectedAddress.getFirstLevel()) == null || !firstLevel.isValid()) {
                code = InitSecurityBridge.BLANK_STRING;
            } else {
                code = firstLevel.getCode();
                if (code == null) {
                    i.m();
                    throw null;
                }
            }
        }
        linkedHashMap.put(strE, code);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-2136864831")) {
            map = (Map) iSurgeon4.surgeon$dispatch("-2136864831", new Object[]{this, selectedAddressA, Boolean.FALSE});
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (selectedAddressA != null) {
                linkedHashMap2.putAll(g(selectedAddressA.getSecondLevel(), 2));
                linkedHashMap2.putAll(g(selectedAddressA.getThirdLevel(), 3));
                linkedHashMap2.putAll(g(selectedAddressA.getFouthLevel(), 4));
            }
            map = linkedHashMap2;
        }
        linkedHashMap.putAll(map);
        CyPrCtPickerV2Params cyPrCtPickerV2Params6 = this.m;
        if (cyPrCtPickerV2Params6 == null) {
            i.m();
            throw null;
        }
        SelectedAddress selectedAddress2 = cyPrCtPickerV2Params6.getSelectedAddress();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1161487161")) {
            map2 = (Map) iSurgeon5.surgeon$dispatch("1161487161", new Object[]{this, selectedAddress2});
        } else {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            if (selectedAddress2 != null) {
                linkedHashMap3.putAll(h(selectedAddress2.getFirstLevel(), 1));
                linkedHashMap3.putAll(h(selectedAddress2.getSecondLevel(), 2));
                linkedHashMap3.putAll(h(selectedAddress2.getThirdLevel(), 3));
                linkedHashMap3.putAll(h(selectedAddress2.getFouthLevel(), 4));
            }
            map2 = linkedHashMap3;
        }
        linkedHashMap.putAll(map2);
        HashMap<String, String> map3 = this.l;
        if (map3 != null) {
            linkedHashMap.putAll(map3);
        }
        String postCode = searchItemData != null ? searchItemData.getPostCode() : null;
        if (postCode != null && postCode.length() != 0) {
            linkedHashMap.put("zipCode", postCode);
        }
        ke.i.u("AEAddressCascadeSelect", linkedHashMap);
        String page = this.x.getPage();
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("bizName", this.j)});
        HashMap<String, String> map4 = this.l;
        if (map4 != null) {
            linkedHashMapK.putAll(map4);
        }
        if (postCode != null && postCode.length() != 0) {
            linkedHashMapK.put("zipCode", postCode);
        }
        ke.i.F(page, "AddressSelectorResultClick", linkedHashMapK);
        SelectCountryFragmentV2.a aVar2 = this.g;
        if (aVar2 != null) {
            aVar2.onCountryItemClickListener(-1, kc0.c.a.c(aVar.a()));
        }
    }
}
