package com.alibaba.global.verifysdk.card;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.p002lifecycle.f0;
import androidx.p002lifecycle.z0;
import aq0.a0;
import aq0.z;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.aliexpresshd.push.y;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.pojo.CardExpiryDateValidationData;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.widgets.AddCardView;
import com.alibaba.global.payment.ui.widgets.CardDateLayout;
import com.alibaba.global.payment.ui.widgets.CardNumberLayout;
import com.alibaba.global.payment.ui.widgets.IconTextView;
import com.alibaba.global.verifysdk.base.InitData;
import com.alibaba.global.verifysdk.base.SubmitResp;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarView;
import com.aliexpress.android.moduleaidetail.ui.bottombar.r0;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.android.placeorder.ui.PlaceOrderFragment;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ahe.view.AHEAEDetailImageTextBannerWidgetNode;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment;
import com.aliexpress.module.cart.engine.data.RenderData;
import com.aliexpress.module.global.wallet.ae.AEWalletPopoverActivity;
import com.aliexpress.module.placeorder.biz.components_v2.pay_after_delivery.galaxy.PayAfterDeliveryVH;
import com.aliexpress.module.placeorder.biz.ui.UseCoinsDialogFragment;
import com.aliexpress.module.shippingmethod.v2.components.shipTo.ShipToProvider;
import com.aliexpress.w.library.page.home.rep.WalletHomePADRepository;
import com.aliexpress.w.library.page.home.rep.WalletHomeRepository;
import com.aliexpress.w.library.page.rebind.vm.RebindVerifyViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/verifysdk/card/i;", "Lcom/alibaba/global/verifysdk/base/a;", "<init>", "()V", "a", "VerifySDK_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardVerifyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardVerifyFragment.kt\ncom/alibaba/global/verifysdk/card/CardVerifyFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,443:1\n1#2:444\n1855#3,2:445\n107#4:447\n79#4,22:448\n*S KotlinDebug\n*F\n+ 1 CardVerifyFragment.kt\ncom/alibaba/global/verifysdk/card/CardVerifyFragment\n*L\n222#1:445,2\n392#1:447\n392#1:448,22\n*E\n"})
public final class i extends com.alibaba.global.verifysdk.base.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final a f12562r = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public tk.b f12567j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CardViewModel f12568k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public CardVerifyData f12570m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public CardNumberLayout f12572o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public CardDateLayout f12573p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final mk.a f12574q;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f12563f = "card_number";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f12564g = "card_date";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f12565h = "card_cvv";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f12566i = "card_cpf";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final io.reactivex.disposables.a f12569l = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public String f12571n = "cardno_challenge_verification";

    @SourceDebugExtension({"SMAP\nCardVerifyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardVerifyFragment.kt\ncom/alibaba/global/verifysdk/card/CardVerifyFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,443:1\n1#2:444\n*E\n"})
    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final i a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-880826171")) {
                return (i) iSurgeon.surgeon$dispatch("-880826171", new Object[]{this, str});
            }
            i iVar = new i();
            iVar.f12571n = str;
            return iVar;
        }
    }

    public i() {
        mk.a aVar = new mk.a();
        aVar.a(new com.alibaba.global.verifysdk.card.a(this));
        this.f12574q = aVar;
    }

    public static void Q2(i iVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1096365267")) {
            iSurgeon.surgeon$dispatch("1096365267", new Object[]{iVar, str});
            return;
        }
        kotlin.jvm.internal.i.f(iVar, "this$0");
        tk.b bVar = iVar.f12567j;
        if (bVar != null) {
            bVar.f16206e.setVisibility(8);
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }

    public static void R2(i iVar, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-458599942")) {
            iSurgeon.surgeon$dispatch("-458599942", new Object[]{iVar, num});
            return;
        }
        kotlin.jvm.internal.i.f(iVar, "this$0");
        if (num != null && num.intValue() == 2) {
            iVar.P2();
        } else {
            iVar.G2();
        }
    }

    public static void S2(i iVar, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943826389")) {
            iSurgeon.surgeon$dispatch("1943826389", new Object[]{iVar, bool});
            return;
        }
        kotlin.jvm.internal.i.f(iVar, "this$0");
        kotlin.jvm.internal.i.e(bool, "res");
        if (bool.booleanValue()) {
            iVar.b3();
            lj.f fVar = sk.a.f15916b;
            if (fVar != null) {
                fVar.b(iVar.getPage(), "result_overlimit_exp", a0.b(new StringBuilder(), iVar.f12571n, ".result.0"), iVar.getKvMap());
            }
        }
    }

    public static void T2(i iVar, String str) {
        CardDateLayout cardDateLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1440373505")) {
            iSurgeon.surgeon$dispatch("-1440373505", new Object[]{str, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(str, "$cardName");
        kotlin.jvm.internal.i.f(iVar, "this$0");
        if (str.equals(iVar.f12563f)) {
            CardNumberLayout cardNumberLayout = iVar.f12572o;
            if (cardNumberLayout != null) {
                cardNumberLayout.setRequestFocus();
                return;
            }
            return;
        }
        if (!str.equals(iVar.f12564g) || (cardDateLayout = iVar.f12573p) == null) {
            return;
        }
        cardDateLayout.setFocusDisable();
    }

    public static void U2(i iVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-686491571")) {
            iSurgeon.surgeon$dispatch("-686491571", new Object[]{iVar, view});
        } else {
            kotlin.jvm.internal.i.f(iVar, "this$0");
            iVar.b3();
        }
    }

    public static void V2(i iVar, SubmitResp submitResp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140256222")) {
            iSurgeon.surgeon$dispatch("2140256222", new Object[]{iVar, submitResp});
            return;
        }
        kotlin.jvm.internal.i.f(iVar, "this$0");
        kotlin.jvm.internal.i.e(submitResp, "it");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-103178342")) {
            iSurgeon2.surgeon$dispatch("-103178342", new Object[]{iVar, submitResp});
            return;
        }
        if (submitResp.getIdentityResult()) {
            lj.f fVar = sk.a.f15916b;
            if (fVar != null) {
                fVar.b(iVar.getPage(), "result_success_exp", a0.b(new StringBuilder(), iVar.f12571n, ".result.0"), iVar.getKvMap());
            }
            com.alibaba.global.verifysdk.a.InterfaceC0101a interfaceC0101aK2 = iVar.K2();
            Map<String, String> map = submitResp.toMap();
            map.put("token", submitResp.getBizToken());
            kotlin.l lVar = kotlin.l.a;
            interfaceC0101aK2.onResult(AgooPushMessageRecallInfo.STATUS_DISMISS_BY_SWIPE, map);
        }
    }

    public static void W2(i iVar, com.alibaba.global.verifysdk.base.e.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-762607799")) {
            iSurgeon.surgeon$dispatch("-762607799", new Object[]{iVar, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(iVar, "this$0");
        iVar.c3(aVar.b());
        lj.f fVar = sk.a.f15916b;
        if (fVar != null) {
            String page = iVar.getPage();
            String strB = a0.b(new StringBuilder(), iVar.f12571n, ".result.0");
            Map<String, String> kvMap = iVar.getKvMap();
            kvMap.put("errorCode", aVar.a());
            kotlin.l lVar = kotlin.l.a;
            fVar.b(page, "result_failure_exp", strB, kvMap);
        }
    }

    public static void X2(i iVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "829311068")) {
            iSurgeon.surgeon$dispatch("829311068", new Object[]{iVar, str});
            return;
        }
        kotlin.jvm.internal.i.f(iVar, "this$0");
        tk.b bVar = iVar.f12567j;
        if (bVar != null) {
            bVar.f16206e.setVisibility(8);
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }

    public static void Y2(i iVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-926429260")) {
            iSurgeon.surgeon$dispatch("-926429260", new Object[]{iVar, view});
        } else {
            kotlin.jvm.internal.i.f(iVar, "this$0");
            iVar.d3();
        }
    }

    public static void Z2(i iVar, TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1872330144")) {
            iSurgeon.surgeon$dispatch("-1872330144", new Object[]{iVar, textView});
        } else {
            iVar.d3();
        }
    }

    @Override // com.alibaba.global.verifysdk.base.a
    public final void E2(@Nullable InitData.Navigation navigation) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-923974694")) {
            iSurgeon.surgeon$dispatch("-923974694", new Object[]{this, navigation});
            return;
        }
        if (navigation == null) {
            tk.b bVar = this.f12567j;
            if (bVar != null) {
                bVar.f16204c.b().setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
        }
        tk.b bVar2 = this.f12567j;
        if (bVar2 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        bVar2.f16204c.b().setVisibility(0);
        if (navigation.getHasClose()) {
            tk.b bVar3 = this.f12567j;
            if (bVar3 == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            bVar3.f16204c.f16224b.setVisibility(0);
        } else {
            tk.b bVar4 = this.f12567j;
            if (bVar4 == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            bVar4.f16204c.f16224b.setVisibility(0);
        }
        tk.b bVar5 = this.f12567j;
        if (bVar5 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        bVar5.f16204c.f16224b.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.verifysdk.card.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        i.U2((i) this, view);
                        break;
                    case 1:
                        BottomBarView.a(view, (BottomBarView) this);
                        break;
                    case 2:
                        PlaceOrderFragment.G2((PlaceOrderFragment) this, view);
                        break;
                    case 3:
                        AEWalletPopoverActivity.p((AEWalletPopoverActivity) this, view);
                        break;
                    case 4:
                        ((UseCoinsDialogFragment) this).J2(0);
                        break;
                    case 5:
                        ShipToProvider.ShipToViewHolder.X((ShipToProvider.ShipToViewHolder) this, view);
                        break;
                    default:
                        wu0.b bVar6 = (wu0.b) this;
                        aj1.j.c(bVar6.a(), "close_click", (Map) null);
                        bVar6.b();
                        break;
                }
            }
        });
        String pageTitle = navigation.getPageTitle();
        if (pageTitle != null) {
            tk.b bVar6 = this.f12567j;
            if (bVar6 != null) {
                bVar6.f16204c.f16225c.setText(pageTitle);
            } else {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
        }
    }

    @Override // com.alibaba.global.verifysdk.base.a
    public final void F2(@NotNull View view) {
        String confirmBtnTxt;
        String mainHint;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171317966")) {
            iSurgeon.surgeon$dispatch("171317966", new Object[]{this, view});
            return;
        }
        tk.b bVarA = tk.b.a(view);
        kotlin.jvm.internal.i.e(bVarA, "bind(root)");
        this.f12567j = bVarA;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-912329684")) {
            iSurgeon2.surgeon$dispatch("-912329684", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        this.f12568k = InstrumentAPI.support(iSurgeon3, "1650358772") ? (CardViewModel) iSurgeon3.surgeon$dispatch("1650358772", new Object[]{this}) : (CardViewModel) new z0(this, new p(new com.alibaba.global.verifysdk.base.d("mtop.ae.aepay.consumer.identity.verifyCard"))).a(CardViewModel.class);
        CardVerifyData cardVerifyData = this.f12570m;
        if (cardVerifyData != null) {
            String mainTitle = cardVerifyData.getMainTitle();
            if (mainTitle != null) {
                tk.b bVar = this.f12567j;
                if (bVar == null) {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
                bVar.f16207f.setText(mainTitle);
            }
            CardVerifyData cardVerifyData2 = this.f12570m;
            if (cardVerifyData2 != null && cardVerifyData2.getMainHint() != null) {
                tk.b bVar2 = this.f12567j;
                if (bVar2 == null) {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
                CardVerifyData cardVerifyData3 = this.f12570m;
                if (cardVerifyData3 == null || (mainHint = cardVerifyData3.getMainHint()) == null) {
                    mainHint = CodeInputView.EMPTY_TEXT;
                }
                bVar2.f16208g.setText(u1.b.a(mainHint));
                tk.b bVar3 = this.f12567j;
                if (bVar3 == null) {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
                uk.a.a(bVar3.f16208g, new j(), 24);
            }
            tk.b bVar4 = this.f12567j;
            if (bVar4 == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            bVar4.f16205d.setOnClickListener(new y(this, 1));
            CardVerifyData cardVerifyData4 = this.f12570m;
            if (cardVerifyData4 != null && (confirmBtnTxt = cardVerifyData4.getConfirmBtnTxt()) != null) {
                tk.b bVar5 = this.f12567j;
                if (bVar5 == null) {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
                bVar5.f16205d.setText(confirmBtnTxt);
            }
            CardVerifyData cardVerifyData5 = this.f12570m;
            kotlin.jvm.internal.i.c(cardVerifyData5);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1008500638")) {
                iSurgeon4.surgeon$dispatch("-1008500638", new Object[]{this, cardVerifyData5});
            } else {
                ArrayList<String> arrayList = new ArrayList();
                tk.b bVar6 = this.f12567j;
                if (bVar6 == null) {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
                bVar6.f16202a.removeAllViews();
                arrayList.clear();
                boolean needVerifyCardNo = cardVerifyData5.getNeedVerifyCardNo();
                String str = this.f12563f;
                if (needVerifyCardNo) {
                    arrayList.add(str);
                }
                boolean needVerifyExpiredDate = cardVerifyData5.getNeedVerifyExpiredDate();
                String str2 = this.f12564g;
                if (needVerifyExpiredDate) {
                    arrayList.add(str2);
                }
                if (cardVerifyData5.getNeedVerifyCvv()) {
                    arrayList.add(this.f12565h);
                }
                if (cardVerifyData5.getNeedVerifyCpf()) {
                    arrayList.add(this.f12566i);
                }
                for (String str3 : arrayList) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-343870667")) {
                        iSurgeon5.surgeon$dispatch("-343870667", new Object[]{this, str3});
                    } else {
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        Context context = getContext();
                        kotlin.jvm.internal.i.c(context);
                        layoutParams.setMargins(0, com.alibaba.global.payment.sdk.util.h.a(context, 16.0f), 0, 0);
                        tk.b bVar7 = this.f12567j;
                        if (bVar7 == null) {
                            kotlin.jvm.internal.i.o("binding");
                            throw null;
                        }
                        bVar7.f16202a.addView(a3(str3), layoutParams);
                    }
                }
                if (!arrayList.isEmpty()) {
                    final String str4 = (String) kotlin.collections.y.G(arrayList);
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "-683173081")) {
                        iSurgeon6.surgeon$dispatch("-683173081", new Object[]{this, str4});
                    } else {
                        View viewA3 = a3(str4);
                        if (viewA3 != null) {
                            viewA3.postDelayed(new Runnable() { // from class: com.alibaba.global.verifysdk.card.c
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i10) {
                                        case 0:
                                            i.T2((i) this, (String) str4);
                                            break;
                                        case 1:
                                            com.aliexpress.android.placeorder.ui.m.a((com.aliexpress.android.placeorder.ui.m) str4, (OrderTotalData.PriceReminder) this);
                                            break;
                                        default:
                                            AHEAEDetailImageTextBannerWidgetNode.c((SpannableStringBuilder) str4, (AEDetailRichTextBannerItem) this);
                                            break;
                                    }
                                }
                            }, 100L);
                        }
                    }
                    String str5 = (String) kotlin.collections.y.P(arrayList);
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "-1746456757")) {
                        iSurgeon7.surgeon$dispatch("-1746456757", new Object[]{this, str5});
                    } else {
                        boolean zA = kotlin.jvm.internal.i.a(str5, str);
                        mk.a aVar = this.f12574q;
                        if (zA) {
                            ISurgeon iSurgeon8 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon8, "494542707")) {
                                iSurgeon8.surgeon$dispatch("494542707", new Object[]{this});
                            } else {
                                CardNumberLayout cardNumberLayout = this.f12572o;
                                if (cardNumberLayout != null) {
                                    cardNumberLayout.setImeIsDone(true);
                                    cardNumberLayout.setDoneClickEventListener(aVar);
                                }
                            }
                        } else if (kotlin.jvm.internal.i.a(str5, str2)) {
                            ISurgeon iSurgeon9 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon9, "-152300882")) {
                                iSurgeon9.surgeon$dispatch("-152300882", new Object[]{this});
                            } else {
                                CardDateLayout cardDateLayout = this.f12573p;
                                if (cardDateLayout != null) {
                                    cardDateLayout.setImeIsDone(true);
                                    cardDateLayout.setDoneClickEventListener(aVar);
                                }
                            }
                        }
                    }
                }
            }
        }
        ISurgeon iSurgeon10 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon10, "-1707356103")) {
            iSurgeon10.surgeon$dispatch("-1707356103", new Object[]{this});
        } else {
            IconTextData iconTextData = new IconTextData();
            CardVerifyData cardVerifyData6 = this.f12570m;
            iconTextData.iconUrl = cardVerifyData6 != null ? cardVerifyData6.getBtmHintIcon() : null;
            CardVerifyData cardVerifyData7 = this.f12570m;
            iconTextData.text = cardVerifyData7 != null ? cardVerifyData7.getBtmHint() : null;
            iconTextData.textSize = 11.0d;
            iconTextData.textColor = "#666666";
            iconTextData.bgColor = "#FFFFFF";
            iconTextData.alignment = "center";
            tk.b bVar8 = this.f12567j;
            if (bVar8 == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            IconTextView.bindData$default(bVar8.f16203b, iconTextData, null, 2, null);
        }
        CardVerifyData cardVerifyData8 = this.f12570m;
        c3(cardVerifyData8 != null ? cardVerifyData8.getErrorMsg() : null);
        ISurgeon iSurgeon11 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon11, "1875409152")) {
            iSurgeon11.surgeon$dispatch("1875409152", new Object[]{this});
            return;
        }
        CardViewModel cardViewModel = this.f12568k;
        if (cardViewModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        cardViewModel.H0().f(this, new f0() { // from class: com.alibaba.global.verifysdk.card.d
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        i.R2((i) this, (Integer) obj);
                        break;
                    case 1:
                        ANCContainerView.p((ANCContainerView) this, (List) obj);
                        break;
                    case 2:
                        ANCCartFragment.H2((ANCCartFragment) this, (RenderData) obj);
                        break;
                    default:
                        WalletHomePADRepository.a((WalletHomePADRepository.renderPAD.1.1) this, obj);
                        break;
                }
            }
        });
        CardViewModel cardViewModel2 = this.f12568k;
        if (cardViewModel2 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        cardViewModel2.X0().f(this, new f0() { // from class: com.alibaba.global.verifysdk.card.e
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        i.V2((i) this, (SubmitResp) obj);
                        break;
                    case 1:
                        ANCContainerView.n((ANCContainerView) this, (List) obj);
                        break;
                    case 2:
                        ANCCartFragment.E2((ANCCartFragment) this, (JSONObject) obj);
                        break;
                    default:
                        WalletHomeRepository.a((WalletHomeRepository.requestWalletStatus.1.1) this, obj);
                        break;
                }
            }
        });
        CardViewModel cardViewModel3 = this.f12568k;
        if (cardViewModel3 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        cardViewModel3.V0().f(this, new f0() { // from class: com.alibaba.global.verifysdk.card.f
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        i.W2((i) this, (com.alibaba.global.verifysdk.base.e.a) obj);
                        break;
                    case 1:
                        ANCContainerView.i((ANCContainerView) this, (JSONObject) obj);
                        break;
                    case 2:
                        r0.a((r0) this, (String) obj);
                        break;
                    case 3:
                        AISkuNPANCBottomBarVHV2.m0((AISkuNPANCBottomBarVHV2) this, (i70.a) obj);
                        break;
                    default:
                        RebindVerifyViewModel.S0((RebindVerifyViewModel.reSendCode.1) this, obj);
                        break;
                }
            }
        });
        CardViewModel cardViewModel4 = this.f12568k;
        if (cardViewModel4 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        cardViewModel4.W0().f(this, new f0() { // from class: com.alibaba.global.verifysdk.card.g
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        i.S2((i) this, (Boolean) obj);
                        break;
                    case 1:
                        AISkuNPANCBottomBarVHV2.d0((AISkuNPANCBottomBarVHV2) this, (GalaxySKUInfo) obj);
                        break;
                    default:
                        PayAfterDeliveryVH.create.1.Y((AppCompatCheckBox) this, (Boolean) obj);
                        break;
                }
            }
        });
    }

    @Override // com.alibaba.global.verifysdk.base.a
    public final int I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-201515844")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-201515844", new Object[]{this})).intValue();
        }
        return 2131559612;
    }

    @Override // com.alibaba.global.verifysdk.base.a
    public final void M2(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-426861345")) {
            iSurgeon.surgeon$dispatch("-426861345", new Object[]{this, jSONObject});
            return;
        }
        try {
            CardVerifyData cardVerifyData = (CardVerifyData) JSON.toJavaObject(jSONObject, CardVerifyData.class);
            if (cardVerifyData != null) {
                this.f12570m = cardVerifyData;
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final View a3(String str) {
        String expiredDateHint;
        String cardNoHint;
        CardNumberLayout cardNumberLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038122523")) {
            return (View) iSurgeon.surgeon$dispatch("-1038122523", new Object[]{this, str});
        }
        if (getContext() != null) {
            if (kotlin.jvm.internal.i.a(str, this.f12563f)) {
                if (this.f12572o == null) {
                    Context context = getContext();
                    kotlin.jvm.internal.i.c(context);
                    this.f12572o = new CardNumberLayout(context);
                    CardVerifyData cardVerifyData = this.f12570m;
                    if (cardVerifyData != null && (cardNoHint = cardVerifyData.getCardNoHint()) != null && (cardNumberLayout = this.f12572o) != null) {
                        cardNumberLayout.setCardNumberInputHint(cardNoHint);
                    }
                    CardNumberLayout cardNumberLayout2 = this.f12572o;
                    if (cardNumberLayout2 != null) {
                        cardNumberLayout2.setOnCardNumberChangedListener(new CardNumberLayout.g() { // from class: com.alibaba.global.verifysdk.card.h
                            @Override // com.alibaba.global.payment.ui.widgets.CardNumberLayout.g
                            public final void a(String str2) {
                                i.Q2(this.f12561a, str2);
                            }
                        });
                    }
                    CardNumberLayout cardNumberLayout3 = this.f12572o;
                    if (cardNumberLayout3 != null) {
                        CardVerifyData cardVerifyData2 = this.f12570m;
                        cardNumberLayout3.setCardLogo(cardVerifyData2 != null ? cardVerifyData2.getCardBrandIcon() : null);
                    }
                    CardNumberLayout cardNumberLayout4 = this.f12572o;
                    if (cardNumberLayout4 != null) {
                        InitData.RenderData renderDataJ2 = J2();
                        cardNumberLayout4.setOnCardNumberFocusChangedListener(new AddCardView.c(renderDataJ2 != null ? renderDataJ2.getPageUt() : null, "No", null));
                    }
                }
                return this.f12572o;
            }
            if (kotlin.jvm.internal.i.a(str, this.f12564g)) {
                if (this.f12573p == null) {
                    Context context2 = getContext();
                    kotlin.jvm.internal.i.c(context2);
                    this.f12573p = new CardDateLayout(context2);
                    CardVerifyData cardVerifyData3 = this.f12570m;
                    if (cardVerifyData3 != null && (expiredDateHint = cardVerifyData3.getExpiredDateHint()) != null) {
                        CardDateLayout cardDateLayout = this.f12573p;
                        if (cardDateLayout != null) {
                            cardDateLayout.setInputHint(expiredDateHint);
                        }
                        CardDateLayout cardDateLayout2 = this.f12573p;
                        if (cardDateLayout2 != null) {
                            cardDateLayout2.setFocusDisable();
                        }
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1454232028")) {
                            iSurgeon2.surgeon$dispatch("1454232028", new Object[]{this});
                        } else if (this.f12570m != null && this.f12573p != null) {
                            CardExpiryDateValidationData cardExpiryDateValidationData = new CardExpiryDateValidationData();
                            CardVerifyData cardVerifyData4 = this.f12570m;
                            cardExpiryDateValidationData.currentMonth = cardVerifyData4 != null ? cardVerifyData4.getCurrentMonth() : null;
                            CardVerifyData cardVerifyData5 = this.f12570m;
                            cardExpiryDateValidationData.currentYear = cardVerifyData5 != null ? cardVerifyData5.getCurrentYear() : null;
                            CardVerifyData cardVerifyData6 = this.f12570m;
                            cardExpiryDateValidationData.limitYear = cardVerifyData6 != null ? cardVerifyData6.getLimitYear() : null;
                            CardDateLayout cardDateLayout3 = this.f12573p;
                            if (cardDateLayout3 != null) {
                                cardDateLayout3.setCardExpiryDateValidationData(cardExpiryDateValidationData);
                            }
                        }
                    }
                    CardDateLayout cardDateLayout4 = this.f12573p;
                    if (cardDateLayout4 != null) {
                        cardDateLayout4.setOnCardExpiredDataChangedListener(new z(this));
                    }
                    CardDateLayout cardDateLayout5 = this.f12573p;
                    if (cardDateLayout5 != null) {
                        InitData.RenderData renderDataJ3 = J2();
                        cardDateLayout5.setOnCardExpiredDataFocusChangedListener(new AddCardView.c(renderDataJ3 != null ? renderDataJ3.getPageUt() : null, "Expire", null));
                    }
                }
                return this.f12573p;
            }
        }
        return null;
    }

    public final void b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797734517")) {
            iSurgeon.surgeon$dispatch("-1797734517", new Object[]{this});
            return;
        }
        lj.f fVar = sk.a.f15916b;
        if (fVar != null) {
            fVar.a(getPage(), "cancel_click", a0.b(new StringBuilder(), this.f12571n, ".cancel.0"), getKvMap());
        }
        CardViewModel cardViewModel = this.f12568k;
        if (cardViewModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        SubmitResp submitRespD = cardViewModel.X0().d();
        if (submitRespD == null || submitRespD.getIdentityResult()) {
            K2().onResult(0, null);
            return;
        }
        com.alibaba.global.verifysdk.a.InterfaceC0101a interfaceC0101aK2 = K2();
        Map<String, String> map = submitRespD.toMap();
        map.put("error", submitRespD.getErrorCode());
        kotlin.l lVar = kotlin.l.a;
        interfaceC0101aK2.onResult(100, map);
    }

    public final void c3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14276856")) {
            iSurgeon.surgeon$dispatch("-14276856", new Object[]{this, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            tk.b bVar = this.f12567j;
            if (bVar == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            bVar.f16206e.setVisibility(8);
            tk.b bVar2 = this.f12567j;
            if (bVar2 != null) {
                bVar2.f16206e.setText((CharSequence) null);
                return;
            } else {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
        }
        tk.b bVar3 = this.f12567j;
        if (bVar3 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        bVar3.f16206e.setVisibility(0);
        tk.b bVar4 = this.f12567j;
        if (bVar4 != null) {
            bVar4.f16206e.setText(str);
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }

    public final void d3() {
        boolean zCheckValid;
        CardDateLayout cardDateLayout;
        CardNumberLayout cardNumberLayout;
        Map<String, Object> map;
        String str;
        String dateString;
        String str2;
        CardNumberLayout cardNumberLayout2;
        String cardNumber;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2017078163")) {
            iSurgeon.surgeon$dispatch("-2017078163", new Object[]{this});
            return;
        }
        lj.f fVar = sk.a.f15916b;
        if (fVar != null) {
            fVar.a(getPage(), "verification_click", a0.b(new StringBuilder(), this.f12571n, ".click.0"), getKvMap());
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1570065638")) {
            zCheckValid = ((Boolean) iSurgeon2.surgeon$dispatch("-1570065638", new Object[]{this})).booleanValue();
        } else {
            CardVerifyData cardVerifyData = this.f12570m;
            if (cardVerifyData == null) {
                zCheckValid = false;
            } else {
                zCheckValid = (!cardVerifyData.getNeedVerifyCardNo() || (cardNumberLayout = this.f12572o) == null) ? true : cardNumberLayout.checkValid();
                CardVerifyData cardVerifyData2 = this.f12570m;
                if (cardVerifyData2 != null && cardVerifyData2.getNeedVerifyExpiredDate() && (cardDateLayout = this.f12573p) != null) {
                    zCheckValid &= cardDateLayout.checkValid();
                }
            }
        }
        if (zCheckValid) {
            CardViewModel cardViewModel = this.f12568k;
            if (cardViewModel == null) {
                kotlin.jvm.internal.i.o("mViewModel");
                throw null;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1284550144")) {
                map = (Map) iSurgeon3.surgeon$dispatch("-1284550144", new Object[]{this});
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                CardVerifyData cardVerifyData3 = this.f12570m;
                String str3 = CodeInputView.EMPTY_TEXT;
                if (cardVerifyData3 != null && cardVerifyData3.getNeedVerifyCardNo() && (cardNumberLayout2 = this.f12572o) != null && (cardNumber = cardNumberLayout2.getCardNumber()) != null) {
                    int length = cardNumber.length() - 1;
                    int i10 = 0;
                    boolean z10 = false;
                    while (i10 <= length) {
                        boolean z11 = kotlin.jvm.internal.i.h(cardNumber.charAt(!z10 ? i10 : length), 32) <= 0;
                        if (z10) {
                            if (!z11) {
                                break;
                            } else {
                                length--;
                            }
                        } else if (z11) {
                            i10++;
                        } else {
                            z10 = true;
                        }
                    }
                    String strC = ah1.e.c(length, 1, i10, cardNumber);
                    if (strC != null) {
                        linkedHashMap.put("cardNo", t.p(strC, " ", CodeInputView.EMPTY_TEXT));
                    }
                }
                CardVerifyData cardVerifyData4 = this.f12570m;
                if (cardVerifyData4 != null && cardVerifyData4.getNeedVerifyExpiredDate()) {
                    CardDateLayout cardDateLayout2 = this.f12573p;
                    if (cardDateLayout2 == null || (dateString = cardDateLayout2.getDateString()) == null) {
                        str = CodeInputView.EMPTY_TEXT;
                    } else {
                        List listM = w.M(dateString, new String[]{"/"}, 0, 6);
                        if (listM.isEmpty() || listM.get(0) == null || (str = (String) listM.get(0)) == null) {
                            str = CodeInputView.EMPTY_TEXT;
                        }
                        if (listM.size() >= 2 && listM.get(1) != null && (str2 = (String) listM.get(1)) != null) {
                            str3 = str2;
                        }
                    }
                    linkedHashMap.put("expiryYear", str3);
                    linkedHashMap.put("expiryMonth", str);
                }
                map = linkedHashMap;
            }
            cardViewModel.Y0(map, this.f12570m, H2());
        }
    }

    @Override // sk.b
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "389572129") ? (String) iSurgeon.surgeon$dispatch("389572129", new Object[]{this}) : this.f12571n;
    }

    @Override // com.alibaba.global.verifysdk.base.a, sk.b
    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1656091305") ? (String) iSurgeon.surgeon$dispatch("-1656091305", new Object[]{this}) : this.f12571n;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1766352183")) {
            iSurgeon.surgeon$dispatch("-1766352183", new Object[]{this});
        } else {
            super.onDestroy();
            this.f12569l.d();
        }
    }
}
