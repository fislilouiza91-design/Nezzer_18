package kc0;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv3.HalfScreenAddressCountrySelectActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String a;
    public String b;
    public boolean c;

    @NonNull
    public final Intent a(@NonNull Context context) {
        Bundle bundle;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1845784533")) {
            return (Intent) iSurgeon.surgeon$dispatch("-1845784533", new Object[]{this, context});
        }
        Intent intent = new Intent(context, (Class<?>) HalfScreenAddressCountrySelectActivity.class);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2063062098")) {
            bundle = (Bundle) iSurgeon2.surgeon$dispatch("2063062098", new Object[]{this});
        } else {
            bundle = new Bundle();
            bundle.putString("ARG_TITLE", this.a);
            bundle.putString("ARG_TYPE", "CountrySelect");
            bundle.putString("ARG_CURRENT_COUNTRY", this.b);
            bundle.putBoolean("ARG_AUTO_SAVE_COUNTRY", this.c);
            bundle.putStringArrayList("ARG_CUSTOM_COUNTRY_CODE_LIST", null);
        }
        intent.putExtras(bundle);
        return intent;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-57540079")) {
            iSurgeon.surgeon$dispatch("-57540079", new Object[]{this, Boolean.FALSE});
        } else {
            this.c = false;
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-791312086")) {
            iSurgeon.surgeon$dispatch("-791312086", new Object[]{this, str});
        } else {
            this.b = str;
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "729378495")) {
            iSurgeon.surgeon$dispatch("729378495", new Object[]{this, str});
        } else {
            this.a = str;
        }
    }
}
