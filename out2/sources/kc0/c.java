package kc0;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2Params;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.component.countrypickerv2.ShippingAddressSelectV2Activity;
import com.aliexpress.component.countrypickerv3.HalfScreenAddressCountrySelectActivity;
import com.aliexpress.module.shippingaddress.view.ZipRegionSelectProxyActivity;
import java.util.HashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final c a = new c();

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final CyPrCtPickerV2Params.a a(@NotNull FragmentActivity fragmentActivity, @Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1739496716")) {
            return (CyPrCtPickerV2Params.a) iSurgeon.surgeon$dispatch("-1739496716", new Object[]{fragmentActivity, map});
        }
        i.g(fragmentActivity, "activity");
        CyPrCtPickerV2Params.a aVarC = new CyPrCtPickerV2Params.a().v(fragmentActivity.getString(2131890775)).j(true).r(true).s(fragmentActivity.getString(2131890773)).o("US").q(true).c();
        tg0.i iVarE = tg0.i.e();
        i.b(iVarE, "LanguageManager.getInstance()");
        return aVarC.u(iVarE.getAppLanguage()).p().h(map);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent b(@NotNull Activity activity, @NotNull CyPrCtPickerV2Params cyPrCtPickerV2Params, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "877543874")) {
            return (Intent) iSurgeon.surgeon$dispatch("877543874", new Object[]{activity, cyPrCtPickerV2Params, str});
        }
        i.g(activity, "context");
        i.g(cyPrCtPickerV2Params, "params");
        Intent intent = new Intent(activity, (Class<?>) HalfScreenAddressCountrySelectActivity.class);
        intent.putExtra(ShippingAddressSelectV2Activity.INSTANCE.a(), cyPrCtPickerV2Params);
        intent.putExtra("ARG_TYPE", str);
        intent.putExtra("ARG_SHOW_SEARCH_BAR", cyPrCtPickerV2Params.getShowSearch());
        intent.putExtra("ARG_AUTO_FINISH_LEVEL", cyPrCtPickerV2Params.getAutoFinishLevel());
        String title = cyPrCtPickerV2Params.getTitle();
        if (title != null) {
            intent.putExtra("ARG_TITLE", title);
        }
        return intent;
    }

    @JvmStatic
    @JvmOverloads
    public static final void d(@NotNull ZipRegionSelectProxyActivity zipRegionSelectProxyActivity, @Nullable HashMap map) {
        CyPrCtPickerV2Params.a aVarH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1725133193")) {
            iSurgeon.surgeon$dispatch("1725133193", new Object[]{zipRegionSelectProxyActivity, 40450, map});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1677707714") ? ((Boolean) iSurgeon2.surgeon$dispatch("1677707714", new Object[]{a})).booleanValue() : Log.isLoggable("zippicker_fs", 2)) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "828656045")) {
                iSurgeon3.surgeon$dispatch("828656045", new Object[]{zipRegionSelectProxyActivity, 40450, map});
                return;
            } else {
                zipRegionSelectProxyActivity.startActivityForResult(b(zipRegionSelectProxyActivity, a(zipRegionSelectProxyActivity, map).a(), "RegionSelectWithSearch"), 40450);
                return;
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1129765272")) {
            aVarH = (CyPrCtPickerV2Params.a) iSurgeon4.surgeon$dispatch("1129765272", new Object[]{zipRegionSelectProxyActivity, map});
        } else {
            CyPrCtPickerV2Params.a aVarC = new CyPrCtPickerV2Params.a().v(zipRegionSelectProxyActivity.getString(2131890776)).j(false).o("US").q(true).c();
            tg0.i iVarE = tg0.i.e();
            i.b(iVarE, "LanguageManager.getInstance()");
            aVarH = aVarC.u(iVarE.getAppLanguage()).t(zipRegionSelectProxyActivity.getString(2131890774)).f(zipRegionSelectProxyActivity.getString(2131890772)).p().h(map);
        }
        zipRegionSelectProxyActivity.startActivityForResult(b(zipRegionSelectProxyActivity, aVarH.a(), "RegionSelectWithSearch"), 40450);
    }

    @NotNull
    public final Intent c(@NotNull CyPrCtPickerV2ResultParams cyPrCtPickerV2ResultParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2129438122")) {
            return (Intent) iSurgeon.surgeon$dispatch("-2129438122", new Object[]{this, cyPrCtPickerV2ResultParams});
        }
        i.g(cyPrCtPickerV2ResultParams, "params");
        Intent intent = new Intent();
        intent.putExtra("EXTRA_SHIPPING_ADDRESS_SELECT_RESULT", cyPrCtPickerV2ResultParams);
        return intent;
    }

    @Nullable
    public final CyPrCtPickerV2ResultParams e(@NotNull Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-745692942")) {
            return (CyPrCtPickerV2ResultParams) iSurgeon.surgeon$dispatch("-745692942", new Object[]{this, intent});
        }
        i.g(intent, "intent");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            return (CyPrCtPickerV2ResultParams) extras.getSerializable("EXTRA_SHIPPING_ADDRESS_SELECT_RESULT");
        }
        return null;
    }
}
