package com.aliexpress.component.searchframework.rcmd.detail.combine;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.aliexpress.android.newsearch.search.collectbill.CollectViewCreator;
import com.alibaba.aliexpress.android.newsearch.search.collectbill.ICollectBillViewCreator;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.floor.d;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/component/searchframework/rcmd/detail/combine/DetailStoreCombineRcmdNewFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "<init>", "()V", "a", "module-search-recommend_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DetailStoreCombineRcmdNewFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final a f = new a();

    @NotNull
    public static final String g = "DetailStoreCombineRcmdFragment";
    public View a;

    @Nullable
    public JSONObject b;
    public View c;
    public View d;
    public FrameLayout e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final DetailStoreCombineRcmdNewFragment a(@NotNull Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-267639780")) {
                return (DetailStoreCombineRcmdNewFragment) iSurgeon.surgeon$dispatch("-267639780", new Object[]{this, intent});
            }
            i.f(intent, "intent");
            DetailStoreCombineRcmdNewFragment detailStoreCombineRcmdNewFragment = new DetailStoreCombineRcmdNewFragment();
            Bundle bundle = new Bundle();
            if (intent.getExtras() != null) {
                bundle.putAll(intent.getExtras());
            }
            detailStoreCombineRcmdNewFragment.setArguments(bundle);
            return detailStoreCombineRcmdNewFragment;
        }
    }

    public static void E2(DetailStoreCombineRcmdNewFragment detailStoreCombineRcmdNewFragment, Object obj, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "449839755")) {
            iSurgeon.surgeon$dispatch("449839755", new Object[]{detailStoreCombineRcmdNewFragment, obj, view});
        } else {
            ke.i.F("DetailCombineRec", "detail_shopmore_click", detailStoreCombineRcmdNewFragment.getKvMap());
            Nav.d(detailStoreCombineRcmdNewFragment.getContext()).z((String) obj);
        }
    }

    @JvmStatic
    @NotNull
    public static final DetailStoreCombineRcmdNewFragment F2(@NotNull Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "718518948") ? (DetailStoreCombineRcmdNewFragment) iSurgeon.surgeon$dispatch("718518948", new Object[]{intent}) : f.a(intent);
    }

    @NotNull
    public final Map<String, String> getKvMap() {
        String string;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-673649629")) {
            return (Map) iSurgeon.surgeon$dispatch("-673649629", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObject = this.b;
        if (jSONObject == null || (obj = jSONObject.get("scenario")) == null || (string = obj.toString()) == null) {
            string = "appCombineDeliveryRecommend";
        }
        linkedHashMap.put("scenario", string);
        String strG = e.q().g();
        i.e(strG, "getInstance().countryCode");
        linkedHashMap.put("countryId", strG);
        String appLanguage = tg0.i.e().getAppLanguage();
        i.e(appLanguage, "getInstance().appLanguage");
        linkedHashMap.put("language", appLanguage);
        return linkedHashMap;
    }

    @Nullable
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1950658716") ? (String) iSurgeon.surgeon$dispatch("-1950658716", new Object[]{this}) : "DetailCombineRec";
    }

    @Nullable
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1188803468") ? (String) iSurgeon.surgeon$dispatch("-1188803468", new Object[]{this}) : "detailcombinerec";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "509226096")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("509226096", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "66072222")) {
            return (View) iSurgeon.surgeon$dispatch("66072222", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("tppParams")) != null) {
            try {
                Object obj = JSON.parse(string);
                i.d(obj, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                this.b = (JSONObject) obj;
            } catch (Exception e) {
                l.d(this.g, e, new Object[0]);
            }
        }
        View viewInflate = layoutInflater.inflate(2131559295, viewGroup, false);
        i.e(viewInflate, "inflater.inflate(R.layou…md_new, container, false)");
        this.a = viewInflate;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-299752557")) {
            iSurgeon2.surgeon$dispatch("-299752557", new Object[]{this});
        } else {
            View view = this.a;
            if (view == null) {
                i.o("containerView");
                throw null;
            }
            View viewFindViewById = view.findViewById(2131362776);
            i.d(viewFindViewById, "null cannot be cast to non-null type android.view.View");
            this.d = viewFindViewById;
            View view2 = this.a;
            if (view2 == null) {
                i.o("containerView");
                throw null;
            }
            View viewFindViewById2 = view2.findViewById(2131364668);
            i.d(viewFindViewById2, "null cannot be cast to non-null type android.view.View");
            this.c = viewFindViewById2;
            View view3 = this.a;
            if (view3 == null) {
                i.o("containerView");
                throw null;
            }
            View viewFindViewById3 = view3.findViewById(2131363630);
            i.d(viewFindViewById3, "null cannot be cast to non-null type android.widget.FrameLayout");
            this.e = (FrameLayout) viewFindViewById3;
            ICollectBillViewCreator activity = getActivity();
            ICollectBillViewCreator iCollectBillViewCreator = activity instanceof ICollectBillViewCreator ? activity : null;
            if (iCollectBillViewCreator != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                CollectViewCreator collectCreator = iCollectBillViewCreator.getCollectCreator();
                View collectBillView = collectCreator != null ? collectCreator.getCollectBillView() : null;
                iCollectBillViewCreator.getCollectCreator();
                if (collectBillView != null) {
                    FrameLayout frameLayout = this.e;
                    if (frameLayout == null) {
                        i.o("collectBillContainer");
                        throw null;
                    }
                    frameLayout.addView(collectBillView, layoutParams);
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1211140965")) {
                iSurgeon3.surgeon$dispatch("-1211140965", new Object[]{this});
            } else {
                try {
                    Bundle arguments2 = getArguments();
                    Object obj2 = JSON.parse(arguments2 != null ? arguments2.getString("combineOrderParams") : null);
                    i.d(obj2, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                    JSONObject jSONObject = (JSONObject) obj2;
                    View view4 = this.a;
                    if (view4 == null) {
                        i.o("containerView");
                        throw null;
                    }
                    View viewFindViewById4 = view4.findViewById(2131367442);
                    i.d(viewFindViewById4, "null cannot be cast to non-null type android.view.View");
                    Object obj3 = jSONObject.get("actionUrl");
                    if (obj3 != null && (obj3 instanceof String)) {
                        viewFindViewById4.setOnClickListener(new d(this, obj3, 2));
                    }
                    Object obj4 = jSONObject.get("progressInfo");
                    i.d(obj4, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                    Object obj5 = ((JSONObject) obj4).get("progressFinish");
                    if (obj5 instanceof String) {
                        if ("true".equals(obj5)) {
                            View view5 = this.d;
                            if (view5 == null) {
                                i.o("loadingView");
                                throw null;
                            }
                            view5.setVisibility(8);
                            FrameLayout frameLayout2 = this.e;
                            if (frameLayout2 == null) {
                                i.o("collectBillContainer");
                                throw null;
                            }
                            frameLayout2.setVisibility(0);
                        } else {
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "-1296160884")) {
                                iSurgeon4.surgeon$dispatch("-1296160884", new Object[]{this, jSONObject});
                            }
                        }
                    }
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
        }
        View view6 = this.a;
        if (view6 != null) {
            return view6;
        }
        i.o("containerView");
        throw null;
    }
}
