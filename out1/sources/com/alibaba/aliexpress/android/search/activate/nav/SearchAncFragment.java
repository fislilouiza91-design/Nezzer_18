package com.alibaba.aliexpress.android.search.activate.nav;

import android.app.Application;
import android.app.SearchManager;
import android.app.SearchableInfo;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.d1;
import androidx.core.view.g0;
import androidx.fragment.app.FragmentActivity;
import b8.d;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.activate.bean.ActivateTppResult;
import com.alibaba.aliexpress.android.search.activate.nav.SearchAncFragment;
import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2;
import com.alibaba.aliexpress.android.search.activate.nav.view.search.AESearchView;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.alibaba.aliexpress.android.search.core.pop.feedback.FeedbackContainer;
import com.alibaba.aliexpress.android.search.core.pop.feedback.FeedbackScene;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.AeSearchBarActionPointDTO;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.CommonTraceInfo;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.ShadingDTO;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.android.placeorder.ui.header.PlaceOrderHeaderView;
import com.aliexpress.app.init.tasks.InitEmojiCompat;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.utils.x;
import com.google.firebase.messaging.FirebaseMessaging;
import com.taobao.android.job.core.DAGTaskChain;
import d61.f;
import i8.e;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rb.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpress/android/search/activate/nav/SearchAncFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "Lcom/alibaba/aliexpress/android/search/activate/nav/view/bar/ActivateSearchBarLayoutV2$d;", "<init>", "()V", "module-search-activate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SearchAncFragment extends AEBasicFragment implements ActivateSearchBarLayoutV2.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final String[] f6614r = {"query", SearchPageParams.KEY_QUERY};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AESearchView f6615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f6616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public RemoteImageView f6620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public wa.a f6621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6622h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public ViewTreeObserver f6624j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public d f6625k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public FrameLayout f6626l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public FeedbackContainer f6627m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public FrameLayout f6628n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public ANCContainerView f6629o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public ActivateTppResult f6630p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f6623i = 1.0d;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final a f6631q = new a();

    public static final class a implements c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // rb.c
        public final void b(@NotNull rb.d dVar) {
            JSONObject jSONObject;
            JSONObject jSONObject2;
            n nVar;
            JSONObject jSONObject3;
            JSONObject jSONObject4;
            n nVar2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-97331936")) {
                iSurgeon.surgeon$dispatch("-97331936", new Object[]{this, dVar});
                return;
            }
            i.f(dVar, "event");
            if (i.a(dVar.b(), SearchEventType.ACT_SEARCH_DOOR_REFRESH)) {
                try {
                    if (dVar.c() instanceof z7.a) {
                        Object objC = dVar.c();
                        i.d(objC, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.activate.event.ActiveCallbackEvent");
                        z7.a aVar = (z7.a) objC;
                        try {
                            ActivateTppResult activateTppResultA = aVar.a();
                            Object data = (activateTppResultA == null || (nVar2 = activateTppResultA.bigSaleBanner) == null) ? null : nVar2.getData();
                            JSONObject jSONObject5 = data instanceof JSONObject ? (JSONObject) data : null;
                            String string = (jSONObject5 == null || (jSONObject3 = jSONObject5.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data)) == null || (jSONObject4 = jSONObject3.getJSONObject("content")) == null) ? null : jSONObject4.getString("bgdImageUpper");
                            ActivateTppResult activateTppResultA2 = aVar.a();
                            Object data2 = (activateTppResultA2 == null || (nVar = activateTppResultA2.bigSaleBanner) == null) ? null : nVar.getData();
                            JSONObject jSONObject6 = data2 instanceof JSONObject ? (JSONObject) data2 : null;
                            String string2 = (jSONObject6 == null || (jSONObject = jSONObject6.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data)) == null || (jSONObject2 = jSONObject.getJSONObject("content")) == null) ? null : jSONObject2.getString("isLightMode");
                            SearchAncFragment searchAncFragment = SearchAncFragment.this;
                            if (string == null || string.length() == 0) {
                                RemoteImageView remoteImageView = searchAncFragment.f6620f;
                                if (remoteImageView != null) {
                                    remoteImageView.setVisibility(8);
                                }
                            } else {
                                RemoteImageView remoteImageView2 = searchAncFragment.f6620f;
                                if (remoteImageView2 != null) {
                                    remoteImageView2.setVisibility(0);
                                }
                                int i10 = searchAncFragment.f6622h;
                                AESearchView aESearchView = searchAncFragment.f6615a;
                                if (aESearchView == null) {
                                    i.o("svProductSearch");
                                    throw null;
                                }
                                int searchBarHeight = i10 + aESearchView.getSearchBarHeight();
                                wa.a aVar2 = searchAncFragment.f6621g;
                                if (aVar2 != null) {
                                    aVar2.a(searchBarHeight, searchAncFragment.f6620f, string);
                                }
                            }
                            searchAncFragment.f6630p = aVar.a();
                            searchAncFragment.J2();
                            AESearchView aESearchView2 = searchAncFragment.f6615a;
                            if (aESearchView2 == null) {
                                i.o("svProductSearch");
                                throw null;
                            }
                            aESearchView2.changeMode(string2);
                            Result.constructor-impl(l.a);
                        } catch (Throwable th2) {
                            Result.constructor-impl(g.a(th2));
                        }
                    }
                    Result.constructor-impl(l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(g.a(th3));
                }
            }
        }
    }

    public static final class b implements oa.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // oa.a
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-626513554")) {
                iSurgeon.surgeon$dispatch("-626513554", new Object[]{this});
            }
        }

        @Override // oa.a
        public final void b(@Nullable JSONObject jSONObject) {
            List<AeSearchBarActionPointDTO> querys;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-840796163")) {
                iSurgeon.surgeon$dispatch("-840796163", new Object[]{this, jSONObject});
                return;
            }
            ShadingDTO shadingDTOC = oa.c.a().d().c();
            if (shadingDTOC == null || (querys = shadingDTOC.getQuerys()) == null || querys.isEmpty()) {
                return;
            }
            SearchAncFragment searchAncFragment = SearchAncFragment.this;
            if (searchAncFragment.f6618d) {
                return;
            }
            AeSearchBarActionPointDTO aeSearchBarActionPointDTO = querys.get(0);
            oa.c.a().e(aeSearchBarActionPointDTO);
            if (searchAncFragment.M2() != null || searchAncFragment.Q2()) {
                return;
            }
            i.e(aeSearchBarActionPointDTO, "shadingItemDTO");
            searchAncFragment.S2(aeSearchBarActionPointDTO);
            AESearchView aESearchView = searchAncFragment.f6615a;
            if (aESearchView != null) {
                aESearchView.setQueryHint(aeSearchBarActionPointDTO);
            } else {
                i.o("svProductSearch");
                throw null;
            }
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
    public static Result E2(SearchAncFragment searchAncFragment, f.e eVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122265212")) {
            return (Result) iSurgeon.surgeon$dispatch("-122265212", new Object[]{searchAncFragment, eVar});
        }
        try {
            Object systemService = searchAncFragment.getSherlockActivity().getSystemService("search");
            SearchableInfo searchableInfo = null;
            SearchManager searchManager = systemService instanceof SearchManager ? (SearchManager) systemService : null;
            AESearchView aESearchView = searchAncFragment.f6615a;
            if (aESearchView == null) {
                i.o("svProductSearch");
                throw null;
            }
            if (searchManager != null) {
                FragmentActivity activity = searchAncFragment.getActivity();
                searchableInfo = searchManager.getSearchableInfo(activity != null ? activity.getComponentName() : null);
            }
            aESearchView.setSearchableInfo(searchableInfo);
            obj = Result.constructor-impl(l.a);
            return Result.box-impl(obj);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
    }

    public static void F2(SearchAncFragment searchAncFragment, View view) {
        double dDoubleValue;
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1145437635")) {
            iSurgeon.surgeon$dispatch("-1145437635", new Object[]{searchAncFragment, view});
            return;
        }
        searchAncFragment.f6624j = view.getViewTreeObserver();
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        searchAncFragment.f6623i = ((double) rect.bottom) / ((double) view.getHeight());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "108867106")) {
            dDoubleValue = ((Double) iSurgeon2.surgeon$dispatch("108867106", new Object[]{searchAncFragment})).doubleValue();
        } else {
            dDoubleValue = searchAncFragment.f6623i;
            if (dDoubleValue >= 0.9d) {
                dDoubleValue = 1.0d;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-102557590")) {
            iSurgeon3.surgeon$dispatch("-102557590", new Object[]{searchAncFragment, view, Double.valueOf(dDoubleValue)});
        } else {
            try {
                FrameLayout frameLayout = searchAncFragment.f6628n;
                if (frameLayout != null) {
                    int height = (int) ((((double) 1) - dDoubleValue) * ((double) view.getHeight()));
                    if (dDoubleValue < 0.9d) {
                        frameLayout.setTranslationY(-height);
                        FeedbackContainer feedbackContainer = searchAncFragment.f6627m;
                        if (feedbackContainer != null) {
                            ANCContainerView aNCContainerView = searchAncFragment.f6629o;
                            if (aNCContainerView == null || aNCContainerView.getVisibility() != 0) {
                                z10 = false;
                            }
                            feedbackContainer.handleScrollStart(z10);
                        }
                    } else {
                        frameLayout.setTranslationY(0.0f);
                        FeedbackContainer feedbackContainer2 = searchAncFragment.f6627m;
                        if (feedbackContainer2 != null) {
                            feedbackContainer2.handleScrollEnd();
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        searchAncFragment.J2();
    }

    public static WindowInsetsCompat G2(int i10, View view, WindowInsetsCompat windowInsetsCompat) {
        int i11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1449503549")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("-1449503549", new Object[]{Integer.valueOf(i10), view, windowInsetsCompat});
        }
        int i12 = windowInsetsCompat.f1911a.f(2).f14918d;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null && marginLayoutParams.bottomMargin != (i11 = i10 + i12)) {
            marginLayoutParams.bottomMargin = i11;
            view.setLayoutParams(marginLayoutParams);
        }
        return windowInsetsCompat;
    }

    public static void H2(SearchAncFragment searchAncFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-336977794")) {
            iSurgeon.surgeon$dispatch("-336977794", new Object[]{searchAncFragment});
            return;
        }
        AESearchView aESearchView = searchAncFragment.f6615a;
        if (aESearchView != null) {
            aESearchView.onActionViewExpanded();
        } else {
            i.o("svProductSearch");
            throw null;
        }
    }

    public static void I2(SearchAncFragment searchAncFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "106633629")) {
            iSurgeon.surgeon$dispatch("106633629", new Object[]{searchAncFragment});
            return;
        }
        String strK2 = searchAncFragment.K2();
        if (strK2 != null) {
            AESearchView aESearchView = searchAncFragment.f6615a;
            if (aESearchView != null) {
                aESearchView.setSessionQuery(strK2);
            } else {
                i.o("svProductSearch");
                throw null;
            }
        }
    }

    public final void J2() {
        FeedbackContainer feedbackContainer;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1819124214")) {
            iSurgeon.surgeon$dispatch("1819124214", new Object[]{this});
            return;
        }
        ActivateTppResult activateTppResult = this.f6630p;
        if (activateTppResult != null) {
            String str = activateTppResult != null ? activateTppResult.equityText : null;
            if (str == null || str.length() == 0 || (feedbackContainer = this.f6627m) == null || feedbackContainer == null) {
                return;
            }
            ActivateTppResult activateTppResult2 = this.f6630p;
            feedbackContainer.updateEquityContent(activateTppResult2 != null ? activateTppResult2.equityText : null, activateTppResult2 != null ? activateTppResult2.equityType : null);
        }
    }

    public final String K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "239133895") ? (String) iSurgeon.surgeon$dispatch("239133895", new Object[]{this}) : i8.a.f13993a.b(getActivity(), getArguments(), f6614r);
    }

    public final String L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1525713066") ? (String) iSurgeon.surgeon$dispatch("1525713066", new Object[]{this}) : i8.b.f13995a.f(getActivity(), getArguments()).get("osf");
    }

    public final String M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-842515486") ? (String) iSurgeon.surgeon$dispatch("-842515486", new Object[]{this}) : i8.a.f13993a.c(getActivity(), getArguments());
    }

    public final String N2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1375342769")) {
            return (String) iSurgeon.surgeon$dispatch("-1375342769", new Object[]{this});
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("searchBizScene");
        }
        return null;
    }

    public final String O2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-527209720")) {
            return (String) iSurgeon.surgeon$dispatch("-527209720", new Object[]{this});
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("sellerId");
        }
        return null;
    }

    public final void P2() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1441840650")) {
            iSurgeon.surgeon$dispatch("1441840650", new Object[]{this});
            return;
        }
        if (getSherlockActivity() != null) {
            Bundle arguments = getArguments();
            if (x.f(arguments != null ? arguments.getString("companyId") : null)) {
                string = getString(2131890668);
                i.e(string, "{\n                getStr…this_store)\n            }");
            } else {
                string = getString(2131889152);
                i.e(string, "{\n                getStr…ooking_for)\n            }");
            }
            AeSearchBarActionPointDTO aeSearchBarActionPointDTO = new AeSearchBarActionPointDTO();
            aeSearchBarActionPointDTO.placeholder = string;
            AESearchView aESearchView = this.f6615a;
            if (aESearchView != null) {
                aESearchView.setQueryHint(aeSearchBarActionPointDTO);
            } else {
                i.o("svProductSearch");
                throw null;
            }
        }
    }

    public final boolean Q2() {
        String strM2;
        String strK2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-257264900")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-257264900", new Object[]{this})).booleanValue();
        }
        return e.f14003a.b(L2()) && ((strM2 = M2()) == null || strM2.length() == 0) && ((strK2 = K2()) == null || strK2.length() == 0);
    }

    public final boolean R2() {
        String strM2;
        String strK2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "686061595")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("686061595", new Object[]{this})).booleanValue();
        }
        return i.a(L2(), "mycart") && ((strM2 = M2()) == null || strM2.length() == 0) && ((strK2 = K2()) == null || strK2.length() == 0);
    }

    public final void S2(AeSearchBarActionPointDTO aeSearchBarActionPointDTO) {
        Map linkedHashMap;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1881423365")) {
            iSurgeon.surgeon$dispatch("-1881423365", new Object[]{this, aeSearchBarActionPointDTO});
            return;
        }
        try {
            CommonTraceInfo commonTraceInfo = aeSearchBarActionPointDTO.traceInfo;
            if (commonTraceInfo == null || (linkedHashMap = commonTraceInfo.exposure) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            linkedHashMap.put("spm-cnt", getSpmTracker().d("searchdiscovery", SplashScreen.track.spmD));
            CommonTraceInfo commonTraceInfo2 = aeSearchBarActionPointDTO.traceInfo;
            if (commonTraceInfo2 != null && (jSONObject = commonTraceInfo2.utLogMap) != null) {
                if (aeSearchBarActionPointDTO.fromMemoryCache) {
                    jSONObject.put("fromMemoryCache", (Object) "true");
                } else {
                    aeSearchBarActionPointDTO.fromMemoryCache = true;
                    jSONObject.put("fromMemoryCache", (Object) "false");
                }
                jSONObject.put("fromCache", (Object) "false");
                linkedHashMap.put("utLogMap", CodeInputView.EMPTY_TEXT + jSONObject);
            }
            ke.i.f(getPage(), "Shading_Keyword_Show", linkedHashMap);
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    @Override // com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2.d
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "955867142")) {
            iSurgeon.surgeon$dispatch("955867142", new Object[]{this});
            return;
        }
        com.aliexpress.service.utils.a.l(getActivity(), true);
        if (getActivity() != null) {
            requireActivity().finish();
            requireActivity().overridePendingTransition(2130771980, 2130771981);
        }
    }

    @NotNull
    public final String getFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1625602825") ? (String) iSurgeon.surgeon$dispatch("1625602825", new Object[]{this}) : "SearchFragment";
    }

    @Nullable
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1039422308")) {
            return (Map) iSurgeon.surgeon$dispatch("-1039422308", new Object[]{this});
        }
        Map<String, String> kvMap = super.getKvMap();
        Bundle arguments = getArguments();
        String str = null;
        String string = arguments != null ? arguments.getString(com.alibaba.aliexpress.android.search.core.net.datasource.bean.SearchPageParams.KEY_ST) : null;
        if (string != null) {
            if (kvMap == null) {
                kvMap = new HashMap<>();
            }
            if (string.equals("russiaQuality")) {
                str = "RU_LC";
            } else if (string.equals("spainQuality")) {
                str = "ES_LC";
            }
            if (str != null) {
                kvMap.put("tenant", str);
            }
        }
        return kvMap;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1270884963") ? (String) iSurgeon.surgeon$dispatch("-1270884963", new Object[]{this}) : "Search";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1590653605") ? (String) iSurgeon.surgeon$dispatch("-1590653605", new Object[]{this}) : "search";
    }

    public final boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "875041397")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("875041397", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "280697687")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("280697687", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1001677446")) {
            iSurgeon.surgeon$dispatch("1001677446", new Object[]{this, bundle});
        } else {
            super.onActivityCreated(bundle);
            vm.e.a().a(this);
        }
    }

    /* JADX WARN: Type inference failed for: r2v25, types: [b8.d] */
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        boolean zBooleanValue;
        String strO2;
        FeedbackContainer feedbackContainer;
        String str;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738421481")) {
            return (View) iSurgeon.surgeon$dispatch("-738421481", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        final View viewInflate = layoutInflater.inflate(2131560607, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(2131366604);
        i.d(viewFindViewById, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.activate.nav.view.search.AESearchView");
        AESearchView aESearchView = (AESearchView) viewFindViewById;
        this.f6615a = aESearchView;
        aESearchView.setVisibility(0);
        AESearchView aESearchView2 = this.f6615a;
        if (aESearchView2 == null) {
            i.o("svProductSearch");
            throw null;
        }
        View viewFindViewById2 = aESearchView2.findViewById(2131362225);
        i.d(viewFindViewById2, "null cannot be cast to non-null type com.aliexpress.anc.core.container.ANCContainerView");
        this.f6629o = (ANCContainerView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(2131362264);
        i.d(viewFindViewById3, "null cannot be cast to non-null type com.alibaba.aliexpress.painter.widget.RemoteImageView");
        this.f6620f = (RemoteImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(2131365474);
        i.d(viewFindViewById4, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.f6626l = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(2131363372);
        i.d(viewFindViewById5, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.f6628n = (FrameLayout) viewFindViewById5;
        i.e(viewInflate.getContext(), "contentView.context");
        this.f6621g = new wa.a();
        this.f6622h = oi.d.b(getActivity());
        AESearchView aESearchView3 = this.f6615a;
        if (aESearchView3 == null) {
            i.o("svProductSearch");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = aESearchView3.getLayoutParams();
        i.d(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams).topMargin = this.f6622h;
        AESearchView aESearchView4 = this.f6615a;
        if (aESearchView4 == null) {
            i.o("svProductSearch");
            throw null;
        }
        aESearchView4.setShopSearchContext(O2(), N2());
        Bundle arguments = getArguments();
        if (arguments != null) {
            boolean z10 = arguments.getBoolean("af_only");
            if (z10) {
                arguments.putString("ig_spu", "true");
            }
            AESearchView aESearchView5 = this.f6615a;
            if (aESearchView5 == null) {
                i.o("svProductSearch");
                throw null;
            }
            aESearchView5.setAppSearchData(arguments);
            AESearchView aESearchView6 = this.f6615a;
            if (aESearchView6 == null) {
                i.o("svProductSearch");
                throw null;
            }
            aESearchView6.setSearchViewGobackListener(this);
            if (z10) {
                AESearchView aESearchView7 = this.f6615a;
                if (aESearchView7 == null) {
                    i.o("svProductSearch");
                    throw null;
                }
                aESearchView7.setSubmitButtonEnabled(false);
            } else {
                AESearchView aESearchView8 = this.f6615a;
                if (aESearchView8 == null) {
                    i.o("svProductSearch");
                    throw null;
                }
                aESearchView8.setSubmitButtonEnabled(true);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-337259595")) {
                ((Boolean) iSurgeon2.surgeon$dispatch("-337259595", new Object[]{this})).getClass();
            } else {
                boolean zA = new ib0.b().a("search.pref.guide.shading", true);
                AeSearchBarActionPointDTO aeSearchBarActionPointDTOC = oa.c.a().c();
                boolean z11 = (i.a(L2(), "mycart") || i.a(L2(), "orderList")) && aeSearchBarActionPointDTOC == null;
                if ((zA && aeSearchBarActionPointDTOC != null) || z11) {
                    AESearchView aESearchView9 = this.f6615a;
                    if (aESearchView9 == null) {
                        i.o("svProductSearch");
                        throw null;
                    }
                    aESearchView9.dismissRecentPhoto();
                    ib0.a.c().u("AESearchView.FirstIn", false);
                }
            }
            AESearchView aESearchView10 = this.f6615a;
            if (aESearchView10 == null) {
                i.o("svProductSearch");
                throw null;
            }
            aESearchView10.post(new Runnable() { // from class: b8.a
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            SearchAncFragment.H2((SearchAncFragment) this);
                            break;
                        case 1:
                            AIProductDetailFragment.E2((AIProductDetailFragment) this);
                            break;
                        case 2:
                            InitEmojiCompat.a((Application) this);
                            break;
                        case 3:
                            FirebaseMessaging.b((FirebaseMessaging) this);
                            break;
                        case 4:
                            pr0.a.a((DAGTaskChain) this);
                            break;
                        default:
                            PlaceOrderHeaderView.b((PlaceOrderHeaderView) this);
                            break;
                    }
                }
            });
            AESearchView aESearchView11 = this.f6615a;
            if (aESearchView11 == null) {
                i.o("svProductSearch");
                throw null;
            }
            aESearchView11.post(new Runnable() { // from class: b8.b
                @Override // java.lang.Runnable
                public final void run() {
                    SearchAncFragment.I2(this.f4494a);
                }
            });
            String strK2 = K2();
            if (za.a.f17434a.f() && strK2 != null) {
                AESearchView aESearchView12 = this.f6615a;
                if (aESearchView12 == null) {
                    i.o("svProductSearch");
                    throw null;
                }
                aESearchView12.showSuggest(strK2);
            }
            String string = arguments.getString("companyId");
            String string2 = arguments.getString(com.alibaba.aliexpress.android.search.core.net.datasource.bean.SearchPageParams.KEY_ST);
            String string3 = arguments.getString(SearchPageParams.KEY_SELLER_ADMIN_SEQ);
            String string4 = arguments.getString("storeNo");
            this.f6616b = arguments.getString("priceBreak");
            String strM2 = M2();
            if (strM2 != null) {
                AESearchView aESearchView13 = this.f6615a;
                if (aESearchView13 == null) {
                    i.o("svProductSearch");
                    throw null;
                }
                aESearchView13.setQueryHint(i8.a.f13993a.a(strM2));
            } else if (R2()) {
                P2();
            } else if (Q2()) {
                AESearchView aESearchView14 = this.f6615a;
                if (aESearchView14 == null) {
                    i.o("svProductSearch");
                    throw null;
                }
                aESearchView14.setQueryHint(new AeSearchBarActionPointDTO());
            } else if (oa.c.a().c() != null && !z10 && TextUtils.isEmpty(string) && TextUtils.isEmpty(string3) && TextUtils.isEmpty(string2) && TextUtils.isEmpty(string4) && TextUtils.isEmpty(this.f6616b)) {
                AeSearchBarActionPointDTO aeSearchBarActionPointDTOC2 = oa.c.a().c();
                i.e(aeSearchBarActionPointDTOC2, "aeSearchBarActionPointDTO");
                S2(aeSearchBarActionPointDTOC2);
                AESearchView aESearchView15 = this.f6615a;
                if (aESearchView15 == null) {
                    i.o("svProductSearch");
                    throw null;
                }
                aESearchView15.setQueryHint(aeSearchBarActionPointDTOC2);
            } else {
                P2();
            }
            d61.e.b().b(new b8.c(this, 0));
            AESearchView aESearchView16 = this.f6615a;
            if (aESearchView16 == null) {
                i.o("svProductSearch");
                throw null;
            }
            aESearchView16.setPriceBreak(this.f6616b);
        }
        FrameLayout frameLayout = this.f6626l;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2067848526")) {
            iSurgeon3.surgeon$dispatch("2067848526", new Object[]{this, viewInflate, frameLayout});
        } else if (frameLayout != null) {
            FrameLayout frameLayout2 = this.f6628n;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "228543317")) {
                iSurgeon4.surgeon$dispatch("228543317", new Object[]{this, frameLayout2});
            } else {
                Context contextRequireContext = requireContext();
                i.e(contextRequireContext, "requireContext()");
                FeedbackContainer feedbackContainer2 = new FeedbackContainer(contextRequireContext, null, FeedbackScene.Activate, this.f6626l, null, null, 32, null);
                feedbackContainer2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f6627m = feedbackContainer2;
                if (frameLayout2 != null) {
                    frameLayout2.addView(feedbackContainer2);
                }
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-1302823746")) {
                    iSurgeon5.surgeon$dispatch("-1302823746", new Object[]{this, frameLayout2});
                } else if (frameLayout2 != null) {
                    ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    final int i11 = marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0;
                    g0 g0Var = new g0() { // from class: b8.e
                        @Override // androidx.core.view.g0
                        public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                            return SearchAncFragment.G2(i11, view, windowInsetsCompat);
                        }
                    };
                    WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                    ViewCompat.i.u(frameLayout2, g0Var);
                    ViewCompat.h.c(frameLayout2);
                }
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-531923394")) {
                    zBooleanValue = ((Boolean) iSurgeon6.surgeon$dispatch("-531923394", new Object[]{this})).booleanValue();
                } else {
                    zBooleanValue = (!i.a(N2(), "shopSearch") || (strO2 = O2()) == null || strO2.length() == 0) ? false : true;
                }
                if ((zBooleanValue || e.f14003a.b(L2())) && (feedbackContainer = this.f6627m) != null) {
                    feedbackContainer.hideImageSearch();
                }
                ActivateTppResult activateTppResult = this.f6630p;
                if ((activateTppResult != null ? activateTppResult.equityType : null) != null) {
                    str = i.a(activateTppResult != null ? activateTppResult.equityType : null, "true") ? "Page_Search_Image_Search_Keyboard_New_User_Rebate_Exposure" : "Page_Search_Image_Search_Keyboard_Coins_Exposure";
                } else {
                    str = "Page_Search_Image_Search_Keyboard_Exposure";
                }
                ke.i.f("Page_Search", str, i0.g(new Pair[]{new Pair("query_from", "search_keyboard")}));
            }
            this.f6625k = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: b8.d
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    SearchAncFragment.F2(this.f4497a, viewInflate);
                }
            };
            this.f6624j = viewInflate.getViewTreeObserver();
            ViewTreeObserver viewTreeObserver = viewInflate.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f6625k);
            }
        }
        AESearchView aESearchView17 = this.f6615a;
        if (aESearchView17 == null) {
            i.o("svProductSearch");
            throw null;
        }
        a9.a eventCenter = aESearchView17.getEventCenter();
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-902809991")) {
            iSurgeon7.surgeon$dispatch("-902809991", new Object[]{this, eventCenter});
            return viewInflate;
        }
        if (eventCenter != null) {
            eventCenter.d(new String[]{SearchEventType.ACT_SEARCH_DOOR_REFRESH}, this.f6631q);
        }
        return viewInflate;
    }

    public final void onDestroy() {
        ViewTreeObserver viewTreeObserver;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2029608243")) {
            iSurgeon.surgeon$dispatch("-2029608243", new Object[]{this});
            return;
        }
        super.onDestroy();
        this.f6618d = true;
        AESearchView aESearchView = this.f6615a;
        if (aESearchView == null) {
            i.o("svProductSearch");
            throw null;
        }
        a9.a eventCenter = aESearchView.getEventCenter();
        if (eventCenter != null) {
            eventCenter.f(new String[]{SearchEventType.ACT_SEARCH_DOOR_REFRESH}, this.f6631q);
        }
        d dVar = this.f6625k;
        if (dVar != null && (viewTreeObserver = this.f6624j) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(dVar);
        }
        FrameLayout frameLayout = this.f6626l;
        if (frameLayout != null && frameLayout.getChildCount() == 1) {
            FrameLayout frameLayout2 = this.f6626l;
            if ((frameLayout2 != null ? frameLayout2.getChildAt(0) : null) instanceof PopLayerBaseView) {
                FrameLayout frameLayout3 = this.f6626l;
                View childAt = frameLayout3 != null ? frameLayout3.getChildAt(0) : null;
                PopLayerBaseView popLayerBaseView = childAt instanceof PopLayerBaseView ? (PopLayerBaseView) childAt : null;
                if (popLayerBaseView != null) {
                    popLayerBaseView.destroyView();
                }
            }
        }
        vm.e.a().f(this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("companyId");
            String string2 = arguments.getString(com.alibaba.aliexpress.android.search.core.net.datasource.bean.SearchPageParams.KEY_ST);
            String string3 = arguments.getString(SearchPageParams.KEY_SELLER_ADMIN_SEQ);
            String string4 = arguments.getString("storeNo");
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string3) && TextUtils.isEmpty(string2) && TextUtils.isEmpty(string4) && TextUtils.isEmpty(this.f6616b)) {
                ke.i.d("DidLeaveSearchList", null);
            }
        }
        AESearchView aESearchView2 = this.f6615a;
        if (aESearchView2 == null) {
            i.o("svProductSearch");
            throw null;
        }
        aESearchView2.onDestroy();
        FeedbackContainer feedbackContainer = this.f6627m;
        if (feedbackContainer != null) {
            feedbackContainer.destroy();
        }
    }

    public final void onResume() {
        Intent intent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1947626582")) {
            iSurgeon.surgeon$dispatch("1947626582", new Object[]{this});
            return;
        }
        super.onResume();
        if (!this.f6617c) {
            this.f6617c = true;
            return;
        }
        HashMap map = new HashMap();
        FragmentActivity activity = getActivity();
        String stringExtra = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getStringExtra("osf");
        if (stringExtra == null) {
            stringExtra = "index";
        }
        map.put("osf", stringExtra);
        ra.b.f15635a.a(map, new b());
    }

    public final void onVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-191781930")) {
            iSurgeon.surgeon$dispatch("-191781930", new Object[]{this, aVar});
            return;
        }
        super.onVisible(aVar);
        if (oa.c.a().b()) {
            AESearchView aESearchView = this.f6615a;
            if (aESearchView == null) {
                i.o("svProductSearch");
                throw null;
            }
            aESearchView.onBecomeVisible();
        } else if (!this.f6619e) {
            AESearchView aESearchView2 = this.f6615a;
            if (aESearchView2 == null) {
                i.o("svProductSearch");
                throw null;
            }
            aESearchView2.onBecomeVisible();
        }
        this.f6619e = true;
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("companyId");
            String string2 = arguments.getString(com.alibaba.aliexpress.android.search.core.net.datasource.bean.SearchPageParams.KEY_ST);
            String string3 = arguments.getString(SearchPageParams.KEY_SELLER_ADMIN_SEQ);
            String string4 = arguments.getString("storeNo");
            boolean z10 = arguments.getBoolean("af_only");
            String strM2 = M2();
            if (strM2 != null) {
                AESearchView aESearchView3 = this.f6615a;
                if (aESearchView3 != null) {
                    aESearchView3.setQueryHint(i8.a.f13993a.a(strM2));
                    return;
                } else {
                    i.o("svProductSearch");
                    throw null;
                }
            }
            if (R2()) {
                P2();
                return;
            }
            if (Q2()) {
                AESearchView aESearchView4 = this.f6615a;
                if (aESearchView4 != null) {
                    aESearchView4.setQueryHint(new AeSearchBarActionPointDTO());
                    return;
                } else {
                    i.o("svProductSearch");
                    throw null;
                }
            }
            if (oa.c.a().c() != null && !z10 && TextUtils.isEmpty(string) && TextUtils.isEmpty(string3) && TextUtils.isEmpty(string2) && TextUtils.isEmpty(string4) && TextUtils.isEmpty(this.f6616b)) {
                AeSearchBarActionPointDTO aeSearchBarActionPointDTOC = oa.c.a().c();
                AESearchView aESearchView5 = this.f6615a;
                if (aESearchView5 == null) {
                    i.o("svProductSearch");
                    throw null;
                }
                i.e(aeSearchBarActionPointDTOC, "aeSearchBarActionPointDTO");
                aESearchView5.setQueryHint(aeSearchBarActionPointDTOC);
            }
        }
    }
}
