package com.aliexpress.android.moduleaidetail.ui.toolbar;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.g2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.f0;
import androidx.lifecycle.x;
import com.alibaba.aliexpress.android.search.widget.CommonSearchBox;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.widgets.k0;
import com.alibaba.global.payment.ui.widgets.n0;
import com.alibaba.global.payment.ui.widgets.s0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.floor.k;
import com.aliexpress.android.aehome.page.p;
import com.aliexpress.android.aehome.page.q;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.aesearch.service.searchbar.ISearchBarModuleService;
import com.aliexpress.android.aesearch.service.searchbar.SearchBarOptions;
import com.aliexpress.android.moduleaidetail.types.toolbar.DetailToolbarScrollResolver;
import com.aliexpress.android.moduleaidetail.types.toolbar.ToolbarState;
import com.aliexpress.android.moduleaidetail.ui.q0;
import com.aliexpress.android.moduleaidetail.ui.r0;
import com.aliexpress.android.moduleaidetail.ui.t0;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.search.service.widget.ISearchBox;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.open.fragment.OpenWalletValueFragment;
import dh0.c0;
import dh0.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.d0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final FragmentActivity a;

    @Nullable
    public final Toolbar b;

    @NotNull
    public final d70.a c;

    @Nullable
    public CommonSearchBox d;

    @Nullable
    public mz.a e;

    @NotNull
    public final a f;

    @NotNull
    public final d60.a g;

    @NotNull
    public final d60.a h;

    @Nullable
    public String i;

    @Nullable
    public String j;

    @Nullable
    public j50.a k;

    @Nullable
    public JSONObject l;

    @Nullable
    public String m;

    @NotNull
    public final kotlin.e n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;

    @Nullable
    public Boolean s;

    public c(@Nullable FragmentActivity fragmentActivity, @Nullable Toolbar toolbar, @NotNull d70.a aVar) {
        i.f(aVar, "toolbarViewModel");
        this.a = fragmentActivity;
        this.b = toolbar;
        this.c = aVar;
        this.f = new a(aVar.i());
        this.g = new d60.a();
        this.h = new d60.a();
        this.n = kotlin.f.b(new kv1.a<h>() { // from class: com.aliexpress.android.moduleaidetail.ui.toolbar.AIDetailToolbarHelper$mDelayDuplicateAction$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final h m766invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "703036755") ? (h) iSurgeon.surgeon$dispatch("703036755", new Object[]{this}) : new h();
            }
        });
        if (fragmentActivity != null) {
            fragmentActivity.getSharedPreferences("detail_toolbar", 0);
        }
    }

    public static void a(c cVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-891463264")) {
            iSurgeon.surgeon$dispatch("-891463264", new Object[]{cVar, view});
        } else {
            i.f(cVar, "this$0");
            Nav.d(cVar.a).D(67108864).z("https://m.aliexpress.com/home.htm");
        }
    }

    public static void b(c cVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637682678")) {
            iSurgeon.surgeon$dispatch("-1637682678", new Object[]{cVar, view});
            return;
        }
        i.f(cVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1841450077")) {
            iSurgeon2.surgeon$dispatch("-1841450077", new Object[]{cVar});
            return;
        }
        try {
            j50.a aVar = cVar.k;
            if (aVar != null) {
                j50.a.f(aVar, "BDG_Search_Icon_Click", "searchBtn", null, null, 28);
            }
            FragmentActivity fragmentActivity = cVar.a;
            if (fragmentActivity != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("back_reload_hint", false);
                bundle.putString("osf", "detail");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("osf", "detail");
                String str = cVar.i;
                String str2 = InitSecurityBridge.BLANK_STRING;
                if (str == null) {
                    str = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap.put("itemId", str);
                String str3 = cVar.i;
                if (str3 != null) {
                    str2 = str3;
                }
                linkedHashMap.put("trigger_item_list", str2);
                bundle.putString("commonTransferData", JSON.toJSONString(linkedHashMap));
                Nav.d(fragmentActivity).C(bundle).z("https://m.aliexpress.com/app/search.htm");
                c0.i(fragmentActivity);
            }
            ke.i.F("Detail", "ClickSearch", cVar.l());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void c(c cVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-215770655")) {
            iSurgeon.surgeon$dispatch("-215770655", new Object[]{cVar, view});
            return;
        }
        i.f(cVar, "this$0");
        FragmentActivity fragmentActivity = cVar.a;
        if (fragmentActivity != null) {
            fragmentActivity.finish();
        }
    }

    public static void d(c cVar, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1548843127")) {
            iSurgeon.surgeon$dispatch("-1548843127", new Object[]{cVar, num});
            return;
        }
        i.f(cVar, "this$0");
        Toolbar toolbar = cVar.b;
        Drawable background = toolbar != null ? toolbar.getBackground() : null;
        if (background == null) {
            return;
        }
        i.e(num, "alpha");
        background.setAlpha(num.intValue());
    }

    public static void e(c cVar) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "314649224")) {
            iSurgeon.surgeon$dispatch("314649224", new Object[]{cVar});
            return;
        }
        i.f(cVar, "this$0");
        JSONObject jSONObject2 = cVar.l;
        if (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("selectSkuPriceCo")) == null) {
            JSONObject jSONObject3 = cVar.l;
            jSONObject = jSONObject3 != null ? jSONObject3.getJSONObject("selectSKUPriceInfo") : null;
        }
        f.b(f.a, cVar.a, cVar.l, jSONObject, cVar.m, null, 16);
    }

    public static void f(c cVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1163572336")) {
            iSurgeon.surgeon$dispatch("-1163572336", new Object[]{cVar, view});
            return;
        }
        i.f(cVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-162951362")) {
            iSurgeon2.surgeon$dispatch("-162951362", new Object[]{cVar});
            return;
        }
        if (DetailToolbarScrollResolver.a.g(cVar.l != null)) {
            j50.a aVar = cVar.k;
            if (aVar != null) {
                j50.a.f(aVar, "BDG_Share_Btn_Click", "navibar", "share", null, 24);
            }
            ke.i.F("Detail", "Share", cVar.l());
            if (cVar.o) {
                ke.i.F("Detail", "socialShare", cVar.l());
            }
        }
        if (cVar.l == null || cVar.a == null) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon3, "-860077253") ? (h) iSurgeon3.surgeon$dispatch("-860077253", new Object[]{cVar}) : (h) cVar.n.getValue()).a(new n0(cVar));
    }

    public static void g(c cVar, Float f) {
        mz.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145261076")) {
            iSurgeon.surgeon$dispatch("-2145261076", new Object[]{cVar, f});
            return;
        }
        i.f(cVar, "this$0");
        if (cVar.c.i() || (aVar = cVar.e) == null) {
            return;
        }
        i.e(f, "progress");
        aVar.a(f.floatValue());
    }

    public final void A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2061004108")) {
            iSurgeon.surgeon$dispatch("2061004108", new Object[]{this});
        } else {
            this.o = true;
            w();
        }
    }

    public final void h(Toolbar toolbar) {
        Object next;
        Toolbar.LayoutParams layoutParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "916625193")) {
            iSurgeon.surgeon$dispatch("916625193", new Object[]{this, toolbar});
            return;
        }
        Drawable navigationIcon = toolbar.getNavigationIcon();
        if (navigationIcon == null) {
            return;
        }
        IntRange intRangeE = kotlin.ranges.h.e(0, toolbar.getChildCount());
        ArrayList arrayList = new ArrayList();
        d0 it = intRangeE.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View childAt = toolbar.getChildAt(it.c());
            layoutParams = childAt instanceof ImageButton ? (ImageButton) childAt : null;
            if (layoutParams != null) {
                arrayList.add(layoutParams);
            }
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((ImageButton) next).getDrawable() != navigationIcon);
        ImageButton imageButton = (ImageButton) next;
        if (imageButton == null) {
            return;
        }
        Toolbar.LayoutParams layoutParams2 = imageButton.getLayoutParams();
        layoutParams = layoutParams2 instanceof Toolbar.LayoutParams ? layoutParams2 : null;
        if (layoutParams != null) {
            ((ActionBar.LayoutParams) layoutParams).gravity = 8388627;
            imageButton.setLayoutParams(layoutParams);
        }
    }

    public final void i(ToolbarState toolbarState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1732536654")) {
            iSurgeon.surgeon$dispatch("-1732536654", new Object[]{this, toolbarState});
        } else {
            Toolbar toolbar = this.b;
            this.f.a(toolbar != null ? toolbar.getContext() : null, toolbarState);
        }
    }

    public final void j(ToolbarState toolbarState) {
        CommonSearchBox commonSearchBox;
        Window window;
        g2.d bVar;
        g2.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936505955")) {
            iSurgeon.surgeon$dispatch("936505955", new Object[]{this, toolbarState});
            return;
        }
        ToolbarState toolbarState2 = ToolbarState.NORMAL;
        boolean z = toolbarState == toolbarState2;
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null && (window = fragmentActivity.getWindow()) != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 35) {
                View decorView = window.getDecorView();
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 30) {
                    dVar = new g2.d(window);
                } else {
                    if (i2 >= 26) {
                        bVar = new g2.c(window, decorView);
                    } else {
                        bVar = i2 >= 23 ? new g2.b(window, decorView) : new g2.a(window, decorView);
                    }
                    dVar = bVar;
                }
                dVar.b(z);
            } else if (i >= 23) {
                window.getDecorView().setSystemUiVisibility((z ? 8192 : 0) | 1024);
            }
        }
        if (this.c.i() && toolbarState == toolbarState2 && x50.a.a.b()) {
            j50.a aVar = this.k;
            if (aVar != null) {
                j50.a.b(aVar, "Page_Detail_BDG_SearchBar_Exposure", "searchbar", null, null, null, 28);
            }
            d60.a aVar2 = this.h;
            if (aVar2.a()) {
                return;
            }
            if (!aVar2.b(this.d != null) || (commonSearchBox = this.d) == null) {
                return;
            }
            commonSearchBox.j();
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907847594")) {
            iSurgeon.surgeon$dispatch("1907847594", new Object[]{this});
            return;
        }
        mz.a aVar = this.e;
        if (aVar != null) {
            if (aVar != null) {
                aVar.destroy();
            }
            Toolbar toolbar = this.b;
            if (toolbar != null && (viewGroup = (ViewGroup) toolbar.findViewById(2131366111)) != null) {
                viewGroup.removeAllViews();
            }
        }
        this.e = null;
        this.s = null;
    }

    public final Map<String, String> l() {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1950335936")) {
            return (Map) iSurgeon.surgeon$dispatch("1950335936", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("productid", this.i);
        linkedHashMap.put("sourceType", this.m);
        JSONObject jSONObject2 = this.l;
        String string = null;
        linkedHashMap.put("buriedData", jSONObject2 != null ? jSONObject2.getString("buriedData") : null);
        JSONObject jSONObject3 = this.l;
        if (jSONObject3 != null && (jSONObject = jSONObject3.getJSONObject("itemInfo")) != null) {
            string = jSONObject.getString("topCategoryId");
        }
        linkedHashMap.put("topCategoryId", string);
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:196:0x033f  */
    /* JADX WARN: Code duplicated, block: B:197:0x034c  */
    /* JADX WARN: Code duplicated, block: B:199:0x034f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x0351  */
    /* JADX WARN: Code duplicated, block: B:201:0x035b  */
    /* JADX WARN: Code duplicated, block: B:204:0x035f  */
    /* JADX WARN: Code duplicated, block: B:206:0x0375  */
    /* JADX WARN: Code duplicated, block: B:210:0x0389  */
    /* JADX WARN: Code duplicated, block: B:212:0x039f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:216:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:217:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:223:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:226:0x03df  */
    /* JADX WARN: Code duplicated, block: B:228:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:230:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:233:0x0412  */
    /* JADX WARN: Code duplicated, block: B:237:0x042c  */
    /* JADX WARN: Code duplicated, block: B:240:0x0443  */
    /* JADX WARN: Code duplicated, block: B:242:0x045d  */
    /* JADX WARN: Code duplicated, block: B:250:0x0472  */
    /* JADX WARN: Code duplicated, block: B:251:0x0474 A[Catch: all -> 0x04b9, TryCatch #2 {all -> 0x04b9, blocks: (B:248:0x0468, B:257:0x04b3, B:251:0x0474, B:253:0x047e, B:256:0x04ae, B:255:0x048f), top: B:368:0x0468 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x047e A[Catch: all -> 0x04b9, TryCatch #2 {all -> 0x04b9, blocks: (B:248:0x0468, B:257:0x04b3, B:251:0x0474, B:253:0x047e, B:256:0x04ae, B:255:0x048f), top: B:368:0x0468 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x048f A[Catch: all -> 0x04b9, TryCatch #2 {all -> 0x04b9, blocks: (B:248:0x0468, B:257:0x04b3, B:251:0x0474, B:253:0x047e, B:256:0x04ae, B:255:0x048f), top: B:368:0x0468 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:266:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:267:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:272:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:275:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:276:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:278:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:281:0x0513 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:282:0x0515  */
    /* JADX WARN: Code duplicated, block: B:283:0x051d  */
    /* JADX WARN: Code duplicated, block: B:286:0x0522  */
    /* JADX WARN: Code duplicated, block: B:287:0x0529  */
    /* JADX WARN: Code duplicated, block: B:290:0x0576  */
    /* JADX WARN: Code duplicated, block: B:292:0x057f  */
    /* JADX WARN: Code duplicated, block: B:295:0x0585  */
    /* JADX WARN: Code duplicated, block: B:296:0x0588  */
    /* JADX WARN: Code duplicated, block: B:299:0x058d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:301:0x0590  */
    /* JADX WARN: Code duplicated, block: B:304:0x0597  */
    /* JADX WARN: Code duplicated, block: B:306:0x059c  */
    /* JADX WARN: Code duplicated, block: B:311:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:313:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:314:0x05cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:315:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:316:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:319:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:321:0x0619  */
    /* JADX WARN: Code duplicated, block: B:326:0x0643  */
    /* JADX WARN: Code duplicated, block: B:327:0x0650  */
    /* JADX WARN: Code duplicated, block: B:330:0x06be  */
    /* JADX WARN: Code duplicated, block: B:331:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:333:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:334:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:337:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:339:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:340:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:344:0x0719  */
    /* JADX WARN: Code duplicated, block: B:347:0x0730  */
    /* JADX WARN: Code duplicated, block: B:350:0x0741  */
    /* JADX WARN: Code duplicated, block: B:354:0x0751  */
    /* JADX WARN: Code duplicated, block: B:358:0x0769  */
    /* JADX WARN: Code duplicated, block: B:361:0x077f  */
    /* JADX WARN: Code duplicated, block: B:368:0x0468 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x0426 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x040c A[SYNTHETIC] */
    public final void m(@NotNull x xVar, @Nullable String str, @Nullable String str2, @NotNull Map<String, String> map) {
        char c;
        ISurgeon iSurgeon;
        ViewGroup viewGroup;
        ToolbarState toolbarState;
        ISurgeon iSurgeon2;
        ViewGroup viewGroup2;
        d70.a aVar;
        String str3;
        CommonSearchBox commonSearchBoxA;
        ViewGroup view;
        CommonSearchBox commonSearchBox;
        ISurgeon iSurgeon3;
        ViewGroup viewGroup3;
        ISearchBox iSearchBoxA;
        ViewGroup view2;
        ISurgeon iSurgeon4;
        Map linkedHashMap;
        String key;
        String value;
        Map map2;
        ISurgeon iSurgeon5;
        mz.a aVar2;
        Object obj;
        Object obj2;
        mz.a aVar3;
        ISearchBarModuleService iSearchBarModuleService;
        ISurgeon iSurgeon6;
        SearchBarOptions searchBarOptions;
        mz.a aVarCreateSearchBar;
        CommonSearchBox commonSearchBox2;
        View view3;
        ViewParent parent;
        ViewGroup viewGroup4;
        boolean zBooleanValue;
        View viewFindViewById;
        ISurgeon iSurgeon7;
        int i;
        ISurgeon iSurgeon8;
        Drawable background;
        Float fValueOf;
        Float fValueOf2;
        ToolbarState toolbarState2;
        ToolbarState toolbarState3;
        mz.a aVar4;
        Float fValueOf3;
        Integer num;
        int iIntValue;
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "-1551071782")) {
            iSurgeon9.surgeon$dispatch("-1551071782", new Object[]{this, xVar, str, str2, map});
            return;
        }
        i.f(map, "kvMap");
        this.i = str;
        this.j = str2;
        FragmentActivity fragmentActivity = this.a;
        FrameLayout frameLayout = fragmentActivity != null ? (FrameLayout) fragmentActivity.findViewById(2131363523) : null;
        boolean z = frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getChildCount() > 0;
        Toolbar toolbar = this.b;
        if (toolbar != null) {
            toolbar.setVisibility(z ? 4 : 0);
        }
        ISurgeon iSurgeon10 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon10, "-1707897484");
        d70.a aVar5 = this.c;
        if (!zSupport) {
            if (toolbar != null) {
                toolbar.setBackground(new ColorDrawable(-1));
            }
            Drawable background2 = toolbar != null ? toolbar.getBackground() : null;
            if (background2 != null) {
                background2.setAlpha(0);
            }
            ISurgeon iSurgeon11 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon11, "-1888908925")) {
                iSurgeon11.surgeon$dispatch("-1888908925", new Object[]{this});
            } else if (toolbar != null) {
                toolbar.setPadding(toolbar.getPaddingLeft(), c0.g(fragmentActivity), toolbar.getPaddingRight(), toolbar.getPaddingBottom());
            }
            ISurgeon iSurgeon12 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon12, "283565958")) {
                iSurgeon12.surgeon$dispatch("283565958", new Object[]{this});
            } else {
                View viewFindViewById2 = toolbar != null ? toolbar.findViewById(2131366110) : null;
                AppCompatImageView appCompatImageViewFindViewById = toolbar != null ? toolbar.findViewById(2131364383) : null;
                View viewFindViewById3 = toolbar != null ? toolbar.findViewById(2131368454) : null;
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setVisibility(0);
                }
                if (appCompatImageViewFindViewById != null) {
                    appCompatImageViewFindViewById.setImageTintList(ColorStateList.valueOf(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR));
                }
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setContentDescription("search, button");
                }
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(new s0(this, 2));
                }
            }
            ISurgeon iSurgeon13 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon13, "-943890613")) {
                iSurgeon13.surgeon$dispatch("-943890613", new Object[]{this});
            } else {
                View viewFindViewById4 = toolbar != null ? toolbar.findViewById(2131366113) : null;
                AppCompatImageView appCompatImageViewFindViewById2 = toolbar != null ? toolbar.findViewById(2131364396) : null;
                View viewFindViewById5 = toolbar != null ? toolbar.findViewById(2131368460) : null;
                if (viewFindViewById5 != null) {
                    viewFindViewById5.setVisibility(0);
                }
                if (appCompatImageViewFindViewById2 != null) {
                    appCompatImageViewFindViewById2.setImageResource(aVar5.i() ? 2131232825 : 2131232832);
                }
                if (appCompatImageViewFindViewById2 != null) {
                    appCompatImageViewFindViewById2.setImageTintList(ColorStateList.valueOf(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR));
                }
                z();
                if (viewFindViewById4 != null) {
                    viewFindViewById4.setContentDescription("share, button");
                }
                if (viewFindViewById4 != null) {
                    viewFindViewById4.setOnClickListener(new com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.a(this, 1));
                }
                if (com.aliexpress.service.utils.a.p(fragmentActivity) && appCompatImageViewFindViewById2 != null) {
                    appCompatImageViewFindViewById2.setRotation(180.0f);
                }
            }
            ISurgeon iSurgeon14 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon14, "1189568666")) {
                iSurgeon14.surgeon$dispatch("1189568666", new Object[]{this});
            } else {
                String str4 = this.j;
                if (i.a(str4, "mini_ppc") || i.a(str4, "mid_ppc")) {
                    if (toolbar != null) {
                        toolbar.setNavigationIcon(2131232823);
                    }
                    if (toolbar != null) {
                        toolbar.setNavigationContentDescription("home, button");
                    }
                    if (toolbar != null) {
                        toolbar.setNavigationOnClickListener(new k0(this, 1));
                    }
                } else {
                    int i2 = aVar5.i() ? com.aliexpress.service.utils.a.p(fragmentActivity) ? 2131232822 : 2131232821 : com.aliexpress.service.utils.a.p(fragmentActivity) ? 2131232830 : 2131232829;
                    if (toolbar != null) {
                        toolbar.setNavigationIcon(i2);
                    }
                    if (toolbar != null) {
                        toolbar.setNavigationContentDescription("back, button");
                    }
                    if (toolbar != null) {
                        toolbar.setNavigationOnClickListener(new k(this, 2));
                    }
                }
            }
            if (this.l != null) {
                o();
            }
            j50.a aVar6 = this.k;
            if (aVar6 != null) {
                j50.a.b(aVar6, "Page_Detail_BDG_Back_Btn_Exposure", "navibar", "back", null, null, 24);
            }
            w();
            if (aVar5.c()) {
                ISurgeon iSurgeon15 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon15, "1301518449")) {
                    iSurgeon15.surgeon$dispatch("1301518449", new Object[]{this});
                } else if (toolbar != null) {
                    try {
                        Resources resources = toolbar.getResources();
                        int dimensionPixelSize = resources.getDimensionPixelSize(2131165368);
                        int dimensionPixelSize2 = resources.getDimensionPixelSize(2131165370);
                        int dimensionPixelSize3 = resources.getDimensionPixelSize(2131165371);
                        c = 1;
                        try {
                            int dimensionPixelSize4 = resources.getDimensionPixelSize(2131165374);
                            int dimensionPixelSize5 = resources.getDimensionPixelSize(2131165375);
                            toolbar.setMinimumHeight(dimensionPixelSize);
                            View viewFindViewById6 = toolbar.findViewById(2131366874);
                            ViewGroup.LayoutParams layoutParams = viewFindViewById6 != null ? viewFindViewById6.getLayoutParams() : null;
                            if (layoutParams != null) {
                                layoutParams.height = dimensionPixelSize;
                            }
                            View viewFindViewById7 = toolbar.findViewById(2131366104);
                            if (viewFindViewById7 != null) {
                                ViewGroup.LayoutParams layoutParams2 = viewFindViewById7.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                                if (marginLayoutParams != null) {
                                    marginLayoutParams.width = -2;
                                    marginLayoutParams.height = -2;
                                    marginLayoutParams.setMarginEnd(dimensionPixelSize4);
                                }
                            }
                            View viewFindViewById8 = toolbar.findViewById(2131366113);
                            if (viewFindViewById8 != null) {
                                d.a(dimensionPixelSize2, dimensionPixelSize5, viewFindViewById8);
                            }
                            View viewFindViewById9 = toolbar.findViewById(2131368460);
                            if (viewFindViewById9 != null) {
                                ViewGroup.LayoutParams layoutParams3 = viewFindViewById9.getLayoutParams();
                                if (layoutParams3 != null) {
                                    layoutParams3.width = dimensionPixelSize2;
                                    layoutParams3.height = dimensionPixelSize2;
                                }
                                viewFindViewById9.setBackgroundResource(2131232819);
                            }
                            View viewFindViewById10 = toolbar.findViewById(2131364396);
                            if (viewFindViewById10 != null) {
                                ViewGroup.LayoutParams layoutParams4 = viewFindViewById10.getLayoutParams();
                                FrameLayout.LayoutParams layoutParams5 = layoutParams4 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams4 : null;
                                if (layoutParams5 != null) {
                                    layoutParams5.width = dimensionPixelSize3;
                                    layoutParams5.height = dimensionPixelSize3;
                                    layoutParams5.gravity = 17;
                                    layoutParams5.setMarginStart(0);
                                    layoutParams5.setMarginEnd(0);
                                    layoutParams5.leftMargin = 0;
                                    layoutParams5.rightMargin = 0;
                                }
                            }
                            View viewFindViewById11 = toolbar.findViewById(2131366111);
                            if (viewFindViewById11 != null) {
                                ConstraintLayout.LayoutParams layoutParams6 = viewFindViewById11.getLayoutParams();
                                ConstraintLayout.LayoutParams layoutParams7 = layoutParams6 instanceof ConstraintLayout.LayoutParams ? layoutParams6 : null;
                                if (layoutParams7 != null) {
                                    layoutParams7.setMarginEnd(dimensionPixelSize5);
                                    layoutParams7.r = 2131366113;
                                }
                            }
                            h(toolbar);
                            toolbar.requestLayout();
                            Result.constructor-impl(l.a);
                        } catch (Throwable th) {
                            th = th;
                            Result.constructor-impl(g.a(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c = 1;
                    }
                }
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "355789899")) {
                Object[] objArr = new Object[2];
                objArr[0] = this;
                objArr[c] = xVar;
                iSurgeon.surgeon$dispatch("355789899", objArr);
            } else if (fragmentActivity != null) {
                if (toolbar != null) {
                    viewGroup = (ViewGroup) toolbar.findViewById(2131366104);
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    Lifecycle lifecycle = xVar.getLifecycle();
                    i.e(lifecycle, "lifecycleOwner.lifecycle");
                    toolbarState = (ToolbarState) aVar5.g().d();
                    if (toolbarState == null) {
                        toolbarState = ToolbarState.IMMERSIVE;
                    }
                    i.e(toolbarState, "toolbarViewModel.toolbar…?: ToolbarState.IMMERSIVE");
                    this.f.b(fragmentActivity, viewGroup, lifecycle, toolbarState);
                }
            }
            iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1612517731")) {
                if (toolbar != null) {
                    toolbar.setTitle(InitSecurityBridge.BLANK_STRING);
                }
                if (toolbar != null) {
                    viewGroup2 = (ViewGroup) toolbar.findViewById(2131366111);
                } else {
                    viewGroup2 = null;
                }
                try {
                    ke.i.g("Toolbar_Search", map);
                    Result.constructor-impl(l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(g.a(th3));
                }
                if (viewGroup2 != null) {
                    viewGroup2.removeAllViews();
                }
                if (DetailToolbarScrollResolver.a.d(aVar5.i()) == DetailToolbarScrollResolver.SearchBarImplementation.UNIFIED) {
                    iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "520608908")) {
                        Object[] objArr2 = new Object[3];
                        objArr2[0] = this;
                        objArr2[c] = map;
                        objArr2[2] = str;
                        linkedHashMap = (Map) iSurgeon4.surgeon$dispatch("520608908", objArr2);
                    } else {
                        linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            key = entry.getKey();
                            value = entry.getValue();
                            if (value != null) {
                                linkedHashMap.put(key, value);
                            }
                        }
                        if (str != null) {
                            linkedHashMap.put("itemId", str);
                            linkedHashMap.put("trigger_item_list", str);
                        }
                    }
                    map2 = linkedHashMap;
                    iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "274286146")) {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = this;
                        objArr3[c] = viewGroup2;
                        objArr3[2] = map2;
                        zBooleanValue = ((Boolean) iSurgeon5.surgeon$dispatch("274286146", objArr3)).booleanValue();
                    } else {
                        if (fragmentActivity != null && viewGroup2 != null) {
                            aVar2 = this.e;
                            if (aVar2 == null) {
                                try {
                                    iSearchBarModuleService = (ISearchBarModuleService) com.alibaba.droid.ripper.c.getServiceInstance(ISearchBarModuleService.class);
                                    if (iSearchBarModuleService == null) {
                                        aVarCreateSearchBar = null;
                                    } else {
                                        iSurgeon6 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon6, "-1562917126")) {
                                            Object[] objArr4 = new Object[2];
                                            objArr4[0] = this;
                                            objArr4[c] = map2;
                                            searchBarOptions = (SearchBarOptions) iSurgeon6.surgeon$dispatch("-1562917126", objArr4);
                                        } else {
                                            searchBarOptions = new SearchBarOptions(SearchBarOptions.StyleVariant.TRANSPARENT_BORDER, "Page_Detail", "a1z65.detail.searchbar.0", "detail_top", "detail", "detail", false, false, map2, 25792);
                                        }
                                        aVarCreateSearchBar = iSearchBarModuleService.createSearchBar(fragmentActivity, searchBarOptions, null);
                                    }
                                    obj = Result.constructor-impl(aVarCreateSearchBar);
                                } catch (Throwable th4) {
                                    obj = Result.constructor-impl(g.a(th4));
                                }
                                obj2 = obj;
                                Result.exceptionOrNull-impl(obj2);
                                if (Result.isFailure-impl(obj2)) {
                                    obj2 = null;
                                }
                                aVar3 = (mz.a) obj2;
                                if (aVar3 != null) {
                                    this.e = aVar3;
                                    aVar2 = aVar3;
                                } else {
                                    aVar2 = null;
                                }
                                if (aVar2 == null) {
                                }
                                if (zBooleanValue) {
                                    if (toolbar != null) {
                                        viewFindViewById = toolbar.findViewById(2131366108);
                                    } else {
                                        viewFindViewById = view3;
                                    }
                                    if (viewFindViewById != null) {
                                        viewFindViewById.setVisibility(8);
                                    }
                                }
                                iSurgeon7 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon7, "-1731211025")) {
                                    Object[] objArr5 = new Object[2];
                                    objArr5[0] = this;
                                    objArr5[c] = xVar;
                                    iSurgeon7.surgeon$dispatch("-1731211025", objArr5);
                                    i = 1;
                                } else {
                                    final int i3 = 0;
                                    aVar.g().f(xVar, new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.toolbar.b
                                        public final void onChanged(Object obj3) {
                                            switch (i3) {
                                                case 0:
                                                    ((c) this).j((ToolbarState) obj3);
                                                    break;
                                                case 1:
                                                    KRHomeFragmentV5.S2((KRHomeFragmentV5) this, (com.aliexpress.module.home.homev3.dx.g) obj3);
                                                    break;
                                                default:
                                                    OpenWalletValueFragment.o3((OpenWalletValueFragment) this, (com.alibaba.arch.i) obj3);
                                                    break;
                                            }
                                        }
                                    });
                                    i = 1;
                                    aVar.g().f(xVar, new p(this, 1));
                                    aVar.a().f(xVar, new q(this, 1));
                                    aVar.e().f(xVar, new q0(this, 1));
                                    aVar.f().f(xVar, new com.aliexpress.android.aeaicart.ui.island.a(this, 1));
                                    aVar.d().f(xVar, new r0(this, 1));
                                    aVar.b().f(xVar, new com.aliexpress.android.moduleaidetail.ui.s0(this, 1));
                                    aVar.h().f(xVar, new t0(this, 1));
                                }
                                iSurgeon8 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon8, "2061975070")) {
                                    Object[] objArr6 = new Object[i];
                                    objArr6[0] = this;
                                    iSurgeon8.surgeon$dispatch("2061975070", objArr6);
                                    return;
                                }
                                if (toolbar != null) {
                                    background = toolbar.getBackground();
                                } else {
                                    background = null;
                                }
                                if (background != null) {
                                    num = (Integer) aVar.a().d();
                                    if (num == null) {
                                        iIntValue = 0;
                                    } else {
                                        iIntValue = num.intValue();
                                    }
                                    background.setAlpha(iIntValue);
                                }
                                Object objD = aVar.e().d();
                                Boolean bool = Boolean.TRUE;
                                u(i.a(objD, bool));
                                v(i.a(aVar.f().d(), bool));
                                fValueOf = (Float) aVar.d().d();
                                if (fValueOf == null) {
                                    fValueOf = Float.valueOf(1.0f);
                                }
                                s(fValueOf.floatValue());
                                fValueOf2 = (Float) aVar.b().d();
                                if (fValueOf2 == null) {
                                    fValueOf2 = Float.valueOf(1.0f);
                                }
                                y(fValueOf2.floatValue());
                                if (!aVar.i() && (aVar4 = this.e) != null) {
                                    fValueOf3 = (Float) aVar.h().d();
                                    if (fValueOf3 == null) {
                                        fValueOf3 = Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                                    }
                                    aVar4.a(fValueOf3.floatValue());
                                }
                                toolbarState2 = (ToolbarState) aVar.g().d();
                                if (toolbarState2 == null) {
                                    toolbarState2 = ToolbarState.IMMERSIVE;
                                }
                                String str5 = str3;
                                i.e(toolbarState2, str5);
                                j(toolbarState2);
                                toolbarState3 = (ToolbarState) aVar.g().d();
                                if (toolbarState3 == null) {
                                    toolbarState3 = ToolbarState.IMMERSIVE;
                                }
                                i.e(toolbarState3, str5);
                                i(toolbarState3);
                            }
                            commonSearchBox2 = this.d;
                            if (commonSearchBox2 != null) {
                                commonSearchBox2.onDestroy(fragmentActivity);
                            }
                            view3 = null;
                            this.d = null;
                            parent = aVar2.getView().getParent();
                            if (parent instanceof ViewGroup) {
                                viewGroup4 = (ViewGroup) parent;
                            } else {
                                viewGroup4 = null;
                            }
                            if (viewGroup4 != null) {
                                viewGroup4.removeView(aVar2.getView());
                            }
                            viewGroup2.setVisibility(0);
                            viewGroup2.setContentDescription("searchBox");
                            viewGroup2.addView(aVar2.getView(), new LinearLayout.LayoutParams(-1, -1));
                            zBooleanValue = true;
                            if (zBooleanValue) {
                                if (toolbar != null) {
                                    viewFindViewById = toolbar.findViewById(2131366108);
                                } else {
                                    viewFindViewById = view3;
                                }
                                if (viewFindViewById != null) {
                                    viewFindViewById.setVisibility(8);
                                }
                            }
                            iSurgeon7 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon7, "-1731211025")) {
                                Object[] objArr7 = new Object[2];
                                objArr7[0] = this;
                                objArr7[c] = xVar;
                                iSurgeon7.surgeon$dispatch("-1731211025", objArr7);
                                i = 1;
                            } else {
                                final int i4 = 0;
                                aVar.g().f(xVar, new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.toolbar.b
                                    public final void onChanged(Object obj3) {
                                        switch (i4) {
                                            case 0:
                                                ((c) this).j((ToolbarState) obj3);
                                                break;
                                            case 1:
                                                KRHomeFragmentV5.S2((KRHomeFragmentV5) this, (com.aliexpress.module.home.homev3.dx.g) obj3);
                                                break;
                                            default:
                                                OpenWalletValueFragment.o3((OpenWalletValueFragment) this, (com.alibaba.arch.i) obj3);
                                                break;
                                        }
                                    }
                                });
                                i = 1;
                                aVar.g().f(xVar, new p(this, 1));
                                aVar.a().f(xVar, new q(this, 1));
                                aVar.e().f(xVar, new q0(this, 1));
                                aVar.f().f(xVar, new com.aliexpress.android.aeaicart.ui.island.a(this, 1));
                                aVar.d().f(xVar, new r0(this, 1));
                                aVar.b().f(xVar, new com.aliexpress.android.moduleaidetail.ui.s0(this, 1));
                                aVar.h().f(xVar, new t0(this, 1));
                            }
                            iSurgeon8 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon8, "2061975070")) {
                                Object[] objArr8 = new Object[i];
                                objArr8[0] = this;
                                iSurgeon8.surgeon$dispatch("2061975070", objArr8);
                                return;
                            }
                            if (toolbar != null) {
                                background = toolbar.getBackground();
                            } else {
                                background = null;
                            }
                            if (background != null) {
                                num = (Integer) aVar.a().d();
                                if (num == null) {
                                    iIntValue = 0;
                                } else {
                                    iIntValue = num.intValue();
                                }
                                background.setAlpha(iIntValue);
                            }
                            Object objD2 = aVar.e().d();
                            Boolean bool2 = Boolean.TRUE;
                            u(i.a(objD2, bool2));
                            v(i.a(aVar.f().d(), bool2));
                            fValueOf = (Float) aVar.d().d();
                            if (fValueOf == null) {
                                fValueOf = Float.valueOf(1.0f);
                            }
                            s(fValueOf.floatValue());
                            fValueOf2 = (Float) aVar.b().d();
                            if (fValueOf2 == null) {
                                fValueOf2 = Float.valueOf(1.0f);
                            }
                            y(fValueOf2.floatValue());
                            if (!aVar.i()) {
                                fValueOf3 = (Float) aVar.h().d();
                                if (fValueOf3 == null) {
                                    fValueOf3 = Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                                }
                                aVar4.a(fValueOf3.floatValue());
                            }
                            toolbarState2 = (ToolbarState) aVar.g().d();
                            if (toolbarState2 == null) {
                                toolbarState2 = ToolbarState.IMMERSIVE;
                            }
                            String str6 = str3;
                            i.e(toolbarState2, str6);
                            j(toolbarState2);
                            toolbarState3 = (ToolbarState) aVar.g().d();
                            if (toolbarState3 == null) {
                                toolbarState3 = ToolbarState.IMMERSIVE;
                            }
                            i.e(toolbarState3, str6);
                            i(toolbarState3);
                        }
                        zBooleanValue = false;
                    }
                    view3 = null;
                    if (zBooleanValue) {
                        if (toolbar != null) {
                            viewFindViewById = toolbar.findViewById(2131366108);
                        } else {
                            viewFindViewById = view3;
                        }
                        if (viewFindViewById != null) {
                            viewFindViewById.setVisibility(8);
                        }
                    }
                    iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "-1731211025")) {
                        Object[] objArr9 = new Object[2];
                        objArr9[0] = this;
                        objArr9[c] = xVar;
                        iSurgeon7.surgeon$dispatch("-1731211025", objArr9);
                        i = 1;
                    } else {
                        final int i5 = 0;
                        aVar.g().f(xVar, new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.toolbar.b
                            public final void onChanged(Object obj3) {
                                switch (i5) {
                                    case 0:
                                        ((c) this).j((ToolbarState) obj3);
                                        break;
                                    case 1:
                                        KRHomeFragmentV5.S2((KRHomeFragmentV5) this, (com.aliexpress.module.home.homev3.dx.g) obj3);
                                        break;
                                    default:
                                        OpenWalletValueFragment.o3((OpenWalletValueFragment) this, (com.alibaba.arch.i) obj3);
                                        break;
                                }
                            }
                        });
                        i = 1;
                        aVar.g().f(xVar, new p(this, 1));
                        aVar.a().f(xVar, new q(this, 1));
                        aVar.e().f(xVar, new q0(this, 1));
                        aVar.f().f(xVar, new com.aliexpress.android.aeaicart.ui.island.a(this, 1));
                        aVar.d().f(xVar, new r0(this, 1));
                        aVar.b().f(xVar, new com.aliexpress.android.moduleaidetail.ui.s0(this, 1));
                        aVar.h().f(xVar, new t0(this, 1));
                    }
                    iSurgeon8 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon8, "2061975070")) {
                        Object[] objArr10 = new Object[i];
                        objArr10[0] = this;
                        iSurgeon8.surgeon$dispatch("2061975070", objArr10);
                        return;
                    }
                    if (toolbar != null) {
                        background = toolbar.getBackground();
                    } else {
                        background = null;
                    }
                    if (background != null) {
                        num = (Integer) aVar.a().d();
                        if (num == null) {
                            iIntValue = 0;
                        } else {
                            iIntValue = num.intValue();
                        }
                        background.setAlpha(iIntValue);
                    }
                    Object objD3 = aVar.e().d();
                    Boolean bool3 = Boolean.TRUE;
                    u(i.a(objD3, bool3));
                    v(i.a(aVar.f().d(), bool3));
                    fValueOf = (Float) aVar.d().d();
                    if (fValueOf == null) {
                        fValueOf = Float.valueOf(1.0f);
                    }
                    s(fValueOf.floatValue());
                    fValueOf2 = (Float) aVar.b().d();
                    if (fValueOf2 == null) {
                        fValueOf2 = Float.valueOf(1.0f);
                    }
                    y(fValueOf2.floatValue());
                    if (!aVar.i()) {
                        fValueOf3 = (Float) aVar.h().d();
                        if (fValueOf3 == null) {
                            fValueOf3 = Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                        }
                        aVar4.a(fValueOf3.floatValue());
                    }
                    toolbarState2 = (ToolbarState) aVar.g().d();
                    if (toolbarState2 == null) {
                        toolbarState2 = ToolbarState.IMMERSIVE;
                    }
                    String str7 = str3;
                    i.e(toolbarState2, str7);
                    j(toolbarState2);
                    toolbarState3 = (ToolbarState) aVar.g().d();
                    if (toolbarState3 == null) {
                        toolbarState3 = ToolbarState.IMMERSIVE;
                    }
                    i.e(toolbarState3, str7);
                    i(toolbarState3);
                }
                aVar = aVar5;
                str3 = "toolbarViewModel.toolbar…?: ToolbarState.IMMERSIVE";
                commonSearchBoxA = new CommonSearchBox.a().c(fragmentActivity).e(str).f().h(viewGroup2).i("style_detail_v1").d().g().b("shadingSpm", "a1z65.detail.shading.0").b("searchbarSpm", "a1z65.detail.searchbar.0").b("searchIconSpm", "a1z65.detail.searchbtn.0").a();
                if (commonSearchBoxA != null) {
                    view = commonSearchBoxA.getView();
                } else {
                    view = null;
                }
                if (commonSearchBoxA instanceof CommonSearchBox) {
                    commonSearchBox = commonSearchBoxA;
                } else {
                    commonSearchBox = null;
                }
                this.d = commonSearchBox;
                if (view != null) {
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                    if (viewGroup2 != null) {
                        viewGroup2.setContentDescription("searchBox");
                    }
                    if (viewGroup2 != null) {
                        viewGroup2.addView(view, new LinearLayout.LayoutParams(-1, -1));
                    }
                }
                if (i.a(this.j, "mini_ppc") || i.a(this.j, "mid_ppc")) {
                    iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "113436955")) {
                        Object[] objArr11 = new Object[2];
                        objArr11[0] = this;
                        objArr11[c] = str;
                        iSurgeon3.surgeon$dispatch("113436955", objArr11);
                    } else {
                        if (toolbar != null) {
                            viewGroup3 = (ViewGroup) toolbar.findViewById(2131366110);
                        } else {
                            viewGroup3 = null;
                        }
                        if (viewGroup3 != null) {
                            viewGroup3.removeAllViews();
                            iSearchBoxA = new CommonSearchBox.a().c(fragmentActivity).e(str).f().h(viewGroup3).i("style_half").d().g().b("shadingSpm", "a1z65.detail.shading.0").b("searchbarSpm", "a1z65.detail.searchbar.0").b("searchIconSpm", "a1z65.detail.searchbtn.0").a();
                            boolean z2 = iSearchBoxA instanceof CommonSearchBox;
                            if (iSearchBoxA != null && (view2 = iSearchBoxA.getView()) != null) {
                                viewGroup3.setVisibility(0);
                                viewGroup3.addView(view2, new FrameLayout.LayoutParams(com.aliexpress.service.utils.a.a(fragmentActivity, 150.0f), com.aliexpress.service.utils.a.a(fragmentActivity, 36.0f), 17));
                            }
                        }
                    }
                }
                iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-1731211025")) {
                    Object[] objArr12 = new Object[2];
                    objArr12[0] = this;
                    objArr12[c] = xVar;
                    iSurgeon7.surgeon$dispatch("-1731211025", objArr12);
                    i = 1;
                } else {
                    final int i6 = 0;
                    aVar.g().f(xVar, new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.toolbar.b
                        public final void onChanged(Object obj3) {
                            switch (i6) {
                                case 0:
                                    ((c) this).j((ToolbarState) obj3);
                                    break;
                                case 1:
                                    KRHomeFragmentV5.S2((KRHomeFragmentV5) this, (com.aliexpress.module.home.homev3.dx.g) obj3);
                                    break;
                                default:
                                    OpenWalletValueFragment.o3((OpenWalletValueFragment) this, (com.alibaba.arch.i) obj3);
                                    break;
                            }
                        }
                    });
                    i = 1;
                    aVar.g().f(xVar, new p(this, 1));
                    aVar.a().f(xVar, new q(this, 1));
                    aVar.e().f(xVar, new q0(this, 1));
                    aVar.f().f(xVar, new com.aliexpress.android.aeaicart.ui.island.a(this, 1));
                    aVar.d().f(xVar, new r0(this, 1));
                    aVar.b().f(xVar, new com.aliexpress.android.moduleaidetail.ui.s0(this, 1));
                    aVar.h().f(xVar, new t0(this, 1));
                }
                iSurgeon8 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon8, "2061975070")) {
                    Object[] objArr13 = new Object[i];
                    objArr13[0] = this;
                    iSurgeon8.surgeon$dispatch("2061975070", objArr13);
                    return;
                }
                if (toolbar != null) {
                    background = toolbar.getBackground();
                } else {
                    background = null;
                }
                if (background != null) {
                    num = (Integer) aVar.a().d();
                    if (num == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = num.intValue();
                    }
                    background.setAlpha(iIntValue);
                }
                Object objD4 = aVar.e().d();
                Boolean bool4 = Boolean.TRUE;
                u(i.a(objD4, bool4));
                v(i.a(aVar.f().d(), bool4));
                fValueOf = (Float) aVar.d().d();
                if (fValueOf == null) {
                    fValueOf = Float.valueOf(1.0f);
                }
                s(fValueOf.floatValue());
                fValueOf2 = (Float) aVar.b().d();
                if (fValueOf2 == null) {
                    fValueOf2 = Float.valueOf(1.0f);
                }
                y(fValueOf2.floatValue());
                if (!aVar.i()) {
                    fValueOf3 = (Float) aVar.h().d();
                    if (fValueOf3 == null) {
                        fValueOf3 = Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                    }
                    aVar4.a(fValueOf3.floatValue());
                }
                toolbarState2 = (ToolbarState) aVar.g().d();
                if (toolbarState2 == null) {
                    toolbarState2 = ToolbarState.IMMERSIVE;
                }
                String str8 = str3;
                i.e(toolbarState2, str8);
                j(toolbarState2);
                toolbarState3 = (ToolbarState) aVar.g().d();
                if (toolbarState3 == null) {
                    toolbarState3 = ToolbarState.IMMERSIVE;
                }
                i.e(toolbarState3, str8);
                i(toolbarState3);
            }
            Object[] objArr14 = new Object[3];
            objArr14[0] = this;
            objArr14[c] = str;
            objArr14[2] = map;
            iSurgeon2.surgeon$dispatch("1612517731", objArr14);
            aVar = aVar5;
            str3 = "toolbarViewModel.toolbar…?: ToolbarState.IMMERSIVE";
            iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "-1731211025")) {
                Object[] objArr15 = new Object[2];
                objArr15[0] = this;
                objArr15[c] = xVar;
                iSurgeon7.surgeon$dispatch("-1731211025", objArr15);
                i = 1;
            } else {
                final int i7 = 0;
                aVar.g().f(xVar, new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.toolbar.b
                    public final void onChanged(Object obj3) {
                        switch (i7) {
                            case 0:
                                ((c) this).j((ToolbarState) obj3);
                                break;
                            case 1:
                                KRHomeFragmentV5.S2((KRHomeFragmentV5) this, (com.aliexpress.module.home.homev3.dx.g) obj3);
                                break;
                            default:
                                OpenWalletValueFragment.o3((OpenWalletValueFragment) this, (com.alibaba.arch.i) obj3);
                                break;
                        }
                    }
                });
                i = 1;
                aVar.g().f(xVar, new p(this, 1));
                aVar.a().f(xVar, new q(this, 1));
                aVar.e().f(xVar, new q0(this, 1));
                aVar.f().f(xVar, new com.aliexpress.android.aeaicart.ui.island.a(this, 1));
                aVar.d().f(xVar, new r0(this, 1));
                aVar.b().f(xVar, new com.aliexpress.android.moduleaidetail.ui.s0(this, 1));
                aVar.h().f(xVar, new t0(this, 1));
            }
            iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "2061975070")) {
                Object[] objArr16 = new Object[i];
                objArr16[0] = this;
                iSurgeon8.surgeon$dispatch("2061975070", objArr16);
                return;
            }
            if (toolbar != null) {
                background = toolbar.getBackground();
            } else {
                background = null;
            }
            if (background != null) {
                num = (Integer) aVar.a().d();
                if (num == null) {
                    iIntValue = 0;
                } else {
                    iIntValue = num.intValue();
                }
                background.setAlpha(iIntValue);
            }
            Object objD5 = aVar.e().d();
            Boolean bool5 = Boolean.TRUE;
            u(i.a(objD5, bool5));
            v(i.a(aVar.f().d(), bool5));
            fValueOf = (Float) aVar.d().d();
            if (fValueOf == null) {
                fValueOf = Float.valueOf(1.0f);
            }
            s(fValueOf.floatValue());
            fValueOf2 = (Float) aVar.b().d();
            if (fValueOf2 == null) {
                fValueOf2 = Float.valueOf(1.0f);
            }
            y(fValueOf2.floatValue());
            if (!aVar.i()) {
                fValueOf3 = (Float) aVar.h().d();
                if (fValueOf3 == null) {
                    fValueOf3 = Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                }
                aVar4.a(fValueOf3.floatValue());
            }
            toolbarState2 = (ToolbarState) aVar.g().d();
            if (toolbarState2 == null) {
                toolbarState2 = ToolbarState.IMMERSIVE;
            }
            String str9 = str3;
            i.e(toolbarState2, str9);
            j(toolbarState2);
            toolbarState3 = (ToolbarState) aVar.g().d();
            if (toolbarState3 == null) {
                toolbarState3 = ToolbarState.IMMERSIVE;
            }
            i.e(toolbarState3, str9);
            i(toolbarState3);
        }
        iSurgeon10.surgeon$dispatch("-1707897484", new Object[]{this});
        c = 1;
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "355789899")) {
            Object[] objArr17 = new Object[2];
            objArr17[0] = this;
            objArr17[c] = xVar;
            iSurgeon.surgeon$dispatch("355789899", objArr17);
        } else if (fragmentActivity != null) {
            if (toolbar != null) {
                viewGroup = (ViewGroup) toolbar.findViewById(2131366104);
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                Lifecycle lifecycle2 = xVar.getLifecycle();
                i.e(lifecycle2, "lifecycleOwner.lifecycle");
                toolbarState = (ToolbarState) aVar5.g().d();
                if (toolbarState == null) {
                    toolbarState = ToolbarState.IMMERSIVE;
                }
                i.e(toolbarState, "toolbarViewModel.toolbar…?: ToolbarState.IMMERSIVE");
                this.f.b(fragmentActivity, viewGroup, lifecycle2, toolbarState);
            }
        }
        iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1612517731")) {
            if (toolbar != null) {
                toolbar.setTitle(InitSecurityBridge.BLANK_STRING);
            }
            if (toolbar != null) {
                viewGroup2 = (ViewGroup) toolbar.findViewById(2131366111);
            } else {
                viewGroup2 = null;
            }
            ke.i.g("Toolbar_Search", map);
            Result.constructor-impl(l.a);
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            if (DetailToolbarScrollResolver.a.d(aVar5.i()) == DetailToolbarScrollResolver.SearchBarImplementation.UNIFIED) {
                iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "520608908")) {
                    Object[] objArr18 = new Object[3];
                    objArr18[0] = this;
                    objArr18[c] = map;
                    objArr18[2] = str;
                    linkedHashMap = (Map) iSurgeon4.surgeon$dispatch("520608908", objArr18);
                } else {
                    linkedHashMap = new LinkedHashMap();
                    while (r4.hasNext()) {
                        key = entry.getKey();
                        value = entry.getValue();
                        if (value != null) {
                            linkedHashMap.put(key, value);
                        }
                    }
                    if (str != null) {
                        linkedHashMap.put("itemId", str);
                        linkedHashMap.put("trigger_item_list", str);
                    }
                }
                map2 = linkedHashMap;
                iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "274286146")) {
                    Object[] objArr19 = new Object[3];
                    objArr19[0] = this;
                    objArr19[c] = viewGroup2;
                    objArr19[2] = map2;
                    zBooleanValue = ((Boolean) iSurgeon5.surgeon$dispatch("274286146", objArr19)).booleanValue();
                } else {
                    if (fragmentActivity != null) {
                        aVar2 = this.e;
                        if (aVar2 == null) {
                            iSearchBarModuleService = (ISearchBarModuleService) com.alibaba.droid.ripper.c.getServiceInstance(ISearchBarModuleService.class);
                            if (iSearchBarModuleService == null) {
                                aVarCreateSearchBar = null;
                            } else {
                                iSurgeon6 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon6, "-1562917126")) {
                                    Object[] objArr20 = new Object[2];
                                    objArr20[0] = this;
                                    objArr20[c] = map2;
                                    searchBarOptions = (SearchBarOptions) iSurgeon6.surgeon$dispatch("-1562917126", objArr20);
                                } else {
                                    searchBarOptions = new SearchBarOptions(SearchBarOptions.StyleVariant.TRANSPARENT_BORDER, "Page_Detail", "a1z65.detail.searchbar.0", "detail_top", "detail", "detail", false, false, map2, 25792);
                                }
                                aVarCreateSearchBar = iSearchBarModuleService.createSearchBar(fragmentActivity, searchBarOptions, null);
                            }
                            obj = Result.constructor-impl(aVarCreateSearchBar);
                            obj2 = obj;
                            Result.exceptionOrNull-impl(obj2);
                            if (Result.isFailure-impl(obj2)) {
                                obj2 = null;
                            }
                            aVar3 = (mz.a) obj2;
                            if (aVar3 != null) {
                                this.e = aVar3;
                                aVar2 = aVar3;
                            } else {
                                aVar2 = null;
                            }
                            if (aVar2 == null) {
                            }
                            if (zBooleanValue) {
                                if (toolbar != null) {
                                    viewFindViewById = toolbar.findViewById(2131366108);
                                } else {
                                    viewFindViewById = view3;
                                }
                                if (viewFindViewById != null) {
                                    viewFindViewById.setVisibility(8);
                                }
                            }
                            iSurgeon7 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon7, "-1731211025")) {
                                Object[] objArr110 = new Object[2];
                                objArr110[0] = this;
                                objArr110[c] = xVar;
                                iSurgeon7.surgeon$dispatch("-1731211025", objArr110);
                                i = 1;
                            } else {
                                final int i8 = 0;
                                aVar.g().f(xVar, new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.toolbar.b
                                    public final void onChanged(Object obj3) {
                                        switch (i8) {
                                            case 0:
                                                ((c) this).j((ToolbarState) obj3);
                                                break;
                                            case 1:
                                                KRHomeFragmentV5.S2((KRHomeFragmentV5) this, (com.aliexpress.module.home.homev3.dx.g) obj3);
                                                break;
                                            default:
                                                OpenWalletValueFragment.o3((OpenWalletValueFragment) this, (com.alibaba.arch.i) obj3);
                                                break;
                                        }
                                    }
                                });
                                i = 1;
                                aVar.g().f(xVar, new p(this, 1));
                                aVar.a().f(xVar, new q(this, 1));
                                aVar.e().f(xVar, new q0(this, 1));
                                aVar.f().f(xVar, new com.aliexpress.android.aeaicart.ui.island.a(this, 1));
                                aVar.d().f(xVar, new r0(this, 1));
                                aVar.b().f(xVar, new com.aliexpress.android.moduleaidetail.ui.s0(this, 1));
                                aVar.h().f(xVar, new t0(this, 1));
                            }
                            iSurgeon8 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon8, "2061975070")) {
                                Object[] objArr111 = new Object[i];
                                objArr111[0] = this;
                                iSurgeon8.surgeon$dispatch("2061975070", objArr111);
                                return;
                            }
                            if (toolbar != null) {
                                background = toolbar.getBackground();
                            } else {
                                background = null;
                            }
                            if (background != null) {
                                num = (Integer) aVar.a().d();
                                if (num == null) {
                                    iIntValue = 0;
                                } else {
                                    iIntValue = num.intValue();
                                }
                                background.setAlpha(iIntValue);
                            }
                            Object objD6 = aVar.e().d();
                            Boolean bool6 = Boolean.TRUE;
                            u(i.a(objD6, bool6));
                            v(i.a(aVar.f().d(), bool6));
                            fValueOf = (Float) aVar.d().d();
                            if (fValueOf == null) {
                                fValueOf = Float.valueOf(1.0f);
                            }
                            s(fValueOf.floatValue());
                            fValueOf2 = (Float) aVar.b().d();
                            if (fValueOf2 == null) {
                                fValueOf2 = Float.valueOf(1.0f);
                            }
                            y(fValueOf2.floatValue());
                            if (!aVar.i()) {
                                fValueOf3 = (Float) aVar.h().d();
                                if (fValueOf3 == null) {
                                    fValueOf3 = Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                                }
                                aVar4.a(fValueOf3.floatValue());
                            }
                            toolbarState2 = (ToolbarState) aVar.g().d();
                            if (toolbarState2 == null) {
                                toolbarState2 = ToolbarState.IMMERSIVE;
                            }
                            String str10 = str3;
                            i.e(toolbarState2, str10);
                            j(toolbarState2);
                            toolbarState3 = (ToolbarState) aVar.g().d();
                            if (toolbarState3 == null) {
                                toolbarState3 = ToolbarState.IMMERSIVE;
                            }
                            i.e(toolbarState3, str10);
                            i(toolbarState3);
                        }
                        commonSearchBox2 = this.d;
                        if (commonSearchBox2 != null) {
                            commonSearchBox2.onDestroy(fragmentActivity);
                        }
                        view3 = null;
                        this.d = null;
                        parent = aVar2.getView().getParent();
                        if (parent instanceof ViewGroup) {
                            viewGroup4 = (ViewGroup) parent;
                        } else {
                            viewGroup4 = null;
                        }
                        if (viewGroup4 != null) {
                            viewGroup4.removeView(aVar2.getView());
                        }
                        viewGroup2.setVisibility(0);
                        viewGroup2.setContentDescription("searchBox");
                        viewGroup2.addView(aVar2.getView(), new LinearLayout.LayoutParams(-1, -1));
                        zBooleanValue = true;
                        if (zBooleanValue) {
                            if (toolbar != null) {
                                viewFindViewById = toolbar.findViewById(2131366108);
                            } else {
                                viewFindViewById = view3;
                            }
                            if (viewFindViewById != null) {
                                viewFindViewById.setVisibility(8);
                            }
                        }
                        iSurgeon7 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon7, "-1731211025")) {
                            Object[] objArr112 = new Object[2];
                            objArr112[0] = this;
                            objArr112[c] = xVar;
                            iSurgeon7.surgeon$dispatch("-1731211025", objArr112);
                            i = 1;
                        } else {
                            final int i9 = 0;
                            aVar.g().f(xVar, new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.toolbar.b
                                public final void onChanged(Object obj3) {
                                    switch (i9) {
                                        case 0:
                                            ((c) this).j((ToolbarState) obj3);
                                            break;
                                        case 1:
                                            KRHomeFragmentV5.S2((KRHomeFragmentV5) this, (com.aliexpress.module.home.homev3.dx.g) obj3);
                                            break;
                                        default:
                                            OpenWalletValueFragment.o3((OpenWalletValueFragment) this, (com.alibaba.arch.i) obj3);
                                            break;
                                    }
                                }
                            });
                            i = 1;
                            aVar.g().f(xVar, new p(this, 1));
                            aVar.a().f(xVar, new q(this, 1));
                            aVar.e().f(xVar, new q0(this, 1));
                            aVar.f().f(xVar, new com.aliexpress.android.aeaicart.ui.island.a(this, 1));
                            aVar.d().f(xVar, new r0(this, 1));
                            aVar.b().f(xVar, new com.aliexpress.android.moduleaidetail.ui.s0(this, 1));
                            aVar.h().f(xVar, new t0(this, 1));
                        }
                        iSurgeon8 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon8, "2061975070")) {
                            Object[] objArr113 = new Object[i];
                            objArr113[0] = this;
                            iSurgeon8.surgeon$dispatch("2061975070", objArr113);
                            return;
                        }
                        if (toolbar != null) {
                            background = toolbar.getBackground();
                        } else {
                            background = null;
                        }
                        if (background != null) {
                            num = (Integer) aVar.a().d();
                            if (num == null) {
                                iIntValue = 0;
                            } else {
                                iIntValue = num.intValue();
                            }
                            background.setAlpha(iIntValue);
                        }
                        Object objD7 = aVar.e().d();
                        Boolean bool7 = Boolean.TRUE;
                        u(i.a(objD7, bool7));
                        v(i.a(aVar.f().d(), bool7));
                        fValueOf = (Float) aVar.d().d();
                        if (fValueOf == null) {
                            fValueOf = Float.valueOf(1.0f);
                        }
                        s(fValueOf.floatValue());
                        fValueOf2 = (Float) aVar.b().d();
                        if (fValueOf2 == null) {
                            fValueOf2 = Float.valueOf(1.0f);
                        }
                        y(fValueOf2.floatValue());
                        if (!aVar.i()) {
                            fValueOf3 = (Float) aVar.h().d();
                            if (fValueOf3 == null) {
                                fValueOf3 = Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                            }
                            aVar4.a(fValueOf3.floatValue());
                        }
                        toolbarState2 = (ToolbarState) aVar.g().d();
                        if (toolbarState2 == null) {
                            toolbarState2 = ToolbarState.IMMERSIVE;
                        }
                        String str11 = str3;
                        i.e(toolbarState2, str11);
                        j(toolbarState2);
                        toolbarState3 = (ToolbarState) aVar.g().d();
                        if (toolbarState3 == null) {
                            toolbarState3 = ToolbarState.IMMERSIVE;
                        }
                        i.e(toolbarState3, str11);
                        i(toolbarState3);
                    }
                    zBooleanValue = false;
                }
                view3 = null;
                if (zBooleanValue) {
                    if (toolbar != null) {
                        viewFindViewById = toolbar.findViewById(2131366108);
                    } else {
                        viewFindViewById = view3;
                    }
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(8);
                    }
                }
                iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-1731211025")) {
                    Object[] objArr114 = new Object[2];
                    objArr114[0] = this;
                    objArr114[c] = xVar;
                    iSurgeon7.surgeon$dispatch("-1731211025", objArr114);
                    i = 1;
                } else {
                    final int i11 = 0;
                    aVar.g().f(xVar, new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.toolbar.b
                        public final void onChanged(Object obj3) {
                            switch (i11) {
                                case 0:
                                    ((c) this).j((ToolbarState) obj3);
                                    break;
                                case 1:
                                    KRHomeFragmentV5.S2((KRHomeFragmentV5) this, (com.aliexpress.module.home.homev3.dx.g) obj3);
                                    break;
                                default:
                                    OpenWalletValueFragment.o3((OpenWalletValueFragment) this, (com.alibaba.arch.i) obj3);
                                    break;
                            }
                        }
                    });
                    i = 1;
                    aVar.g().f(xVar, new p(this, 1));
                    aVar.a().f(xVar, new q(this, 1));
                    aVar.e().f(xVar, new q0(this, 1));
                    aVar.f().f(xVar, new com.aliexpress.android.aeaicart.ui.island.a(this, 1));
                    aVar.d().f(xVar, new r0(this, 1));
                    aVar.b().f(xVar, new com.aliexpress.android.moduleaidetail.ui.s0(this, 1));
                    aVar.h().f(xVar, new t0(this, 1));
                }
                iSurgeon8 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon8, "2061975070")) {
                    Object[] objArr115 = new Object[i];
                    objArr115[0] = this;
                    iSurgeon8.surgeon$dispatch("2061975070", objArr115);
                    return;
                }
                if (toolbar != null) {
                    background = toolbar.getBackground();
                } else {
                    background = null;
                }
                if (background != null) {
                    num = (Integer) aVar.a().d();
                    if (num == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = num.intValue();
                    }
                    background.setAlpha(iIntValue);
                }
                Object objD8 = aVar.e().d();
                Boolean bool8 = Boolean.TRUE;
                u(i.a(objD8, bool8));
                v(i.a(aVar.f().d(), bool8));
                fValueOf = (Float) aVar.d().d();
                if (fValueOf == null) {
                    fValueOf = Float.valueOf(1.0f);
                }
                s(fValueOf.floatValue());
                fValueOf2 = (Float) aVar.b().d();
                if (fValueOf2 == null) {
                    fValueOf2 = Float.valueOf(1.0f);
                }
                y(fValueOf2.floatValue());
                if (!aVar.i()) {
                    fValueOf3 = (Float) aVar.h().d();
                    if (fValueOf3 == null) {
                        fValueOf3 = Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                    }
                    aVar4.a(fValueOf3.floatValue());
                }
                toolbarState2 = (ToolbarState) aVar.g().d();
                if (toolbarState2 == null) {
                    toolbarState2 = ToolbarState.IMMERSIVE;
                }
                String str12 = str3;
                i.e(toolbarState2, str12);
                j(toolbarState2);
                toolbarState3 = (ToolbarState) aVar.g().d();
                if (toolbarState3 == null) {
                    toolbarState3 = ToolbarState.IMMERSIVE;
                }
                i.e(toolbarState3, str12);
                i(toolbarState3);
            }
            aVar = aVar5;
            str3 = "toolbarViewModel.toolbar…?: ToolbarState.IMMERSIVE";
            commonSearchBoxA = new CommonSearchBox.a().c(fragmentActivity).e(str).f().h(viewGroup2).i("style_detail_v1").d().g().b("shadingSpm", "a1z65.detail.shading.0").b("searchbarSpm", "a1z65.detail.searchbar.0").b("searchIconSpm", "a1z65.detail.searchbtn.0").a();
            if (commonSearchBoxA != null) {
                view = commonSearchBoxA.getView();
            } else {
                view = null;
            }
            if (commonSearchBoxA instanceof CommonSearchBox) {
                commonSearchBox = commonSearchBoxA;
            } else {
                commonSearchBox = null;
            }
            this.d = commonSearchBox;
            if (view != null) {
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                if (viewGroup2 != null) {
                    viewGroup2.setContentDescription("searchBox");
                }
                if (viewGroup2 != null) {
                    viewGroup2.addView(view, new LinearLayout.LayoutParams(-1, -1));
                }
            }
            if (i.a(this.j, "mini_ppc")) {
                iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "113436955")) {
                    Object[] objArr116 = new Object[2];
                    objArr116[0] = this;
                    objArr116[c] = str;
                    iSurgeon3.surgeon$dispatch("113436955", objArr116);
                } else {
                    if (toolbar != null) {
                        viewGroup3 = (ViewGroup) toolbar.findViewById(2131366110);
                    } else {
                        viewGroup3 = null;
                    }
                    if (viewGroup3 != null) {
                        viewGroup3.removeAllViews();
                        iSearchBoxA = new CommonSearchBox.a().c(fragmentActivity).e(str).f().h(viewGroup3).i("style_half").d().g().b("shadingSpm", "a1z65.detail.shading.0").b("searchbarSpm", "a1z65.detail.searchbar.0").b("searchIconSpm", "a1z65.detail.searchbtn.0").a();
                        boolean z3 = iSearchBoxA instanceof CommonSearchBox;
                        if (iSearchBoxA != null) {
                            viewGroup3.setVisibility(0);
                            viewGroup3.addView(view2, new FrameLayout.LayoutParams(com.aliexpress.service.utils.a.a(fragmentActivity, 150.0f), com.aliexpress.service.utils.a.a(fragmentActivity, 36.0f), 17));
                        }
                    }
                }
            } else {
                iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "113436955")) {
                    Object[] objArr117 = new Object[2];
                    objArr117[0] = this;
                    objArr117[c] = str;
                    iSurgeon3.surgeon$dispatch("113436955", objArr117);
                } else {
                    if (toolbar != null) {
                        viewGroup3 = (ViewGroup) toolbar.findViewById(2131366110);
                    } else {
                        viewGroup3 = null;
                    }
                    if (viewGroup3 != null) {
                        viewGroup3.removeAllViews();
                        iSearchBoxA = new CommonSearchBox.a().c(fragmentActivity).e(str).f().h(viewGroup3).i("style_half").d().g().b("shadingSpm", "a1z65.detail.shading.0").b("searchbarSpm", "a1z65.detail.searchbar.0").b("searchIconSpm", "a1z65.detail.searchbtn.0").a();
                        boolean z4 = iSearchBoxA instanceof CommonSearchBox;
                        if (iSearchBoxA != null) {
                            viewGroup3.setVisibility(0);
                            viewGroup3.addView(view2, new FrameLayout.LayoutParams(com.aliexpress.service.utils.a.a(fragmentActivity, 150.0f), com.aliexpress.service.utils.a.a(fragmentActivity, 36.0f), 17));
                        }
                    }
                }
            }
            iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "-1731211025")) {
                Object[] objArr118 = new Object[2];
                objArr118[0] = this;
                objArr118[c] = xVar;
                iSurgeon7.surgeon$dispatch("-1731211025", objArr118);
                i = 1;
            } else {
                final int i12 = 0;
                aVar.g().f(xVar, new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.toolbar.b
                    public final void onChanged(Object obj3) {
                        switch (i12) {
                            case 0:
                                ((c) this).j((ToolbarState) obj3);
                                break;
                            case 1:
                                KRHomeFragmentV5.S2((KRHomeFragmentV5) this, (com.aliexpress.module.home.homev3.dx.g) obj3);
                                break;
                            default:
                                OpenWalletValueFragment.o3((OpenWalletValueFragment) this, (com.alibaba.arch.i) obj3);
                                break;
                        }
                    }
                });
                i = 1;
                aVar.g().f(xVar, new p(this, 1));
                aVar.a().f(xVar, new q(this, 1));
                aVar.e().f(xVar, new q0(this, 1));
                aVar.f().f(xVar, new com.aliexpress.android.aeaicart.ui.island.a(this, 1));
                aVar.d().f(xVar, new r0(this, 1));
                aVar.b().f(xVar, new com.aliexpress.android.moduleaidetail.ui.s0(this, 1));
                aVar.h().f(xVar, new t0(this, 1));
            }
            iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "2061975070")) {
                Object[] objArr119 = new Object[i];
                objArr119[0] = this;
                iSurgeon8.surgeon$dispatch("2061975070", objArr119);
                return;
            }
            if (toolbar != null) {
                background = toolbar.getBackground();
            } else {
                background = null;
            }
            if (background != null) {
                num = (Integer) aVar.a().d();
                if (num == null) {
                    iIntValue = 0;
                } else {
                    iIntValue = num.intValue();
                }
                background.setAlpha(iIntValue);
            }
            Object objD9 = aVar.e().d();
            Boolean bool9 = Boolean.TRUE;
            u(i.a(objD9, bool9));
            v(i.a(aVar.f().d(), bool9));
            fValueOf = (Float) aVar.d().d();
            if (fValueOf == null) {
                fValueOf = Float.valueOf(1.0f);
            }
            s(fValueOf.floatValue());
            fValueOf2 = (Float) aVar.b().d();
            if (fValueOf2 == null) {
                fValueOf2 = Float.valueOf(1.0f);
            }
            y(fValueOf2.floatValue());
            if (!aVar.i()) {
                fValueOf3 = (Float) aVar.h().d();
                if (fValueOf3 == null) {
                    fValueOf3 = Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                }
                aVar4.a(fValueOf3.floatValue());
            }
            toolbarState2 = (ToolbarState) aVar.g().d();
            if (toolbarState2 == null) {
                toolbarState2 = ToolbarState.IMMERSIVE;
            }
            String str13 = str3;
            i.e(toolbarState2, str13);
            j(toolbarState2);
            toolbarState3 = (ToolbarState) aVar.g().d();
            if (toolbarState3 == null) {
                toolbarState3 = ToolbarState.IMMERSIVE;
            }
            i.e(toolbarState3, str13);
            i(toolbarState3);
        }
        Object[] objArr120 = new Object[3];
        objArr120[0] = this;
        objArr120[c] = str;
        objArr120[2] = map;
        iSurgeon2.surgeon$dispatch("1612517731", objArr120);
        aVar = aVar5;
        str3 = "toolbarViewModel.toolbar…?: ToolbarState.IMMERSIVE";
        iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-1731211025")) {
            Object[] objArr1110 = new Object[2];
            objArr1110[0] = this;
            objArr1110[c] = xVar;
            iSurgeon7.surgeon$dispatch("-1731211025", objArr1110);
            i = 1;
        } else {
            final int i13 = 0;
            aVar.g().f(xVar, new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.toolbar.b
                public final void onChanged(Object obj3) {
                    switch (i13) {
                        case 0:
                            ((c) this).j((ToolbarState) obj3);
                            break;
                        case 1:
                            KRHomeFragmentV5.S2((KRHomeFragmentV5) this, (com.aliexpress.module.home.homev3.dx.g) obj3);
                            break;
                        default:
                            OpenWalletValueFragment.o3((OpenWalletValueFragment) this, (com.alibaba.arch.i) obj3);
                            break;
                    }
                }
            });
            i = 1;
            aVar.g().f(xVar, new p(this, 1));
            aVar.a().f(xVar, new q(this, 1));
            aVar.e().f(xVar, new q0(this, 1));
            aVar.f().f(xVar, new com.aliexpress.android.aeaicart.ui.island.a(this, 1));
            aVar.d().f(xVar, new r0(this, 1));
            aVar.b().f(xVar, new com.aliexpress.android.moduleaidetail.ui.s0(this, 1));
            aVar.h().f(xVar, new t0(this, 1));
        }
        iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "2061975070")) {
            Object[] objArr1111 = new Object[i];
            objArr1111[0] = this;
            iSurgeon8.surgeon$dispatch("2061975070", objArr1111);
            return;
        }
        if (toolbar != null) {
            background = toolbar.getBackground();
        } else {
            background = null;
        }
        if (background != null) {
            num = (Integer) aVar.a().d();
            if (num == null) {
                iIntValue = 0;
            } else {
                iIntValue = num.intValue();
            }
            background.setAlpha(iIntValue);
        }
        Object objD10 = aVar.e().d();
        Boolean bool10 = Boolean.TRUE;
        u(i.a(objD10, bool10));
        v(i.a(aVar.f().d(), bool10));
        fValueOf = (Float) aVar.d().d();
        if (fValueOf == null) {
            fValueOf = Float.valueOf(1.0f);
        }
        s(fValueOf.floatValue());
        fValueOf2 = (Float) aVar.b().d();
        if (fValueOf2 == null) {
            fValueOf2 = Float.valueOf(1.0f);
        }
        y(fValueOf2.floatValue());
        if (!aVar.i()) {
            fValueOf3 = (Float) aVar.h().d();
            if (fValueOf3 == null) {
                fValueOf3 = Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            }
            aVar4.a(fValueOf3.floatValue());
        }
        toolbarState2 = (ToolbarState) aVar.g().d();
        if (toolbarState2 == null) {
            toolbarState2 = ToolbarState.IMMERSIVE;
        }
        String str14 = str3;
        i.e(toolbarState2, str14);
        j(toolbarState2);
        toolbarState3 = (ToolbarState) aVar.g().d();
        if (toolbarState3 == null) {
            toolbarState3 = ToolbarState.IMMERSIVE;
        }
        i.e(toolbarState3, str14);
        i(toolbarState3);
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1673318257")) {
            iSurgeon.surgeon$dispatch("-1673318257", new Object[]{this});
            return;
        }
        this.r = true;
        z();
        v(i.a(this.c.f().d(), Boolean.TRUE));
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-532548399")) {
            iSurgeon.surgeon$dispatch("-532548399", new Object[]{this});
            return;
        }
        if (x50.a.a.b()) {
            if (this.c.i() && !this.q) {
                this.q = true;
                j50.a aVar = this.k;
                if (aVar != null) {
                    j50.a.b(aVar, "Page_Detail_BDG_Search_Icon_Exposure", "searchBtn", null, null, null, 28);
                }
            }
            if (this.p) {
                return;
            }
            this.p = true;
            j50.a aVar2 = this.k;
            if (aVar2 != null) {
                j50.a.b(aVar2, "Page_Detail_BDG_Share_Btn_Exposure", "navibar", "share", null, null, 24);
            }
        }
    }

    public final void p(@Nullable j50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1506248133")) {
            iSurgeon.surgeon$dispatch("-1506248133", new Object[]{this, aVar});
        } else {
            this.k = aVar;
        }
    }

    public final void q(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-299058373")) {
            iSurgeon.surgeon$dispatch("-299058373", new Object[]{this, jSONObject});
            return;
        }
        this.l = jSONObject;
        if (jSONObject != null) {
            this.r = false;
        }
        z();
        v(i.a(this.c.f().d(), Boolean.TRUE));
        if (jSONObject != null) {
            o();
        }
    }

    public final void r(float f, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "35942336")) {
            iSurgeon.surgeon$dispatch("35942336", new Object[]{this, Integer.valueOf(i), Float.valueOf(f)});
            return;
        }
        Toolbar toolbar = this.b;
        View viewFindViewById = toolbar != null ? toolbar.findViewById(i) : null;
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setAlpha(f);
    }

    public final void s(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1444250511")) {
            iSurgeon.surgeon$dispatch("-1444250511", new Object[]{this, Float.valueOf(f)});
            return;
        }
        Toolbar toolbar = this.b;
        ViewGroup viewGroup = toolbar != null ? (ViewGroup) toolbar.findViewById(2131366111) : null;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setAlpha(f);
    }

    public final void t(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "41300633")) {
            iSurgeon.surgeon$dispatch("41300633", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c.k(z);
        }
    }

    public final void u(boolean z) {
        CommonSearchBox commonSearchBox;
        j50.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1553303135")) {
            iSurgeon.surgeon$dispatch("-1553303135", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (i.a(this.s, Boolean.valueOf(z))) {
            return;
        }
        this.s = Boolean.valueOf(z);
        l lVar = null;
        Toolbar toolbar = this.b;
        ViewGroup viewGroup = toolbar != null ? (ViewGroup) toolbar.findViewById(2131366111) : null;
        if (viewGroup != null) {
            viewGroup.setVisibility(z ? 0 : 4);
        }
        d70.a aVar2 = this.c;
        if (aVar2.i()) {
            try {
                if (z) {
                    CommonSearchBox commonSearchBox2 = this.d;
                    if (commonSearchBox2 != null) {
                        commonSearchBox2.h();
                        lVar = l.a;
                    }
                } else {
                    CommonSearchBox commonSearchBox3 = this.d;
                    if (commonSearchBox3 != null) {
                        commonSearchBox3.e();
                        lVar = l.a;
                    }
                }
                Result.constructor-impl(lVar);
                return;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return;
            }
        }
        if (!z) {
            CommonSearchBox commonSearchBox4 = this.d;
            if (commonSearchBox4 != null) {
                commonSearchBox4.e();
                return;
            }
            return;
        }
        mz.a aVar3 = this.e;
        if (aVar3 != null) {
            Float fValueOf = (Float) aVar2.h().d();
            if (fValueOf == null) {
                fValueOf = Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            }
            aVar3.a(fValueOf.floatValue());
        }
        CommonSearchBox commonSearchBox5 = this.d;
        if (commonSearchBox5 != null) {
            commonSearchBox5.h();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1158525196")) {
            iSurgeon2.surgeon$dispatch("-1158525196", new Object[]{this});
            return;
        }
        if (x50.a.a.b()) {
            if (this.g.b(true) && (aVar = this.k) != null) {
                j50.a.b(aVar, "Page_Detail_BDG_SearchBar_Exposure", "searchbar", null, null, null, 28);
            }
            if (!this.h.b(this.d != null) || (commonSearchBox = this.d) == null) {
                return;
            }
            commonSearchBox.j();
        }
    }

    public final void v(boolean z) {
        boolean z2 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379889499")) {
            iSurgeon.surgeon$dispatch("-1379889499", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        boolean z3 = i.a(this.j, "mini_ppc") || i.a(this.j, "mid_ppc");
        if (!z || (this.c.i() && this.l == null && !z3)) {
            z2 = false;
        }
        Toolbar toolbar = this.b;
        View viewFindViewById = toolbar != null ? toolbar.findViewById(2131366110) : null;
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(z2 ? 0 : 8);
    }

    public final void w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509410614")) {
            iSurgeon.surgeon$dispatch("-509410614", new Object[]{this});
            return;
        }
        if (this.o) {
            Toolbar toolbar = this.b;
            AppCompatImageView appCompatImageView = toolbar != null ? (AppCompatImageView) toolbar.findViewById(2131364396) : null;
            FragmentActivity fragmentActivity = this.a;
            if (fragmentActivity != null) {
                Drawable drawable = AppCompatResources.getDrawable(fragmentActivity, 2131231098);
                if (appCompatImageView != null) {
                    appCompatImageView.setImageDrawable(drawable);
                }
            }
        }
    }

    public final void x(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312311767")) {
            iSurgeon.surgeon$dispatch("1312311767", new Object[]{this, str});
        } else {
            this.m = str;
        }
    }

    public final void y(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2100176345")) {
            iSurgeon.surgeon$dispatch("-2100176345", new Object[]{this, Float.valueOf(f)});
            return;
        }
        r(f, 2131366110);
        r(f, 2131366113);
        r(f, 2131366104);
        Toolbar toolbar = this.b;
        Drawable navigationIcon = toolbar != null ? toolbar.getNavigationIcon() : null;
        if (navigationIcon == null) {
            return;
        }
        navigationIcon.setAlpha((int) (f * 255.0f));
    }

    public final void z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1575459722")) {
            iSurgeon.surgeon$dispatch("1575459722", new Object[]{this});
            return;
        }
        boolean zH = DetailToolbarScrollResolver.a.h(this.c.i(), this.l != null, this.r);
        Toolbar toolbar = this.b;
        View viewFindViewById = toolbar != null ? toolbar.findViewById(2131366113) : null;
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(zH ? 0 : 8);
    }
}
