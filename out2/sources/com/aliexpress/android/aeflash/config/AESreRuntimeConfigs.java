package com.aliexpress.android.aeflash.config;

import android.app.Application;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import com.aliexpress.android.aeflash.utils.e;
import com.aliexpress.android.aeflash.utils.h;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AESreRuntimeConfigs {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final AESreRuntimeConfigs a = new AESreRuntimeConfigs();

    public static final void a() {
        SharedPreferences sharedPreferences;
        Object obj;
        Pair pair;
        PackageManager packageManager;
        PackageInfo packageInfo;
        String strValueOf;
        String str;
        AESreRuntimeConfigs aESreRuntimeConfigs = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1119088681")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-1119088681", new Object[]{aESreRuntimeConfigs})).getClass();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "204298630")) {
            sharedPreferences = (SharedPreferences) iSurgeon2.surgeon$dispatch("204298630", new Object[]{aESreRuntimeConfigs});
        } else {
            Application applicationD = AESreFlash.f.a().d();
            sharedPreferences = applicationD == null ? null : applicationD.getSharedPreferences("ae-sre-sp-name", 0);
        }
        if (sharedPreferences == null) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon3, "1347198713");
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (zSupport) {
            pair = (Pair) iSurgeon3.surgeon$dispatch("1347198713", new Object[]{aESreRuntimeConfigs});
        } else {
            Object pair2 = new Pair(InitSecurityBridge.BLANK_STRING, -1);
            try {
                Application applicationD2 = AESreFlash.f.a().d();
                if (applicationD2 == null || (packageManager = applicationD2.getPackageManager()) == null || (packageInfo = packageManager.getPackageInfo(applicationD2.getPackageName(), 0)) == null) {
                    obj = Result.constructor-impl(pair2);
                    if (!Result.isFailure-impl(obj)) {
                        pair2 = obj;
                    }
                    pair = (Pair) pair2;
                } else {
                    pair = new Pair(packageInfo.versionName, Integer.valueOf(packageInfo.versionCode));
                }
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        }
        final String str3 = (String) pair.component1();
        final int iIntValue = ((Number) pair.component2()).intValue();
        final String string = sharedPreferences.getString("app_updated_version_name_recorder", InitSecurityBridge.BLANK_STRING);
        final String string2 = sharedPreferences.getString("app_updated_version_code_recorder", InitSecurityBridge.BLANK_STRING);
        String string3 = sharedPreferences.getString("app_current_updated_name", InitSecurityBridge.BLANK_STRING);
        final String str4 = string3 == null ? InitSecurityBridge.BLANK_STRING : string3;
        final int i = sharedPreferences.getInt("app_current_version_code", -1);
        if (iIntValue == i && i.a(str3, str4)) {
            com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.config.AESreRuntimeConfigs$analyzerVersion$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m153invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m153invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1933039566")) {
                        iSurgeon4.surgeon$dispatch("-1933039566", new Object[]{this});
                        return;
                    }
                    String str5 = "currentVersionName : " + str3 + " && currentVersionCode : " + iIntValue + "\r\n cachedCurrentVersionName : " + str4 + " && cachedCurrentVersionCode : " + i + "\r\n cachedUpdateVersionName : " + ((Object) string) + " && cachedUpdateVersionCode : " + ((Object) string2);
                    e eVar = e.a;
                    eVar.b(eVar.d(), str5);
                }
            });
            return;
        }
        if (string2 == null || string2.length() == 0) {
            strValueOf = String.valueOf(iIntValue);
        } else {
            strValueOf = ((Object) string2) + " -> " + iIntValue;
        }
        if (string == null || string.length() == 0) {
            str = str3;
        } else {
            str = ((Object) string) + " -> " + str3;
        }
        String string4 = sharedPreferences.getString("app_last_version_name", InitSecurityBridge.BLANK_STRING);
        if (string4 != null) {
            str2 = string4;
        }
        int i2 = sharedPreferences.getInt("app_last_version_code", -1);
        sharedPreferences.edit().putString("app_current_updated_name", str3).putInt("app_current_version_code", iIntValue).putString("app_updated_version_code_recorder", strValueOf).putString("app_updated_version_name_recorder", str).putString("app_last_version_name", str4).putInt("app_last_version_code", i).apply();
        HashMap map = new HashMap();
        map.put("VersionInfo", b.b.a(strValueOf, " && versionNameRecorder : ", str, com.aliexpress.framework.pojo.b.d(iIntValue, "currentVersionName : ", str3, " && currentVersionCode : ", "\r\n versionCodeRecorder : ")));
        map.put("lastOlderVersionName", str2);
        map.put("lastOlderVersionCode", String.valueOf(i2));
        map.put("lastVersionName", str4);
        map.put("lastVersionCode", String.valueOf(i));
        map.put("currentVersionName", str3);
        map.put("currentVersionCode", String.valueOf(iIntValue));
        com.aliexpress.android.aeflash.ability.wrapper.a.a.a("AESreAppUpdate", map);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2031505973")) {
            iSurgeon.surgeon$dispatch("-2031505973", new Object[]{this});
        } else {
            h hVar = h.a;
            h.f(AESreRuntimeConfigs$doSomethingAboutVersion$1.INSTANCE);
        }
    }
}
