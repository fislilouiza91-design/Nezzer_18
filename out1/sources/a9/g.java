package a9;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.r0;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetRefreshOption;
import com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder;
import com.alibaba.aliexpress.android.search.core.ahe.holder.p;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.dsa.DSAPopupActivityV2;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.aliexpress.android.search.core.pop.feedback.NegativeFeedBackManager;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.android.aeaicart.ui.floor.PromotionComponent;
import com.aliexpress.android.aeaicart.viewmodel.floor.PromotionFloorViewModel;
import com.aliexpress.android.aesearch.recommend.module.jarvis.repo.RemoteJarvisDataSource;
import com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase;
import com.aliexpress.android.aesearch.srp.module.feedback.FeedbackModule;
import com.aliexpress.module.cart.biz.components.uni_productitem.PriceReductionDialog;
import com.aliexpress.module.settings.service.ISettingService;
import com.aliexpress.module.settings.service.UniversalSafetyFilterCallback;
import com.aliexpress.module.wish.service.IWishService;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.x;
import com.google.firebase.messaging.FirebaseMessaging;
import com.taobao.android.job.core.DAGTaskChain;
import com.ut.mini.UTAnalytics;
import java.lang.ref.WeakReference;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Result;
import kotlin.Triple;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nAHEEventBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AHEEventBridge.kt\ncom/alibaba/aliexpress/android/search/core/event/AHEEventBridge\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,780:1\n215#2,2:781\n1855#3,2:783\n*S KotlinDebug\n*F\n+ 1 AHEEventBridge.kt\ncom/alibaba/aliexpress/android/search/core/event/AHEEventBridge\n*L\n542#1:781,2\n751#1:783,2\n*E\n"})
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f76a = new g();

    @SourceDebugExtension({"SMAP\nAHEEventBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AHEEventBridge.kt\ncom/alibaba/aliexpress/android/search/core/event/AHEEventBridge$addPrivacyDialog$privacyCallback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,780:1\n1855#2,2:781\n*S KotlinDebug\n*F\n+ 1 AHEEventBridge.kt\ncom/alibaba/aliexpress/android/search/core/event/AHEEventBridge$addPrivacyDialog$privacyCallback$1\n*L\n467#1:781,2\n*E\n"})
    public static final class a implements UniversalSafetyFilterCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHERuntimeContext f77a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ JSONObject f78b;

        public a(AHERuntimeContext aHERuntimeContext, JSONObject jSONObject) {
            this.f77a = aHERuntimeContext;
            this.f78b = jSONObject;
        }

        public final void onError(@Nullable String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1571885596")) {
                iSurgeon.surgeon$dispatch("1571885596", new Object[]{this, str, str2});
            }
        }

        public final void onFinish(boolean z10) {
            JSONArray jSONArray;
            AHERuntimeContext aHERuntimeContext = this.f77a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1453233427")) {
                iSurgeon.surgeon$dispatch("-1453233427", new Object[]{this, Boolean.valueOf(z10)});
                return;
            }
            if (z10) {
                try {
                    v8.a.f16655a.b(aHERuntimeContext);
                    JSONObject jSONObject = this.f78b;
                    String string = jSONObject != null ? jSONObject.getString("widgetId") : null;
                    if (string == null) {
                        return;
                    }
                    AHEWidgetNode aHEWidgetNodeQ = aHERuntimeContext.Q();
                    AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId = aHEWidgetNodeQ != null ? aHEWidgetNodeQ.queryWidgetNodeByUserId(string) : null;
                    if (aHEWidgetNodeQueryWidgetNodeByUserId != null && (jSONArray = jSONObject.getJSONArray("events")) != null) {
                        for (Object obj : jSONArray) {
                            if ((obj instanceof String) && kotlin.jvm.internal.i.a((String) obj, "onTap")) {
                                aHEWidgetNodeQueryWidgetNodeByUserId.postEvent(new p4.c(18903999933159L));
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public static final class b implements NegativeFeedBackManager.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHERootView f79a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ rb.b f80b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f81c;

        public b(AHERootView aHERootView, rb.b bVar, Context context) {
            this.f79a = aHERootView;
            this.f80b = bVar;
            this.f81c = context;
        }

        @Override // com.alibaba.aliexpress.android.search.core.pop.feedback.NegativeFeedBackManager.b
        public final void a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "91242632")) {
                iSurgeon.surgeon$dispatch("91242632", new Object[]{this, str});
            }
        }

        @Override // com.alibaba.aliexpress.android.search.core.pop.feedback.NegativeFeedBackManager.b
        public final void b(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1860946934")) {
                iSurgeon.surgeon$dispatch("1860946934", new Object[]{this, str});
            } else if (str != null) {
                Toast.makeText(this.f81c, str, 0).show();
            }
        }

        @Override // com.alibaba.aliexpress.android.search.core.pop.feedback.NegativeFeedBackManager.b
        public final void onDelete() {
            l lVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-178304203")) {
                iSurgeon.surgeon$dispatch("-178304203", new Object[]{this});
                return;
            }
            AHERootView aHERootView = this.f79a;
            rb.b bVar = this.f80b;
            try {
                kotlin.jvm.internal.i.e(aHERootView, "rootView");
                BaseAHEViewHolder baseAHEViewHolderE = g.e(aHERootView);
                if (baseAHEViewHolderE != null) {
                    if (bVar.c().a0() instanceof qb.a) {
                        r0 r0VarA0 = bVar.c().a0();
                        kotlin.jvm.internal.i.d(r0VarA0, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.ahe.AHESearchUserContext");
                        kv1.l<rb.d, l> lVarB = ((qb.a) r0VarA0).b();
                        if (lVarB != null) {
                            lVarB.invoke(new rb.d(SearchEventType.BUS_CARD_REMOVE_INDEX, baseAHEViewHolderE.k0(), null, new Object[0], 4));
                        }
                    }
                    lVar = l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }

    public static final class c implements NegativeFeedBackManager.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHERootView f82a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ rb.b f83b;

        public c(AHERootView aHERootView, rb.b bVar) {
            this.f82a = aHERootView;
            this.f83b = bVar;
        }

        @Override // com.alibaba.aliexpress.android.search.core.pop.feedback.NegativeFeedBackManager.b
        public final void a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1587936044")) {
                iSurgeon.surgeon$dispatch("1587936044", new Object[]{this, str});
            }
        }

        @Override // com.alibaba.aliexpress.android.search.core.pop.feedback.NegativeFeedBackManager.b
        public final void b(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1013802450")) {
                iSurgeon.surgeon$dispatch("1013802450", new Object[]{this, str});
            }
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0063  */
        @Override // com.alibaba.aliexpress.android.search.core.pop.feedback.NegativeFeedBackManager.b
        public final void onDelete() {
            l lVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1172769497")) {
                iSurgeon.surgeon$dispatch("1172769497", new Object[]{this});
                return;
            }
            rb.b bVar = this.f83b;
            AHERootView aHERootView = this.f82a;
            if (aHERootView != null) {
                try {
                    Object tag = aHERootView.getTag(2131365169);
                    if (tag != null) {
                        if ((tag instanceof BaseAHEViewHolder) && (bVar.c().a0() instanceof qb.a)) {
                            r0 r0VarA0 = bVar.c().a0();
                            kotlin.jvm.internal.i.d(r0VarA0, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.ahe.AHESearchUserContext");
                            kv1.l<rb.d, l> lVarB = ((qb.a) r0VarA0).b();
                            if (lVarB != null) {
                                lVarB.invoke(new rb.d(SearchEventType.BUS_CARD_REMOVE_INDEX, ((BaseAHEViewHolder) tag).k0(), null, new Object[0], 4));
                            }
                        }
                        lVar = l.a;
                    } else {
                        lVar = null;
                    }
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                    return;
                }
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        }
    }

    public static void a(String str, rb.b bVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "886718473")) {
            iSurgeon.surgeon$dispatch("886718473", new Object[]{str, bVar, businessResult});
            return;
        }
        if (businessResult != null) {
            try {
                if (true == businessResult.isSuccessful()) {
                    y8.b.f17242a.b("false", str);
                    f76a.u(bVar);
                }
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
                return;
            }
        }
        Result.constructor-impl(l.a);
    }

    public static void b(p pVar, final ViewGroup viewGroup) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "712020786")) {
            iSurgeon.surgeon$dispatch("712020786", new Object[]{pVar, viewGroup});
            return;
        }
        f76a.h(pVar);
        viewGroup.setScaleX(-1.0f);
        viewGroup.animate().rotationY(180.0f).setDuration(300L).withEndAction(new Runnable() { // from class: a9.e
            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        g.c((ViewGroup) viewGroup);
                        break;
                    case 1:
                        com.aliexpress.android.aeaicart.ui.island.c.c((com.aliexpress.android.aeaicart.ui.island.c) viewGroup);
                        break;
                    case 2:
                        FeedbackModule.p((FeedbackModule) viewGroup);
                        break;
                    default:
                        com.aliexpress.android.order.ui.widget.h.a((View) viewGroup);
                        break;
                }
            }
        });
    }

    public static void c(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "354005895")) {
            iSurgeon.surgeon$dispatch("354005895", new Object[]{viewGroup});
        } else {
            viewGroup.setScaleX(1.0f);
            viewGroup.setRotationY(0.0f);
        }
    }

    public static void d(String str, rb.b bVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-512235129")) {
            iSurgeon.surgeon$dispatch("-512235129", new Object[]{str, bVar, businessResult});
            return;
        }
        if (businessResult != null) {
            try {
                if (true == businessResult.isSuccessful()) {
                    y8.b.f17242a.b("true", str);
                    f76a.u(bVar);
                }
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
                return;
            }
        }
        Result.constructor-impl(l.a);
    }

    public static final BaseAHEViewHolder e(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-757428267")) {
            return (BaseAHEViewHolder) iSurgeon.surgeon$dispatch("-757428267", new Object[]{f76a, view});
        }
        Object tag = view.getTag(2131365169);
        if (tag instanceof BaseAHEViewHolder) {
            return (BaseAHEViewHolder) tag;
        }
        if (tag instanceof com.alibaba.aliexpress.android.search.core.ahe.holder.e) {
            ViewGroup viewGroupD = ((com.alibaba.aliexpress.android.search.core.ahe.holder.e) tag).d();
            Object tag2 = viewGroupD != null ? viewGroupD.getTag(2131365169) : null;
            if (tag2 instanceof BaseAHEViewHolder) {
                return (BaseAHEViewHolder) tag2;
            }
        }
        return null;
    }

    public final void A(@NotNull rb.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1310856356")) {
            iSurgeon.surgeon$dispatch("-1310856356", new Object[]{this, bVar});
        } else {
            com.alibaba.aliexpress.android.search.core.pop.feedback.b.f7124a.a(bVar);
        }
    }

    public final void B(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "954467949")) {
            iSurgeon.surgeon$dispatch("954467949", new Object[]{this, jSONObject});
        }
    }

    public final void C(@NotNull rb.b bVar) {
        JSONObject jSONObjectA;
        Object tag;
        AHEListBean aHEListBeanD0;
        JSONObject mStorage;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "850820868")) {
            iSurgeon.surgeon$dispatch("850820868", new Object[]{this, bVar});
            return;
        }
        AHERootView aHERootViewT = bVar.c().T();
        if (aHERootViewT == null || (jSONObjectA = bVar.a()) == null || (tag = aHERootViewT.getTag(2131365169)) == null || !(tag instanceof BaseAHEViewHolder) || (aHEListBeanD0 = ((BaseAHEViewHolder) tag).d0()) == null || (mStorage = aHEListBeanD0.getMStorage()) == null) {
            return;
        }
        Set<String> setKeySet = jSONObjectA.keySet();
        kotlin.jvm.internal.i.e(setKeySet, "data.keys");
        for (String str : setKeySet) {
            mStorage.put(str, (Object) jSONObjectA.getString(str));
        }
    }

    public final void f(@NotNull AHERuntimeContext aHERuntimeContext, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1006814957")) {
            iSurgeon.surgeon$dispatch("1006814957", new Object[]{this, aHERuntimeContext, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(aHERuntimeContext, "aheRuntimeContext");
        try {
            a aVar = new a(aHERuntimeContext, jSONObject);
            if (jSONObject != null) {
                jSONObject.put("country", (Object) tg0.e.q().g());
            }
            ISettingService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ISettingService.class);
            if (serviceInstance != null) {
                serviceInstance.showUniversalSafetyFilter(jSONObject, aVar);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void g(boolean z10, @Nullable JSONObject jSONObject, @NotNull final rb.b bVar) {
        final String string;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1973806047")) {
            iSurgeon.surgeon$dispatch("1973806047", new Object[]{this, Boolean.valueOf(z10), jSONObject, bVar});
            return;
        }
        if (jSONObject != null) {
            try {
                string = jSONObject.getString("productId");
            } catch (Exception e10) {
                e10.printStackTrace();
                return;
            }
        } else {
            string = null;
        }
        HashMap<String, String> mapK = k(jSONObject);
        mapK.put("bizFrom", "search");
        if (z10) {
            com.alibaba.droid.ripper.c.getServiceInstance(IWishService.class).addWishListWithGroupList(mapK, new b61.b() { // from class: a9.c
                public final void onBusinessResult(BusinessResult businessResult) {
                    g.d(string, bVar, businessResult);
                }
            });
        } else {
            com.alibaba.droid.ripper.c.getServiceInstance(IWishService.class).delProductFromWishList(2205, string, "search", new b61.b() { // from class: a9.d
                public final void onBusinessResult(BusinessResult businessResult) {
                    switch (i10) {
                        case 0:
                            g.a((String) string, (rb.b) bVar, businessResult);
                            break;
                        default:
                            com.aliexpress.module.cart.biz.components.uni_productitem.a.c.a((com.aliexpress.module.cart.widget.h) string, (PriceReductionDialog) bVar, businessResult);
                            break;
                    }
                }
            });
        }
    }

    public final void h(p pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "135942356")) {
            iSurgeon.surgeon$dispatch("135942356", new Object[]{this, pVar});
        } else {
            pVar.h();
        }
    }

    public final void i(@Nullable AHERootView aHERootView) {
        Object tag;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1878763791")) {
            iSurgeon.surgeon$dispatch("-1878763791", new Object[]{this, aHERootView});
            return;
        }
        if (aHERootView == null || (tag = aHERootView.getTag(2131365169)) == null) {
            return;
        }
        try {
            if (tag instanceof com.alibaba.aliexpress.android.search.core.ahe.holder.e) {
                ((com.alibaba.aliexpress.android.search.core.ahe.holder.e) tag).c();
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Result.box-impl(obj);
    }

    public final void j(@NotNull rb.b bVar) {
        Object tag;
        BaseAHEViewHolder baseAHEViewHolder;
        w8.a<?> aVarK0;
        w9.b searchResult;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1993292252")) {
            iSurgeon.surgeon$dispatch("1993292252", new Object[]{this, bVar});
            return;
        }
        rb.a aVarR = r(bVar);
        JSONObject jSONObjectB = aVarR.b();
        View viewD = aVarR.d();
        if (viewD == null || (tag = viewD.getTag(2131365169)) == null || !(tag instanceof BaseAHEViewHolder) || (aVarK0 = (baseAHEViewHolder = (BaseAHEViewHolder) tag).k0()) == null || (searchResult = aVarK0.getSearchResult()) == null || !(searchResult instanceof ia.d) || searchResult.getBizType() == null || !kotlin.jvm.internal.i.a(searchResult.getBizType(), "appJustForYouNew")) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        if (jSONObjectB.getString("bizArgs") != null) {
            sb2.append("utlogMap=");
            sb2.append(jSONObjectB.getString("bizArgs"));
        }
        if (jSONObjectB.getString("itemFeature") != null) {
            sb2.append(",jarvisMap=");
            sb2.append(jSONObjectB.getString("itemFeature"));
        }
        if (sb2.length() > 0) {
            if (bVar.c().a0() instanceof qb.a) {
                r0 r0VarA0 = bVar.c().a0();
                kotlin.jvm.internal.i.d(r0VarA0, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.ahe.AHESearchUserContext");
                kv1.l<rb.d, l> lVarB = ((qb.a) r0VarA0).b();
                if (lVarB != null) {
                    String string = sb2.toString();
                    kotlin.jvm.internal.i.e(string, "stringBuilder.toString()");
                    lVarB.invoke(new rb.d(SearchEventType.RCMD_HOME_TAP_JARVIS, null, null, new Object[]{string, aVarR.c(), Integer.valueOf(baseAHEViewHolder.getSectionPosition())}, 6));
                }
            }
            xa.d.c(aVarR.a(), aVarR.c(), sb2.toString());
        }
    }

    public final HashMap<String, String> k(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1305629260")) {
            return (HashMap) iSurgeon.surgeon$dispatch("1305629260", new Object[]{this, jSONObject});
        }
        HashMap<String, String> map = new HashMap<>();
        if (jSONObject != null) {
            for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
                String key = entry.getKey();
                kotlin.jvm.internal.i.e(key, "it.key");
                map.put(key, entry.getValue().toString());
            }
        }
        return map;
    }

    public final void l(@NotNull rb.b bVar) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "452357285")) {
            iSurgeon.surgeon$dispatch("452357285", new Object[]{this, bVar});
            return;
        }
        JSONObject jSONObjectA = bVar.a();
        AHERootView aHERootViewT = bVar.c().T();
        String string = jSONObjectA != null ? jSONObjectA.getString("appId") : null;
        String strValueOf = String.valueOf(wa0.b.b());
        Context context = aHERootViewT != null ? aHERootViewT.getContext() : null;
        if (context == null || jSONObjectA == null || (jSONObject = jSONObjectA.getJSONObject("extInfo")) == null) {
            return;
        }
        jSONObject.put("appVersion", strValueOf);
        jSONObject.put("appScene", "Android");
        NegativeFeedBackManager.b().a(new b(aHERootViewT, bVar, context), context, jSONObject.toJSONString(), string);
    }

    public final void m(@NotNull rb.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1018986103")) {
            iSurgeon.surgeon$dispatch("-1018986103", new Object[]{this, bVar});
            return;
        }
        JSONObject jSONObjectA = bVar.a();
        AHERootView aHERootViewT = bVar.c().T();
        JSONObject jSONObjectB = com.alibaba.aliexpress.android.search.core.pop.feedback.a.f7122a.b();
        if (jSONObjectB != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putAll(jSONObjectB);
            jSONObject.put("feedback_type", (Object) (jSONObjectA != null ? jSONObjectA.getString("feedbackType") : null));
            jSONObject.put("product_id", (Object) (jSONObjectA != null ? jSONObjectA.getString("productId") : null));
            jSONObject.put("product_type", (Object) (jSONObjectA != null ? jSONObjectA.getString("productType") : null));
            String string = jSONObject.getString("appId");
            if (string == null) {
                return;
            }
            NegativeFeedBackManager.b().a(new c(aHERootViewT, bVar), aHERootViewT != null ? aHERootViewT.getContext() : null, jSONObject.toJSONString(), string);
        }
    }

    public final void n(@Nullable AHERootView aHERootView, @Nullable JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1701575012")) {
            iSurgeon.surgeon$dispatch("1701575012", new Object[]{this, aHERootView, jSONObject, str});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putSerializable("imageSearchSimilarObject", jSONObject);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Nav.d(aHERootView != null ? aHERootView.getContext() : null).C(bundle).z(str);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void o(@NotNull rb.b bVar, @Nullable AHERootView aHERootView, @Nullable String str, @NotNull String str2) {
        Object tag;
        Object obj;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1984419449")) {
            iSurgeon.surgeon$dispatch("-1984419449", new Object[]{this, bVar, aHERootView, str, str2});
            return;
        }
        if (aHERootView == null || (tag = aHERootView.getTag(2131365169)) == null || !(tag instanceof BaseAHEViewHolder)) {
            return;
        }
        AbstractANCViewHolder abstractANCViewHolder = (BaseAHEViewHolder) tag;
        w8.a<?> aVarK0 = abstractANCViewHolder.k0();
        w9.b searchResult = aVarK0 != null ? aVarK0.getSearchResult() : null;
        if (searchResult instanceof ia.d) {
            ia.d dVar = (ia.d) searchResult;
            if (!q.c(str) && !q.c(str2)) {
                ke.g.h(dVar.g(), str, str2);
            }
            if (bVar.c().a0() instanceof qb.a) {
                r0 r0VarA0 = bVar.c().a0();
                kotlin.jvm.internal.i.d(r0VarA0, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.ahe.AHESearchUserContext");
                kv1.l<rb.d, l> lVarB = ((qb.a) r0VarA0).b();
                if (lVarB != null) {
                    lVarB.invoke(new rb.d(SearchEventType.RCMD_HOME_CLICK_JARVIS, null, null, new Object[0], 6));
                }
            }
            AHEListBean aHEListBeanD0 = abstractANCViewHolder.d0();
            if (aHEListBeanD0 == null || x.c(aHEListBeanD0.getProductId())) {
                return;
            }
            JSONObject p4pObj = aHEListBeanD0.getP4pObj();
            if (p4pObj != null && (string = p4pObj.getString("clickUrl")) != null) {
                ma.b.b(string);
            }
            if (x.f(dVar.d())) {
                String string2 = aHEListBeanD0.getModel().getString("trace");
                if (string2 != null && (obj = JSON.parse(string2)) != null) {
                    JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                    if (jSONObject != null) {
                        Objects.toString(jSONObject.get("all"));
                    }
                }
                HashMap<String, String> mapB = dVar.b();
                AHEListBean aHEListBeanD1 = abstractANCViewHolder.d0();
                if (aHEListBeanD1 != null) {
                    aHEListBeanD1.setItemId(aHEListBeanD0.getModel().getString("productId"));
                }
                bb.b bVar2 = new bb.b(abstractANCViewHolder.itemView.getWidth(), abstractANCViewHolder.itemView.getHeight());
                bb.d.a aVar = new bb.d.a(new WeakReference(tag), new WeakReference(abstractANCViewHolder.d0()));
                if (bVar.c().a0() instanceof qb.a) {
                    r0 r0VarA1 = bVar.c().a0();
                    kotlin.jvm.internal.i.d(r0VarA1, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.ahe.AHESearchUserContext");
                    kv1.l<rb.d, l> lVarB2 = ((qb.a) r0VarA1).b();
                    if (lVarB2 != null) {
                        lVarB2.invoke(new rb.d(SearchEventType.RCMD_CLICK_WIND, aVar, null, new Object[]{bVar2, aHEListBeanD0, Integer.valueOf(abstractANCViewHolder.getSectionPosition()), dVar.getBizType(), mapB, aHEListBeanD0.getModel().getJSONObject("jarvisItemInfo")}, 4));
                    }
                }
            }
        }
    }

    public final void p(@Nullable AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1498806702")) {
            iSurgeon.surgeon$dispatch("1498806702", new Object[]{this, aHERootView});
            return;
        }
        Object tag = aHERootView != null ? aHERootView.getTag(2131365169) : null;
        if (tag instanceof BaseAHEViewHolder) {
            try {
                AHEListBean aHEListBeanD0 = ((BaseAHEViewHolder) tag).d0();
                JSONObject model = aHEListBeanD0 != null ? aHEListBeanD0.getModel() : null;
                JSONObject jSONObject = model != null ? model.getJSONObject("p4p") : null;
                String string = jSONObject != null ? jSONObject.getString("clickUrl") : null;
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                ma.b.b(string);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public final void q(@Nullable AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1200544890")) {
            iSurgeon.surgeon$dispatch("-1200544890", new Object[]{this, aHERootView});
            return;
        }
        Object tag = aHERootView != null ? aHERootView.getTag(2131365169) : null;
        if (tag instanceof BaseAHEViewHolder) {
            try {
                AHEListBean aHEListBeanD0 = ((BaseAHEViewHolder) tag).d0();
                JSONObject model = aHEListBeanD0 != null ? aHEListBeanD0.getModel() : null;
                JSONObject jSONObject = model != null ? model.getJSONObject("allPlatformInfo") : null;
                String string = jSONObject != null ? jSONObject.getString("clickUrl") : null;
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                ma.b.c(string);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public final rb.a r(rb.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140571637")) {
            return (rb.a) iSurgeon.surgeon$dispatch("2140571637", new Object[]{this, bVar});
        }
        AHERootView aHERootViewT = bVar.c().T();
        JSONObject jSONObjectA = bVar.a();
        if (jSONObjectA == null) {
            jSONObjectA = new JSONObject();
        }
        String string = jSONObjectA.getString("scene");
        String str = string == null ? CodeInputView.EMPTY_TEXT : string;
        String string2 = jSONObjectA.getString("actionName");
        String str2 = string2 == null ? CodeInputView.EMPTY_TEXT : string2;
        String string3 = jSONObjectA.getString("x");
        String str3 = string3 == null ? CodeInputView.EMPTY_TEXT : string3;
        String string4 = jSONObjectA.getString("bizId");
        String str4 = string4 == null ? CodeInputView.EMPTY_TEXT : string4;
        JSONObject jSONObject = jSONObjectA.getJSONObject("bizArgs");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return new rb.a(aHERootViewT, str, str2, str3, str4, jSONObject);
    }

    public final void s(@NotNull rb.b bVar) {
        JSONObject jSONObjectA;
        w8.a<?> aVarJ0;
        String string;
        String str;
        char c10;
        char c11;
        Map jSONObject;
        String string2;
        Object obj;
        JSONObject jSONObject2;
        String string3;
        String string4;
        String string5;
        JSONObject jSONObject3;
        String string6;
        w9.b searchResult;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "556841249")) {
            iSurgeon.surgeon$dispatch("556841249", new Object[]{this, bVar});
            return;
        }
        Context contextQ = bVar.c().q();
        if ((contextQ instanceof FragmentActivity) && (jSONObjectA = bVar.a()) != null) {
            JSONObject jSONObject4 = jSONObjectA.getJSONObject("descriptionUtLogMap");
            String string7 = jSONObject4 != null ? jSONObject4.getString("query") : null;
            AHERootView aHERootViewT = bVar.c().T();
            if (aHERootViewT != null) {
                Object tag = aHERootViewT.getTag(2131365169);
                BaseAHEViewHolder baseAHEViewHolder = tag instanceof BaseAHEViewHolder ? (BaseAHEViewHolder) tag : null;
                if (baseAHEViewHolder == null || (aVarJ0 = baseAHEViewHolder.j0()) == null) {
                    return;
                }
                String str2 = jSONObjectA.getJSONObject("p4p") != null ? "ad" : "item";
                String string8 = jSONObjectA.getString("isGem");
                if ("item".equals(str2) && "true".equals(string8)) {
                    str2 = "gem_item";
                }
                String str3 = str2;
                if (za.a.f17434a.k()) {
                    string = jSONObjectA.getString("redirectedId");
                    if (string == null || string.length() == 0) {
                        string = jSONObjectA.getString("productId");
                        kotlin.jvm.internal.i.e(string, "{\n                itemIn…productId\")\n            }");
                    }
                } else {
                    string = jSONObjectA.getString("productId");
                    kotlin.jvm.internal.i.e(string, "itemInfo.getString(\"productId\")");
                }
                w8.a<?> aVarK0 = baseAHEViewHolder.k0();
                y9.b<?> dataSource = (aVarK0 == null || (searchResult = aVarK0.getSearchResult()) == null) ? null : searchResult.getDataSource();
                if (dataSource != null) {
                    c10 = 0;
                    String strK = dataSource.k(SearchPageParams.KEY_QUERY);
                    JSONObject jSONObject5 = jSONObjectA.getJSONObject("trace");
                    y9.b<?> bVar2 = dataSource;
                    ke.f fVarS = bVar2.s();
                    long sectionPosition = baseAHEViewHolder.getSectionPosition();
                    AHEListBean aHEListBeanN0 = aVarJ0.N0();
                    int pageNo = aHEListBeanN0 != null ? aHEListBeanN0.getPageNo() : 0;
                    String string9 = jSONObjectA.getString("productId");
                    int iR = bVar2.r();
                    c11 = 1;
                    StringBuilder sb2 = new StringBuilder(CodeInputView.EMPTY_TEXT);
                    AHEListBean aHEListBeanN1 = aVarJ0.N0();
                    sb2.append(aHEListBeanN1 != null ? Integer.valueOf(aHEListBeanN1.getPagePos()) : null);
                    str = "productId";
                    UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(JSON.toJSONString(xa.g.a(jSONObject5, fVarS, sectionPosition, pageNo, string9, iR, sb2.toString(), strK, str3, jSONObjectA.getJSONObject("descriptionUtLogMap"))));
                } else {
                    str = "productId";
                    c10 = 0;
                    c11 = 1;
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1595188734")) {
                    Object[] objArr = new Object[2];
                    objArr[c10] = this;
                    objArr[c11] = jSONObjectA;
                    string2 = (String) iSurgeon2.surgeon$dispatch("1595188734", objArr);
                } else {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1866202383")) {
                        Object[] objArr2 = new Object[2];
                        objArr2[c10] = this;
                        objArr2[c11] = jSONObjectA;
                        jSONObject = (Map) iSurgeon3.surgeon$dispatch("-1866202383", objArr2);
                    } else {
                        jSONObject = !jSONObjectA.containsKey(r15) ? null : jSONObjectA.getJSONObject(r15);
                    }
                    string2 = (jSONObject == null || (obj = jSONObject.get("detailPage")) == null) ? CodeInputView.EMPTY_TEXT : obj.toString();
                }
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-193830218")) {
                    Object[] objArr3 = new Object[2];
                    objArr3[c10] = this;
                    objArr3[c11] = jSONObjectA;
                    jSONObject2 = (JSONObject) iSurgeon4.surgeon$dispatch("-193830218", objArr3);
                } else {
                    JSONObject jSONObject6 = jSONObjectA.getJSONObject("trace");
                    jSONObject2 = jSONObject6 != null ? jSONObject6.getJSONObject("pdpParams") : null;
                }
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-561782625")) {
                    Object[] objArr4 = new Object[2];
                    objArr4[c10] = this;
                    objArr4[c11] = jSONObjectA;
                    string3 = (String) iSurgeon5.surgeon$dispatch("-561782625", objArr4);
                } else {
                    Object obj2 = jSONObjectA.get("skuId");
                    string3 = obj2 != null ? obj2.toString() : null;
                }
                Bundle bundle = new Bundle();
                bundle.putString("source", "search");
                bundle.putBoolean("turnOnDetailCache", true);
                if (string7 != null) {
                    bundle.putString("queryKeywords", string7);
                }
                bundle.putString(str, string);
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-1488248527")) {
                    Object[] objArr5 = new Object[2];
                    objArr5[c10] = this;
                    objArr5[1] = jSONObjectA;
                    string4 = (String) iSurgeon6.surgeon$dispatch("-1488248527", objArr5);
                } else {
                    JSONObject jSONObject7 = jSONObjectA.getJSONObject(ProductTag.TAG_IMAGE);
                    string4 = jSONObject7 != null ? jSONObject7.getString("imgUrl") : null;
                }
                bundle.putString("productDetail_image_url", string4);
                String string10 = jSONObjectA.getString("spm");
                if (string10 != null) {
                    bundle.putString("spm", string10);
                }
                if (!xa.g.f()) {
                    bundle.putLong("clickTimeGap", System.currentTimeMillis() - Long.MIN_VALUE);
                }
                if (string2.length() < 131072) {
                    bundle.putString("detail.trace.page", string2);
                }
                if (jSONObjectA.get("union") != null) {
                    string5 = "https://m.aliexpress.com/app/aff_product_detail.html";
                } else {
                    Object[] objArr6 = new Object[1];
                    objArr6[c10] = string;
                    string5 = MessageFormat.format("https://m.aliexpress.com/s/item/{0}.html", objArr6);
                }
                if (jSONObject2 != null) {
                    Uri.Builder builderBuildUpon = Uri.parse(string5).buildUpon();
                    for (String str4 : jSONObject2.keySet()) {
                        if (jSONObject2.getString(str4) != null) {
                            builderBuildUpon.appendQueryParameter(str4, Uri.encode(jSONObject2.getString(str4)));
                        }
                    }
                    if (string3 != null) {
                        builderBuildUpon.appendQueryParameter("preselectSkuId", string3);
                    }
                    string5 = builderBuildUpon.toString();
                }
                f.a(contextQ, bundle, string5);
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-1940044229")) {
                    Object[] objArr7 = new Object[2];
                    objArr7[c10] = this;
                    objArr7[1] = jSONObjectA;
                    string6 = (String) iSurgeon7.surgeon$dispatch("-1940044229", objArr7);
                } else {
                    string6 = (jSONObjectA.containsKey("p4p") && (jSONObject3 = jSONObjectA.getJSONObject("p4p")) != null) ? jSONObject3.getString("clickUrl") : null;
                }
                if (string6 != null) {
                    ma.b.b(string6);
                }
            }
        }
    }

    public final void t(@NotNull rb.b bVar) {
        Object tag;
        ViewGroup viewGroupD;
        Object tag2;
        AHEListBean aHEListBeanD0;
        JSONObject mStorage;
        AHEListBean aHEListBeanD1;
        JSONObject mStorage2;
        AHEngine aHEngineE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "445829443")) {
            iSurgeon.surgeon$dispatch("445829443", new Object[]{this, bVar});
            return;
        }
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode = bVar.c().b0().queryRootWidgetNode();
        JSONObject jSONObjectA = bVar.a();
        if (aHEWidgetNodeQueryRootWidgetNode == null || jSONObjectA == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "797443466")) {
            iSurgeon2.surgeon$dispatch("797443466", new Object[]{this, bVar});
        } else {
            AHERootView aHERootViewT = bVar.c().T();
            if (aHERootViewT != null) {
                JSONObject jSONObjectA2 = bVar.a();
                JSONObject jSONObject = jSONObjectA2 != null ? jSONObjectA2.getJSONObject("storage") : null;
                if (jSONObject != null && (tag = aHERootViewT.getTag(2131365169)) != null) {
                    if ((tag instanceof BaseAHEViewHolder) && (aHEListBeanD1 = ((BaseAHEViewHolder) tag).d0()) != null && (mStorage2 = aHEListBeanD1.getMStorage()) != null) {
                        mStorage2.putAll(jSONObject);
                    }
                    if ((tag instanceof com.alibaba.aliexpress.android.search.core.ahe.holder.e) && (viewGroupD = ((com.alibaba.aliexpress.android.search.core.ahe.holder.e) tag).d()) != null && (tag2 = viewGroupD.getTag(2131365169)) != null && (tag2 instanceof BaseAHEViewHolder) && (aHEListBeanD0 = ((BaseAHEViewHolder) tag2).d0()) != null && (mStorage = aHEListBeanD0.getMStorage()) != null) {
                        mStorage.putAll(jSONObject);
                    }
                }
            }
        }
        AHEWidgetRefreshOption aHEWidgetRefreshOptionA = new AHEWidgetRefreshOption.a().c().b().a();
        JSONObject jSONObjectT = bVar.c().t();
        if (jSONObjectT != null) {
            for (String str : jSONObjectT.keySet()) {
                jSONObjectT.put(str, jSONObjectA.get(str));
            }
            com.ahe.android.hybridengine.g gVarV = bVar.c().v();
            if (gVarV == null || (aHEngineE = gVarV.e()) == null) {
                return;
            }
            aHEngineE.Q(aHEWidgetNodeQueryRootWidgetNode, aHEWidgetRefreshOptionA);
        }
    }

    public final void u(rb.b bVar) {
        AHEngine aHEngineE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1571284776")) {
            iSurgeon.surgeon$dispatch("1571284776", new Object[]{this, bVar});
            return;
        }
        AHERuntimeContext aHERuntimeContextC = bVar.c();
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode = bVar.c().b0().queryRootWidgetNode();
        AHEWidgetRefreshOption aHEWidgetRefreshOptionA = new AHEWidgetRefreshOption.a().c().b().a();
        com.ahe.android.hybridengine.g gVarV = aHERuntimeContextC.v();
        if (gVarV == null || (aHEngineE = gVarV.e()) == null) {
            return;
        }
        aHEngineE.Q(aHEWidgetNodeQueryRootWidgetNode, aHEWidgetRefreshOptionA);
    }

    public final void v(@Nullable AHERootView aHERootView, @Nullable String str) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "197733507")) {
            iSurgeon.surgeon$dispatch("197733507", new Object[]{this, aHERootView, str});
            return;
        }
        Object tag = aHERootView != null ? aHERootView.getTag(2131365169) : null;
        final p pVar = tag instanceof p ? (p) tag : null;
        if (pVar == null) {
            return;
        }
        if (!str.equals("true")) {
            h(pVar);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-115830541")) {
            iSurgeon2.surgeon$dispatch("-115830541", new Object[]{this, pVar});
            return;
        }
        final ViewGroup viewGroupI = pVar.i();
        if (viewGroupI == null) {
            h(pVar);
            return;
        }
        try {
            viewGroupI.setCameraDistance(12000 * viewGroupI.getResources().getDisplayMetrics().density);
            viewGroupI.animate().rotationY(90.0f).setDuration(300L).setStartDelay(200L).withEndAction(new Runnable() { // from class: a9.b
                @Override // java.lang.Runnable
                public final void run() {
                    Object obj = viewGroupI;
                    Object obj2 = pVar;
                    switch (i10) {
                        case 0:
                            g.b((p) obj2, (ViewGroup) obj);
                            break;
                        case 1:
                            PromotionComponent.PromotionVH.X((PromotionComponent.PromotionVH) obj2, (PromotionFloorViewModel) obj);
                            break;
                        case 2:
                            com.facebook.login.j jVar = (com.facebook.login.j) obj2;
                            Bundle bundle = (Bundle) obj;
                            if (!dh1.a.b(com.facebook.login.j.class)) {
                                try {
                                    kotlin.jvm.internal.i.f(jVar, "this$0");
                                    kotlin.jvm.internal.i.f(bundle, "$bundle");
                                    jVar.b.a(bundle, "fb_mobile_login_heartbeat");
                                } catch (Throwable th2) {
                                    dh1.a.a(com.facebook.login.j.class, th2);
                                    return;
                                }
                                break;
                            }
                            break;
                        case 3:
                            FirebaseMessaging.a((FirebaseMessaging) obj2, (xi1.h) obj);
                            break;
                        case 4:
                            pr0.a.d((pr0.a) obj2, (DAGTaskChain) obj);
                            break;
                        case 5:
                            RemoteJarvisDataSource.f((JarvisRequestUseCase.executeRequest.1) obj2, (Triple) obj);
                            break;
                        case 6:
                            up0.l.a((List) obj2, (up0.l) obj);
                            break;
                        default:
                            String str2 = (String) obj;
                            kotlin.jvm.internal.i.f(str2, "$buttonText");
                            HashSet hashSet = wg1.h.e;
                            wg1.h.a.c((String) obj2, str2, new float[0]);
                            break;
                    }
                }
            });
        } catch (Exception e10) {
            h(pVar);
            com.aliexpress.service.utils.l.a("AHEEventBridge", "Flip Animation Error", new Object[]{e10.toString()});
        }
    }

    public final void w(@Nullable AHERootView aHERootView, @Nullable JSONObject jSONObject) {
        Object tag;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575375006")) {
            iSurgeon.surgeon$dispatch("-1575375006", new Object[]{this, aHERootView, jSONObject});
            return;
        }
        if (aHERootView == null || (tag = aHERootView.getTag(2131365169)) == null) {
            return;
        }
        try {
            if (tag instanceof BaseAHEViewHolder) {
                ((BaseAHEViewHolder) tag).T(jSONObject);
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Result.box-impl(obj);
    }

    public final void x(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1861564639")) {
            iSurgeon.surgeon$dispatch("-1861564639", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        try {
            Activity activityF = kb0.a.c().f();
            if (activityF == null) {
                return;
            }
            Intent intent = new Intent(activityF, (Class<?>) DSAPopupActivityV2.class);
            intent.putExtra("dsaData", jSONObject.toJSONString());
            activityF.startActivity(intent);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void y(@NotNull rb.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1062619592")) {
            iSurgeon.surgeon$dispatch("1062619592", new Object[]{this, bVar});
            return;
        }
        rb.a aVarR = r(bVar);
        if (kotlin.jvm.internal.i.a(aVarR.e(), "appJustForYouNew")) {
            StringBuilder sb2 = new StringBuilder();
            if (aVarR.b().getString("bizArgs") != null) {
                sb2.append("utlogMap=");
                sb2.append(aVarR.b().getString("bizArgs"));
            }
            if (aVarR.b().getString("itemFeature") != null) {
                sb2.append(",jarvisMap=");
                sb2.append(aVarR.b().getString("itemFeature"));
            }
            if (sb2.length() > 0) {
                xa.d.g("Page_Home", aVarR.a(), aVarR.c(), sb2.toString());
            }
        }
    }

    public final void z(@NotNull rb.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1923719122")) {
            iSurgeon.surgeon$dispatch("1923719122", new Object[]{this, bVar});
            return;
        }
        rb.a aVarR = r(bVar);
        if (kotlin.jvm.internal.i.a(aVarR.e(), "appJustForYouNew")) {
            StringBuilder sb2 = new StringBuilder();
            if (aVarR.b().getString("bizArgs") != null) {
                sb2.append("utlogMap=");
                sb2.append(aVarR.b().getString("bizArgs"));
            }
            if (aVarR.b().getString("itemFeature") != null) {
                sb2.append(",jarvisMap=");
                sb2.append(aVarR.b().getString("itemFeature"));
            }
            if (sb2.length() > 0) {
                xa.d.h(aVarR.a(), aVarR.c(), sb2.toString());
            }
        }
    }
}
