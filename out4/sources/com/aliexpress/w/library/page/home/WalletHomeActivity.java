package com.aliexpress.w.library.page.home;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.arch.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.n;
import com.aliexpress.common.util.j;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.home.bean.HomeHeaderBean;
import com.aliexpress.w.library.page.home.bean.SelectType;
import com.aliexpress.w.library.page.home.bean.WalletDTO;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeBonusFragment;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeMyCardFragment;
import com.aliexpress.w.library.page.home.fragment2.WalletHomePADFragment;
import ee1.b;
import hd1.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/aliexpress/w/library/page/home/WalletHomeActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "bindView", "initData", "Companion", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletHomeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletHomeActivity.kt\ncom/aliexpress/w/library/page/home/WalletHomeActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,273:1\n350#2,7:274\n*S KotlinDebug\n*F\n+ 1 WalletHomeActivity.kt\ncom/aliexpress/w/library/page/home/WalletHomeActivity\n*L\n259#1:274,7\n*E\n"})
public final class WalletHomeActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String FRAGMENT_TAG = "walletHomeFragment";

    @NotNull
    public static final String INDEX = "index";

    @NotNull
    public final LinkedHashMap a;
    public d b;

    @Nullable
    public wd1.a c;
    public ee1.b d;

    @NotNull
    public ArrayList e;

    @Nullable
    public WalletDTO f;

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SelectType.values().length];
            try {
                iArr[SelectType.Bonus.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelectType.MyCard.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelectType.PAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final class c implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void onPageScrollStateChanged(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1825748552")) {
                iSurgeon.surgeon$dispatch("-1825748552", new Object[]{this, Integer.valueOf(i)});
            }
        }

        public final void onPageScrolled(int i, float f, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "528813655")) {
                iSurgeon.surgeon$dispatch("528813655", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
            }
        }

        public final void onPageSelected(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1072468221")) {
                iSurgeon.surgeon$dispatch("-1072468221", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            WalletHomeActivity walletHomeActivity = WalletHomeActivity.this;
            ee1.b bVar = walletHomeActivity.d;
            if (bVar == null) {
                i.o("mViewModel");
                throw null;
            }
            bVar.O0().j(walletHomeActivity.e.get(i));
            d dVar = walletHomeActivity.b;
            if (dVar != null) {
                dVar.c.setType((SelectType) walletHomeActivity.e.get(i));
            } else {
                i.o("mBinding");
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.w.library.page.home.WalletHomeActivity$initData$2, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements l<SelectType, WalletHomeBaseFragment> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AnonymousClass2(Object obj) {
            super(1, obj, WalletHomeActivity.class, "createFragment2", "createFragment2(Lcom/aliexpress/w/library/page/home/bean/SelectType;)Lcom/aliexpress/w/library/page/home/fragment2/WalletHomeBaseFragment;", 0);
        }

        @NotNull
        public final WalletHomeBaseFragment invoke(@NotNull SelectType selectType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-348573323")) {
                return (WalletHomeBaseFragment) iSurgeon.surgeon$dispatch("-348573323", new Object[]{this, selectType});
            }
            i.f(selectType, "p0");
            return WalletHomeActivity.access$createFragment2((WalletHomeActivity) ((CallableReference) this).receiver, selectType);
        }
    }

    public WalletHomeActivity() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strG = e.q().g();
        i.e(strG, "getInstance().countryCode");
        linkedHashMap.put("shipTo", strG);
        this.a = linkedHashMap;
        this.e = r.i(new SelectType[]{SelectType.MyCard});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final WalletHomeBaseFragment access$createFragment2(WalletHomeActivity walletHomeActivity, SelectType selectType) throws NoWhenBranchMatchedException {
        walletHomeActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-475645835")) {
            return (WalletHomeBaseFragment) iSurgeon.surgeon$dispatch("-475645835", new Object[]{walletHomeActivity, selectType});
        }
        int i = b.a[selectType.ordinal()];
        if (i == 1) {
            return WalletHomeBonusFragment.h.a();
        }
        if (i == 2) {
            return WalletHomeMyCardFragment.k.a();
        }
        if (i == 3) {
            return WalletHomePADFragment.h.a();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void access$onLoginFailed(WalletHomeActivity walletHomeActivity) {
        walletHomeActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358222193")) {
            iSurgeon.surgeon$dispatch("-1358222193", new Object[]{walletHomeActivity});
        } else {
            walletHomeActivity.finish();
        }
    }

    public static final void access$onSignInSuccess(WalletHomeActivity walletHomeActivity) {
        walletHomeActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2066107948")) {
            iSurgeon.surgeon$dispatch("-2066107948", new Object[]{walletHomeActivity});
        } else {
            walletHomeActivity.initData();
        }
    }

    public static void n(WalletHomeActivity walletHomeActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-943748720")) {
            iSurgeon.surgeon$dispatch("-943748720", new Object[]{walletHomeActivity});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2066107948")) {
            iSurgeon2.surgeon$dispatch("-2066107948", new Object[]{walletHomeActivity});
        } else {
            walletHomeActivity.initData();
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    public static void o(final WalletHomeActivity walletHomeActivity, com.alibaba.arch.i iVar) {
        final WalletDTO walletDTO;
        String str;
        String padTabText;
        Uri data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1306921454")) {
            iSurgeon.surgeon$dispatch("1306921454", new Object[]{walletHomeActivity, iVar});
            return;
        }
        if (!i.a(iVar.a, h.d) || (walletDTO = (WalletDTO) iVar.b) == null) {
            return;
        }
        walletHomeActivity.f = walletDTO;
        walletHomeActivity.a.put("walletStatus", String.valueOf(walletDTO.getWalletStatus()));
        d dVar = walletHomeActivity.b;
        if (dVar == null) {
            i.o("mBinding");
            throw null;
        }
        dVar.b.showSetting(true);
        HomeHeaderBean homePageHeaderDTO = walletDTO.getHomePageHeaderDTO();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1533146982")) {
            iSurgeon2.surgeon$dispatch("1533146982", new Object[]{walletHomeActivity, homePageHeaderDTO});
        } else {
            Intent intent = walletHomeActivity.getIntent();
            HashMap mapC = j.c((intent == null || (data = intent.getData()) == null) ? null : data.toString());
            if (mapC == null || (str = (String) mapC.get("index")) == null) {
                str = "card";
            }
            String pageHeadText = homePageHeaderDTO != null ? homePageHeaderDTO.getPageHeadText() : null;
            SelectType selectType = SelectType.Bonus;
            if (str.equals(selectType.getValue())) {
                walletHomeActivity.e = r.i(new SelectType[]{selectType});
                if (homePageHeaderDTO != null) {
                    padTabText = homePageHeaderDTO.getBonusTabText();
                    pageHeadText = padTabText;
                } else {
                    pageHeadText = null;
                }
            } else {
                SelectType selectType2 = SelectType.MyCard;
                if (str.equals(selectType2.getValue())) {
                    walletHomeActivity.e = r.i(new SelectType[]{selectType2});
                    if (homePageHeaderDTO != null) {
                        padTabText = homePageHeaderDTO.getCardTabText();
                        pageHeadText = padTabText;
                    } else {
                        pageHeadText = null;
                    }
                } else {
                    SelectType selectType3 = SelectType.PAD;
                    if (str.equals(selectType3.getValue())) {
                        walletHomeActivity.e = r.i(new SelectType[]{selectType3});
                        if (homePageHeaderDTO != null) {
                            padTabText = homePageHeaderDTO.getPadTabText();
                            pageHeadText = padTabText;
                        } else {
                            pageHeadText = null;
                        }
                    }
                }
            }
            wd1.a aVar = walletHomeActivity.c;
            if (aVar != null) {
                aVar.setData(walletHomeActivity.e);
            }
            d dVar2 = walletHomeActivity.b;
            if (dVar2 == null) {
                i.o("mBinding");
                throw null;
            }
            dVar2.b.setTitle(pageHeadText);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "940563288")) {
                iSurgeon3.surgeon$dispatch("940563288", new Object[]{walletHomeActivity, str});
            } else {
                int iQ = walletHomeActivity.q(str);
                SelectType selectType4 = (SelectType) walletHomeActivity.e.get(iQ);
                d dVar3 = walletHomeActivity.b;
                if (dVar3 == null) {
                    i.o("mBinding");
                    throw null;
                }
                dVar3.c.init(selectType4);
                d dVar4 = walletHomeActivity.b;
                if (dVar4 == null) {
                    i.o("mBinding");
                    throw null;
                }
                if (dVar4.d.getCurrentItem() == iQ) {
                    ee1.b bVar = walletHomeActivity.d;
                    if (bVar == null) {
                        i.o("mViewModel");
                        throw null;
                    }
                    bVar.O0().j(selectType4);
                } else {
                    d dVar5 = walletHomeActivity.b;
                    if (dVar5 == null) {
                        i.o("mBinding");
                        throw null;
                    }
                    dVar5.d.setCurrentItem(iQ);
                }
                walletHomeActivity.p(selectType4);
            }
        }
        d dVar6 = walletHomeActivity.b;
        if (dVar6 != null) {
            dVar6.b.setHelpCenterOnClickListener(new kv1.a<kotlin.l>() { // from class: com.aliexpress.w.library.page.home.WalletHomeActivity$initObserver$1$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m6invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m6invoke() {
                    String cardHelpCenterLink;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1302068565")) {
                        iSurgeon4.surgeon$dispatch("-1302068565", new Object[]{this});
                        return;
                    }
                    SelectType selectType5 = SelectType.Bonus;
                    b bVar2 = this.this$0.d;
                    if (bVar2 == null) {
                        i.o("mViewModel");
                        throw null;
                    }
                    if (selectType5 == bVar2.O0().d()) {
                        cardHelpCenterLink = walletDTO.getBonusHelpCenterLink();
                        ke.i.F(this.this$0.getPage(), "Bonus_Page_helpCenter_click", this.this$0.a);
                    } else {
                        SelectType selectType6 = SelectType.PAD;
                        b bVar3 = this.this$0.d;
                        if (bVar3 == null) {
                            i.o("mViewModel");
                            throw null;
                        }
                        if (selectType6 == bVar3.O0().d()) {
                            cardHelpCenterLink = walletDTO.getPadHelpCenterLink();
                            ke.i.F(this.this$0.getPage(), "Pad_Page_helpCenter_click", this.this$0.a);
                        } else {
                            cardHelpCenterLink = walletDTO.getCardHelpCenterLink();
                            ke.i.F(this.this$0.getPage(), "Cards_Page_helpCenter_click", this.this$0.a);
                        }
                    }
                    Nav.d(this.this$0).z(cardHelpCenterLink);
                }
            });
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    public final void bindView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1116525838")) {
            iSurgeon.surgeon$dispatch("-1116525838", new Object[]{this});
            return;
        }
        oi.d.e(Color.parseColor("#ffffff"), 0, this);
        oi.d.g(this);
        d dVar = this.b;
        if (dVar == null) {
            i.o("mBinding");
            throw null;
        }
        dVar.a().setPadding(0, oi.d.b(this), 0, 0);
        d dVar2 = this.b;
        if (dVar2 != null) {
            dVar2.b.setSettingOnClickListener(new kv1.a<kotlin.l>() { // from class: com.aliexpress.w.library.page.home.WalletHomeActivity.bindView.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m5invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m5invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "693898313")) {
                        iSurgeon2.surgeon$dispatch("693898313", new Object[]{this});
                    } else {
                        Nav.d(WalletHomeActivity.this).z("https://m.aliexpress.com/app/w/setting.htm");
                    }
                }
            });
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public final void initData() {
        Uri data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1758615450")) {
            iSurgeon.surgeon$dispatch("1758615450", new Object[]{this});
            return;
        }
        this.d = id1.a.k(this);
        Intent intent = getIntent();
        HashMap mapC = j.c((intent == null || (data = intent.getData()) == null) ? null : data.toString());
        String str = mapC != null ? (String) mapC.get("source") : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-453745980")) {
            iSurgeon2.surgeon$dispatch("-453745980", new Object[]{this, str});
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (str != null) {
                linkedHashMap.put("source", str);
                this.a.put("source", str);
            }
            ke.i.g("Wallet_Home_exp", linkedHashMap);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1230998162")) {
            iSurgeon3.surgeon$dispatch("-1230998162", new Object[]{this});
        } else {
            ee1.b bVar = this.d;
            if (bVar == null) {
                i.o("mViewModel");
                throw null;
            }
            bVar.P0().f(this, new com.aliexpress.adc.ui.impl.page.e(this, 2));
        }
        d dVar = this.b;
        if (dVar == null) {
            i.o("mBinding");
            throw null;
        }
        dVar.d.setOffscreenPageLimit(this.e.size());
        d dVar2 = this.b;
        if (dVar2 == null) {
            i.o("mBinding");
            throw null;
        }
        dVar2.d.addOnPageChangeListener(new c());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        i.e(supportFragmentManager, "supportFragmentManager");
        wd1.a aVar = new wd1.a(supportFragmentManager, new AnonymousClass2(this));
        this.c = aVar;
        d dVar3 = this.b;
        if (dVar3 == null) {
            i.o("mBinding");
            throw null;
        }
        dVar3.d.setAdapter(aVar);
        d dVar4 = this.b;
        if (dVar4 != null) {
            dVar4.c.setSwitchListener(new l<SelectType, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.WalletHomeActivity.initData.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: com.aliexpress.w.library.page.home.WalletHomeActivity$initData$3$a */
                public /* synthetic */ class a {
                    public static final /* synthetic */ int[] a;

                    static {
                        int[] iArr = new int[SelectType.values().length];
                        try {
                            iArr[SelectType.Bonus.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[SelectType.MyCard.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[SelectType.PAD.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        a = iArr;
                    }
                }

                {
                    super(1);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
                    invoke((SelectType) obj);
                    return kotlin.l.a;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void invoke(@NotNull SelectType selectType) throws NoWhenBranchMatchedException {
                    Pair pair;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "304898484")) {
                        iSurgeon4.surgeon$dispatch("304898484", new Object[]{this, selectType});
                        return;
                    }
                    i.f(selectType, "type");
                    WalletHomeActivity.this.p(selectType);
                    d dVar5 = WalletHomeActivity.this.b;
                    if (dVar5 == null) {
                        i.o("mBinding");
                        throw null;
                    }
                    dVar5.d.setCurrentItem(WalletHomeActivity.this.q(selectType.getValue()), true);
                    int i = a.a[selectType.ordinal()];
                    if (i == 1) {
                        pair = new Pair("Bonus_Page_Bonus_Button_click", "page_bonus_bonus_button");
                    } else if (i == 2) {
                        pair = new Pair("Cards_Page_Cards_Button_click", "page_cards_cards_button");
                    } else {
                        if (i != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        pair = new Pair("PAD_Page_PAD_Button_click", "page_pad_pad_button");
                    }
                    wd1.a aVar2 = WalletHomeActivity.this.c;
                    if (aVar2 != null) {
                        aVar2.g();
                    }
                }
            });
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1586263269")) {
            iSurgeon.surgeon$dispatch("-1586263269", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        d dVarB = d.b(getLayoutInflater());
        i.e(dVarB, "inflate(layoutInflater)");
        this.b = dVarB;
        setContentView(dVarB.a());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1112561683")) {
            iSurgeon2.surgeon$dispatch("1112561683", new Object[]{this});
        } else {
            try {
                if (j61.a.b().k()) {
                    new Handler(Looper.getMainLooper()).post(new n(this, 1));
                } else {
                    bg0.a.b(this, new a(this));
                }
            } catch (Throwable unused) {
            }
        }
        bindView();
    }

    public final void p(SelectType selectType) {
        String bonusHelpCenterLink;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "776402886")) {
            iSurgeon.surgeon$dispatch("776402886", new Object[]{this, selectType});
            return;
        }
        int i = b.a[selectType.ordinal()];
        if (i == 1) {
            d dVar = this.b;
            if (dVar == null) {
                i.o("mBinding");
                throw null;
            }
            WalletDTO walletDTO = this.f;
            bonusHelpCenterLink = walletDTO != null ? walletDTO.getBonusHelpCenterLink() : null;
            dVar.b.showHelpCenter(true ^ (bonusHelpCenterLink == null || bonusHelpCenterLink.length() == 0));
            return;
        }
        if (i == 2) {
            d dVar2 = this.b;
            if (dVar2 == null) {
                i.o("mBinding");
                throw null;
            }
            WalletDTO walletDTO2 = this.f;
            bonusHelpCenterLink = walletDTO2 != null ? walletDTO2.getCardHelpCenterLink() : null;
            dVar2.b.showHelpCenter(true ^ (bonusHelpCenterLink == null || bonusHelpCenterLink.length() == 0));
            return;
        }
        if (i != 3) {
            return;
        }
        d dVar3 = this.b;
        if (dVar3 == null) {
            i.o("mBinding");
            throw null;
        }
        WalletDTO walletDTO3 = this.f;
        bonusHelpCenterLink = walletDTO3 != null ? walletDTO3.getPadHelpCenterLink() : null;
        dVar3.b.showHelpCenter(true ^ (bonusHelpCenterLink == null || bonusHelpCenterLink.length() == 0));
    }

    public final int q(String str) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1537115684")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1537115684", new Object[]{this, str})).intValue();
        }
        try {
            Iterator it = this.e.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (i.a(((SelectType) it.next()).getValue(), str)) {
                    break;
                }
                i2++;
            }
            if (i2 >= 0) {
                i = i2;
            }
            Result.constructor-impl(kotlin.l.a);
            return i;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return i;
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
