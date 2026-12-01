package com.aliexpress.android.globalhouyiadapter;

import android.content.SharedPreferences;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.app.AEApp;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f20577b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JSONArray f20578c = new JSONArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f20579a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f20580a = new g();
    }

    public g() {
        LogUtil.d("AEHouyiABTestMgr", "constructor, context: %s", com.aidc.immortal.a.f8351a);
        if (!LogUtil.isMainProcess(AEHouyiProcessor.H())) {
            this.f20579a = false;
            LogUtil.w("AEHouyiABTestMgr", "constructor, enableGlobalHouyiSDK false, return", new Object[0]);
            return;
        }
        this.f20579a = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-219025072")) {
            iSurgeon.surgeon$dispatch("-219025072", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-951628393")) {
            iSurgeon2.surgeon$dispatch("-951628393", new Object[0]);
        } else {
            try {
                String string = com.aidc.immortal.a.f8351a.getSharedPreferences("global_houyi_adapter_sp", 0).getString("lottieType", "");
                LogUtil.d("AEHouyiABTestMgr", "updateLottieDeviceBlackListFromSP, val: " + string, new Object[0]);
                HashMap map = new HashMap(1);
                map.put("lottieType", string);
                h(map);
            } catch (Throwable th2) {
                c40.l.b("AEHouyiABTestMgr_updateLottieDeviceBlackListFromSP", th2);
                LogUtil.e("AEHouyiABTestMgr", th2, new Object[0]);
            }
        }
        f(false);
        OrangeConfig.getInstance().registerListener(new String[]{"ae_global_houyi"}, new f(), false);
    }

    public static g e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "124397500") ? (g) iSurgeon.surgeon$dispatch("124397500", new Object[0]) : a.f20580a;
    }

    public static void f(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-544076681")) {
            iSurgeon.surgeon$dispatch("-544076681", new Object[]{Boolean.valueOf(z12)});
            return;
        }
        if (z12) {
            c40.e.c();
        }
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs("ae_global_houyi");
        LogUtil.d("AEHouyiABTestMgr", "readAndSaveConfig, map: " + configs + ", isUpdate: " + z12, new Object[0]);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "219535469")) {
            iSurgeon2.surgeon$dispatch("219535469", new Object[]{configs});
        } else if (configs != null) {
            try {
                if (!configs.isEmpty()) {
                    SharedPreferences.Editor editorEdit = com.aidc.immortal.a.f8351a.getSharedPreferences("global_houyi_adapter_sp", 0).edit();
                    for (Map.Entry<String, String> entry : configs.entrySet()) {
                        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                            t30.h.d(entry.getKey(), entry.getValue());
                            editorEdit.putString(entry.getKey(), entry.getValue());
                        }
                    }
                    editorEdit.apply();
                }
            } catch (Throwable th2) {
                c40.l.b("AEHouyiABTestMgr_saveToSp", th2);
                LogUtil.e("AEHouyiABTestMgr", th2, new Object[0]);
            }
        }
        if (z12) {
            h(configs);
        }
    }

    public static boolean g(String str) {
        String str2;
        boolean z12;
        String str3 = "";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1530145170")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1530145170", new Object[]{str, Boolean.TRUE})).booleanValue();
        }
        try {
            AEApp aEApp = com.aidc.immortal.a.f8351a;
            if (aEApp != null) {
                String string = aEApp.getSharedPreferences("global_houyi_adapter_sp", 0).getString(str, "");
                try {
                    if (!MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(string) && "false".equalsIgnoreCase(string)) {
                        str2 = "";
                        str3 = string;
                        z12 = false;
                    } else {
                        str2 = "";
                        str3 = string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str3 = string;
                    String str4 = th.getClass().getSimpleName() + ": " + th.getMessage();
                    c40.l.b("AEHouyiABTestMgr_readSwitchFromSp_".concat(str), th);
                    LogUtil.e("AEHouyiABTestMgr", "readSwitchFromSp, read sp failed, fallback to default true. sp: global_houyi_adapter_sp, key: ".concat(str), th, new Object[0]);
                    str2 = str4;
                }
                LogUtil.i("AEHouyiABTestMgr", "readSwitchFromSp, sp: %s, key: %s, raw: [%s], err: [%s], default: %s, r: %s", "global_houyi_adapter_sp", str, str3, str2, Boolean.TRUE, Boolean.valueOf(z12));
                return z12;
            }
            str2 = "contextNull";
        } catch (Throwable th3) {
            th = th3;
        }
        z12 = true;
        LogUtil.i("AEHouyiABTestMgr", "readSwitchFromSp, sp: %s, key: %s, raw: [%s], err: [%s], default: %s, r: %s", "global_houyi_adapter_sp", str, str3, str2, Boolean.TRUE, Boolean.valueOf(z12));
        return z12;
    }

    public static void h(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1423551897")) {
            iSurgeon.surgeon$dispatch("-1423551897", new Object[]{map});
            return;
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            JSONArray jSONArray = f20578c;
            if (!zHasNext) {
                LogUtil.d("AEHouyiABTestMgr", "updateLottieDeviceBlackList, allEnableLottie: %s, lottieDeviceBlacklist: %s", Boolean.valueOf(f20577b), jSONArray);
                return;
            }
            Map.Entry<String, String> next = it.next();
            if (next != null && "lottieType".equals(next.getKey()) && next.getValue() != null) {
                try {
                    JSONObject object = JSON.parseObject(next.getValue());
                    if (object != null) {
                        if ("false".equalsIgnoreCase(object.getString("allEnable"))) {
                            f20577b = false;
                        }
                        JSONArray jSONArray2 = object.getJSONArray("deviceBlacklist");
                        if (jSONArray2 != null) {
                            jSONArray.clear();
                            if (!jSONArray2.isEmpty()) {
                                jSONArray.addAll(jSONArray2);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    c40.l.b("AEHouyiABTestMgr_updateLottieDeviceBlackList", th2);
                    LogUtil.e("AEHouyiABTestMgr", th2, new Object[0]);
                }
            }
        }
    }

    public final boolean a() {
        String str;
        boolean zEqualsIgnoreCase;
        String str2 = "";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1289103177")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1289103177", new Object[]{this})).booleanValue();
        }
        try {
            AEApp aEApp = com.aidc.immortal.a.f8351a;
            if (aEApp == null) {
                str = "contextNull";
                zEqualsIgnoreCase = false;
            } else {
                String string = aEApp.getSharedPreferences("global_houyi_adapter_sp", 0).getString("enableFatigueUsWestTimezone", "");
                try {
                    zEqualsIgnoreCase = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(string);
                    str = "";
                    str2 = string;
                } catch (Throwable th2) {
                    th = th2;
                    str2 = string;
                    String str3 = th.getClass().getSimpleName() + ": " + th.getMessage();
                    c40.l.b("AEHouyiABTestMgr_enableFatigueUsWestTimezone", th);
                    LogUtil.e("AEHouyiABTestMgr", "enableFatigueUsWestTimezone, read sp failed, fallback to disabled. sp: global_houyi_adapter_sp, key: enableFatigueUsWestTimezone", th, new Object[0]);
                    str = str3;
                    zEqualsIgnoreCase = false;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        LogUtil.i("AEHouyiABTestMgr", "enableFatigueUsWestTimezone, sp: %s, key: %s, raw: [%s], err: [%s], r: %s", "global_houyi_adapter_sp", "enableFatigueUsWestTimezone", str2, str, Boolean.valueOf(zEqualsIgnoreCase));
        return zEqualsIgnoreCase;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1797727874") ? ((Boolean) iSurgeon.surgeon$dispatch("1797727874", new Object[]{this})).booleanValue() : g("enableFloatNoticeUnfoldOnTouchCancel");
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-599098961") ? ((Boolean) iSurgeon.surgeon$dispatch("-599098961", new Object[]{this})).booleanValue() : this.f20579a;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-777046994") ? ((Boolean) iSurgeon.surgeon$dispatch("-777046994", new Object[]{this})).booleanValue() : g("enableRemoveOnlyOwnLayerView");
    }
}
