package com.aliexpress.component.countrypickerv3;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.Fragment;
import com.alibaba.global.payment.ui.widgets.o0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.dev.devtools.pannel.c;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2Params;
import com.aliexpress.component.countrypickerv2.ShippingAddressSelectV2Activity;
import com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2;
import com.aliexpress.component.countrypickerv3.engine.CountrySelectEngine;
import com.aliexpress.component.countrypickerv3.pojo.RenderData;
import com.aliexpress.component.countrypickerv3.weight.HeaderTreeView;
import com.aliexpress.component.countrypickerv3.weight.RegionListView;
import com.aliexpress.component.countrypickerv3.weight.RegionViewParent;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.launcher.biz.task.v;
import com.aliexpress.module.qrcode.view.g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import jc0.f;
import ke.i;
import kotlin.l;
import kv1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SelectCountryFragmentV2 extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public RegionListView a;
    public RegionViewParent b;
    public ViewGroup c;
    public EditText d;
    public View e;
    public View f;
    public HeaderTreeView g;
    public TextView h;
    public View i;
    public TextView j;
    public f l;
    public a n;
    public boolean k = false;
    public CountrySelectEngine m = null;

    public interface a {
        void onCountryItemClickListener(int i, Intent intent);
    }

    public static void E2(SelectCountryFragmentV2 selectCountryFragmentV2) {
        EditText editText = selectCountryFragmentV2.d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261428917")) {
            iSurgeon.surgeon$dispatch("-1261428917", new Object[]{selectCountryFragmentV2, editText});
            return;
        }
        if (editText == null || selectCountryFragmentV2.getActivity() == null) {
            return;
        }
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) selectCountryFragmentV2.getActivity().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(editText, 1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void F2(SelectCountryFragmentV2 selectCountryFragmentV2) {
        InputMethodManager inputMethodManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1152668354")) {
            iSurgeon.surgeon$dispatch("1152668354", new Object[]{selectCountryFragmentV2});
            return;
        }
        if (selectCountryFragmentV2.getActivity() != null && selectCountryFragmentV2.d != null && (inputMethodManager = (InputMethodManager) selectCountryFragmentV2.getActivity().getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(selectCountryFragmentV2.d.getWindowToken(), 0);
        }
        EditText editText = selectCountryFragmentV2.d;
        if (editText != null) {
            editText.clearFocus();
        }
    }

    public static void G2(SelectCountryFragmentV2 selectCountryFragmentV2, String str) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1896104299")) {
            iSurgeon.surgeon$dispatch("-1896104299", new Object[]{selectCountryFragmentV2, str});
            return;
        }
        if (str.isEmpty()) {
            selectCountryFragmentV2.m.f();
            selectCountryFragmentV2.b.setVisibility(0);
            RegionListView regionListView = selectCountryFragmentV2.a;
            if (regionListView != null) {
                regionListView.setVisibility(8);
            }
            TextView textView = selectCountryFragmentV2.h;
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (selectCountryFragmentV2.g != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-198546186")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-198546186", new Object[]{selectCountryFragmentV2})).booleanValue();
                } else if (!"RegineSelect".equals(selectCountryFragmentV2.m.h) && !"RegionSelectWithSearch".equals(selectCountryFragmentV2.m.h)) {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    selectCountryFragmentV2.g.setVisibility(0);
                }
            }
            selectCountryFragmentV2.f.setVisibility(8);
            return;
        }
        TextView textView2 = selectCountryFragmentV2.h;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        HeaderTreeView headerTreeView = selectCountryFragmentV2.g;
        if (headerTreeView != null) {
            headerTreeView.setVisibility(8);
        }
        selectCountryFragmentV2.f.setVisibility(0);
        selectCountryFragmentV2.b.setVisibility(8);
        if (selectCountryFragmentV2.a == null && selectCountryFragmentV2.getContext() != null) {
            selectCountryFragmentV2.a = new RegionListView(selectCountryFragmentV2.getContext());
            selectCountryFragmentV2.a.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            selectCountryFragmentV2.a.setBackgroundColor(-1);
            selectCountryFragmentV2.a.setShowAlphabetIndex(false);
            selectCountryFragmentV2.a.setOnRegionItemClickListener(new g(selectCountryFragmentV2));
            selectCountryFragmentV2.c.addView(selectCountryFragmentV2.a);
            selectCountryFragmentV2.m.p = new jc0.a(selectCountryFragmentV2);
        }
        selectCountryFragmentV2.a.setVisibility(0);
        selectCountryFragmentV2.a.setSearchKeyword(str);
        selectCountryFragmentV2.m.q(str);
    }

    public static void H2(SelectCountryFragmentV2 selectCountryFragmentV2, String str) {
        List<RegionListView.c> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975971392")) {
            iSurgeon.surgeon$dispatch("1975971392", new Object[]{selectCountryFragmentV2, str});
            return;
        }
        RegionListView currentTopView = selectCountryFragmentV2.b.getCurrentTopView();
        if (currentTopView == null) {
            return;
        }
        if (str.isEmpty()) {
            selectCountryFragmentV2.b.setVisibility(0);
            RegionListView regionListView = selectCountryFragmentV2.a;
            if (regionListView != null) {
                regionListView.setVisibility(8);
            }
            selectCountryFragmentV2.f.setVisibility(8);
            return;
        }
        selectCountryFragmentV2.f.setVisibility(0);
        selectCountryFragmentV2.b.setVisibility(8);
        if (selectCountryFragmentV2.a == null && selectCountryFragmentV2.getContext() != null) {
            selectCountryFragmentV2.a = new RegionListView(selectCountryFragmentV2.getContext());
            selectCountryFragmentV2.a.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            selectCountryFragmentV2.a.setBackgroundColor(-1);
            selectCountryFragmentV2.a.setPageParams(currentTopView.getPageParams());
            selectCountryFragmentV2.a.setShowAlphabetIndex(false);
            selectCountryFragmentV2.a.setSelectedRegionCode(selectCountryFragmentV2.m.f);
            selectCountryFragmentV2.a.setOnRegionItemClickListener(new cd0.g(selectCountryFragmentV2, 5));
            selectCountryFragmentV2.c.addView(selectCountryFragmentV2.a);
        }
        selectCountryFragmentV2.a.setVisibility(0);
        List<RegionListView.c> allRegions = currentTopView.getAllRegions();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1246706484")) {
            list = (List) iSurgeon2.surgeon$dispatch("1246706484", new Object[]{selectCountryFragmentV2, allRegions, str});
        } else {
            ArrayList arrayList = new ArrayList();
            String lowerCase = str.toLowerCase();
            for (RegionListView.c cVar : allRegions) {
                if (cVar != null && cVar.getN() != null && cVar.getN().toLowerCase().contains(lowerCase)) {
                    arrayList.add(cVar);
                }
            }
            list = arrayList;
        }
        selectCountryFragmentV2.a.setRegionData(new ArrayList(), list);
    }

    public final void I2(@NonNull RenderData renderData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568554565")) {
            iSurgeon.surgeon$dispatch("568554565", new Object[]{this, renderData});
            return;
        }
        if (getContext() == null) {
            return;
        }
        RegionListView regionListView = new RegionListView(getContext());
        int i = -1;
        regionListView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        regionListView.setShowAlphabetIndex(this.m.d);
        regionListView.setSelectedRegionCode(renderData.getSelectCode());
        regionListView.setPageParams(renderData.getPageParams());
        regionListView.setRegionData(renderData.getHotRenderList(), renderData.getCommonRenderListData());
        regionListView.setAutoSelection(false);
        regionListView.setOnRegionItemClickListener(new v(this, 1));
        List<HeaderTreeView.a> headerNodes = renderData.getHeaderNodes();
        if (headerNodes == null || headerNodes.isEmpty()) {
            return;
        }
        int size = headerNodes.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 < headerNodes.size() && headerNodes.get(i2).c()) {
                i = i2;
                break;
            }
        }
        if (i >= 0) {
            this.b.addViewWithSlideIn(regionListView, i);
        }
        this.g.setCountryHeader(renderData.getCountryFlagRes(), renderData.getCountryHeaderName());
        this.g.setDisplayData(headerNodes);
        this.g.setVisibility(0);
    }

    public final void J2(RenderData renderData, RegionListView regionListView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1253858861")) {
            iSurgeon.surgeon$dispatch("-1253858861", new Object[]{this, renderData, regionListView});
            return;
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setVisibility(8);
        }
        regionListView.setShowAlphabetIndex(this.m.d);
        regionListView.setSelectedRegionCode(renderData.getSelectCode());
        regionListView.setPageParams(renderData.getPageParams());
        regionListView.setRegionData(renderData.getHotRenderList(), renderData.getCommonRenderListData());
        regionListView.setAutoSelection(false);
        regionListView.setOnRegionItemClickListener(new o0(this));
    }

    public final String getFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1138643214") ? (String) iSurgeon.surgeon$dispatch("-1138643214", new Object[]{this}) : "SelectCountryFragment";
    }

    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "366985862") ? (String) iSurgeon.surgeon$dispatch("366985862", new Object[]{this}) : "AddressSelector";
    }

    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1938701714") ? (String) iSurgeon.surgeon$dispatch("1938701714", new Object[]{this}) : "addressselector";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2018908558")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2018908558", new Object[]{this})).booleanValue();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [jc0.b] */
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
    public final void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "101923311")) {
            iSurgeon.surgeon$dispatch("101923311", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        Fragment targetFragment = getTargetFragment();
        if (targetFragment != null && (targetFragment instanceof a)) {
            this.n = (a) targetFragment;
        } else if (getActivity() instanceof a) {
            this.n = (a) getActivity();
        } else {
            this.n = null;
        }
        this.m.l();
        HashMap map = new HashMap();
        CountrySelectEngine countrySelectEngine = this.m;
        String str = countrySelectEngine.k;
        if (str == null) {
            str = countrySelectEngine.j;
        }
        map.put("bizName", str);
        HashMap<String, String> map2 = this.m.l;
        if (map2 != null) {
            map.putAll(map2);
        }
        i.B(this, false, map);
        CountrySelectEngine countrySelectEngine2 = this.m;
        countrySelectEngine2.g = this.n;
        if (countrySelectEngine2.c) {
            View view = this.e;
            if (view != null) {
                view.setVisibility(0);
            }
            this.d.setVisibility(0);
            if (!TextUtils.isEmpty(this.m.i)) {
                this.d.setHint(this.m.i);
            } else if ("RegionSelectWithSearch".equals(this.m.h)) {
                this.d.setHint(2131890778);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1060036230")) {
                iSurgeon2.surgeon$dispatch("1060036230", new Object[]{this});
            } else {
                this.d.addTextChangedListener(new jc0.g(this));
            }
            if ("CommonSearch".equals(this.m.h)) {
                this.d.post(new com.aliexpress.w.library.page.open.fragment.i(this, 1));
            }
        } else {
            View view2 = this.e;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            this.d.setVisibility(8);
        }
        try {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-279438442")) {
                iSurgeon3.surgeon$dispatch("-279438442", new Object[]{this});
            } else {
                this.m.s(getArguments(), new p() { // from class: jc0.b
                    public final Object invoke(Object obj, Object obj2) {
                        List list = (List) obj;
                        Integer num = (Integer) obj2;
                        final SelectCountryFragmentV2 selectCountryFragmentV2 = this.a;
                        Context context = selectCountryFragmentV2.getContext();
                        if (context == null || list.isEmpty()) {
                            return l.a;
                        }
                        RenderData renderData = (RenderData) list.get(0);
                        if (renderData == null) {
                            return l.a;
                        }
                        List<HeaderTreeView.a> headerNodes = renderData.getHeaderNodes();
                        if (headerNodes != null && !headerNodes.isEmpty()) {
                            selectCountryFragmentV2.g.setCountryHeader(renderData.getCountryFlagRes(), renderData.getCountryHeaderName());
                            selectCountryFragmentV2.g.setDisplayData(headerNodes);
                            selectCountryFragmentV2.g.setVisibility(0);
                        }
                        final int iMax = Math.max(0, num.intValue() - 1);
                        int iMax2 = Math.max(iMax, headerNodes == null ? 0 : headerNodes.size() - 1);
                        for (int i = 0; i <= iMax2; i++) {
                            if (i == iMax) {
                                RegionListView regionListView = new RegionListView(context);
                                selectCountryFragmentV2.J2(renderData, regionListView);
                                selectCountryFragmentV2.b.addView(regionListView);
                            } else {
                                selectCountryFragmentV2.b.addView(new RegionListView(context));
                            }
                        }
                        if (iMax > 0) {
                            selectCountryFragmentV2.b.post(new Runnable() { // from class: jc0.d
                                @Override // java.lang.Runnable
                                public final void run() {
                                    selectCountryFragmentV2.b.switchToIndexWithoutAnimation(iMax);
                                }
                            });
                        }
                        return l.a;
                    }
                });
            }
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
    }

    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "604946116")) {
            iSurgeon.surgeon$dispatch("604946116", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        this.m = new CountrySelectEngine(this);
    }

    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "326735058")) {
            iSurgeon.surgeon$dispatch("326735058", new Object[]{this, menu, menuInflater});
        } else {
            super/*androidx.fragment.app.Fragment*/.onCreateOptionsMenu(menu, menuInflater);
            menu.clear();
        }
    }

    /* JADX WARN: Type inference failed for: r12v48, types: [jc0.f] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "807759424")) {
            return (View) iSurgeon.surgeon$dispatch("807759424", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        final View viewInflate = layoutInflater.inflate(2131558994, (ViewGroup) null);
        checkFitStatusBarTranslucentPaddingOnInitView(getActivity(), viewInflate);
        this.b = (RegionViewParent) viewInflate.findViewById(2131362882);
        this.c = (ViewGroup) viewInflate.findViewById(2131362890);
        this.e = viewInflate.findViewById(2131362886);
        this.d = (EditText) viewInflate.findViewById(2131362887);
        this.f = viewInflate.findViewById(2131362875);
        this.g = (HeaderTreeView) viewInflate.findViewById(2131362878);
        this.h = (TextView) viewInflate.findViewById(2131362888);
        this.f.setOnClickListener(new c(this, 5));
        this.g.setNodeClickListener(new cd0.f(this));
        this.g.setVisibility(8);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "149315815")) {
            iSurgeon2.surgeon$dispatch("149315815", new Object[]{this, viewInflate});
        } else if (getArguments() != null) {
            Serializable serializable = getArguments().getSerializable(ShippingAddressSelectV2Activity.INSTANCE.a());
            if (serializable instanceof CyPrCtPickerV2Params) {
                CyPrCtPickerV2Params cyPrCtPickerV2Params = (CyPrCtPickerV2Params) serializable;
                if (!cyPrCtPickerV2Params.isFullScreen()) {
                    boolean zEquals = "RegionSelectWithSearch".equals(getArguments().getString("ARG_TYPE"));
                    View viewFindViewById = viewInflate.findViewById(2131362892);
                    TextView textView = (TextView) viewInflate.findViewById(2131362891);
                    TextView textView2 = (TextView) viewInflate.findViewById(2131362876);
                    View viewFindViewById2 = viewInflate.findViewById(2131362894);
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(zEquals ? 0 : 8);
                    }
                    if (viewFindViewById != null && textView != null && textView2 != null) {
                        String subtitle = cyPrCtPickerV2Params.getSubtitle();
                        if (TextUtils.isEmpty(subtitle) && zEquals) {
                            subtitle = getString(2131890774);
                        }
                        if (TextUtils.isEmpty(subtitle)) {
                            z = false;
                        } else {
                            textView.setText(subtitle);
                            textView.setVisibility(0);
                            z = true;
                        }
                        textView2.setVisibility(8);
                        viewFindViewById.setVisibility(z ? 0 : 8);
                    }
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1966417394")) {
            iSurgeon3.surgeon$dispatch("1966417394", new Object[]{this, viewInflate});
            return viewInflate;
        }
        if (getArguments() != null) {
            Serializable serializable2 = getArguments().getSerializable(ShippingAddressSelectV2Activity.INSTANCE.a());
            if (serializable2 instanceof CyPrCtPickerV2Params) {
                this.k = ((CyPrCtPickerV2Params) serializable2).getShowKeyboardFooter();
            }
        }
        if (!this.k) {
            return viewInflate;
        }
        this.i = viewInflate.findViewById(2131362880);
        this.j = (TextView) viewInflate.findViewById(2131362881);
        TextView textView3 = (TextView) viewInflate.findViewById(2131362879);
        if (textView3 != null) {
            textView3.setOnClickListener(new com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.a(this, 5));
        }
        this.l = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: jc0.f
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                EditText editText;
                SelectCountryFragmentV2 selectCountryFragmentV2 = this.a;
                selectCountryFragmentV2.getClass();
                View view = viewInflate;
                View rootView = view.getRootView();
                if (rootView == null || selectCountryFragmentV2.i == null) {
                    return;
                }
                Rect rect = new Rect();
                view.getWindowVisibleDisplayFrame(rect);
                int height = rootView.getHeight();
                if (height - rect.bottom <= ((double) height) * 0.15d) {
                    selectCountryFragmentV2.i.setVisibility(8);
                    return;
                }
                TextView textView4 = selectCountryFragmentV2.j;
                if (textView4 != null && (editText = selectCountryFragmentV2.d) != null) {
                    textView4.setText(editText.getHint());
                }
                selectCountryFragmentV2.i.setVisibility(0);
            }
        };
        viewInflate.getViewTreeObserver().addOnGlobalLayoutListener(this.l);
        return viewInflate;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-291397372")) {
            iSurgeon.surgeon$dispatch("-291397372", new Object[]{this});
        } else {
            super.onDestroy();
        }
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2101321569")) {
            iSurgeon.surgeon$dispatch("-2101321569", new Object[]{this});
            return;
        }
        CountrySelectEngine countrySelectEngine = this.m;
        if (countrySelectEngine != null) {
            countrySelectEngine.f();
        }
        if (this.l != null && getView() != null) {
            getView().getViewTreeObserver().removeOnGlobalLayoutListener(this.l);
        }
        this.l = null;
        super.onDestroyView();
        RegionViewParent regionViewParent = this.b;
        if (regionViewParent != null) {
            regionViewParent.clearAllViews();
        }
    }

    public final void onHiddenChanged(boolean z) {
        ActionBar supportActionBar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-627235136")) {
            iSurgeon.surgeon$dispatch("-627235136", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super/*tf0.b*/.onHiddenChanged(z);
        if (z || (supportActionBar = getSupportActionBar()) == null) {
            return;
        }
        supportActionBar.setTitle(2131891317);
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1742541353")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1742541353", new Object[]{this, menuItem})).booleanValue();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        getActivity().onBackPressed();
        return true;
    }

    public final void onSaveInstanceState(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-540376747")) {
            iSurgeon.surgeon$dispatch("-540376747", new Object[]{this, bundle});
            return;
        }
        if (getTargetFragment() != null) {
            setTargetFragment((Fragment) null, -1);
        }
        super.onSaveInstanceState(bundle);
    }
}
