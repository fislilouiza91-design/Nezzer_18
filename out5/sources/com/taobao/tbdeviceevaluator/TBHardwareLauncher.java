package com.taobao.tbdeviceevaluator;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.taobao.windvane.jsbridge.WVPluginManager;
import androidx.core.app.a0;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import com.taobao.tbdeviceevaluator.jsbridge.AliHADeviceEvaluationBridge;
import g7.c;
import g7.d;
import g7.e;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import l7.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TBHardwareLauncher implements Serializable, OConfigListener, Runnable {
    private static final String ORANGE_NAMESPACE = "DeviceEval";

    private void configOrange() {
        OrangeConfig.getInstance().getConfigs(ORANGE_NAMESPACE);
        OrangeConfig.getInstance().registerListener(new String[]{ORANGE_NAMESPACE}, this, true);
    }

    private void initHardware(Application application, Handler handler) {
        e eVar = new e();
        b.a = application;
        b.b = handler;
        eVar.a = new e.a() { // from class: com.taobao.tbdeviceevaluator.TBHardwareLauncher.1
            public void onDeviceLevelChanged(int i, float f) {
                DeviceHelper deviceHelper = new DeviceHelper();
                deviceHelper.setDeviceLevel(i);
                deviceHelper.setNewScore(f);
            }
        };
        eVar.b();
        WVPluginManager.registerPlugin("AliHADeviceEvaluationBridge", AliHADeviceEvaluationBridge.class, true);
    }

    public void init(Application application, HashMap<String, Object> map) {
        System.currentTimeMillis();
        if (!application.getSharedPreferences("deviceevaluator", 0).getBoolean("switch", true)) {
            b.a = application;
            configOrange();
            return;
        }
        Handler handler = new Handler(a0.b("DeviceJudge").getLooper());
        initHardware(application, handler);
        handler.postDelayed(this, 500L);
        System.currentTimeMillis();
        System.currentTimeMillis();
    }

    @Override // com.taobao.orange.OConfigListener
    public void onConfigUpdate(String str, Map<String, String> map) {
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs(ORANGE_NAMESPACE);
        if (configs == null || configs.size() <= 0) {
            return;
        }
        try {
            d.a((HashMap) configs);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        System.currentTimeMillis();
        configOrange();
        k7.b bVarA = e.a();
        DeviceHelper deviceHelper = new DeviceHelper();
        if (bVarA == null) {
            return;
        }
        int iE = bVarA.e();
        if (iE > 0) {
            deviceHelper.setOldDeviceScore(iE);
            deviceHelper.setDeviceLevel(d.b());
        }
        deviceHelper.setMobileModel(Build.MODEL);
        deviceHelper.setDisplayDensity(bVarA.m);
        deviceHelper.setDisplayWidth(bVarA.k);
        deviceHelper.setDisplayHeight(bVarA.l);
        if (bVarA.b() > 0) {
            deviceHelper.setCpuScore(bVarA.b());
        }
        deviceHelper.setCpuBrand(bVarA.a);
        deviceHelper.setCpuModel(bVarA.b);
        deviceHelper.setCpuArch(bVarA.j);
        deviceHelper.setCpuMaxFreq(bVarA.d);
        deviceHelper.setCpuMinFreq(bVarA.e);
        deviceHelper.setCpuCount(bVarA.c);
        k7.d dVar = bVarA.r;
        int i = dVar.b;
        if (i > 0) {
            deviceHelper.setGpuScore(i);
        }
        deviceHelper.setGpuBrand(bVarA.h);
        deviceHelper.setGpuModel(bVarA.g);
        deviceHelper.setGpuFreq(bVarA.i);
        c cVar = c.e.a;
        deviceHelper.setMemDeviceTotal(cVar.d().a);
        ActivityManager activityManager = (ActivityManager) b.a.getSystemService("activity");
        int[] iArr = {activityManager.getMemoryClass(), activityManager.getLargeMemoryClass()};
        deviceHelper.setMemLimitedHeap(iArr[0]);
        deviceHelper.setMemLimitedLargeHeap(iArr[1]);
        int i2 = dVar.c;
        if (i2 > 0) {
            deviceHelper.setMemScore(i2);
        }
        deviceHelper.setEglVersion(cVar.c().d);
        deviceHelper.setEglScore(dVar.d);
        System.currentTimeMillis();
        System.currentTimeMillis();
    }
}
