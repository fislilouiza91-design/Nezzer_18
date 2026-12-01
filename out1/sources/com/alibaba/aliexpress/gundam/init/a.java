package com.alibaba.aliexpress.gundam.init;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.widget.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.config.EnvConfig;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.u;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsException;
import com.taobao.accs.init.Launcher_InitAccs;
import com.taobao.accs.utl.ALog;
import com.taobao.agoo.IRegister;
import com.taobao.agoo.TaobaoRegister;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f7752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f7753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f7754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static GdmNetConfig.GdmEnvModeEnum f7755d;

    static {
        HashMap map = new HashMap();
        f7752a = map;
        map.put("agooSend", "org.android.agoo.accs.AgooService");
        map.put("agooAck", "org.android.agoo.accs.AgooService");
        map.put("agooTokenReport", "org.android.agoo.accs.AgooService");
        map.put("orange", "com.taobao.orange.accssupport.OrangeAccsService");
        f7753b = new String[]{"msg-global.m.taobao.com", "pre-msg.aliexpress.com", "pre-msg.aliexpress.com"};
        f7754c = new String[]{"jm-msg-global.aliexpress.com", "pre-jm-msg.aliexpress.com", "pre-jm-msg..aliexpress.com"};
        f7755d = GdmNetConfig.GdmEnvModeEnum.ONLINE;
    }

    public static void a(EnvConfig envConfig, AEApp aEApp, String str, boolean z10) {
        GdmNetConfig.GdmEnvModeEnum gdmEnvModeEnumD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1321373810")) {
            iSurgeon.surgeon$dispatch("-1321373810", new Object[]{envConfig, aEApp, str, Boolean.valueOf(z10)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "667267601")) {
            gdmEnvModeEnumD = (GdmNetConfig.GdmEnvModeEnum) iSurgeon2.surgeon$dispatch("667267601", new Object[]{envConfig});
        } else {
            if (envConfig == null) {
                envConfig = EnvConfig.ONLINE;
            }
            gdmEnvModeEnumD = b.d(envConfig);
        }
        c(gdmEnvModeEnumD);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-682087640")) {
            aEApp = (Context) iSurgeon3.surgeon$dispatch("-682087640", new Object[]{aEApp});
        } else if (aEApp == null) {
            aEApp = com.aidc.immortal.a.f6247a;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1304962322")) {
            str = (String) iSurgeon4.surgeon$dispatch("-1304962322", new Object[]{str});
        } else if (TextUtils.isEmpty(str)) {
            str = wa0.a.b();
        }
        b(aEApp, str, z10, GdmNetConfig.f7722n);
    }

    public static void b(Context context, String str, boolean z10, GdmNetConfig.b bVar) {
        HashMap mapB;
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2068159402")) {
            iSurgeon.surgeon$dispatch("-2068159402", new Object[]{context, str, Boolean.valueOf(z10), bVar});
            return;
        }
        if (context == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-524147996")) {
            iSurgeon2.surgeon$dispatch("-524147996", new Object[]{context, str, Boolean.valueOf(z10)});
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map2 = f7752a;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1589191567")) {
                map = (Map) iSurgeon3.surgeon$dispatch("-1589191567", new Object[0]);
            } else {
                mapB = k.b("orange", "com.taobao.orange.accssupport.OrangeAccsService");
                if (u.a(com.aidc.immortal.a.f6247a)) {
                    map = mapB;
                    mapB.put("powermsg", "com.aliexpress.module.ugc.adapter.powermsg.PowermsgAccsReceiveService");
                    mapB.put("pmmonitor", "com.aliexpress.module.ugc.adapter.powermsg.PowermsgAccsReceiveService");
                    mapB.put("ae-lz-sync", "com.aliexpress.module.imsdk.agoo.ImAccsService");
                    mapB.put("ae-traffic", "com.aliexpress.module.traffic.DDLAccsService");
                    mapB.put("aeuic-accs-service", "com.aliexpress.sky.user.service.SkyAccsService");
                    map = mapB;
                }
            }
            map = mapB;
            map2.putAll(map);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1959564067")) {
                iSurgeon4.surgeon$dispatch("-1959564067", new Object[]{Boolean.valueOf(z10)});
            } else if (z10) {
                ALog.setUseTlog(false);
                anet.channel.util.ALog.setUseTlog(false);
                ALog.initALog("accs", 0);
                ALog.setPrintLog(true);
            } else {
                ALog.setUseTlog(true);
                anet.channel.util.ALog.setUseTlog(true);
            }
            try {
                ISurgeon iSurgeon5 = $surgeonFlag;
                String str2 = InstrumentAPI.support(iSurgeon5, "-837674921") ? (String) iSurgeon5.surgeon$dispatch("-837674921", new Object[0]) : f7753b[f7755d.getEnvMode()];
                String appKey = za0.k.d(za0.b.class).getAppKey();
                l.e("Network.AccsInitializer", "current host " + str2, new Object[0]);
                AccsClientConfig.Builder inappHost = new AccsClientConfig.Builder().setAppKey(appKey).setTag("default").setInappHost(str2);
                if (b.a()) {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    inappHost.setChannelHost(InstrumentAPI.support(iSurgeon6, "64761394") ? (String) iSurgeon6.surgeon$dispatch("64761394", new Object[0]) : f7754c[f7755d.getEnvMode()]);
                }
                if (b.h()) {
                    inappHost.setForePingEnable(true);
                }
                if (b.i()) {
                    inappHost.setQuickReconnect(true);
                }
                if (TextUtils.equals(str2, "msg-global.m.taobao.com")) {
                    inappHost.setInappPubKey(5);
                }
                ACCSClient.init(context, inappHost.build());
                ACCSClient.getAccsClient("default").bindApp(str, new dc.a());
                TaobaoRegister.register(context.getApplicationContext(), "default", appKey, (String) null, str, (IRegister) null);
            } catch (AccsException e10) {
                l.d("Network.AccsInitializer", e10, new Object[0]);
            }
            l.a("Network.AccsInitializer", "ACCS init time:" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        }
        if (bVar != null) {
            bVar.a();
            Launcher_InitAccs.mIsInited = true;
        }
    }

    public static void c(GdmNetConfig.GdmEnvModeEnum gdmEnvModeEnum) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1073006805")) {
            iSurgeon.surgeon$dispatch("1073006805", new Object[]{gdmEnvModeEnum});
            return;
        }
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        f7755d = gdmEnvModeEnum;
        if (gdmEnvModeEnum.isPrepare()) {
            ACCSClient.setEnvironment(aEApp, 1);
        } else if (gdmEnvModeEnum.isTest()) {
            ACCSClient.setEnvironment(aEApp, 2);
        } else {
            ACCSClient.setEnvironment(aEApp, 0);
        }
    }
}
