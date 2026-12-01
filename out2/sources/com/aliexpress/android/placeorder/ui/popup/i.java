package com.aliexpress.android.placeorder.ui.popup;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.ui.floors.productitem.ProductListDialogFragment;
import com.aliexpress.android.placeorder.ui.half.SemiSummaryPageFragment;
import com.aliexpress.android.placeorder.ui.popup.code_popup.CouponCodeDialogV3Fragment;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements Nav.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public Lambda a;
    public int b = R.id.content;

    @NotNull
    public final LinkedHashMap c = new LinkedHashMap();

    @NotNull
    public final LinkedHashMap d;

    @NotNull
    public final LinkedHashMap e;

    public i() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.d = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.e = linkedHashMap2;
        d(OrderProductListFloatFragment.class, "https://m.aliexpress.com/app/placeorder/popup/product/simpleProductList.html");
        d(ShipFeeDialogFragment.class, "https://m.aliexpress.com/app/placeorder/popup/shippingfee.html");
        d(AmountSummaryDialogFragment.class, "https://m.aliexpress.com/app/placeorder/popup/fee.html");
        d(HtmlDialogFragment.class, "https://m.aliexpress.com/app/placeorder/popup/richtext.html");
        d(UsTaxDialogFragment.class, "https://m.aliexpress.com/app/placeorder/popup/tax_us.html");
        d(AllDiscountsH5Fragment.class, "https://m.aliexpress.com/p/trade/alldiscount.html");
        d(AllDiscountsH5Fragment.class, "https://pre-fn.aliexpress.com/p/trade/alldiscount.html");
        d(AllDiscountsH5Fragment.class, "https://m.aliexpress.com/p/trade/alldiscount.html?isSec=true");
        d(AllDiscountsH5Fragment.class, "https://pre-fn.aliexpress.com/p/trade/alldiscount.html?isSec=true");
        d(AllDiscountsH5Fragment.class, "https://www.aliexpress.com/p/trade/alldiscount.html?showCoin=true");
        d(CouponCodeDialogV3Fragment.class, "https://m.aliexpress.com/app/placeorder/popup/promocode_v3.html");
        d(FeeDialogV2Fragment.class, "https://m.aliexpress.com/app/placeorder/popup/shippingfee_v2.html");
        d(TotalShippingH5Fragment.class, "https://m.aliexpress.com/p/trade/alldiscount.html?from=shipping");
        d(AHEPageDialogFragment.class, "https://m.aliexpress.com/trade/bottom_sheet/ahe.html");
        d(ProductListDialogFragment.class, "https://m.aliexpress.com/app/placeorder/popup/product/groupDetail.html");
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1519228873")) {
            iSurgeon.surgeon$dispatch("1519228873", new Object[]{this, "/p/trade/timeSelect.html", PickupTimeH5Fragment.class});
        } else {
            linkedHashMap.put("/p/trade/timeSelect.html", PickupTimeH5Fragment.class);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-681740950")) {
            iSurgeon2.surgeon$dispatch("-681740950", new Object[]{this, "https://m.aliexpress.com/app/placeorder/app/summary_page.html", SemiSummaryPageFragment.class});
        } else {
            linkedHashMap2.put("https://m.aliexpress.com/app/placeorder/app/summary_page.html", SemiSummaryPageFragment.class);
        }
    }

    public final com.aliexpress.android.placeorder.viewmodel.g a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "959431737")) {
            return (com.aliexpress.android.placeorder.viewmodel.g) iSurgeon.surgeon$dispatch("959431737", new Object[]{this});
        }
        Lambda lambda = this.a;
        if (lambda != null) {
            return (com.aliexpress.android.placeorder.viewmodel.g) lambda.invoke();
        }
        return null;
    }

    public final void b(Context context, Bundle bundle, String str, Class<? extends POBaseDialogFragment> cls) {
        POBaseDialogFragment pOBaseDialogFragmentNewInstance;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1289349280")) {
            iSurgeon.surgeon$dispatch("-1289349280", new Object[]{this, context, bundle, str, cls});
            return;
        }
        if (context instanceof FragmentActivity) {
            if ((cls == null && (cls = (Class) this.c.get(str)) == null) || (pOBaseDialogFragmentNewInstance = cls.newInstance()) == null) {
                return;
            }
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            kotlin.jvm.internal.i.e(supportFragmentManager, "context.supportFragmentManager");
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
            Fragment fragmentB = supportFragmentManager.B("AERPOPopupFragTag".concat(str));
            if (fragmentB != null) {
                bVar.i(fragmentB);
                bVar.o(false);
            }
            pOBaseDialogFragmentNewInstance.setArguments(bundle);
            com.aliexpress.android.placeorder.viewmodel.g gVarA = a();
            if (gVarA != null) {
                pOBaseDialogFragmentNewInstance.G2(gVarA);
            }
            try {
                pOBaseDialogFragmentNewInstance.show(supportFragmentManager, "AERPOPopupFragTag".concat(str));
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public final void c(Context context, Bundle bundle, String str) {
        Class cls;
        h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524402156")) {
            iSurgeon.surgeon$dispatch("1524402156", new Object[]{this, context, bundle, str});
            return;
        }
        if (!(context instanceof FragmentActivity) || (cls = (Class) this.e.get(str)) == null || (hVar = (h) cls.newInstance()) == null) {
            return;
        }
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        kotlin.jvm.internal.i.e(supportFragmentManager, "context.supportFragmentManager");
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
        Fragment fragmentB = supportFragmentManager.B("AERPOPopupFragTag".concat(str));
        if (fragmentB != null) {
            bVar.i(fragmentB);
            bVar.o(false);
        }
        hVar.setArguments(bundle);
        com.aliexpress.android.placeorder.viewmodel.g gVarA = a();
        if (gVarA != null) {
            hVar.F2(gVarA);
        }
        try {
            androidx.fragment.app.b bVar2 = new androidx.fragment.app.b(supportFragmentManager);
            bVar2.g(this.b, hVar, (String) null, 1);
            bVar2.d("FRAGMENT_HALF_SCREEN_TAG");
            bVar2.o(true);
            Result.constructor-impl(bVar2);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void d(@NotNull Class cls, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1947347015")) {
            iSurgeon.surgeon$dispatch("1947347015", new Object[]{this, str, cls});
        } else {
            this.c.put(str, cls);
        }
    }

    public final void e(@Nullable kv1.a<? extends com.aliexpress.android.placeorder.viewmodel.g> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1721105444")) {
            iSurgeon.surgeon$dispatch("1721105444", new Object[]{this, aVar});
        } else {
            this.a = (Lambda) aVar;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1707531229")) {
            iSurgeon.surgeon$dispatch("-1707531229", new Object[]{this, 2131365445});
        } else {
            this.b = 2131365445;
        }
    }

    public final boolean hook(@Nullable Context context, @Nullable Intent intent) {
        d80.h hVarA;
        Class<? extends POBaseDialogFragment> cls;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-936417135")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-936417135", new Object[]{this, context, intent})).booleanValue();
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarA = a();
        if (gVarA == null || (hVarA = gVarA.a()) == null || !hVarA.z()) {
            return false;
        }
        if (intent != null) {
            try {
                String dataString = intent.getDataString();
                if (dataString == null) {
                    dataString = InitSecurityBridge.BLANK_STRING;
                }
                if (this.c.containsKey(dataString)) {
                    b(context, intent.getExtras(), dataString, null);
                    return false;
                }
                if (this.e.containsKey(dataString)) {
                    c(context, intent.getExtras(), dataString);
                    return false;
                }
                String path = Uri.parse(dataString).getPath();
                if (path != null && !w.E(path) && (cls = (Class) this.d.get(path)) != null) {
                    b(context, intent.getExtras(), dataString, cls);
                    return false;
                }
                Result.constructor-impl(kotlin.l.a);
                return true;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return true;
    }
}
