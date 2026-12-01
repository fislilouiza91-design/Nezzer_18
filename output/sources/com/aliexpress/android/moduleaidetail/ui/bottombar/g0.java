package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.types.bottombar.ButtonType;
import com.google.firebase.analytics.FirebaseAnalytics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g0 f21151a = new g0();

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21152a;

        static {
            int[] iArr = new int[ButtonType.values().length];
            iArr[ButtonType.AddToCart.ordinal()] = 1;
            iArr[ButtonType.BuyNow.ordinal()] = 2;
            iArr[ButtonType.Store.ordinal()] = 3;
            iArr[ButtonType.Cart.ordinal()] = 4;
            iArr[ButtonType.Message.ordinal()] = 5;
            iArr[ButtonType.WishList.ordinal()] = 6;
            iArr[ButtonType.GroupBuyNow.ordinal()] = 7;
            iArr[ButtonType.GroupBuyShare.ordinal()] = 8;
            iArr[ButtonType.AddToCartMulti.ordinal()] = 9;
            iArr[ButtonType.FindSimilar.ordinal()] = 10;
            iArr[ButtonType.SkipPage.ordinal()] = 11;
            iArr[ButtonType.RemindMe.ordinal()] = 12;
            f21152a = iArr;
        }
    }

    @Nullable
    public final String a(@NotNull ButtonType type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1236311096")) {
            return (String) iSurgeon.surgeon$dispatch("1236311096", new Object[]{this, type});
        }
        kotlin.jvm.internal.i.f(type, "type");
        switch (a.f21152a[type.ordinal()]) {
            case 1:
                return "BDG_BottomBar_AddToCart_Click";
            case 2:
                return "BDG_BottomBar_BuyNow_Click";
            case 3:
                return "BDG_BottomBar_Store_Click";
            case 4:
                return "Bottom_Cart_Btn_Click";
            case 5:
                return "BDG_BottomBar_Message_Click";
            case 6:
                return "BDG_BottomBar_WishList_Btn_Click";
            case 7:
                return "BDG_BottomBar_groupbuy_Click";
            case 8:
                return "BDG_BottomBar_share_Click";
            case 9:
                return "BDG_BottomBar_Ladder_Click";
            case 10:
                return "Page_Detail_Button_BDG_findsimilar_Btn_Click";
            case 11:
                return "BDG_BottomBar_skipPage_Click";
            case 12:
                return "BDG_BottomBar_RemindMe_Click";
            default:
                return null;
        }
    }

    @NotNull
    public final String b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1923412963") ? (String) iSurgeon.surgeon$dispatch("1923412963", new Object[]{this, str}) : "a1z65.detail.bottombar.".concat(str);
    }

    @Nullable
    public final String c(@NotNull ButtonType type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1738655559")) {
            return (String) iSurgeon.surgeon$dispatch("1738655559", new Object[]{this, type});
        }
        kotlin.jvm.internal.i.f(type, "type");
        switch (a.f21152a[type.ordinal()]) {
            case 1:
                return "addtocart";
            case 2:
                return "buynow";
            case 3:
                return "store";
            case 4:
                return "cart_entry";
            case 5:
                return "messages";
            case 6:
                return kg0.a.PREFIX_WISHLIST;
            case 7:
                return "groupbuy";
            case 8:
                return FirebaseAnalytics.Event.SHARE;
            case 9:
                return "duojian";
            case 10:
                return "findsimilar";
            case 11:
                return "skippage";
            case 12:
                return "remindme";
            default:
                return null;
        }
    }

    @Nullable
    public final String d(@NotNull ButtonType buttonType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1472661845")) {
            return (String) iSurgeon.surgeon$dispatch("-1472661845", new Object[]{this, buttonType});
        }
        switch (a.f21152a[buttonType.ordinal()]) {
            case 1:
                return "Page_Detail_BDG_BottomBar_AddToCart_Exposure";
            case 2:
                return "Page_Detail_BDG_BottomBar_BuyNow_Exposure";
            case 3:
                return "Page_Detail_BDG_BottomBar_Store_Btn_Exposure";
            case 4:
                return "Page_Detail_BDG_BottomBar_Cart_Btn_Exposure";
            case 5:
                return "Page_Detail_BDG_BottomBar_Message_Btn_Exposure";
            case 6:
                return "Page_Detail_BDG_BottomBar_WishList_Btn_Exposure";
            case 7:
                return "Page_Detail_BDG_BottomBar_groupbuy_Exposure";
            case 8:
                return "Page_Detail_BDG_BottomBar_share_Exposure";
            case 9:
                return "Page_Detail_BDG_BottomBar_Ladder_Exposure";
            case 10:
                return "Page_Detail_BDG_findsimilar_Btn_show";
            case 11:
                return "Page_Detail_BDG_BottomBar_skipPage_Exposure";
            default:
                return null;
        }
    }

    @Nullable
    public final String e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1820671733")) {
            return (String) iSurgeon.surgeon$dispatch("1820671733", new Object[]{this, str});
        }
        if (str.equals("Page_Detail_BDG_BottomBar_AddToCart_Exposure")) {
            return "addtocart";
        }
        if (str.equals("Page_Detail_BDG_BottomBar_BuyNow_Exposure")) {
            return "buynow";
        }
        if (str.equals("Page_Detail_BDG_BottomBar_Store_Btn_Exposure")) {
            return "store";
        }
        if (str.equals("Page_Detail_BDG_BottomBar_Cart_Btn_Exposure")) {
            return "cart_entry";
        }
        if (str.equals("Page_Detail_BDG_BottomBar_Message_Btn_Exposure")) {
            return "message";
        }
        if (str.equals("Page_Detail_BDG_BottomBar_WishList_Btn_Exposure")) {
            return kg0.a.PREFIX_WISHLIST;
        }
        if (str.equals("Page_Detail_BDG_BottomBar_Ladder_Exposure")) {
            return "duojian";
        }
        if (str.equals("Page_Detail_BDG_BottomBar_solobuy_Exposure")) {
            return "solobuy";
        }
        if (str.equals("Page_Detail_BDG_BottomBar_groupbuy_Exposure")) {
            return "groupbuy";
        }
        if (str.equals("Page_Detail_BDG_BottomBar_share_Exposure")) {
            return FirebaseAnalytics.Event.SHARE;
        }
        if (str.equals("Page_Detail_BDG_findsimilar_Btn_show")) {
            return "findsimilar";
        }
        if (str.equals("Page_Detail_BDG_BottomBar_skipPage_Exposure")) {
            return "skippage";
        }
        return null;
    }
}
