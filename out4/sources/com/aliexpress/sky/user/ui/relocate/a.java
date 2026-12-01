package com.aliexpress.sky.user.ui.relocate;

import a71.f;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import b61.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.ui.relocate.CountryConfirmBottomDialog;
import com.aliexpress.sky.user.util.c0;
import dm.j;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    public static void a(Context context, FragmentManager fragmentManager, ri.a aVar, String str, CountryConfirmBottomDialog.b bVar, BusinessResult businessResult) {
        boolean z;
        CheckIPResultPojo.CountryCheckInfo countryCheckInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1647230939")) {
            iSurgeon.surgeon$dispatch("-1647230939", new Object[]{context, fragmentManager, aVar, str, bVar, businessResult});
            return;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if (fragmentManager.I || fragmentManager.M() || !z) {
            return;
        }
        try {
            aVar.dismiss();
        } catch (Exception e) {
            j.a("checkIPCountryError", e);
        }
        Object data = businessResult != null ? businessResult.getData() : null;
        CheckIPResultPojo checkIPResultPojo = data instanceof CheckIPResultPojo ? (CheckIPResultPojo) data : null;
        a aVar2 = a;
        if (checkIPResultPojo == null || checkIPResultPojo.code != 310 || (countryCheckInfo = checkIPResultPojo.returnObject) == null) {
            bVar.a(aVar2.c(str, checkIPResultPojo != null ? checkIPResultPojo.returnObject : null, true, context));
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "622394768")) {
            iSurgeon2.surgeon$dispatch("622394768", new Object[]{aVar2, context, fragmentManager, countryCheckInfo, str, bVar});
            return;
        }
        if (!aVar2.d(context, countryCheckInfo.ipCountry) && !i.a(countryCheckInfo.ipCountry, "CN")) {
            bVar.a(aVar2.c(str, countryCheckInfo, true, context));
            c0.f("country_not_match", i0.k(new Pair[]{new Pair("ipCountry", countryCheckInfo.ipCountry), new Pair("regionCountry", str)}));
            return;
        }
        try {
            CountryConfirmBottomDialog.b.b(countryCheckInfo, str, bVar).show(fragmentManager, "CountryConfirmBottomDialog");
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void b(@Nullable final Context context, @NotNull final FragmentManager fragmentManager, @NotNull final String str, @NotNull final CountryConfirmBottomDialog.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1601548949")) {
            iSurgeon.surgeon$dispatch("1601548949", new Object[]{this, context, fragmentManager, str, bVar});
            return;
        }
        if (context == null) {
            return;
        }
        f fVar = new f("mtop.aliexpress.account.register.checkIpAndCountry", "mtop.aliexpress.account.register.checkIpAndCountry", "1.0", "POST");
        fVar.putRequest("registerCountry", str);
        fVar.putRequest("locale", Env.findLocale());
        final ri.a aVar = new ri.a(context, "");
        aVar.show();
        fVar.asyncRequest(new b() { // from class: a71.a
            public final void onBusinessResult(BusinessResult businessResult) {
                String str2 = str;
                CountryConfirmBottomDialog.b bVar2 = bVar;
                com.aliexpress.sky.user.ui.relocate.a.a(context, fragmentManager, aVar, str2, bVar2, businessResult);
            }
        });
    }

    @NotNull
    public final String c(@NotNull String str, @Nullable CheckIPResultPojo.CountryCheckInfo countryCheckInfo, boolean z, @Nullable Context context) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440469632")) {
            return (String) iSurgeon.surgeon$dispatch("440469632", new Object[]{this, str, countryCheckInfo, Boolean.valueOf(z), context});
        }
        return (countryCheckInfo == null || z || !d(context, countryCheckInfo.ipCountry) || (str2 = countryCheckInfo.ipCountry) == null) ? str : str2;
    }

    public final boolean d(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-529145496")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-529145496", new Object[]{this, str, context})).booleanValue();
        }
        String strN = e.q().n(context, str);
        return strN != null && (w.E(strN) ^ true);
    }
}
