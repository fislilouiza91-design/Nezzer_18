package com.aliexpress.android.moduleaisku.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.data.bottombar.AISkuBottomBarButtons;
import com.aliexpress.android.moduleaisku.data.bottombar.AISkuBottomBarRight;
import com.aliexpress.android.moduleaisku.data.p000repo.AISkuRepoImpl;
import com.aliexpress.android.moduleaisku.legacy.detail.data.kerneldata.GalaxyAmount;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxySKUPrice;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.dto.GalaxySkuPath;
import com.aliexpress.android.moduleaisku.repo.AISkuLinkParamsStub;
import com.aliexpress.android.moduleaisku.ui.picview.AISkuNewPicViewFragment;
import com.aliexpress.android.moduleaisku.usecase.AISkuSelectHelper;
import com.aliexpress.android.moduleaisku.usecase.p001bottombar.AISkuAddToShopcartResultPdpExtend;
import com.aliexpress.android.moduleaisku.usecase.p001bottombar.AISkuBottomBarRepo;
import com.aliexpress.android.moduleaisku.util.AISkuLocalSyncTrackInfo;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.module.navigation.ahe.ANCTeslaFragment;
import com.aliexpress.module.product.service.pojo.BottomBarBtnInfo;
import com.aliexpress.module.product.service.pojo.CalculateFreightResult;
import com.aliexpress.module.product.service.pojo.ProductUltronDetail;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel;
import com.aliexpress.w.library.page.kyc.WalletKYCActivity;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuPanelViewModel extends androidx.lifecycle.v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LiveData<List<AHETemplateItem>> A;

    @NotNull
    public final androidx.lifecycle.e0<Boolean> A1;

    @NotNull
    public final androidx.lifecycle.d0 B;

    @NotNull
    public final n2<List<String>> B1;

    @NotNull
    public final androidx.lifecycle.e0<com.alibaba.arch.lifecycle.b<kotlin.l>> C;

    @Nullable
    public GalaxySKUInfo C0;

    @NotNull
    public final androidx.lifecycle.d0<Boolean> C1;

    @NotNull
    public final androidx.lifecycle.e0<com.alibaba.arch.lifecycle.b<Set<String>>> D;

    @Nullable
    public JSONObject D1;

    @NotNull
    public final LinkedHashSet<String> E;
    public int E1;

    @NotNull
    public final LinkedHashSet F;

    @NotNull
    public final androidx.lifecycle.e0<JSONObject> F1;

    @NotNull
    public final LinkedHashSet G;

    @NotNull
    public final androidx.lifecycle.e0<Boolean> G1;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w H;

    @NotNull
    public final androidx.lifecycle.e0<Boolean> H1;

    @Nullable
    public String I;

    @NotNull
    public final androidx.lifecycle.e0<Boolean> I1;

    @Nullable
    public String J;

    @NotNull
    public final androidx.lifecycle.d0<SelectedShippingInfo> K;

    @NotNull
    public final androidx.lifecycle.d0<List<SelectedShippingInfo>> L;

    @NotNull
    public final androidx.lifecycle.d0<CalculateFreightResult.FreightItem> M;

    @NotNull
    public final androidx.lifecycle.d0 N;

    @NotNull
    public final kotlin.e O;

    @NotNull
    public final androidx.lifecycle.e0<List<GalaxyProductDetail.GalaxySkuProperty>> P;

    @NotNull
    public final androidx.lifecycle.e0<List<GalaxySKUPrice>> Q;

    @NotNull
    public final androidx.lifecycle.d0<List<GalaxySkuPath>> R;

    @NotNull
    public final androidx.lifecycle.e0<String> R0;

    @NotNull
    public final androidx.lifecycle.d0<JSONObject> S;

    @NotNull
    public final androidx.lifecycle.d0<GalaxySKUPropertyValue[]> S0;

    @NotNull
    public final androidx.lifecycle.d0<JSONObject> T;

    @NotNull
    public final androidx.lifecycle.d0 T0;

    @NotNull
    public final androidx.lifecycle.d0 U0;

    @NotNull
    public final androidx.lifecycle.d0<String> V;

    @NotNull
    public final androidx.lifecycle.d0<String> V0;

    @NotNull
    public final androidx.lifecycle.d0<JSONObject> W;

    @NotNull
    public final androidx.lifecycle.d0 W0;

    @NotNull
    public final androidx.lifecycle.d0 X;

    @NotNull
    public final androidx.lifecycle.e0<Boolean> X0;

    @NotNull
    public final androidx.lifecycle.d0 Y;

    @NotNull
    public final androidx.lifecycle.e0<Pair<Boolean, Long>> Y0;

    @Nullable
    public String Z;

    @NotNull
    public final androidx.lifecycle.e0 Z0;

    @NotNull
    public final i70.c.a a;

    @NotNull
    public final androidx.lifecycle.d0<JSONObject> a1;

    @Nullable
    public final AISkuRepoImpl b;

    @NotNull
    public final androidx.lifecycle.d0 b1;

    @Nullable
    public final i70.g c;

    @Nullable
    public GalaxySKUPropertyValue[] c0;

    @NotNull
    public final androidx.lifecycle.e0<String> c1;

    @NotNull
    public final kotlin.e d;

    @Nullable
    public String d1;

    @NotNull
    public final kotlin.e e;

    @Nullable
    public String e1;

    @NotNull
    public final kotlin.e f;

    @NotNull
    public final n2<Boolean> f1;

    @NotNull
    public final kotlin.e g;

    @NotNull
    public final androidx.lifecycle.d0 g1;

    @NotNull
    public final kotlin.e h;

    @NotNull
    public final androidx.lifecycle.d0 h1;

    @NotNull
    public final androidx.lifecycle.e0<JSONObject> i;

    @NotNull
    public final androidx.lifecycle.d0 i1;

    @NotNull
    public final androidx.lifecycle.e0<com.alibaba.arch.h> j;

    @NotNull
    public final androidx.lifecycle.d0<Integer> j1;

    @NotNull
    public final androidx.lifecycle.e0<com.alibaba.arch.h> k;

    @NotNull
    public final androidx.lifecycle.d0 k1;

    @NotNull
    public final androidx.lifecycle.e0<Boolean> l;

    @NotNull
    public final androidx.lifecycle.d0 l1;

    @NotNull
    public final String m;

    @NotNull
    public final androidx.lifecycle.d0 m1;

    @NotNull
    public final androidx.lifecycle.d0<String> n;

    @NotNull
    public final androidx.lifecycle.d0 n1;

    @NotNull
    public final kotlin.e o;

    @NotNull
    public final androidx.lifecycle.d0 o1;

    @NotNull
    public final kotlin.e p;

    @NotNull
    public final androidx.lifecycle.d0 p1;

    @Nullable
    public JSONObject q;

    @NotNull
    public final androidx.lifecycle.d0 q1;

    @Nullable
    public String r;

    @NotNull
    public final androidx.lifecycle.e0<String> r1;

    @NotNull
    public final androidx.lifecycle.e0<JSONObject> s;

    @NotNull
    public final androidx.lifecycle.d0<com.alibaba.arch.i<Boolean>> s1;

    @NotNull
    public final androidx.lifecycle.e0<JSONObject> t;

    @NotNull
    public final androidx.lifecycle.d0 t1;
    public boolean u;

    @NotNull
    public final androidx.lifecycle.d0<com.alibaba.arch.i<AISkuAddToShopcartResultPdpExtend>> u1;

    @NotNull
    public final androidx.lifecycle.e0<Integer> v;

    @NotNull
    public final androidx.lifecycle.e0<String> v1;

    @NotNull
    public final androidx.lifecycle.e0<Boolean> w;

    @NotNull
    public final androidx.lifecycle.d0<com.alibaba.arch.i<JSONObject>> w1;

    @NotNull
    public final androidx.lifecycle.e0<String> x;

    @NotNull
    public final androidx.lifecycle.e0<String> x1;

    @NotNull
    public final androidx.lifecycle.d0<i70.a> y;

    @NotNull
    public final androidx.lifecycle.d0<String> y1;

    @Nullable
    public String z;

    @NotNull
    public final androidx.lifecycle.d0<Boolean> z1;

    public static final class a<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final a a = new a();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1971112085")) {
                iSurgeon.surgeon$dispatch("1971112085", new Object[]{this, t});
            }
        }
    }

    public static final class a0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final a0 a = new a0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "106424335")) {
                iSurgeon.surgeon$dispatch("106424335", new Object[]{this, t});
            }
        }
    }

    public static final class b<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final b a = new b();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-212564842")) {
                iSurgeon.surgeon$dispatch("-212564842", new Object[]{this, t});
            }
        }
    }

    public static final class b0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final b0 a = new b0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2077252592")) {
                iSurgeon.surgeon$dispatch("-2077252592", new Object[]{this, t});
            }
        }
    }

    public static final class c<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final c a = new c();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1898725527")) {
                iSurgeon.surgeon$dispatch("1898725527", new Object[]{this, t});
            }
        }
    }

    public static final class c0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final c0 a = new c0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "34037777")) {
                iSurgeon.surgeon$dispatch("34037777", new Object[]{this, t});
            }
        }
    }

    public static final class d<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final d a = new d();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-284951400")) {
                iSurgeon.surgeon$dispatch("-284951400", new Object[]{this, t});
            }
        }
    }

    public static final class d0<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final d0 a = new d0();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1799149521")) {
                iSurgeon.surgeon$dispatch("1799149521", new Object[]{this, t});
            }
        }
    }

    public static final class e<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final e a = new e();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1586232466")) {
                iSurgeon.surgeon$dispatch("-1586232466", new Object[]{this, t});
            }
        }
    }

    public static final class f<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final f a = new f();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "525057903")) {
                iSurgeon.surgeon$dispatch("525057903", new Object[]{this, t});
            }
        }
    }

    public static final class g<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final g a = new g();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "794463497")) {
                iSurgeon.surgeon$dispatch("794463497", new Object[]{this, t});
            }
        }
    }

    public static final class h<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final h a = new h();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-989478227")) {
                iSurgeon.surgeon$dispatch("-989478227", new Object[]{this, t});
            }
        }
    }

    public static final class i<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final i a = new i();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1121812142")) {
                iSurgeon.surgeon$dispatch("1121812142", new Object[]{this, t});
            }
        }
    }

    public static final class j<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final j a = new j();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1061864785")) {
                iSurgeon.surgeon$dispatch("-1061864785", new Object[]{this, t});
            }
        }
    }

    public static final class k<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final k a = new k();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1049425584")) {
                iSurgeon.surgeon$dispatch("1049425584", new Object[]{this, t});
            }
        }
    }

    public static final class l<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final l a = new l();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1134251343")) {
                iSurgeon.surgeon$dispatch("-1134251343", new Object[]{this, t});
            }
        }
    }

    public static final class m<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final m a = new m();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "977039026")) {
                iSurgeon.surgeon$dispatch("977039026", new Object[]{this, t});
            }
        }
    }

    public static final class n<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final n a = new n();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1206637901")) {
                iSurgeon.surgeon$dispatch("-1206637901", new Object[]{this, t});
            }
        }
    }

    public static final class o<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final o a = new o();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "904652468")) {
                iSurgeon.surgeon$dispatch("904652468", new Object[]{this, t});
            }
        }
    }

    public static final class p<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final p a = new p();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1243288713")) {
                iSurgeon.surgeon$dispatch("1243288713", new Object[]{this, t});
            }
        }
    }

    public static final class q<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final q a = new q();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1381934799")) {
                iSurgeon.surgeon$dispatch("1381934799", new Object[]{this, t});
            }
        }
    }

    public static final class r<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final r a = new r();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2093821256")) {
                iSurgeon.surgeon$dispatch("2093821256", new Object[]{this, t});
            }
        }
    }

    public static final class s<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final s a = new s();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-89855671")) {
                iSurgeon.surgeon$dispatch("-89855671", new Object[]{this, t});
            }
        }
    }

    public static final class t<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final t a = new t();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2021434698")) {
                iSurgeon.surgeon$dispatch("2021434698", new Object[]{this, t});
            }
        }
    }

    public static final class u<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final u a = new u();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "391262085")) {
                iSurgeon.surgeon$dispatch("391262085", new Object[]{this, t});
            }
        }
    }

    public static final class v<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final v a = new v();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1792414842")) {
                iSurgeon.surgeon$dispatch("-1792414842", new Object[]{this, t});
            }
        }
    }

    public static final class w<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final w a = new w();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "318875527")) {
                iSurgeon.surgeon$dispatch("318875527", new Object[]{this, t});
            }
        }
    }

    public static final class x<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final x a = new x();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1864801400")) {
                iSurgeon.surgeon$dispatch("-1864801400", new Object[]{this, t});
            }
        }
    }

    public static final class y<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final y a = new y();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "246488969")) {
                iSurgeon.surgeon$dispatch("246488969", new Object[]{this, t});
            }
        }
    }

    public static final class z<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final z a = new z();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2004866034")) {
                iSurgeon.surgeon$dispatch("-2004866034", new Object[]{this, t});
            }
        }
    }

    public AISkuPanelViewModel(i70.c.a aVar, AISkuRepoImpl aISkuRepoImpl, i70.g gVar) {
        final int i2 = 0;
        kotlin.jvm.internal.i.f(aVar, "pageParams");
        this.a = aVar;
        this.b = aISkuRepoImpl;
        this.c = gVar;
        this.d = kotlin.f.b(new kv1.a<AISkuBottomBarRepo>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$defaultBottomBarRepo$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AISkuBottomBarRepo m827invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "550261361") ? (AISkuBottomBarRepo) iSurgeon.surgeon$dispatch("550261361", new Object[]{this}) : new AISkuBottomBarRepo();
            }
        });
        this.e = kotlin.f.b(new kv1.a<q70.a>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$addToCartUseCase$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final q70.a invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1879762830")) {
                    return (q70.a) iSurgeon.surgeon$dispatch("-1879762830", new Object[]{this});
                }
                AISkuPanelViewModel aISkuPanelViewModel = this.this$0;
                aISkuPanelViewModel.getClass();
                return new q70.a(AISkuPanelViewModel.q1(aISkuPanelViewModel));
            }
        });
        this.f = kotlin.f.b(new kv1.a<q70.h>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$remindMeUseCase$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final q70.h invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "770178920")) {
                    return (q70.h) iSurgeon.surgeon$dispatch("770178920", new Object[]{this});
                }
                AISkuPanelViewModel aISkuPanelViewModel = this.this$0;
                aISkuPanelViewModel.getClass();
                return new q70.h(AISkuPanelViewModel.q1(aISkuPanelViewModel));
            }
        });
        this.g = kotlin.f.b(new kv1.a<q70.d>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$buyNowUseCase$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final q70.d invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "614073486")) {
                    return (q70.d) iSurgeon.surgeon$dispatch("614073486", new Object[]{this});
                }
                this.this$0.getClass();
                return new q70.d();
            }
        });
        this.h = kotlin.f.b(new kv1.a<q70.c>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$autoGetCouponsUseCase$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final q70.c invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2005565562")) {
                    return (q70.c) iSurgeon.surgeon$dispatch("2005565562", new Object[]{this});
                }
                AISkuPanelViewModel aISkuPanelViewModel = this.this$0;
                aISkuPanelViewModel.getClass();
                AISkuRepoImpl aISkuRepoImpl2 = aISkuPanelViewModel.b;
                if (aISkuRepoImpl2 != null) {
                    return new q70.c(aISkuRepoImpl2);
                }
                throw new IllegalArgumentException("AISkuAutoGetCouponsUseCase 默认实例化需要 IAISkuRepo");
            }
        });
        androidx.lifecycle.e0<JSONObject> e0Var = new androidx.lifecycle.e0<>();
        this.i = e0Var;
        this.j = new androidx.lifecycle.e0<>();
        this.k = new androidx.lifecycle.e0<>();
        this.l = new androidx.lifecycle.e0<>();
        this.m = System.currentTimeMillis() + '_' + D2().G();
        androidx.lifecycle.d0<String> d0Var = new androidx.lifecycle.d0<>();
        d0Var.m(D2().G());
        d0Var.n(e0Var, new com.alibaba.global.payment.ui.viewholder2.v0(d0Var, 1));
        kotlin.l lVar = kotlin.l.a;
        this.n = d0Var;
        this.o = kotlin.f.b(new kv1.a<Boolean>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$needShowBuyTogether$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m828invoke() {
                boolean z2 = false;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-329287398")) {
                    return (Boolean) iSurgeon.surgeon$dispatch("-329287398", new Object[]{this});
                }
                if (this.this$0.D2().s() && kotlin.jvm.internal.i.a(this.this$0.D2().x(), "FROM_ADDTOSHOPCART") && com.aliexpress.android.moduleaisku.util.z.a.q()) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            }
        });
        this.p = kotlin.f.b(new kv1.a<i70.b>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$orderFlashData$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final i70.b m830invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "409217456") ? (i70.b) iSurgeon.surgeon$dispatch("409217456", new Object[]{this}) : new i70.b();
            }
        });
        this.s = new androidx.lifecycle.e0<>();
        this.t = new androidx.lifecycle.e0<>();
        this.v = new androidx.lifecycle.e0<>();
        androidx.lifecycle.e0<Boolean> e0Var2 = new androidx.lifecycle.e0<>();
        this.w = e0Var2;
        androidx.lifecycle.e0<String> e0Var3 = new androidx.lifecycle.e0<>();
        this.x = e0Var3;
        androidx.lifecycle.d0<i70.a> d0Var2 = new androidx.lifecycle.d0<>();
        d0Var2.n(e0Var2, new com.aliexpress.anc.core.container.vm.i(d0Var2, 1));
        d0Var2.n(e0Var3, new v0(d0Var2, 0));
        this.y = d0Var2;
        androidx.lifecycle.e0 body = gVar.getBody();
        body = body == null ? new androidx.lifecycle.e0() : body;
        androidx.lifecycle.e0 e0VarM = gVar.M();
        this.A = e0VarM == null ? new androidx.lifecycle.e0() : e0VarM;
        this.B = androidx.lifecycle.u0.c(body, new w0());
        this.C = new androidx.lifecycle.e0<>();
        this.D = new androidx.lifecycle.e0<>();
        this.E = new LinkedHashSet<>();
        this.F = new LinkedHashSet();
        this.G = new LinkedHashSet();
        this.H = new com.aliexpress.android.moduleaisku.util.w(null, 3);
        androidx.lifecycle.d0<SelectedShippingInfo> d0Var3 = new androidx.lifecycle.d0<>();
        if (D2().m() != null) {
            d0Var3.m(D2().m());
        }
        this.K = d0Var3;
        androidx.lifecycle.d0<List<SelectedShippingInfo>> d0Var4 = new androidx.lifecycle.d0<>();
        if (D2().O() != null) {
            d0Var4.m(D2().O());
        }
        this.L = d0Var4;
        androidx.lifecycle.d0<CalculateFreightResult.FreightItem> d0Var5 = new androidx.lifecycle.d0<>();
        d0Var5.n(d0Var3, new com.alibaba.aliexpresshd.home.manager.s(d0Var5, 1));
        this.M = d0Var5;
        this.N = androidx.lifecycle.u0.b(d0Var5, new x0());
        this.O = kotlin.f.b(new kv1.a<p70.a>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$openShippingPanelUseCase$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final p70.a invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "378607488")) {
                    return (p70.a) iSurgeon.surgeon$dispatch("378607488", new Object[]{this});
                }
                this.this$0.getClass();
                return new p70.a();
            }
        });
        androidx.lifecycle.e0<List<GalaxyProductDetail.GalaxySkuProperty>> e0Var4 = new androidx.lifecycle.e0<>();
        this.P = e0Var4;
        androidx.lifecycle.e0<List<GalaxySKUPrice>> e0Var5 = new androidx.lifecycle.e0<>();
        this.Q = e0Var5;
        androidx.lifecycle.d0<List<GalaxySkuPath>> d0Var6 = new androidx.lifecycle.d0<>();
        d0Var6.n(e0Var, new com.alibaba.aliexpress.android.search.activate.nav.activate.j(d0Var6, 2));
        this.R = d0Var6;
        androidx.lifecycle.d0<JSONObject> d0Var7 = new androidx.lifecycle.d0<>();
        d0Var7.n(e0Var, new com.alibaba.aliexpress.android.search.activate.nav.activate.k(d0Var7, 3));
        this.S = d0Var7;
        androidx.lifecycle.d0<JSONObject> d0Var8 = new androidx.lifecycle.d0<>();
        d0Var8.n(e0Var, new com.alibaba.global.verifysdk.sms.b(d0Var8, 2));
        this.T = d0Var8;
        androidx.lifecycle.d0<String> d0Var9 = new androidx.lifecycle.d0<>();
        d0Var9.n(e0Var, new com.alibaba.global.verifysdk.sms.c(d0Var9, 1));
        this.V = d0Var9;
        androidx.lifecycle.d0<JSONObject> d0Var10 = new androidx.lifecycle.d0<>();
        d0Var10.n(e0Var, new com.alibaba.aliexpresshd.home.manager.u(d0Var10, 1));
        this.W = d0Var10;
        androidx.lifecycle.d0 d0VarC = com.alibaba.arch.lifecycle.q.c(e0Var4, e0Var5, new kv1.p<List<? extends GalaxyProductDetail.GalaxySkuProperty>, List<? extends GalaxySKUPrice>, Boolean>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$isSPUProduct$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final Boolean invoke(@Nullable List<GalaxyProductDetail.GalaxySkuProperty> list, @Nullable List<GalaxySKUPrice> list2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-793292399")) {
                    return (Boolean) iSurgeon.surgeon$dispatch("-793292399", new Object[]{this, list, list2});
                }
                List<GalaxyProductDetail.GalaxySkuProperty> list3 = list;
                return Boolean.valueOf((list3 == null || list3.isEmpty()) && list2 != null && (list2.isEmpty() ^ true));
            }
        });
        this.X = d0VarC;
        androidx.lifecycle.d0 d0VarA = com.alibaba.arch.lifecycle.q.a(e0Var5, e0Var4, d0Var6, false, new kv1.q<List<? extends GalaxySKUPrice>, List<? extends GalaxyProductDetail.GalaxySkuProperty>, List<? extends GalaxySkuPath>, List<? extends GalaxySKUInfo>>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$skuInfoList$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(3);
            }

            @Nullable
            public final List<GalaxySKUInfo> invoke(@Nullable List<GalaxySKUPrice> list, @Nullable List<GalaxyProductDetail.GalaxySkuProperty> list2, @Nullable List<? extends GalaxySkuPath> list3) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1123106386")) {
                    return (List) iSurgeon.surgeon$dispatch("1123106386", new Object[]{this, list, list2, list3});
                }
                if (list == null) {
                    return EmptyList.INSTANCE;
                }
                List<GalaxySKUPrice> list4 = list;
                AISkuPanelViewModel aISkuPanelViewModel = this.this$0;
                ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list4));
                Iterator<T> it = list4.iterator();
                while (it.hasNext()) {
                    List<GalaxyProductDetail.GalaxySkuProperty> list5 = list2;
                    List<? extends GalaxySkuPath> list6 = list3;
                    arrayList.add(com.aliexpress.android.moduleaisku.util.x.a.a((GalaxySKUPrice) it.next(), list5, list6, com.aliexpress.android.moduleaisku.util.t.a.b((JSONObject) aISkuPanelViewModel.o2().d()), (JSONObject) aISkuPanelViewModel.o2().d()));
                    list2 = list5;
                    list3 = list6;
                }
                return arrayList;
            }
        });
        this.Y = d0VarA;
        androidx.lifecycle.e0<String> e0Var6 = new androidx.lifecycle.e0<>(D2().L());
        this.R0 = e0Var6;
        final androidx.lifecycle.d0<GalaxySKUPropertyValue[]> d0Var11 = new androidx.lifecycle.d0<>();
        d0Var11.n(e0Var4, new com.aliexpress.android.home.base.lawfulpermission.ru.b(d0Var11, 1));
        d0Var11.n(d0VarA, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.viewmodel.y0
            public final void onChanged(Object obj) {
                AISkuPanelViewModel.X0(this.a, d0Var11, (List) obj);
            }
        });
        d0Var11.n(e0Var6, new com.alibaba.global.payment.ui.viewmodel.g(this, d0Var11, 2));
        this.S0 = d0Var11;
        this.T0 = androidx.lifecycle.u0.b(e0Var4, new z0());
        androidx.lifecycle.d0 d0VarB = androidx.lifecycle.u0.b(d0VarA, new com.aliexpress.android.moduleaidetail.ui.headerimage.f(1));
        androidx.lifecycle.d0 d0VarA2 = com.alibaba.arch.lifecycle.q.a(d0Var11, d0VarA, d0VarC, true, new kv1.q<GalaxySKUPropertyValue[], List<? extends GalaxySKUInfo>, Boolean, GalaxySKUInfo>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$selectSKU$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(3);
            }

            @Nullable
            public final GalaxySKUInfo invoke(@Nullable GalaxySKUPropertyValue[] galaxySKUPropertyValueArr, @Nullable List<GalaxySKUInfo> list, @Nullable final Boolean bool) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1066694267")) {
                    return (GalaxySKUInfo) iSurgeon.surgeon$dispatch("1066694267", new Object[]{this, galaxySKUPropertyValueArr, list, bool});
                }
                final AISkuPanelViewModel aISkuPanelViewModel = this.this$0;
                return (GalaxySKUInfo) zk.a.a(new kv1.p<GalaxySKUPropertyValue[], List<? extends GalaxySKUInfo>, GalaxySKUInfo>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$selectSKU$1.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Nullable
                    public final GalaxySKUInfo invoke(@NotNull GalaxySKUPropertyValue[] galaxySKUPropertyValueArr2, @NotNull List<GalaxySKUInfo> list2) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-251157601")) {
                            return (GalaxySKUInfo) iSurgeon2.surgeon$dispatch("-251157601", new Object[]{this, galaxySKUPropertyValueArr2, list2});
                        }
                        kotlin.jvm.internal.i.f(galaxySKUPropertyValueArr2, "_selectedArray");
                        kotlin.jvm.internal.i.f(list2, "skuInfoList");
                        AISkuSelectHelper aISkuSelectHelper = AISkuSelectHelper.a;
                        if (!aISkuSelectHelper.h(galaxySKUPropertyValueArr2)) {
                            return null;
                        }
                        GalaxySKUInfo galaxySKUInfoD = aISkuSelectHelper.d(galaxySKUPropertyValueArr2, list2, bool);
                        aISkuPanelViewModel.O3(galaxySKUInfoD);
                        aISkuPanelViewModel.N3(galaxySKUInfoD != null ? com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfoD) : null);
                        aISkuPanelViewModel.M3(galaxySKUPropertyValueArr2);
                        return galaxySKUInfoD;
                    }
                }, galaxySKUPropertyValueArr, list);
            }
        });
        this.U0 = d0VarA2;
        final androidx.lifecycle.d0<String> d0Var12 = new androidx.lifecycle.d0<>();
        if (D2().L() != null) {
            d0Var12.m(D2().L());
        }
        d0Var12.n(e0Var, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.viewmodel.a1
            public final void onChanged(Object obj) {
                switch (i2) {
                    case 0:
                        AISkuPanelViewModel.Y0((androidx.lifecycle.d0) d0Var12, (JSONObject) obj);
                        break;
                    case 1:
                        ANCTeslaFragment.F2((ANCTeslaFragment) d0Var12, (List) obj);
                        break;
                    case 2:
                        OpenBindCardFragment.q3((OpenBindCardFragment.initObserver.2) d0Var12, obj);
                        break;
                    default:
                        WalletKYCActivity.o((WalletKYCActivity) d0Var12, (OpenWalletData) obj);
                        break;
                }
            }
        });
        d0Var12.n(d0VarA2, new aw0.d(this, d0Var12, 1));
        this.V0 = d0Var12;
        this.W0 = com.alibaba.arch.lifecycle.q.c(e0Var5, d0VarA2, new kv1.p<List<? extends GalaxySKUPrice>, GalaxySKUInfo, GalaxySKUPrice>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$notifySelectedSKUInfo$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final GalaxySKUPrice invoke(@Nullable List<GalaxySKUPrice> list, @Nullable GalaxySKUInfo galaxySKUInfo) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-217129689")) {
                    return (GalaxySKUPrice) iSurgeon.surgeon$dispatch("-217129689", new Object[]{this, list, galaxySKUInfo});
                }
                Object obj = null;
                if (list == null || galaxySKUInfo == null) {
                    return null;
                }
                for (Object obj2 : list) {
                    if (((GalaxySKUPrice) obj2).skuId == galaxySKUInfo.getSkuId()) {
                        obj = obj2;
                        break;
                    }
                }
                return (GalaxySKUPrice) obj;
            }
        });
        Boolean bool = Boolean.FALSE;
        this.X0 = new androidx.lifecycle.e0<>(bool);
        androidx.lifecycle.e0<Pair<Boolean, Long>> e0Var7 = new androidx.lifecycle.e0<>();
        this.Y0 = e0Var7;
        this.Z0 = e0Var7;
        new androidx.lifecycle.d0();
        androidx.lifecycle.d0<JSONObject> d0Var13 = new androidx.lifecycle.d0<>();
        d0Var13.m(D2().M());
        this.a1 = d0Var13;
        androidx.lifecycle.d0 d0VarA3 = com.alibaba.arch.lifecycle.q.a(d0Var11, e0Var4, d0VarB, false, new kv1.q<GalaxySKUPropertyValue[], List<? extends GalaxyProductDetail.GalaxySkuProperty>, Set<? extends String>, List<? extends GalaxySKUProperty>>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$skuPropertyListVM$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(3);
            }

            @Nullable
            public final List<GalaxySKUProperty> invoke(@Nullable GalaxySKUPropertyValue[] galaxySKUPropertyValueArr, @Nullable List<GalaxyProductDetail.GalaxySkuProperty> list, @Nullable final Set<String> set) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "926090912")) {
                    return (List) iSurgeon.surgeon$dispatch("926090912", new Object[]{this, galaxySKUPropertyValueArr, list, set});
                }
                final AISkuPanelViewModel aISkuPanelViewModel = this.this$0;
                return (List) zk.a.a(new kv1.p<GalaxySKUPropertyValue[], List<? extends GalaxyProductDetail.GalaxySkuProperty>, List<? extends GalaxySKUProperty>>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$skuPropertyListVM$1.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX INFO: renamed from: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$skuPropertyListVM$1$1$a */
                    public static final class a<T> implements androidx.lifecycle.f0<T> {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        public static final a a = new a();

                        public final void onChanged(@Nullable T t) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1310885634")) {
                                iSurgeon.surgeon$dispatch("-1310885634", new Object[]{this, t});
                            }
                        }
                    }

                    /* JADX INFO: renamed from: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$skuPropertyListVM$1$1$b */
                    public static final class b<T> implements androidx.lifecycle.f0<T> {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        public static final b a = new b();

                        public final void onChanged(@Nullable T t) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-845249505")) {
                                iSurgeon.surgeon$dispatch("-845249505", new Object[]{this, t});
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Nullable
                    public final List<GalaxySKUProperty> invoke(@NotNull GalaxySKUPropertyValue[] galaxySKUPropertyValueArr2, @NotNull List<GalaxyProductDetail.GalaxySkuProperty> list2) {
                        Object objD;
                        Object objD2;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1455163166")) {
                            return (List) iSurgeon2.surgeon$dispatch("-1455163166", new Object[]{this, galaxySKUPropertyValueArr2, list2});
                        }
                        kotlin.jvm.internal.i.f(galaxySKUPropertyValueArr2, "_selectPropValues");
                        kotlin.jvm.internal.i.f(list2, "_propList");
                        com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
                        androidx.lifecycle.e0<JSONObject> e0VarO2 = aISkuPanelViewModel.o2();
                        if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                            objD = e0VarO2.d();
                        } else {
                            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                            Object obj = linkedHashMap.get(JSONObject.class);
                            if (obj == null) {
                                obj = a.a;
                                linkedHashMap.put(JSONObject.class, obj);
                            }
                            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                            objD = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var, f0Var);
                        }
                        List<GalaxySKUProperty> listB = com.aliexpress.android.moduleaisku.util.x.a.b(list2, tVar.b((JSONObject) objD), (JSONObject) aISkuPanelViewModel.o2().d());
                        if (galaxySKUPropertyValueArr2.length == listB.size()) {
                            AISkuPanelViewModel aISkuPanelViewModel2 = aISkuPanelViewModel;
                            Set<String> set2 = set;
                            int length = galaxySKUPropertyValueArr2.length;
                            int i3 = 0;
                            int i4 = 0;
                            while (i3 < length) {
                                GalaxySKUPropertyValue galaxySKUPropertyValue = galaxySKUPropertyValueArr2[i3];
                                int i5 = i4 + 1;
                                GalaxySKUPropertyValue galaxySKUPropertyValue2 = galaxySKUPropertyValueArr2[i4];
                                for (GalaxySKUPropertyValue galaxySKUPropertyValue3 : listB.get(i4).getPropValues()) {
                                    if (kotlin.jvm.internal.i.a(galaxySKUPropertyValue3.getPropertyValueId(), galaxySKUPropertyValue != null ? galaxySKUPropertyValue.getPropertyValueId() : null)) {
                                        galaxySKUPropertyValue3.setSelected(true);
                                    }
                                    galaxySKUPropertyValueArr2[i4] = galaxySKUPropertyValue3;
                                    androidx.lifecycle.e0<JSONObject> e0VarO3 = aISkuPanelViewModel2.o2();
                                    if (!(e0VarO3 instanceof androidx.lifecycle.d0) || e0VarO3.e()) {
                                        listB = listB;
                                        objD2 = e0VarO3.d();
                                    } else {
                                        LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                                        Object obj2 = linkedHashMap2.get(JSONObject.class);
                                        if (obj2 == null) {
                                            b bVar = b.a;
                                            linkedHashMap2.put(JSONObject.class, bVar);
                                            obj2 = bVar;
                                        }
                                        androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                                        objD2 = android.taobao.windvane.extra.uc.v.a(e0VarO3, f0Var2, f0Var2);
                                    }
                                    boolean zB = tVar.b((JSONObject) objD2);
                                    AISkuSelectHelper aISkuSelectHelper = AISkuSelectHelper.a;
                                    if (zB) {
                                        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr3 = (GalaxySKUPropertyValue[]) galaxySKUPropertyValueArr2.clone();
                                        int length2 = galaxySKUPropertyValueArr2.length;
                                        int i6 = 0;
                                        while (true) {
                                            if (i6 >= length2) {
                                                i6 = -1;
                                                break;
                                            }
                                            GalaxySKUPropertyValue galaxySKUPropertyValue4 = galaxySKUPropertyValueArr2[i6];
                                            int i7 = length2;
                                            if (kotlin.jvm.internal.i.a(galaxySKUPropertyValue4 != null ? galaxySKUPropertyValue4.getParentId() : null, "200007763")) {
                                                break;
                                            }
                                            i6++;
                                            length2 = i7;
                                        }
                                        if (i6 != -1) {
                                            galaxySKUPropertyValueArr3[i6] = null;
                                        }
                                        galaxySKUPropertyValue3.setEnable(aISkuSelectHelper.g(set2, galaxySKUPropertyValueArr3));
                                    } else {
                                        galaxySKUPropertyValue3.setEnable(aISkuSelectHelper.g(set2, galaxySKUPropertyValueArr2));
                                    }
                                    listB = listB;
                                    tVar = tVar;
                                    aISkuPanelViewModel2 = aISkuPanelViewModel2;
                                }
                                galaxySKUPropertyValueArr2[i4] = galaxySKUPropertyValue2;
                                i3++;
                                i4 = i5;
                            }
                        }
                        return listB;
                    }
                }, galaxySKUPropertyValueArr, list);
            }
        });
        this.b1 = d0VarA3;
        this.c1 = new androidx.lifecycle.e0<>();
        this.d1 = D2().V();
        this.e1 = D2().W();
        this.f1 = new n2<>();
        androidx.lifecycle.d0 d0Var14 = new androidx.lifecycle.d0();
        d0Var14.n(d0VarA2, new com.aliexpress.android.aeaicart.ui.j(d0Var14, 1));
        this.g1 = d0Var14;
        androidx.lifecycle.d0 d0VarC2 = com.alibaba.arch.lifecycle.q.c(d0Var14, d0VarA2, new kv1.p<Integer, GalaxySKUInfo, Integer>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$maxBuyingLimit$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            @Nullable
            public final Integer invoke(@Nullable Integer num, @Nullable GalaxySKUInfo galaxySKUInfo) {
                JSONObject jSONObject;
                JSONObject jSONObject2;
                JSONObject jSONObject3;
                JSONObject jSONObject4;
                String string;
                Integer numH;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1730007208")) {
                    return (Integer) iSurgeon.surgeon$dispatch("-1730007208", new Object[]{this, num, galaxySKUInfo});
                }
                return (galaxySKUInfo == null || (jSONObject = (JSONObject) this.this$0.o2().d()) == null || (jSONObject2 = jSONObject.getJSONObject("localSyncInfo")) == null || (jSONObject3 = jSONObject2.getJSONObject("skuQuantityMap")) == null || (jSONObject4 = jSONObject3.getJSONObject(String.valueOf(galaxySKUInfo.getSkuId()))) == null || (string = jSONObject4.getString("maxBuyCount")) == null || (numH = kotlin.text.s.h(string)) == null) ? num : numH;
            }
        });
        this.h1 = d0VarC2;
        this.i1 = com.alibaba.arch.lifecycle.q.c(d0Var14, d0VarA2, new kv1.p<Integer, GalaxySKUInfo, Integer>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$minBuyCount$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            @Nullable
            public final Integer invoke(@Nullable Integer num, @Nullable GalaxySKUInfo galaxySKUInfo) {
                JSONObject jSONObject;
                JSONObject jSONObject2;
                JSONObject jSONObject3;
                String string;
                Integer numH;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1418546000")) {
                    return (Integer) iSurgeon.surgeon$dispatch("1418546000", new Object[]{this, num, galaxySKUInfo});
                }
                if (galaxySKUInfo == null) {
                    return 1;
                }
                JSONObject jSONObject4 = (JSONObject) this.this$0.o2().d();
                return (jSONObject4 == null || (jSONObject = jSONObject4.getJSONObject("localSyncInfo")) == null || (jSONObject2 = jSONObject.getJSONObject("skuQuantityMap")) == null || (jSONObject3 = jSONObject2.getJSONObject(String.valueOf(galaxySKUInfo.getSkuId()))) == null || (string = jSONObject3.getString("minBuyCount")) == null || (numH = kotlin.text.s.h(string)) == null) ? num : numH;
            }
        });
        androidx.lifecycle.d0<Integer> d0Var15 = new androidx.lifecycle.d0<>();
        d0Var15.m(Integer.valueOf(D2().y()));
        d0Var15.n(d0VarC2, new com.aliexpress.anc.core.container.vm.h(d0Var15, 1));
        this.j1 = d0Var15;
        this.k1 = com.alibaba.arch.lifecycle.q.b(d0Var14, d0VarC2, d0Var15, d0VarA2, new kv1.r<Integer, Integer, Integer, GalaxySKUInfo, c2>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$quantityVM$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(4);
            }

            @Nullable
            public final c2 invoke(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable GalaxySKUInfo galaxySKUInfo) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-495599816")) {
                    return (c2) iSurgeon.surgeon$dispatch("-495599816", new Object[]{this, num, num2, num3, galaxySKUInfo});
                }
                int iIntValue = num3 != null ? num3.intValue() : 1;
                int iIntValue2 = num2 != null ? num2.intValue() : 0;
                Integer num4 = (Integer) this.this$0.y2().d();
                if (num4 == null) {
                    num4 = 1;
                }
                return new c2(iIntValue, iIntValue2, num4.intValue(), num != null ? num.intValue() : 0);
            }
        });
        this.l1 = com.alibaba.arch.lifecycle.q.c(d0VarA2, d0Var14, new kv1.p<GalaxySKUInfo, Integer, String>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$skuStockText$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String invoke(@Nullable GalaxySKUInfo galaxySKUInfo, @Nullable Integer num) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1665435628")) {
                    return (String) iSurgeon.surgeon$dispatch("1665435628", new Object[]{this, galaxySKUInfo, num});
                }
                if (galaxySKUInfo == null) {
                    return null;
                }
                int iIntValue = num != null ? num.intValue() : 0;
                return iIntValue <= 0 ? com.aidc.immortal.a.a.getString(2131890944) : com.aliexpress.android.moduleaisku.util.j.a(com.aidc.immortal.a.a.getString(2131890945), String.valueOf(iIntValue));
            }
        });
        this.m1 = com.alibaba.arch.lifecycle.q.c(e0Var, d0VarA2, new kv1.p<JSONObject, GalaxySKUInfo, String>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$bulkTipsString$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String invoke(@Nullable JSONObject jSONObject, @Nullable GalaxySKUInfo galaxySKUInfo) {
                GalaxySKUPrice.LimitBuyInfo limitBuyInfo;
                GalaxySKUPrice.LimitBuyInfo limitBuyInfo2;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1236732376")) {
                    return (String) iSurgeon.surgeon$dispatch("-1236732376", new Object[]{this, jSONObject, galaxySKUInfo});
                }
                if (TextUtils.isEmpty((galaxySKUInfo == null || (limitBuyInfo2 = galaxySKUInfo.getLimitBuyInfo()) == null) ? null : limitBuyInfo2.limitBuyTips)) {
                    if (TextUtils.isEmpty(galaxySKUInfo != null ? galaxySKUInfo.getSkuExtraTips() : null) || galaxySKUInfo == null) {
                        return null;
                    }
                    return galaxySKUInfo.getSkuExtraTips();
                }
                if (galaxySKUInfo == null || (limitBuyInfo = galaxySKUInfo.getLimitBuyInfo()) == null) {
                    return null;
                }
                return limitBuyInfo.limitBuyTips;
            }
        });
        this.n1 = androidx.lifecycle.u0.b(d0VarA3, new r0());
        this.o1 = androidx.lifecycle.u0.b(d0VarA3, new h1.a() { // from class: com.aliexpress.android.moduleaisku.viewmodel.s0
            public final Object apply(Object obj) {
                List list = (List) obj;
                switch (i2) {
                    case 0:
                        return AISkuPanelViewModel.d1(list);
                    default:
                        return BaseFloorContainerViewModel.T0(list);
                }
            }
        });
        this.p1 = com.alibaba.arch.lifecycle.q.c(d0Var11, e0Var, new kv1.p<GalaxySKUPropertyValue[], JSONObject, String>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$previewImgUrlOrColorStr$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final String invoke(@Nullable GalaxySKUPropertyValue[] galaxySKUPropertyValueArr, @Nullable JSONObject jSONObject) {
                GalaxySKUPropertyValue galaxySKUPropertyValue;
                int i3 = 0;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "159327093")) {
                    return (String) iSurgeon.surgeon$dispatch("159327093", new Object[]{this, galaxySKUPropertyValueArr, jSONObject});
                }
                if (galaxySKUPropertyValueArr == null) {
                    galaxySKUPropertyValue = null;
                    break;
                }
                int length = galaxySKUPropertyValueArr.length;
                while (true) {
                    if (i3 < length) {
                        galaxySKUPropertyValue = galaxySKUPropertyValueArr[i3];
                        if (galaxySKUPropertyValue != null && galaxySKUPropertyValue.hasImage()) {
                            break;
                        }
                        i3++;
                    } else {
                        galaxySKUPropertyValue = null;
                        break;
                    }
                }
                if (galaxySKUPropertyValue != null && galaxySKUPropertyValue.hasImage()) {
                    return galaxySKUPropertyValue.getImgPath();
                }
                String string = jSONObject != null ? jSONObject.getString("defaultImageUrl") : null;
                return string == null ? InitSecurityBridge.BLANK_STRING : string;
            }
        });
        this.q1 = androidx.lifecycle.u0.b(d0Var11, new h1.a() { // from class: com.aliexpress.android.moduleaisku.viewmodel.t0
            public final Object apply(Object obj) {
                switch (i2) {
                    case 0:
                        return AISkuPanelViewModel.m1((GalaxySKUPropertyValue[]) obj);
                    default:
                        return BaseFloorContainerViewModel.O0((List) obj);
                }
            }
        });
        this.r1 = new androidx.lifecycle.e0<>();
        androidx.lifecycle.d0<com.alibaba.arch.i<Boolean>> d0Var16 = new androidx.lifecycle.d0<>();
        this.s1 = d0Var16;
        this.t1 = d0Var16;
        this.u1 = new androidx.lifecycle.d0<>();
        this.v1 = new androidx.lifecycle.e0<>();
        this.w1 = new androidx.lifecycle.d0<>();
        this.x1 = new androidx.lifecycle.e0<>();
        this.y1 = new androidx.lifecycle.d0<>();
        this.z1 = new androidx.lifecycle.d0<>();
        this.A1 = new androidx.lifecycle.e0<>(bool);
        this.B1 = new n2<>();
        androidx.lifecycle.d0<Boolean> d0Var17 = new androidx.lifecycle.d0<>();
        d0Var17.n(e0Var, new com.alibaba.global.verifysdk.password.e(d0Var17, 1));
        d0Var17.n(d0Var16, new u0(d0Var17, 0));
        this.C1 = d0Var17;
        this.F1 = new androidx.lifecycle.e0<>();
        this.G1 = new androidx.lifecycle.e0<>(bool);
        this.H1 = new androidx.lifecycle.e0<>(bool);
        this.I1 = new androidx.lifecycle.e0<>(bool);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    public static void N0(androidx.lifecycle.d0 d0Var, JSONObject jSONObject) {
        ProductUltronDetail.AppRemindMeInfo appRemindMeInfo;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1917108798")) {
            iSurgeon.surgeon$dispatch("-1917108798", new Object[]{d0Var, jSONObject});
            return;
        }
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("remindMeInfo");
                if (jSONObject2 != null) {
                    appRemindMeInfo = (ProductUltronDetail.AppRemindMeInfo) jSONObject2.toJavaObject(ProductUltronDetail.AppRemindMeInfo.class);
                } else {
                    appRemindMeInfo = null;
                }
                obj = Result.constructor-impl(appRemindMeInfo);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            appRemindMeInfo = null;
            obj = Result.constructor-impl(appRemindMeInfo);
        }
        ProductUltronDetail.AppRemindMeInfo appRemindMeInfo2 = (ProductUltronDetail.AppRemindMeInfo) (Result.isFailure-impl(obj) ? null : obj);
        d0Var.m(appRemindMeInfo2 != null ? Boolean.valueOf(appRemindMeInfo2.remindMe) : Boolean.FALSE);
    }

    public static void O0(androidx.lifecycle.d0 d0Var, JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "449171504")) {
            iSurgeon.surgeon$dispatch("449171504", new Object[]{d0Var, jSONObject});
        } else {
            d0Var.m((jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("localSyncInfo")) == null) ? null : jSONObject2.getJSONObject("skuPriceMap"));
        }
    }

    public static GalaxySKUPropertyValue P0(List list) {
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2027273234")) {
            return (GalaxySKUPropertyValue) iSurgeon.surgeon$dispatch("2027273234", new Object[]{list});
        }
        Object obj = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                kotlin.collections.v.q(arrayList2, ((GalaxySKUProperty) it.next()).getPropValues());
            }
            arrayList = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (((GalaxySKUPropertyValue) obj2).hasImage()) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            return null;
        }
        for (Object obj3 : arrayList) {
            if (((GalaxySKUPropertyValue) obj3).isSelected()) {
                obj = obj3;
                break;
            }
        }
        return (GalaxySKUPropertyValue) obj;
    }

    public static Set S0(List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1845792792")) {
            return (Set) iSurgeon.surgeon$dispatch("1845792792", new Object[]{list});
        }
        AISkuSelectHelper aISkuSelectHelper = AISkuSelectHelper.a;
        kotlin.jvm.internal.i.e(list, "it");
        return aISkuSelectHelper.a(list);
    }

    public static LiveData T0(List list) {
        androidx.lifecycle.d0 d0Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "831772061")) {
            return (LiveData) iSurgeon.surgeon$dispatch("831772061", new Object[]{list});
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof u70.c) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((u70.c) ((u70.a) it.next())).a());
            }
            int size = arrayList2.size();
            if (size == 0) {
                d0Var = null;
            } else if (size != 1) {
                d0Var = new androidx.lifecycle.d0();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    d0Var.n((LiveData) it2.next(), new u70.b(d0Var));
                }
            } else {
                d0Var = (LiveData) arrayList2.get(0);
            }
            if (d0Var != null) {
                return d0Var;
            }
        }
        return new androidx.lifecycle.e0();
    }

    public static void U0(AISkuPanelViewModel aISkuPanelViewModel, androidx.lifecycle.d0 d0Var, GalaxySKUInfo galaxySKUInfo) {
        Object objD;
        Object objD2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346257493")) {
            iSurgeon.surgeon$dispatch("346257493", new Object[]{aISkuPanelViewModel, d0Var, galaxySKUInfo});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "this$0");
        androidx.lifecycle.d0 d0Var2 = aISkuPanelViewModel.U0;
        if (!(d0Var2 != null) || d0Var2.e()) {
            objD = d0Var2.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(GalaxySKUInfo.class);
            if (obj == null) {
                obj = s1.a;
                linkedHashMap.put(GalaxySKUInfo.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = aq0.a0.a(d0Var2, f0Var, f0Var);
        }
        GalaxySKUInfo galaxySKUInfo2 = (GalaxySKUInfo) objD;
        if ((galaxySKUInfo2 != null ? Long.valueOf(galaxySKUInfo2.getSkuId()) : null) != null) {
            if (d0Var2 == null || d0Var2.e()) {
                objD2 = d0Var2.d();
            } else {
                LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                Object obj2 = linkedHashMap2.get(GalaxySKUInfo.class);
                if (obj2 == null) {
                    obj2 = t1.a;
                    linkedHashMap2.put(GalaxySKUInfo.class, obj2);
                }
                androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                objD2 = aq0.a0.a(d0Var2, f0Var2, f0Var2);
            }
            GalaxySKUInfo galaxySKUInfo3 = (GalaxySKUInfo) objD2;
            d0Var.m(galaxySKUInfo3 != null ? com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfo3) : null);
        }
    }

    public static String V0(CalculateFreightResult.FreightItem freightItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1460115418")) {
            return (String) iSurgeon.surgeon$dispatch("1460115418", new Object[]{freightItem});
        }
        if (freightItem != null) {
            return freightItem.serviceName;
        }
        return null;
    }

    public static void W0(androidx.lifecycle.d0 d0Var, Boolean bool) {
        i70.a aVarE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "362431658")) {
            iSurgeon.surgeon$dispatch("362431658", new Object[]{d0Var, bool});
            return;
        }
        i70.a aVar = (i70.a) d0Var.d();
        if (aVar != null) {
            kotlin.jvm.internal.i.e(bool, "it");
            aVarE = aVar.e(bool.booleanValue());
        } else {
            aVarE = null;
        }
        d0Var.m(aVarE);
    }

    public static void X0(AISkuPanelViewModel aISkuPanelViewModel, androidx.lifecycle.d0 d0Var, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2077526605")) {
            iSurgeon.surgeon$dispatch("2077526605", new Object[]{aISkuPanelViewModel, d0Var, list});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "this$0");
        if (aISkuPanelViewModel.u) {
            return;
        }
        d0Var.m(aISkuPanelViewModel.F1(false));
    }

    public static void Y0(androidx.lifecycle.d0 d0Var, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777158724")) {
            iSurgeon.surgeon$dispatch("-777158724", new Object[]{d0Var, jSONObject});
        } else {
            if (jSONObject == null || jSONObject.getString("selectedSkuId") == null) {
                return;
            }
            d0Var.m(jSONObject.getString("selectedSkuId"));
        }
    }

    public static Integer Z0(List list) {
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-96395802")) {
            return (Integer) iSurgeon.surgeon$dispatch("-96395802", new Object[]{list});
        }
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((GalaxyProductDetail.GalaxySkuProperty) it.next()).skuPropertyId == 200007763) {
                return Integer.valueOf(i2);
            }
            i2++;
        }
        i2 = -1;
        return Integer.valueOf(i2);
    }

    public static void a1(androidx.lifecycle.d0 d0Var, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "127411974")) {
            iSurgeon.surgeon$dispatch("127411974", new Object[]{d0Var, list});
        } else if (list != null) {
            d0Var.m(new GalaxySKUPropertyValue[list.size()]);
        }
    }

    public static void b1(AISkuPanelViewModel aISkuPanelViewModel, androidx.lifecycle.d0 d0Var, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "487741607")) {
            iSurgeon.surgeon$dispatch("487741607", new Object[]{aISkuPanelViewModel, d0Var, str});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "this$0");
        if (com.aliexpress.android.moduleaisku.util.z.a.b()) {
            d0Var.m(aISkuPanelViewModel.F1(true));
        } else {
            aISkuPanelViewModel.u = false;
        }
    }

    public static void c1(androidx.lifecycle.d0 d0Var, JSONObject jSONObject) {
        JSONObject jSONObject2;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1914720362")) {
            iSurgeon.surgeon$dispatch("-1914720362", new Object[]{d0Var, jSONObject});
        } else {
            if (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("localSyncInfo")) == null || (string = jSONObject2.getString("skuPathList")) == null) {
                return;
            }
            d0Var.m(JSON.parseArray(string, GalaxySkuPath.class));
        }
    }

    public static List d1(List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762145791")) {
            return (List) iSurgeon.surgeon$dispatch("1762145791", new Object[]{list});
        }
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GalaxySKUProperty galaxySKUProperty = (GalaxySKUProperty) it.next();
            Iterator<GalaxySKUPropertyValue> it2 = galaxySKUProperty.getPropValues().iterator();
            while (it2.hasNext()) {
                if (it2.next().hasImage()) {
                    return galaxySKUProperty.getPropValues();
                }
            }
        }
        return null;
    }

    public static void e1(androidx.lifecycle.d0 d0Var, SelectedShippingInfo selectedShippingInfo) {
        CalculateFreightResult.FreightItem freightItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "446254678")) {
            iSurgeon.surgeon$dispatch("446254678", new Object[]{d0Var, selectedShippingInfo});
            return;
        }
        if (selectedShippingInfo != null) {
            freightItem = new CalculateFreightResult.FreightItem();
            freightItem.serviceName = selectedShippingInfo.getSelectedShippingCode();
            freightItem.sendGoodsCountry = selectedShippingInfo.getShippingFromCountryCode();
            freightItem.commitDay = selectedShippingInfo.getFreightCommitDay();
        } else {
            freightItem = null;
        }
        d0Var.m(freightItem);
    }

    public static void f1(androidx.lifecycle.d0 d0Var, JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-42223704")) {
            iSurgeon.surgeon$dispatch("-42223704", new Object[]{d0Var, jSONObject});
        } else {
            d0Var.m((jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("localSyncInfo")) == null) ? null : jSONObject2.getJSONObject("skuQuantityMap"));
        }
    }

    public static void g1(androidx.lifecycle.d0 d0Var, Integer num) {
        Integer num2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1734847502")) {
            iSurgeon.surgeon$dispatch("1734847502", new Object[]{d0Var, num});
            return;
        }
        kotlin.jvm.internal.i.e(num, "_maxBuyingLimit");
        if (num.intValue() <= 0 || (num2 = (Integer) d0Var.d()) == null || num2.intValue() <= num.intValue()) {
            return;
        }
        d0Var.m(num);
    }

    public static void h1(androidx.lifecycle.d0 d0Var, String str) {
        i70.a aVarF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1230889358")) {
            iSurgeon.surgeon$dispatch("1230889358", new Object[]{d0Var, str});
            return;
        }
        i70.a aVar = (i70.a) d0Var.d();
        if (aVar != null) {
            kotlin.jvm.internal.i.e(str, "it");
            aVarF = aVar.f(str);
        } else {
            aVarF = null;
        }
        d0Var.m(aVarF);
    }

    public static void i1(androidx.lifecycle.d0 d0Var, GalaxySKUInfo galaxySKUInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2102102296")) {
            iSurgeon.surgeon$dispatch("2102102296", new Object[]{d0Var, galaxySKUInfo});
        } else if (galaxySKUInfo != null) {
            d0Var.m(Integer.valueOf(galaxySKUInfo.getStock()));
        }
    }

    public static void j1(androidx.lifecycle.d0 d0Var, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1803277100")) {
            iSurgeon.surgeon$dispatch("1803277100", new Object[]{d0Var, iVar});
        } else {
            d0Var.m(Boolean.valueOf(kotlin.jvm.internal.i.a(iVar != null ? iVar.a : null, com.alibaba.arch.h.d)));
        }
    }

    public static GalaxySKUPropertyValue m1(GalaxySKUPropertyValue[] galaxySKUPropertyValueArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-698878438")) {
            return (GalaxySKUPropertyValue) iSurgeon.surgeon$dispatch("-698878438", new Object[]{galaxySKUPropertyValueArr});
        }
        if (galaxySKUPropertyValueArr == null) {
            return null;
        }
        for (GalaxySKUPropertyValue galaxySKUPropertyValue : galaxySKUPropertyValueArr) {
            if (galaxySKUPropertyValue != null && galaxySKUPropertyValue.hasImage()) {
                return galaxySKUPropertyValue;
            }
        }
        return null;
    }

    public static void n1(androidx.lifecycle.d0 d0Var, JSONObject jSONObject) {
        JSONObject jSONObject2;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-611062504")) {
            iSurgeon.surgeon$dispatch("-611062504", new Object[]{d0Var, jSONObject});
        } else {
            if (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("itemInfo")) == null || (string = jSONObject2.getString("itemId")) == null) {
                return;
            }
            d0Var.m(string);
        }
    }

    public static void o1(androidx.lifecycle.d0 d0Var, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1891676378")) {
            iSurgeon.surgeon$dispatch("-1891676378", new Object[]{d0Var, jSONObject});
        } else {
            d0Var.m(jSONObject != null ? jSONObject.getJSONObject("skuBannerInfos") : null);
        }
    }

    public static void p1(androidx.lifecycle.d0 d0Var, JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1724604289")) {
            iSurgeon.surgeon$dispatch("-1724604289", new Object[]{d0Var, jSONObject});
        } else {
            d0Var.m((jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("localSyncInfo")) == null) ? null : jSONObject2.getString("pdp2pdpParam"));
        }
    }

    public static final q70.f q1(AISkuPanelViewModel aISkuPanelViewModel) {
        aISkuPanelViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1388414684") ? (q70.f) iSurgeon.surgeon$dispatch("-1388414684", new Object[]{aISkuPanelViewModel}) : (q70.f) aISkuPanelViewModel.d.getValue();
    }

    public static void t1(AISkuPanelViewModel aISkuPanelViewModel, String str, int i2) {
        String selectedShippingCode;
        Object objD;
        String string;
        Object objD2;
        boolean z2 = (i2 & 1) == 0;
        String str2 = (i2 & 2) != 0 ? null : str;
        aISkuPanelViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354140051")) {
            iSurgeon.surgeon$dispatch("1354140051", new Object[]{aISkuPanelViewModel, Boolean.valueOf(z2), str2});
            return;
        }
        StringBuilder sbW2 = aISkuPanelViewModel.W2();
        if (z2) {
            SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) aISkuPanelViewModel.K.d();
            selectedShippingCode = selectedShippingInfo != null ? selectedShippingInfo.getSelectedShippingCode() : null;
        } else {
            selectedShippingCode = null;
        }
        i70.g gVar = aISkuPanelViewModel.c;
        if (gVar != null) {
            androidx.lifecycle.e0<JSONObject> e0Var = aISkuPanelViewModel.i;
            androidx.lifecycle.e0<com.alibaba.arch.h> e0Var2 = aISkuPanelViewModel.k;
            androidx.lifecycle.d0<String> d0Var = aISkuPanelViewModel.V0;
            androidx.lifecycle.e0<String> e0Var3 = aISkuPanelViewModel.R0;
            androidx.lifecycle.e0<JSONObject> e0Var4 = aISkuPanelViewModel.s;
            androidx.lifecycle.e0<Boolean> e0Var5 = aISkuPanelViewModel.l;
            androidx.lifecycle.d0<String> d0Var2 = aISkuPanelViewModel.n;
            if (d0Var2 == null || d0Var2.e()) {
                objD = d0Var2.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(String.class);
                if (obj == null) {
                    obj = b1.a;
                    linkedHashMap.put(String.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD = aq0.a0.a(d0Var2, f0Var, f0Var);
            }
            String str3 = (String) objD;
            if (str3 == null || (string = str3.toString()) == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            String str4 = string;
            androidx.lifecycle.d0<Integer> d0Var3 = aISkuPanelViewModel.j1;
            if (d0Var3 == null || d0Var3.e()) {
                objD2 = d0Var3.d();
            } else {
                LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                Object obj2 = linkedHashMap2.get(Integer.class);
                if (obj2 == null) {
                    obj2 = c1.a;
                    linkedHashMap2.put(Integer.class, obj2);
                }
                androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                objD2 = aq0.a0.a(d0Var3, f0Var2, f0Var2);
            }
            Integer num = (Integer) objD2;
            i70.g.K(gVar, e0Var, e0Var2, d0Var, e0Var3, e0Var4, e0Var5, str4, num != null ? num.toString() : null, aISkuPanelViewModel.D2().H(), aISkuPanelViewModel.D2().R(), aISkuPanelViewModel.D2().h(), aISkuPanelViewModel.d1, aISkuPanelViewModel.D2().D(), aISkuPanelViewModel.D2().E(), aISkuPanelViewModel.D2().A(), aISkuPanelViewModel.D2().B(), aISkuPanelViewModel.o3(), aISkuPanelViewModel.D2().f(), aISkuPanelViewModel.D2().t(), aISkuPanelViewModel.D2().l(), aISkuPanelViewModel.D2().u(), aISkuPanelViewModel.D2().o(), sbW2.toString(), selectedShippingCode, aISkuPanelViewModel.r, aISkuPanelViewModel.i2(), (String) aISkuPanelViewModel.V.d(), str2, aISkuPanelViewModel.e1, 67112960);
        }
    }

    public static /* synthetic */ void w3(AISkuPanelViewModel aISkuPanelViewModel, Context context, String str, int i2, GalaxySKUPropertyValue galaxySKUPropertyValue, int i3) {
        if ((i3 & 4) != 0) {
            i2 = -1;
        }
        if ((i3 & 8) != 0) {
            galaxySKUPropertyValue = null;
        }
        aISkuPanelViewModel.v3(context, str, i2, galaxySKUPropertyValue);
    }

    public final AISkuLocalSyncTrackInfo A1(AISkuLocalSyncTrackInfo aISkuLocalSyncTrackInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-753637510") ? (AISkuLocalSyncTrackInfo) iSurgeon.surgeon$dispatch("-753637510", new Object[]{this, aISkuLocalSyncTrackInfo}) : aISkuLocalSyncTrackInfo;
    }

    @NotNull
    public final androidx.lifecycle.e0<com.alibaba.arch.h> A2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "838034895") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("838034895", new Object[]{this}) : this.j;
    }

    @Nullable
    public final Bundle A3(@Nullable String str) {
        Object objD;
        Object objD2;
        Object objD3;
        Object objD4;
        Object objD5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "476789952")) {
            return (Bundle) iSurgeon.surgeon$dispatch("476789952", new Object[]{this, str});
        }
        androidx.lifecycle.d0<CalculateFreightResult.FreightItem> d0Var = this.M;
        if (d0Var == null || d0Var.e()) {
            objD = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(CalculateFreightResult.FreightItem.class);
            if (obj == null) {
                obj = u.a;
                linkedHashMap.put(CalculateFreightResult.FreightItem.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = aq0.a0.a(d0Var, f0Var, f0Var);
        }
        CalculateFreightResult.FreightItem freightItem = (CalculateFreightResult.FreightItem) objD;
        if (freightItem == null) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) this.i.d();
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("packageDTO") : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        p70.a aVar = InstrumentAPI.support(iSurgeon2, "1459007818") ? (p70.a) iSurgeon2.surgeon$dispatch("1459007818", new Object[]{this}) : (p70.a) this.O.getValue();
        String str2 = freightItem.serviceName;
        androidx.lifecycle.d0<Integer> d0Var2 = this.j1;
        if (!(d0Var2 != null) || d0Var2.e()) {
            objD2 = d0Var2.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj2 = linkedHashMap2.get(Integer.class);
            if (obj2 == null) {
                obj2 = v.a;
                linkedHashMap2.put(Integer.class, obj2);
            }
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
            objD2 = aq0.a0.a(d0Var2, f0Var2, f0Var2);
        }
        Integer num = (Integer) objD2;
        int iIntValue = num != null ? num.intValue() : 1;
        androidx.lifecycle.d0 d0Var3 = this.g1;
        if (d0Var3 == null || d0Var3.e()) {
            objD3 = d0Var3.d();
        } else {
            LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
            Object obj3 = linkedHashMap3.get(Integer.class);
            if (obj3 == null) {
                obj3 = w.a;
                linkedHashMap3.put(Integer.class, obj3);
            }
            androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj3;
            objD3 = aq0.a0.a(d0Var3, f0Var3, f0Var3);
        }
        Integer num2 = (Integer) objD3;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        androidx.lifecycle.d0 d0Var4 = this.h1;
        if (d0Var4 == null || d0Var4.e()) {
            objD4 = d0Var4.d();
        } else {
            LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
            Object obj4 = linkedHashMap4.get(Integer.class);
            if (obj4 == null) {
                obj4 = x.a;
                linkedHashMap4.put(Integer.class, obj4);
            }
            androidx.lifecycle.f0 f0Var4 = (androidx.lifecycle.f0) obj4;
            objD4 = aq0.a0.a(d0Var4, f0Var4, f0Var4);
        }
        Integer num3 = (Integer) objD4;
        int iIntValue3 = num3 != null ? num3.intValue() : -1;
        androidx.lifecycle.d0<String> d0Var5 = this.n;
        if (d0Var5 == null || d0Var5.e()) {
            objD5 = d0Var5.d();
        } else {
            LinkedHashMap linkedHashMap5 = com.alibaba.arch.lifecycle.d.a;
            Object obj5 = linkedHashMap5.get(String.class);
            if (obj5 == null) {
                obj5 = y.a;
                linkedHashMap5.put(String.class, obj5);
            }
            androidx.lifecycle.f0 f0Var5 = (androidx.lifecycle.f0) obj5;
            objD5 = aq0.a0.a(d0Var5, f0Var5, f0Var5);
        }
        return aVar.a(str2, iIntValue, iIntValue2, iIntValue3, str, (String) objD5, jSONObject2);
    }

    public final void B1(@NotNull String str, @NotNull AISkuLinkParamsStub aISkuLinkParamsStub) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "248436007")) {
            iSurgeon.surgeon$dispatch("248436007", new Object[]{this, str, aISkuLinkParamsStub});
            return;
        }
        i70.g gVar = this.c;
        if (gVar != null) {
            gVar.Z(true);
        }
        if (gVar != null) {
            gVar.L(str, aISkuLinkParamsStub, this.i, this.P, this.Q, this.j, this.t, o3(), this.r);
        }
    }

    @NotNull
    public final androidx.lifecycle.d0<SelectedShippingInfo> B2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "784077248") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("784077248", new Object[]{this}) : this.K;
    }

    @Nullable
    public final Bundle B3(@Nullable String str) {
        Object objD;
        Object objD2;
        Object objD3;
        Object objD4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "996323631")) {
            return (Bundle) iSurgeon.surgeon$dispatch("996323631", new Object[]{this, str});
        }
        JSONObject jSONObject = (JSONObject) this.i.d();
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("packageDTO") : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        p70.a aVar = InstrumentAPI.support(iSurgeon2, "1459007818") ? (p70.a) iSurgeon2.surgeon$dispatch("1459007818", new Object[]{this}) : (p70.a) this.O.getValue();
        androidx.lifecycle.d0<Integer> d0Var = this.j1;
        if (!(d0Var != null) || d0Var.e()) {
            objD = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(Integer.class);
            if (obj == null) {
                obj = z.a;
                linkedHashMap.put(Integer.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = aq0.a0.a(d0Var, f0Var, f0Var);
        }
        Integer num = (Integer) objD;
        int iIntValue = num != null ? num.intValue() : 1;
        androidx.lifecycle.d0 d0Var2 = this.g1;
        if (d0Var2 == null || d0Var2.e()) {
            objD2 = d0Var2.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj2 = linkedHashMap2.get(Integer.class);
            if (obj2 == null) {
                obj2 = a0.a;
                linkedHashMap2.put(Integer.class, obj2);
            }
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
            objD2 = aq0.a0.a(d0Var2, f0Var2, f0Var2);
        }
        Integer num2 = (Integer) objD2;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        androidx.lifecycle.d0 d0Var3 = this.h1;
        if (d0Var3 == null || d0Var3.e()) {
            objD3 = d0Var3.d();
        } else {
            LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
            Object obj3 = linkedHashMap3.get(Integer.class);
            if (obj3 == null) {
                obj3 = b0.a;
                linkedHashMap3.put(Integer.class, obj3);
            }
            androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj3;
            objD3 = aq0.a0.a(d0Var3, f0Var3, f0Var3);
        }
        Integer num3 = (Integer) objD3;
        int iIntValue3 = num3 != null ? num3.intValue() : -1;
        androidx.lifecycle.d0<String> d0Var4 = this.n;
        if (d0Var4 == null || d0Var4.e()) {
            objD4 = d0Var4.d();
        } else {
            LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
            Object obj4 = linkedHashMap4.get(String.class);
            if (obj4 == null) {
                obj4 = c0.a;
                linkedHashMap4.put(String.class, obj4);
            }
            androidx.lifecycle.f0 f0Var4 = (androidx.lifecycle.f0) obj4;
            objD4 = aq0.a0.a(d0Var4, f0Var4, f0Var4);
        }
        return aVar.a(null, iIntValue, iIntValue2, iIntValue3, str, (String) objD4, jSONObject2);
    }

    public final boolean C1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "201409468")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("201409468", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @NotNull
    public final LiveData<GalaxySKUPrice> C2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1905858091") ? (LiveData) iSurgeon.surgeon$dispatch("1905858091", new Object[]{this}) : this.W0;
    }

    @Nullable
    public final JSONObject C3(@Nullable String str) {
        String selectedShippingCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436799658")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1436799658", new Object[]{this, str});
        }
        com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
        androidx.lifecycle.e0<JSONObject> e0Var = this.i;
        if (!tVar.d((JSONObject) e0Var.d())) {
            return null;
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) this.U0.d();
        long skuId = galaxySKUInfo != null ? galaxySKUInfo.getSkuId() : 0L;
        String str2 = (String) this.n.d();
        String skuAttr = galaxySKUInfo != null ? galaxySKUInfo.getSkuAttr() : null;
        Integer num = (Integer) this.j1.d();
        if (num == null) {
            num = 1;
        }
        int iIntValue = num.intValue();
        String c2 = tg0.e.q().u().getC();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String str3 = InitSecurityBridge.BLANK_STRING;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        jSONObject2.put("itemId", str2);
        jSONObject2.put("quantity", String.valueOf(iIntValue));
        jSONObject2.put("skuId", String.valueOf(skuId));
        if (skuAttr == null) {
            skuAttr = InitSecurityBridge.BLANK_STRING;
        }
        jSONObject2.put("skuAttr", skuAttr);
        SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) this.K.d();
        if (selectedShippingInfo == null || (selectedShippingCode = selectedShippingInfo.getSelectedShippingCode()) == null) {
            selectedShippingCode = InitSecurityBridge.BLANK_STRING;
        }
        jSONObject2.put("fulfillmentservice", selectedShippingCode);
        String str4 = (String) this.c1.d();
        if (str4 != null) {
            str3 = str4;
        }
        if (str3.length() > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("carAdditionalInfo", str3);
            jSONObject2.put("attributes", linkedHashMap);
        }
        jSONObject.put("eventId", "query");
        jSONObject.put("itemInfo", jSONObject2);
        if (tVar.g((JSONObject) e0Var.d()) || D2().c()) {
            jSONObject.put("siteType", o3() ? "islandPdp" : "island");
        } else if (tVar.e((JSONObject) e0Var.d())) {
            jSONObject.put("siteType", "choicePdp");
        }
        jSONObject.put("shipToCountry", c2);
        IShopCartService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
        JSONObject jSONObjectQueryCart = serviceInstance != null ? serviceInstance.queryCart(jSONObject) : null;
        if (jSONObjectQueryCart != null) {
            List listM = str != null ? kotlin.text.w.M(str, new String[]{"_"}, 0, 6) : null;
            String str5 = listM != null ? (String) kotlin.collections.y.J(0, listM) : null;
            String str6 = listM != null ? (String) kotlin.collections.y.J(1, listM) : null;
            jSONObjectQueryCart.put("actionType", str5);
            jSONObjectQueryCart.put("actionId", str6);
        }
        this.F1.m(jSONObjectQueryCart);
        return jSONObjectQueryCart;
    }

    public final void D1() {
        boolean z2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1148413505")) {
            iSurgeon.surgeon$dispatch("-1148413505", new Object[]{this});
            return;
        }
        androidx.lifecycle.e0<Boolean> e0Var = this.w;
        i70.a aVar = (i70.a) this.y.d();
        if (aVar != null && aVar.b()) {
            z2 = true;
        }
        e0Var.m(Boolean.valueOf(!z2));
    }

    @NotNull
    public final i70.c.a D2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1622225510") ? (i70.c.a) iSurgeon.surgeon$dispatch("-1622225510", new Object[]{this}) : this.a;
    }

    public final void D3(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        Object objD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223142388")) {
            iSurgeon.surgeon$dispatch("-1223142388", new Object[]{this, str, str2, str3, str4});
            return;
        }
        kotlin.jvm.internal.i.f(str, "productId");
        String strN = (String) this.V0.d();
        if (o3()) {
            strN = D2().N();
        }
        String str5 = strN;
        i70.g gVar = this.c;
        if (gVar != null) {
            androidx.lifecycle.e0<JSONObject> e0Var = this.i;
            androidx.lifecycle.e0<List<GalaxyProductDetail.GalaxySkuProperty>> e0Var2 = this.P;
            androidx.lifecycle.e0<List<GalaxySKUPrice>> e0Var3 = this.Q;
            androidx.lifecycle.e0<JSONObject> e0Var4 = this.t;
            String strI2 = i2();
            androidx.lifecycle.d0<Integer> d0Var = this.j1;
            if (d0Var == null || d0Var.e()) {
                objD = d0Var.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(Integer.class);
                if (obj == null) {
                    obj = d0.a;
                    linkedHashMap.put(Integer.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD = aq0.a0.a(d0Var, f0Var, f0Var);
            }
            Integer num = (Integer) objD;
            String string = num != null ? num.toString() : null;
            androidx.lifecycle.e0<com.alibaba.arch.h> e0Var5 = this.j;
            boolean zO3 = o3();
            String strF = D2().f();
            boolean zT = D2().t();
            boolean zL = D2().l();
            boolean zU = D2().u();
            String strO = D2().o();
            SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) this.K.d();
            i70.g.W(gVar, e0Var, e0Var2, e0Var3, str, e0Var4, strI2, str5, string, D2().H(), D2().R(), D2().h(), str2, D2().D(), D2().E(), D2().A(), D2().B(), e0Var5, zO3, strF, zT, zL, zU, strO, selectedShippingInfo != null ? selectedShippingInfo.getSelectedShippingCode() : null, D2().J(), str3, str4, D2().X(), D2().j(), D2().T(), this.e1);
        }
    }

    @NotNull
    public final Map<String, String> E1(@NotNull GalaxySKUInfo galaxySKUInfo) {
        Object objD;
        Object objD2;
        GalaxyAmount displayPrice;
        String str;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998436011")) {
            return (Map) iSurgeon.surgeon$dispatch("-998436011", new Object[]{this, galaxySKUInfo});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        androidx.lifecycle.e0<String> e0Var = this.c1;
        if (!(e0Var instanceof androidx.lifecycle.d0) || e0Var.e()) {
            objD = e0Var.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap2.get(String.class);
            if (obj == null) {
                obj = d1.a;
                linkedHashMap2.put(String.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = android.taobao.windvane.extra.uc.v.a(e0Var, f0Var, f0Var);
        }
        String str2 = (String) objD;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMap.put("carAdditionalInfo", str2);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("spm-pre", this.J);
        linkedHashMap3.put("spm-url", this.I);
        String jSONString = JSON.toJSONString(linkedHashMap3);
        kotlin.jvm.internal.i.e(jSONString, "addSourceChannelStr");
        linkedHashMap.put("addSourceChannel", jSONString);
        JSONObject jSONObject2 = (JSONObject) this.i.d();
        if (jSONObject2 != null && (jSONObject = jSONObject2.getJSONObject("pdpBuyParams")) != null) {
            String jSONString2 = jSONObject.toJSONString();
            kotlin.jvm.internal.i.e(jSONString2, "it.toJSONString()");
            linkedHashMap.put("pdpBuyParams", jSONString2);
        }
        com.aliexpress.android.moduleaisku.util.o oVar = com.aliexpress.android.moduleaisku.util.o.a;
        androidx.lifecycle.d0 d0Var = this.U0;
        if (d0Var == null || d0Var.e()) {
            objD2 = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
            Object obj2 = linkedHashMap4.get(GalaxySKUInfo.class);
            if (obj2 == null) {
                obj2 = e1.a;
                linkedHashMap4.put(GalaxySKUInfo.class, obj2);
            }
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
            objD2 = aq0.a0.a(d0Var, f0Var2, f0Var2);
        }
        GalaxySKUInfo galaxySKUInfo2 = (GalaxySKUInfo) objD2;
        oVar.b(galaxySKUInfo.getSkuId(), (galaxySKUInfo2 == null || (displayPrice = galaxySKUInfo2.getDisplayPrice()) == null || (str = displayPrice.amountCent) == null) ? null : str.toString(), linkedHashMap);
        return linkedHashMap;
    }

    @NotNull
    public final LiveData<String> E2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "727356013") ? (LiveData) iSurgeon.surgeon$dispatch("727356013", new Object[]{this}) : this.p1;
    }

    public final void E3(@Nullable Long l2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1738826499")) {
            iSurgeon.surgeon$dispatch("1738826499", new Object[]{this, "ChangeQuantity", l2});
        } else {
            i70.k.b("Ultron_SKU_Async", "ChangeQuantity", l2.longValue(), null, InitSecurityBridge.BLANK_STRING, null, 40);
        }
    }

    /* JADX WARN: Code duplicated, block: B:167:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:168:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:170:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:172:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:173:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:175:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:177:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:183:0x0312  */
    /* JADX WARN: Code duplicated, block: B:187:0x031a  */
    /* JADX WARN: Code duplicated, block: B:197:0x033f  */
    /* JADX WARN: Code duplicated, block: B:206:0x0356  */
    /* JADX WARN: Code duplicated, block: B:208:0x0361  */
    /* JADX WARN: Code duplicated, block: B:221:0x0396  */
    /* JADX WARN: Code duplicated, block: B:222:0x039a  */
    /* JADX WARN: Code duplicated, block: B:229:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:232:0x03be  */
    /* JADX WARN: Code duplicated, block: B:233:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:235:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:242:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:245:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:246:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:248:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:332:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x0335 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x0133  */
    /* JADX WARN: Code duplicated, block: B:73:0x014f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0154  */
    /* JADX WARN: Code duplicated, block: B:76:0x0158  */
    /* JADX WARN: Code duplicated, block: B:78:0x015e  */
    /* JADX WARN: Code duplicated, block: B:79:0x016a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0170  */
    /* JADX WARN: Code duplicated, block: B:91:0x019d  */
    /* JADX WARN: Code duplicated, block: B:94:0x01af  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:97:0x01bb  */
    /* JADX WARN: Instruction removed from duplicated block: B:175:0x02f2, please report this as an issue */
    public final GalaxySKUPropertyValue[] F1(boolean z2) {
        ArrayList arrayList;
        Object objD;
        GalaxySKUInfo galaxySKUInfo;
        Long lValueOf;
        Object objD2;
        GalaxySKUInfo galaxySKUInfo2;
        String strB;
        Object next;
        Object objD3;
        Object objD4;
        List list;
        List list2;
        GalaxyProductDetail.GalaxySkuPropertyValue galaxySkuPropertyValue;
        JSONObject jSONObject;
        Object next2;
        Object objD5;
        Object objD6;
        String strB2;
        Iterator it;
        Object next3;
        GalaxySKUInfo galaxySKUInfo3;
        List<GalaxySKUPropertyValue> propValueList;
        String strK;
        List<GalaxySKUPropertyValue> propValueList2;
        List<GalaxySKUPropertyValue> propValueList3;
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr;
        ArrayList arrayList2;
        List<GalaxySKUPropertyValue> propValueList4;
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr2;
        int i2;
        boolean z3;
        String parentId;
        Long lI;
        Object objD7;
        Object objD8;
        List list3;
        List list4;
        GalaxyProductDetail.GalaxySkuPropertyValue galaxySkuPropertyValue2;
        JSONObject jSONObject2;
        Object next4;
        List<GalaxySKUPropertyValue> propValueList5;
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr3;
        androidx.lifecycle.d0 d0Var;
        Object objD9;
        GalaxySKUInfo galaxySKUInfoD;
        String strB3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "246535087")) {
            return (GalaxySKUPropertyValue[]) iSurgeon.surgeon$dispatch("246535087", new Object[]{this, Boolean.valueOf(z2)});
        }
        List list5 = (List) this.Y.d();
        LiveData liveData = this.S0;
        if (list5 == null) {
            return (GalaxySKUPropertyValue[]) liveData.d();
        }
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr4 = (GalaxySKUPropertyValue[]) liveData.d();
        if (galaxySKUPropertyValueArr4 != null) {
            arrayList = new ArrayList(galaxySKUPropertyValueArr4.length);
            int length = galaxySKUPropertyValueArr4.length;
            for (int i3 = 0; i3 < length; i3++) {
                GalaxySKUPropertyValue galaxySKUPropertyValue = galaxySKUPropertyValueArr4[i3];
                arrayList.add(galaxySKUPropertyValue != null ? galaxySKUPropertyValue.getParentId() : null);
            }
        } else {
            arrayList = null;
        }
        com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
        androidx.lifecycle.e0<JSONObject> e0Var = this.i;
        boolean zS1 = zVar.s1((JSONObject) e0Var.d());
        androidx.lifecycle.e0<List<GalaxyProductDetail.GalaxySkuProperty>> e0Var2 = this.P;
        androidx.lifecycle.d0 d0Var2 = this.U0;
        com.aliexpress.android.moduleaisku.util.x xVar = com.aliexpress.android.moduleaisku.util.x.a;
        if (!zS1 || x1(true)) {
            String strL = D2().L();
            if (e0Var.d() == null) {
                if (d0Var2 != null || d0Var2.e()) {
                    objD = d0Var2.d();
                } else {
                    LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                    Object obj = linkedHashMap.get(GalaxySKUInfo.class);
                    if (obj == null) {
                        obj = l.a;
                        linkedHashMap.put(GalaxySKUInfo.class, obj);
                    }
                    androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                    objD = aq0.a0.a(d0Var2, f0Var, f0Var);
                }
                galaxySKUInfo = (GalaxySKUInfo) objD;
                if (galaxySKUInfo != null) {
                    lValueOf = Long.valueOf(galaxySKUInfo.getSkuId());
                } else {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    if (d0Var2 != null || d0Var2.e()) {
                        objD2 = d0Var2.d();
                    } else {
                        LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                        Object obj2 = linkedHashMap2.get(GalaxySKUInfo.class);
                        if (obj2 == null) {
                            obj2 = m.a;
                            linkedHashMap2.put(GalaxySKUInfo.class, obj2);
                        }
                        androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                        objD2 = aq0.a0.a(d0Var2, f0Var2, f0Var2);
                    }
                    galaxySKUInfo2 = (GalaxySKUInfo) objD2;
                    if (galaxySKUInfo2 != null) {
                        strB = com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfo2);
                        strL = strB;
                    } else {
                        strL = null;
                    }
                } else if (D2().L() != null) {
                    strL = D2().L();
                }
            } else {
                JSONObject jSONObject3 = (JSONObject) e0Var.d();
                if ((jSONObject3 != null ? jSONObject3.getString("selectedSkuId") : null) != null) {
                    JSONObject jSONObject4 = (JSONObject) e0Var.d();
                    if (jSONObject4 != null) {
                        strB = jSONObject4.getString("selectedSkuId");
                        strL = strB;
                    } else {
                        strL = null;
                    }
                } else {
                    if (d0Var2 != null) {
                        objD = d0Var2.d();
                    } else {
                        objD = d0Var2.d();
                    }
                    galaxySKUInfo = (GalaxySKUInfo) objD;
                    if (galaxySKUInfo != null) {
                        lValueOf = Long.valueOf(galaxySKUInfo.getSkuId());
                    } else {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        if (d0Var2 != null) {
                            objD2 = d0Var2.d();
                        } else {
                            objD2 = d0Var2.d();
                        }
                        galaxySKUInfo2 = (GalaxySKUInfo) objD2;
                        if (galaxySKUInfo2 != null) {
                            strB = com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfo2);
                            strL = strB;
                        } else {
                            strL = null;
                        }
                    } else if (D2().L() != null) {
                        strL = D2().L();
                    }
                }
            }
            Iterator it2 = list5.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!kotlin.jvm.internal.i.a(String.valueOf(((GalaxySKUInfo) next).getSkuId()), strL));
            GalaxySKUInfo galaxySKUInfo4 = (GalaxySKUInfo) next;
            if ((galaxySKUInfo4 != null ? galaxySKUInfo4.getPropValueList() : null) == null) {
                int i4 = 0;
                String strK2 = D2().K();
                List listM = strK2 != null ? kotlin.text.w.M(strK2, new String[]{","}, 0, 6) : null;
                boolean z4 = e0Var2 instanceof androidx.lifecycle.d0;
                if (!z4 || e0Var2.e()) {
                    objD3 = e0Var2.d();
                } else {
                    LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
                    Object obj3 = linkedHashMap3.get(List.class);
                    if (obj3 == null) {
                        obj3 = n.a;
                        linkedHashMap3.put(List.class, obj3);
                    }
                    androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj3;
                    objD3 = android.taobao.windvane.extra.uc.v.a(e0Var2, f0Var3, f0Var3);
                }
                List list6 = (List) objD3;
                GalaxySKUPropertyValue[] galaxySKUPropertyValueArr5 = new GalaxySKUPropertyValue[list6 != null ? list6.size() : 0];
                if (!z4 || e0Var2.e()) {
                    objD4 = e0Var2.d();
                } else {
                    LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
                    Object obj4 = linkedHashMap4.get(List.class);
                    if (obj4 == null) {
                        obj4 = o.a;
                        linkedHashMap4.put(List.class, obj4);
                    }
                    androidx.lifecycle.f0 f0Var4 = (androidx.lifecycle.f0) obj4;
                    objD4 = android.taobao.windvane.extra.uc.v.a(e0Var2, f0Var4, f0Var4);
                }
                List list7 = (List) objD4;
                if (list7 != null) {
                    for (Object obj5 : list7) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            kotlin.collections.r.l();
                            throw null;
                        }
                        GalaxyProductDetail.GalaxySkuProperty galaxySkuProperty = (GalaxyProductDetail.GalaxySkuProperty) obj5;
                        if (listM == null || listM.size() != list7.size()) {
                            list = listM;
                            list2 = list7;
                        } else {
                            String str = (String) listM.get(i4);
                            ArrayList<GalaxyProductDetail.GalaxySkuPropertyValue> arrayList3 = galaxySkuProperty.skuPropertyValues;
                            if (arrayList3 != null) {
                                Iterator<T> it3 = arrayList3.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        list = listM;
                                        list2 = list7;
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it3.next();
                                    list = listM;
                                    list2 = list7;
                                    if (kotlin.jvm.internal.i.a(String.valueOf(((GalaxyProductDetail.GalaxySkuPropertyValue) next2).propertyValueId), str)) {
                                        break;
                                    }
                                    listM = list;
                                    list7 = list2;
                                }
                                galaxySkuPropertyValue = (GalaxyProductDetail.GalaxySkuPropertyValue) next2;
                            } else {
                                list = listM;
                                list2 = list7;
                                galaxySkuPropertyValue = null;
                            }
                            if (galaxySkuPropertyValue != null) {
                                String strValueOf = String.valueOf(galaxySkuProperty.skuPropertyId);
                                boolean z5 = galaxySkuProperty.showTypeColor;
                                JSONObject jSONObject5 = (JSONObject) e0Var.d();
                                W3(xVar.c(galaxySkuPropertyValue, strValueOf, z5, (jSONObject5 == null || (jSONObject = jSONObject5.getJSONObject("i18n")) == null) ? null : jSONObject.getString("sku_hot_image")), galaxySKUPropertyValueArr5);
                            }
                        }
                        listM = list;
                        i4 = i5;
                        list7 = list2;
                    }
                    kotlin.l lVar = kotlin.l.a;
                }
                return galaxySKUPropertyValueArr5;
            }
            List<GalaxySKUPropertyValue> propValueList6 = galaxySKUInfo4.getPropValueList();
            if (propValueList6 != null) {
                return (GalaxySKUPropertyValue[]) propValueList6.toArray(new GalaxySKUPropertyValue[0]);
            }
        } else {
            String strL2 = D2().L();
            if (e0Var.d() != null) {
                JSONObject jSONObject6 = (JSONObject) e0Var.d();
                if ((jSONObject6 != null ? jSONObject6.getString("selectedSkuId") : null) != null) {
                    JSONObject jSONObject7 = (JSONObject) e0Var.d();
                    if (jSONObject7 != null) {
                        strB2 = jSONObject7.getString("selectedSkuId");
                        strL2 = strB2;
                    } else {
                        strL2 = null;
                    }
                }
                it = list5.iterator();
                do {
                    if (it.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it.next();
                } while (!kotlin.jvm.internal.i.a(String.valueOf(((GalaxySKUInfo) next3).getSkuId()), strL2));
                galaxySKUInfo3 = (GalaxySKUInfo) next3;
                if (galaxySKUInfo3 != null) {
                    propValueList = galaxySKUInfo3.getPropValueList();
                } else {
                    propValueList = null;
                }
                if (propValueList == null) {
                    galaxySKUInfo3 = galaxySKUInfo3;
                    liveData = liveData;
                } else {
                    propValueList5 = galaxySKUInfo3.getPropValueList();
                    if (propValueList5 != null) {
                        galaxySKUPropertyValueArr3 = (GalaxySKUPropertyValue[]) propValueList5.toArray(new GalaxySKUPropertyValue[0]);
                    } else {
                        galaxySKUPropertyValueArr3 = null;
                    }
                    this.c0 = galaxySKUPropertyValueArr3;
                    if (galaxySKUPropertyValueArr3 != null) {
                        AISkuSelectHelper aISkuSelectHelper = AISkuSelectHelper.a;
                        d0Var = this.X;
                        if (d0Var != null || d0Var.e()) {
                            liveData = liveData;
                            objD9 = d0Var.d();
                        } else {
                            LinkedHashMap linkedHashMap5 = com.alibaba.arch.lifecycle.d.a;
                            Object obj6 = linkedHashMap5.get(Boolean.class);
                            if (obj6 == null) {
                                p pVar = p.a;
                                linkedHashMap5.put(Boolean.class, pVar);
                                obj6 = pVar;
                            }
                            androidx.lifecycle.f0 f0Var5 = (androidx.lifecycle.f0) obj6;
                            objD9 = aq0.a0.a(d0Var, f0Var5, f0Var5);
                        }
                        galaxySKUInfoD = aISkuSelectHelper.d(galaxySKUPropertyValueArr3, list5, (Boolean) objD9);
                        this.C0 = galaxySKUInfoD;
                        if (galaxySKUInfoD != null) {
                            strB3 = com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfoD);
                        } else {
                            strB3 = null;
                        }
                        this.Z = strB3;
                        kotlin.l lVar2 = kotlin.l.a;
                    } else {
                        galaxySKUInfo3 = galaxySKUInfo3;
                        liveData = liveData;
                    }
                }
                strK = D2().K();
                if (strK == null && strK.length() > 0 && !z2) {
                    String strK3 = D2().K();
                    List listM2 = strK3 != null ? kotlin.text.w.M(strK3, new String[]{","}, 0, 6) : null;
                    boolean z6 = e0Var2 instanceof androidx.lifecycle.d0;
                    if (!z6 || e0Var2.e()) {
                        objD7 = e0Var2.d();
                    } else {
                        LinkedHashMap linkedHashMap6 = com.alibaba.arch.lifecycle.d.a;
                        Object obj7 = linkedHashMap6.get(List.class);
                        if (obj7 == null) {
                            obj7 = j.a;
                            linkedHashMap6.put(List.class, obj7);
                        }
                        androidx.lifecycle.f0 f0Var6 = (androidx.lifecycle.f0) obj7;
                        objD7 = android.taobao.windvane.extra.uc.v.a(e0Var2, f0Var6, f0Var6);
                    }
                    List list8 = (List) objD7;
                    GalaxySKUPropertyValue[] galaxySKUPropertyValueArr6 = new GalaxySKUPropertyValue[list8 != null ? list8.size() : 0];
                    if (!z6 || e0Var2.e()) {
                        objD8 = e0Var2.d();
                    } else {
                        LinkedHashMap linkedHashMap7 = com.alibaba.arch.lifecycle.d.a;
                        Object obj8 = linkedHashMap7.get(List.class);
                        if (obj8 == null) {
                            obj8 = k.a;
                            linkedHashMap7.put(List.class, obj8);
                        }
                        androidx.lifecycle.f0 f0Var7 = (androidx.lifecycle.f0) obj8;
                        objD8 = android.taobao.windvane.extra.uc.v.a(e0Var2, f0Var7, f0Var7);
                    }
                    List list9 = (List) objD8;
                    if (list9 != null) {
                        int i6 = 0;
                        for (Object obj9 : list9) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                kotlin.collections.r.l();
                                throw null;
                            }
                            GalaxyProductDetail.GalaxySkuProperty galaxySkuProperty2 = (GalaxyProductDetail.GalaxySkuProperty) obj9;
                            if (listM2 == null || listM2.size() != list9.size()) {
                                list3 = listM2;
                                list4 = list9;
                            } else {
                                String str2 = (String) listM2.get(i6);
                                ArrayList<GalaxyProductDetail.GalaxySkuPropertyValue> arrayList4 = galaxySkuProperty2.skuPropertyValues;
                                if (arrayList4 != null) {
                                    Iterator<T> it4 = arrayList4.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            list3 = listM2;
                                            list4 = list9;
                                            next4 = null;
                                            break;
                                        }
                                        next4 = it4.next();
                                        list3 = listM2;
                                        list4 = list9;
                                        if (kotlin.jvm.internal.i.a(String.valueOf(((GalaxyProductDetail.GalaxySkuPropertyValue) next4).propertyValueId), str2)) {
                                            break;
                                        }
                                        listM2 = list3;
                                        list9 = list4;
                                    }
                                    galaxySkuPropertyValue2 = (GalaxyProductDetail.GalaxySkuPropertyValue) next4;
                                } else {
                                    list3 = listM2;
                                    list4 = list9;
                                    galaxySkuPropertyValue2 = null;
                                }
                                if (galaxySkuPropertyValue2 != null) {
                                    String strValueOf2 = String.valueOf(galaxySkuProperty2.skuPropertyId);
                                    boolean z7 = galaxySkuProperty2.showTypeColor;
                                    JSONObject jSONObject8 = (JSONObject) e0Var.d();
                                    W3(xVar.c(galaxySkuPropertyValue2, strValueOf2, z7, (jSONObject8 == null || (jSONObject2 = jSONObject8.getJSONObject("i18n")) == null) ? null : jSONObject2.getString("sku_hot_image")), galaxySKUPropertyValueArr6);
                                }
                            }
                            listM2 = list3;
                            i6 = i7;
                            list9 = list4;
                        }
                        kotlin.l lVar3 = kotlin.l.a;
                    }
                    return galaxySKUPropertyValueArr6;
                }
                if (galaxySKUInfo3 != null) {
                    propValueList2 = galaxySKUInfo3.getPropValueList();
                } else {
                    propValueList2 = null;
                }
                if (propValueList2 != null) {
                    return (GalaxySKUPropertyValue[]) liveData.d();
                }
                propValueList3 = galaxySKUInfo3.getPropValueList();
                if (propValueList3 != null) {
                    galaxySKUPropertyValueArr = (GalaxySKUPropertyValue[]) propValueList3.toArray(new GalaxySKUPropertyValue[0]);
                } else {
                    galaxySKUPropertyValueArr = null;
                }
                if (galaxySKUPropertyValueArr != null) {
                    arrayList2 = new ArrayList(galaxySKUPropertyValueArr.length);
                    for (GalaxySKUPropertyValue galaxySKUPropertyValue2 : galaxySKUPropertyValueArr) {
                        if (galaxySKUPropertyValue2.getParentId() != null || arrayList == null) {
                            z3 = true;
                        } else {
                            z3 = true;
                            if (arrayList.contains(galaxySKUPropertyValue2.getParentId())) {
                            }
                            arrayList2.add(galaxySKUPropertyValue2);
                        }
                        if (galaxySKUPropertyValue2.useImageType() == z3 && ((parentId = galaxySKUPropertyValue2.getParentId()) == null || (lI = kotlin.text.s.i(parentId)) == null || lI.longValue() != 200007763)) {
                            galaxySKUPropertyValue2 = null;
                        }
                        arrayList2.add(galaxySKUPropertyValue2);
                    }
                } else {
                    arrayList2 = null;
                }
                if (arrayList2 == null && (galaxySKUPropertyValueArr2 = (GalaxySKUPropertyValue[]) arrayList2.toArray(new GalaxySKUPropertyValue[0])) != null) {
                    return galaxySKUPropertyValueArr2;
                }
                propValueList4 = galaxySKUInfo3.getPropValueList();
                if (propValueList4 != null) {
                    return (GalaxySKUPropertyValue[]) propValueList4.toArray(new GalaxySKUPropertyValue[0]);
                }
            }
            if (d0Var2 == null || d0Var2.e()) {
                objD5 = d0Var2.d();
            } else {
                LinkedHashMap linkedHashMap8 = com.alibaba.arch.lifecycle.d.a;
                Object obj10 = linkedHashMap8.get(GalaxySKUInfo.class);
                if (obj10 == null) {
                    obj10 = h.a;
                    linkedHashMap8.put(GalaxySKUInfo.class, obj10);
                }
                androidx.lifecycle.f0 f0Var8 = (androidx.lifecycle.f0) obj10;
                objD5 = aq0.a0.a(d0Var2, f0Var8, f0Var8);
            }
            GalaxySKUInfo galaxySKUInfo5 = (GalaxySKUInfo) objD5;
            if ((galaxySKUInfo5 != null ? Long.valueOf(galaxySKUInfo5.getSkuId()) : null) != null) {
                if (d0Var2 == null || d0Var2.e()) {
                    objD6 = d0Var2.d();
                } else {
                    LinkedHashMap linkedHashMap9 = com.alibaba.arch.lifecycle.d.a;
                    Object obj11 = linkedHashMap9.get(GalaxySKUInfo.class);
                    if (obj11 == null) {
                        obj11 = i.a;
                        linkedHashMap9.put(GalaxySKUInfo.class, obj11);
                    }
                    androidx.lifecycle.f0 f0Var9 = (androidx.lifecycle.f0) obj11;
                    objD6 = aq0.a0.a(d0Var2, f0Var9, f0Var9);
                }
                GalaxySKUInfo galaxySKUInfo6 = (GalaxySKUInfo) objD6;
                if (galaxySKUInfo6 != null) {
                    strB2 = com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfo6);
                    strL2 = strB2;
                } else {
                    strL2 = null;
                }
            } else if (D2().L() != null) {
                strL2 = D2().L();
            }
            it = list5.iterator();
            do {
                if (it.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it.next();
            } while (!kotlin.jvm.internal.i.a(String.valueOf(((GalaxySKUInfo) next3).getSkuId()), strL2));
            galaxySKUInfo3 = (GalaxySKUInfo) next3;
            if (galaxySKUInfo3 != null) {
                propValueList = galaxySKUInfo3.getPropValueList();
            } else {
                propValueList = null;
            }
            if (propValueList == null) {
                galaxySKUInfo3 = galaxySKUInfo3;
                liveData = liveData;
            } else {
                propValueList5 = galaxySKUInfo3.getPropValueList();
                if (propValueList5 != null) {
                    galaxySKUPropertyValueArr3 = (GalaxySKUPropertyValue[]) propValueList5.toArray(new GalaxySKUPropertyValue[0]);
                } else {
                    galaxySKUPropertyValueArr3 = null;
                }
                this.c0 = galaxySKUPropertyValueArr3;
                if (galaxySKUPropertyValueArr3 != null) {
                    AISkuSelectHelper aISkuSelectHelper2 = AISkuSelectHelper.a;
                    d0Var = this.X;
                    if (d0Var != null) {
                        liveData = liveData;
                        objD9 = d0Var.d();
                    } else {
                        liveData = liveData;
                        objD9 = d0Var.d();
                    }
                    galaxySKUInfoD = aISkuSelectHelper2.d(galaxySKUPropertyValueArr3, list5, (Boolean) objD9);
                    this.C0 = galaxySKUInfoD;
                    if (galaxySKUInfoD != null) {
                        strB3 = com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfoD);
                    } else {
                        strB3 = null;
                    }
                    this.Z = strB3;
                    kotlin.l lVar4 = kotlin.l.a;
                } else {
                    galaxySKUInfo3 = galaxySKUInfo3;
                    liveData = liveData;
                }
            }
            strK = D2().K();
            if (strK == null) {
            }
            if (galaxySKUInfo3 != null) {
                propValueList2 = galaxySKUInfo3.getPropValueList();
            } else {
                propValueList2 = null;
            }
            if (propValueList2 != null) {
                return (GalaxySKUPropertyValue[]) liveData.d();
            }
            propValueList3 = galaxySKUInfo3.getPropValueList();
            if (propValueList3 != null) {
                galaxySKUPropertyValueArr = (GalaxySKUPropertyValue[]) propValueList3.toArray(new GalaxySKUPropertyValue[0]);
            } else {
                galaxySKUPropertyValueArr = null;
            }
            if (galaxySKUPropertyValueArr != null) {
                arrayList2 = new ArrayList(galaxySKUPropertyValueArr.length);
                while (i2 < r3) {
                    if (galaxySKUPropertyValue2.getParentId() != null) {
                        z3 = true;
                        if (galaxySKUPropertyValue2.useImageType() == z3) {
                            galaxySKUPropertyValue2 = null;
                        }
                    } else {
                        z3 = true;
                        if (galaxySKUPropertyValue2.useImageType() == z3) {
                            galaxySKUPropertyValue2 = null;
                        }
                    }
                    arrayList2.add(galaxySKUPropertyValue2);
                }
            } else {
                arrayList2 = null;
            }
            if (arrayList2 == null) {
            }
            propValueList4 = galaxySKUInfo3.getPropValueList();
            if (propValueList4 != null) {
                return (GalaxySKUPropertyValue[]) propValueList4.toArray(new GalaxySKUPropertyValue[0]);
            }
        }
        return null;
    }

    @NotNull
    public final androidx.lifecycle.d0<String> F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "892477429") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("892477429", new Object[]{this}) : this.n;
    }

    public final void F3(@NotNull String str, @NotNull AISkuLinkParamsStub aISkuLinkParamsStub) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1541047625")) {
            iSurgeon.surgeon$dispatch("-1541047625", new Object[]{this, str, aISkuLinkParamsStub});
        } else {
            kotlin.jvm.internal.i.f(aISkuLinkParamsStub, "linkParams");
            EventCenter.b().d(EventBean.build(EventType.build("superLinkEvent", 1800), aISkuLinkParamsStub));
        }
    }

    @Nullable
    public final String G1() {
        AISkuBottomBarButtons aISkuBottomBarButtons;
        List<AISkuBottomBarButtons> buttons;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "638636289")) {
            return (String) iSurgeon.surgeon$dispatch("638636289", new Object[]{this});
        }
        try {
            JSONObject jSONObject = this.D1;
            if (jSONObject == null) {
                Result.constructor-impl((Object) null);
                return null;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("right");
            AISkuBottomBarRight aISkuBottomBarRight = jSONObject2 != null ? (AISkuBottomBarRight) jSONObject2.toJavaObject(AISkuBottomBarRight.class) : null;
            if (aISkuBottomBarRight == null || (buttons = aISkuBottomBarRight.getButtons()) == null) {
                aISkuBottomBarButtons = null;
            } else {
                Iterator<T> it = buttons.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!kotlin.jvm.internal.i.a(((AISkuBottomBarButtons) next).type, "addToCart"));
                aISkuBottomBarButtons = (AISkuBottomBarButtons) next;
            }
            if (aISkuBottomBarButtons != null) {
                return ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).bgStartColor;
            }
            return null;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @NotNull
    public final androidx.lifecycle.e0<Boolean> G2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1100502772") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1100502772", new Object[]{this}) : this.G1;
    }

    public final void G3(@NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1540089599")) {
            iSurgeon.surgeon$dispatch("1540089599", new Object[]{this, list});
        } else {
            kotlin.jvm.internal.i.f(list, "bottomBarPromotionTextList");
            this.B1.m(list);
        }
    }

    @NotNull
    public final androidx.lifecycle.d0<com.alibaba.arch.i<AISkuAddToShopcartResultPdpExtend>> H1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1679152769") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("1679152769", new Object[]{this}) : this.u1;
    }

    @NotNull
    public final androidx.lifecycle.d0<Integer> H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-814287388") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("-814287388", new Object[]{this}) : this.j1;
    }

    public final void H3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597797567")) {
            iSurgeon.surgeon$dispatch("597797567", new Object[]{this});
        } else {
            this.A1.m(Boolean.TRUE);
        }
    }

    public final int I1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-174910200") ? ((Integer) iSurgeon.surgeon$dispatch("-174910200", new Object[]{this})).intValue() : this.E1;
    }

    @NotNull
    public final LiveData<c2> I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-862619754") ? (LiveData) iSurgeon.surgeon$dispatch("-862619754", new Object[]{this}) : this.k1;
    }

    public final void I3(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1434865688")) {
            iSurgeon.surgeon$dispatch("-1434865688", new Object[]{this, jSONObject});
        } else {
            this.D1 = jSONObject;
        }
    }

    @NotNull
    public final androidx.lifecycle.d0<String> J1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1891765054") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("1891765054", new Object[]{this}) : this.y1;
    }

    @NotNull
    public final String J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "334388822") ? (String) iSurgeon.surgeon$dispatch("334388822", new Object[]{this}) : this.m;
    }

    public final void J3(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1811620885")) {
            iSurgeon.surgeon$dispatch("1811620885", new Object[]{this, str});
        } else {
            this.r = str;
        }
    }

    @NotNull
    public final q70.a K1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-655040068") ? (q70.a) iSurgeon.surgeon$dispatch("-655040068", new Object[]{this}) : (q70.a) this.e.getValue();
    }

    @NotNull
    public final androidx.lifecycle.d0<Boolean> K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1565501312") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("1565501312", new Object[]{this}) : this.z1;
    }

    public final void K3(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-364445212")) {
            iSurgeon.surgeon$dispatch("-364445212", new Object[]{this, str});
        } else {
            this.z = str;
        }
    }

    @NotNull
    public final androidx.lifecycle.e0<com.alibaba.arch.h> L1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1320450") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1320450", new Object[]{this}) : this.k;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<Boolean>> L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1909044360") ? (LiveData) iSurgeon.surgeon$dispatch("-1909044360", new Object[]{this}) : this.t1;
    }

    public final void L3(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2100436376")) {
            iSurgeon.surgeon$dispatch("2100436376", new Object[]{this, str});
        } else {
            this.d1 = str;
        }
    }

    @NotNull
    public final androidx.lifecycle.e0<JSONObject> M1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1318487450") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1318487450", new Object[]{this}) : this.s;
    }

    @NotNull
    public final androidx.lifecycle.e0<Boolean> M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1880262828") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1880262828", new Object[]{this}) : this.A1;
    }

    public final void M3(@Nullable GalaxySKUPropertyValue[] galaxySKUPropertyValueArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-667481133")) {
            iSurgeon.surgeon$dispatch("-667481133", new Object[]{this, galaxySKUPropertyValueArr});
        } else {
            this.c0 = galaxySKUPropertyValueArr;
        }
    }

    @NotNull
    public final q70.h N2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-5232384") ? (q70.h) iSurgeon.surgeon$dispatch("-5232384", new Object[]{this}) : (q70.h) this.f.getValue();
    }

    public final void N3(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-779369664")) {
            iSurgeon.surgeon$dispatch("-779369664", new Object[]{this, str});
        } else {
            this.Z = str;
        }
    }

    @NotNull
    public final Pair<GalaxySKUProperty, Integer> O2(@Nullable String str) {
        Object objD;
        Object objD2;
        Object objD3;
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1035799886")) {
            return (Pair) iSurgeon.surgeon$dispatch("1035799886", new Object[]{this, str});
        }
        androidx.lifecycle.d0 d0Var = this.b1;
        if (!(d0Var != null) || d0Var.e()) {
            objD = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(List.class);
            if (obj == null) {
                obj = r.a;
                linkedHashMap.put(List.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = aq0.a0.a(d0Var, f0Var, f0Var);
        }
        if (objD == null) {
            List list = (List) this.P.d();
            com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
            androidx.lifecycle.e0<JSONObject> e0Var = this.i;
            if (!(e0Var instanceof androidx.lifecycle.d0) || e0Var.e()) {
                objD3 = e0Var.d();
            } else {
                LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                Object obj2 = linkedHashMap2.get(JSONObject.class);
                if (obj2 == null) {
                    obj2 = s.a;
                    linkedHashMap2.put(JSONObject.class, obj2);
                }
                androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                objD3 = android.taobao.windvane.extra.uc.v.a(e0Var, f0Var2, f0Var2);
            }
            for (Object obj3 : com.aliexpress.android.moduleaisku.util.x.a.b(list, tVar.b((JSONObject) objD3), (JSONObject) e0Var.d())) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                GalaxySKUProperty galaxySKUProperty = (GalaxySKUProperty) obj3;
                if (kotlin.jvm.internal.i.a(galaxySKUProperty.getSkuPropertyId(), str)) {
                    return new Pair<>(galaxySKUProperty, Integer.valueOf(i2));
                }
                i2 = i3;
            }
        } else {
            if (d0Var == null || d0Var.e()) {
                objD2 = d0Var.d();
            } else {
                LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
                Object obj4 = linkedHashMap3.get(List.class);
                if (obj4 == null) {
                    obj4 = t.a;
                    linkedHashMap3.put(List.class, obj4);
                }
                androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj4;
                objD2 = aq0.a0.a(d0Var, f0Var3, f0Var3);
            }
            List list2 = (List) objD2;
            if (list2 != null) {
                for (Object obj5 : list2) {
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        kotlin.collections.r.l();
                        throw null;
                    }
                    GalaxySKUProperty galaxySKUProperty2 = (GalaxySKUProperty) obj5;
                    if (kotlin.jvm.internal.i.a(galaxySKUProperty2.getSkuPropertyId(), str)) {
                        return new Pair<>(galaxySKUProperty2, Integer.valueOf(i2));
                    }
                    i2 = i4;
                }
            }
        }
        return new Pair<>((Object) null, -1);
    }

    public final void O3(@Nullable GalaxySKUInfo galaxySKUInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-891936499")) {
            iSurgeon.surgeon$dispatch("-891936499", new Object[]{this, galaxySKUInfo});
        } else {
            this.C0 = galaxySKUInfo;
        }
    }

    @NotNull
    public final LiveData<GalaxySKUPropertyValue> P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1222564070") ? (LiveData) iSurgeon.surgeon$dispatch("1222564070", new Object[]{this}) : this.q1;
    }

    public final void P3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1787962237")) {
            iSurgeon.surgeon$dispatch("1787962237", new Object[]{this, Boolean.TRUE});
        }
    }

    @NotNull
    public final LiveData<List<AHETemplateItem>> Q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-941040804") ? (LiveData) iSurgeon.surgeon$dispatch("-941040804", new Object[]{this}) : this.A;
    }

    @NotNull
    public final LiveData<GalaxySKUInfo> Q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-539164239") ? (LiveData) iSurgeon.surgeon$dispatch("-539164239", new Object[]{this}) : this.U0;
    }

    public final void Q3(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "729522458")) {
            iSurgeon.surgeon$dispatch("729522458", new Object[]{this, jSONObject});
        } else {
            this.q = jSONObject;
        }
    }

    @NotNull
    public final androidx.lifecycle.e0<com.alibaba.arch.lifecycle.b<Set<String>>> R1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1834966927") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1834966927", new Object[]{this}) : this.D;
    }

    @NotNull
    public final androidx.lifecycle.d0<CalculateFreightResult.FreightItem> R2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1402188380") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("-1402188380", new Object[]{this}) : this.M;
    }

    public final void R3(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118180206")) {
            iSurgeon.surgeon$dispatch("-2118180206", new Object[]{this, jSONObject});
        } else {
            this.V.m(jSONObject != null ? jSONObject.getString("pdp2pdpParam") : null);
        }
    }

    @NotNull
    public final androidx.lifecycle.d0<com.alibaba.arch.i<JSONObject>> S1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-946372235") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("-946372235", new Object[]{this}) : this.w1;
    }

    @NotNull
    public final LiveData<GalaxySKUPropertyValue> S2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-70535598") ? (LiveData) iSurgeon.surgeon$dispatch("-70535598", new Object[]{this}) : this.n1;
    }

    public final void S3(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "84534419")) {
            iSurgeon.surgeon$dispatch("84534419", new Object[]{this, str});
        } else {
            this.J = str;
        }
    }

    @NotNull
    public final androidx.lifecycle.e0<Integer> T2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "699901760") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("699901760", new Object[]{this}) : this.g1;
    }

    public final void T3(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1631991481")) {
            iSurgeon.surgeon$dispatch("-1631991481", new Object[]{this, str});
        } else {
            this.I = str;
        }
    }

    @NotNull
    public final q70.c U1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-32447854") ? (q70.c) iSurgeon.surgeon$dispatch("-32447854", new Object[]{this}) : (q70.c) this.h.getValue();
    }

    @NotNull
    public final androidx.lifecycle.d0<JSONObject> U2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2117862935") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("-2117862935", new Object[]{this}) : this.a1;
    }

    public final void U3(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "591799441")) {
            iSurgeon.surgeon$dispatch("591799441", new Object[]{this, str});
        } else {
            this.e1 = str;
        }
    }

    @NotNull
    public final n2<List<String>> V1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1228344999") ? (n2) iSurgeon.surgeon$dispatch("-1228344999", new Object[]{this}) : this.B1;
    }

    @NotNull
    public final androidx.lifecycle.d0<String> V2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "869635906") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("869635906", new Object[]{this}) : this.V0;
    }

    public final void V3(@Nullable FragmentManager fragmentManager) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutInt;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-67720085")) {
            iSurgeon.surgeon$dispatch("-67720085", new Object[]{this, fragmentManager, Boolean.TRUE});
            return;
        }
        com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
        androidx.lifecycle.e0<JSONObject> e0Var = this.i;
        if (tVar.f((JSONObject) e0Var.d())) {
            JSONObject jSONObject2 = (JSONObject) e0Var.d();
            int intValue = (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("bottomBarExtraInfo")) == null) ? 0 : jSONObject.getIntValue("collectTipsLayerThreshold");
            AEApp aEApp = com.aidc.immortal.a.a;
            SharedPreferences sharedPreferences = aEApp != null ? aEApp.getSharedPreferences("detail_choice2_layer", 0) : null;
            int i2 = sharedPreferences != null ? sharedPreferences.getInt("layerPopCount", 0) : 0;
            if (i2 < intValue) {
                IShopCartService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
                JSONObject jSONObjectC3 = C3(null);
                if (jSONObjectC3 != null && serviceInstance != null) {
                    serviceInstance.showChoice2ProgressDialog(fragmentManager, jSONObjectC3);
                }
            }
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutInt = editorEdit.putInt("layerPopCount", i2 + 1)) == null) {
                return;
            }
            editorPutInt.apply();
        }
    }

    @Nullable
    public final JSONObject W1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1480870684") ? (JSONObject) iSurgeon.surgeon$dispatch("1480870684", new Object[]{this}) : this.D1;
    }

    public final StringBuilder W2() {
        Object objD;
        String parentId;
        Long lI;
        Object objD2;
        String string;
        JSONObject jSONObject;
        String parentId2;
        Long lI2;
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807074099")) {
            return (StringBuilder) iSurgeon.surgeon$dispatch("-807074099", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
        androidx.lifecycle.e0<JSONObject> e0Var = this.i;
        if (zVar.s1((JSONObject) e0Var.d())) {
            GalaxySKUPropertyValue[] galaxySKUPropertyValueArr = this.c0;
            if (galaxySKUPropertyValueArr != null) {
                int length = galaxySKUPropertyValueArr.length;
                for (int i3 = 0; i3 < length; i3++) {
                    GalaxySKUPropertyValue galaxySKUPropertyValue = galaxySKUPropertyValueArr[i3];
                    if (galaxySKUPropertyValue == null || (parentId2 = galaxySKUPropertyValue.getParentId()) == null || (lI2 = kotlin.text.s.i(parentId2)) == null || lI2.longValue() != 200007763) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(galaxySKUPropertyValue != null ? galaxySKUPropertyValue.getParentId() : null);
                        sb2.append(':');
                        sb2.append(galaxySKUPropertyValue != null ? galaxySKUPropertyValue.getPropertyValueId() : null);
                        linkedHashSet.add(sb2.toString());
                    }
                }
            }
        } else {
            androidx.lifecycle.d0<GalaxySKUPropertyValue[]> d0Var = this.S0;
            if (d0Var == null || d0Var.e()) {
                objD = d0Var.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(GalaxySKUPropertyValue[].class);
                if (obj == null) {
                    obj = f1.a;
                    linkedHashMap.put(GalaxySKUPropertyValue[].class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD = aq0.a0.a(d0Var, f0Var, f0Var);
            }
            GalaxySKUPropertyValue[] galaxySKUPropertyValueArr2 = (GalaxySKUPropertyValue[]) objD;
            if (galaxySKUPropertyValueArr2 != null) {
                int length2 = galaxySKUPropertyValueArr2.length;
                for (int i4 = 0; i4 < length2; i4++) {
                    GalaxySKUPropertyValue galaxySKUPropertyValue2 = galaxySKUPropertyValueArr2[i4];
                    if (galaxySKUPropertyValue2 == null || (parentId = galaxySKUPropertyValue2.getParentId()) == null || (lI = kotlin.text.s.i(parentId)) == null || lI.longValue() != 200007763) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(galaxySKUPropertyValue2 != null ? galaxySKUPropertyValue2.getParentId() : null);
                        sb3.append(':');
                        sb3.append(galaxySKUPropertyValue2 != null ? galaxySKUPropertyValue2.getPropertyValueId() : null);
                        linkedHashSet.add(sb3.toString());
                    }
                }
            }
        }
        Integer num = (Integer) this.T0.d();
        if (num != null && num.intValue() == -1) {
            String str = (String) this.V0.d();
            if (str != null) {
                sb.append(str);
                return sb;
            }
        } else {
            ArrayList arrayList = new ArrayList();
            if (!(e0Var instanceof androidx.lifecycle.d0) || e0Var.e()) {
                objD2 = e0Var.d();
            } else {
                LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                Object obj2 = linkedHashMap2.get(JSONObject.class);
                if (obj2 == null) {
                    obj2 = g1.a;
                    linkedHashMap2.put(JSONObject.class, obj2);
                }
                androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                objD2 = android.taobao.windvane.extra.uc.v.a(e0Var, f0Var2, f0Var2);
            }
            JSONObject jSONObject2 = (JSONObject) objD2;
            JSONArray jSONArray = (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("localSyncInfo")) == null) ? null : jSONObject.getJSONArray("skuPathList");
            if (jSONArray != null) {
                for (Object obj3 : jSONArray) {
                    boolean z2 = obj3 instanceof JSONObject;
                    JSONObject jSONObject3 = z2 ? (JSONObject) obj3 : null;
                    String string2 = jSONObject3 != null ? jSONObject3.getString("path") : null;
                    List listM = string2 != null ? kotlin.text.w.M(string2, new String[]{";"}, 0, 6) : null;
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    if (listM != null) {
                        Iterator it = listM.iterator();
                        while (it.hasNext()) {
                            linkedHashSet2.add((String) it.next());
                        }
                    }
                    if (!linkedHashSet.isEmpty() && linkedHashSet2.containsAll(linkedHashSet)) {
                        JSONObject jSONObject4 = z2 ? (JSONObject) obj3 : null;
                        if (jSONObject4 != null && (string = jSONObject4.getString("skuId")) != null) {
                            arrayList.add(string);
                        }
                    }
                }
            }
            for (Object obj4 : arrayList) {
                int i5 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                String str2 = (String) obj4;
                if (i2 == 0) {
                    sb.append(str2);
                } else {
                    sb.append(",");
                    sb.append(str2);
                }
                i2 = i5;
            }
        }
        return sb;
    }

    public final void W3(GalaxySKUPropertyValue galaxySKUPropertyValue, GalaxySKUPropertyValue[] galaxySKUPropertyValueArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-853145930")) {
            iSurgeon.surgeon$dispatch("-853145930", new Object[]{this, galaxySKUPropertyValue, galaxySKUPropertyValueArr});
            return;
        }
        int iIntValue = ((Number) O2(galaxySKUPropertyValue.getParentId()).component2()).intValue();
        boolean zIsSelected = galaxySKUPropertyValue.isSelected();
        if (iIntValue < 0 || iIntValue >= galaxySKUPropertyValueArr.length) {
            return;
        }
        if (zIsSelected) {
            galaxySKUPropertyValueArr[iIntValue] = null;
        } else {
            galaxySKUPropertyValueArr[iIntValue] = galaxySKUPropertyValue;
        }
    }

    @NotNull
    public final LiveData<String> X1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1157449565") ? (LiveData) iSurgeon.surgeon$dispatch("1157449565", new Object[]{this}) : this.m1;
    }

    @Nullable
    public final JSONObject X2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1227679810") ? (JSONObject) iSurgeon.surgeon$dispatch("1227679810", new Object[]{this}) : this.q;
    }

    @NotNull
    public final androidx.lifecycle.e0<String> Y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1064835249") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1064835249", new Object[]{this}) : this.x1;
    }

    @NotNull
    public final LiveData<String> Y2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1042777459") ? (LiveData) iSurgeon.surgeon$dispatch("-1042777459", new Object[]{this}) : this.N;
    }

    @NotNull
    public final androidx.lifecycle.d0<List<SelectedShippingInfo>> Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "266897775") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("266897775", new Object[]{this}) : this.L;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<f2>> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1957217393") ? (LiveData) iSurgeon.surgeon$dispatch("1957217393", new Object[]{this}) : this.B;
    }

    @NotNull
    public final q70.d a2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1793561638") ? (q70.d) iSurgeon.surgeon$dispatch("1793561638", new Object[]{this}) : (q70.d) this.g.getValue();
    }

    @NotNull
    public final androidx.lifecycle.e0<Boolean> a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-830395271") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-830395271", new Object[]{this}) : this.I1;
    }

    @NotNull
    public final LiveData<List<GalaxySKUInfo>> b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1229004471") ? (LiveData) iSurgeon.surgeon$dispatch("-1229004471", new Object[]{this}) : this.Y;
    }

    @NotNull
    public final androidx.lifecycle.d0<i70.a> c2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1080825367") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("-1080825367", new Object[]{this}) : this.y;
    }

    @NotNull
    public final androidx.lifecycle.e0<JSONObject> c3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2006471565") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("2006471565", new Object[]{this}) : this.t;
    }

    @NotNull
    public final androidx.lifecycle.e0<JSONObject> d2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1239097932") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1239097932", new Object[]{this}) : this.F1;
    }

    @NotNull
    public final androidx.lifecycle.e0<List<GalaxySKUPrice>> d3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2135187613") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-2135187613", new Object[]{this}) : this.Q;
    }

    @NotNull
    public final Set<String> e2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1322284638") ? (Set) iSurgeon.surgeon$dispatch("-1322284638", new Object[]{this}) : this.G;
    }

    @NotNull
    public final androidx.lifecycle.e0<List<GalaxyProductDetail.GalaxySkuProperty>> e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1134956617") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1134956617", new Object[]{this}) : this.P;
    }

    @Nullable
    public final String f2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1291295022") ? (String) iSurgeon.surgeon$dispatch("-1291295022", new Object[]{this}) : this.z;
    }

    @NotNull
    public final LiveData<List<GalaxySKUProperty>> f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1146620395") ? (LiveData) iSurgeon.surgeon$dispatch("1146620395", new Object[]{this}) : this.b1;
    }

    @NotNull
    public final androidx.lifecycle.d0<GalaxySKUPropertyValue[]> g2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2140836696") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("2140836696", new Object[]{this}) : this.S0;
    }

    @NotNull
    public final LiveData<String> g3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1168078354") ? (LiveData) iSurgeon.surgeon$dispatch("1168078354", new Object[]{this}) : this.l1;
    }

    @Nullable
    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1945578623") ? (String) iSurgeon.surgeon$dispatch("-1945578623", new Object[]{this}) : this.r;
    }

    @Nullable
    public final String h2() {
        Object objD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1037245476")) {
            return (String) iSurgeon.surgeon$dispatch("1037245476", new Object[]{this});
        }
        androidx.lifecycle.d0<GalaxySKUPropertyValue[]> d0Var = this.S0;
        if (d0Var == null || d0Var.e()) {
            objD = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(GalaxySKUPropertyValue[].class);
            if (obj == null) {
                obj = q.a;
                linkedHashMap.put(GalaxySKUPropertyValue[].class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = aq0.a0.a(d0Var, f0Var, f0Var);
        }
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr = (GalaxySKUPropertyValue[]) objD;
        if (galaxySKUPropertyValueArr == null) {
            return null;
        }
        if (!(galaxySKUPropertyValueArr.length == 0)) {
            return kotlin.collections.o.t(galaxySKUPropertyValueArr, ",", (String) null, (String) null, new kv1.l<GalaxySKUPropertyValue, CharSequence>() { // from class: com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel$getCurSelectedSKUPropValueIds$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final CharSequence invoke(@Nullable GalaxySKUPropertyValue galaxySKUPropertyValue) {
                    String propertyValueId;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2011277829")) {
                        return (CharSequence) iSurgeon2.surgeon$dispatch("-2011277829", new Object[]{this, galaxySKUPropertyValue});
                    }
                    return (galaxySKUPropertyValue == null || (propertyValueId = galaxySKUPropertyValue.getPropertyValueId()) == null) ? "null" : propertyValueId;
                }
            }, 30);
        }
        return null;
    }

    @NotNull
    public final LiveData<Pair<Boolean, Long>> h3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1876623077") ? (LiveData) iSurgeon.surgeon$dispatch("-1876623077", new Object[]{this}) : this.Z0;
    }

    @Nullable
    public final String i2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1926135671")) {
            return (String) iSurgeon.surgeon$dispatch("-1926135671", new Object[]{this});
        }
        return (!com.aliexpress.android.moduleaisku.util.z.a.s1((JSONObject) this.i.d()) || x1(true)) ? (String) this.V0.d() : this.Z;
    }

    @Nullable
    public final String i3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1614838101") ? (String) iSurgeon.surgeon$dispatch("-1614838101", new Object[]{this}) : this.J;
    }

    @NotNull
    public final androidx.lifecycle.e0<Boolean> j2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1560753070") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1560753070", new Object[]{this}) : this.l;
    }

    @Nullable
    public final String j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1793473399") ? (String) iSurgeon.surgeon$dispatch("1793473399", new Object[]{this}) : this.I;
    }

    @NotNull
    public final androidx.lifecycle.e0<Boolean> k2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1583641561") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1583641561", new Object[]{this}) : this.H1;
    }

    @NotNull
    public final androidx.lifecycle.e0<String> k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1787390982") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1787390982", new Object[]{this}) : this.v1;
    }

    @NotNull
    public final Set<String> l2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "930680521") ? (Set) iSurgeon.surgeon$dispatch("930680521", new Object[]{this}) : this.F;
    }

    @NotNull
    public final n2<Boolean> l3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1521624228") ? (n2) iSurgeon.surgeon$dispatch("1521624228", new Object[]{this}) : this.f1;
    }

    @NotNull
    public final androidx.lifecycle.e0<Boolean> m2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1406017505") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1406017505", new Object[]{this}) : this.X0;
    }

    @NotNull
    public final androidx.lifecycle.d0<com.alibaba.arch.i<Boolean>> m3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "75376928") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("75376928", new Object[]{this}) : this.s1;
    }

    @NotNull
    public final androidx.lifecycle.e0<String> n2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1740703088") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1740703088", new Object[]{this}) : this.r1;
    }

    @NotNull
    public final androidx.lifecycle.d0<Boolean> n3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1209759344") ? (androidx.lifecycle.d0) iSurgeon.surgeon$dispatch("-1209759344", new Object[]{this}) : this.C1;
    }

    @NotNull
    public final androidx.lifecycle.e0<JSONObject> o2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1764074375") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1764074375", new Object[]{this}) : this.i;
    }

    public final boolean o3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1343947674") ? ((Boolean) iSurgeon.surgeon$dispatch("1343947674", new Object[]{this})).booleanValue() : D2().s();
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-271754991")) {
            iSurgeon.surgeon$dispatch("-271754991", new Object[]{this});
            return;
        }
        super.onCleared();
        AISkuRepoImpl aISkuRepoImpl = this.b;
        if (aISkuRepoImpl != null) {
            aISkuRepoImpl.e();
        }
    }

    @NotNull
    public final LiveData<List<GalaxySKUPropertyValue>> p2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1877804470") ? (LiveData) iSurgeon.surgeon$dispatch("-1877804470", new Object[]{this}) : this.o1;
    }

    @NotNull
    public final LiveData<Boolean> p3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "604676571") ? (LiveData) iSurgeon.surgeon$dispatch("604676571", new Object[]{this}) : this.X;
    }

    @Nullable
    public final GalaxySKUPropertyValue[] q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1934188889") ? (GalaxySKUPropertyValue[]) iSurgeon.surgeon$dispatch("-1934188889", new Object[]{this}) : this.c0;
    }

    public final void q3(@NotNull Context context, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "952831513")) {
            iSurgeon.surgeon$dispatch("952831513", new Object[]{this, context, str});
        } else {
            kotlin.jvm.internal.i.f(str, "imgPath");
            w3(this, context, str, 0, null, 12);
        }
    }

    public final void r1(@Nullable JSONObject jSONObject) {
        IShopCartService serviceInstance;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "21545817")) {
            iSurgeon.surgeon$dispatch("21545817", new Object[]{this, jSONObject});
            return;
        }
        try {
            SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) this.K.d();
            if ((selectedShippingInfo == null || !selectedShippingInfo.getUnreachable()) && (serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class)) != null) {
                serviceInstance.popAddOnLayer(jSONObject);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Nullable
    public final String r2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1811258378") ? (String) iSurgeon.surgeon$dispatch("-1811258378", new Object[]{this}) : this.Z;
    }

    public final void r3(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943841710")) {
            iSurgeon.surgeon$dispatch("1943841710", new Object[]{this, jSONObject});
            return;
        }
        try {
            this.u = true;
            List<? extends GalaxySkuPath> array = JSON.parseArray(jSONObject != null ? jSONObject.getString("skuPathList") : null, GalaxySkuPath.class);
            androidx.lifecycle.e0<JSONObject> e0Var = this.i;
            if (array != null && (!array.isEmpty())) {
                androidx.lifecycle.d0<List<GalaxySkuPath>> d0Var = this.R;
                List<GalaxySkuPath> listT3 = t3((List) d0Var.d(), array);
                d0Var.m(listT3);
                JSONObject jSONObject6 = (JSONObject) e0Var.d();
                if (jSONObject6 != null && (jSONObject5 = jSONObject6.getJSONObject("localSyncInfo")) != null) {
                    jSONObject5.put("skuPathList", listT3);
                }
            }
            JSONObject jSONObject7 = jSONObject != null ? jSONObject.getJSONObject("skuPriceMap") : null;
            if (jSONObject7 != null) {
                androidx.lifecycle.d0<JSONObject> d0Var2 = this.S;
                JSONObject jSONObjectS3 = s3((JSONObject) d0Var2.d(), jSONObject7);
                d0Var2.m(jSONObjectS3);
                JSONObject jSONObject8 = (JSONObject) e0Var.d();
                if (jSONObject8 != null && (jSONObject4 = jSONObject8.getJSONObject("localSyncInfo")) != null) {
                    jSONObject4.put("skuPriceMap", jSONObjectS3);
                }
            }
            JSONObject jSONObject9 = jSONObject != null ? jSONObject.getJSONObject("skuQuantityMap") : null;
            if (jSONObject9 != null) {
                androidx.lifecycle.d0<JSONObject> d0Var3 = this.T;
                JSONObject jSONObjectS4 = s3((JSONObject) d0Var3.d(), jSONObject9);
                d0Var3.m(jSONObjectS4);
                JSONObject jSONObject10 = (JSONObject) e0Var.d();
                if (jSONObject10 != null && (jSONObject3 = jSONObject10.getJSONObject("localSyncInfo")) != null) {
                    jSONObject3.put("skuQuantityMap", jSONObjectS4);
                }
            }
            List<GalaxySKUPrice> array2 = JSON.parseArray(jSONObject != null ? jSONObject.getString("priceList") : null, GalaxySKUPrice.class);
            if (array2 != null && (!array2.isEmpty())) {
                androidx.lifecycle.e0<List<GalaxySKUPrice>> e0Var2 = this.Q;
                List<GalaxySKUPrice> listU3 = u3((List) e0Var2.d(), array2);
                e0Var2.m(listU3);
                JSONObject jSONObject11 = (JSONObject) e0Var.d();
                if (jSONObject11 != null && (jSONObject2 = jSONObject11.getJSONObject("localSyncInfo")) != null) {
                    jSONObject2.put("priceList", listU3);
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void s1(int i2) {
        Object objD;
        Object objD2;
        Object objD3;
        String selectedShippingCode;
        Object objD4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1260971135")) {
            iSurgeon.surgeon$dispatch("-1260971135", new Object[]{this, Integer.valueOf(i2)});
            return;
        }
        if (x1(false)) {
            this.E1++;
            androidx.lifecycle.d0 d0Var = this.U0;
            if (d0Var == null || d0Var.e()) {
                objD = d0Var.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(GalaxySKUInfo.class);
                if (obj == null) {
                    obj = a.a;
                    linkedHashMap.put(GalaxySKUInfo.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD = aq0.a0.a(d0Var, f0Var, f0Var);
            }
            GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD;
            long skuId = galaxySKUInfo != null ? galaxySKUInfo.getSkuId() : 0L;
            androidx.lifecycle.d0<String> d0Var2 = this.n;
            if (!(d0Var2 != null) || d0Var2.e()) {
                objD2 = d0Var2.d();
            } else {
                LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                Object obj2 = linkedHashMap2.get(String.class);
                if (obj2 == null) {
                    obj2 = b.a;
                    linkedHashMap2.put(String.class, obj2);
                }
                androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                objD2 = aq0.a0.a(d0Var2, f0Var2, f0Var2);
            }
            String str = (String) objD2;
            String skuAttr = galaxySKUInfo != null ? galaxySKUInfo.getSkuAttr() : null;
            androidx.lifecycle.d0<Integer> d0Var3 = this.j1;
            if (d0Var3 == null || d0Var3.e()) {
                objD3 = d0Var3.d();
            } else {
                LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
                Object obj3 = linkedHashMap3.get(Integer.class);
                if (obj3 == null) {
                    obj3 = c.a;
                    linkedHashMap3.put(Integer.class, obj3);
                }
                androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj3;
                objD3 = aq0.a0.a(d0Var3, f0Var3, f0Var3);
            }
            String c2 = tg0.e.q().u().getC();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            String str2 = InitSecurityBridge.BLANK_STRING;
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            jSONObject2.put("itemId", str);
            jSONObject2.put("quantity", String.valueOf(i2));
            jSONObject2.put("skuId", String.valueOf(skuId));
            if (skuAttr == null) {
                skuAttr = InitSecurityBridge.BLANK_STRING;
            }
            jSONObject2.put("skuAttr", skuAttr);
            SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) this.K.d();
            if (selectedShippingInfo == null || (selectedShippingCode = selectedShippingInfo.getSelectedShippingCode()) == null) {
                selectedShippingCode = InitSecurityBridge.BLANK_STRING;
            }
            jSONObject2.put("fulfillmentservice", selectedShippingCode);
            androidx.lifecycle.e0<String> e0Var = this.c1;
            if (!(e0Var instanceof androidx.lifecycle.d0) || e0Var.e()) {
                objD4 = e0Var.d();
            } else {
                LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
                Object obj4 = linkedHashMap4.get(String.class);
                if (obj4 == null) {
                    obj4 = d.a;
                    linkedHashMap4.put(String.class, obj4);
                }
                androidx.lifecycle.f0 f0Var4 = (androidx.lifecycle.f0) obj4;
                objD4 = android.taobao.windvane.extra.uc.v.a(e0Var, f0Var4, f0Var4);
            }
            String str3 = (String) objD4;
            if (str3 != null) {
                str2 = str3;
            }
            if (str2.length() > 0) {
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                linkedHashMap5.put("carAdditionalInfo", str2);
                jSONObject2.put("attributes", linkedHashMap5);
            }
            jSONObject.put("eventId", "async_" + this.E1);
            jSONObject.put("itemInfo", jSONObject2);
            com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
            androidx.lifecycle.e0<JSONObject> e0Var2 = this.i;
            if (tVar.g((JSONObject) e0Var2.d()) || D2().c()) {
                jSONObject.put("siteType", o3() ? "islandPdp" : "island");
            } else if (tVar.e((JSONObject) e0Var2.d())) {
                jSONObject.put("siteType", "choicePdp");
            }
            jSONObject.put("shipToCountry", c2);
            IShopCartService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
            this.I1.m(Boolean.TRUE);
            if (serviceInstance != null) {
                serviceInstance.asyncCart(jSONObject, (b61.b) null);
            }
        }
    }

    @Nullable
    public final GalaxySKUInfo s2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "103571159") ? (GalaxySKUInfo) iSurgeon.surgeon$dispatch("103571159", new Object[]{this}) : this.C0;
    }

    public final JSONObject s3(JSONObject jSONObject, JSONObject jSONObject2) {
        Object objD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-881983008")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-881983008", new Object[]{this, jSONObject, jSONObject2});
        }
        JSONObject jSONObject3 = (jSONObject == null || jSONObject.getInnerMap() == null || jSONObject.getInnerMap().isEmpty()) ? new JSONObject() : new JSONObject(jSONObject);
        for (Map.Entry entry : jSONObject2.entrySet()) {
            Object key = entry.getKey();
            androidx.lifecycle.d0 d0Var = this.U0;
            if (d0Var == null || d0Var.e()) {
                objD = d0Var.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(GalaxySKUInfo.class);
                if (obj == null) {
                    obj = p1.a;
                    linkedHashMap.put(GalaxySKUInfo.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD = aq0.a0.a(d0Var, f0Var, f0Var);
            }
            GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD;
            if (kotlin.jvm.internal.i.a(key, String.valueOf(galaxySKUInfo != null ? Long.valueOf(galaxySKUInfo.getSkuId()) : null))) {
                jSONObject3.put(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject3;
    }

    @NotNull
    public final androidx.lifecycle.e0<Integer> t2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1913767333") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1913767333", new Object[]{this}) : this.v;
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
    public final List<GalaxySkuPath> t3(List<? extends GalaxySkuPath> list, List<? extends GalaxySkuPath> list2) {
        Object objD;
        GalaxySkuPath galaxySkuPath;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1590024954")) {
            return (List) iSurgeon.surgeon$dispatch("1590024954", new Object[]{this, list, list2});
        }
        if (list2 == null) {
            return list;
        }
        List<? extends GalaxySkuPath> list3 = list2;
        int iA = kotlin.collections.h0.a(kotlin.collections.s.m(list3));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : list3) {
            linkedHashMap.put(Long.valueOf(((GalaxySkuPath) obj).skuId), obj);
        }
        if (list == 0) {
            return new ArrayList();
        }
        List<? extends GalaxySkuPath> list4 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list4));
        for (GalaxySkuPath galaxySkuPath2 : list4) {
            androidx.lifecycle.d0 d0Var = this.U0;
            if (d0Var == null || d0Var.e()) {
                objD = d0Var.d();
            } else {
                LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                Object obj2 = linkedHashMap2.get(GalaxySKUInfo.class);
                if (obj2 == null) {
                    obj2 = q1.a;
                    linkedHashMap2.put(GalaxySKUInfo.class, obj2);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj2;
                objD = aq0.a0.a(d0Var, f0Var, f0Var);
            }
            GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD;
            if (galaxySKUInfo != null && galaxySkuPath2.skuId == galaxySKUInfo.getSkuId() && (galaxySkuPath = (GalaxySkuPath) linkedHashMap.get(Long.valueOf(galaxySkuPath2.skuId))) != null) {
                galaxySkuPath2 = galaxySkuPath;
            }
            arrayList.add(galaxySkuPath2);
        }
        return kotlin.collections.y.j0(arrayList);
    }

    public final void u1(@NotNull String str) {
        Object objD;
        String string;
        Object objD2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50561163")) {
            iSurgeon.surgeon$dispatch("50561163", new Object[]{this, str});
            return;
        }
        StringBuilder sbW2 = W2();
        i70.g gVar = this.c;
        if (gVar != null) {
            androidx.lifecycle.e0<JSONObject> e0Var = this.i;
            androidx.lifecycle.e0<com.alibaba.arch.h> e0Var2 = this.k;
            androidx.lifecycle.d0<String> d0Var = this.V0;
            androidx.lifecycle.e0<String> e0Var3 = this.R0;
            androidx.lifecycle.e0<JSONObject> e0Var4 = this.s;
            androidx.lifecycle.e0<Boolean> e0Var5 = this.l;
            androidx.lifecycle.d0<String> d0Var2 = this.n;
            if (d0Var2 == null || d0Var2.e()) {
                objD = d0Var2.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(String.class);
                if (obj == null) {
                    obj = e.a;
                    linkedHashMap.put(String.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD = aq0.a0.a(d0Var2, f0Var, f0Var);
            }
            String str2 = (String) objD;
            if (str2 == null || (string = str2.toString()) == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            androidx.lifecycle.d0<Integer> d0Var3 = this.j1;
            if (d0Var3 == null || d0Var3.e()) {
                objD2 = d0Var3.d();
            } else {
                LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                Object obj2 = linkedHashMap2.get(Integer.class);
                if (obj2 == null) {
                    obj2 = f.a;
                    linkedHashMap2.put(Integer.class, obj2);
                }
                androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                objD2 = aq0.a0.a(d0Var3, f0Var2, f0Var2);
            }
            Integer num = (Integer) objD2;
            i70.g.K(gVar, e0Var, e0Var2, d0Var, e0Var3, e0Var4, e0Var5, string, num != null ? num.toString() : null, D2().H(), D2().R(), D2().h(), this.d1, D2().D(), D2().E(), null, D2().B(), o3(), D2().f(), D2().t(), D2().l(), D2().u(), D2().o(), sbW2.toString(), null, str, i2(), (String) this.V.d(), null, null, -1006596096);
        }
    }

    @NotNull
    public final androidx.lifecycle.e0<com.alibaba.arch.lifecycle.b<kotlin.l>> u2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-989178775") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-989178775", new Object[]{this}) : this.C;
    }

    public final List<GalaxySKUPrice> u3(List<GalaxySKUPrice> list, List<GalaxySKUPrice> list2) {
        Object objD;
        GalaxySKUPrice galaxySKUPrice;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1595533218")) {
            return (List) iSurgeon.surgeon$dispatch("1595533218", new Object[]{this, list, list2});
        }
        if (list2 == null) {
            return list;
        }
        List<GalaxySKUPrice> list3 = list2;
        int iA = kotlin.collections.h0.a(kotlin.collections.s.m(list3));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : list3) {
            linkedHashMap.put(Long.valueOf(((GalaxySKUPrice) obj).skuId), obj);
        }
        if (list == null) {
            return new ArrayList();
        }
        List<GalaxySKUPrice> list4 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list4));
        for (GalaxySKUPrice galaxySKUPrice2 : list4) {
            androidx.lifecycle.d0 d0Var = this.U0;
            if (d0Var == null || d0Var.e()) {
                objD = d0Var.d();
            } else {
                LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                Object obj2 = linkedHashMap2.get(GalaxySKUInfo.class);
                if (obj2 == null) {
                    obj2 = r1.a;
                    linkedHashMap2.put(GalaxySKUInfo.class, obj2);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj2;
                objD = aq0.a0.a(d0Var, f0Var, f0Var);
            }
            GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD;
            if (galaxySKUInfo != null && galaxySKUPrice2.skuId == galaxySKUInfo.getSkuId() && (galaxySKUPrice = (GalaxySKUPrice) linkedHashMap.get(Long.valueOf(galaxySKUPrice2.skuId))) != null) {
                galaxySKUPrice2 = galaxySKUPrice;
            }
            arrayList.add(galaxySKUPrice2);
        }
        return kotlin.collections.y.j0(arrayList);
    }

    public final void v1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1312304744")) {
            iSurgeon.surgeon$dispatch("-1312304744", new Object[]{this, str});
        } else {
            this.x.m(str);
        }
    }

    public final void v3(@NotNull Context context, @NotNull String str, int i2, @Nullable GalaxySKUPropertyValue galaxySKUPropertyValue) {
        FragmentManager supportFragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1680693845")) {
            iSurgeon.surgeon$dispatch("-1680693845", new Object[]{this, context, str, Integer.valueOf(i2), galaxySKUPropertyValue});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(str, "imgPath");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(2131363552);
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            AISkuNewPicViewFragment aISkuNewPicViewFragmentA = AISkuNewPicViewFragment.z.a(i2, str.length() > 0 ? new String[]{str} : null, (JSONObject) this.i.d(), this.U0);
            AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
            if (appCompatActivity != null && (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) != null) {
                androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
                bVar.j(2131363552, aISkuNewPicViewFragmentA, "newPicViewFragment");
                bVar.o(false);
            }
            Window window = activity.getWindow();
            kotlin.jvm.internal.i.e(window, "activity.window");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-625136214")) {
                iSurgeon2.surgeon$dispatch("-625136214", new Object[]{this, window});
            } else {
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1280);
                window.setStatusBarColor(0);
            }
        }
        activity.overridePendingTransition(0, 0);
    }

    @NotNull
    public final androidx.lifecycle.e0<String> w2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-933889091") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-933889091", new Object[]{this}) : this.c1;
    }

    public final boolean x1(boolean z2) {
        Object objD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785660612")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1785660612", new Object[]{this, Boolean.valueOf(z2)})).booleanValue();
        }
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr = (GalaxySKUPropertyValue[]) this.S0.d();
        boolean zH = galaxySKUPropertyValueArr != null ? AISkuSelectHelper.a.h(galaxySKUPropertyValueArr) : false;
        androidx.lifecycle.d0 d0Var = this.U0;
        if (d0Var == null || d0Var.e()) {
            objD = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(GalaxySKUInfo.class);
            if (obj == null) {
                obj = g.a;
                linkedHashMap.put(GalaxySKUInfo.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = aq0.a0.a(d0Var, f0Var, f0Var);
        }
        if (objD != null && zH) {
            return true;
        }
        if (!z2) {
            if (com.aliexpress.android.moduleaisku.util.z.a.c((JSONObject) this.i.d())) {
                b.b.b("check_sku_selection", 1365, EventCenter.b());
                return false;
            }
            androidx.lifecycle.d0<com.alibaba.arch.i<AISkuAddToShopcartResultPdpExtend>> d0Var2 = this.u1;
            String string = com.aidc.immortal.a.a.getString(2131887544);
            com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
            d0Var2.m(new com.alibaba.arch.i(com.alibaba.arch.h.a.a(string, (Throwable) null), (Object) null));
        }
        return false;
    }

    @NotNull
    public final LiveData<Integer> x2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1753056771") ? (LiveData) iSurgeon.surgeon$dispatch("-1753056771", new Object[]{this}) : this.h1;
    }

    public final void x3(@NotNull Set set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593651679")) {
            iSurgeon.surgeon$dispatch("-1593651679", new Object[]{this, set});
            return;
        }
        LinkedHashSet<String> linkedHashSet = this.E;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (!kotlin.text.w.E((String) obj)) {
                arrayList.add(obj);
            }
        }
        linkedHashSet.addAll(arrayList);
        if (linkedHashSet.isEmpty()) {
            return;
        }
        this.D.m(new com.alibaba.arch.lifecycle.b(kotlin.collections.y.m0(linkedHashSet)));
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0215  */
    /* JADX WARN: Code duplicated, block: B:118:0x0222  */
    /* JADX WARN: Code duplicated, block: B:217:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:221:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:229:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:231:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:232:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:235:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:242:0x040b  */
    /* JADX WARN: Code duplicated, block: B:245:0x0413  */
    /* JADX WARN: Code duplicated, block: B:246:0x041e  */
    /* JADX WARN: Code duplicated, block: B:248:0x0421  */
    /* JADX WARN: Code duplicated, block: B:249:0x0423  */
    /* JADX WARN: Code duplicated, block: B:260:0x044a  */
    /* JADX WARN: Code duplicated, block: B:263:0x0452  */
    /* JADX WARN: Code duplicated, block: B:264:0x045d  */
    /* JADX WARN: Code duplicated, block: B:268:0x0473  */
    /* JADX WARN: Code duplicated, block: B:270:0x0477  */
    /* JADX WARN: Code duplicated, block: B:271:0x047c  */
    /* JADX WARN: Code duplicated, block: B:273:0x047f  */
    /* JADX WARN: Code duplicated, block: B:274:0x0484  */
    /* JADX WARN: Code duplicated, block: B:276:0x048b  */
    /* JADX WARN: Code duplicated, block: B:278:0x0245 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:? A[RETURN, SYNTHETIC] */
    public final void y1(@NotNull GalaxySKUPropertyValue galaxySKUPropertyValue, @NotNull String str) {
        String str2;
        char c2;
        Object objD;
        Object objD2;
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr;
        Object objD3;
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr2;
        Object objD4;
        Object objD5;
        Object objD6;
        AISkuLocalSyncTrackInfo aISkuLocalSyncTrackInfo;
        ISurgeon iSurgeon;
        boolean zS1;
        androidx.lifecycle.d0<JSONObject> d0Var;
        androidx.lifecycle.d0<JSONObject> d0Var2;
        i70.g gVar;
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr3;
        Object objD7;
        Object objD8;
        Object objD9;
        Object objD10;
        Object objD11;
        Object objD12;
        boolean z2;
        androidx.lifecycle.d0<String> d0Var3;
        Object objD13;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Object objD14;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        AISkuLocalSyncTrackInfo aISkuLocalSyncTrackInfoA1;
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr4;
        boolean zH;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1065919913")) {
            iSurgeon2.surgeon$dispatch("-1065919913", new Object[]{this, galaxySKUPropertyValue, str});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (galaxySKUPropertyValue.hasColor()) {
            str2 = "color";
        } else {
            str2 = galaxySKUPropertyValue.hasImage() ? "image" : AEDetailRichTextBannerItem.TYPE_TEXT;
        }
        linkedHashMap.put("type", str2);
        linkedHashMap.put("propertyId", galaxySKUPropertyValue.getParentId());
        com.aliexpress.android.moduleaisku.util.w.c(this.H, "BDG_SKU_PropertyItem_Click", null, "sku", linkedHashMap, 98);
        if (galaxySKUPropertyValue.isSelected() && galaxySKUPropertyValue.hasImage()) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon3, "-909519601");
        LiveData liveData = this.X;
        androidx.lifecycle.d0 d0Var4 = this.Y;
        AISkuSelectHelper aISkuSelectHelper = AISkuSelectHelper.a;
        LiveData liveData2 = this.i;
        if (!zSupport) {
            com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
            if (zVar.s1((JSONObject) liveData2.d()) || !galaxySKUPropertyValue.isSelected()) {
                boolean zS2 = zVar.s1((JSONObject) liveData2.d());
                androidx.lifecycle.d0 d0Var5 = this.b1;
                if (zS2) {
                    GalaxySKUPropertyValue[] galaxySKUPropertyValueArr5 = this.c0;
                    if (galaxySKUPropertyValueArr5 == null || (galaxySKUPropertyValueArr2 = (GalaxySKUPropertyValue[]) galaxySKUPropertyValueArr5.clone()) == null) {
                        if (d0Var5 == null || d0Var5.e()) {
                            objD3 = d0Var5.d();
                        } else {
                            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                            Object obj = linkedHashMap2.get(List.class);
                            if (obj == null) {
                                obj = u1.a;
                                linkedHashMap2.put(List.class, obj);
                            }
                            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                            objD3 = aq0.a0.a(d0Var5, f0Var, f0Var);
                        }
                        List list = (List) objD3;
                        galaxySKUPropertyValueArr2 = new GalaxySKUPropertyValue[list != null ? list.size() : 0];
                    }
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    c2 = 0;
                    if (InstrumentAPI.support(iSurgeon4, "-2009931249")) {
                        iSurgeon4.surgeon$dispatch("-2009931249", new Object[]{this, galaxySKUPropertyValue, galaxySKUPropertyValueArr2});
                    } else {
                        int iIntValue = ((Number) O2(galaxySKUPropertyValue.getParentId()).component2()).intValue();
                        boolean zIsSelected = galaxySKUPropertyValue.isSelected();
                        if (iIntValue >= 0 && iIntValue < galaxySKUPropertyValueArr2.length && !zIsSelected) {
                            galaxySKUPropertyValueArr2[iIntValue] = galaxySKUPropertyValue;
                        }
                    }
                    this.c0 = galaxySKUPropertyValueArr2;
                    if (d0Var4 == null || d0Var4.e()) {
                        objD4 = d0Var4.d();
                    } else {
                        LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
                        Object obj2 = linkedHashMap3.get(List.class);
                        if (obj2 == null) {
                            obj2 = x1.a;
                            linkedHashMap3.put(List.class, obj2);
                        }
                        androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                        objD4 = aq0.a0.a(d0Var4, f0Var2, f0Var2);
                    }
                    if (objD4 != null) {
                        if (liveData == null || liveData.e()) {
                            objD5 = liveData.d();
                        } else {
                            LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
                            Object obj3 = linkedHashMap4.get(Boolean.class);
                            if (obj3 == null) {
                                obj3 = y1.a;
                                linkedHashMap4.put(Boolean.class, obj3);
                            }
                            androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj3;
                            objD5 = aq0.a0.a(liveData, f0Var3, f0Var3);
                        }
                        Boolean bool = (Boolean) objD5;
                        if (d0Var4 == null || d0Var4.e()) {
                            objD6 = d0Var4.d();
                        } else {
                            LinkedHashMap linkedHashMap5 = com.alibaba.arch.lifecycle.d.a;
                            Object obj4 = linkedHashMap5.get(List.class);
                            if (obj4 == null) {
                                obj4 = z1.a;
                                linkedHashMap5.put(List.class, obj4);
                            }
                            androidx.lifecycle.f0 f0Var4 = (androidx.lifecycle.f0) obj4;
                            objD6 = aq0.a0.a(d0Var4, f0Var4, f0Var4);
                        }
                        kotlin.jvm.internal.i.c(objD6);
                        GalaxySKUInfo galaxySKUInfoD = aISkuSelectHelper.d(galaxySKUPropertyValueArr2, (List) objD6, bool);
                        this.C0 = galaxySKUInfoD;
                        this.Z = galaxySKUInfoD != null ? com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfoD) : null;
                    }
                } else {
                    c2 = 0;
                }
                androidx.lifecycle.d0<GalaxySKUPropertyValue[]> d0Var6 = this.S0;
                if (d0Var6 == null || d0Var6.e()) {
                    objD = d0Var6.d();
                } else {
                    LinkedHashMap linkedHashMap6 = com.alibaba.arch.lifecycle.d.a;
                    Object obj5 = linkedHashMap6.get(GalaxySKUPropertyValue[].class);
                    if (obj5 == null) {
                        obj5 = v1.a;
                        linkedHashMap6.put(GalaxySKUPropertyValue[].class, obj5);
                    }
                    androidx.lifecycle.f0 f0Var5 = (androidx.lifecycle.f0) obj5;
                    objD = aq0.a0.a(d0Var6, f0Var5, f0Var5);
                }
                GalaxySKUPropertyValue[] galaxySKUPropertyValueArr6 = (GalaxySKUPropertyValue[]) objD;
                if (galaxySKUPropertyValueArr6 == null || (galaxySKUPropertyValueArr = (GalaxySKUPropertyValue[]) galaxySKUPropertyValueArr6.clone()) == null) {
                    if (d0Var5 == null || d0Var5.e()) {
                        objD2 = d0Var5.d();
                    } else {
                        LinkedHashMap linkedHashMap7 = com.alibaba.arch.lifecycle.d.a;
                        Object obj6 = linkedHashMap7.get(List.class);
                        if (obj6 == null) {
                            obj6 = w1.a;
                            linkedHashMap7.put(List.class, obj6);
                        }
                        androidx.lifecycle.f0 f0Var6 = (androidx.lifecycle.f0) obj6;
                        objD2 = aq0.a0.a(d0Var5, f0Var6, f0Var6);
                    }
                    List list2 = (List) objD2;
                    galaxySKUPropertyValueArr = new GalaxySKUPropertyValue[list2 != null ? list2.size() : 0];
                }
                W3(galaxySKUPropertyValue, galaxySKUPropertyValueArr);
                d0Var6.m(galaxySKUPropertyValueArr);
            }
            aISkuLocalSyncTrackInfo = new AISkuLocalSyncTrackInfo();
            aISkuLocalSyncTrackInfo.setStartTime(System.currentTimeMillis());
            aISkuLocalSyncTrackInfo.setActionName(str);
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1049529503")) {
                Object[] objArr = new Object[2];
                objArr[c2] = this;
                objArr[1] = aISkuLocalSyncTrackInfo;
                iSurgeon.surgeon$dispatch("1049529503", objArr);
                liveData2 = liveData2;
            } else {
                this.l.m(Boolean.TRUE);
                zS1 = com.aliexpress.android.moduleaisku.util.z.a.s1((JSONObject) liveData2.d());
                d0Var = this.S;
                d0Var2 = this.W;
                gVar = this.c;
                if (zS1) {
                    try {
                        galaxySKUPropertyValueArr3 = this.c0;
                        try {
                            if (galaxySKUPropertyValueArr3 == null && aISkuSelectHelper.h(galaxySKUPropertyValueArr3)) {
                                if (!(d0Var4 != null) || d0Var4.e()) {
                                    liveData = liveData;
                                    objD7 = d0Var4.d();
                                } else {
                                    LinkedHashMap linkedHashMap8 = com.alibaba.arch.lifecycle.d.a;
                                    Object obj7 = linkedHashMap8.get(List.class);
                                    if (obj7 == null) {
                                        k1 k1Var = k1.a;
                                        linkedHashMap8.put(List.class, k1Var);
                                        obj7 = k1Var;
                                    }
                                    androidx.lifecycle.f0 f0Var7 = (androidx.lifecycle.f0) obj7;
                                    d0Var4.g(f0Var7);
                                    objD7 = d0Var4.d();
                                    d0Var4.k(f0Var7);
                                }
                                if (objD7 != null) {
                                    Boolean bool2 = (Boolean) liveData.d();
                                    if (!(d0Var4 != null) || d0Var4.e()) {
                                        liveData2 = liveData2;
                                        objD8 = d0Var4.d();
                                    } else {
                                        LinkedHashMap linkedHashMap9 = com.alibaba.arch.lifecycle.d.a;
                                        Object obj8 = linkedHashMap9.get(List.class);
                                        if (obj8 == null) {
                                            l1 l1Var = l1.a;
                                            linkedHashMap9.put(List.class, l1Var);
                                            obj8 = l1Var;
                                        }
                                        androidx.lifecycle.f0 f0Var8 = (androidx.lifecycle.f0) obj8;
                                        d0Var4.g(f0Var8);
                                        objD8 = d0Var4.d();
                                        d0Var4.k(f0Var8);
                                    }
                                    kotlin.jvm.internal.i.c(objD8);
                                    GalaxySKUInfo galaxySKUInfoD2 = aISkuSelectHelper.d(galaxySKUPropertyValueArr3, (List) objD8, bool2);
                                    this.C0 = galaxySKUInfoD2;
                                    this.Z = galaxySKUInfoD2 != null ? Long.valueOf(galaxySKUInfoD2.getSkuId()).toString() : null;
                                    this.g1.m(Integer.valueOf(galaxySKUInfoD2 != null ? galaxySKUInfoD2.getStock() : 0));
                                    String str3 = this.Z;
                                    if (str3 != null) {
                                        if (!(d0Var2 != null) || d0Var2.e()) {
                                            objD9 = d0Var2.d();
                                        } else {
                                            LinkedHashMap linkedHashMap10 = com.alibaba.arch.lifecycle.d.a;
                                            Object obj9 = linkedHashMap10.get(JSONObject.class);
                                            if (obj9 == null) {
                                                obj9 = m1.a;
                                                linkedHashMap10.put(JSONObject.class, obj9);
                                            }
                                            androidx.lifecycle.f0 f0Var9 = (androidx.lifecycle.f0) obj9;
                                            d0Var2.g(f0Var9);
                                            objD9 = d0Var2.d();
                                            d0Var2.k(f0Var9);
                                        }
                                        boolean z3 = objD9 != null;
                                        if (gVar != null) {
                                            if (!(d0Var != null) || d0Var.e()) {
                                                objD11 = d0Var.d();
                                            } else {
                                                LinkedHashMap linkedHashMap11 = com.alibaba.arch.lifecycle.d.a;
                                                Object obj10 = linkedHashMap11.get(JSONObject.class);
                                                if (obj10 == null) {
                                                    obj10 = n1.a;
                                                    linkedHashMap11.put(JSONObject.class, obj10);
                                                }
                                                androidx.lifecycle.f0 f0Var10 = (androidx.lifecycle.f0) obj10;
                                                d0Var.g(f0Var10);
                                                objD11 = d0Var.d();
                                                d0Var.k(f0Var10);
                                            }
                                            JSONObject jSONObject5 = (JSONObject) objD11;
                                            gVar.c0("selectSkuPriceCo", jSONObject5 != null ? jSONObject5.getJSONObject(str3) : null, z3 ? null : A1(aISkuLocalSyncTrackInfo));
                                        }
                                        if (z3 && gVar != null) {
                                            if (!(d0Var2 != null) || d0Var2.e()) {
                                                objD10 = d0Var2.d();
                                            } else {
                                                LinkedHashMap linkedHashMap12 = com.alibaba.arch.lifecycle.d.a;
                                                Object obj11 = linkedHashMap12.get(JSONObject.class);
                                                if (obj11 == null) {
                                                    obj11 = o1.a;
                                                    linkedHashMap12.put(JSONObject.class, obj11);
                                                }
                                                androidx.lifecycle.f0 f0Var11 = (androidx.lifecycle.f0) obj11;
                                                d0Var2.g(f0Var11);
                                                objD10 = d0Var2.d();
                                                d0Var2.k(f0Var11);
                                            }
                                            JSONObject jSONObject6 = (JSONObject) objD10;
                                            gVar.c0("selectSkuBannerInfo", jSONObject6 != null ? jSONObject6.getJSONObject(str3) : null, A1(aISkuLocalSyncTrackInfo));
                                        }
                                    }
                                } else {
                                    liveData2 = liveData2;
                                }
                            } else {
                                liveData2 = liveData2;
                            }
                            Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th) {
                            th = th;
                            Result.constructor-impl(kotlin.g.a(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        liveData2 = liveData2;
                    }
                } else {
                    liveData2 = liveData2;
                    if (d0Var2 != null || d0Var2.e()) {
                        objD12 = d0Var2.d();
                    } else {
                        LinkedHashMap linkedHashMap13 = com.alibaba.arch.lifecycle.d.a;
                        Object obj12 = linkedHashMap13.get(JSONObject.class);
                        if (obj12 == null) {
                            obj12 = h1.a;
                            linkedHashMap13.put(JSONObject.class, obj12);
                        }
                        androidx.lifecycle.f0 f0Var12 = (androidx.lifecycle.f0) obj12;
                        objD12 = aq0.a0.a(d0Var2, f0Var12, f0Var12);
                    }
                    if (objD12 != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    d0Var3 = this.V0;
                    if (gVar != null) {
                        if (d0Var != null || d0Var.e()) {
                            objD14 = d0Var.d();
                        } else {
                            LinkedHashMap linkedHashMap14 = com.alibaba.arch.lifecycle.d.a;
                            Object obj13 = linkedHashMap14.get(JSONObject.class);
                            if (obj13 == null) {
                                obj13 = i1.a;
                                linkedHashMap14.put(JSONObject.class, obj13);
                            }
                            androidx.lifecycle.f0 f0Var13 = (androidx.lifecycle.f0) obj13;
                            objD14 = aq0.a0.a(d0Var, f0Var13, f0Var13);
                        }
                        jSONObject3 = (JSONObject) objD14;
                        if (jSONObject3 != null) {
                            jSONObject4 = jSONObject3.getJSONObject((String) d0Var3.d());
                        } else {
                            jSONObject4 = null;
                        }
                        if (z2) {
                            aISkuLocalSyncTrackInfoA1 = null;
                        } else {
                            aISkuLocalSyncTrackInfoA1 = A1(aISkuLocalSyncTrackInfo);
                        }
                        gVar.c0("selectSkuPriceCo", jSONObject4, aISkuLocalSyncTrackInfoA1);
                    }
                    if (z2 && gVar != null) {
                        if (d0Var2 != null || d0Var2.e()) {
                            objD13 = d0Var2.d();
                        } else {
                            LinkedHashMap linkedHashMap15 = com.alibaba.arch.lifecycle.d.a;
                            Object obj14 = linkedHashMap15.get(JSONObject.class);
                            if (obj14 == null) {
                                obj14 = j1.a;
                                linkedHashMap15.put(JSONObject.class, obj14);
                            }
                            androidx.lifecycle.f0 f0Var14 = (androidx.lifecycle.f0) obj14;
                            objD13 = aq0.a0.a(d0Var2, f0Var14, f0Var14);
                        }
                        jSONObject = (JSONObject) objD13;
                        if (jSONObject != null) {
                            jSONObject2 = jSONObject.getJSONObject((String) d0Var3.d());
                        } else {
                            jSONObject2 = null;
                        }
                        gVar.c0("selectSkuBannerInfo", jSONObject2, A1(aISkuLocalSyncTrackInfo));
                    }
                }
            }
            if (com.aliexpress.android.moduleaisku.util.z.a.s1((JSONObject) liveData2.d())) {
                if (x1(true)) {
                    t1(this, str, 1);
                    return;
                }
                return;
            }
            galaxySKUPropertyValueArr4 = this.c0;
            if (galaxySKUPropertyValueArr4 != null) {
                zH = aISkuSelectHelper.h(galaxySKUPropertyValueArr4);
            } else {
                zH = false;
            }
            if (zH) {
                t1(this, str, 1);
            }
        }
        iSurgeon3.surgeon$dispatch("-909519601", new Object[]{this, galaxySKUPropertyValue});
        c2 = 0;
        aISkuLocalSyncTrackInfo = new AISkuLocalSyncTrackInfo();
        aISkuLocalSyncTrackInfo.setStartTime(System.currentTimeMillis());
        aISkuLocalSyncTrackInfo.setActionName(str);
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049529503")) {
            Object[] objArr2 = new Object[2];
            objArr2[c2] = this;
            objArr2[1] = aISkuLocalSyncTrackInfo;
            iSurgeon.surgeon$dispatch("1049529503", objArr2);
            liveData2 = liveData2;
        } else {
            this.l.m(Boolean.TRUE);
            zS1 = com.aliexpress.android.moduleaisku.util.z.a.s1((JSONObject) liveData2.d());
            d0Var = this.S;
            d0Var2 = this.W;
            gVar = this.c;
            if (zS1) {
                galaxySKUPropertyValueArr3 = this.c0;
                if (galaxySKUPropertyValueArr3 == null) {
                    liveData2 = liveData2;
                } else {
                    liveData2 = liveData2;
                }
                Result.constructor-impl(kotlin.l.a);
            } else {
                liveData2 = liveData2;
                if (d0Var2 != null) {
                    objD12 = d0Var2.d();
                } else {
                    objD12 = d0Var2.d();
                }
                if (objD12 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d0Var3 = this.V0;
                if (gVar != null) {
                    if (d0Var != null) {
                        objD14 = d0Var.d();
                    } else {
                        objD14 = d0Var.d();
                    }
                    jSONObject3 = (JSONObject) objD14;
                    if (jSONObject3 != null) {
                        jSONObject4 = jSONObject3.getJSONObject((String) d0Var3.d());
                    } else {
                        jSONObject4 = null;
                    }
                    if (z2) {
                        aISkuLocalSyncTrackInfoA1 = null;
                    } else {
                        aISkuLocalSyncTrackInfoA1 = A1(aISkuLocalSyncTrackInfo);
                    }
                    gVar.c0("selectSkuPriceCo", jSONObject4, aISkuLocalSyncTrackInfoA1);
                }
                if (z2) {
                    if (d0Var2 != null) {
                        objD13 = d0Var2.d();
                    } else {
                        objD13 = d0Var2.d();
                    }
                    jSONObject = (JSONObject) objD13;
                    if (jSONObject != null) {
                        jSONObject2 = jSONObject.getJSONObject((String) d0Var3.d());
                    } else {
                        jSONObject2 = null;
                    }
                    gVar.c0("selectSkuBannerInfo", jSONObject2, A1(aISkuLocalSyncTrackInfo));
                }
            }
        }
        if (com.aliexpress.android.moduleaisku.util.z.a.s1((JSONObject) liveData2.d())) {
            if (x1(true)) {
                t1(this, str, 1);
                return;
            }
            return;
        }
        galaxySKUPropertyValueArr4 = this.c0;
        if (galaxySKUPropertyValueArr4 != null) {
            zH = aISkuSelectHelper.h(galaxySKUPropertyValueArr4);
        } else {
            zH = false;
        }
        if (zH) {
            t1(this, str, 1);
        }
    }

    @NotNull
    public final LiveData<Integer> y2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "738786071") ? (LiveData) iSurgeon.surgeon$dispatch("738786071", new Object[]{this}) : this.i1;
    }

    public final void y3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "281602336")) {
            iSurgeon.surgeon$dispatch("281602336", new Object[]{this});
        } else {
            this.C.m(new com.alibaba.arch.lifecycle.b(kotlin.l.a));
        }
    }

    public final boolean z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1269313593") ? ((Boolean) iSurgeon.surgeon$dispatch("1269313593", new Object[]{this})).booleanValue() : ((Boolean) this.o.getValue()).booleanValue();
    }

    public final void z3(boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1723718113")) {
            iSurgeon.surgeon$dispatch("-1723718113", new Object[]{this, Boolean.valueOf(z2)});
        } else {
            this.Y0.m(new Pair(Boolean.valueOf(z2), Long.valueOf(System.nanoTime())));
        }
    }
}
