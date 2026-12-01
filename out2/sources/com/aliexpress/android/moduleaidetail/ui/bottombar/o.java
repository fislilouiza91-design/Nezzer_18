package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.R;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.common.apibase.exception.AeNeedLoginException;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.module.shopcart.service.pojo.AddToShopcartResult;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.home.WalletHomeActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIDetailBottomBarHelper$addCartResultHandler$1 a;

    @NotNull
    public final Handler b = new Handler(Looper.getMainLooper());

    @Nullable
    public m c;

    public o(@NotNull AIDetailBottomBarHelper$addCartResultHandler$1 aIDetailBottomBarHelper$addCartResultHandler$1) {
        this.a = aIDetailBottomBarHelper$addCartResultHandler$1;
    }

    public static void a(AlertDialog alertDialog) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1106674216")) {
            iSurgeon.surgeon$dispatch("-1106674216", new Object[]{alertDialog});
            return;
        }
        try {
            alertDialog.dismiss();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void b(o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1667791937")) {
            iSurgeon.surgeon$dispatch("1667791937", new Object[]{oVar});
        } else {
            kotlin.jvm.internal.i.f(oVar, "this$0");
            oVar.a.o();
        }
    }

    public static void c(LinkedHashMap linkedHashMap, Activity activity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2017877124")) {
            iSurgeon.surgeon$dispatch("2017877124", new Object[]{linkedHashMap, activity, view});
        } else {
            ke.i.E("Page_Detail", "Page_Detail_BDG_jiagoutoast_Btn_Click", "a1z65.detail.jiagoutoast.0", linkedHashMap);
            Nav.d(activity).z("https://m.aliexpress.com/shopcart/detail.htm");
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-856583758")) {
            iSurgeon.surgeon$dispatch("-856583758", new Object[]{this});
            return;
        }
        m mVar = this.c;
        if (mVar != null) {
            this.b.removeCallbacks(mVar);
        }
        this.c = null;
    }

    public final void e(@Nullable com.alibaba.arch.i<? extends AddToShopcartResult> iVar) {
        Object obj;
        kotlin.l lVar;
        String str;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-426745043")) {
            iSurgeon.surgeon$dispatch("-426745043", new Object[]{this, iVar});
            return;
        }
        if (iVar == null) {
            return;
        }
        com.alibaba.arch.h hVar = com.alibaba.arch.h.e;
        com.alibaba.arch.h hVar2 = iVar.a;
        if (kotlin.jvm.internal.i.a(hVar2, hVar)) {
            m mVar = this.c;
            Handler handler = this.b;
            if (mVar != null) {
                handler.removeCallbacks(mVar);
            }
            m mVar2 = new m(this, 0);
            this.c = mVar2;
            handler.postDelayed(mVar2, 300L);
            return;
        }
        boolean zA = kotlin.jvm.internal.i.a(hVar2, com.alibaba.arch.h.d);
        AIDetailBottomBarHelper$addCartResultHandler$1 aIDetailBottomBarHelper$addCartResultHandler$1 = this.a;
        if (!zA || (obj = iVar.b) == null) {
            if (hVar2.a()) {
                d();
                aIDetailBottomBarHelper$addCartResultHandler$1.l();
                Object obj2 = hVar2.c;
                if (obj2 instanceof AeNeedLoginException) {
                    aIDetailBottomBarHelper$addCartResultHandler$1.m();
                    return;
                } else {
                    if (obj2 instanceof AkException) {
                        yg0.b.a("shopcart", "AddCartResultHandler", (Exception) obj2);
                        aIDetailBottomBarHelper$addCartResultHandler$1.n((AkException) obj2);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        d();
        aIDetailBottomBarHelper$addCartResultHandler$1.l();
        AddToShopcartResult addToShopcartResult = (AddToShopcartResult) obj;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1287103018")) {
            iSurgeon2.surgeon$dispatch("-1287103018", new Object[]{this, addToShopcartResult});
            return;
        }
        if (addToShopcartResult.isSuccess || !((str = addToShopcartResult.cartId) == null || str.length() == 0)) {
            try {
                if (addToShopcartResult.count > 0) {
                    aIDetailBottomBarHelper$addCartResultHandler$1.i(addToShopcartResult);
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            JSONObject jSONObject = addToShopcartResult.fusionResult;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1754274894")) {
                iSurgeon3.surgeon$dispatch("-1754274894", new Object[]{this, jSONObject});
            } else if (jSONObject != null && !aIDetailBottomBarHelper$addCartResultHandler$1.h()) {
                try {
                    IShopCartService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
                    if (serviceInstance != null) {
                        serviceInstance.popAddOnLayer(jSONObject);
                        lVar = kotlin.l.a;
                    } else {
                        lVar = null;
                    }
                    Result.constructor-impl(lVar);
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
            }
            AddToShopcartResult.AcquireCoinResult acquireCoinResult = addToShopcartResult.acquireCoinResult;
            if (acquireCoinResult != null && acquireCoinResult.turnOffCoinMark) {
                aIDetailBottomBarHelper$addCartResultHandler$1.k();
            }
            yg0.a.a(aIDetailBottomBarHelper$addCartResultHandler$1.e(), "add_shopcart_success");
            try {
                EventCenter.b().d(EventBean.build(EventType.build("ShopCartEvent", 101)));
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th3) {
                Result.constructor-impl(kotlin.g.a(th3));
            }
            if (aIDetailBottomBarHelper$addCartResultHandler$1.p()) {
                Activity activityE = aIDetailBottomBarHelper$addCartResultHandler$1.e();
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1099792349")) {
                    iSurgeon4.surgeon$dispatch("1099792349", new Object[]{this, activityE, addToShopcartResult});
                } else if (activityE != null) {
                    try {
                        Map<String, String> mapF = aIDetailBottomBarHelper$addCartResultHandler$1.f();
                        LinkedHashMap linkedHashMapS = mapF != null ? kotlin.collections.i0.s(mapF) : null;
                        ke.i.e("Page_Detail", "Page_Detail_BDG_jiagoutoast_Btn_Exposure", "a1z65.detail.jiagoutoast.0", linkedHashMapS);
                        AlertDialog.Builder builder = new AlertDialog.Builder(activityE);
                        View viewInflate = LayoutInflater.from(activityE).inflate(2131560458, (ViewGroup) null);
                        AppCompatTextView appCompatTextViewFindViewById = viewInflate.findViewById(2131368062);
                        if (appCompatTextViewFindViewById != null) {
                            String string = addToShopcartResult.describe;
                            if (string == null) {
                                string = activityE.getString(2131888860);
                            }
                            appCompatTextViewFindViewById.setText(string);
                        }
                        AppCompatTextView appCompatTextViewFindViewById2 = viewInflate.findViewById(2131367167);
                        if (appCompatTextViewFindViewById2 != null) {
                            appCompatTextViewFindViewById2.setText(activityE.getString(2131888859));
                        }
                        View viewFindViewById = viewInflate.findViewById(2131367167);
                        if (viewFindViewById != null) {
                            viewFindViewById.setOnClickListener(new com.alibaba.aliexpress.featuremanager.v(linkedHashMapS, activityE, 1));
                        }
                        builder.setView(viewInflate);
                        final AlertDialog alertDialogShow = builder.show();
                        Window window = alertDialogShow.getWindow();
                        if (window != null) {
                            window.setDimAmount(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                        }
                        Window window2 = alertDialogShow.getWindow();
                        if (window2 != null) {
                            window2.setBackgroundDrawableResource(R.color.transparent);
                        }
                        try {
                            Result.constructor-impl(Boolean.valueOf(viewInflate.postDelayed(new Runnable() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.n
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i) {
                                        case 0:
                                            o.a(alertDialogShow);
                                            break;
                                        case 1:
                                            WalletHomeActivity.n(alertDialogShow);
                                            break;
                                        default:
                                            vl0.a.V2(alertDialogShow);
                                            break;
                                    }
                                }
                            }, OrderTotalData.PriceReminder.DEFAULT_DURATION_MS)));
                        } catch (Throwable th4) {
                            Result.constructor-impl(kotlin.g.a(th4));
                        }
                        Result.constructor-impl(alertDialogShow);
                    } catch (Throwable th5) {
                        Result.constructor-impl(kotlin.g.a(th5));
                    }
                }
            }
            if (aIDetailBottomBarHelper$addCartResultHandler$1.g()) {
                aIDetailBottomBarHelper$addCartResultHandler$1.j();
            }
        }
    }
}
