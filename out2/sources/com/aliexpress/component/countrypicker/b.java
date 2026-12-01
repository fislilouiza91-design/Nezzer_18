package com.aliexpress.component.countrypicker;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String a;
    public String b;
    public String c;
    public boolean d = false;
    public boolean e = true;
    public boolean f = false;
    public boolean g = false;
    public boolean h = false;
    public ArrayList<String> i = null;

    @NonNull
    public final SelectCountryFragment a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "974232347")) {
            return (SelectCountryFragment) iSurgeon.surgeon$dispatch("974232347", new Object[]{this});
        }
        SelectCountryFragment selectCountryFragment = new SelectCountryFragment();
        selectCountryFragment.setArguments(l());
        return selectCountryFragment;
    }

    @NonNull
    public final Intent b(@NonNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "516456867")) {
            return (Intent) iSurgeon.surgeon$dispatch("516456867", new Object[]{this, context});
        }
        Intent intent = new Intent(context, (Class<?>) SelectCountryActivity.class);
        intent.putExtras(l());
        return intent;
    }

    public final void c(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1596208759")) {
            iSurgeon.surgeon$dispatch("-1596208759", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.e = z;
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1638834014")) {
            iSurgeon.surgeon$dispatch("-1638834014", new Object[]{this, str});
        } else {
            this.c = str;
        }
    }

    public final void e(ArrayList<String> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1522638888")) {
            iSurgeon.surgeon$dispatch("-1522638888", new Object[]{this, arrayList});
        } else {
            this.i = arrayList;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1425357791")) {
            iSurgeon.surgeon$dispatch("-1425357791", new Object[]{this, Boolean.TRUE});
        } else {
            this.h = true;
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-487730939")) {
            iSurgeon.surgeon$dispatch("-487730939", new Object[]{this, Boolean.TRUE});
        } else {
            this.g = true;
        }
    }

    public final void h(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "274529546")) {
            iSurgeon.surgeon$dispatch("274529546", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.d = z;
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044610200")) {
            iSurgeon.surgeon$dispatch("2044610200", new Object[]{this, Boolean.TRUE});
        } else {
            this.f = true;
        }
    }

    public final void j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2107896822")) {
            iSurgeon.surgeon$dispatch("2107896822", new Object[]{this, str});
        } else {
            this.b = str;
        }
    }

    public final void k(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1904291769")) {
            iSurgeon.surgeon$dispatch("-1904291769", new Object[]{this, str});
        } else {
            this.a = str;
        }
    }

    @NonNull
    public final Bundle l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-570608166")) {
            return (Bundle) iSurgeon.surgeon$dispatch("-570608166", new Object[]{this});
        }
        Bundle bundle = new Bundle();
        bundle.putString("ARG_TITLE", this.a);
        bundle.putBoolean("ARG_IS_ALWAYS_USE_SERVER_DATE", true);
        bundle.putString("ARG_TARGET_LANG", this.b);
        bundle.putString("ARG_CURRENT_COUNTRY", this.c);
        bundle.putBoolean("isFakeActionbar", this.d);
        bundle.putBoolean("ARG_AUTO_SAVE_COUNTRY", this.e);
        bundle.putBoolean("ARG_SHOW_SELECTED_STATE", this.f);
        bundle.putBoolean("ARG_IS_SHOW_CUSTOM_COUTNRY_LIST", this.g);
        bundle.putStringArrayList("ARG_CUSTOM_COUNTRY_CODE_LIST", this.i);
        bundle.putBoolean("ARG_IS_HOST_ACTIVITY_FULL_SCREEN", this.h);
        return bundle;
    }
}
