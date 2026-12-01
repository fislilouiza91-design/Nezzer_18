package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.shopcart.service.pojo.AddOnDataBean;
import com.taobao.orange.OrangeConfig;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final SimpleDateFormat b = new SimpleDateFormat("yyyyMMdd", Locale.US);

    @NotNull
    public final AddOnDataBean a() {
        String strN;
        List listM;
        Object obj;
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "104582143")) {
            return (AddOnDataBean) iSurgeon.surgeon$dispatch("104582143", new Object[]{this});
        }
        String strB = b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "817395133")) {
            strN = (String) iSurgeon2.surgeon$dispatch("817395133", new Object[]{this});
        } else {
            strN = ib0.a.e(CartChoiceBarView.SP_SHOP_CART_FILE_NAME).n("cacheTime", b());
            kotlin.jvm.internal.i.e(strN, "getInstance(SP_FILE_NAME…CHE_TIME, currentDateStr)");
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-27062562")) {
            listM = (List) iSurgeon3.surgeon$dispatch("-27062562", new Object[]{this});
        } else {
            String strN2 = ib0.a.e(CartChoiceBarView.SP_SHOP_CART_FILE_NAME).n("blacklist", InitSecurityBridge.BLANK_STRING);
            kotlin.jvm.internal.i.e(strN2, "getInstance(SP_FILE_NAME…ng(SP_KEY_BLACK_LIST, \"\")");
            listM = kotlin.text.w.M(strN2, new String[]{":"}, 0, 6);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        int iIntValue2 = InstrumentAPI.support(iSurgeon4, "1861499844") ? ((Integer) iSurgeon4.surgeon$dispatch("1861499844", new Object[]{this})).intValue() : ib0.a.e(CartChoiceBarView.SP_SHOP_CART_FILE_NAME).f("pdpCount", 0);
        ISurgeon iSurgeon5 = $surgeonFlag;
        int iIntValue3 = InstrumentAPI.support(iSurgeon5, "-1408333755") ? ((Integer) iSurgeon5.surgeon$dispatch("-1408333755", new Object[]{this})).intValue() : ib0.a.e(CartChoiceBarView.SP_SHOP_CART_FILE_NAME).f("pdpChoiceCount", 0);
        ISurgeon iSurgeon6 = $surgeonFlag;
        int iIntValue4 = InstrumentAPI.support(iSurgeon6, "-1976391062") ? ((Integer) iSurgeon6.surgeon$dispatch("-1976391062", new Object[]{this})).intValue() : ib0.a.e(CartChoiceBarView.SP_SHOP_CART_FILE_NAME).f("cartCount", 0);
        ISurgeon iSurgeon7 = $surgeonFlag;
        AddOnDataBean.AddOnCacheData addOnCacheData = new AddOnDataBean.AddOnCacheData(strB, strN, listM, iIntValue2, iIntValue3, iIntValue4, Long.valueOf(InstrumentAPI.support(iSurgeon7, "1570136196") ? ((Long) iSurgeon7.surgeon$dispatch("1570136196", new Object[]{this})).longValue() : ib0.a.e(CartChoiceBarView.SP_SHOP_CART_FILE_NAME).i("sp_key_can_add_on", 0L)));
        ISurgeon iSurgeon8 = $surgeonFlag;
        boolean zBooleanValue = InstrumentAPI.support(iSurgeon8, "1646242072") ? ((Boolean) iSurgeon8.surgeon$dispatch("1646242072", new Object[]{this})).booleanValue() : "true".equalsIgnoreCase(OrangeConfig.getInstance().getConfig("ae_android_cart_config_2023", "readServiceCount", InitSecurityBridge.BLANK_STRING));
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "1972193324")) {
            iIntValue = ((Integer) iSurgeon9.surgeon$dispatch("1972193324", new Object[]{this})).intValue();
        } else {
            try {
                String config = OrangeConfig.getInstance().getConfig("ae_android_cart_config_2023", "maxCount", "1");
                kotlin.jvm.internal.i.e(config, "getInstance()\n          …g_2023\", \"maxCount\", \"1\")");
                obj = Result.constructor-impl(Integer.valueOf(Integer.parseInt(config)));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = 1;
            }
            iIntValue = ((Number) obj).intValue();
        }
        return new AddOnDataBean(addOnCacheData, new AddOnDataBean.AddOnConfig(zBooleanValue, iIntValue));
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-141361882")) {
            return (String) iSurgeon.surgeon$dispatch("-141361882", new Object[]{this});
        }
        String str = b.format(new Date());
        kotlin.jvm.internal.i.e(str, "dateFormat.format(Date())");
        return str;
    }
}
