package com.aliexpress.component.countrypickerv2;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.t;
import androidx.appcompat.view.menu.c;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypicker.e;
import com.aliexpress.component.countrypickerv2.pojo.SearchItemData;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.utils.a;
import com.aliexpress.service.utils.l;
import hc0.h;
import hc0.k;
import hc0.m;
import hc0.n;
import hc0.o;
import hc0.p;
import hc0.q;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 82\u00020\u00012\u00020\u00022\u00020\u0003:\u00014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010 \u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u001b\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\"0\u000eH\u0016¢\u0006\u0004\b#\u0010\u0011J\u0019\u0010%\u001a\u0004\u0018\u00010\u00152\u0006\u0010$\u001a\u00020\u0015H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00010\u00152\u0006\u0010$\u001a\u00020\u0015H\u0016¢\u0006\u0004\b'\u0010&J\u0017\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\u0005R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00107\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u0013¨\u00069"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/ShippingAddressSelectV2Activity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Lcom/aliexpress/component/countrypickerv2/AreaInfoListFragment$a;", "Lcom/aliexpress/component/countrypickerv2/AreaInfoListFragment$c;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", InitSecurityBridge.BLANK_STRING, "needTrack", "()Z", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "getKvMap", "()Ljava/util/Map;", "getPage", "()Ljava/lang/String;", "onBackPressed", "Lcom/aliexpress/component/countrypickerv2/HierarchyNode;", "displayNode", "hasChildren", "onNodeSelected", "(Lcom/aliexpress/component/countrypickerv2/HierarchyNode;Z)V", "onInitSuc", "(Lcom/aliexpress/component/countrypickerv2/HierarchyNode;)V", "isOther", "isFromSearch", "Lcom/aliexpress/component/countrypickerv2/pojo/SearchItemData;", "searchItemData", "sendSucCallback", "(ZZLcom/aliexpress/component/countrypickerv2/pojo/SearchItemData;)V", "Lhc0/k;", "getCacheMap", "curDisplayNode", "getChildHierarchyNode", "(Lcom/aliexpress/component/countrypickerv2/HierarchyNode;)Lcom/aliexpress/component/countrypickerv2/HierarchyNode;", "getParentHierarchyNode", "Lcom/aliexpress/component/countrypickerv2/AreaInfoListFragment$Status;", "currentStatus", "onStatusChanged", "(Lcom/aliexpress/component/countrypickerv2/AreaInfoListFragment$Status;)V", "finish", "Lcom/aliexpress/component/countrypickerv2/CyPrCtPickerV2Params;", "inputParams", "Lcom/aliexpress/component/countrypickerv2/CyPrCtPickerV2Params;", "getInputParams", "()Lcom/aliexpress/component/countrypickerv2/CyPrCtPickerV2Params;", "setInputParams", "(Lcom/aliexpress/component/countrypickerv2/CyPrCtPickerV2Params;)V", "a", "Ljava/lang/String;", "getSearchTag", "searchTag", "Companion", "library_release"}, k = 1, mv = {1, 4, 0})
public final class ShippingAddressSelectV2Activity extends AEBasicActivity implements AreaInfoListFragment.a, AreaInfoListFragment.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    public boolean c;
    public m d;
    public AreaInfoListFragment e;
    public long f;
    public AreaSearchFragment g;
    public HashMap i;

    @NotNull
    public CyPrCtPickerV2Params inputParams;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String searchTag = "search_fragment_tag";
    public final LinkedHashMap b = new LinkedHashMap();
    public final b h = new b();

    /* JADX INFO: renamed from: com.aliexpress.component.countrypickerv2.ShippingAddressSelectV2Activity$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-276607018") ? (String) iSurgeon.surgeon$dispatch("-276607018", new Object[]{this}) : ShippingAddressSelectV2Activity.access$getEXTRA_INPUT_PARAM$cp();
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1492360605")) {
                iSurgeon.surgeon$dispatch("1492360605", new Object[]{this});
            } else {
                ShippingAddressSelectV2Activity.this.v("btn");
            }
        }

        public final void b(@NotNull h hVar, int i, int i2) {
            String code;
            String displayName;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2020859574")) {
                iSurgeon.surgeon$dispatch("-2020859574", new Object[]{this, hVar, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            i.g(hVar, "item");
            ShippingAddressSelectV2Activity shippingAddressSelectV2Activity = ShippingAddressSelectV2Activity.this;
            shippingAddressSelectV2Activity.v(null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            shippingAddressSelectV2Activity.n(linkedHashMap, shippingAddressSelectV2Activity.getInputParams().getClickExtraStatisParams());
            linkedHashMap.put("itemType", hVar.c() ? CyPrCtPickerV2ResultParams.TYPE_OTHER : CyPrCtPickerV2ResultParams.TYPE_NORMAL);
            linkedHashMap.put("searchResultPosition", String.valueOf(i));
            linkedHashMap.put("searchResultCount", String.valueOf(i2));
            if (hVar.c()) {
                linkedHashMap.put(shippingAddressSelectV2Activity.o(1), shippingAddressSelectV2Activity.t());
                ke.i.F(shippingAddressSelectV2Activity.getPage(), "AEAddressCascadeSearchResultItemClick", linkedHashMap);
                shippingAddressSelectV2Activity.sendSucCallback(true, true, hVar.a().getData());
                return;
            }
            HierarchyNode hierarchyNodeB = ShippingAddressSelectV2Activity.access$getMHierarchyTree$p(shippingAddressSelectV2Activity).b(AREA_LEVEL.FIRST_LEVEL);
            if (hierarchyNodeB != null) {
                code = hierarchyNodeB.getCode();
                displayName = hierarchyNodeB.getDisplayName();
            } else {
                code = InitSecurityBridge.BLANK_STRING;
                displayName = InitSecurityBridge.BLANK_STRING;
            }
            m mVarA = m.b.a(code, displayName, hVar.a());
            if (mVarA != null) {
                shippingAddressSelectV2Activity.d = mVarA;
                linkedHashMap.putAll(shippingAddressSelectV2Activity.q(ShippingAddressSelectV2Activity.access$getMHierarchyTree$p(shippingAddressSelectV2Activity).a(), true));
                SearchItemData data = hVar.a().getData();
                if (data != null) {
                    linkedHashMap.put("isFinalNode", String.valueOf(data.isLeaf()));
                    ke.i.F(shippingAddressSelectV2Activity.getPage(), "AEAddressCascadeSearchResultItemClick", linkedHashMap);
                    if (data.isLeaf()) {
                        shippingAddressSelectV2Activity.sendSucCallback(false, true, data);
                    } else {
                        shippingAddressSelectV2Activity.u(true);
                    }
                }
            }
        }
    }

    public static final /* synthetic */ String access$getEXTRA_INPUT_PARAM$cp() {
        return "extra_input_param";
    }

    public static final /* synthetic */ AreaInfoListFragment access$getFragment$p(ShippingAddressSelectV2Activity shippingAddressSelectV2Activity) {
        AreaInfoListFragment areaInfoListFragment = shippingAddressSelectV2Activity.e;
        if (areaInfoListFragment != null) {
            return areaInfoListFragment;
        }
        i.o("fragment");
        throw null;
    }

    public static final /* synthetic */ m access$getMHierarchyTree$p(ShippingAddressSelectV2Activity shippingAddressSelectV2Activity) {
        m mVar = shippingAddressSelectV2Activity.d;
        if (mVar != null) {
            return mVar;
        }
        i.o("mHierarchyTree");
        throw null;
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-885781146")) {
            iSurgeon.surgeon$dispatch("-885781146", new Object[]{this});
            return;
        }
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "700446316")) {
            return (View) iSurgeon.surgeon$dispatch("700446316", new Object[]{this, Integer.valueOf(i)});
        }
        if (this.i == null) {
            this.i = new HashMap();
        }
        View view = (View) this.i.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.i.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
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
    public void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-501476814")) {
            iSurgeon.surgeon$dispatch("-501476814", new Object[]{this});
        } else {
            a.m(this, (HeaderTreeView) _$_findCachedViewById(2131364703));
            super/*com.aliexpress.framework.AlgBaseActivity*/.finish();
        }
    }

    @Override // com.aliexpress.component.countrypickerv2.AreaInfoListFragment.a
    @NotNull
    public Map<String, k> getCacheMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-104830774") ? (Map) iSurgeon.surgeon$dispatch("-104830774", new Object[]{this}) : this.b;
    }

    @Override // com.aliexpress.component.countrypickerv2.AreaInfoListFragment.a
    @Nullable
    public HierarchyNode getChildHierarchyNode(@NotNull HierarchyNode curDisplayNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1069848834")) {
            return (HierarchyNode) iSurgeon.surgeon$dispatch("1069848834", new Object[]{this, curDisplayNode});
        }
        i.g(curDisplayNode, "curDisplayNode");
        m mVar = this.d;
        if (mVar == null) {
            i.o("mHierarchyTree");
            throw null;
        }
        HierarchyNode hierarchyNodeB = mVar.b(curDisplayNode.getAreaLevel());
        if (hierarchyNodeB == null || !TextUtils.equals(hierarchyNodeB.getCode(), curDisplayNode.getCode())) {
            return null;
        }
        m mVar2 = this.d;
        if (mVar2 != null) {
            return mVar2.d(curDisplayNode.getAreaLevel());
        }
        i.o("mHierarchyTree");
        throw null;
    }

    @NotNull
    public final CyPrCtPickerV2Params getInputParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-312170413")) {
            return (CyPrCtPickerV2Params) iSurgeon.surgeon$dispatch("-312170413", new Object[]{this});
        }
        CyPrCtPickerV2Params cyPrCtPickerV2Params = this.inputParams;
        if (cyPrCtPickerV2Params != null) {
            return cyPrCtPickerV2Params;
        }
        i.o("inputParams");
        throw null;
    }

    @NotNull
    public Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192599489")) {
            return (Map) iSurgeon.surgeon$dispatch("-1192599489", new Object[]{this});
        }
        if (!this.c) {
            Map<String, String> kvMap = super/*com.aliexpress.framework.AlgBaseActivity*/.getKvMap();
            i.b(kvMap, "super.getKvMap()");
            return kvMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CyPrCtPickerV2Params cyPrCtPickerV2Params = this.inputParams;
        if (cyPrCtPickerV2Params == null) {
            i.o("inputParams");
            throw null;
        }
        HashMap<String, String> pageExtraStatisParams = cyPrCtPickerV2Params.getPageExtraStatisParams();
        if (pageExtraStatisParams != null && !pageExtraStatisParams.isEmpty()) {
            linkedHashMap.putAll(pageExtraStatisParams);
        }
        linkedHashMap.put("reqCountryCode", t());
        return linkedHashMap;
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1849699456") ? (String) iSurgeon.surgeon$dispatch("1849699456", new Object[]{this}) : "AddressCascade";
    }

    @Override // com.aliexpress.component.countrypickerv2.AreaInfoListFragment.a
    @Nullable
    public HierarchyNode getParentHierarchyNode(@NotNull HierarchyNode curDisplayNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1856813272")) {
            return (HierarchyNode) iSurgeon.surgeon$dispatch("-1856813272", new Object[]{this, curDisplayNode});
        }
        i.g(curDisplayNode, "curDisplayNode");
        m mVar = this.d;
        if (mVar == null) {
            i.o("mHierarchyTree");
            throw null;
        }
        HierarchyNode hierarchyNodeB = mVar.b(curDisplayNode.getAreaLevel());
        if (hierarchyNodeB == null || !TextUtils.equals(hierarchyNodeB.getCode(), curDisplayNode.getCode())) {
            return null;
        }
        m mVar2 = this.d;
        if (mVar2 != null) {
            return mVar2.e(curDisplayNode.getAreaLevel());
        }
        i.o("mHierarchyTree");
        throw null;
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    @NotNull
    public final String getSearchTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-872507465") ? (String) iSurgeon.surgeon$dispatch("-872507465", new Object[]{this}) : this.searchTag;
    }

    public final void n(Map<String, String> map, Map<String, String> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1689706849")) {
            iSurgeon.surgeon$dispatch("-1689706849", new Object[]{this, map, map2});
        } else {
            if (map2 == null || map2.isEmpty()) {
                return;
            }
            map.putAll(map2);
        }
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269337900")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-269337900", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final String o(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "655557127") ? (String) iSurgeon.surgeon$dispatch("655557127", new Object[]{this, Integer.valueOf(i)}) : c.a(i, "respLevel");
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1461489175")) {
            iSurgeon.surgeon$dispatch("-1461489175", new Object[]{this});
        } else if (this.g != null) {
            v("imeBack");
        } else {
            w(false);
            super.onBackPressed();
        }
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
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1613014390")) {
            iSurgeon.surgeon$dispatch("-1613014390", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        this.f = System.currentTimeMillis();
        Intent intent = getIntent();
        i.b(intent, "intent");
        Bundle extras = intent.getExtras();
        Serializable serializable = extras != null ? extras.getSerializable("extra_input_param") : null;
        if (!(serializable instanceof CyPrCtPickerV2Params)) {
            serializable = null;
        }
        CyPrCtPickerV2Params cyPrCtPickerV2Params = (CyPrCtPickerV2Params) serializable;
        if (cyPrCtPickerV2Params == null) {
            finish();
            return;
        }
        this.c = true;
        this.inputParams = cyPrCtPickerV2Params;
        setContentView(2131558990);
        e.a(this);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1756917600")) {
            iSurgeon2.surgeon$dispatch("1756917600", new Object[]{this});
        } else {
            ((ImageView) _$_findCachedViewById(2131364161)).setOnClickListener(new o(this));
            ((HeaderTreeView) _$_findCachedViewById(2131364703)).setNodeClickListener(new p(this));
            ((RelativeLayout) _$_findCachedViewById(2131366054)).setOnClickListener(new q(this));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "585455755")) {
            iSurgeon3.surgeon$dispatch("585455755", new Object[]{this});
            return;
        }
        CyPrCtPickerV2Params cyPrCtPickerV2Params2 = this.inputParams;
        if (cyPrCtPickerV2Params2 == null) {
            i.o("inputParams");
            throw null;
        }
        String title = cyPrCtPickerV2Params2.getTitle();
        if (title != null) {
            TextView textView = (TextView) _$_findCachedViewById(2131362893);
            i.b(textView, "component_countrypicker_tv_title");
            textView.setText(title);
        }
        m.a aVar = m.b;
        CyPrCtPickerV2Params cyPrCtPickerV2Params3 = this.inputParams;
        if (cyPrCtPickerV2Params3 == null) {
            i.o("inputParams");
            throw null;
        }
        m mVarD = aVar.d(cyPrCtPickerV2Params3.getSelectedAddress());
        if (mVarD == null || !mVarD.h()) {
            finish();
            return;
        }
        this.d = mVarD;
        String string = getResources().getString(2131890787);
        i.b(string, "resources.getString(R.st…vey_entrance_title_begin)");
        String string2 = getResources().getString(2131890788);
        i.b(string2, "resources.getString(R.st…urvey_entrance_title_end)");
        String string3 = getResources().getString(2131890795);
        i.b(string3, "resources.getString(R.st…dress_v2_header_tip_link)");
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
            TextView textView2 = (TextView) _$_findCachedViewById(2131367456);
            i.b(textView2, "tv_header_tip");
            textView2.setVisibility(8);
            return;
        }
        try {
            SpannableString spannableString = new SpannableString(string.concat(string2));
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#2277FF")), string.length(), string.length() + string2.length(), 33);
            ((TextView) _$_findCachedViewById(2131367456)).setText(spannableString);
            ((TextView) _$_findCachedViewById(2131367456)).setOnClickListener(new n(this, string3));
            TextView textView3 = (TextView) _$_findCachedViewById(2131367456);
            i.b(textView3, "tv_header_tip");
            textView3.setVisibility(0);
        } catch (Exception e) {
            l.d("ShippingAddressSelectActivity", e, new Object[0]);
        }
        u(false);
    }

    @Override // com.aliexpress.component.countrypickerv2.AreaInfoListFragment.c
    public void onInitSuc(@NotNull HierarchyNode displayNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1951371099")) {
            iSurgeon.surgeon$dispatch("1951371099", new Object[]{this, displayNode});
            return;
        }
        i.g(displayNode, "displayNode");
        HeaderTreeView headerTreeView = (HeaderTreeView) _$_findCachedViewById(2131364703);
        i.b(headerTreeView, "ll_hierarchy_tree");
        headerTreeView.setVisibility(0);
        x(displayNode);
    }

    @Override // com.aliexpress.component.countrypickerv2.AreaInfoListFragment.c
    public void onNodeSelected(@NotNull HierarchyNode displayNode, boolean hasChildren) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "3590019")) {
            iSurgeon.surgeon$dispatch("3590019", new Object[]{this, displayNode, Boolean.valueOf(hasChildren)});
            return;
        }
        i.g(displayNode, "displayNode");
        m mVar = this.d;
        if (mVar == null) {
            i.o("mHierarchyTree");
            throw null;
        }
        HierarchyNode hierarchyNodeB = mVar.b(displayNode.getAreaLevel());
        if (hierarchyNodeB == null) {
            if (AREA_LEVEL.INSTANCE.c(displayNode.getAreaLevel()) != null) {
                m mVar2 = this.d;
                if (mVar2 == null) {
                    i.o("mHierarchyTree");
                    throw null;
                }
                mVar2.g(displayNode.getAreaLevel(), displayNode);
            }
        } else if (!i.a(hierarchyNodeB.getCode(), displayNode.getCode())) {
            m mVar3 = this.d;
            if (mVar3 == null) {
                i.o("mHierarchyTree");
                throw null;
            }
            mVar3.i(hierarchyNodeB.getAreaLevel());
            m mVar4 = this.d;
            if (mVar4 == null) {
                i.o("mHierarchyTree");
                throw null;
            }
            mVar4.g(displayNode.getAreaLevel(), displayNode);
        }
        x(displayNode);
        if (hasChildren) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2067987210")) {
            iSurgeon2.surgeon$dispatch("2067987210", new Object[]{this});
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            CyPrCtPickerV2Params cyPrCtPickerV2Params = this.inputParams;
            if (cyPrCtPickerV2Params == null) {
                i.o("inputParams");
                throw null;
            }
            n(linkedHashMap, cyPrCtPickerV2Params.getClickExtraStatisParams());
            m mVar5 = this.d;
            if (mVar5 == null) {
                i.o("mHierarchyTree");
                throw null;
            }
            SelectedAddress selectedAddressA = mVar5.a();
            if (selectedAddressA != null) {
                linkedHashMap.putAll(q(selectedAddressA, true));
            }
            ke.i.F(getPage(), "AEAddressCascadeRegionFinalNodeClick", linkedHashMap);
        }
        sendSucCallback(false, false, null);
    }

    @Override // com.aliexpress.component.countrypickerv2.AreaInfoListFragment.c
    public void onStatusChanged(@NotNull AreaInfoListFragment.Status currentStatus) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-988478732")) {
            iSurgeon.surgeon$dispatch("-988478732", new Object[]{this, currentStatus});
            return;
        }
        i.g(currentStatus, "currentStatus");
        if (currentStatus == AreaInfoListFragment.Status.SUC) {
            ((HeaderTreeView) _$_findCachedViewById(2131364703)).enableTouchEventDispatch(true);
        } else {
            ((HeaderTreeView) _$_findCachedViewById(2131364703)).enableTouchEventDispatch(false);
        }
    }

    public final Map<? extends String, String> p(SelectedAddress selectedAddress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-597240093")) {
            return (Map) iSurgeon.surgeon$dispatch("-597240093", new Object[]{this, selectedAddress});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (selectedAddress != null) {
            linkedHashMap.putAll(s(selectedAddress.getFirstLevel(), 1));
            linkedHashMap.putAll(s(selectedAddress.getSecondLevel(), 2));
            linkedHashMap.putAll(s(selectedAddress.getThirdLevel(), 3));
            linkedHashMap.putAll(s(selectedAddress.getFouthLevel(), 4));
        }
        return linkedHashMap;
    }

    public final Map<String, String> q(SelectedAddress selectedAddress, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-56641301")) {
            return (Map) iSurgeon.surgeon$dispatch("-56641301", new Object[]{this, selectedAddress, Boolean.valueOf(z)});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (selectedAddress != null) {
            if (z) {
                linkedHashMap.putAll(r(selectedAddress.getFirstLevel(), 1));
            }
            linkedHashMap.putAll(r(selectedAddress.getSecondLevel(), 2));
            linkedHashMap.putAll(r(selectedAddress.getThirdLevel(), 3));
            linkedHashMap.putAll(r(selectedAddress.getFouthLevel(), 4));
        }
        return linkedHashMap;
    }

    public final Map<String, String> r(SelectedNodeInfo selectedNodeInfo, int i) {
        String code;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1411228561")) {
            return (Map) iSurgeon.surgeon$dispatch("1411228561", new Object[]{this, selectedNodeInfo, Integer.valueOf(i)});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (selectedNodeInfo != null) {
            String strO = o(i);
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

    public final Map<String, String> s(SelectedNodeInfo selectedNodeInfo, int i) {
        String code;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1841607997")) {
            return (Map) iSurgeon.surgeon$dispatch("1841607997", new Object[]{this, selectedNodeInfo, Integer.valueOf(i)});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (selectedNodeInfo != null) {
            String strA = c.a(i, "reqLevel");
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
    public final void sendSucCallback(boolean isOther, boolean isFromSearch, @Nullable SearchItemData searchItemData) {
        SelectedAddress selectedAddressA;
        String reqSource;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1654230218")) {
            iSurgeon.surgeon$dispatch("-1654230218", new Object[]{this, Boolean.valueOf(isOther), Boolean.valueOf(isFromSearch), searchItemData});
            return;
        }
        if (this.inputParams == null) {
            i.o("inputParams");
            throw null;
        }
        CyPrCtPickerV2ResultParams.a aVar = new CyPrCtPickerV2ResultParams.a();
        CyPrCtPickerV2Params cyPrCtPickerV2Params = this.inputParams;
        if (cyPrCtPickerV2Params == null) {
            i.o("inputParams");
            throw null;
        }
        CyPrCtPickerV2ResultParams.a aVarB = aVar.b(cyPrCtPickerV2Params.getEcho());
        String str = CyPrCtPickerV2ResultParams.TYPE_NORMAL;
        aVarB.e(isOther ? CyPrCtPickerV2ResultParams.TYPE_OTHER : CyPrCtPickerV2ResultParams.TYPE_NORMAL);
        if (isOther) {
            selectedAddressA = null;
        } else {
            m mVar = this.d;
            if (mVar == null) {
                i.o("mHierarchyTree");
                throw null;
            }
            selectedAddressA = mVar.a();
            aVar.d(selectedAddressA);
        }
        aVar.c(searchItemData != null ? searchItemData.getPostCode() : null);
        int iCeil = (int) Math.ceil(((System.currentTimeMillis() - this.f) * 1.0d) / 1000);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CyPrCtPickerV2Params cyPrCtPickerV2Params2 = this.inputParams;
        if (cyPrCtPickerV2Params2 == null) {
            i.o("inputParams");
            throw null;
        }
        n(linkedHashMap, cyPrCtPickerV2Params2.getCustomEventExtraStatisParams());
        linkedHashMap.put("pageStay", String.valueOf(iCeil));
        CyPrCtPickerV2Params cyPrCtPickerV2Params3 = this.inputParams;
        if (cyPrCtPickerV2Params3 == null) {
            i.o("inputParams");
            throw null;
        }
        if (TextUtils.isEmpty(cyPrCtPickerV2Params3.getReqSource())) {
            reqSource = CyPrCtPickerV2ResultParams.TYPE_OTHER;
        } else {
            CyPrCtPickerV2Params cyPrCtPickerV2Params4 = this.inputParams;
            if (cyPrCtPickerV2Params4 == null) {
                i.o("inputParams");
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
        if (isOther) {
            str = CyPrCtPickerV2ResultParams.TYPE_OTHER;
        }
        linkedHashMap.put("itemType", str);
        linkedHashMap.put("topType", isFromSearch ? OrderSearchActivity.CLICK_CONTROL_SPM : "region");
        linkedHashMap.put(o(1), t());
        linkedHashMap.putAll(q(selectedAddressA, false));
        CyPrCtPickerV2Params cyPrCtPickerV2Params5 = this.inputParams;
        if (cyPrCtPickerV2Params5 == null) {
            i.o("inputParams");
            throw null;
        }
        linkedHashMap.putAll(p(cyPrCtPickerV2Params5.getSelectedAddress()));
        ke.i.u("AEAddressCascadeSelect", linkedHashMap);
        setResult(-1, hc0.l.a.b(aVar.a()));
        finish();
    }

    public final void setInputParams(@NotNull CyPrCtPickerV2Params cyPrCtPickerV2Params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "32840673")) {
            iSurgeon.surgeon$dispatch("32840673", new Object[]{this, cyPrCtPickerV2Params});
        } else {
            i.g(cyPrCtPickerV2Params, "<set-?>");
            this.inputParams = cyPrCtPickerV2Params;
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }

    public final String t() {
        SelectedNodeInfo firstLevel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "369469170")) {
            return (String) iSurgeon.surgeon$dispatch("369469170", new Object[]{this});
        }
        if (!this.c) {
            return InitSecurityBridge.BLANK_STRING;
        }
        CyPrCtPickerV2Params cyPrCtPickerV2Params = this.inputParams;
        if (cyPrCtPickerV2Params == null) {
            i.o("inputParams");
            throw null;
        }
        SelectedAddress selectedAddress = cyPrCtPickerV2Params.getSelectedAddress();
        if (selectedAddress == null || (firstLevel = selectedAddress.getFirstLevel()) == null || !firstLevel.isValid()) {
            return InitSecurityBridge.BLANK_STRING;
        }
        String code = firstLevel.getCode();
        if (code != null) {
            return code;
        }
        i.m();
        throw null;
    }

    public final void u(boolean z) {
        boolean zA;
        int index;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "498421867")) {
            iSurgeon.surgeon$dispatch("498421867", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        m mVar = this.d;
        if (mVar == null) {
            i.o("mHierarchyTree");
            throw null;
        }
        HierarchyNode hierarchyNodeC = mVar.c();
        if (hierarchyNodeC == null) {
            finish();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-739412414")) {
            zA = ((Boolean) iSurgeon2.surgeon$dispatch("-739412414", new Object[]{this})).booleanValue();
        } else {
            CyPrCtPickerV2Params cyPrCtPickerV2Params = this.inputParams;
            if (cyPrCtPickerV2Params == null) {
                i.o("inputParams");
                throw null;
            }
            JSONObject extraParams = cyPrCtPickerV2Params.getExtraParams();
            zA = i.a(extraParams != null ? extraParams.getString("bizType") : null, "searchCityAndCode");
        }
        if (zA) {
            y();
            return;
        }
        if (z) {
            index = hierarchyNodeC.getAreaLevel().getIndex();
        } else {
            CyPrCtPickerV2Params cyPrCtPickerV2Params2 = this.inputParams;
            if (cyPrCtPickerV2Params2 == null) {
                i.o("inputParams");
                throw null;
            }
            index = Math.min(cyPrCtPickerV2Params2.getNavIndex(), hierarchyNodeC.getAreaLevel().getIndex());
        }
        AREA_LEVEL area_levelE = AREA_LEVEL.INSTANCE.e(index);
        if (area_levelE != null) {
            m mVar2 = this.d;
            if (mVar2 == null) {
                i.o("mHierarchyTree");
                throw null;
            }
            HierarchyNode hierarchyNodeB = mVar2.b(area_levelE);
            if (hierarchyNodeB != null) {
                m mVar3 = this.d;
                if (mVar3 == null) {
                    i.o("mHierarchyTree");
                    throw null;
                }
                HierarchyNode hierarchyNodeB2 = mVar3.b(AREA_LEVEL.FIRST_LEVEL);
                if (hierarchyNodeB2 != null) {
                    String code = hierarchyNodeB2.getCode();
                    AreaInfoListFragment.b bVar = AreaInfoListFragment.r;
                    CyPrCtPickerV2Params cyPrCtPickerV2Params3 = this.inputParams;
                    if (cyPrCtPickerV2Params3 == null) {
                        i.o("inputParams");
                        throw null;
                    }
                    String targetLanguage = cyPrCtPickerV2Params3.getTargetLanguage();
                    CyPrCtPickerV2Params cyPrCtPickerV2Params4 = this.inputParams;
                    if (cyPrCtPickerV2Params4 == null) {
                        i.o("inputParams");
                        throw null;
                    }
                    AreaInfoListFragment areaInfoListFragmentA = bVar.a(hierarchyNodeB, targetLanguage, code, cyPrCtPickerV2Params4.getUseLocalAddress());
                    this.e = areaInfoListFragmentA;
                    if (areaInfoListFragmentA == null) {
                        i.o("fragment");
                        throw null;
                    }
                    areaInfoListFragmentA.K2(this);
                    FragmentManager supportFragmentManager = getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    androidx.fragment.app.b bVar2 = new androidx.fragment.app.b(supportFragmentManager);
                    AreaInfoListFragment areaInfoListFragment = this.e;
                    if (areaInfoListFragment == null) {
                        i.o("fragment");
                        throw null;
                    }
                    bVar2.j(2131363488, areaInfoListFragment, (String) null);
                    bVar2.o(true);
                }
            }
        }
    }

    public final void v(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2109003872")) {
            iSurgeon.surgeon$dispatch("-2109003872", new Object[]{this, str});
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            CyPrCtPickerV2Params cyPrCtPickerV2Params = this.inputParams;
            if (cyPrCtPickerV2Params == null) {
                i.o("inputParams");
                throw null;
            }
            n(linkedHashMap, cyPrCtPickerV2Params.getClickExtraStatisParams());
            linkedHashMap.put("actionType", str);
            AreaSearchFragment areaSearchFragment = this.g;
            if (areaSearchFragment != null) {
                AreaSearchFragment.b bVarJ2 = areaSearchFragment.J2();
                linkedHashMap.put("searchKey", bVarJ2.a());
                linkedHashMap.put("searchResultCount", String.valueOf(bVarJ2.b()));
            }
            ke.i.F(getPage(), "AEAddressCascadeSearchCancelClick", linkedHashMap);
        }
        FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(2131363540);
        i.b(frameLayout, "fl_search_container");
        frameLayout.setVisibility(8);
        AreaSearchFragment areaSearchFragment2 = this.g;
        if (areaSearchFragment2 != null) {
            areaSearchFragment2.L2(null);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
            bVar.i(areaSearchFragment2);
            bVar.o(true);
        }
        this.g = null;
    }

    public final void w(boolean z) {
        String reqSource;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "497401335")) {
            iSurgeon.surgeon$dispatch("497401335", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (this.c) {
            int iCeil = (int) Math.ceil(((System.currentTimeMillis() - this.f) * 1.0d) / 1000);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            CyPrCtPickerV2Params cyPrCtPickerV2Params = this.inputParams;
            if (cyPrCtPickerV2Params == null) {
                i.o("inputParams");
                throw null;
            }
            n(linkedHashMap, cyPrCtPickerV2Params.getCustomEventExtraStatisParams());
            linkedHashMap.put("pageStay", String.valueOf(iCeil));
            linkedHashMap.put("actionType", "cancel");
            CyPrCtPickerV2Params cyPrCtPickerV2Params2 = this.inputParams;
            if (cyPrCtPickerV2Params2 == null) {
                i.o("inputParams");
                throw null;
            }
            if (TextUtils.isEmpty(cyPrCtPickerV2Params2.getReqSource())) {
                reqSource = CyPrCtPickerV2ResultParams.TYPE_OTHER;
            } else {
                CyPrCtPickerV2Params cyPrCtPickerV2Params3 = this.inputParams;
                if (cyPrCtPickerV2Params3 == null) {
                    i.o("inputParams");
                    throw null;
                }
                reqSource = cyPrCtPickerV2Params3.getReqSource();
                if (reqSource == null) {
                    i.m();
                    throw null;
                }
            }
            linkedHashMap.put("reqSource", reqSource);
            linkedHashMap.put("topType", z ? OrderSearchActivity.CLICK_CONTROL_SPM : "region");
            CyPrCtPickerV2Params cyPrCtPickerV2Params4 = this.inputParams;
            if (cyPrCtPickerV2Params4 == null) {
                i.o("inputParams");
                throw null;
            }
            linkedHashMap.putAll(p(cyPrCtPickerV2Params4.getSelectedAddress()));
            ke.i.u("AEAddressCascadeSelect", linkedHashMap);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ae  */
    public final void x(HierarchyNode hierarchyNode) {
        boolean z;
        k kVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-313319929")) {
            iSurgeon.surgeon$dispatch("-313319929", new Object[]{this, hierarchyNode});
            return;
        }
        AREA_LEVEL.Companion companion = AREA_LEVEL.INSTANCE;
        AREA_LEVEL[] area_levelArrD = companion.d();
        ArrayList arrayList = new ArrayList();
        AREA_LEVEL area_levelB = companion.b(hierarchyNode.getAreaLevel());
        m mVar = this.d;
        if (mVar == null) {
            i.o("mHierarchyTree");
            throw null;
        }
        HierarchyNode hierarchyNodeB = mVar.b(hierarchyNode.getAreaLevel());
        LinkedHashMap linkedHashMap = this.b;
        if (hierarchyNodeB != null && (kVar = (k) linkedHashMap.get(hierarchyNodeB.getCode())) != null && !kVar.b()) {
            area_levelB = hierarchyNode.getAreaLevel();
        }
        int length = area_levelArrD.length;
        for (int i = 0; i < length; i++) {
            AREA_LEVEL area_level = area_levelArrD[i];
            if (area_level != AREA_LEVEL.FIRST_LEVEL) {
                AREA_LEVEL area_levelC = AREA_LEVEL.INSTANCE.c(area_level);
                m mVar2 = this.d;
                if (mVar2 == null) {
                    i.o("mHierarchyTree");
                    throw null;
                }
                HierarchyNode hierarchyNodeB2 = mVar2.b(area_level);
                if (area_levelC == null) {
                    z = false;
                } else {
                    m mVar3 = this.d;
                    if (mVar3 == null) {
                        i.o("mHierarchyTree");
                        throw null;
                    }
                    HierarchyNode hierarchyNodeB3 = mVar3.b(area_levelC);
                    if (hierarchyNodeB3 == null) {
                        z = false;
                    } else {
                        if (hierarchyNodeB2 == null) {
                            k kVar2 = (k) linkedHashMap.get(hierarchyNodeB3.getCode());
                            if (kVar2 == null || !kVar2.b()) {
                                z = true;
                            } else {
                                arrayList.add(new HeaderTreeView.a(area_level, null, hierarchyNodeB3, area_level == area_levelB));
                            }
                        } else {
                            arrayList.add(new HeaderTreeView.a(area_level, hierarchyNodeB2, hierarchyNodeB3, area_level == area_levelB));
                        }
                        z = false;
                    }
                }
                if (hierarchyNodeB2 == null || z) {
                    break;
                }
            }
        }
        ((HeaderTreeView) _$_findCachedViewById(2131364703)).setDisplayData(arrayList);
    }

    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1953165551")) {
            iSurgeon.surgeon$dispatch("-1953165551", new Object[]{this});
            return;
        }
        String page = getPage();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CyPrCtPickerV2Params cyPrCtPickerV2Params = this.inputParams;
        if (cyPrCtPickerV2Params == null) {
            i.o("inputParams");
            throw null;
        }
        n(linkedHashMap, cyPrCtPickerV2Params.getClickExtraStatisParams());
        ke.i.F(page, "AEAddressCascadeRegionSearchClick", linkedHashMap);
        FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(2131363540);
        i.b(frameLayout, "fl_search_container");
        frameLayout.setVisibility(0);
        m mVar = this.d;
        if (mVar == null) {
            i.o("mHierarchyTree");
            throw null;
        }
        HierarchyNode hierarchyNodeB = mVar.b(AREA_LEVEL.FIRST_LEVEL);
        if (hierarchyNodeB != null) {
            String code = hierarchyNodeB.getCode();
            AreaSearchFragment.a aVar = AreaSearchFragment.q;
            CyPrCtPickerV2Params cyPrCtPickerV2Params2 = this.inputParams;
            if (cyPrCtPickerV2Params2 == null) {
                i.o("inputParams");
                throw null;
            }
            String targetLanguage = cyPrCtPickerV2Params2.getTargetLanguage();
            CyPrCtPickerV2Params cyPrCtPickerV2Params3 = this.inputParams;
            if (cyPrCtPickerV2Params3 == null) {
                i.o("inputParams");
                throw null;
            }
            AreaSearchFragment areaSearchFragmentA = aVar.a(cyPrCtPickerV2Params3.getExtraParams(), code, targetLanguage);
            areaSearchFragmentA.L2(this.h);
            this.g = areaSearchFragmentA;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.b bVarA = t.a(supportFragmentManager, supportFragmentManager);
            AreaSearchFragment areaSearchFragment = this.g;
            if (areaSearchFragment == null) {
                i.m();
                throw null;
            }
            bVarA.j(2131363540, areaSearchFragment, this.searchTag);
            bVarA.o(true);
        }
    }
}
