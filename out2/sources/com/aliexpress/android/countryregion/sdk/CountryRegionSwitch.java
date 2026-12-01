package com.aliexpress.android.countryregion.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.Map;
import ke.i;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CountryRegionSwitch {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean a = true;
    public static h20.a b;
    public static h20.b c;
    public static final e d;

    @NotNull
    public static final CountryRegionSwitch e;

    public static final class a implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final a a = new a();

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "699345095")) {
                iSurgeon.surgeon$dispatch("699345095", new Object[]{this, str, map});
            } else {
                CountryRegionSwitch.a();
            }
        }
    }

    static {
        CountryRegionSwitch countryRegionSwitch = new CountryRegionSwitch();
        e = countryRegionSwitch;
        d = f.b(new kv1.a<SharedPreferences>() { // from class: com.aliexpress.android.countryregion.sdk.CountryRegionSwitch$sharedPreferences$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final SharedPreferences m601invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-253211157") ? (SharedPreferences) iSurgeon.surgeon$dispatch("-253211157", new Object[]{this}) : com.aidc.immortal.a.a.getSharedPreferences("ae_country_region", 0);
            }
        });
        try {
            countryRegionSwitch.f();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        OrangeConfig.getInstance().registerListener(new String[]{"ae_country_region"}, a.a, true);
        l2.a.b(com.aidc.immortal.a.a).c(new BroadcastReceiver() { // from class: com.aliexpress.android.countryregion.sdk.CountryRegionSwitch.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(@Nullable Context context, @Nullable Intent intent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1354552772")) {
                    iSurgeon.surgeon$dispatch("-1354552772", new Object[]{this, context, intent});
                    return;
                }
                h20.a aVar = CountryRegionSwitch.b;
                if (aVar != null) {
                    aVar.e();
                }
                h20.b bVar = CountryRegionSwitch.c;
                if (bVar != null) {
                    bVar.e();
                }
            }
        }, new IntentFilter("global_experiments_clear_broadcast_event"));
    }

    public static final void a() {
        CountryRegionSwitch countryRegionSwitch = e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-259158853")) {
            iSurgeon.surgeon$dispatch("-259158853", new Object[]{countryRegionSwitch});
            return;
        }
        String config = OrangeConfig.getInstance().getConfig("ae_country_region", "ae_country_region_switch", "true");
        ISurgeon iSurgeon2 = $surgeonFlag;
        SharedPreferences.Editor editorEdit = ((SharedPreferences) (InstrumentAPI.support(iSurgeon2, "894627843") ? iSurgeon2.surgeon$dispatch("894627843", new Object[]{countryRegionSwitch}) : d.getValue())).edit();
        editorEdit.putString("ae_country_region_switch", config);
        editorEdit.apply();
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "159324968") ? ((Boolean) iSurgeon.surgeon$dispatch("159324968", new Object[]{this})).booleanValue() : a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "201691482")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("201691482", new Object[]{this})).booleanValue();
        }
        if (b == null) {
            b = new h20.a();
        }
        h20.a aVar = b;
        if (aVar != null) {
            return aVar.d();
        }
        return false;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1162626369")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1162626369", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "70052918")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("70052918", new Object[]{this})).booleanValue();
        }
        if (c == null) {
            c = new h20.b();
        }
        h20.b bVar = c;
        if (bVar != null) {
            return bVar.d();
        }
        return false;
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1971989338")) {
            iSurgeon.surgeon$dispatch("-1971989338", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        a = "true".equals(((SharedPreferences) (InstrumentAPI.support(iSurgeon2, "894627843") ? iSurgeon2.surgeon$dispatch("894627843", new Object[]{this}) : d.getValue())).getString("ae_country_region_switch", "true"));
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "474095492")) {
            iSurgeon3.surgeon$dispatch("474095492", new Object[]{this});
            return;
        }
        HashMap map = new HashMap();
        map.put(INoCaptchaComponent.status, String.valueOf(a));
        i.u("Country_Region_Switch_Loaded", map);
    }
}
