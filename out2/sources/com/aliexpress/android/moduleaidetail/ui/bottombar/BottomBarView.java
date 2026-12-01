package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.optional.draweetext.DraweeTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.ui.view.AddToMyPickProgress;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.ui.view.EndPointProgressBar;
import com.aliexpress.android.moduleaidetail.legacy.smartsku.data.model.AddToMyPickPoint;
import com.aliexpress.android.moduleaidetail.legacy.smartsku.data.model.AddToMyPicksInfo;
import com.aliexpress.android.moduleaidetail.types.bottombar.ButtonType;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.framework.base.BaseTrafficActivity;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment;
import com.aliexpress.module.cart.anc.biz.widget.AEGCartOrderLocalizeFragment;
import com.aliexpress.module.cart.manage.CartManageDialog;
import com.aliexpress.module.cart.us.header.BagsPopupManager;
import com.aliexpress.module.global.wallet.floor.viewholder2.BindButtonFloorViewHolder;
import com.aliexpress.module.global.wallet.ui.BaseWalletCardFragment2;
import com.aliexpress.module.placeorder.biz.ui.UseCoinsDialogFragment;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.sky.user.ui.fragments.login.SkySMSLoginVerifyFragment;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;
import com.aliexpress.w.library.page.mobile.fragment.MobileNumberFragment;
import com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class BottomBarView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinearLayout A;

    @Nullable
    public AIDetailBottomBarHelper$init$9 A0;

    @NotNull
    public final RemoteImageView B;

    @Nullable
    public AIDetailBottomBarHelper$init$10 B0;

    @NotNull
    public final TextView C;

    @Nullable
    public AIDetailBottomBarHelper$init$11 C0;

    @NotNull
    public final LinearLayout D;

    @Nullable
    public AIDetailBottomBarHelper$init$12 D0;

    @NotNull
    public final ProgressBar E;

    @Nullable
    public AIDetailBottomBarHelper$init$13 E0;

    @NotNull
    public final LinearLayout F;

    @NotNull
    public f0 F0;

    @NotNull
    public final ImageView G;

    @NotNull
    public w G0;

    @NotNull
    public final ImageView H;

    @Nullable
    public AIDetailBottomBarHelper$init$14 H0;

    @NotNull
    public final TextView I;

    @NotNull
    public final LinkedHashSet I0;

    @NotNull
    public final TextView J;

    @Nullable
    public List<String> J0;

    @NotNull
    public final TextView K;
    public boolean K0;

    @NotNull
    public final TextView L;

    @Nullable
    public List<String> L0;

    @NotNull
    public final TextView M;

    @NotNull
    public final kotlin.e M0;

    @NotNull
    public final FrameLayout N;

    @NotNull
    public final TextView O;

    @NotNull
    public final TextView P;

    @NotNull
    public final FrameLayout Q;

    @NotNull
    public final TextView R;

    @NotNull
    public final TextView S;

    @NotNull
    public final FrameLayout T;

    @NotNull
    public final RemoteImageView U;

    @NotNull
    public final TextView V;

    @NotNull
    public final FrameLayout W;

    @NotNull
    public final TextView X;

    @NotNull
    public final TextView Y;

    @NotNull
    public final TextView Z;

    @NotNull
    public final View a;

    @NotNull
    public final View a0;
    public final Context b;

    @NotNull
    public final TextView b0;

    @NotNull
    public final FrameLayout c;

    @NotNull
    public final View c0;

    @NotNull
    public final FrameLayout d;

    @NotNull
    public final TextView d0;

    @NotNull
    public final ViewFlipper e;

    @NotNull
    public final View e0;

    @NotNull
    public final TextView f;

    @NotNull
    public final TextView f0;

    @NotNull
    public final AddToMyPickProgress g;

    @NotNull
    public final ImageView g0;

    @NotNull
    public final TextView h;

    @NotNull
    public final View h0;

    @NotNull
    public final TextView i;

    @NotNull
    public final View i0;

    @NotNull
    public final TextView j;

    @NotNull
    public final View j0;

    @NotNull
    public final View k;

    @NotNull
    public final EndPointProgressBar k0;

    @NotNull
    public final RemoteImageView l;

    @NotNull
    public final EndPointProgressBar l0;

    @NotNull
    public final TextView m;

    @NotNull
    public final EndPointProgressBar m0;

    @NotNull
    public final View n;

    @NotNull
    public final RemoteImageView n0;

    @NotNull
    public final RemoteImageView o;

    @NotNull
    public final AppCompatTextView o0;

    @NotNull
    public final TextView p;

    @NotNull
    public final AppCompatTextView p0;

    @NotNull
    public final View q;

    @NotNull
    public final AppCompatTextView q0;

    @NotNull
    public final RemoteImageView r;

    @NotNull
    public final c0 r0;

    @NotNull
    public final TextView s;

    @Nullable
    public AIDetailBottomBarHelper$init$3 s0;

    @NotNull
    public final FrameLayout t;

    @Nullable
    public AIDetailBottomBarHelper$init$1 t0;

    @NotNull
    public final TextView u;

    @Nullable
    public AIDetailBottomBarHelper$init$2 u0;

    @NotNull
    public final LinearLayout v;

    @Nullable
    public AIDetailBottomBarHelper$init$4 v0;

    @NotNull
    public final RemoteImageView w;

    @Nullable
    public AIDetailBottomBarHelper$init$5 w0;

    @NotNull
    public final TextView x;

    @Nullable
    public AIDetailBottomBarHelper$init$6 x0;

    @NotNull
    public final FrameLayout y;

    @Nullable
    public AIDetailBottomBarHelper$init$7 y0;

    @NotNull
    public final TextView z;

    @Nullable
    public AIDetailBottomBarHelper$init$8 z0;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[MessageAnchor.values().length];
            iArr[MessageAnchor.First.ordinal()] = 1;
            iArr[MessageAnchor.Second.ordinal()] = 2;
            iArr[MessageAnchor.Third.ordinal()] = 3;
            a = iArr;
            int[] iArr2 = new int[ButtonType.values().length];
            iArr2[ButtonType.Message.ordinal()] = 1;
            iArr2[ButtonType.WishList.ordinal()] = 2;
            iArr2[ButtonType.Cart.ordinal()] = 3;
            iArr2[ButtonType.Store.ordinal()] = 4;
            iArr2[ButtonType.ChoiceChannel.ordinal()] = 5;
            b = iArr2;
        }
    }

    public BottomBarView(@NotNull View view) {
        final int i = 0;
        this.a = view;
        this.b = view.getContext();
        View viewFindViewById = view.findViewById(2131365557);
        kotlin.jvm.internal.i.e(viewFindViewById, "root.findViewById(R.id.progress_container)");
        this.c = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131363664);
        kotlin.jvm.internal.i.e(viewFindViewById2, "root.findViewById(R.id.fusion_container)");
        this.d = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131363183);
        kotlin.jvm.internal.i.e(viewFindViewById3, "root.findViewById(R.id.dx_tip_container)");
        View viewFindViewById4 = view.findViewById(2131368282);
        kotlin.jvm.internal.i.e(viewFindViewById4, "root.findViewById(R.id.vf_segment_container)");
        this.e = (ViewFlipper) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(2131367766);
        kotlin.jvm.internal.i.e(viewFindViewById5, "root.findViewById(R.id.tv_progress_segment_text)");
        this.f = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(2131368238);
        kotlin.jvm.internal.i.e(viewFindViewById6, "root.findViewById(R.id.v_my_pick_progress)");
        this.g = (AddToMyPickProgress) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(2131368009);
        kotlin.jvm.internal.i.e(viewFindViewById7, "root.findViewById(R.id.tv_stock_info)");
        this.h = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(2131367628);
        kotlin.jvm.internal.i.e(viewFindViewById8, "root.findViewById(R.id.tv_nn_tips)");
        this.i = (TextView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(2131367105);
        kotlin.jvm.internal.i.e(viewFindViewById9, "root.findViewById(R.id.tv_bottom_bar_ribbon)");
        this.j = (TextView) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(2131366107);
        kotlin.jvm.internal.i.e(viewFindViewById10, "root.findViewById(R.id.root_first_left)");
        this.k = viewFindViewById10;
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364230);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "root.findViewById(R.id.iv_first_left_icon)");
        this.l = remoteImageViewFindViewById;
        View viewFindViewById11 = view.findViewById(2131367389);
        kotlin.jvm.internal.i.e(viewFindViewById11, "root.findViewById(R.id.tv_first_left_text)");
        this.m = (TextView) viewFindViewById11;
        View viewFindViewById12 = view.findViewById(2131366112);
        kotlin.jvm.internal.i.e(viewFindViewById12, "root.findViewById(R.id.root_second_left)");
        this.n = viewFindViewById12;
        RemoteImageView remoteImageViewFindViewById2 = view.findViewById(2131364384);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById2, "root.findViewById(R.id.iv_second_left_icon)");
        this.o = remoteImageViewFindViewById2;
        View viewFindViewById13 = view.findViewById(2131367871);
        kotlin.jvm.internal.i.e(viewFindViewById13, "root.findViewById(R.id.tv_second_left_text)");
        this.p = (TextView) viewFindViewById13;
        View viewFindViewById14 = view.findViewById(2131366115);
        kotlin.jvm.internal.i.e(viewFindViewById14, "root.findViewById(R.id.root_third_left)");
        this.q = viewFindViewById14;
        RemoteImageView remoteImageViewFindViewById3 = view.findViewById(2131364434);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById3, "root.findViewById(R.id.iv_third_left_icon)");
        this.r = remoteImageViewFindViewById3;
        View viewFindViewById15 = view.findViewById(2131368052);
        kotlin.jvm.internal.i.e(viewFindViewById15, "root.findViewById(R.id.tv_third_left_text)");
        this.s = (TextView) viewFindViewById15;
        View viewFindViewById16 = view.findViewById(2131366117);
        kotlin.jvm.internal.i.e(viewFindViewById16, "root.findViewById(R.id.root_view_add_cart)");
        this.t = (FrameLayout) viewFindViewById16;
        View viewFindViewById17 = view.findViewById(2131367113);
        kotlin.jvm.internal.i.e(viewFindViewById17, "root.findViewById(R.id.tv_btn_add_cart)");
        this.u = (TextView) viewFindViewById17;
        View viewFindViewById18 = view.findViewById(2131365063);
        kotlin.jvm.internal.i.e(viewFindViewById18, "root.findViewById(R.id.mll_sub_title)");
        this.v = (LinearLayout) viewFindViewById18;
        RemoteImageView remoteImageViewFindViewById4 = view.findViewById(2131366579);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById4, "root.findViewById(R.id.sub_title_icon)");
        this.w = remoteImageViewFindViewById4;
        View viewFindViewById19 = view.findViewById(2131368018);
        kotlin.jvm.internal.i.e(viewFindViewById19, "root.findViewById(R.id.tv_sub_title)");
        this.x = (TextView) viewFindViewById19;
        View viewFindViewById20 = view.findViewById(2131366120);
        kotlin.jvm.internal.i.e(viewFindViewById20, "root.findViewById(R.id.root_view_buy_now)");
        this.y = (FrameLayout) viewFindViewById20;
        View viewFindViewById21 = view.findViewById(2131367115);
        kotlin.jvm.internal.i.e(viewFindViewById21, "root.findViewById(R.id.tv_btn_buy_now)");
        this.z = (TextView) viewFindViewById21;
        View viewFindViewById22 = view.findViewById(2131365061);
        kotlin.jvm.internal.i.e(viewFindViewById22, "root.findViewById(R.id.mll_buy_now_sub_title)");
        this.A = (LinearLayout) viewFindViewById22;
        RemoteImageView remoteImageViewFindViewById5 = view.findViewById(2131362586);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById5, "root.findViewById(R.id.buy_now_sub_title_icon)");
        this.B = remoteImageViewFindViewById5;
        View viewFindViewById23 = view.findViewById(2131367125);
        kotlin.jvm.internal.i.e(viewFindViewById23, "root.findViewById(R.id.tv_buy_now_sub_title)");
        this.C = (TextView) viewFindViewById23;
        View viewFindViewById24 = view.findViewById(2131365060);
        kotlin.jvm.internal.i.e(viewFindViewById24, "root.findViewById(R.id.mll_add_to_cart_content)");
        this.D = (LinearLayout) viewFindViewById24;
        View viewFindViewById25 = view.findViewById(2131364964);
        kotlin.jvm.internal.i.e(viewFindViewById25, "root.findViewById(R.id.m_add_cart_loading_view)");
        this.E = (ProgressBar) viewFindViewById25;
        View viewFindViewById26 = view.findViewById(2131365062);
        kotlin.jvm.internal.i.e(viewFindViewById26, "root.findViewById(R.id.mll_plus_minus)");
        this.F = (LinearLayout) viewFindViewById26;
        View viewFindViewById27 = view.findViewById(2131364299);
        ((ImageView) viewFindViewById27).setContentDescription("minus");
        kotlin.jvm.internal.i.e(viewFindViewById27, "root.findViewById<ImageV…ntDescription = \"minus\" }");
        this.G = (ImageView) viewFindViewById27;
        View viewFindViewById28 = view.findViewById(2131364332);
        ((ImageView) viewFindViewById28).setContentDescription("plus");
        kotlin.jvm.internal.i.e(viewFindViewById28, "root.findViewById<ImageV…entDescription = \"plus\" }");
        this.H = (ImageView) viewFindViewById28;
        View viewFindViewById29 = view.findViewById(2131367005);
        kotlin.jvm.internal.i.e(viewFindViewById29, "root.findViewById(R.id.tv_added_count)");
        this.I = (TextView) viewFindViewById29;
        View viewFindViewById30 = view.findViewById(2131367388);
        kotlin.jvm.internal.i.e(viewFindViewById30, "root.findViewById(R.id.tv_first_left_red_dot)");
        this.J = (TextView) viewFindViewById30;
        View viewFindViewById31 = view.findViewById(2131367870);
        kotlin.jvm.internal.i.e(viewFindViewById31, "root.findViewById(R.id.tv_second_left_red_dot)");
        this.K = (TextView) viewFindViewById31;
        View viewFindViewById32 = view.findViewById(2131368051);
        kotlin.jvm.internal.i.e(viewFindViewById32, "root.findViewById(R.id.tv_third_left_red_dot)");
        this.L = (TextView) viewFindViewById32;
        View viewFindViewById33 = view.findViewById(2131367126);
        kotlin.jvm.internal.i.e(viewFindViewById33, "root.findViewById(R.id.tv_buy_now_tips)");
        this.M = (TextView) viewFindViewById33;
        View viewFindViewById34 = view.findViewById(2131366123);
        kotlin.jvm.internal.i.e(viewFindViewById34, "root.findViewById(R.id.root_view_group_buy_normal)");
        this.N = (FrameLayout) viewFindViewById34;
        View viewFindViewById35 = view.findViewById(2131367430);
        kotlin.jvm.internal.i.e(viewFindViewById35, "root.findViewById(R.id.tv_gb_normal_text)");
        this.O = (TextView) viewFindViewById35;
        View viewFindViewById36 = view.findViewById(2131367429);
        kotlin.jvm.internal.i.e(viewFindViewById36, "root.findViewById(R.id.tv_gb_normal_sub_text)");
        this.P = (TextView) viewFindViewById36;
        View viewFindViewById37 = view.findViewById(2131366122);
        kotlin.jvm.internal.i.e(viewFindViewById37, "root.findViewById(R.id.root_view_group_buy)");
        this.Q = (FrameLayout) viewFindViewById37;
        View viewFindViewById38 = view.findViewById(2131367433);
        kotlin.jvm.internal.i.e(viewFindViewById38, "root.findViewById(R.id.tv_gb_text)");
        this.R = (TextView) viewFindViewById38;
        View viewFindViewById39 = view.findViewById(2131367432);
        kotlin.jvm.internal.i.e(viewFindViewById39, "root.findViewById(R.id.tv_gb_sub_text)");
        this.S = (TextView) viewFindViewById39;
        View viewFindViewById40 = view.findViewById(2131366126);
        kotlin.jvm.internal.i.e(viewFindViewById40, "root.findViewById(R.id.root_view_share)");
        this.T = (FrameLayout) viewFindViewById40;
        RemoteImageView remoteImageViewFindViewById6 = view.findViewById(2131364396);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById6, "root.findViewById(R.id.iv_share_icon)");
        this.U = remoteImageViewFindViewById6;
        View viewFindViewById41 = view.findViewById(2131367904);
        kotlin.jvm.internal.i.e(viewFindViewById41, "root.findViewById(R.id.tv_share_text)");
        this.V = (TextView) viewFindViewById41;
        View viewFindViewById42 = view.findViewById(2131366118);
        kotlin.jvm.internal.i.e(viewFindViewById42, "root.findViewById(R.id.root_view_add_cart_ladder)");
        this.W = (FrameLayout) viewFindViewById42;
        View viewFindViewById43 = view.findViewById(2131367528);
        kotlin.jvm.internal.i.e(viewFindViewById43, "root.findViewById(R.id.tv_ladder_main)");
        this.X = (TextView) viewFindViewById43;
        View viewFindViewById44 = view.findViewById(2131367316);
        kotlin.jvm.internal.i.e(viewFindViewById44, "root.findViewById(R.id.tv_each_unit_ladder)");
        this.Y = (TextView) viewFindViewById44;
        View viewFindViewById45 = view.findViewById(2131367530);
        kotlin.jvm.internal.i.e(viewFindViewById45, "root.findViewById(R.id.tv_ladder_sub)");
        this.Z = (TextView) viewFindViewById45;
        View viewFindViewById46 = view.findViewById(2131366125);
        kotlin.jvm.internal.i.e(viewFindViewById46, "root.findViewById(R.id.root_view_remind_me)");
        this.a0 = viewFindViewById46;
        View viewFindViewById47 = view.findViewById(2131367827);
        kotlin.jvm.internal.i.e(viewFindViewById47, "root.findViewById(R.id.tv_remind_me)");
        this.b0 = (TextView) viewFindViewById47;
        View viewFindViewById48 = view.findViewById(2131366121);
        kotlin.jvm.internal.i.e(viewFindViewById48, "root.findViewById(R.id.root_view_find_similar)");
        this.c0 = viewFindViewById48;
        View viewFindViewById49 = view.findViewById(2131367384);
        kotlin.jvm.internal.i.e(viewFindViewById49, "root.findViewById(R.id.tv_find_similar)");
        this.d0 = (TextView) viewFindViewById49;
        View viewFindViewById50 = view.findViewById(2131366124);
        kotlin.jvm.internal.i.e(viewFindViewById50, "root.findViewById(R.id.root_view_jump_url)");
        this.e0 = viewFindViewById50;
        View viewFindViewById51 = view.findViewById(2131367511);
        kotlin.jvm.internal.i.e(viewFindViewById51, "root.findViewById(R.id.tv_jump_url)");
        this.f0 = (TextView) viewFindViewById51;
        View viewFindViewById52 = view.findViewById(2131364125);
        kotlin.jvm.internal.i.e(viewFindViewById52, "root.findViewById(R.id.iv_bottom_bar_coin)");
        this.g0 = (ImageView) viewFindViewById52;
        View viewFindViewById53 = view.findViewById(2131364793);
        kotlin.jvm.internal.i.e(viewFindViewById53, "root.findViewById(R.id.ll_progress_container)");
        this.h0 = viewFindViewById53;
        View viewFindViewById54 = view.findViewById(2131364692);
        kotlin.jvm.internal.i.e(viewFindViewById54, "root.findViewById(R.id.ll_free_progress_container)");
        this.i0 = viewFindViewById54;
        View viewFindViewById55 = view.findViewById(2131364694);
        kotlin.jvm.internal.i.e(viewFindViewById55, "root.findViewById(R.id.ll_full_discount_progress)");
        this.j0 = viewFindViewById55;
        View viewFindViewById56 = view.findViewById(2131365348);
        kotlin.jvm.internal.i.e(viewFindViewById56, "root.findViewById(R.id.pb_free_progress)");
        this.k0 = (EndPointProgressBar) viewFindViewById56;
        View viewFindViewById57 = view.findViewById(2131365349);
        kotlin.jvm.internal.i.e(viewFindViewById57, "root.findViewById(R.id.pb_full_discount_progress)");
        this.l0 = (EndPointProgressBar) viewFindViewById57;
        View viewFindViewById58 = view.findViewById(2131365371);
        kotlin.jvm.internal.i.e(viewFindViewById58, "root.findViewById(R.id.pb_start_progress)");
        this.m0 = (EndPointProgressBar) viewFindViewById58;
        RemoteImageView remoteImageViewFindViewById7 = view.findViewById(2131364401);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById7, "root.findViewById(R.id.iv_shipping_cart_icon)");
        this.n0 = remoteImageViewFindViewById7;
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131367419);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "root.findViewById(R.id.tv_free_tag)");
        this.o0 = appCompatTextViewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById2 = view.findViewById(2131367418);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById2, "root.findViewById(R.id.tv_free_start_tag)");
        this.p0 = appCompatTextViewFindViewById2;
        AppCompatTextView appCompatTextViewFindViewById3 = view.findViewById(2131367426);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById3, "root.findViewById(R.id.tv_full_discount_tag)");
        this.q0 = appCompatTextViewFindViewById3;
        c0 c0Var = new c0();
        c0Var.b = true;
        c0Var.c = true;
        this.r0 = c0Var;
        this.F0 = x0.a;
        this.G0 = b1.a;
        kotlin.jvm.internal.i.f(BottomBarDxTipRenderer$1.INSTANCE, "helperFactory");
        this.I0 = new LinkedHashSet();
        Iterator it = kotlin.collections.r.g(new View[]{viewFindViewById10, viewFindViewById12, viewFindViewById14}).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setOnClickListener(new com.alibaba.aliexpresshd.home.ui.p0(this, 3));
        }
        this.t.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i) {
                    case 0:
                        BottomBarView.o(view2, (BottomBarView) this);
                        break;
                    case 1:
                        com.aliexpress.module.myae.anc.e0.f((com.aliexpress.module.myae.anc.e0) this, view2);
                        break;
                    case 2:
                        SkyEditTextForEmailOrPhone.a((SkyEditTextForEmailOrPhone) this, view2);
                        break;
                    case 3:
                        RebindVerifyFragment.n3((RebindVerifyFragment) this, view2);
                        break;
                    default:
                        MobileNumberFragment.J2((MobileNumberFragment) this, view2);
                        break;
                }
            }
        });
        this.y.setOnClickListener(new ap0.a(this, 1));
        this.H.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i) {
                    case 0:
                        BottomBarView.e(view2, (BottomBarView) this);
                        break;
                    case 1:
                        BagsPopupManager.f((ANCCartFragment.showInitGuide.1.customView.1) this, view2);
                        break;
                    case 2:
                        SkyEditTextForEmailOrPhone.d((SkyEditTextForEmailOrPhone) this, view2);
                        break;
                    default:
                        SkySMSLoginVerifyFragment.O2((SkySMSLoginVerifyFragment) this);
                        break;
                }
            }
        });
        this.G.setOnClickListener(new k0(this, 0));
        this.j.setOnClickListener(new com.alibaba.aliexpresshd.push.x(this, 1));
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-64362676")) {
            iSurgeon.surgeon$dispatch("-64362676", new Object[]{this});
        } else {
            this.N.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.m0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (i) {
                        case 0:
                            BottomBarView.j(view2, (BottomBarView) this);
                            break;
                        case 1:
                            BaseWalletCardFragment2.p3((BaseWalletCardFragment2) this, view2);
                            break;
                        case 2:
                            ((UseCoinsDialogFragment) this).J2(1);
                            break;
                        case 3:
                            AEGCartOrderLocalizeFragment.E2((AEGCartOrderLocalizeFragment) this, view2);
                            break;
                        default:
                            wu0.b bVar = (wu0.b) this;
                            bVar.c("1");
                            aj1.j.c(bVar.a(), "enable_all_button_click", (Map) null);
                            com.alibaba.aliexpresshd.push.permission.b bVar2 = com.alibaba.aliexpresshd.push.permission.b.a;
                            BaseTrafficActivity baseTrafficActivity = bVar.a;
                            if (!bVar2.b(baseTrafficActivity)) {
                                bVar.b();
                            } else {
                                bVar2.d(baseTrafficActivity);
                            }
                            break;
                    }
                }
            });
            this.Q.setOnClickListener(new n0(this, 0));
            this.T.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.h0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (i) {
                        case 0:
                            BottomBarView.g(view2, (BottomBarView) this);
                            break;
                        case 1:
                            CartManageDialog.I2((CartManageDialog) this, view2);
                            break;
                        default:
                            BindButtonFloorViewHolder.U((kp0.a) this, view2);
                            break;
                    }
                }
            });
            this.W.setOnClickListener(new be1.n(this, 1));
            this.a0.setOnClickListener(new be1.o(this, 1));
            this.c0.setOnClickListener(new be1.p(this, 3));
            this.e0.setOnClickListener(new be1.q(this, 1));
        }
        this.M0 = kotlin.f.b(new kv1.a<BottomBarView$fusionCallback$2.a>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarView$fusionCallback$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public static final class a implements IShopCartService.IAddonViewListener {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ BottomBarView a;

                public a(BottomBarView bottomBarView) {
                    this.a = bottomBarView;
                }

                public final void onAddView(@Nullable View view) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-816395597")) {
                        iSurgeon.surgeon$dispatch("-816395597", new Object[]{this, view});
                        return;
                    }
                    if (view == null) {
                        return;
                    }
                    BottomBarView bottomBarView = this.a;
                    bottomBarView.d.removeAllViews();
                    bottomBarView.d.addView(view);
                    bottomBarView.d.setVisibility(0);
                    bottomBarView.c.setVisibility(8);
                }

                public final void onRemoveView(@Nullable View view) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1017487542")) {
                        iSurgeon.surgeon$dispatch("1017487542", new Object[]{this, view});
                    } else {
                        if (view == null) {
                            return;
                        }
                        BottomBarView bottomBarView = this.a;
                        bottomBarView.d.removeView(view);
                        bottomBarView.d.setVisibility(8);
                    }
                }
            }

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final a m715invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-277787384") ? (a) iSurgeon2.surgeon$dispatch("-277787384", new Object[]{this}) : new a(this.this$0);
            }
        });
    }

    public static void a(View view, final BottomBarView bottomBarView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962792310")) {
            iSurgeon.surgeon$dispatch("-962792310", new Object[]{bottomBarView, view});
        } else {
            kotlin.jvm.internal.i.f(bottomBarView, "this$0");
            u.a.a(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarView$setPlusAndMinusBtnVisibility$2$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m716invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m716invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-515377956")) {
                        iSurgeon2.surgeon$dispatch("-515377956", new Object[]{this});
                        return;
                    }
                    kv1.a<kotlin.l> aVarY = this.this$0.y();
                    if (aVarY != null) {
                        aVarY.invoke();
                    }
                }
            });
        }
    }

    public static void b(View view, BottomBarView bottomBarView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137358240")) {
            iSurgeon.surgeon$dispatch("-137358240", new Object[]{bottomBarView, view});
            return;
        }
        kotlin.jvm.internal.i.f(bottomBarView, "this$0");
        AIDetailBottomBarHelper$init$6 aIDetailBottomBarHelper$init$6 = bottomBarView.x0;
        if (aIDetailBottomBarHelper$init$6 != null) {
            aIDetailBottomBarHelper$init$6.invoke();
        }
    }

    public static void c(final View view, final BottomBarView bottomBarView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1861436573")) {
            iSurgeon.surgeon$dispatch("-1861436573", new Object[]{bottomBarView, view});
        } else {
            kotlin.jvm.internal.i.f(bottomBarView, "this$0");
            u.a.a(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarView$attachExtraClickListeners$4$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m714invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m714invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1641718697")) {
                        iSurgeon2.surgeon$dispatch("1641718697", new Object[]{this});
                        return;
                    }
                    Object tag = view.getTag(2131366694);
                    z50.a aVar = tag instanceof z50.a ? (z50.a) tag : null;
                    if (aVar == null) {
                        return;
                    }
                    Object tag2 = view.getTag(2131366705);
                    Integer num = tag2 instanceof Integer ? (Integer) tag2 : null;
                    int iIntValue = num != null ? num.intValue() : 0;
                    kv1.p<z50.a, Integer, kotlin.l> pVarA = bottomBarView.A();
                    if (pVarA != null) {
                        pVarA.invoke(aVar, Integer.valueOf(iIntValue));
                    }
                }
            });
        }
    }

    public static void d(View view, BottomBarView bottomBarView) {
        AIDetailBottomBarHelper$init$3 aIDetailBottomBarHelper$init$3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1837336098")) {
            iSurgeon.surgeon$dispatch("-1837336098", new Object[]{bottomBarView, view});
            return;
        }
        kotlin.jvm.internal.i.f(bottomBarView, "this$0");
        Object tag = view.getTag(2131366694);
        z50.a aVar = tag instanceof z50.a ? (z50.a) tag : null;
        if (aVar == null || (aIDetailBottomBarHelper$init$3 = bottomBarView.s0) == null) {
            return;
        }
        aIDetailBottomBarHelper$init$3.invoke(aVar);
    }

    public static void e(View view, BottomBarView bottomBarView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "248008543")) {
            iSurgeon.surgeon$dispatch("248008543", new Object[]{bottomBarView, view});
            return;
        }
        kotlin.jvm.internal.i.f(bottomBarView, "this$0");
        AIDetailBottomBarHelper$init$5 aIDetailBottomBarHelper$init$5 = bottomBarView.w0;
        if (aIDetailBottomBarHelper$init$5 != null) {
            aIDetailBottomBarHelper$init$5.invoke();
        }
    }

    public static void f(View view, BottomBarView bottomBarView) {
        AIDetailBottomBarHelper$init$13 aIDetailBottomBarHelper$init$13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "618562174")) {
            iSurgeon.surgeon$dispatch("618562174", new Object[]{bottomBarView, view});
            return;
        }
        kotlin.jvm.internal.i.f(bottomBarView, "this$0");
        Object tag = view.getTag(2131366694);
        z50.a aVar = tag instanceof z50.a ? (z50.a) tag : null;
        if (aVar == null || (aIDetailBottomBarHelper$init$13 = bottomBarView.E0) == null) {
            return;
        }
        aIDetailBottomBarHelper$init$13.invoke(aVar);
    }

    public static void g(View view, BottomBarView bottomBarView) {
        AIDetailBottomBarHelper$init$9 aIDetailBottomBarHelper$init$9;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1476069790")) {
            iSurgeon.surgeon$dispatch("-1476069790", new Object[]{bottomBarView, view});
            return;
        }
        kotlin.jvm.internal.i.f(bottomBarView, "this$0");
        Object tag = view.getTag(2131366694);
        z50.a aVar = tag instanceof z50.a ? (z50.a) tag : null;
        if (aVar == null || (aIDetailBottomBarHelper$init$9 = bottomBarView.A0) == null) {
            return;
        }
        aIDetailBottomBarHelper$init$9.invoke(aVar);
    }

    public static void h(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720591310")) {
            iSurgeon.surgeon$dispatch("-720591310", new Object[]{view});
        }
    }

    public static void i(View view, BottomBarView bottomBarView) {
        AIDetailBottomBarHelper$init$11 aIDetailBottomBarHelper$init$11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1662797157")) {
            iSurgeon.surgeon$dispatch("1662797157", new Object[]{bottomBarView, view});
            return;
        }
        kotlin.jvm.internal.i.f(bottomBarView, "this$0");
        Object tag = view.getTag(2131366694);
        z50.a aVar = tag instanceof z50.a ? (z50.a) tag : null;
        if (aVar == null || (aIDetailBottomBarHelper$init$11 = bottomBarView.C0) == null) {
            return;
        }
        aIDetailBottomBarHelper$init$11.invoke(aVar);
    }

    public static void j(View view, BottomBarView bottomBarView) {
        AIDetailBottomBarHelper$init$7 aIDetailBottomBarHelper$init$7;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "65397342")) {
            iSurgeon.surgeon$dispatch("65397342", new Object[]{bottomBarView, view});
            return;
        }
        kotlin.jvm.internal.i.f(bottomBarView, "this$0");
        Object tag = view.getTag(2131366694);
        z50.a aVar = tag instanceof z50.a ? (z50.a) tag : null;
        if (aVar == null || (aIDetailBottomBarHelper$init$7 = bottomBarView.y0) == null) {
            return;
        }
        aIDetailBottomBarHelper$init$7.invoke(aVar);
    }

    public static void k(View view, BottomBarView bottomBarView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "633375326")) {
            iSurgeon.surgeon$dispatch("633375326", new Object[]{bottomBarView, view});
            return;
        }
        kotlin.jvm.internal.i.f(bottomBarView, "this$0");
        AIDetailBottomBarHelper$init$2 aIDetailBottomBarHelper$init$2 = bottomBarView.u0;
        if (aIDetailBottomBarHelper$init$2 != null) {
            aIDetailBottomBarHelper$init$2.invoke();
        }
    }

    public static void l(View view, BottomBarView bottomBarView) {
        AIDetailBottomBarHelper$init$8 aIDetailBottomBarHelper$init$8;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705336224")) {
            iSurgeon.surgeon$dispatch("-705336224", new Object[]{bottomBarView, view});
            return;
        }
        kotlin.jvm.internal.i.f(bottomBarView, "this$0");
        Object tag = view.getTag(2131366694);
        z50.a aVar = tag instanceof z50.a ? (z50.a) tag : null;
        if (aVar == null || (aIDetailBottomBarHelper$init$8 = bottomBarView.z0) == null) {
            return;
        }
        aIDetailBottomBarHelper$init$8.invoke(aVar);
    }

    public static void m(View view, BottomBarView bottomBarView) {
        AIDetailBottomBarHelper$init$4 aIDetailBottomBarHelper$init$4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-522725023")) {
            iSurgeon.surgeon$dispatch("-522725023", new Object[]{bottomBarView, view});
            return;
        }
        kotlin.jvm.internal.i.f(bottomBarView, "this$0");
        Object tag = view.getTag(2131366694);
        z50.g gVar = tag instanceof z50.g ? (z50.g) tag : null;
        if (gVar == null || (aIDetailBottomBarHelper$init$4 = bottomBarView.v0) == null) {
            return;
        }
        aIDetailBottomBarHelper$init$4.invoke(gVar);
    }

    public static void n(View view, BottomBarView bottomBarView) {
        AIDetailBottomBarHelper$init$12 aIDetailBottomBarHelper$init$12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892063591")) {
            iSurgeon.surgeon$dispatch("892063591", new Object[]{bottomBarView, view});
            return;
        }
        kotlin.jvm.internal.i.f(bottomBarView, "this$0");
        Object tag = view.getTag(2131366694);
        z50.a aVar = tag instanceof z50.a ? (z50.a) tag : null;
        if (aVar == null || (aIDetailBottomBarHelper$init$12 = bottomBarView.D0) == null) {
            return;
        }
        aIDetailBottomBarHelper$init$12.invoke(aVar);
    }

    public static void o(View view, final BottomBarView bottomBarView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1018742109")) {
            iSurgeon.surgeon$dispatch("1018742109", new Object[]{bottomBarView, view});
        } else {
            kotlin.jvm.internal.i.f(bottomBarView, "this$0");
            u.a.a(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarView$2$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m713invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m713invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1482434103")) {
                        iSurgeon2.surgeon$dispatch("-1482434103", new Object[]{this});
                        return;
                    }
                    kv1.a<kotlin.l> aVarY = this.this$0.y();
                    if (aVarY != null) {
                        aVarY.invoke();
                    }
                }
            });
        }
    }

    @Nullable
    public final kv1.p<z50.a, Integer, kotlin.l> A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1591465568") ? (kv1.p) iSurgeon.surgeon$dispatch("1591465568", new Object[]{this}) : this.B0;
    }

    public final boolean B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1082583798")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1082583798", new Object[]{this})).booleanValue();
        }
        return this.F.getVisibility() == 0;
    }

    public final void C() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "951237194")) {
            iSurgeon.surgeon$dispatch("951237194", new Object[]{this});
            return;
        }
        boolean z = this.K0;
        FrameLayout frameLayout = this.d;
        if (z && frameLayout.getChildCount() <= 0) {
            w();
        } else {
            frameLayout.invalidate();
            frameLayout.requestLayout();
        }
    }

    public final void D(@NotNull z50.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-373326076")) {
            iSurgeon.surgeon$dispatch("-373326076", new Object[]{this, dVar});
        } else {
            e0(dVar.b(), BottomBarRenderLogic.a.i(dVar, com.aliexpress.android.moduleaisku.util.z.a.d()));
        }
    }

    public final void E() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624165360")) {
            iSurgeon.surgeon$dispatch("-624165360", new Object[]{this});
        } else {
            this.I0.clear();
        }
    }

    public final void F(@Nullable AIDetailBottomBarHelper$init$1 aIDetailBottomBarHelper$init$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "839693400")) {
            iSurgeon.surgeon$dispatch("839693400", new Object[]{this, aIDetailBottomBarHelper$init$1});
        } else {
            this.t0 = aIDetailBottomBarHelper$init$1;
        }
    }

    public final void G(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508803610")) {
            iSurgeon.surgeon$dispatch("1508803610", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        FrameLayout frameLayout = this.t;
        LinearLayout linearLayout = this.D;
        ProgressBar progressBar = this.E;
        if (!z) {
            progressBar.setVisibility(8);
            linearLayout.setVisibility(0);
            frameLayout.setClickable(true);
            return;
        }
        int currentTextColor = this.u.getCurrentTextColor();
        Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setColorFilter(currentTextColor, PorterDuff.Mode.SRC_IN);
        }
        progressBar.setVisibility(0);
        linearLayout.setVisibility(8);
        frameLayout.setClickable(false);
    }

    public final void H(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1074306914")) {
            iSurgeon.surgeon$dispatch("1074306914", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        View view = this.a;
        if (z) {
            view.setBackgroundColor(Color.parseColor("#191919"));
            h0(false);
        } else {
            view.setBackgroundColor(-1);
            h0(true);
        }
    }

    public final void I(@Nullable AIDetailBottomBarHelper$init$2 aIDetailBottomBarHelper$init$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659470119")) {
            iSurgeon.surgeon$dispatch("-1659470119", new Object[]{this, aIDetailBottomBarHelper$init$2});
        } else {
            this.u0 = aIDetailBottomBarHelper$init$2;
        }
    }

    public final void J(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-288222753")) {
            iSurgeon.surgeon$dispatch("-288222753", new Object[]{this, str});
        } else {
            q.a.b(this.M, str);
        }
    }

    public final void K(@Nullable AIDetailBottomBarHelper$init$12 aIDetailBottomBarHelper$init$12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "596620744")) {
            iSurgeon.surgeon$dispatch("596620744", new Object[]{this, aIDetailBottomBarHelper$init$12});
        } else {
            this.D0 = aIDetailBottomBarHelper$init$12;
        }
    }

    public final void L(@Nullable AIDetailBottomBarHelper$init$8 aIDetailBottomBarHelper$init$8) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "210585615")) {
            iSurgeon.surgeon$dispatch("210585615", new Object[]{this, aIDetailBottomBarHelper$init$8});
        } else {
            this.z0 = aIDetailBottomBarHelper$init$8;
        }
    }

    public final void M(@Nullable AIDetailBottomBarHelper$init$7 aIDetailBottomBarHelper$init$7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "322042646")) {
            iSurgeon.surgeon$dispatch("322042646", new Object[]{this, aIDetailBottomBarHelper$init$7});
        } else {
            this.y0 = aIDetailBottomBarHelper$init$7;
        }
    }

    public final void N() {
        f1 f1Var = f1.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1535674150")) {
            iSurgeon.surgeon$dispatch("1535674150", new Object[]{this, f1Var});
        } else {
            this.G0 = f1Var;
        }
    }

    public final void O(@Nullable AIDetailBottomBarHelper$init$13 aIDetailBottomBarHelper$init$13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1093188535")) {
            iSurgeon.surgeon$dispatch("1093188535", new Object[]{this, aIDetailBottomBarHelper$init$13});
        } else {
            this.E0 = aIDetailBottomBarHelper$init$13;
        }
    }

    public final void P(@Nullable AIDetailBottomBarHelper$init$10 aIDetailBottomBarHelper$init$10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "513094996")) {
            iSurgeon.surgeon$dispatch("513094996", new Object[]{this, aIDetailBottomBarHelper$init$10});
        } else {
            this.B0 = aIDetailBottomBarHelper$init$10;
        }
    }

    public final void Q(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1957457654")) {
            iSurgeon.surgeon$dispatch("1957457654", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.W.setTag(2131366705, Integer.valueOf(i));
        }
    }

    public final void R(@Nullable AIDetailBottomBarHelper$init$3 aIDetailBottomBarHelper$init$3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1410050517")) {
            iSurgeon.surgeon$dispatch("-1410050517", new Object[]{this, aIDetailBottomBarHelper$init$3});
        } else {
            this.s0 = aIDetailBottomBarHelper$init$3;
        }
    }

    public final void S() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1395093846")) {
            iSurgeon.surgeon$dispatch("-1395093846", new Object[]{this, 40});
            return;
        }
        int i = (int) (40 * this.b.getResources().getDisplayMetrics().density);
        for (View view : kotlin.collections.r.g(new View[]{this.k, this.n, this.q})) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i;
            view.setLayoutParams(layoutParams);
        }
    }

    public final void T(@Nullable AIDetailBottomBarHelper$init$6 aIDetailBottomBarHelper$init$6) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1359228114")) {
            iSurgeon.surgeon$dispatch("1359228114", new Object[]{this, aIDetailBottomBarHelper$init$6});
        } else {
            this.x0 = aIDetailBottomBarHelper$init$6;
        }
    }

    public final void U(@Nullable List list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1205304651")) {
            iSurgeon.surgeon$dispatch("1205304651", new Object[]{this, Boolean.valueOf(z), list});
            return;
        }
        this.K0 = z;
        this.L0 = list;
        w();
    }

    public final void V(@Nullable AIDetailBottomBarHelper$init$14 aIDetailBottomBarHelper$init$14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1518468871")) {
            iSurgeon.surgeon$dispatch("-1518468871", new Object[]{this, aIDetailBottomBarHelper$init$14});
        } else {
            this.H0 = aIDetailBottomBarHelper$init$14;
        }
    }

    public final void W(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1340499409")) {
            iSurgeon.surgeon$dispatch("1340499409", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        FrameLayout frameLayout = this.t;
        LinearLayout linearLayout = this.F;
        if (!z) {
            linearLayout.setVisibility(8);
            frameLayout.setOnClickListener(new com.alibaba.global.verifysdk.card.b(this, 1));
        } else {
            linearLayout.setVisibility(0);
            this.v.setVisibility(8);
            frameLayout.setOnClickListener(new l0());
        }
    }

    public final void X(@Nullable AIDetailBottomBarHelper$init$5 aIDetailBottomBarHelper$init$5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227717650")) {
            iSurgeon.surgeon$dispatch("-1227717650", new Object[]{this, aIDetailBottomBarHelper$init$5});
        } else {
            this.w0 = aIDetailBottomBarHelper$init$5;
        }
    }

    public final void Y(@Nullable AIDetailBottomBarHelper$init$11 aIDetailBottomBarHelper$init$11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "287962629")) {
            iSurgeon.surgeon$dispatch("287962629", new Object[]{this, aIDetailBottomBarHelper$init$11});
        } else {
            this.C0 = aIDetailBottomBarHelper$init$11;
        }
    }

    public final void Z(@Nullable AIDetailBottomBarHelper$init$4 aIDetailBottomBarHelper$init$4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-861891170")) {
            iSurgeon.surgeon$dispatch("-861891170", new Object[]{this, aIDetailBottomBarHelper$init$4});
        } else {
            this.v0 = aIDetailBottomBarHelper$init$4;
        }
    }

    public final void a0(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397236619")) {
            iSurgeon.surgeon$dispatch("397236619", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.a.setVisibility(i);
        }
    }

    public final void b0(@Nullable AIDetailBottomBarHelper$init$9 aIDetailBottomBarHelper$init$9) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1952932107")) {
            iSurgeon.surgeon$dispatch("-1952932107", new Object[]{this, aIDetailBottomBarHelper$init$9});
        } else {
            this.A0 = aIDetailBottomBarHelper$init$9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:102:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:105:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:107:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:111:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:112:0x0304  */
    /* JADX WARN: Code duplicated, block: B:114:0x030a  */
    /* JADX WARN: Code duplicated, block: B:115:0x030c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0319  */
    /* JADX WARN: Code duplicated, block: B:121:0x0338  */
    /* JADX WARN: Code duplicated, block: B:123:0x033e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0342  */
    /* JADX WARN: Code duplicated, block: B:125:0x034c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0356  */
    /* JADX WARN: Code duplicated, block: B:133:0x0364  */
    /* JADX WARN: Code duplicated, block: B:136:0x0377  */
    /* JADX WARN: Code duplicated, block: B:137:0x037f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0382  */
    /* JADX WARN: Code duplicated, block: B:141:0x0387  */
    /* JADX WARN: Code duplicated, block: B:145:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:146:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:148:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:149:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:153:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:155:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:156:0x040d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0429  */
    /* JADX WARN: Code duplicated, block: B:167:0x042e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0447  */
    /* JADX WARN: Code duplicated, block: B:171:0x044b  */
    /* JADX WARN: Code duplicated, block: B:174:0x0473  */
    /* JADX WARN: Code duplicated, block: B:176:0x047a  */
    /* JADX WARN: Code duplicated, block: B:182:0x0489  */
    /* JADX WARN: Code duplicated, block: B:184:0x048c  */
    /* JADX WARN: Code duplicated, block: B:188:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:189:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:191:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:192:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:196:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:199:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:200:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:202:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:203:0x0501  */
    /* JADX WARN: Code duplicated, block: B:207:0x050d  */
    /* JADX WARN: Code duplicated, block: B:210:0x0531  */
    /* JADX WARN: Code duplicated, block: B:211:0x0540  */
    /* JADX WARN: Code duplicated, block: B:232:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:235:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:236:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:240:0x05f6 A[Catch: all -> 0x05f9, TryCatch #3 {all -> 0x05f9, blocks: (B:238:0x05ee, B:240:0x05f6, B:245:0x05fe, B:247:0x0605), top: B:363:0x05ee }] */
    /* JADX WARN: Code duplicated, block: B:243:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:245:0x05fe A[Catch: all -> 0x05f9, TryCatch #3 {all -> 0x05f9, blocks: (B:238:0x05ee, B:240:0x05f6, B:245:0x05fe, B:247:0x0605), top: B:363:0x05ee }] */
    /* JADX WARN: Code duplicated, block: B:246:0x0604  */
    /* JADX WARN: Code duplicated, block: B:251:0x0618  */
    /* JADX WARN: Code duplicated, block: B:253:0x0628  */
    /* JADX WARN: Code duplicated, block: B:254:0x0639  */
    /* JADX WARN: Code duplicated, block: B:256:0x064f  */
    /* JADX WARN: Code duplicated, block: B:257:0x0652  */
    /* JADX WARN: Code duplicated, block: B:260:0x0656  */
    /* JADX WARN: Code duplicated, block: B:264:0x0672 A[Catch: all -> 0x0675, TryCatch #1 {all -> 0x0675, blocks: (B:262:0x0667, B:264:0x0672, B:269:0x067a, B:271:0x0681), top: B:359:0x0667 }] */
    /* JADX WARN: Code duplicated, block: B:267:0x0677  */
    /* JADX WARN: Code duplicated, block: B:269:0x067a A[Catch: all -> 0x0675, TryCatch #1 {all -> 0x0675, blocks: (B:262:0x0667, B:264:0x0672, B:269:0x067a, B:271:0x0681), top: B:359:0x0667 }] */
    /* JADX WARN: Code duplicated, block: B:270:0x0680  */
    /* JADX WARN: Code duplicated, block: B:276:0x0694  */
    /* JADX WARN: Code duplicated, block: B:283:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:284:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:288:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:330:0x0779  */
    /* JADX WARN: Code duplicated, block: B:331:0x078e  */
    /* JADX WARN: Code duplicated, block: B:338:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:341:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:343:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:344:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:346:0x07e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:347:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:349:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:350:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:352:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:353:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:363:0x05ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0236  */
    /* JADX WARN: Code duplicated, block: B:79:0x024d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0253  */
    /* JADX WARN: Code duplicated, block: B:82:0x0255  */
    /* JADX WARN: Code duplicated, block: B:86:0x0261 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0263  */
    /* JADX WARN: Code duplicated, block: B:88:0x0267  */
    /* JADX WARN: Code duplicated, block: B:92:0x0296  */
    /* JADX WARN: Code duplicated, block: B:93:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:95:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ad  */
    public final void c0(@NotNull z50.d dVar) {
        View view;
        View view2;
        z50.a aVarI;
        ISurgeon iSurgeon;
        int i;
        int i2;
        z50.a aVarP;
        ISurgeon iSurgeon2;
        View view3;
        int i3;
        FrameLayout frameLayout;
        String strP;
        z50.a aVarL;
        ISurgeon iSurgeon3;
        int i4;
        String str;
        String str2;
        TextView textView;
        int i5;
        int i6;
        TextView textView2;
        JSONObject jSONObjectL;
        Integer integer;
        int iIntValue;
        z50.a aVarM;
        ISurgeon iSurgeon4;
        int i7;
        View view4;
        JSONObject jSONObjectL2;
        z50.f fVar;
        Object obj;
        String strU;
        float f;
        Drawable drawableA;
        String strA;
        z50.a aVarG;
        ISurgeon iSurgeon5;
        int i8;
        View view5;
        z50.a aVarK;
        ISurgeon iSurgeon6;
        int i9;
        z50.g gVarN;
        ISurgeon iSurgeon7;
        TextView textView3;
        String strB;
        boolean zQ;
        ISurgeon iSurgeon8;
        ImageView imageView;
        Drawable drawable;
        AnimationDrawable animationDrawable;
        kotlin.l lVar;
        ISurgeon iSurgeon9;
        float f2;
        int i11;
        ViewGroup.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        Object obj2;
        Drawable drawable2;
        AnimationDrawable animationDrawable2;
        kotlin.l lVar2;
        z50.c cVarD;
        ISurgeon iSurgeon10;
        TextView textView4;
        AddToMyPickProgress addToMyPickProgress;
        Object obj3;
        int i12;
        z50.a aVarF;
        ISurgeon iSurgeon11;
        String strH;
        AIDetailBottomBarHelper$init$14 aIDetailBottomBarHelper$init$14;
        MessageAnchor messageAnchorA;
        ISurgeon iSurgeon12;
        int i13;
        View view6;
        int i14 = 0;
        ISurgeon iSurgeon13 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon13, "227630233")) {
            iSurgeon13.surgeon$dispatch("227630233", new Object[]{this, dVar, Boolean.TRUE});
            return;
        }
        boolean zD = com.aliexpress.android.moduleaisku.util.z.a.d();
        BottomBarRenderLogic bottomBarRenderLogic = BottomBarRenderLogic.a;
        boolean zI = bottomBarRenderLogic.i(dVar, zD);
        ISurgeon iSurgeon14 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon14, "-1914198403");
        View view7 = this.e0;
        FrameLayout frameLayout2 = this.W;
        FrameLayout frameLayout3 = this.Q;
        FrameLayout frameLayout4 = this.y;
        Context context = this.b;
        if (zSupport) {
            iSurgeon14.surgeon$dispatch("-1914198403", new Object[]{this, dVar, Boolean.valueOf(zD)});
        } else {
            BottomBarRenderLogic.c cVar = bottomBarRenderLogic.f(dVar, zD) == BottomBarRenderLogic.ButtonArrangement.MERGED ? new BottomBarRenderLogic.c(i14) : bottomBarRenderLogic.d(dVar, context.getResources().getConfiguration().getLayoutDirection() == 1);
            s(frameLayout4, cVar.a());
            s(frameLayout3, cVar.b());
            s(frameLayout2, cVar.d());
            s(view7, cVar.c());
        }
        e0(dVar.b(), zI);
        z50.a aVarF2 = dVar.f();
        ISurgeon iSurgeon15 = $surgeonFlag;
        boolean zSupport2 = InstrumentAPI.support(iSurgeon15, "-1662631223");
        z0 z0Var = z0.a;
        if (zSupport2) {
            iSurgeon15.surgeon$dispatch("-1662631223", new Object[]{this, aVarF2, Boolean.valueOf(zI)});
        } else {
            frameLayout4.setVisibility(aVarF2.q() ? 0 : 8);
            if (aVarF2.q()) {
                frameLayout4.setEnabled(aVarF2.j());
                frameLayout4.setClickable(aVarF2.j());
                frameLayout4.setBackgroundResource(zI ? 2131231134 : 2131231126);
                String strS = aVarF2.s();
                LinearLayout linearLayout = this.A;
                RemoteImageView remoteImageView = this.B;
                TextView textView5 = this.z;
                if (strS == null || strS.length() == 0) {
                    linearLayout.setVisibility(8);
                    remoteImageView.setVisibility(8);
                    textView5.setMaxLines(2);
                } else {
                    linearLayout.setVisibility(0);
                    String strS2 = aVarF2.s();
                    TextView textView6 = this.C;
                    textView6.setText(strS2);
                    String strT = aVarF2.t();
                    if (strT == null) {
                        strT = CommonSearchBar.FOREGROUND_LIGHT;
                    }
                    t(textView6, strT);
                    String strP2 = aVarF2.p();
                    if (strP2 == null || strP2.length() == 0) {
                        remoteImageView.setVisibility(8);
                    } else {
                        remoteImageView.setVisibility(0);
                        remoteImageView.load(aVarF2.p());
                    }
                    textView5.setMaxLines(1);
                }
                textView5.setText(z0Var.a(aVarF2.u()));
                p(this.y, bottomBarRenderLogic.g(aVarF2), aVarF2, zI, false);
                t(textView5, aVarF2.v());
                v7.a.a aVar = v7.a.c;
                kotlin.jvm.internal.i.e(context, "ctx");
                aVar.getClass();
                Typeface typefaceB = v7.a.a.b(1, context);
                if (typefaceB != null) {
                    textView5.setTypeface(typefaceB);
                }
            }
        }
        z50.a aVarH = dVar.h();
        View view8 = this.k;
        v(aVarH, view8, this.l, this.m);
        z50.a aVarO = dVar.o();
        View view9 = this.n;
        v(aVarO, view9, this.o, this.p);
        z50.a aVarR = dVar.r();
        View view10 = this.q;
        v(aVarR, view10, this.r, this.s);
        boolean z = zI && dVar.j().q() && dVar.i().q();
        z50.a aVarJ = dVar.j();
        ISurgeon iSurgeon16 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon16, "1134849939")) {
            view = view9;
            int i15 = aVarJ.q() ? 0 : 8;
            FrameLayout frameLayout5 = this.N;
            frameLayout5.setVisibility(i15);
            if (aVarJ.q()) {
                frameLayout5.setBackgroundResource(z ? 2131231133 : 2131231129);
                u(aVarJ, this.O, this.P);
                view2 = view10;
                p(this.N, bottomBarRenderLogic.g(aVarJ), aVarJ, z, true);
                frameLayout5.setTag(2131366694, aVarJ);
            }
            aVarI = dVar.i();
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1407737484")) {
                iSurgeon.surgeon$dispatch("1407737484", new Object[]{this, aVarI, Boolean.valueOf(z)});
            } else {
                if (aVarI.q()) {
                    i = 0;
                } else {
                    i = 8;
                }
                frameLayout3.setVisibility(i);
                if (aVarI.q()) {
                    if (z) {
                        i2 = 2131231134;
                    } else {
                        i2 = 2131231128;
                    }
                    frameLayout3.setBackgroundResource(i2);
                    u(aVarI, this.R, this.S);
                    p(this.Q, bottomBarRenderLogic.g(aVarI), aVarI, z, false);
                    frameLayout3.setTag(2131366694, aVarI);
                }
            }
            aVarP = dVar.p();
            iSurgeon2 = $surgeonFlag;
            view3 = null;
            if (InstrumentAPI.support(iSurgeon2, "-1756935880")) {
                iSurgeon2.surgeon$dispatch("-1756935880", new Object[]{this, aVarP});
            } else {
                if (aVarP.q()) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                frameLayout = this.T;
                frameLayout.setVisibility(i3);
                if (aVarP.q()) {
                    this.V.setText(aVarP.u());
                    strP = aVarP.p();
                    if (strP != null) {
                        if (strP.length() <= 0) {
                            strP = null;
                        }
                        if (strP != null) {
                            this.U.load(strP);
                        }
                    }
                    r(frameLayout, bottomBarRenderLogic.g(aVarP));
                    frameLayout.setTag(2131366694, aVarP);
                }
            }
            aVarL = dVar.l();
            iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-562468172")) {
                iSurgeon3.surgeon$dispatch("-562468172", new Object[]{this, aVarL});
            } else {
                if (aVarL.q()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                frameLayout2.setVisibility(i4);
                if (aVarL.q()) {
                    Triple<String, String, String> tripleB = bottomBarRenderLogic.b(aVarL);
                    String str3 = (String) tripleB.component1();
                    str = (String) tripleB.component2();
                    str2 = (String) tripleB.component3();
                    this.X.setText(str3);
                    textView = this.Y;
                    if (str != null) {
                        if (str.length() == 0) {
                            i6 = 8;
                            i5 = 0;
                        } else {
                            i5 = 0;
                            textView.setVisibility(0);
                            textView.setText(str);
                            i6 = 8;
                        }
                        textView2 = this.Z;
                        if (str2 != null || str2.length() == 0) {
                            textView2.setVisibility(i6);
                        } else {
                            textView2.setVisibility(i5);
                            textView2.setText(str2);
                        }
                        r(frameLayout2, bottomBarRenderLogic.g(aVarL));
                        jSONObjectL = aVarL.l("jointLadderPrice");
                        if (jSONObjectL != null) {
                            integer = jSONObjectL.getInteger("bulkQuantity");
                        } else {
                            integer = null;
                        }
                        if (integer == null) {
                            iIntValue = 0;
                        } else {
                            iIntValue = integer.intValue();
                        }
                        frameLayout2.setTag(2131366694, aVarL);
                        frameLayout2.setTag(2131366705, Integer.valueOf(iIntValue));
                    } else {
                        i5 = 0;
                        i6 = 8;
                    }
                    textView.setVisibility(i6);
                    textView2 = this.Z;
                    if (str2 != null) {
                        textView2.setVisibility(i6);
                    } else {
                        textView2.setVisibility(i6);
                    }
                    r(frameLayout2, bottomBarRenderLogic.g(aVarL));
                    jSONObjectL = aVarL.l("jointLadderPrice");
                    if (jSONObjectL != null) {
                        integer = jSONObjectL.getInteger("bulkQuantity");
                    } else {
                        integer = null;
                    }
                    if (integer == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = integer.intValue();
                    }
                    frameLayout2.setTag(2131366694, aVarL);
                    frameLayout2.setTag(2131366705, Integer.valueOf(iIntValue));
                }
            }
            aVarM = dVar.m();
            iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1039440366")) {
                iSurgeon4.surgeon$dispatch("-1039440366", new Object[]{this, aVarM});
            } else {
                if (aVarM.q()) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                view4 = this.a0;
                view4.setVisibility(i7);
                if (aVarM.q()) {
                    jSONObjectL2 = aVarM.l("remindMeInfo");
                    if (jSONObjectL2 != null) {
                        fVar = new z50.f(kotlin.jvm.internal.i.a(jSONObjectL2.getString("remindMe"), "true"), kotlin.jvm.internal.i.a(jSONObjectL2.getString("disable"), "true"), jSONObjectL2.getString("disableTxt"), jSONObjectL2.getString(AEDetailRichTextBannerItem.TYPE_TEXT), jSONObjectL2.getString("backgroundColor"));
                    } else {
                        fVar = null;
                    }
                    try {
                        obj = Result.constructor-impl(context.getString(2131887868));
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    strU = (String) obj;
                    if (strU == null) {
                        strU = aVarM.u();
                    }
                    this.b0.setText(BottomBarRenderLogic.a.c(fVar, strU).a());
                    if (aVarM.d()) {
                        f = 0.3f;
                    } else {
                        f = 1.0f;
                    }
                    view4.setAlpha(f);
                    view4.setClickable(aVarM.j());
                    drawableA = s.a.a(this.a0, aVarM.h(), aVarM.g(), aVarM.r(), false, true);
                    if (drawableA != null) {
                        view4.setBackground(drawableA);
                    } else if (fVar != null && (strA = fVar.a()) != null) {
                        if (strA.length() <= 0) {
                            strA = null;
                        }
                        if (strA != null) {
                            q(view4, strA);
                        }
                    }
                    view4.setTag(2131366694, aVarM);
                }
            }
            aVarG = dVar.g();
            iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "976640133")) {
                iSurgeon5.surgeon$dispatch("976640133", new Object[]{this, aVarG});
            } else {
                if (aVarG.q()) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                view5 = this.c0;
                view5.setVisibility(i8);
                if (aVarG.q()) {
                    this.d0.setText(aVarG.u());
                    view5.setClickable(aVarG.j());
                    view5.setTag(2131366694, aVarG);
                }
            }
            aVarK = dVar.k();
            iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-2010172938")) {
                iSurgeon6.surgeon$dispatch("-2010172938", new Object[]{this, aVarK});
            } else {
                if (aVarK.q()) {
                    i9 = 0;
                } else {
                    i9 = 8;
                }
                view7.setVisibility(i9);
                if (aVarK.q()) {
                    this.f0.setText(aVarK.u());
                    view7.setClickable(aVarK.j());
                    view7.setTag(2131366694, aVarK);
                }
            }
            gVarN = dVar.n();
            iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "-1028137175")) {
                iSurgeon7.surgeon$dispatch("-1028137175", new Object[]{this, gVarN});
            } else {
                textView3 = this.j;
                if (gVarN != null || (strB = gVarN.b()) == null || strB.length() == 0) {
                    textView3.setVisibility(8);
                    textView3.setTag(2131366694, null);
                } else {
                    textView3.setVisibility(0);
                    textView3.setText(z0Var.a(gVarN.b()));
                    t(textView3, gVarN.c());
                    q(textView3, gVarN.a());
                    textView3.setTag(2131366694, gVarN);
                    String strD = gVarN.d();
                    if (strD == null || strD.length() == 0) {
                        textView3.setCompoundDrawables(null, null, null, null);
                    } else {
                        try {
                            Drawable drawable3 = context.getResources().getDrawable(2131230980, null);
                            if (drawable3 != null) {
                                drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight());
                            }
                            textView3.setCompoundDrawables(null, null, drawable3, null);
                            textView3.setCompoundDrawablePadding(8);
                            Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th2) {
                            Result.constructor-impl(kotlin.g.a(th2));
                        }
                    }
                }
            }
            zQ = dVar.q();
            iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "-1843011653")) {
                iSurgeon8.surgeon$dispatch("-1843011653", new Object[]{this, Boolean.valueOf(zQ), Boolean.TRUE});
            } else {
                imageView = this.g0;
                if (zQ) {
                    imageView.setVisibility(0);
                    iSurgeon9 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon9, "1289135624")) {
                        iSurgeon9.surgeon$dispatch("1289135624", new Object[]{this, 25});
                    } else {
                        f2 = context.getResources().getDisplayMetrics().density;
                        i11 = (int) (25 * f2);
                        layoutParams = imageView.getLayoutParams();
                        if (layoutParams instanceof LinearLayout.LayoutParams) {
                            layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                        } else {
                            layoutParams2 = null;
                        }
                        if (layoutParams2 != null) {
                            layoutParams2.setMarginStart(i11);
                            layoutParams2.bottomMargin = (int) (24 * f2);
                            imageView.setLayoutParams(layoutParams2);
                        }
                    }
                    try {
                        imageView.setImageResource(2131230978);
                        drawable2 = imageView.getDrawable();
                        if (drawable2 instanceof AnimationDrawable) {
                            animationDrawable2 = (AnimationDrawable) drawable2;
                        } else {
                            animationDrawable2 = null;
                        }
                        if (animationDrawable2 != null) {
                            animationDrawable2.start();
                            lVar2 = kotlin.l.a;
                        } else {
                            lVar2 = null;
                        }
                        obj2 = Result.constructor-impl(lVar2);
                    } catch (Throwable th3) {
                        obj2 = Result.constructor-impl(kotlin.g.a(th3));
                    }
                    if (Result.exceptionOrNull-impl(obj2) != null) {
                        try {
                            imageView.setImageResource(2131231744);
                            Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th4) {
                            Result.constructor-impl(kotlin.g.a(th4));
                        }
                    }
                } else {
                    try {
                        drawable = imageView.getDrawable();
                        if (drawable instanceof AnimationDrawable) {
                            animationDrawable = (AnimationDrawable) drawable;
                        } else {
                            animationDrawable = null;
                        }
                        if (animationDrawable != null) {
                            animationDrawable.stop();
                            lVar = kotlin.l.a;
                        } else {
                            lVar = null;
                        }
                        Result.constructor-impl(lVar);
                    } catch (Throwable th5) {
                        Result.constructor-impl(kotlin.g.a(th5));
                    }
                    imageView.setVisibility(8);
                }
            }
            cVarD = dVar.d();
            iSurgeon10 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon10, "-1543351605")) {
                iSurgeon10.surgeon$dispatch("-1543351605", new Object[]{this, cVarD});
            } else {
                textView4 = this.f;
                addToMyPickProgress = this.g;
                if (cVarD == null && cVarD.b()) {
                    try {
                        JSONObject jSONObjectA = cVarD.a();
                        obj3 = Result.constructor-impl(jSONObjectA != null ? (AddToMyPicksInfo) jSONObjectA.toJavaObject(AddToMyPicksInfo.class) : null);
                    } catch (Throwable th6) {
                        obj3 = Result.constructor-impl(kotlin.g.a(th6));
                    }
                    if (Result.isFailure-impl(obj3)) {
                        obj3 = null;
                    }
                    AddToMyPicksInfo addToMyPicksInfo = (AddToMyPicksInfo) obj3;
                    if (addToMyPicksInfo == null) {
                        addToMyPickProgress.setVisibility(8);
                        textView4.setVisibility(8);
                    } else {
                        String str4 = addToMyPicksInfo.type;
                        List<AddToMyPickPoint> list = addToMyPicksInfo.points;
                        boolean z2 = list != null && (list.isEmpty() ^ true);
                        boolean zA = kotlin.jvm.internal.i.a(str4, AddToMyPickProgress.TYPE_SEGMENT);
                        FrameLayout frameLayout6 = this.c;
                        if ((zA && z2) || kotlin.jvm.internal.i.a(str4, AddToMyPickProgress.TYPE_POINT)) {
                            i12 = 0;
                            frameLayout6.setVisibility(0);
                            addToMyPickProgress.updateData(addToMyPicksInfo, false);
                            addToMyPickProgress.setVisibility(0);
                        } else {
                            i12 = 0;
                            addToMyPickProgress.setVisibility(8);
                        }
                        String str5 = addToMyPicksInfo.noticeText;
                        if (str5 == null || str5.length() == 0) {
                            textView4.setVisibility(8);
                        } else {
                            frameLayout6.setVisibility(i12);
                            textView4.setText(z0Var.a(str5));
                            textView4.setVisibility(i12);
                        }
                    }
                } else {
                    addToMyPickProgress.setVisibility(8);
                    textView4.setVisibility(8);
                }
            }
            aVarF = dVar.f();
            iSurgeon11 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon11, "-827807284")) {
                iSurgeon11.surgeon$dispatch("-827807284", new Object[]{this, aVarF, Boolean.TRUE});
            } else if (aVarF.q() && aVarF.j()) {
                strH = BottomBarRenderLogic.a.h(aVarF);
                aIDetailBottomBarHelper$init$14 = this.H0;
                if (aIDetailBottomBarHelper$init$14 != null) {
                    aIDetailBottomBarHelper$init$14.invoke(strH);
                }
            }
            t.a.a(dVar, this.F0, this.I0);
            messageAnchorA = v.a.a(dVar);
            if (messageAnchorA != null) {
                iSurgeon12 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon12, "-1133528700")) {
                    view6 = (View) iSurgeon12.surgeon$dispatch("-1133528700", new Object[]{this, messageAnchorA});
                } else {
                    i13 = a.a[messageAnchorA.ordinal()];
                    if (i13 != 1) {
                        view6 = view8;
                    } else if (i13 != 2) {
                        view6 = view;
                    } else {
                        if (i13 == 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        view6 = view2;
                    }
                }
                view3 = view6;
            }
            w wVar = this.G0;
            kotlin.jvm.internal.i.e(context, "ctx");
            wVar.a(dVar, view3, context);
        }
        view = view9;
        iSurgeon16.surgeon$dispatch("1134849939", new Object[]{this, aVarJ, Boolean.valueOf(z)});
        view2 = view10;
        aVarI = dVar.i();
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1407737484")) {
            iSurgeon.surgeon$dispatch("1407737484", new Object[]{this, aVarI, Boolean.valueOf(z)});
        } else {
            if (aVarI.q()) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout3.setVisibility(i);
            if (aVarI.q()) {
                if (z) {
                    i2 = 2131231134;
                } else {
                    i2 = 2131231128;
                }
                frameLayout3.setBackgroundResource(i2);
                u(aVarI, this.R, this.S);
                p(this.Q, bottomBarRenderLogic.g(aVarI), aVarI, z, false);
                frameLayout3.setTag(2131366694, aVarI);
            }
        }
        aVarP = dVar.p();
        iSurgeon2 = $surgeonFlag;
        view3 = null;
        if (InstrumentAPI.support(iSurgeon2, "-1756935880")) {
            iSurgeon2.surgeon$dispatch("-1756935880", new Object[]{this, aVarP});
        } else {
            if (aVarP.q()) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            frameLayout = this.T;
            frameLayout.setVisibility(i3);
            if (aVarP.q()) {
                this.V.setText(aVarP.u());
                strP = aVarP.p();
                if (strP != null) {
                    if (strP.length() <= 0) {
                        strP = null;
                    }
                    if (strP != null) {
                        this.U.load(strP);
                    }
                }
                r(frameLayout, bottomBarRenderLogic.g(aVarP));
                frameLayout.setTag(2131366694, aVarP);
            }
        }
        aVarL = dVar.l();
        iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-562468172")) {
            iSurgeon3.surgeon$dispatch("-562468172", new Object[]{this, aVarL});
        } else {
            if (aVarL.q()) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            frameLayout2.setVisibility(i4);
            if (aVarL.q()) {
                Triple<String, String, String> tripleB2 = bottomBarRenderLogic.b(aVarL);
                String str6 = (String) tripleB2.component1();
                str = (String) tripleB2.component2();
                str2 = (String) tripleB2.component3();
                this.X.setText(str6);
                textView = this.Y;
                if (str != null) {
                    if (str.length() == 0) {
                        i6 = 8;
                        i5 = 0;
                    } else {
                        i5 = 0;
                        textView.setVisibility(0);
                        textView.setText(str);
                        i6 = 8;
                    }
                    textView2 = this.Z;
                    if (str2 != null) {
                        textView2.setVisibility(i6);
                    } else {
                        textView2.setVisibility(i6);
                    }
                    r(frameLayout2, bottomBarRenderLogic.g(aVarL));
                    jSONObjectL = aVarL.l("jointLadderPrice");
                    if (jSONObjectL != null) {
                        integer = jSONObjectL.getInteger("bulkQuantity");
                    } else {
                        integer = null;
                    }
                    if (integer == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = integer.intValue();
                    }
                    frameLayout2.setTag(2131366694, aVarL);
                    frameLayout2.setTag(2131366705, Integer.valueOf(iIntValue));
                } else {
                    i5 = 0;
                    i6 = 8;
                }
                textView.setVisibility(i6);
                textView2 = this.Z;
                if (str2 != null) {
                    textView2.setVisibility(i6);
                } else {
                    textView2.setVisibility(i6);
                }
                r(frameLayout2, bottomBarRenderLogic.g(aVarL));
                jSONObjectL = aVarL.l("jointLadderPrice");
                if (jSONObjectL != null) {
                    integer = jSONObjectL.getInteger("bulkQuantity");
                } else {
                    integer = null;
                }
                if (integer == null) {
                    iIntValue = 0;
                } else {
                    iIntValue = integer.intValue();
                }
                frameLayout2.setTag(2131366694, aVarL);
                frameLayout2.setTag(2131366705, Integer.valueOf(iIntValue));
            }
        }
        aVarM = dVar.m();
        iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1039440366")) {
            iSurgeon4.surgeon$dispatch("-1039440366", new Object[]{this, aVarM});
        } else {
            if (aVarM.q()) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            view4 = this.a0;
            view4.setVisibility(i7);
            if (aVarM.q()) {
                jSONObjectL2 = aVarM.l("remindMeInfo");
                if (jSONObjectL2 != null) {
                    fVar = new z50.f(kotlin.jvm.internal.i.a(jSONObjectL2.getString("remindMe"), "true"), kotlin.jvm.internal.i.a(jSONObjectL2.getString("disable"), "true"), jSONObjectL2.getString("disableTxt"), jSONObjectL2.getString(AEDetailRichTextBannerItem.TYPE_TEXT), jSONObjectL2.getString("backgroundColor"));
                } else {
                    fVar = null;
                }
                obj = Result.constructor-impl(context.getString(2131887868));
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                strU = (String) obj;
                if (strU == null) {
                    strU = aVarM.u();
                }
                this.b0.setText(BottomBarRenderLogic.a.c(fVar, strU).a());
                if (aVarM.d()) {
                    f = 0.3f;
                } else {
                    f = 1.0f;
                }
                view4.setAlpha(f);
                view4.setClickable(aVarM.j());
                drawableA = s.a.a(this.a0, aVarM.h(), aVarM.g(), aVarM.r(), false, true);
                if (drawableA != null) {
                    view4.setBackground(drawableA);
                } else if (fVar != null) {
                    if (strA.length() <= 0) {
                        strA = null;
                    }
                    if (strA != null) {
                        q(view4, strA);
                    }
                }
                view4.setTag(2131366694, aVarM);
            }
        }
        aVarG = dVar.g();
        iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "976640133")) {
            iSurgeon5.surgeon$dispatch("976640133", new Object[]{this, aVarG});
        } else {
            if (aVarG.q()) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            view5 = this.c0;
            view5.setVisibility(i8);
            if (aVarG.q()) {
                this.d0.setText(aVarG.u());
                view5.setClickable(aVarG.j());
                view5.setTag(2131366694, aVarG);
            }
        }
        aVarK = dVar.k();
        iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-2010172938")) {
            iSurgeon6.surgeon$dispatch("-2010172938", new Object[]{this, aVarK});
        } else {
            if (aVarK.q()) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            view7.setVisibility(i9);
            if (aVarK.q()) {
                this.f0.setText(aVarK.u());
                view7.setClickable(aVarK.j());
                view7.setTag(2131366694, aVarK);
            }
        }
        gVarN = dVar.n();
        iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-1028137175")) {
            iSurgeon7.surgeon$dispatch("-1028137175", new Object[]{this, gVarN});
        } else {
            textView3 = this.j;
            if (gVarN != null) {
                textView3.setVisibility(8);
                textView3.setTag(2131366694, null);
            } else {
                textView3.setVisibility(8);
                textView3.setTag(2131366694, null);
            }
        }
        zQ = dVar.q();
        iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-1843011653")) {
            iSurgeon8.surgeon$dispatch("-1843011653", new Object[]{this, Boolean.valueOf(zQ), Boolean.TRUE});
        } else {
            imageView = this.g0;
            if (zQ) {
                drawable = imageView.getDrawable();
                if (drawable instanceof AnimationDrawable) {
                    animationDrawable = (AnimationDrawable) drawable;
                } else {
                    animationDrawable = null;
                }
                if (animationDrawable != null) {
                    animationDrawable.stop();
                    lVar = kotlin.l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                iSurgeon9 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon9, "1289135624")) {
                    iSurgeon9.surgeon$dispatch("1289135624", new Object[]{this, 25});
                } else {
                    f2 = context.getResources().getDisplayMetrics().density;
                    i11 = (int) (25 * f2);
                    layoutParams = imageView.getLayoutParams();
                    if (layoutParams instanceof LinearLayout.LayoutParams) {
                        layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    } else {
                        layoutParams2 = null;
                    }
                    if (layoutParams2 != null) {
                        layoutParams2.setMarginStart(i11);
                        layoutParams2.bottomMargin = (int) (24 * f2);
                        imageView.setLayoutParams(layoutParams2);
                    }
                }
                imageView.setImageResource(2131230978);
                drawable2 = imageView.getDrawable();
                if (drawable2 instanceof AnimationDrawable) {
                    animationDrawable2 = (AnimationDrawable) drawable2;
                } else {
                    animationDrawable2 = null;
                }
                if (animationDrawable2 != null) {
                    animationDrawable2.start();
                    lVar2 = kotlin.l.a;
                } else {
                    lVar2 = null;
                }
                obj2 = Result.constructor-impl(lVar2);
                if (Result.exceptionOrNull-impl(obj2) != null) {
                    imageView.setImageResource(2131231744);
                    Result.constructor-impl(kotlin.l.a);
                }
            }
        }
        cVarD = dVar.d();
        iSurgeon10 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon10, "-1543351605")) {
            iSurgeon10.surgeon$dispatch("-1543351605", new Object[]{this, cVarD});
        } else {
            textView4 = this.f;
            addToMyPickProgress = this.g;
            if (cVarD == null) {
                addToMyPickProgress.setVisibility(8);
                textView4.setVisibility(8);
            } else {
                addToMyPickProgress.setVisibility(8);
                textView4.setVisibility(8);
            }
        }
        aVarF = dVar.f();
        iSurgeon11 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon11, "-827807284")) {
            iSurgeon11.surgeon$dispatch("-827807284", new Object[]{this, aVarF, Boolean.TRUE});
        } else if (aVarF.q()) {
            strH = BottomBarRenderLogic.a.h(aVarF);
            aIDetailBottomBarHelper$init$14 = this.H0;
            if (aIDetailBottomBarHelper$init$14 != null) {
                aIDetailBottomBarHelper$init$14.invoke(strH);
            }
        }
        t.a.a(dVar, this.F0, this.I0);
        messageAnchorA = v.a.a(dVar);
        if (messageAnchorA != null) {
            iSurgeon12 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon12, "-1133528700")) {
                view6 = (View) iSurgeon12.surgeon$dispatch("-1133528700", new Object[]{this, messageAnchorA});
            } else {
                i13 = a.a[messageAnchorA.ordinal()];
                if (i13 != 1) {
                    view6 = view8;
                } else if (i13 != 2) {
                    view6 = view;
                } else {
                    if (i13 == 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    view6 = view2;
                }
            }
            view3 = view6;
        }
        w wVar2 = this.G0;
        kotlin.jvm.internal.i.e(context, "ctx");
        wVar2.a(dVar, view3, context);
    }

    public final void d0(@NotNull w0 w0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "98156164")) {
            iSurgeon.surgeon$dispatch("98156164", new Object[]{this, w0Var});
        } else {
            this.F0 = w0Var;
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
    public final void e0(z50.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1179778816")) {
            iSurgeon.surgeon$dispatch("-1179778816", new Object[]{this, aVar, Boolean.valueOf(z)});
            return;
        }
        int i = aVar.q() ? 0 : 8;
        FrameLayout frameLayout = this.t;
        frameLayout.setVisibility(i);
        if (aVar.q()) {
            frameLayout.setEnabled(aVar.j());
            frameLayout.setClickable(aVar.j());
            frameLayout.setBackgroundResource(z ? 2131231133 : 2131231125);
            boolean zK = aVar.k();
            TextView textView = this.x;
            LinearLayout linearLayout = this.v;
            Context context = this.b;
            RemoteImageView remoteImageView = this.w;
            TextView textView2 = this.u;
            if (zK) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "972223463")) {
                    iSurgeon2.surgeon$dispatch("972223463", new Object[]{this, aVar, Boolean.valueOf(z)});
                } else {
                    BottomBarRenderLogic bottomBarRenderLogic = BottomBarRenderLogic.a;
                    Pair<String, String> pairA = bottomBarRenderLogic.a(aVar);
                    String strU = (String) pairA.component1();
                    String str = (String) pairA.component2();
                    textView2.setMaxLines(1);
                    if (strU == null) {
                        strU = aVar.u();
                    }
                    textView2.setText(strU);
                    p(this.t, bottomBarRenderLogic.g(aVar), aVar, z, true);
                    t(textView2, aVar.v());
                    v7.a.a aVar2 = v7.a.c;
                    kotlin.jvm.internal.i.e(context, "ctx");
                    aVar2.getClass();
                    Typeface typefaceB = v7.a.a.b(1, context);
                    if (typefaceB != null) {
                        textView2.setTypeface(typefaceB);
                    }
                    remoteImageView.setVisibility(8);
                    if (str == null || str.length() == 0) {
                        linearLayout.setVisibility(8);
                    } else {
                        linearLayout.setVisibility(0);
                        textView.setText(str);
                        t(textView, aVar.t());
                    }
                }
            } else {
                String strS = aVar.s();
                if (strS == null || strS.length() == 0) {
                    linearLayout.setVisibility(8);
                    remoteImageView.setVisibility(8);
                    textView2.setMaxLines(2);
                } else {
                    linearLayout.setVisibility(0);
                    textView.setText(aVar.s());
                    String strT = aVar.t();
                    if (strT == null) {
                        strT = CommonSearchBar.FOREGROUND_LIGHT;
                    }
                    t(textView, strT);
                    String strP = aVar.p();
                    if (strP == null || strP.length() == 0) {
                        remoteImageView.setVisibility(8);
                    } else {
                        remoteImageView.setVisibility(0);
                        remoteImageView.load(aVar.p());
                    }
                    textView2.setMaxLines(1);
                }
                textView2.setText(z0.a.a(aVar.u()));
                p(this.t, BottomBarRenderLogic.a.g(aVar), aVar, z, true);
                t(textView2, aVar.v());
                v7.a.a aVar3 = v7.a.c;
                kotlin.jvm.internal.i.e(context, "ctx");
                aVar3.getClass();
                Typeface typefaceB2 = v7.a.a.b(1, context);
                if (typefaceB2 != null) {
                    textView2.setTypeface(typefaceB2);
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-92537058")) {
                iSurgeon3.surgeon$dispatch("-92537058", new Object[]{this, textView2});
                return;
            }
            if (kotlin.jvm.internal.i.a(tg0.i.e().c().getLanguage(), "ko") && p.a.h()) {
                ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams == null) {
                    return;
                }
                marginLayoutParams.height = com.aliexpress.service.utils.a.a(context, 18.0f);
                textView2.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public final void f0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-918953628")) {
            iSurgeon.surgeon$dispatch("-918953628", new Object[]{this, str});
            return;
        }
        TextView textView = this.h;
        if (str == null || str.length() == 0) {
            textView.setVisibility(8);
            return;
        }
        textView.setText(str);
        textView.setVisibility(0);
        this.i.setVisibility(8);
    }

    public final void g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91374967")) {
            iSurgeon.surgeon$dispatch("-91374967", new Object[]{this});
        }
    }

    public final void h0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988481559")) {
            iSurgeon.surgeon$dispatch("1988481559", new Object[]{this, Boolean.valueOf(z)});
        } else {
            q.a.c(this.M, z);
        }
    }

    public final void i0() {
        ImageView imageView = this.g0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1594790219")) {
            iSurgeon.surgeon$dispatch("1594790219", new Object[]{this});
            return;
        }
        try {
            Drawable drawable = imageView.getDrawable();
            kotlin.l lVar = null;
            AnimationDrawable animationDrawable = drawable instanceof AnimationDrawable ? (AnimationDrawable) drawable : null;
            if (animationDrawable != null) {
                animationDrawable.stop();
                lVar = kotlin.l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        imageView.setVisibility(8);
    }

    public final void j0(int i, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2098198780")) {
            iSurgeon.surgeon$dispatch("-2098198780", new Object[]{this, Integer.valueOf(i), jSONObject});
        } else {
            this.u.setText(e0.a.a(i, jSONObject));
            this.I.setText(String.valueOf(i));
        }
    }

    public final void k0(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable JSONObject jSONObject3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-424314932")) {
            iSurgeon.surgeon$dispatch("-424314932", new Object[]{this, jSONObject, jSONObject2, jSONObject3});
            return;
        }
        if (jSONObject == null) {
            this.h0.setVisibility(8);
            return;
        }
        if (jSONObject2 != null && jSONObject3 != null && !this.r0.d()) {
            this.r0.e(jSONObject, this.k0, this.l0, this.n0, this.o0, this.h0, this.i0, this.j0);
            this.r0.f(jSONObject3, this.l0, this.m0, this.p0, this.q0, this.h0, this.i0, this.j0);
            return;
        }
        if (jSONObject3 == null) {
            if ((jSONObject2 != null ? jSONObject2.getString("midText") : null) == null) {
                this.r0.e(jSONObject, this.k0, this.l0, this.n0, this.o0, this.h0, this.i0, this.j0);
                return;
            }
        }
        this.r0.f(jSONObject3 == null ? jSONObject2 : jSONObject3, this.l0, this.m0, this.p0, this.q0, this.h0, this.i0, this.j0);
    }

    public final void l0(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1839986529")) {
            iSurgeon.surgeon$dispatch("-1839986529", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        String strB = e0.a.b(i);
        for (Pair pair : kotlin.collections.r.g(new Pair[]{new Pair(this.k, this.J), new Pair(this.n, this.K), new Pair(this.q, this.L)})) {
            View view = (View) pair.component1();
            TextView textView = (TextView) pair.component2();
            Object tag = view.getTag(2131366694);
            z50.a aVar = tag instanceof z50.a ? (z50.a) tag : null;
            if ((aVar != null ? aVar.i() : null) != ButtonType.Cart || strB == null) {
                textView.setVisibility(8);
            } else {
                textView.setText(strB);
                textView.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e8  */
    public final void m0(@Nullable String str, @Nullable List list) {
        Object obj;
        SpannableStringBuilder spannableStringBuilder;
        SpannableStringBuilder spannableStringBuilder2;
        boolean zBooleanValue;
        int i = 3;
        char c = 2;
        int i2 = 0;
        int i3 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        kotlin.l lVar = null;
        if (InstrumentAPI.support(iSurgeon, "-977129085")) {
            iSurgeon.surgeon$dispatch("-977129085", new Object[]{this, list, null, str});
            return;
        }
        FrameLayout frameLayout = this.c;
        if (kotlin.jvm.internal.i.a(frameLayout.getTag(), "hide")) {
            return;
        }
        List list2 = list;
        boolean z = list2 == null || list2.isEmpty();
        int i4 = 8;
        if (z) {
            frameLayout.setVisibility(8);
            return;
        }
        frameLayout.setVisibility(0);
        try {
            View childAt = frameLayout.getChildAt(0);
            Drawable background = childAt != null ? childAt.getBackground() : null;
            LayerDrawable layerDrawable = background instanceof LayerDrawable ? (LayerDrawable) background : null;
            Drawable drawable = layerDrawable != null ? layerDrawable.getDrawable(0) : null;
            GradientDrawable gradientDrawable = drawable instanceof GradientDrawable ? (GradientDrawable) drawable : null;
            if (str == null || str.length() == 0) {
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(-1);
                    lVar = kotlin.l.a;
                }
            } else if (gradientDrawable != null) {
                gradientDrawable.setColor(Color.parseColor(str));
                lVar = kotlin.l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        this.g.setVisibility(8);
        if (!z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-998424023")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-998424023", new Object[]{this, list})).booleanValue();
            } else {
                List<String> list3 = this.J0;
                if (list3 == null) {
                    zBooleanValue = list == null;
                } else if (list != null && list3.size() == list.size()) {
                    ArrayList arrayListO0 = kotlin.collections.y.o0(list3, list);
                    if (!arrayListO0.isEmpty()) {
                        Iterator it = arrayListO0.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Pair pair = (Pair) it.next();
                                if (!kotlin.jvm.internal.i.a((String) pair.component1(), (String) pair.component2())) {
                                }
                            }
                        }
                    }
                }
            }
            if (zBooleanValue) {
                return;
            }
        }
        this.J0 = list;
        ViewFlipper viewFlipper = this.e;
        if (z) {
            viewFlipper.stopFlipping();
            viewFlipper.removeAllViews();
            viewFlipper.setVisibility(8);
            return;
        }
        viewFlipper.removeAllViews();
        kotlin.jvm.internal.i.c(list);
        for (String str2 : kotlin.collections.y.E(list)) {
            DraweeTextView draweeTextView = new DraweeTextView(this.b);
            draweeTextView.setGravity(17);
            draweeTextView.setMaxLines(i3);
            draweeTextView.setTextSize(12.0f);
            draweeTextView.setTextColor(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
            draweeTextView.setPadding(24, i4, 24, i4);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-37626682")) {
                Object[] objArr = new Object[i];
                objArr[i2] = this;
                objArr[i3] = str2;
                objArr[c] = draweeTextView;
                spannableStringBuilder2 = (SpannableStringBuilder) iSurgeon3.surgeon$dispatch("-37626682", objArr);
            } else {
                if (str2 == null) {
                    spannableStringBuilder2 = new SpannableStringBuilder();
                } else {
                    try {
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(Html.fromHtml(str2));
                        ImageSpan[] imageSpanArr = (ImageSpan[]) spannableStringBuilder3.getSpans(i2, spannableStringBuilder3.length(), ImageSpan.class);
                        kotlin.jvm.internal.i.e(imageSpanArr, "images");
                        for (ImageSpan imageSpan : imageSpanArr) {
                            try {
                                spannableStringBuilder3.setSpan(new d50.c(imageSpan.getSource(), draweeTextView.getLineHeight(), draweeTextView.getLineHeight()), spannableStringBuilder3.getSpanStart(imageSpan), spannableStringBuilder3.getSpanEnd(imageSpan), spannableStringBuilder3.getSpanFlags(imageSpan));
                                spannableStringBuilder3.removeSpan(imageSpan);
                            } catch (Throwable th2) {
                                th = th2;
                                obj = Result.constructor-impl(kotlin.g.a(th));
                                spannableStringBuilder = new SpannableStringBuilder();
                                if (Result.isFailure-impl(obj)) {
                                    obj = spannableStringBuilder;
                                }
                                spannableStringBuilder2 = (SpannableStringBuilder) obj;
                                draweeTextView.setText(spannableStringBuilder2);
                                viewFlipper.addView(draweeTextView);
                                i = 3;
                                c = 2;
                                i2 = 0;
                                i3 = 1;
                                i4 = 8;
                            }
                        }
                        obj = Result.constructor-impl(spannableStringBuilder3);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    spannableStringBuilder = new SpannableStringBuilder();
                    if (Result.isFailure-impl(obj)) {
                        obj = spannableStringBuilder;
                    }
                    spannableStringBuilder2 = (SpannableStringBuilder) obj;
                }
                draweeTextView.setText(spannableStringBuilder2);
                viewFlipper.addView(draweeTextView);
                i = 3;
                c = 2;
                i2 = 0;
                i3 = 1;
                i4 = 8;
            }
            draweeTextView.setText(spannableStringBuilder2);
            viewFlipper.addView(draweeTextView);
            i = 3;
            c = 2;
            i2 = 0;
            i3 = 1;
            i4 = 8;
        }
        viewFlipper.setVisibility(0);
        if (viewFlipper.getChildCount() <= 1) {
            viewFlipper.stopFlipping();
        } else {
            viewFlipper.setFlipInterval(SecExceptionCode.SEC_ERROR_ORANGE);
            viewFlipper.startFlipping();
        }
    }

    public final void p(View view, BottomBarRenderLogic.a aVar, z50.a aVar2, boolean z, boolean z2) {
        View view2;
        String strH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1333103267")) {
            iSurgeon.surgeon$dispatch("-1333103267", new Object[]{this, view, aVar, aVar2, Boolean.valueOf(z), Boolean.valueOf(z2), Float.valueOf(60.0f)});
            return;
        }
        if (aVar2 == null || (strH = aVar2.h()) == null || strH.length() == 0) {
            view2 = view;
        } else {
            view2 = view;
            Drawable drawableA = s.a.a(view2, aVar2.h(), aVar2.g(), aVar2.r(), z, z2);
            if (drawableA != null) {
                view2.setBackground(drawableA);
                return;
            }
        }
        if (aVar instanceof BottomBarRenderLogic.a.b) {
            Object objA = ((BottomBarRenderLogic.a.b) aVar).a();
            view2.setBackground(objA instanceof Drawable ? (Drawable) objA : null);
        } else if (!(aVar instanceof BottomBarRenderLogic.a.c)) {
            if (aVar instanceof BottomBarRenderLogic.a.C0061a) {
                q(view2, ((BottomBarRenderLogic.a.C0061a) aVar).a());
            }
        } else {
            BottomBarRenderLogic.a.c cVar = (BottomBarRenderLogic.a.c) aVar;
            if (cVar.a() != 0) {
                view2.setBackgroundResource(cVar.a());
            }
        }
    }

    public final void q(View view, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1355650088")) {
            iSurgeon.surgeon$dispatch("-1355650088", new Object[]{this, view, str});
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            Drawable background = view.getBackground();
            if (background != null) {
                p1.a.b.g(p1.a.d(background), Color.parseColor(str));
                view.setBackground(background);
            } else {
                view.setBackgroundColor(Color.parseColor(str));
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void r(View view, BottomBarRenderLogic.a aVar) {
        BottomBarRenderLogic.a.C0061a c0061a;
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1278805216")) {
            iSurgeon.surgeon$dispatch("-1278805216", new Object[]{this, view, aVar});
            return;
        }
        if (aVar instanceof BottomBarRenderLogic.a.b) {
            Object objA = ((BottomBarRenderLogic.a.b) aVar).a();
            view.setBackground(objA instanceof Drawable ? (Drawable) objA : null);
            return;
        }
        if (aVar instanceof BottomBarRenderLogic.a.c) {
            BottomBarRenderLogic.a.c cVar = (BottomBarRenderLogic.a.c) aVar;
            if (cVar.a() != 0) {
                view.setBackgroundResource(cVar.a());
                return;
            }
            return;
        }
        if (!(aVar instanceof BottomBarRenderLogic.a.C0061a) || (strA = (c0061a = (BottomBarRenderLogic.a.C0061a) aVar).a()) == null || strA.length() == 0) {
            return;
        }
        q(view, c0061a.a());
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
    public final void s(View view, BottomBarRenderLogic.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "954237746")) {
            iSurgeon.surgeon$dispatch("954237746", new Object[]{this, view, bVar});
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        float f = this.b.getResources().getDisplayMetrics().density;
        marginLayoutParams.setMarginStart((int) (bVar.b() * f));
        marginLayoutParams.setMarginEnd((int) (bVar.a() * f));
        view.setLayoutParams(marginLayoutParams);
    }

    public final void t(TextView textView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2033068230")) {
            iSurgeon.surgeon$dispatch("-2033068230", new Object[]{this, textView, str});
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            textView.setTextColor(Color.parseColor(str));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void u(z50.a aVar, TextView textView, TextView textView2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1479887616")) {
            iSurgeon.surgeon$dispatch("-1479887616", new Object[]{this, aVar, textView, textView2});
            return;
        }
        String strN = aVar.n("displayPrice");
        textView.setVisibility((strN == null || strN.length() == 0) ? 8 : 0);
        textView.setText(strN);
        t(textView, aVar.v());
        String strU = aVar.u();
        textView2.setVisibility((strU == null || strU.length() == 0) ? 8 : 0);
        textView2.setText(aVar.u());
        String strT = aVar.t();
        if (strT == null) {
            strT = aVar.v();
        }
        t(textView2, strT);
        v7.a.a aVar2 = v7.a.c;
        Context context = this.b;
        kotlin.jvm.internal.i.e(context, "ctx");
        aVar2.getClass();
        Typeface typefaceB = v7.a.a.b(1, context);
        if (typefaceB != null) {
            textView2.setTypeface(typefaceB);
        }
    }

    public final void v(z50.a aVar, View view, RemoteImageView remoteImageView, TextView textView) {
        String strO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333858834")) {
            iSurgeon.surgeon$dispatch("-333858834", new Object[]{this, aVar, view, remoteImageView, textView});
            return;
        }
        view.setVisibility(aVar.q() ? 0 : 8);
        if (aVar.q()) {
            textView.setText(z0.a.a(aVar.u()));
            String strU = aVar.u();
            textView.setVisibility((strU == null || strU.length() == 0) ? 8 : 0);
            t(textView, aVar.v());
            String strP = (!aVar.w() || (strO = aVar.o()) == null || strO.length() == 0) ? aVar.p() : aVar.o();
            if (strP != null && strP.length() != 0) {
                remoteImageView.load(strP);
            } else if (aVar.f() != 0) {
                try {
                    remoteImageView.setImageResource(aVar.f());
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
            String str = null;
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                String strU2 = aVar.u();
                layoutParams2.gravity = (strU2 == null || strU2.length() <= 0) ? 17 : 1;
            }
            view.setTag(2131366694, aVar);
            int i = a.b[aVar.i().ordinal()];
            if (i == 1) {
                str = "message";
            } else if (i == 2) {
                str = "wish";
            } else if (i == 3) {
                str = "shopping cart";
            } else if (i == 4) {
                str = "store";
            } else if (i == 5) {
                str = "choice";
            }
            view.setContentDescription(str);
        }
    }

    public final void w() {
        Object obj;
        String string;
        List<String> list;
        JSONObject jSONObject;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-830619744")) {
            iSurgeon.surgeon$dispatch("-830619744", new Object[]{this});
            return;
        }
        boolean z = this.K0;
        kotlin.l lVar = null;
        if (z) {
            try {
                IShopCartService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
                JSONObject floatingbarData = serviceInstance != null ? serviceInstance.getFloatingbarData(kotlin.collections.i0.g(new Pair[]{new Pair("scene", "fusionBar"), new Pair("hostPage", "pdp")})) : null;
                if (floatingbarData == null || (jSONObject = floatingbarData.getJSONObject("guideProgressAtmos")) == null) {
                    string = null;
                } else {
                    string = jSONObject.getString("promotionIdentity");
                    if (string == null) {
                        string = jSONObject.getString("promotionId");
                    }
                }
                z = (string == null || (list = this.L0) == null || !list.contains(string)) ? false : true;
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                z = false;
            }
        }
        FrameLayout frameLayout = this.d;
        if (!z) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(8);
            return;
        }
        if (frameLayout.getChildCount() <= 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "877230788")) {
                iSurgeon2.surgeon$dispatch("877230788", new Object[]{this});
                return;
            }
            try {
                HashMap mapG = kotlin.collections.i0.g(new Pair[]{new Pair("scene", "fusionBar"), new Pair("hostPage", "pdp"), new Pair("style", "large")});
                IShopCartService serviceInstance2 = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
                if (serviceInstance2 != null) {
                    Context context = this.b;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    serviceInstance2.setAddonProgress(context, mapG, InstrumentAPI.support(iSurgeon3, "-435774146") ? (BottomBarView$fusionCallback$2.a) iSurgeon3.surgeon$dispatch("-435774146", new Object[]{this}) : (BottomBarView$fusionCallback$2.a) this.M0.getValue());
                    lVar = kotlin.l.a;
                }
                obj2 = Result.constructor-impl(lVar);
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(kotlin.g.a(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj2);
            if (th3 != null) {
                th3.printStackTrace();
            }
        }
    }

    public final void x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-173581728")) {
            iSurgeon.surgeon$dispatch("-173581728", new Object[]{this});
        } else {
            q.a.a(this.M);
        }
    }

    @Nullable
    public final kv1.a<kotlin.l> y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-293587680") ? (kv1.a) iSurgeon.surgeon$dispatch("-293587680", new Object[]{this}) : this.t0;
    }

    @NotNull
    public final w z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-315856884") ? (w) iSurgeon.surgeon$dispatch("-315856884", new Object[]{this}) : this.G0;
    }
}
