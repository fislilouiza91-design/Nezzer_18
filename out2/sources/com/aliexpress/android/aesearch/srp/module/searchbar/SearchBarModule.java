package com.aliexpress.android.aesearch.srp.module.searchbar;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.z0;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.aesearch.srp.config.SrpSwitcher;
import com.aliexpress.android.aesearch.srp.page.SearchPageViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.coinsdk.service.ICoinAccountService;
import com.aliexpress.module.coinsdk.service.account.CoinEntryHandle;
import com.aliexpress.module.coinsdk.service.account.CoinEntryParams;
import com.aliexpress.module.coinsdk.service.account.CoinEntryViewType;
import com.aliexpress.module.coinsdk.service.account.CoinGrantResult;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchBarModule extends j00.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a k = new a();

    @NotNull
    public static final String[] l = {"osf", "domainParams", "st", "extraParams", "selectedSwitches", "prt", "hideSuggestView", "searchBizScene", "sellerId"};

    @Nullable
    public SearchBarView d;

    @Nullable
    public ImageView e;
    public f f;

    @Nullable
    public Boolean i;

    @Nullable
    public FragmentActivity j;

    @NotNull
    public final String c = "bigSaleBanner";

    @NotNull
    public Map<String, String> g = i0.e();

    @NotNull
    public final j10.a h = new j10.a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final HashMap<String, String> a(String str, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1605212037")) {
                return (HashMap) iSurgeon.surgeon$dispatch("1605212037", new Object[]{this, str, Boolean.valueOf(z)});
            }
            HashMap<String, String> mapG = i0.g(new Pair[]{new Pair("spm-cnt", "a1z65.productlist.searchbar"), new Pair("spmc", "searchbar")});
            if (z && str != null && !w.E(str)) {
                mapG.put("osf", str);
            }
            return mapG;
        }
    }

    public static void p(CoinGrantResult coinGrantResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-102965773")) {
            iSurgeon.surgeon$dispatch("-102965773", new Object[]{coinGrantResult});
        } else {
            i.f(coinGrantResult, "<anonymous parameter 0>");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static void q(SearchBarModule searchBarModule, SearchPageViewModel searchPageViewModel, i10.c cVar) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2025221568")) {
            iSurgeon.surgeon$dispatch("-2025221568", new Object[]{searchBarModule, searchPageViewModel, cVar});
            return;
        }
        i.f(searchBarModule, "this$0");
        SearchBarView searchBarView = searchBarModule.d;
        j10.a aVar = searchBarModule.h;
        if (searchBarView != null) {
            searchBarView.updateQuery(cVar.e());
            boolean zH = cVar.h();
            String str = searchPageViewModel.j1().b().get("osf");
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            searchBarView.setMainSearch(zH, str);
            searchBarView.updateNewBadge(cVar.f());
            searchBarView.updateAtmosphere(aVar.f(cVar.d(), cVar.b(), cVar.c(), cVar.g()), cVar.g());
            boolean zD = aVar.d(cVar.d());
            searchBarView.updateBackArrowColor(zD, cVar.g());
            searchBarModule.u(zD);
        }
        String strB = cVar.b();
        boolean zC = cVar.c();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-782173775")) {
            iSurgeon2.surgeon$dispatch("-782173775", new Object[]{searchBarModule, strB, Boolean.valueOf(zC)});
            return;
        }
        ImageView imageView = searchBarModule.e;
        if (imageView == null) {
            return;
        }
        if (!aVar.c(strB, zC)) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            g.n().q(imageView, RequestParams.p().O0(strB));
        }
    }

    public static final void r(SearchBarModule searchBarModule) {
        searchBarModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "408370715")) {
            iSurgeon.surgeon$dispatch("408370715", new Object[]{searchBarModule});
            return;
        }
        try {
            ICoinAccountService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ICoinAccountService.class);
            Result.constructor-impl(serviceInstance != null ? serviceInstance.grantCoins("SRP", new a9.f(), SrpSwitcher.a.b("enable_srp_coin_animat", true)) : null);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static final void s(SearchBarModule searchBarModule, Activity activity, String str) {
        searchBarModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1719031968")) {
            iSurgeon.surgeon$dispatch("1719031968", new Object[]{searchBarModule, activity, str});
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(PhotoPickerActivity.IS_CHOOSE_ONE, true);
        bundle.putBoolean(PhotoPickerActivity.IS_TAKE_PHOTO, true);
        bundle.putBoolean(PhotoPickerActivity.IS_SHOW_QUESTION, true);
        bundle.putString("osf", str);
        bundle.putBoolean(PhotoPickerActivity.IS_TAKE_ONE_PHOTO_SAVE, true);
        Nav.d(activity).C(bundle).y(Uri.parse("https://m.aliexpress.com/app/search/imageSearch.html").buildUpon().appendQueryParameter("cf", str).build());
    }

    public static final void t(SearchBarModule searchBarModule, Activity activity, String str) {
        Boolean boolW;
        searchBarModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1503209927")) {
            iSurgeon.surgeon$dispatch("1503209927", new Object[]{searchBarModule, activity, str});
            return;
        }
        try {
            Bundle bundle = new Bundle();
            String[] strArr = l;
            for (int i = 0; i < 9; i++) {
                String str2 = strArr[i];
                String str3 = searchBarModule.g.get(str2);
                if (str3 != null && str3.length() != 0) {
                    bundle.putString(str2, str3);
                }
            }
            bundle.putString("query", str);
            String str4 = searchBarModule.g.get("companyId");
            String str5 = InitSecurityBridge.BLANK_STRING;
            if (str4 == null) {
                str4 = InitSecurityBridge.BLANK_STRING;
            }
            if (str4.length() > 0) {
                bundle.putString("companyId", str4);
            }
            String str6 = searchBarModule.g.get("sellerAdminSeq");
            if (str6 != null) {
                str5 = str6;
            }
            if (str5.length() > 0) {
                bundle.putString("sellerAdminSeq", str5);
            }
            String str7 = searchBarModule.g.get("is_from_aff");
            bundle.putBoolean("is_from_aff", (str7 == null || (boolW = w.W(str7)) == null) ? false : boolW.booleanValue());
            bundle.putBoolean("back_reload_hint", false);
            Nav.d(activity).C(bundle).y(Uri.parse("https://m.aliexpress.com/app/search.htm"));
        } catch (Exception unused) {
        }
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1361149593") ? (String) iSurgeon.surgeon$dispatch("-1361149593", new Object[]{this}) : this.c;
    }

    @Override // j00.c
    public final void f(@NotNull j00.d dVar) {
        Object obj;
        int dimensionPixelSize = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "882482981")) {
            iSurgeon.surgeon$dispatch("882482981", new Object[]{this, dVar});
            return;
        }
        SearchPageViewModel searchPageViewModel = (SearchPageViewModel) new z0(dVar.c()).a(SearchPageViewModel.class);
        AEBasicFragment aEBasicFragmentC = dVar.c();
        Context context = dVar.d().getContext();
        i.e(context, "context.rootView.context");
        this.f = (f) new z0(aEBasicFragmentC, new f.a(context)).a(f.class);
        Map<String, String> mapB = searchPageViewModel.j1().b();
        this.g = mapB;
        f fVar = this.f;
        if (fVar == null) {
            i.o("viewModel");
            throw null;
        }
        fVar.T0(searchPageViewModel.j1().d(), mapB);
        SearchBarView searchBarView = (SearchBarView) dVar.d().findViewById(2131366230);
        this.d = searchBarView;
        if (searchBarView != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            searchBarView.setListener(InstrumentAPI.support(iSurgeon2, "2046598636") ? (c) iSurgeon2.surgeon$dispatch("2046598636", new Object[]{this, dVar}) : new c(dVar, this));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1165038827")) {
                iSurgeon3.surgeon$dispatch("1165038827", new Object[]{this});
            } else {
                ke.i.f("Page_ProductList", "Search_Bar_Exposure", k.a(this.g.get("osf"), true));
            }
        }
        this.j = dVar.c().getActivity();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1095379086")) {
            iSurgeon4.surgeon$dispatch("1095379086", new Object[]{this, dVar});
        } else {
            ICoinAccountService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ICoinAccountService.class);
            if (serviceInstance != null) {
                try {
                    FragmentActivity fragmentActivity = this.j;
                    if (fragmentActivity == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    CoinEntryHandle coinEntryHandleCreateCoinEntry = serviceInstance.createCoinEntry(fragmentActivity, new CoinEntryParams("SRP", CoinEntryViewType.ICON_ROLLING_NUMBER), dVar.c().getViewLifecycleOwner().getLifecycle());
                    obj = Result.constructor-impl(coinEntryHandleCreateCoinEntry != null ? coinEntryHandleCreateCoinEntry.getView() : null);
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    View view = (View) obj;
                    SearchBarView searchBarView2 = this.d;
                    if (searchBarView2 != null) {
                        searchBarView2.mountCoinEntry(view);
                    }
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "979247520")) {
            iSurgeon5.surgeon$dispatch("979247520", new Object[]{this});
        } else {
            n("event_search_data_received", new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.searchbar.SearchBarModule$subscribeCoinGrant$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m547invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m547invoke() {
                    SearchEventBus searchEventBusB;
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "681421757")) {
                        iSurgeon6.surgeon$dispatch("681421757", new Object[]{this});
                        return;
                    }
                    j00.d dVarC = this.this$0.c();
                    if (dVarC != null && (searchEventBusB = dVarC.b()) != null) {
                        searchEventBusB.g(this.this$0);
                    }
                    SearchBarModule.r(this.this$0);
                }
            });
        }
        this.e = (ImageView) dVar.d().findViewById(2131364103);
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "448908719")) {
            dimensionPixelSize = ((Integer) iSurgeon6.surgeon$dispatch("448908719", new Object[]{this, dVar})).intValue();
        } else {
            Resources resources = dVar.d().getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                dimensionPixelSize = resources.getDimensionPixelSize(identifier);
            }
        }
        int i = (int) (48 * dVar.d().getResources().getDisplayMetrics().density);
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.getLayoutParams().height = dimensionPixelSize + i;
            imageView.requestLayout();
        }
        f fVar2 = this.f;
        if (fVar2 == null) {
            i.o("viewModel");
            throw null;
        }
        fVar2.S0().f(dVar.c(), new com.alibaba.global.payment.sdk.viewmodel.base.page2.b(this, searchPageViewModel, 1));
        o("ai_query_update", new kv1.l<i10.a, l>() { // from class: com.aliexpress.android.aesearch.srp.module.searchbar.SearchBarModule$onCreate$aiQueryCallback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((i10.a) obj2);
                return l.a;
            }

            public final void invoke(@Nullable i10.a aVar) {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "638298042")) {
                    iSurgeon7.surgeon$dispatch("638298042", new Object[]{this, aVar});
                    return;
                }
                String strA = aVar != null ? aVar.a() : null;
                if (strA == null) {
                    strA = InitSecurityBridge.BLANK_STRING;
                }
                if (strA.length() > 0) {
                    f fVar3 = this.this$0.f;
                    if (fVar3 != null) {
                        fVar3.W0(strA);
                        return;
                    } else {
                        i.o("viewModel");
                        throw null;
                    }
                }
                f fVar4 = this.this$0.f;
                if (fVar4 != null) {
                    fVar4.V0();
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
        o("event_brandzone_bg_state", new kv1.l<Boolean, l>() { // from class: com.aliexpress.android.aesearch.srp.module.searchbar.SearchBarModule$onCreate$brandZoneCallback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Boolean) obj2);
                return l.a;
            }

            public final void invoke(@Nullable Boolean bool) {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "1462036766")) {
                    iSurgeon7.surgeon$dispatch("1462036766", new Object[]{this, bool});
                    return;
                }
                f fVar3 = this.this$0.f;
                if (fVar3 != null) {
                    fVar3.Z0(i.a(bool, Boolean.TRUE));
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
        o("event_brandzone_bg_alpha", new kv1.l<Float, l>() { // from class: com.aliexpress.android.aesearch.srp.module.searchbar.SearchBarModule$onCreate$brandZoneAlphaCallback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Float) obj2);
                return l.a;
            }

            public final void invoke(@Nullable Float f) {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-1421013774")) {
                    iSurgeon7.surgeon$dispatch("-1421013774", new Object[]{this, f});
                    return;
                }
                f fVar3 = this.this$0.f;
                if (fVar3 != null) {
                    fVar3.Y0(f != null ? f.floatValue() : CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-8436146")) {
            iSurgeon.surgeon$dispatch("-8436146", new Object[]{this});
            return;
        }
        if (i.a(this.i, Boolean.TRUE)) {
            u(false);
        }
        this.j = null;
        SearchBarView searchBarView = this.d;
        if (searchBarView != null) {
            searchBarView.setListener(null);
        }
        this.d = null;
        this.e = null;
    }

    @Override // j00.c
    public final void m(@Nullable wx.b bVar) {
        JSONObject jSONObjectY0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "19873512")) {
            iSurgeon.surgeon$dispatch("19873512", new Object[]{this, bVar});
            return;
        }
        JSONObject jSONObject = (bVar == null || (jSONObjectY0 = bVar.y0()) == null) ? null : jSONObjectY0.getJSONObject("content");
        if (jSONObject == null) {
            return;
        }
        String string = jSONObject.getString("bgdImageUpper");
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        boolean z = !i.a(jSONObject.getString("isLightMode"), "false");
        f fVar = this.f;
        if (fVar != null) {
            fVar.X0(string, z);
        } else {
            i.o("viewModel");
            throw null;
        }
    }

    public final void u(boolean z) {
        FragmentActivity fragmentActivity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493401387")) {
            iSurgeon.surgeon$dispatch("-493401387", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (i.a(this.i, Boolean.valueOf(z)) || (fragmentActivity = this.j) == null) {
            return;
        }
        if (z) {
            oi.d.f(fragmentActivity);
        } else {
            oi.d.g(fragmentActivity);
        }
        this.i = Boolean.valueOf(z);
    }
}
