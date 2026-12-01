package com.aliexpress.android.globalhouyiadapter;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.info.pageControll.PopPageControlManager;
import com.aliexpress.android.globalhouyi.info.pageControll.PopPageControlManagerNew;
import com.aliexpress.android.globalhouyi.norm.IModuleSwitchAdapter;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f20619a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f20620b = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f20621a = new r();
    }

    public static r a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2129246920") ? (r) iSurgeon.surgeon$dispatch("-2129246920", new Object[0]) : a.f20621a;
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1454435176")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1454435176", new Object[0])).booleanValue();
        }
        d();
        return f20619a;
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "486837466") ? ((Boolean) iSurgeon.surgeon$dispatch("486837466", new Object[0])).booleanValue() : f20620b;
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-337481217")) {
            iSurgeon.surgeon$dispatch("-337481217", new Object[0]);
            return;
        }
        String config = OrangeConfig.getInstance().getConfig("poplayer_page_manager", "enableNewFileStorage", "");
        if (TextUtils.isEmpty(config)) {
            f20619a = ib0.a.c().a("isEnableNewFileStorage", false);
            return;
        }
        boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(config);
        f20619a = zEquals;
        t30.h.j("isEnableNewFileStorage", Boolean.valueOf(zEquals));
        ib0.a.c().u("isEnableNewFileStorage", f20619a);
    }

    public static void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950381741")) {
            iSurgeon.surgeon$dispatch("950381741", new Object[0]);
            return;
        }
        String config = OrangeConfig.getInstance().getConfig("poplayer_page_manager", "enablePopxSyncOpt", "");
        if (TextUtils.isEmpty(config)) {
            f20620b = ib0.a.c().a("isEnablePopxSyncOptStr", true);
            return;
        }
        boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(config);
        f20620b = zEquals;
        t30.h.j("isEnablePopxSyncOptStr", Boolean.valueOf(zEquals));
        ib0.a.c().u("isEnablePopxSyncOptStr", f20620b);
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018900341")) {
            iSurgeon.surgeon$dispatch("-2018900341", new Object[]{this});
        } else {
            OrangeConfig.getInstance().registerListener(new String[]{"poplayer_page_manager"}, new OConfigListener() { // from class: com.aliexpress.android.globalhouyiadapter.q
                /* JADX WARN: Code duplicated, block: B:15:0x0031  */
                @Override // com.taobao.orange.OConfigListener
                public final void onConfigUpdate(String str, Map map) {
                    String str2;
                    this.f20618a.getClass();
                    try {
                        if (PopLayer.m().x()) {
                            if (map == null || !map.containsKey("configVersion")) {
                                str2 = "";
                            } else {
                                str2 = (String) map.get("configVersion");
                                if (TextUtils.isEmpty(str2)) {
                                    str2 = "";
                                }
                            }
                            String config = OrangeConfig.getInstance().getConfig("poplayer_page_manager", "pageControl", "");
                            r.d();
                            r.e();
                            if (!TextUtils.isEmpty(config)) {
                                List list = (List) JSON.parseObject(config, new AEPopPageControlOrangeAdapter$1().getType(), new Feature[0]);
                                IModuleSwitchAdapter iModuleSwitchAdapterC = x20.a.f().c();
                                if (iModuleSwitchAdapterC == null || !iModuleSwitchAdapterC.isFileHelperFixEnable()) {
                                    PopPageControlManager.m().e(new CopyOnWriteArrayList<>(list));
                                } else {
                                    PopPageControlManagerNew.f().e(new CopyOnWriteArrayList<>(list));
                                }
                            }
                            t30.f.g("configUpdate", "", "configGroup=%s.configVersion=%s.", "poplayer_page_manager", str2);
                        }
                    } catch (Throwable th2) {
                        c40.l.b("TBPopPageControlOrangeAdapter_onConfigUpdate_error", th2);
                        t30.f.h("TBPopPageControlOrangeAdapter.onConfigUpdate error", th2);
                    }
                }
            }, true);
        }
    }
}
