package com.aliexpress.component.countrypicker;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public String a;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;
        public boolean j;
        public int b = CyPrCtPickerResult.NAV_TO_COUNTRY;
        public boolean k = true;
        public ArrayList<String> l = null;

        public final Intent a(Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "398409930")) {
                return (Intent) iSurgeon.surgeon$dispatch("398409930", new Object[]{this, context});
            }
            if (context == null || !(context instanceof Activity)) {
                return null;
            }
            Intent intent = new Intent(context, (Class<?>) ShippingAddressSelectActivity.class);
            CyPrCtPickerResult cyPrCtPickerResult = new CyPrCtPickerResult();
            cyPrCtPickerResult.countryId = this.d;
            cyPrCtPickerResult.countryName = this.e;
            cyPrCtPickerResult.provinceId = this.f;
            cyPrCtPickerResult.provinceName = this.g;
            cyPrCtPickerResult.cityName = this.h;
            cyPrCtPickerResult.cityId = this.i;
            Bundle bundle = new Bundle();
            bundle.putParcelable("EXTRA_SHIPPING_ADDRESS_SELECT_RESULT", cyPrCtPickerResult);
            intent.putExtras(bundle);
            if (!TextUtils.isEmpty(this.a)) {
                intent.putExtra("EXTRA_SHIPPING_ADDRESS_TITLE", this.a);
            }
            intent.putExtra("EXTRA_SHIPPING_ADDRESS_IS_USE_SERVER", true);
            intent.putExtra("EXTRA_SHIPPING_ADDRESS_IS_USE_LOCAL_ADDRESS", this.j);
            intent.putExtra("EXTRA_SHIPPING_ADDRESS_NAV_INDEX", this.b);
            intent.putExtra("EXTRA_SHIPPING_ADDRESS_TARGET_LANGUAGE", this.c);
            intent.putExtra("EXTRA_SHIPPING_ADDRESS_IS_AUTO_SAVE_COUNTRY", this.k);
            ArrayList<String> arrayList = this.l;
            if (arrayList != null && arrayList.size() > 0) {
                intent.putStringArrayListExtra("EXTRA_SHIPPING_ADDRESS_CUSTOM_COUNTRY_CODE_LIST", this.l);
            }
            return intent;
        }

        public final void b(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1315186452")) {
                iSurgeon.surgeon$dispatch("1315186452", new Object[]{this, str});
            } else {
                this.h = str;
            }
        }

        public final void c(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2040712226")) {
                iSurgeon.surgeon$dispatch("-2040712226", new Object[]{this, str, str2});
            } else {
                this.h = str;
                this.i = str2;
            }
        }

        public final void d(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-166708205")) {
                iSurgeon.surgeon$dispatch("-166708205", new Object[]{this, str, str2});
            } else {
                this.d = str;
                this.e = str2;
            }
        }

        public final void e(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1717898873")) {
                iSurgeon.surgeon$dispatch("1717898873", new Object[]{this, str, str2});
            } else {
                this.f = str;
                this.g = str2;
            }
        }

        public final void f(ArrayList<String> arrayList) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "910204684")) {
                iSurgeon.surgeon$dispatch("910204684", new Object[]{this, arrayList});
            } else {
                this.l = arrayList;
            }
        }

        public final void g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1247499738")) {
                iSurgeon.surgeon$dispatch("-1247499738", new Object[]{this, Boolean.FALSE});
            } else {
                this.k = false;
            }
        }

        public final void h() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-600566555")) {
                iSurgeon.surgeon$dispatch("-600566555", new Object[]{this});
            } else {
                this.b = CyPrCtPickerResult.NAV_TO_CITY;
            }
        }

        public final void i() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1915242372")) {
                iSurgeon.surgeon$dispatch("1915242372", new Object[]{this});
            } else {
                this.b = CyPrCtPickerResult.NAV_TO_COUNTRY;
            }
        }

        public final void j() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1225352320")) {
                iSurgeon.surgeon$dispatch("-1225352320", new Object[]{this});
            } else {
                this.b = CyPrCtPickerResult.NAV_TO_PROVINCE;
            }
        }

        public final void k(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "763090397")) {
                iSurgeon.surgeon$dispatch("763090397", new Object[]{this, str});
            } else {
                this.c = str;
            }
        }

        public final void l(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "930143872")) {
                iSurgeon.surgeon$dispatch("930143872", new Object[]{this, str});
            } else {
                this.a = str;
            }
        }

        public final void m() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1166871178")) {
                iSurgeon.surgeon$dispatch("-1166871178", new Object[]{this, Boolean.TRUE});
            } else {
                this.j = true;
            }
        }
    }

    public static CyPrCtPickerResult a(Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1137387289")) {
            return (CyPrCtPickerResult) iSurgeon.surgeon$dispatch("-1137387289", new Object[]{intent});
        }
        if (intent == null || intent.getExtras() == null) {
            return null;
        }
        return (CyPrCtPickerResult) intent.getExtras().getParcelable("EXTRA_SHIPPING_ADDRESS_SELECT_RESULT");
    }
}
