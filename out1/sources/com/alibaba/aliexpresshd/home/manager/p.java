package com.alibaba.aliexpresshd.home.manager;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.sky.auth.user.pojo.SkyBindPhoneSendCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.viewmodel.CommonSearchBarViewModel;
import com.aliexpress.common.apibase.util.CurrencyUtil;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView;
import com.aliexpress.module.searchcategory.service.ISearchCategoryService;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.task.task.BusinessResult;
import com.ut.device.UTDevice;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final b f8275i = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public RemoteImageView f8276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public o f8277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public NavigationBarItemView f8278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public l f8282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public BottomNavigationView f8283h;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpresshd/home/manager/p$a;", "Lva0/a;", "Lcom/alibaba/fastjson/JSONObject;", "<init>", "()V", "home-entrance_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a extends va0.a<JSONObject> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            List listSplit;
            super("category_tab_icon", "mtop.relationrecommend.aliexpressrecommend.recommend", "1.0", "POST");
            putRequest("appId", "59863");
            putRequest("locale", Env.findLocale());
            putRequest("country", tg0.e.q().g());
            Province provinceB = tg0.k.a().b();
            Object obj = null;
            String str = provinceB == null ? null : provinceB.code;
            String str2 = CodeInputView.EMPTY_TEXT;
            putRequest("_state", str == null ? CodeInputView.EMPTY_TEXT : str);
            City cityA = tg0.b.c().a();
            String str3 = cityA == null ? null : cityA.code;
            putRequest("_city", str3 == null ? CodeInputView.EMPTY_TEXT : str3);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("requestType", "homePageCategoryTab");
            String strFindLocale = Env.findLocale();
            kotlin.jvm.internal.i.e(strFindLocale, "findLocale()");
            linkedHashMap.put("locale", strFindLocale);
            String appCurrencyCode = CurrencyUtil.getAppCurrencyCode();
            linkedHashMap.put("currency", appCurrencyCode == null ? CodeInputView.EMPTY_TEXT : appCurrencyCode);
            linkedHashMap.put("osf", "category_navigate_newTab2");
            String strB = com.alibaba.global.payment.sdk.util.w.b(com.aidc.immortal.a.f6247a);
            linkedHashMap.put("streamId", strB == null ? CodeInputView.EMPTY_TEXT : strB);
            String utdid = UTDevice.getUtdid(com.aidc.immortal.a.f6247a);
            linkedHashMap.put("utd_id", utdid == null ? CodeInputView.EMPTY_TEXT : utdid);
            String strB2 = wa0.a.b();
            linkedHashMap.put("ttid", strB2 == null ? CodeInputView.EMPTY_TEXT : strB2);
            String strB3 = com.alibaba.global.payment.sdk.util.w.b(com.aidc.immortal.a.f6247a);
            linkedHashMap.put("deviceId", strB3 == null ? CodeInputView.EMPTY_TEXT : strB3);
            linkedHashMap.put("appVersion", String.valueOf(wa0.b.b()));
            linkedHashMap.put("app_client_v", String.valueOf(wa0.b.b()));
            linkedHashMap.put("clientType", "android");
            linkedHashMap.put("sversion", "4.5");
            String strG = tg0.e.q().g();
            linkedHashMap.put("shpt_co", strG != null ? strG : str2);
            String appLanguage = tg0.i.e().getAppLanguage();
            String str4 = "en";
            if (appLanguage != null && (listSplit = new Regex("_").split(appLanguage, 0)) != null) {
                for (Object obj2 : listSplit) {
                    if (((String) obj2).length() > 0) {
                        obj = obj2;
                        break;
                    }
                }
                String str5 = (String) obj;
                if (str5 != null) {
                    str4 = str5;
                }
            }
            linkedHashMap.put("lang", str4);
            try {
                if (j61.a.b().k()) {
                    String strValueOf = String.valueOf(j61.a.b().c().memberSeq);
                    linkedHashMap.put("userMemberSeq", strValueOf);
                    linkedHashMap.put("userId", strValueOf);
                }
            } catch (Throwable unused) {
            }
            IAppConfig iAppConfigA = y51.c.b().a();
            if (iAppConfigA != null && iAppConfigA.isDebug()) {
                String strA = p.f8275i.a();
                if (!TextUtils.isEmpty(strA) && !"null".equals(strA)) {
                    linkedHashMap.put("mockCurrentTime", strA);
                }
            }
            putRequest("params", JSON.toJSONString(linkedHashMap));
        }

        public final boolean checkLogin() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1528281996")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1528281996", new Object[]{this})).booleanValue();
            }
            return false;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1937471073")) {
                return (String) iSurgeon.surgeon$dispatch("-1937471073", new Object[]{this});
            }
            String strN = ib0.a.c().n("Floor_Mock_Time", CodeInputView.EMPTY_TEXT);
            kotlin.jvm.internal.i.e(strN, "getInstance()\n          …NCES_FLOOR_MOCK_TIME, \"\")");
            return strN;
        }
    }

    public static final class c implements ViewTreeObserver.OnPreDrawListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ImageView f8284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p f8285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f8286c;

        public c(ImageView imageView, p pVar, View view) {
            this.f8284a = imageView;
            this.f8285b = pVar;
            this.f8286c = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1561733997")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1561733997", new Object[]{this})).booleanValue();
            }
            this.f8284a.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f8285b.f(this.f8286c);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.ViewTreeObserver$OnGlobalLayoutListener, com.alibaba.aliexpresshd.home.manager.o] */
    public static void a(final p pVar, BottomNavigationView bottomNavigationView, String str) {
        Object obj;
        ViewTreeObserver viewTreeObserver;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1630873758")) {
            iSurgeon.surgeon$dispatch("1630873758", new Object[]{pVar, bottomNavigationView, str});
            return;
        }
        kotlin.jvm.internal.i.f(pVar, "this$0");
        kotlin.jvm.internal.i.f(bottomNavigationView, "$navigation");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "469044693")) {
            iSurgeon2.surgeon$dispatch("469044693", new Object[]{pVar, bottomNavigationView, str});
        } else if (pVar.f8281f) {
            o40.h hVar = o40.h.a;
            if (hVar.c()) {
                System.out.println((Object) "CategoryManager: tab badge already dismissed by user click, skip apply");
                if (hVar.d()) {
                    hVar.a().add("tab badge already dismissed by user click, skip apply");
                }
            }
        } else {
            final NavigationBarItemView navigationBarItemViewFindItemView = bottomNavigationView.findItemView(2131365182);
            if (navigationBarItemViewFindItemView == null) {
                o40.h.a.c();
            } else {
                RemoteImageView remoteImageView = pVar.f8276a;
                if (remoteImageView == null) {
                    int i10 = (int) (12 * bottomNavigationView.getContext().getResources().getDisplayMetrics().density);
                    RemoteImageView remoteImageView2 = new RemoteImageView(bottomNavigationView.getContext());
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, i10);
                    layoutParams.gravity = 8388659;
                    kotlin.l lVar = kotlin.l.a;
                    remoteImageView2.setLayoutParams(layoutParams);
                    remoteImageView2.setAdjustViewBounds(true);
                    remoteImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    remoteImageView2.setVisibility(8);
                    remoteImageView2.setImageLoadListener(new r(pVar));
                    pVar.f8276a = remoteImageView2;
                    navigationBarItemViewFindItemView.addView(remoteImageView2);
                    o40.h hVar2 = o40.h.a;
                    if (hVar2.c()) {
                        System.out.println((Object) "CategoryManager: badge show success");
                        if (hVar2.d()) {
                            hVar2.a().add("badge show success");
                        }
                    }
                } else {
                    NavigationBarItemView parent = remoteImageView.getParent();
                    NavigationBarItemView navigationBarItemView = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (navigationBarItemView != null) {
                        if (navigationBarItemView == navigationBarItemViewFindItemView) {
                            navigationBarItemView = null;
                        }
                        if (navigationBarItemView != null) {
                            navigationBarItemView.removeView(pVar.f8276a);
                        }
                    }
                    RemoteImageView remoteImageView3 = pVar.f8276a;
                    if ((remoteImageView3 == null ? null : remoteImageView3.getParent()) == null) {
                        navigationBarItemViewFindItemView.addView(pVar.f8276a);
                    }
                }
                RemoteImageView remoteImageView4 = pVar.f8276a;
                if (remoteImageView4 != null) {
                    remoteImageView4.setVisibility(0);
                    remoteImageView4.load(str);
                }
                pVar.f(navigationBarItemViewFindItemView);
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-72023140")) {
                    iSurgeon3.surgeon$dispatch("-72023140", new Object[]{pVar, navigationBarItemViewFindItemView});
                } else if (pVar.f8276a == null) {
                    o40.h.a.c();
                } else {
                    NavigationBarItemView navigationBarItemView2 = pVar.f8278c;
                    if (navigationBarItemView2 != navigationBarItemViewFindItemView || pVar.f8277b == null) {
                        try {
                            o oVar = pVar.f8277b;
                            if (oVar != null) {
                                if (navigationBarItemView2 != null && (viewTreeObserver = navigationBarItemView2.getViewTreeObserver()) != null) {
                                    ViewTreeObserver viewTreeObserver2 = viewTreeObserver.isAlive() ? viewTreeObserver : null;
                                    if (viewTreeObserver2 != null) {
                                        viewTreeObserver2.removeOnGlobalLayoutListener(oVar);
                                    }
                                }
                                o40.h hVar3 = o40.h.a;
                                if (hVar3.c()) {
                                    System.out.println((Object) "CategoryManager: [BadgeLayout] removed old tracker on different itemView");
                                    if (hVar3.d()) {
                                        hVar3.a().add("[BadgeLayout] removed old tracker on different itemView");
                                    }
                                }
                            }
                            ?? r1 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.alibaba.aliexpresshd.home.manager.o
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public final void onGlobalLayout() {
                                    p.b(this.f8273a, navigationBarItemViewFindItemView);
                                }
                            };
                            navigationBarItemViewFindItemView.getViewTreeObserver().addOnGlobalLayoutListener(r1);
                            pVar.f8277b = r1;
                            pVar.f8278c = navigationBarItemViewFindItemView;
                            o40.h hVar4 = o40.h.a;
                            if (hVar4.c()) {
                                StringBuilder sb2 = new StringBuilder("CategoryManager: ");
                                sb2.append("[BadgeLayout] OnGlobalLayoutListener attached on itemView=" + ((Object) navigationBarItemViewFindItemView.getClass().getSimpleName()) + '@' + navigationBarItemViewFindItemView.hashCode());
                                System.out.println((Object) sb2.toString());
                                if (hVar4.d()) {
                                    hVar4.a().add("[BadgeLayout] OnGlobalLayoutListener attached on itemView=" + ((Object) navigationBarItemViewFindItemView.getClass().getSimpleName()) + '@' + navigationBarItemViewFindItemView.hashCode());
                                }
                            }
                            obj = Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th2) {
                            obj = Result.constructor-impl(kotlin.g.a(th2));
                        }
                        Result.exceptionOrNull-impl(obj);
                    } else {
                        o40.h hVar5 = o40.h.a;
                        if (hVar5.c()) {
                            System.out.println((Object) "CategoryManager: [BadgeLayout] tracker already attached to same itemView, skip");
                            if (hVar5.d()) {
                                hVar5.a().add("[BadgeLayout] tracker already attached to same itemView, skip");
                            }
                        }
                    }
                }
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1559053541")) {
            iSurgeon4.surgeon$dispatch("1559053541", new Object[]{pVar});
            return;
        }
        ib0.a aVarC = ib0.a.c();
        if (aVarC.i("fatigue_window_start_ts", 0L) > 0) {
            aVarC.w("fatigue_shown_count", aVarC.f("fatigue_shown_count", 0) + 1);
        } else {
            aVarC.x("fatigue_window_start_ts", pVar.o());
            aVarC.w("fatigue_shown_count", 1);
        }
    }

    public static void b(p pVar, NavigationBarItemView navigationBarItemView) {
        Object obj;
        ImageView imageViewM;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "145684635")) {
            iSurgeon.surgeon$dispatch("145684635", new Object[]{pVar, navigationBarItemView});
            return;
        }
        kotlin.jvm.internal.i.f(pVar, "this$0");
        try {
            RemoteImageView remoteImageView = pVar.f8276a;
            if (remoteImageView != null && (imageViewM = pVar.m(navigationBarItemView, remoteImageView)) != null && imageViewM.getWidth() != 0 && imageViewM.getHeight() != 0) {
                int iP = pVar.p(imageViewM, navigationBarItemView, false);
                int iP2 = pVar.p(imageViewM, navigationBarItemView, true);
                if (iP == pVar.f8279d && iP2 == pVar.f8280e) {
                    return;
                }
                o40.h hVar = o40.h.a;
                if (hVar.c()) {
                    StringBuilder sb2 = new StringBuilder("CategoryManager: ");
                    sb2.append("[BadgeLayout] onGlobalLayout icon moved top=" + pVar.f8279d + (char) 8594 + iP + " left=" + pVar.f8280e + (char) 8594 + iP2 + ", re-align");
                    System.out.println((Object) sb2.toString());
                    if (hVar.d()) {
                        hVar.a().add("[BadgeLayout] onGlobalLayout icon moved top=" + pVar.f8279d + (char) 8594 + iP + " left=" + pVar.f8280e + (char) 8594 + iP2 + ", re-align");
                    }
                }
                pVar.f(navigationBarItemView);
                obj = Result.constructor-impl(kotlin.l.a);
                Result.exceptionOrNull-impl(obj);
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public static void c(p pVar, BottomNavigationView bottomNavigationView, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1962941231")) {
            iSurgeon.surgeon$dispatch("-1962941231", new Object[]{pVar, bottomNavigationView, businessResult});
            return;
        }
        kotlin.jvm.internal.i.f(pVar, "this$0");
        try {
            pVar.n(bottomNavigationView, businessResult);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public static void d(final p pVar, final BottomNavigationView bottomNavigationView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1813735829")) {
            iSurgeon.surgeon$dispatch("1813735829", new Object[]{pVar, bottomNavigationView});
            return;
        }
        kotlin.jvm.internal.i.f(pVar, "this$0");
        pVar.f8282g = null;
        if (pVar.f8281f) {
            return;
        }
        try {
            o40.h.a.c();
            new a().asyncRequest(new b61.b() { // from class: com.alibaba.aliexpresshd.home.manager.m
                public final void onBusinessResult(BusinessResult businessResult) {
                    p.c(this.f8264a, bottomNavigationView, businessResult);
                }
            });
        } catch (Throwable th2) {
            if (o40.h.a.c()) {
                kotlin.jvm.internal.i.l(th2.getMessage(), "CategoryTabIconNetScene asyncRequest threw: ");
            }
        }
    }

    public static final void e(p pVar, ImageView imageView) {
        ViewGroup.LayoutParams layoutParams;
        int i10;
        pVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1082369514")) {
            iSurgeon.surgeon$dispatch("-1082369514", new Object[]{pVar, imageView});
            return;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0 || (layoutParams = imageView.getLayoutParams()) == null) {
            return;
        }
        int height = layoutParams.height;
        if (height <= 0) {
            height = imageView.getHeight();
        }
        if (height > 0 && layoutParams.width != (i10 = (int) ((height * intrinsicWidth) / intrinsicHeight))) {
            layoutParams.width = i10;
            imageView.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    /* JADX WARN: Code duplicated, block: B:57:0x0248 A[Catch: all -> 0x0234, TryCatch #0 {all -> 0x0234, blocks: (B:18:0x0063, B:21:0x006d, B:29:0x009d, B:42:0x00e1, B:46:0x00e8, B:48:0x00fb, B:50:0x01a4, B:54:0x0239, B:38:0x00cb, B:41:0x00dc, B:55:0x0240, B:57:0x0248, B:59:0x0282, B:60:0x02a6), top: B:69:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0282 A[Catch: all -> 0x0234, TryCatch #0 {all -> 0x0234, blocks: (B:18:0x0063, B:21:0x006d, B:29:0x009d, B:42:0x00e1, B:46:0x00e8, B:48:0x00fb, B:50:0x01a4, B:54:0x0239, B:38:0x00cb, B:41:0x00dc, B:55:0x0240, B:57:0x0248, B:59:0x0282, B:60:0x02a6), top: B:69:0x0063 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x0248, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x0282, please report this as an issue */
    public final void f(View view) {
        Object obj;
        ImageView imageViewM;
        int i10;
        o40.h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "107276288")) {
            iSurgeon.surgeon$dispatch("107276288", new Object[]{this, view});
            return;
        }
        try {
            RemoteImageView remoteImageView = this.f8276a;
            if (remoteImageView != null && (imageViewM = m(view, remoteImageView)) != null) {
                if (imageViewM.getWidth() != 0) {
                    try {
                        if (imageViewM.getHeight() == 0) {
                            hVar = o40.h.a;
                            if (hVar.c()) {
                                StringBuilder sb2 = new StringBuilder("CategoryManager: ");
                                sb2.append("[BadgeLayout] align deferred: iconView not laid out yet w=" + imageViewM.getWidth() + " h=" + imageViewM.getHeight() + ", schedule OnPreDraw retry");
                                System.out.println((Object) sb2.toString());
                                if (hVar.d()) {
                                    hVar.a().add("[BadgeLayout] align deferred: iconView not laid out yet w=" + imageViewM.getWidth() + " h=" + imageViewM.getHeight() + ", schedule OnPreDraw retry");
                                }
                            }
                            try {
                                imageViewM.getViewTreeObserver().addOnPreDrawListener(new c(imageViewM, this, view));
                            } catch (Throwable th2) {
                                th = th2;
                                obj = Result.constructor-impl(kotlin.g.a(th));
                            }
                        } else {
                            float f10 = remoteImageView.getResources().getDisplayMetrics().density;
                            int i11 = (int) (f10 * 2.0f);
                            int i12 = (int) (f10 * (-4.0f));
                            ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
                            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                            if (layoutParams2 != null) {
                                int iP = p(imageViewM, view, false);
                                if (com.aliexpress.service.utils.a.p(com.aidc.immortal.a.f6247a)) {
                                    int iP2 = p(imageViewM, view, true) + ((int) (8.0f * f10));
                                    layoutParams2.gravity = 53;
                                    int width = view.getWidth() - iP2;
                                    if (width < 0) {
                                        width = 0;
                                    }
                                    layoutParams2.rightMargin = width;
                                    layoutParams2.leftMargin = 0;
                                    i10 = 0;
                                } else {
                                    layoutParams2.gravity = 51;
                                    int left = (imageViewM.getLeft() + imageViewM.getWidth()) - i11;
                                    if (left < 0) {
                                        left = 0;
                                    }
                                    layoutParams2.leftMargin = left;
                                    i10 = 0;
                                    layoutParams2.rightMargin = 0;
                                }
                                int i13 = iP - i12;
                                if (i13 >= 0) {
                                    i10 = i13;
                                }
                                layoutParams2.topMargin = i10;
                                this.f8279d = iP;
                                this.f8280e = p(imageViewM, view, true);
                                o40.h hVar2 = o40.h.a;
                                if (hVar2.c()) {
                                    StringBuilder sb3 = new StringBuilder("CategoryManager: ");
                                    sb3.append("[BadgeLayout] align WRITE itemView(w=" + view.getWidth() + ",h=" + view.getHeight() + ") iconBounds=(" + imageViewM.getLeft() + ',' + imageViewM.getTop() + ',' + imageViewM.getRight() + ',' + imageViewM.getBottom() + ") iconTopInItem=" + iP + " isRtl=" + com.aliexpress.service.utils.a.p(com.aidc.immortal.a.f6247a) + " → lp.left=" + layoutParams2.leftMargin + " lp.right=" + layoutParams2.rightMargin + " lp.top=" + layoutParams2.topMargin + " lp.w=" + layoutParams2.width + " lp.h=" + layoutParams2.height + " gravity=" + layoutParams2.gravity);
                                    System.out.println((Object) sb3.toString());
                                    if (hVar2.d()) {
                                        hVar2.a().add("[BadgeLayout] align WRITE itemView(w=" + view.getWidth() + ",h=" + view.getHeight() + ") iconBounds=(" + imageViewM.getLeft() + ',' + imageViewM.getTop() + ',' + imageViewM.getRight() + ',' + imageViewM.getBottom() + ") iconTopInItem=" + iP + " isRtl=" + com.aliexpress.service.utils.a.p(com.aidc.immortal.a.f6247a) + " → lp.left=" + layoutParams2.leftMargin + " lp.right=" + layoutParams2.rightMargin + " lp.top=" + layoutParams2.topMargin + " lp.w=" + layoutParams2.width + " lp.h=" + layoutParams2.height + " gravity=" + layoutParams2.gravity);
                                    }
                                }
                                remoteImageView.setLayoutParams(layoutParams2);
                            }
                        }
                        obj = Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th3) {
                        th = th3;
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                } else {
                    hVar = o40.h.a;
                    if (hVar.c()) {
                        StringBuilder sb4 = new StringBuilder("CategoryManager: ");
                        sb4.append("[BadgeLayout] align deferred: iconView not laid out yet w=" + imageViewM.getWidth() + " h=" + imageViewM.getHeight() + ", schedule OnPreDraw retry");
                        System.out.println((Object) sb4.toString());
                        if (hVar.d()) {
                            hVar.a().add("[BadgeLayout] align deferred: iconView not laid out yet w=" + imageViewM.getWidth() + " h=" + imageViewM.getHeight() + ", schedule OnPreDraw retry");
                        }
                    }
                    imageViewM.getViewTreeObserver().addOnPreDrawListener(new c(imageViewM, this, view));
                    obj = Result.constructor-impl(kotlin.l.a);
                }
                Result.exceptionOrNull-impl(obj);
            }
            o40.h.a.c();
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th4) {
            th = th4;
        }
        Result.exceptionOrNull-impl(obj);
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-276703289")) {
            iSurgeon.surgeon$dispatch("-276703289", new Object[]{this});
            return;
        }
        l lVar = this.f8282g;
        if (lVar == null) {
            return;
        }
        BottomNavigationView bottomNavigationView = this.f8283h;
        if (bottomNavigationView != null) {
            bottomNavigationView.removeCallbacks(lVar);
        }
        this.f8282g = null;
    }

    public final void h(@Nullable BottomNavigationView bottomNavigationView) {
        NavigationBarItemView navigationBarItemViewFindItemView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "468148933")) {
            iSurgeon.surgeon$dispatch("468148933", new Object[]{this, bottomNavigationView});
            return;
        }
        if (bottomNavigationView == null) {
            return;
        }
        Menu menu = bottomNavigationView.getMenu();
        kotlin.jvm.internal.i.e(menu, "navigation.menu");
        MenuItem menuItemFindItem = menu.findItem(2131365182);
        if (menuItemFindItem == null || (navigationBarItemViewFindItemView = bottomNavigationView.findItemView(2131365182)) == null) {
            return;
        }
        try {
            String string = navigationBarItemViewFindItemView.getContext().getString(2131886217);
            kotlin.jvm.internal.i.e(string, "it.context.getString(R.string.FY24_cate_icon_shop)");
            menuItemFindItem.setTitle(string);
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.b("CategoryManager", "changeCategoryIcon", e10, new Object[0]);
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1300637596")) {
            iSurgeon.surgeon$dispatch("-1300637596", new Object[]{this});
            return;
        }
        this.f8281f = true;
        RemoteImageView remoteImageView = this.f8276a;
        if (remoteImageView == null) {
            return;
        }
        remoteImageView.setVisibility(8);
    }

    @NotNull
    public final Fragment j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-384463053")) {
            return (Fragment) iSurgeon.surgeon$dispatch("-384463053", new Object[]{this});
        }
        Fragment fragmentCreateUSHorizontalFragment = com.alibaba.droid.ripper.c.getServiceInstance(ISearchCategoryService.class).createUSHorizontalFragment();
        kotlin.jvm.internal.i.e(fragmentCreateUSHorizontalFragment, "fragment");
        return fragmentCreateUSHorizontalFragment;
    }

    public final void k() {
        ViewTreeObserver viewTreeObserver;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643010004")) {
            iSurgeon.surgeon$dispatch("-1643010004", new Object[]{this});
            return;
        }
        g();
        o oVar = this.f8277b;
        if (oVar != null) {
            NavigationBarItemView navigationBarItemView = this.f8278c;
            if (navigationBarItemView != null && (viewTreeObserver = navigationBarItemView.getViewTreeObserver()) != null) {
                if (!viewTreeObserver.isAlive()) {
                    viewTreeObserver = null;
                }
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(oVar);
                }
            }
            o40.h hVar = o40.h.a;
            if (hVar.c()) {
                System.out.println((Object) "CategoryManager: [BadgeLayout] destroy: removed itemView OnGlobalLayoutListener");
                if (hVar.d()) {
                    hVar.a().add("[BadgeLayout] destroy: removed itemView OnGlobalLayoutListener");
                }
            }
        }
        this.f8277b = null;
        this.f8278c = null;
        this.f8279d = Integer.MIN_VALUE;
        this.f8280e = Integer.MIN_VALUE;
        this.f8283h = null;
        this.f8276a = null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.alibaba.aliexpresshd.home.manager.l, java.lang.Runnable] */
    public final void l(@Nullable final BottomNavigationView bottomNavigationView) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "471966632")) {
            iSurgeon.surgeon$dispatch("471966632", new Object[]{this, bottomNavigationView});
            return;
        }
        if (bottomNavigationView != 0 && x40.c.a.i("enableCategoryBadge", true)) {
            g();
            ?? r1 = new Runnable() { // from class: com.alibaba.aliexpresshd.home.manager.l
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            p.d((p) this, (BottomNavigationView) bottomNavigationView);
                            break;
                        case 1:
                            com.aliexpress.android.aesearch.common.searchbar.ui.e.a((com.aliexpress.android.aesearch.common.searchbar.ui.e) this, (CommonSearchBarViewModel.scheduleNextSwitch.1) bottomNavigationView);
                            break;
                        default:
                            com.aliexpress.sky.user.manager.r.a((m61.i) this, (SkyBindPhoneSendCodeResult) bottomNavigationView);
                            break;
                    }
                }
            };
            this.f8282g = r1;
            this.f8283h = bottomNavigationView;
            bottomNavigationView.postDelayed(r1, 1500L);
        }
    }

    public final ImageView m(View view, RemoteImageView remoteImageView) {
        ViewGroup viewGroup;
        int childCount;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2041010947")) {
            return (ImageView) iSurgeon.surgeon$dispatch("2041010947", new Object[]{this, view, remoteImageView});
        }
        if (view == remoteImageView) {
            return null;
        }
        if (view instanceof ImageView) {
            return (ImageView) view;
        }
        if (!(view instanceof ViewGroup) || (childCount = (viewGroup = (ViewGroup) view).getChildCount()) <= 0) {
            return null;
        }
        while (true) {
            int i11 = i10 + 1;
            View childAt = viewGroup.getChildAt(i10);
            kotlin.jvm.internal.i.e(childAt, "root.getChildAt(i)");
            ImageView imageViewM = m(childAt, remoteImageView);
            if (imageViewM != null) {
                return imageViewM;
            }
            if (i11 >= childCount) {
                return null;
            }
            i10 = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x015d  */
    public final void n(final BottomNavigationView bottomNavigationView, BusinessResult businessResult) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        final String string;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String string2;
        Integer numH;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        String string3;
        boolean zBooleanValue = true;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "986098740")) {
            iSurgeon.surgeon$dispatch("986098740", new Object[]{this, bottomNavigationView, businessResult});
            return;
        }
        if (bottomNavigationView == null) {
            return;
        }
        if (businessResult == null || !businessResult.isSuccessful()) {
            o40.h hVar = o40.h.a;
            if (hVar.c()) {
                System.out.println((Object) "CategoryManager: categoryIcon mtop unsuccessful, skip apply");
                if (hVar.d()) {
                    hVar.a().add("categoryIcon mtop unsuccessful, skip apply");
                    return;
                }
                return;
            }
            return;
        }
        Object data = businessResult.getData();
        Integer numH2 = null;
        JSONObject jSONObject7 = data instanceof JSONObject ? (JSONObject) data : null;
        if (jSONObject7 == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-625067441")) {
            iSurgeon2.surgeon$dispatch("-625067441", new Object[]{this, bottomNavigationView, jSONObject7});
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1300064847")) {
            string = (String) iSurgeon3.surgeon$dispatch("-1300064847", new Object[]{this, jSONObject7});
        } else {
            try {
                JSONObject jSONObject8 = jSONObject7.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
                string = (jSONObject8 == null || (jSONObject = jSONObject8.getJSONObject("categoryAtmosphere")) == null || (jSONObject2 = jSONObject.getJSONObject("categoryTabCornerBadge")) == null) ? null : jSONObject2.getString("url");
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
        if (string == null) {
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1633405762")) {
            numH = (Integer) iSurgeon4.surgeon$dispatch("-1633405762", new Object[]{this, jSONObject7});
        } else {
            JSONObject jSONObject9 = jSONObject7.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
            numH = (jSONObject9 == null || (jSONObject3 = jSONObject9.getJSONObject("categoryAtmosphere")) == null || (jSONObject4 = jSONObject3.getJSONObject("fatigueRules")) == null || (string2 = jSONObject4.getString("day")) == null) ? null : kotlin.text.s.h(string2);
        }
        int iIntValue = numH == null ? 1 : numH.intValue();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "412081935")) {
            numH2 = (Integer) iSurgeon5.surgeon$dispatch("412081935", new Object[]{this, jSONObject7});
        } else {
            JSONObject jSONObject10 = jSONObject7.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
            if (jSONObject10 != null && (jSONObject5 = jSONObject10.getJSONObject("categoryAtmosphere")) != null && (jSONObject6 = jSONObject5.getJSONObject("fatigueRules")) != null && (string3 = jSONObject6.getString("showCount")) != null) {
                numH2 = kotlin.text.s.h(string3);
            }
        }
        int iIntValue2 = numH2 == null ? 1 : numH2.intValue();
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "946721640")) {
            zBooleanValue = ((Boolean) iSurgeon6.surgeon$dispatch("946721640", new Object[]{this, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)})).booleanValue();
        } else if (iIntValue <= 0 || iIntValue2 <= 0) {
            zBooleanValue = false;
        } else {
            ib0.a aVarC = ib0.a.c();
            long jI = aVarC.i("fatigue_window_start_ts", 0L);
            if (jI > 0) {
                if (o() - jI >= ((long) iIntValue) * 86400000) {
                    aVarC.x("fatigue_window_start_ts", 0L);
                    aVarC.w("fatigue_shown_count", 0);
                } else if (aVarC.f("fatigue_shown_count", 0) < iIntValue2) {
                }
                zBooleanValue = false;
            } else {
                zBooleanValue = false;
            }
        }
        if (!zBooleanValue) {
            bottomNavigationView.post(new Runnable() { // from class: com.alibaba.aliexpresshd.home.manager.n
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            p.a((p) this, bottomNavigationView, (String) string);
                            break;
                        default:
                            gs.j.c((gs.j) this, bottomNavigationView, (View) string);
                            break;
                    }
                }
            });
            return;
        }
        o40.h hVar2 = o40.h.a;
        if (hVar2.c()) {
            System.out.println((Object) ("CategoryManager: " + androidx.room.j.d(iIntValue, "badge within fatigue window (days=", iIntValue2, ", showCount=", "), skip apply")));
            if (hVar2.d()) {
                hVar2.a().add(androidx.room.j.d(iIntValue, "badge within fatigue window (days=", iIntValue2, ", showCount=", "), skip apply"));
            }
        }
    }

    public final long o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1285287910")) {
            return ((Long) iSurgeon.surgeon$dispatch("1285287910", new Object[]{this})).longValue();
        }
        IAppConfig iAppConfigA = y51.c.b().a();
        if (iAppConfigA == null || !iAppConfigA.isDebug()) {
            return System.currentTimeMillis();
        }
        String strA = f8275i.a();
        if (TextUtils.isEmpty(strA) || "null".equals(strA)) {
            return System.currentTimeMillis();
        }
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).parse(strA);
            Long lValueOf = date == null ? null : Long.valueOf(date.getTime());
            return lValueOf == null ? System.currentTimeMillis() : lValueOf.longValue();
        } catch (Throwable unused) {
            return System.currentTimeMillis();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.view.View] */
    public final int p(ImageView imageView, View view, boolean z10) {
        int left = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "175884797")) {
            return ((Integer) iSurgeon.surgeon$dispatch("175884797", new Object[]{this, imageView, view, Boolean.valueOf(z10)})).intValue();
        }
        while (imageView != view) {
            left += z10 ? imageView.getLeft() : imageView.getTop();
            Object parent = imageView.getParent();
            imageView = parent instanceof View ? (View) parent : 0;
            if (imageView == 0) {
                break;
            }
        }
        return left;
    }

    public final void q(@NotNull FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "457828601")) {
            iSurgeon.surgeon$dispatch("457828601", new Object[]{this, fragmentActivity});
            return;
        }
        kotlin.jvm.internal.i.f(fragmentActivity, "activity");
        ISearchCategoryService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ISearchCategoryService.class);
        if (serviceInstance == null) {
            return;
        }
        serviceInstance.categoryPreRequest(fragmentActivity);
    }
}
