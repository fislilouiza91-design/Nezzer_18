package com.aliexpress.component.countrypicker;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public boolean i;
        public String k;
        public int a = 0;
        public boolean j = true;
        public HashMap<String, String> l = null;
        public HashMap<String, String> m = null;
        public HashMap<String, String> n = null;

        public final Intent a(Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-185775692")) {
                return (Intent) iSurgeon.surgeon$dispatch("-185775692", new Object[]{this, context});
            }
            if (context == null || !(context instanceof Activity)) {
                return null;
            }
            Intent intent = new Intent(context, (Class<?>) ProvinceCitySelectActivity.class);
            CyPrCtPickerResult cyPrCtPickerResult = new CyPrCtPickerResult();
            cyPrCtPickerResult.countryId = this.c;
            cyPrCtPickerResult.countryName = this.d;
            cyPrCtPickerResult.provinceId = this.e;
            cyPrCtPickerResult.provinceName = this.f;
            cyPrCtPickerResult.isHasProvince = true;
            cyPrCtPickerResult.cityName = this.g;
            cyPrCtPickerResult.cityId = this.h;
            Bundle bundle = new Bundle();
            bundle.putParcelable("EXTRA_SHIPPING_ADDRESS_SELECT_RESULT", cyPrCtPickerResult);
            intent.putExtras(bundle);
            if (!TextUtils.isEmpty(null)) {
                intent.putExtra("EXTRA_SHIPPING_ADDRESS_TITLE", (String) null);
            }
            intent.putExtra("EXTRA_SHIPPING_ADDRESS_IS_USE_SERVER", true);
            intent.putExtra("EXTRA_SHIPPING_ADDRESS_IS_USE_LOCAL_ADDRESS", this.i);
            intent.putExtra("EXTRA_SHIPPING_ADDRESS_NAV_INDEX", this.a);
            intent.putExtra("EXTRA_SHIPPING_ADDRESS_TARGET_LANGUAGE", this.b);
            intent.putExtra("EXTRA_SHIPPING_ADDRESS_IS_AUTO_SAVE_COUNTRY", this.j);
            if (!TextUtils.isEmpty(this.k)) {
                intent.putExtra(ProvinceCitySelectActivity.EXTRA_SHIPPING_ADDRESS_REQ_SOURCE, this.k);
            }
            HashMap<String, String> map = this.l;
            if (map != null && !map.isEmpty()) {
                intent.putExtra(ProvinceCitySelectActivity.EXTRA_SHIPPING_ADDRESS_PAGE_EXTRA_STATIS, this.l);
            }
            HashMap<String, String> map2 = this.m;
            if (map2 != null && !map2.isEmpty()) {
                intent.putExtra(ProvinceCitySelectActivity.EXTRA_SHIPPING_ADDRESS_CLICK_EXTRA_STATIS, this.m);
            }
            HashMap<String, String> map3 = this.n;
            if (map3 != null && !map3.isEmpty()) {
                intent.putExtra(ProvinceCitySelectActivity.EXTRA_SHIPPING_ADDRESS_CUSTOM_EVENT_EXTRA_STATIS, this.n);
            }
            return intent;
        }

        public final void b(HashMap<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "525545913")) {
                iSurgeon.surgeon$dispatch("525545913", new Object[]{this, map});
            } else {
                this.m = map;
            }
        }

        public final void c(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1214535146")) {
                iSurgeon.surgeon$dispatch("1214535146", new Object[]{this, str});
            } else {
                this.g = str;
            }
        }

        public final void d(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1973708492")) {
                iSurgeon.surgeon$dispatch("-1973708492", new Object[]{this, str, str2});
            } else {
                this.g = str;
                this.h = str2;
            }
        }

        public final void e(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1218261251")) {
                iSurgeon.surgeon$dispatch("-1218261251", new Object[]{this, str, str2});
            } else {
                this.c = str;
                this.d = str2;
            }
        }

        public final void f(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-815474481")) {
                iSurgeon.surgeon$dispatch("-815474481", new Object[]{this, str, str2});
            } else {
                this.e = str;
                this.f = str2;
            }
        }

        public final void g(HashMap<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2005303096")) {
                iSurgeon.surgeon$dispatch("2005303096", new Object[]{this, map});
            } else {
                this.n = map;
            }
        }

        public final void h() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-785554160")) {
                iSurgeon.surgeon$dispatch("-785554160", new Object[]{this, Boolean.FALSE});
            } else {
                this.j = false;
            }
        }

        public final void i() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1940097723")) {
                iSurgeon.surgeon$dispatch("1940097723", new Object[]{this});
            } else {
                this.a = 1;
            }
        }

        public final void j() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2070623830")) {
                iSurgeon.surgeon$dispatch("2070623830", new Object[]{this});
            } else {
                this.a = 0;
            }
        }

        public final void k(HashMap<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2048467436")) {
                iSurgeon.surgeon$dispatch("-2048467436", new Object[]{this, map});
            } else {
                this.l = map;
            }
        }

        public final void l(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2145717003")) {
                iSurgeon.surgeon$dispatch("-2145717003", new Object[]{this, str});
            } else {
                this.k = str;
            }
        }

        public final void m(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "147205959")) {
                iSurgeon.surgeon$dispatch("147205959", new Object[]{this, str});
            } else {
                this.b = str;
            }
        }

        public final void n() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2011259616")) {
                iSurgeon.surgeon$dispatch("2011259616", new Object[]{this, Boolean.TRUE});
            } else {
                this.i = true;
            }
        }
    }

    public static CyPrCtPickerResult a(Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "938208337")) {
            return (CyPrCtPickerResult) iSurgeon.surgeon$dispatch("938208337", new Object[]{intent});
        }
        if (intent == null || intent.getExtras() == null) {
            return null;
        }
        return (CyPrCtPickerResult) intent.getExtras().getParcelable("EXTRA_SHIPPING_ADDRESS_SELECT_RESULT");
    }
}
