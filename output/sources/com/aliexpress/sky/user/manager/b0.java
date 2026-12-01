package com.aliexpress.sky.user.manager;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.pojo.CountryItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b0 f39367b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f39368a = new ArrayList();

    public b0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1944276162")) {
            iSurgeon.surgeon$dispatch("-1944276162", new Object[]{this});
        } else {
            this.f39368a.add(new CountryItem("SA", "966", 2131234282));
            this.f39368a.add(new CountryItem("AE", "971", 2131234281));
        }
    }

    public static b0 e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1294836141")) {
            return (b0) iSurgeon.surgeon$dispatch("1294836141", new Object[0]);
        }
        if (f39367b == null) {
            synchronized (b0.class) {
                try {
                    if (f39367b == null) {
                        f39367b = new b0();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f39367b;
    }

    public final String[] a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "204177124")) {
            return (String[]) iSurgeon.surgeon$dispatch("204177124", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("+")) {
            str = str.substring(1);
        }
        for (CountryItem countryItem : this.f39368a) {
            if (str.startsWith(countryItem.countryNumber)) {
                String str2 = countryItem.countryNumber;
                return new String[]{countryItem.countryCode, str2, str.substring(str2.length())};
            }
        }
        return null;
    }

    public final boolean b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1596985501")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1596985501", new Object[]{this, str})).booleanValue();
        }
        return d(str) >= 0;
    }

    public final List<CountryItem> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1481812661") ? (List) iSurgeon.surgeon$dispatch("-1481812661", new Object[]{this}) : this.f39368a;
    }

    public final int d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "254377257")) {
            return ((Integer) iSurgeon.surgeon$dispatch("254377257", new Object[]{this, str})).intValue();
        }
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        for (int i12 = 0; i12 < this.f39368a.size(); i12++) {
            if (str.equalsIgnoreCase(((CountryItem) this.f39368a.get(i12)).countryCode)) {
                return i12;
            }
        }
        return -1;
    }

    public final void f(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "104111077")) {
            ((Boolean) iSurgeon.surgeon$dispatch("104111077", new Object[]{this, arrayList})).getClass();
        } else {
            if (arrayList.size() == 0) {
                return;
            }
            synchronized (this.f39368a) {
                this.f39368a = arrayList;
            }
        }
    }
}
