package mtopsdk.common.util;

import android.content.Context;
import android.taobao.windvane.extra.uc.v;
import com.braintreepayments.api.c3;
import com.taobao.orange.OConstant;
import com.taobao.orange.OrangeConfigLocal;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.taobao.zcache.global.ZCacheGlobal;
import com.uc.webview.export.extension.SettingKeys;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {
    public static d Z;
    public static final HashMap a0;
    public Map<String, String> a = null;
    public boolean b = true;
    public boolean c = false;
    public long d = 24;
    public boolean e = true;
    public boolean f = true;
    public boolean g = true;
    public boolean h = false;
    public boolean i = false;
    public boolean j = true;
    public long k = 10;
    public String l = "";
    public String m = "";
    public String n = "";
    public String o = "";
    public boolean p = true;
    public String q = "";
    public String r = "";
    public String s = "";
    public long t = 8192;
    public int u = 1024;
    public String v = "";
    public String w = "";
    public long x = 20;
    public int y = 6;
    public boolean z = false;
    public int A = -1;
    public int B = -1;
    public boolean C = true;
    public boolean D = true;
    public boolean E = true;
    public boolean F = false;
    public boolean G = true;
    public boolean H = true;
    public boolean I = true;
    public final HashSet J = new HashSet();
    public final HashSet K = new HashSet();
    public boolean L = false;
    public boolean M = true;
    public boolean N = false;
    public boolean O = false;
    public boolean P = true;
    public String Q = "";
    public String R = "";
    public String S = "";
    public boolean T = true;
    public boolean U = true;
    public String V = "";
    public boolean W = true;
    public boolean X = true;
    public boolean Y = true;

    static {
        HashMap map = new HashMap();
        a0 = map;
        androidx.recyclerview.widget.a.b(32768, ZCacheGlobal.ZCacheFeatureDisableIncrement, "2G", "3G", map);
        Integer numValueOf = Integer.valueOf(SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE);
        map.put("4G", numValueOf);
        map.put("WIFI", numValueOf);
        Integer numValueOf2 = Integer.valueOf(ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI);
        map.put("UNKONWN", numValueOf2);
        map.put("NET_NO", numValueOf2);
    }

    public static d b() {
        if (Z == null) {
            synchronized (d.class) {
                try {
                    if (Z == null) {
                        Z = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Z;
    }

    public final String a(String str, String str2) {
        String str3 = null;
        try {
            Map<String, String> map = this.a;
            if (map != null) {
                str3 = map.get(str);
            }
        } catch (Exception e) {
            TBSdkLog.j("mtopsdk.RemoteConfig", null, "[getConfigItemByKey] get config item error; key=".concat(str), e);
        }
        return str3 == null ? str2 : str3;
    }

    public final void c(Context context) {
        b.b().getClass();
        String strA = b.a(context, "MtopConfigStore", "", "enableChannelLazy");
        if (c3.e(strA)) {
            this.N = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                StringBuilder sbA = androidx.appcompat.view.a.a("[setChannelLazyConfig]remote channelLazyConfig=", strA, ",enable=");
                sbA.append(this.N);
                TBSdkLog.g("mtopsdk.RemoteConfig", null, sbA.toString());
            }
        }
    }

    public final void d(Context context) {
        String strA;
        String str;
        try {
            b.b().getClass();
            strA = b.a(context, "MtopConfigStore", "", "useSecurityAdapter");
            try {
                if (c3.e(strA)) {
                    str = "[loadLocalConfig]local optH5LoginTimeout=";
                    this.y = Integer.parseInt(strA);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, "[loadLocalConfig]local useSecurityAdapterSwitchConfig=" + strA + ",useSecurityAdapter=" + this.y);
                    }
                } else {
                    str = "[loadLocalConfig]local optH5LoginTimeout=";
                }
                b.b().getClass();
                String strA2 = b.a(context, "MtopConfigStore", "", "openPrefetch");
                if (c3.e(strA2)) {
                    this.z = Boolean.parseBoolean(strA2);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, "[loadLocalConfig]local openPrefetchStr=" + strA2 + ",prefetch=" + this.z);
                    }
                }
                b.b().getClass();
                String strA3 = b.a(context, "MtopConfigStore", "", "processBgMethodNew");
                if (c3.e(strA3)) {
                    this.C = Boolean.parseBoolean(strA3);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, "[loadLocalConfig]local processBgMethodNewStr=" + strA3 + ",method=" + this.C);
                    }
                }
                b.b().getClass();
                String strA4 = b.a(context, "MtopConfigStore", "", "enableFullTraceId");
                if (c3.e(strA4)) {
                    this.L = Boolean.parseBoolean(strA4);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, "[loadLocalConfig]local enableFullTraceIdStr=" + strA4 + ",enable=" + this.L);
                    }
                }
                b.b().getClass();
                String strA5 = b.a(context, "MtopConfigStore", "", "enableFalcoId");
                if (c3.e(strA5)) {
                    this.M = Boolean.parseBoolean(strA5);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, "[loadLocalConfig]local enableFalcoIdStr=" + strA5 + ",enable=" + this.M);
                    }
                }
                b.b().getClass();
                String strA6 = b.a(context, "MtopConfigStore", "", "enableExtDataAlignIos");
                if (c3.e(strA6)) {
                    this.P = Boolean.parseBoolean(strA6);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, "[loadLocalConfig]local extTypeAlignIosConfig=" + strA6 + ",enable=" + this.P);
                    }
                }
                b.b().getClass();
                String strA7 = b.a(context, "MtopConfigStore", "", OConstant.DIMEN_INDEX_UPDATE_RESPONSE_HEADER);
                if (c3.e(strA7)) {
                    this.D = Boolean.parseBoolean(strA7);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, "[loadLocalConfig]local enableResponseHeader=" + strA7 + ",enable=" + this.D);
                    }
                }
                b.b().getClass();
                String strA8 = b.a(context, "MtopConfigStore", "", "allowRemoveDeviceInfo");
                if (c3.e(strA8)) {
                    this.E = Boolean.parseBoolean(strA8);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, "[loadLocalConfig]local allowRemoveDeviceInfo=" + strA8 + ",allow=" + this.E);
                    }
                }
                b.b().getClass();
                String strA9 = b.a(context, "MtopConfigStore", "", "allowRemoveWifiInfo");
                if (c3.e(strA9)) {
                    this.U = Boolean.parseBoolean(strA9);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, "[loadLocalConfig]local removeWifiInfo=" + strA9 + ",allow=" + this.U);
                    }
                }
                b.b().getClass();
                String strA10 = b.a(context, "MtopConfigStore", "", "opt_h5_login_timeout");
                if (c3.e(strA10)) {
                    this.W = Boolean.parseBoolean(strA10);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, str + strA10 + ",allow=" + this.W);
                    }
                }
                b.b().getClass();
                String strA11 = b.a(context, "MtopConfigStore", "", "dynamicInjectMtopInstance");
                if (c3.e(strA11)) {
                    this.F = Boolean.parseBoolean(strA11);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, "[loadLocalConfig]local dynamicInjectMtopInstance=" + strA11 + ",allow=" + this.F);
                    }
                }
                b.b().getClass();
                String strA12 = b.a(context, "MtopConfigStore", "", "fetchRemoteMtopInstance");
                if (c3.e(strA12)) {
                    this.G = Boolean.parseBoolean(strA12);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, "[loadLocalConfig]local fetchRemoteMtopInstance=" + strA12 + ",allow=" + this.G);
                    }
                }
                b.b().getClass();
                String strA13 = b.a(context, "MtopConfigStore", "", "mtopSignDegradedApiList2");
                if (c3.e(strA13)) {
                    this.V = strA13;
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.RemoteConfig", null, "[loadLocalConfig]local signDegradedApiList2Str=" + strA13 + ",allow=" + this.V);
                    }
                }
            } catch (Throwable unused) {
                TBSdkLog.d("mtopsdk.RemoteConfig", null, "[loadLocalConfig]parse local useSecurityAdapter error, useSecAdapterStr=" + strA);
            }
        } catch (Throwable unused2) {
            strA = "";
        }
        try {
            b.b().getClass();
            String strA14 = b.a(context, "MtopConfigStore", "", "enableLongParamOptimize");
            if (c3.e(strA14)) {
                this.p = Boolean.parseBoolean(strA14);
            }
            b.b().getClass();
            String strA15 = b.a(context, "MtopConfigStore", "", "switchToPostThreshold");
            if (c3.e(strA15)) {
                this.t = Long.parseLong(strA15);
            }
            b.b().getClass();
            String strA16 = b.a(context, "MtopConfigStore", "", "headerCutThreshold");
            if (c3.e(strA16)) {
                this.u = Integer.parseInt(strA16);
            }
            b.b().getClass();
            this.q = b.a(context, "MtopConfigStore", "", "switchGetToPostApiList");
            b.b().getClass();
            this.r = b.a(context, "MtopConfigStore", "", "allowPageUrlCutApiList");
            b.b().getClass();
            this.s = b.a(context, "MtopConfigStore", "", "allowRefererCutApiList");
            b.b().getClass();
            this.v = b.a(context, "MtopConfigStore", "", "prefetchExpiredTimeApiList");
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.RemoteConfig", null, "[loadLocalConfig]enableLongParamOptimize = " + this.p + ", switchToPostThreshold=" + this.t + ", headerCutThreshold=" + this.u + ", allowSwitchToPostApiList=" + this.q + ", allowPageUrlCutApiList=" + this.r + ", allowRefererCutApiList=" + this.s + ", allowCustomPrefetchExpiredTimeApiList=" + this.v);
            }
        } catch (Throwable unused3) {
            TBSdkLog.d("mtopsdk.RemoteConfig", null, "[loadLocalConfig]parse local long_param_optimize error.");
        }
        b.b().getClass();
        this.Q = b.a(context, "MtopConfigStore", "", "mtopSignDegradedApiList");
        b.b().getClass();
        this.R = b.a(context, "MtopConfigStore", "", "jsBridgeTimeoutApiList");
        b.b().getClass();
        this.S = b.a(context, "MtopConfigStore", "", "zstdApiList");
    }

    public final void e(Context context) {
        b.b().getClass();
        String strA = b.a(context, "MtopConfigStore", "", "isWidgetUseLocalData");
        if (c3.e(strA)) {
            this.O = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                StringBuilder sbA = androidx.appcompat.view.a.a("[isWidgetUseLocalData]remote isWidgetUseLocalDataStr=", strA, ",isWidgetUseLocalData=");
                sbA.append(this.O);
                TBSdkLog.g("mtopsdk.RemoteConfig", null, sbA.toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x037f A[Catch: Exception -> 0x0385, TRY_LEAVE, TryCatch #20 {Exception -> 0x0385, blocks: (B:97:0x0362, B:99:0x036e, B:100:0x037f), top: B:383:0x0362 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:118:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    /* JADX WARN: Code duplicated, block: B:123:0x0430 A[Catch: Exception -> 0x0456, TryCatch #5 {Exception -> 0x0456, blocks: (B:121:0x0428, B:123:0x0430, B:125:0x043f, B:126:0x0450), top: B:354:0x0428 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x043f A[Catch: Exception -> 0x0456, TryCatch #5 {Exception -> 0x0456, blocks: (B:121:0x0428, B:123:0x0430, B:125:0x043f, B:126:0x0450), top: B:354:0x0428 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0450 A[Catch: Exception -> 0x0456, TRY_LEAVE, TryCatch #5 {Exception -> 0x0456, blocks: (B:121:0x0428, B:123:0x0430, B:125:0x043f, B:126:0x0450), top: B:354:0x0428 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x047e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0491  */
    /* JADX WARN: Code duplicated, block: B:143:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:144:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:151:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:152:0x0507  */
    /* JADX WARN: Code duplicated, block: B:159:0x052f  */
    /* JADX WARN: Code duplicated, block: B:15:0x004a  */
    /* JADX WARN: Code duplicated, block: B:160:0x0542  */
    /* JADX WARN: Code duplicated, block: B:170:0x0572 A[Catch: Exception -> 0x0589, TryCatch #4 {Exception -> 0x0589, blocks: (B:163:0x0553, B:165:0x055d, B:167:0x0563, B:168:0x0565, B:170:0x0572, B:171:0x0583), top: B:352:0x0553 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0583 A[Catch: Exception -> 0x0589, TRY_LEAVE, TryCatch #4 {Exception -> 0x0589, blocks: (B:163:0x0553, B:165:0x055d, B:167:0x0563, B:168:0x0565, B:170:0x0572, B:171:0x0583), top: B:352:0x0553 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    /* JADX WARN: Code duplicated, block: B:180:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:181:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:188:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:189:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:196:0x0627  */
    /* JADX WARN: Code duplicated, block: B:197:0x063a  */
    /* JADX WARN: Code duplicated, block: B:204:0x0662  */
    /* JADX WARN: Code duplicated, block: B:205:0x0675  */
    /* JADX WARN: Code duplicated, block: B:20:0x0086  */
    /* JADX WARN: Code duplicated, block: B:210:0x0696 A[Catch: Exception -> 0x06d1, TryCatch #10 {Exception -> 0x06d1, blocks: (B:208:0x0688, B:210:0x0696, B:211:0x06ad, B:213:0x06ba, B:214:0x06cb), top: B:364:0x0688 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x06ba A[Catch: Exception -> 0x06d1, TryCatch #10 {Exception -> 0x06d1, blocks: (B:208:0x0688, B:210:0x0696, B:211:0x06ad, B:213:0x06ba, B:214:0x06cb), top: B:364:0x0688 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x06cb A[Catch: Exception -> 0x06d1, TRY_LEAVE, TryCatch #10 {Exception -> 0x06d1, blocks: (B:208:0x0688, B:210:0x0696, B:211:0x06ad, B:213:0x06ba, B:214:0x06cb), top: B:364:0x0688 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x06f0 A[Catch: Exception -> 0x072b, TryCatch #3 {Exception -> 0x072b, blocks: (B:219:0x06e2, B:221:0x06f0, B:222:0x0707, B:224:0x0714, B:225:0x0725), top: B:351:0x06e2 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x0714 A[Catch: Exception -> 0x072b, TryCatch #3 {Exception -> 0x072b, blocks: (B:219:0x06e2, B:221:0x06f0, B:222:0x0707, B:224:0x0714, B:225:0x0725), top: B:351:0x06e2 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x0725 A[Catch: Exception -> 0x072b, TRY_LEAVE, TryCatch #3 {Exception -> 0x072b, blocks: (B:219:0x06e2, B:221:0x06f0, B:222:0x0707, B:224:0x0714, B:225:0x0725), top: B:351:0x06e2 }] */
    /* JADX WARN: Code duplicated, block: B:232:0x074a A[Catch: Exception -> 0x0787, TryCatch #17 {Exception -> 0x0787, blocks: (B:230:0x073c, B:232:0x074a, B:233:0x0763, B:235:0x0770, B:236:0x0781), top: B:377:0x073c }] */
    /* JADX WARN: Code duplicated, block: B:235:0x0770 A[Catch: Exception -> 0x0787, TryCatch #17 {Exception -> 0x0787, blocks: (B:230:0x073c, B:232:0x074a, B:233:0x0763, B:235:0x0770, B:236:0x0781), top: B:377:0x073c }] */
    /* JADX WARN: Code duplicated, block: B:236:0x0781 A[Catch: Exception -> 0x0787, TRY_LEAVE, TryCatch #17 {Exception -> 0x0787, blocks: (B:230:0x073c, B:232:0x074a, B:233:0x0763, B:235:0x0770, B:236:0x0781), top: B:377:0x073c }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:243:0x07ab A[Catch: Exception -> 0x07c2, TryCatch #22 {Exception -> 0x07c2, blocks: (B:241:0x0798, B:243:0x07ab, B:244:0x07bc), top: B:388:0x0798 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x07bc A[Catch: Exception -> 0x07c2, TRY_LEAVE, TryCatch #22 {Exception -> 0x07c2, blocks: (B:241:0x0798, B:243:0x07ab, B:244:0x07bc), top: B:388:0x0798 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x07e1 A[Catch: Exception -> 0x081e, TryCatch #11 {Exception -> 0x081e, blocks: (B:249:0x07d3, B:251:0x07e1, B:252:0x07fa, B:254:0x0807, B:255:0x0818), top: B:365:0x07d3 }] */
    /* JADX WARN: Code duplicated, block: B:254:0x0807 A[Catch: Exception -> 0x081e, TryCatch #11 {Exception -> 0x081e, blocks: (B:249:0x07d3, B:251:0x07e1, B:252:0x07fa, B:254:0x0807, B:255:0x0818), top: B:365:0x07d3 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x0818 A[Catch: Exception -> 0x081e, TRY_LEAVE, TryCatch #11 {Exception -> 0x081e, blocks: (B:249:0x07d3, B:251:0x07e1, B:252:0x07fa, B:254:0x0807, B:255:0x0818), top: B:365:0x07d3 }] */
    /* JADX WARN: Code duplicated, block: B:262:0x083d A[Catch: Exception -> 0x087c, TryCatch #14 {Exception -> 0x087c, blocks: (B:260:0x082f, B:262:0x083d, B:263:0x0856, B:265:0x0863, B:266:0x0876), top: B:371:0x082f }] */
    /* JADX WARN: Code duplicated, block: B:265:0x0863 A[Catch: Exception -> 0x087c, TryCatch #14 {Exception -> 0x087c, blocks: (B:260:0x082f, B:262:0x083d, B:263:0x0856, B:265:0x0863, B:266:0x0876), top: B:371:0x082f }] */
    /* JADX WARN: Code duplicated, block: B:266:0x0876 A[Catch: Exception -> 0x087c, TRY_LEAVE, TryCatch #14 {Exception -> 0x087c, blocks: (B:260:0x082f, B:262:0x083d, B:263:0x0856, B:265:0x0863, B:266:0x0876), top: B:371:0x082f }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:276:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:284:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:294:0x090c A[Catch: Exception -> 0x0925, TryCatch #19 {Exception -> 0x0925, blocks: (B:287:0x08f3, B:289:0x08f9, B:291:0x08fd, B:292:0x08ff, B:294:0x090c, B:295:0x091f), top: B:381:0x08f3 }] */
    /* JADX WARN: Code duplicated, block: B:295:0x091f A[Catch: Exception -> 0x0925, TRY_LEAVE, TryCatch #19 {Exception -> 0x0925, blocks: (B:287:0x08f3, B:289:0x08f9, B:291:0x08fd, B:292:0x08ff, B:294:0x090c, B:295:0x091f), top: B:381:0x08f3 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:302:0x093e A[Catch: Exception -> 0x0966, TryCatch #18 {Exception -> 0x0966, blocks: (B:300:0x0936, B:302:0x093e, B:304:0x094d, B:305:0x0960), top: B:379:0x0936 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x094d A[Catch: Exception -> 0x0966, TryCatch #18 {Exception -> 0x0966, blocks: (B:300:0x0936, B:302:0x093e, B:304:0x094d, B:305:0x0960), top: B:379:0x0936 }] */
    /* JADX WARN: Code duplicated, block: B:305:0x0960 A[Catch: Exception -> 0x0966, TRY_LEAVE, TryCatch #18 {Exception -> 0x0966, blocks: (B:300:0x0936, B:302:0x093e, B:304:0x094d, B:305:0x0960), top: B:379:0x0936 }] */
    /* JADX WARN: Code duplicated, block: B:310:0x0973  */
    /* JADX WARN: Code duplicated, block: B:315:0x099b A[Catch: all -> 0x09c3, TryCatch #2 {all -> 0x09c3, blocks: (B:313:0x0993, B:315:0x099b, B:317:0x09aa, B:318:0x09bd), top: B:349:0x0993 }] */
    /* JADX WARN: Code duplicated, block: B:317:0x09aa A[Catch: all -> 0x09c3, TryCatch #2 {all -> 0x09c3, blocks: (B:313:0x0993, B:315:0x099b, B:317:0x09aa, B:318:0x09bd), top: B:349:0x0993 }] */
    /* JADX WARN: Code duplicated, block: B:318:0x09bd A[Catch: all -> 0x09c3, TRY_LEAVE, TryCatch #2 {all -> 0x09c3, blocks: (B:313:0x0993, B:315:0x099b, B:317:0x09aa, B:318:0x09bd), top: B:349:0x0993 }] */
    /* JADX WARN: Code duplicated, block: B:323:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:325:0x09e2  */
    /* JADX WARN: Code duplicated, block: B:329:0x0a01 A[Catch: Exception -> 0x0a1a, TryCatch #15 {Exception -> 0x0a1a, blocks: (B:327:0x09f5, B:329:0x0a01, B:330:0x0a14), top: B:373:0x09f5 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0120  */
    /* JADX WARN: Code duplicated, block: B:330:0x0a14 A[Catch: Exception -> 0x0a1a, TRY_LEAVE, TryCatch #15 {Exception -> 0x0a1a, blocks: (B:327:0x09f5, B:329:0x0a01, B:330:0x0a14), top: B:373:0x09f5 }] */
    /* JADX WARN: Code duplicated, block: B:340:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:349:0x0993 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x06e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x0553 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x0428 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x088d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0148  */
    /* JADX WARN: Code duplicated, block: B:360:0x03cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x0a2b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x0688 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x07d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x0397 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x082f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x08c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x073c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x0936 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x08f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:0x0798 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x016e  */
    /* JADX WARN: Code duplicated, block: B:390:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:49:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:55:0x0214  */
    /* JADX WARN: Code duplicated, block: B:58:0x0238  */
    /* JADX WARN: Code duplicated, block: B:61:0x0264  */
    /* JADX WARN: Code duplicated, block: B:63:0x0272  */
    /* JADX WARN: Code duplicated, block: B:65:0x0288  */
    /* JADX WARN: Code duplicated, block: B:68:0x0297 A[Catch: Exception -> 0x02af, TryCatch #1 {Exception -> 0x02af, blocks: (B:66:0x028b, B:68:0x0297, B:69:0x02a8), top: B:346:0x028b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x02a8 A[Catch: Exception -> 0x02af, TRY_LEAVE, TryCatch #1 {Exception -> 0x02af, blocks: (B:66:0x028b, B:68:0x0297, B:69:0x02a8), top: B:346:0x028b }] */
    /* JADX WARN: Code duplicated, block: B:72:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:75:0x02c6 A[Catch: Exception -> 0x02dd, TryCatch #13 {Exception -> 0x02dd, blocks: (B:73:0x02ba, B:75:0x02c6, B:76:0x02d7), top: B:369:0x02ba }] */
    /* JADX WARN: Code duplicated, block: B:76:0x02d7 A[Catch: Exception -> 0x02dd, TRY_LEAVE, TryCatch #13 {Exception -> 0x02dd, blocks: (B:73:0x02ba, B:75:0x02c6, B:76:0x02d7), top: B:369:0x02ba }] */
    /* JADX WARN: Code duplicated, block: B:81:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:83:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:87:0x0319 A[Catch: Exception -> 0x0330, TryCatch #0 {Exception -> 0x0330, blocks: (B:85:0x030d, B:87:0x0319, B:88:0x032a), top: B:343:0x030d }] */
    /* JADX WARN: Code duplicated, block: B:88:0x032a A[Catch: Exception -> 0x0330, TRY_LEAVE, TryCatch #0 {Exception -> 0x0330, blocks: (B:85:0x030d, B:87:0x0319, B:88:0x032a), top: B:343:0x030d }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0341  */
    /* JADX WARN: Code duplicated, block: B:95:0x034f  */
    /* JADX WARN: Code duplicated, block: B:99:0x036e A[Catch: Exception -> 0x0385, TryCatch #20 {Exception -> 0x0385, blocks: (B:97:0x0362, B:99:0x036e, B:100:0x037f), top: B:383:0x0362 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:11:0x0031, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:210:0x0696, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:221:0x06f0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:232:0x074a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:251:0x07e1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:262:0x083d, please report this as an issue */
    public final void f() {
        Map<String, String> configs;
        TBSdkLog.LogEnable logEnable;
        String strA;
        String strA2;
        String strA3;
        String strA4;
        String strA5;
        String strA6;
        String strA7;
        String strA8;
        String strA9;
        TBSdkLog.LogEnable logEnable2;
        String strA10;
        String strA11;
        String strA12;
        String strA13;
        String strA14;
        String str;
        String strA15;
        String strA16;
        String strA17;
        String strA18;
        String strA19;
        boolean z;
        Mtop mtopInstance;
        String strA20;
        String strA21;
        String strA22;
        String strA23;
        String strA24;
        long j;
        Mtop mtopInstance2;
        String strA25;
        String strA26;
        String strA27;
        String strA28;
        String strA29;
        Mtop mtopInstance3;
        String strA30;
        Mtop mtopInstance4;
        String strA31;
        Mtop mtopInstance5;
        String strA32;
        Mtop mtopInstance6;
        String strA33;
        Mtop mtopInstance7;
        String strA34;
        Mtop mtopInstance8;
        String strA35;
        String strA36;
        String strA37;
        int i;
        Mtop mtopInstance9;
        String strA38;
        int i2;
        Mtop mtopInstance10;
        String strA39;
        boolean zEqualsIgnoreCase;
        Mtop mtopInstance11;
        String strA40;
        String strA41;
        Mtop mtopInstance12;
        Mtop mtopInstance13;
        Mtop mtopInstance14;
        Mtop mtopInstance15;
        Mtop mtopInstance16;
        Mtop mtopInstance17;
        Mtop mtopInstance18;
        Mtop mtopInstance19;
        Mtop mtopInstance20;
        Mtop mtopInstance21;
        Mtop mtopInstance22;
        Mtop mtopInstance23;
        Mtop mtopInstance24;
        String str2 = "[optH5LoginTimeout]remote optH5LoginTimeout=";
        if (fx1.c.a != null) {
            try {
                configs = OrangeConfigLocal.getInstance().getConfigs("mtopsdk_android_switch");
            } catch (Throwable unused) {
                configs = null;
            }
            this.a = configs;
            logEnable = TBSdkLog.LogEnable.InfoEnable;
            if (TBSdkLog.h(logEnable)) {
                TBSdkLog.f("[updateRemoteConfig] configItemsMap=" + this.a);
            }
            if (this.a == null) {
                return;
            }
            strA = a("enableErrorCodeMapping", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            this.b = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(strA);
            if (TBSdkLog.h(logEnable)) {
                StringBuilder sbA = androidx.appcompat.view.a.a("[setEnableErrorCodeMapping]remote enableErrorCodeMappingConfig=", strA, ",enableErrorCodeMapping=");
                sbA.append(this.b);
                TBSdkLog.f(sbA.toString());
            }
            strA2 = a("enableBizErrorCodeMapping", "false");
            this.c = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(strA2);
            if (TBSdkLog.h(logEnable)) {
                StringBuilder sbA2 = androidx.appcompat.view.a.a("[setEnableBizErrorCodeMapping]remote enableBizErrorCodeMappingConfig=", strA2, ",enableBizErrorCodeMapping=");
                sbA2.append(this.c);
                TBSdkLog.f(sbA2.toString());
            }
            strA3 = a("enableSpdy", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            this.e = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(strA3);
            if (TBSdkLog.h(logEnable)) {
                StringBuilder sbA3 = androidx.appcompat.view.a.a("[setEnableSpdy]remote spdySwitchConfig=", strA3, ",enableSpdy=");
                sbA3.append(this.e);
                TBSdkLog.f(sbA3.toString());
            }
            strA4 = a("enableSsl", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            this.f = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(strA4);
            if (TBSdkLog.h(logEnable)) {
                StringBuilder sbA4 = androidx.appcompat.view.a.a("[setEnableSsl]remote spdySslSwitchConfig=", strA4, ",enableSsl=");
                sbA4.append(this.f);
                TBSdkLog.f(sbA4.toString());
            }
            strA5 = a("enableCache", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            this.g = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA5);
            if (TBSdkLog.h(logEnable)) {
                StringBuilder sbA5 = androidx.appcompat.view.a.a("[setEnableCache]remote cacheSwitchConfig=", strA5, ",enableCache=");
                sbA5.append(this.g);
                TBSdkLog.f(sbA5.toString());
            }
            strA6 = a("enableProperty", "false");
            this.h = !"false".equalsIgnoreCase(strA6);
            if (TBSdkLog.h(logEnable)) {
                StringBuilder sbA6 = androidx.appcompat.view.a.a("[setEnableProperty]remote mtopsdkPropertySwitchConfig=", strA6, ",enableProperty=");
                sbA6.append(this.h);
                TBSdkLog.f(sbA6.toString());
            }
            strA7 = a("degradeToSQLite", "false");
            this.i = !"false".equalsIgnoreCase(strA7);
            if (TBSdkLog.h(logEnable)) {
                StringBuilder sbA7 = androidx.appcompat.view.a.a("[setDegradeToSQLite]remote degradeToSQLiteConfig=", strA7, ",degradeToSQLite=");
                sbA7.append(this.i);
                TBSdkLog.f(sbA7.toString());
            }
            strA8 = a("enableNewExecutor", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            this.j = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA8);
            if (TBSdkLog.h(logEnable)) {
                StringBuilder sbA8 = androidx.appcompat.view.a.a("[setEnableNewExecutor]remote enableNewExecutorConfig=", strA8, ",enableNewExecutor=");
                sbA8.append(this.j);
                TBSdkLog.f(sbA8.toString());
            }
            strA9 = a("apiLockInterval", null);
            if (c3.e(strA9)) {
                try {
                    this.k = Long.parseLong(strA9);
                } catch (Exception unused2) {
                    v.c("[setApiLockInterval]parse apiLockIntervalConfig error,apiLockIntervalConfig=", strA9);
                }
            }
            logEnable2 = TBSdkLog.LogEnable.InfoEnable;
            if (TBSdkLog.h(logEnable2)) {
                StringBuilder sbA9 = androidx.appcompat.view.a.a("[setApiLockInterval]remote apiLockIntervalConfig=", strA9, ",apiLockInterval=");
                sbA9.append(this.k);
                TBSdkLog.f(sbA9.toString());
            }
            strA10 = a("openPrefetch", "false");
            this.z = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA10);
            if (TBSdkLog.h(logEnable2)) {
                StringBuilder sbA10 = androidx.appcompat.view.a.a("[setPrefetch]remote openPrefetchConfig=", strA10, ",prefetch=");
                sbA10.append(this.z);
                TBSdkLog.f(sbA10.toString());
            }
            strA11 = a("enableFullTraceId", "false");
            this.L = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA11);
            if (TBSdkLog.h(logEnable2)) {
                StringBuilder sbA11 = androidx.appcompat.view.a.a("[setFullTraceIdEnable]remote fullTraceIdConfig=", strA11, ",enable=");
                sbA11.append(this.L);
                TBSdkLog.f(sbA11.toString());
            }
            strA12 = a("enableFalcoId", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            this.M = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA12);
            if (TBSdkLog.h(logEnable2)) {
                StringBuilder sbA12 = androidx.appcompat.view.a.a("[setFalcoIdEnable]remote falcoIdConfig=", strA12, ",enable=");
                sbA12.append(this.M);
                TBSdkLog.f(sbA12.toString());
            }
            strA13 = a("addReferer", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            this.T = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA13);
            if (TBSdkLog.h(logEnable2)) {
                StringBuilder sbA13 = androidx.appcompat.view.a.a("[addReferer]remote addRefererField=", strA13, ",addRefererField=");
                sbA13.append(this.T);
                TBSdkLog.f(sbA13.toString());
            }
            strA14 = a("enableExtDataAlignIos", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            if (c3.e(strA14)) {
                str = "[dynamicInjectMtopInstance]remote dynamicInjectMtopInstance=";
                this.P = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA14);
                if (TBSdkLog.h(logEnable2)) {
                    StringBuilder sbA14 = androidx.appcompat.view.a.a("[setExtTypeAlignIosConfig]remote extTypeAlignIosConfig=", strA14, ",enable=");
                    sbA14.append(this.P);
                    TBSdkLog.f(sbA14.toString());
                }
                try {
                    mtopInstance24 = Mtop.instance("INNER", (Context) null);
                    if (mtopInstance24.f().e != null) {
                        b bVarB = b.b();
                        Context context = mtopInstance24.f().e;
                        bVarB.getClass();
                        b.c(context, "MtopConfigStore", "", "enableExtDataAlignIos", strA14);
                    } else {
                        TBSdkLog.c("[extTypeAlignIosConfig]context can't be null.wait INNER mtopInstance init.");
                    }
                } catch (Exception unused3) {
                    v.c("[extTypeAlignIosConfig]parse useSecAdapterConfig error,extTypeAlignIosConfig=", strA14);
                }
            } else {
                str = "[dynamicInjectMtopInstance]remote dynamicInjectMtopInstance=";
                str2 = "[optH5LoginTimeout]remote optH5LoginTimeout=";
            }
            try {
                mtopInstance23 = Mtop.instance("INNER", (Context) null);
                if (mtopInstance23.f().e != null) {
                    b bVarB2 = b.b();
                    Context context2 = mtopInstance23.f().e;
                    bVarB2.getClass();
                    b.c(context2, "MtopConfigStore", "", "openPrefetch", strA10);
                } else {
                    TBSdkLog.c("[prefetch]context can't be null.wait INNER mtopInstance init.");
                }
            } catch (Exception unused4) {
                v.c("[prefetch]parse useSecAdapterConfig error,openPrefetchConfig=", strA10);
            }
            strA15 = a("processBgMethodNew", "");
            if (c3.e(strA15)) {
                this.C = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA15);
                if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    StringBuilder sbA15 = androidx.appcompat.view.a.a("[setPrefetch]remote openPrefetchConfig=", strA10, ",prefetch=");
                    sbA15.append(this.z);
                    TBSdkLog.f(sbA15.toString());
                }
                try {
                    mtopInstance22 = Mtop.instance("INNER", (Context) null);
                    if (mtopInstance22.f().e != null) {
                        b bVarB3 = b.b();
                        Context context3 = mtopInstance22.f().e;
                        bVarB3.getClass();
                        b.c(context3, "MtopConfigStore", "", "processBgMethodNew", strA15);
                    } else {
                        TBSdkLog.c("[processBgMethodNew]context can't be null.wait INNER mtopInstance init.");
                    }
                } catch (Exception unused5) {
                    v.c("[processBgMethodNew]parse processBgMethodNewConfig error,processBgMethodNewConfig=", strA15);
                }
            }
            strA16 = a("enableChannelLazy", "");
            if (c3.e(strA16)) {
                this.N = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA16);
                if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    StringBuilder sbA16 = androidx.appcompat.view.a.a("[setChannelLazyConfig]remote channelLazyConfig=", strA16, ",enable=");
                    sbA16.append(this.N);
                    TBSdkLog.f(sbA16.toString());
                }
                try {
                    mtopInstance21 = Mtop.instance("INNER", (Context) null);
                    if (mtopInstance21.f().e != null) {
                        b bVarB4 = b.b();
                        Context context4 = mtopInstance21.f().e;
                        bVarB4.getClass();
                        b.c(context4, "MtopConfigStore", "", "enableChannelLazy", strA16);
                    } else {
                        TBSdkLog.c("[enableChannelLazy]context can't be null.wait INNER mtopInstance init.");
                    }
                } catch (Exception unused6) {
                    v.c("[enableChannelLazy]parse channelLazyConfig error,channelLazyConfig=", strA16);
                }
            }
            strA17 = a("antiAttackWaitInterval", null);
            if (c3.e(strA17)) {
                try {
                    this.x = Long.parseLong(strA17);
                } catch (Exception unused7) {
                    v.c("[setAntiAttackWaitInterval]parse antiAttackWaitIntervalConfig error,antiAttackWaitIntervalConfig=", strA17);
                }
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                StringBuilder sbA17 = androidx.appcompat.view.a.a("[setAntiAttackWaitInterval]remote antiAttackWaitIntervalConfig=", strA17, ",antiAttackWaitInterval=");
                sbA17.append(this.x);
                TBSdkLog.f(sbA17.toString());
            }
            strA18 = a("bizErrorMappingCodeLength", null);
            if (c3.e(strA18)) {
                try {
                    this.d = Long.parseLong(strA18);
                } catch (Exception unused8) {
                    v.c("[setBizErrorMappingCodeLength]parse bizErrorMappingCodeLengthConfig error,bizErrorMappingCodeLengthConfig=", strA18);
                }
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                StringBuilder sbA18 = androidx.appcompat.view.a.a("[setBizErrorMappingCodeLength]remote bizErrorMappingCodeLengthConfig=", strA18, ",bizErrorMappingCodeLength=");
                sbA18.append(this.d);
                TBSdkLog.f(sbA18.toString());
            }
            this.l = a("individualApiLockInterval", "");
            this.m = a("degradeApiCacheList", "");
            this.n = a("removeCacheBlockList", "");
            this.o = a("degradeBizErrorMappingApiList", "");
            this.w = a("errorMappingMsg", "");
            strA19 = a("enableLongParamOptimize", "");
            if (c3.e(strA19)) {
                try {
                    z = Boolean.parseBoolean(strA19);
                    if (z != this.p) {
                        this.p = z;
                        mtopInstance = Mtop.instance("INNER", (Context) null);
                        if (mtopInstance.f().e != null) {
                            b bVarB5 = b.b();
                            Context context5 = mtopInstance.f().e;
                            bVarB5.getClass();
                            b.c(context5, "MtopConfigStore", "", "enableLongParamOptimize", strA19);
                        } else {
                            TBSdkLog.c("[setEnableLongParamOptimize]context can't be null.wait INNER mtopInstance init.");
                        }
                    }
                } catch (Exception unused9) {
                    v.c("[setEnableLongParamOptimize]parse enableLongParamOptimizeConfig error,enableLongParamOptimizeConfig=", strA19);
                }
            }
            strA20 = a("switchGetToPostApiList", "");
            if (c3.e(strA20) && !strA20.equals(this.q)) {
                this.q = strA20;
                mtopInstance20 = Mtop.instance("INNER", (Context) null);
                if (mtopInstance20.f().e != null) {
                    b bVarB6 = b.b();
                    Context context6 = mtopInstance20.f().e;
                    String str3 = this.q;
                    bVarB6.getClass();
                    b.c(context6, "MtopConfigStore", "", "switchGetToPostApiList", str3);
                } else {
                    TBSdkLog.c("[setAllowSwitchToPostApiList]context can't be null.wait INNER mtopInstance init.");
                }
            }
            strA21 = a("prefetchExpiredTimeApiList", "");
            if (c3.e(strA21) && !strA21.equals(this.v)) {
                this.v = strA21;
                mtopInstance19 = Mtop.instance("INNER", (Context) null);
                if (mtopInstance19.f().e != null) {
                    b bVarB7 = b.b();
                    Context context7 = mtopInstance19.f().e;
                    String str4 = this.v;
                    bVarB7.getClass();
                    b.c(context7, "MtopConfigStore", "", "prefetchExpiredTimeApiList", str4);
                } else {
                    TBSdkLog.c("[allowCustomPrefetchExpiredTimeApiList]context can't be null.wait INNER mtopInstance init.");
                }
            }
            strA22 = a("allowPageUrlCutApiList", "");
            if (c3.e(strA22) && !strA22.equals(this.r)) {
                this.r = strA22;
                mtopInstance18 = Mtop.instance("INNER", (Context) null);
                if (mtopInstance18.f().e != null) {
                    b bVarB8 = b.b();
                    Context context8 = mtopInstance18.f().e;
                    String str5 = this.r;
                    bVarB8.getClass();
                    b.c(context8, "MtopConfigStore", "", "allowPageUrlCutApiList", str5);
                } else {
                    TBSdkLog.c("[setAllowPageUrlCutApiList]context can't be null.wait INNER mtopInstance init.");
                }
            }
            strA23 = a("allowRefererCutApiList", "");
            if (c3.e(strA23) && !strA23.equals(this.s)) {
                this.s = strA23;
                mtopInstance17 = Mtop.instance("INNER", (Context) null);
                if (mtopInstance17.f().e != null) {
                    b bVarB9 = b.b();
                    Context context9 = mtopInstance17.f().e;
                    String str6 = this.s;
                    bVarB9.getClass();
                    b.c(context9, "MtopConfigStore", "", "allowRefererCutApiList", str6);
                } else {
                    TBSdkLog.c("[setAllowRefererCutApiList]context can't be null.wait INNER mtopInstance init.");
                }
            }
            strA24 = a("switchToPostThreshold", "");
            if (c3.e(strA24)) {
                try {
                    j = Long.parseLong(strA24);
                    if (j > 0 && j != this.t) {
                        this.t = j;
                    }
                    mtopInstance2 = Mtop.instance("INNER", (Context) null);
                    if (mtopInstance2.f().e != null) {
                        b bVarB10 = b.b();
                        Context context10 = mtopInstance2.f().e;
                        bVarB10.getClass();
                        b.c(context10, "MtopConfigStore", "", "switchToPostThreshold", strA24);
                    } else {
                        TBSdkLog.c("[setSwitchToPostThreshold]context can't be null.wait INNER mtopInstance init.");
                    }
                } catch (Exception unused10) {
                    v.c("[setSwitchToPostThreshold]parse switchToPostThresholdConfig error,switchToPostThresholdConfig=", strA24);
                }
            }
            strA25 = a("mtopSignDegradedApiList", "");
            if (c3.e(strA25) && !strA25.equals(this.Q)) {
                this.Q = strA25;
                mtopInstance16 = Mtop.instance("INNER", (Context) null);
                if (mtopInstance16.f().e != null) {
                    b bVarB11 = b.b();
                    Context context11 = mtopInstance16.f().e;
                    String str7 = this.Q;
                    bVarB11.getClass();
                    b.c(context11, "MtopConfigStore", "", "mtopSignDegradedApiList", str7);
                } else {
                    TBSdkLog.c("[setSignDegradedApiList]context can't be null.wait INNER mtopInstance init.");
                }
            }
            strA26 = a("mtopSignDegradedApiList2", "");
            if (c3.e(strA26) && !strA26.equals(this.V)) {
                this.V = strA26;
                mtopInstance15 = Mtop.instance("INNER", (Context) null);
                if (mtopInstance15.f().e != null) {
                    b bVarB12 = b.b();
                    Context context12 = mtopInstance15.f().e;
                    String str8 = this.V;
                    bVarB12.getClass();
                    b.c(context12, "MtopConfigStore", "", "mtopSignDegradedApiList2", str8);
                } else {
                    TBSdkLog.c("[setSignDegradedApiList2]context can't be null.wait INNER mtopInstance init.");
                }
            }
            strA27 = a("jsBridgeTimeoutApiList", "");
            if (c3.e(strA27) && !strA27.equals(this.R)) {
                this.R = strA27;
                mtopInstance14 = Mtop.instance("INNER", (Context) null);
                if (mtopInstance14.f().e != null) {
                    b bVarB13 = b.b();
                    Context context13 = mtopInstance14.f().e;
                    String str9 = this.R;
                    bVarB13.getClass();
                    b.c(context13, "MtopConfigStore", "", "jsBridgeTimeoutApiList", str9);
                } else {
                    TBSdkLog.c("[setJsBridgeTimeoutApiList]context can't be null.wait INNER mtopInstance init.");
                }
            }
            strA28 = a("zstdApiList", "");
            if (c3.e(strA28) && !strA28.equals(this.S)) {
                this.S = strA28;
                mtopInstance13 = Mtop.instance("INNER", (Context) null);
                if (mtopInstance13.f().e != null) {
                    b bVarB14 = b.b();
                    Context context14 = mtopInstance13.f().e;
                    String str10 = this.S;
                    bVarB14.getClass();
                    b.c(context14, "MtopConfigStore", "", "zstdApiList", str10);
                } else {
                    TBSdkLog.c("[setSupportZstdApiList]context can't be null.wait INNER mtopInstance init.");
                }
            }
            strA29 = a("allowRemoveDeviceInfo", "");
            if (c3.e(strA29)) {
                try {
                    this.E = Boolean.parseBoolean(strA29);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.f("[allowRemoveDeviceInfo]remote allowRemoveDeviceInfo=" + strA29 + ",allow=" + this.E);
                    }
                    mtopInstance3 = Mtop.instance("INNER", (Context) null);
                    if (mtopInstance3.f().e != null) {
                        b bVarB15 = b.b();
                        Context context15 = mtopInstance3.f().e;
                        bVarB15.getClass();
                        b.c(context15, "MtopConfigStore", "", "allowRemoveDeviceInfo", strA29);
                    } else {
                        TBSdkLog.c("[setRemoveDeviceInfo]context can't be null.wait INNER mtopInstance init.");
                    }
                } catch (Exception unused11) {
                    v.c("[setRemoveDeviceInfo]parse removeDeviceInfoStr error, removeDeviceInfoStr=", strA29);
                }
            }
            strA30 = a("allowRemoveWifiInfo", "");
            if (c3.e(strA30)) {
                try {
                    this.U = Boolean.parseBoolean(strA30);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.f("[removeWifiInfo]remote removeWifiInfo=" + strA30 + ",allow=" + this.U);
                    }
                    mtopInstance4 = Mtop.instance("INNER", (Context) null);
                    if (mtopInstance4.f().e != null) {
                        b bVarB16 = b.b();
                        Context context16 = mtopInstance4.f().e;
                        bVarB16.getClass();
                        b.c(context16, "MtopConfigStore", "", "allowRemoveWifiInfo", strA30);
                    } else {
                        TBSdkLog.c("[removeWifiInfo]context can't be null.wait INNER mtopInstance init.");
                    }
                } catch (Exception unused12) {
                    v.c("[removeWifiInfo]parse removeWifiInfoStr error, removeWifiInfoStr=", strA30);
                }
            }
            strA31 = a("opt_h5_login_timeout", "");
            if (c3.e(strA31)) {
                try {
                    this.W = Boolean.parseBoolean(strA31);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.f(str2 + strA31 + ",allow=" + this.W);
                    }
                    mtopInstance5 = Mtop.instance("INNER", (Context) null);
                    if (mtopInstance5.f().e != null) {
                        b bVarB17 = b.b();
                        Context context17 = mtopInstance5.f().e;
                        bVarB17.getClass();
                        b.c(context17, "MtopConfigStore", "", "opt_h5_login_timeout", strA31);
                    } else {
                        TBSdkLog.c("[optH5LoginTimeout]context can't be null.wait INNER mtopInstance init.");
                    }
                } catch (Exception unused13) {
                    v.c("[optH5LoginTimeout]parse optH5LoginTimeoutStr error, optH5LoginTimeoutStr=", strA31);
                }
            }
            strA32 = a("uaAddDeviceType", "");
            if (c3.e(strA32)) {
                try {
                    this.X = Boolean.parseBoolean(strA32);
                    mtopInstance6 = Mtop.instance("INNER", (Context) null);
                    if (mtopInstance6.f().e != null) {
                        b bVarB18 = b.b();
                        Context context18 = mtopInstance6.f().e;
                        bVarB18.getClass();
                        b.c(context18, "MtopConfigStore", "", "uaAddDeviceType", strA32);
                    } else {
                        TBSdkLog.c("[uaAddDeviceType]context can't be null.wait INNER mtopInstance init.");
                    }
                } catch (Exception unused14) {
                    v.c("[uaAddDeviceType]parse uaAddDeviceType error, uaAddDeviceTypeStr=", strA32);
                }
            }
            strA33 = a("dynamicInjectMtopInstance", "");
            if (c3.e(strA33)) {
                try {
                    this.F = Boolean.parseBoolean(strA33);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.f(str + strA33 + ",allow=" + this.F);
                    }
                    mtopInstance7 = Mtop.instance("INNER", (Context) null);
                    if (mtopInstance7.f().e != null) {
                        b bVarB19 = b.b();
                        Context context19 = mtopInstance7.f().e;
                        bVarB19.getClass();
                        b.c(context19, "MtopConfigStore", "", "dynamicInjectMtopInstance", strA33);
                    } else {
                        TBSdkLog.c("[dynamicInjectMtopInstanceStr]context can't be null.wait INNER mtopInstance init.");
                    }
                } catch (Exception unused15) {
                    v.c("[dynamicInjectMtopInstanceStr]parse dynamicInjectMtopInstanceStr error, dynamicInjectMtopInstanceStr=", strA33);
                }
            }
            strA34 = a("fetchRemoteMtopInstance", "");
            if (c3.e(strA34)) {
                try {
                    this.G = Boolean.parseBoolean(strA34);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.f("[fetchRemoteMtopInstance]remote fetchRemoteMtopInstance=" + strA34 + ",allow=" + this.G);
                    }
                    mtopInstance8 = Mtop.instance("INNER", (Context) null);
                    if (mtopInstance8.f().e != null) {
                        b bVarB20 = b.b();
                        Context context20 = mtopInstance8.f().e;
                        bVarB20.getClass();
                        b.c(context20, "MtopConfigStore", "", "fetchRemoteMtopInstance", strA34);
                    } else {
                        TBSdkLog.c("[fetchRemoteMtopInstanceStr]context can't be null.wait INNER mtopInstance init.");
                    }
                } catch (Exception unused16) {
                    v.c("[fetchRemoteMtopInstanceStr]parse fetchRemoteMtopInstanceStr error, fetchRemoteMtopInstanceStr=", strA34);
                }
            }
            strA35 = a("removePrelimitOfLogin", "");
            if (c3.e(strA35)) {
                try {
                    this.H = Boolean.parseBoolean(strA35);
                } catch (Exception unused17) {
                    v.c("[removePreLimitOfLoginStr]parse removePreLimitOfLoginStr error, removePreLimitOfLoginStr=", strA35);
                }
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                StringBuilder sbA19 = androidx.appcompat.view.a.a("[removePreLimitOfLogin]remote removePreLimitOfLogin=", strA35, ", remove=");
                sbA19.append(this.H);
                TBSdkLog.f(sbA19.toString());
            }
            strA36 = a("checkLoginStatus", "");
            if (c3.e(strA36)) {
                try {
                    this.I = Boolean.parseBoolean(strA36);
                } catch (Exception unused18) {
                    v.c("[checkLoginStatusStr]parse checkLoginStatusStr error, checkLoginStatusStr=", strA36);
                }
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                StringBuilder sbA20 = androidx.appcompat.view.a.a("[checkLoginStatusStr]remote checkLoginStatusStr=", strA36, ", remove=");
                sbA20.append(this.I);
                TBSdkLog.f(sbA20.toString());
            }
            strA37 = a("headerCutThreshold", "");
            if (c3.e(strA37)) {
                try {
                    i = Integer.parseInt(strA37);
                    if (i > 0 && i != this.u) {
                        this.u = i;
                    }
                    mtopInstance9 = Mtop.instance("INNER", (Context) null);
                    if (mtopInstance9.f().e != null) {
                        b bVarB21 = b.b();
                        Context context21 = mtopInstance9.f().e;
                        bVarB21.getClass();
                        b.c(context21, "MtopConfigStore", "", "headerCutThreshold", strA37);
                    } else {
                        TBSdkLog.c("[setHeaderCutThreshold]context can't be null.wait INNER mtopInstance init.");
                    }
                } catch (Exception unused19) {
                    v.c("[setHeaderCutThreshold]parse headerCutThresholdConfig error,headerCutThresholdConfig=", strA37);
                }
            }
            strA38 = a("useSecurityAdapter", "");
            if (c3.e(strA38)) {
                try {
                    i2 = Integer.parseInt(strA38);
                    if (i2 != this.y) {
                        this.y = i2;
                        mtopInstance10 = Mtop.instance("INNER", (Context) null);
                        if (mtopInstance10.f().e != null) {
                            b bVarB22 = b.b();
                            Context context22 = mtopInstance10.f().e;
                            bVarB22.getClass();
                            b.c(context22, "MtopConfigStore", "", "useSecurityAdapter", strA38);
                        } else {
                            TBSdkLog.c("[useSecurityAdapter]context can't be null.wait INNER mtopInstance init.");
                        }
                    }
                } catch (Exception unused20) {
                    v.c("[useSecurityAdapter]parse useSecAdapterConfig error,useSecAdapterConfig=", strA38);
                }
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                StringBuilder sbA21 = androidx.appcompat.view.a.a("[useSecurityAdapter]remote useSecurityAdapterSwitchConfig=", strA38, ",useSecurityAdapter=");
                sbA21.append(this.y);
                TBSdkLog.f(sbA21.toString());
            }
            strA39 = a(OConstant.DIMEN_INDEX_UPDATE_RESPONSE_HEADER, "");
            if (c3.e(strA39)) {
                try {
                    zEqualsIgnoreCase = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA39);
                    if (zEqualsIgnoreCase != this.D) {
                        this.D = zEqualsIgnoreCase;
                        mtopInstance11 = Mtop.instance("INNER", (Context) null);
                        if (mtopInstance11.f().e != null) {
                            b bVarB23 = b.b();
                            Context context23 = mtopInstance11.f().e;
                            bVarB23.getClass();
                            b.c(context23, "MtopConfigStore", "", OConstant.DIMEN_INDEX_UPDATE_RESPONSE_HEADER, strA39);
                        } else {
                            TBSdkLog.c("[responseHeader]context can't be null.wait INNER mtopInstance init.");
                        }
                    }
                } catch (Throwable unused21) {
                    v.c("[responseHeader]parse responseHeader error,responseHeaderConfig=", strA39);
                }
            }
            strA40 = a("isWidgetUseLocalData", "");
            if (c3.e(strA40)) {
                this.O = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA40);
                if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    StringBuilder sbA22 = androidx.appcompat.view.a.a("[setWidgetUseLocalData]remote isWidgetUseLocalData=", strA40, ",enable=");
                    sbA22.append(this.O);
                    TBSdkLog.f(sbA22.toString());
                }
                try {
                    mtopInstance12 = Mtop.instance("INNER", (Context) null);
                    if (mtopInstance12.f().e != null) {
                        b bVarB24 = b.b();
                        Context context24 = mtopInstance12.f().e;
                        bVarB24.getClass();
                        b.c(context24, "MtopConfigStore", "", "isWidgetUseLocalData", strA40);
                    } else {
                        TBSdkLog.c("[setWidgetUseLocalData]context can't be null.wait INNER mtopInstance init.");
                    }
                } catch (Exception unused22) {
                    v.c("[setWidgetUseLocalData]parse setWidgetUseLocalData error,setWidgetUseLocalData=", strA40);
                }
            }
            strA41 = a("commitMtopCustomStats", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            if (c3.e(strA41)) {
                try {
                    this.Y = Boolean.parseBoolean(strA41);
                } catch (Exception unused23) {
                    v.c("[commitMtopCustomStats]parse commitMtopCustomStats error, commitMtopCustomStats=", strA41);
                }
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                StringBuilder sbA23 = androidx.fragment.app.a.a(128, "[setOtherConfigItemKey] individualApiLockInterval =");
                sbA23.append(this.l);
                sbA23.append(", degradeApiCacheList =");
                sbA23.append(this.m);
                sbA23.append(", removeCacheBlockList =");
                sbA23.append(this.n);
                sbA23.append(", degradeBizErrorMappingApiList =");
                sbA23.append(this.o);
                sbA23.append(", errorMappingMsg =");
                sbA23.append(this.w);
                sbA23.append(", commitMtopCustomStats =");
                sbA23.append(this.Y);
                TBSdkLog.f(sbA23.toString());
            }
        }
        TBSdkLog.i("mtopsdk.SwitchConfigUtil", null, "[getSwitchConfigByGroupName] MtopConfigListener is null");
        configs = null;
        this.a = configs;
        logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.h(logEnable)) {
            TBSdkLog.f("[updateRemoteConfig] configItemsMap=" + this.a);
        }
        if (this.a == null) {
            return;
        }
        strA = a("enableErrorCodeMapping", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        this.b = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(strA);
        if (TBSdkLog.h(logEnable)) {
            StringBuilder sbA24 = androidx.appcompat.view.a.a("[setEnableErrorCodeMapping]remote enableErrorCodeMappingConfig=", strA, ",enableErrorCodeMapping=");
            sbA24.append(this.b);
            TBSdkLog.f(sbA24.toString());
        }
        strA2 = a("enableBizErrorCodeMapping", "false");
        this.c = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(strA2);
        if (TBSdkLog.h(logEnable)) {
            StringBuilder sbA25 = androidx.appcompat.view.a.a("[setEnableBizErrorCodeMapping]remote enableBizErrorCodeMappingConfig=", strA2, ",enableBizErrorCodeMapping=");
            sbA25.append(this.c);
            TBSdkLog.f(sbA25.toString());
        }
        strA3 = a("enableSpdy", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        this.e = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(strA3);
        if (TBSdkLog.h(logEnable)) {
            StringBuilder sbA26 = androidx.appcompat.view.a.a("[setEnableSpdy]remote spdySwitchConfig=", strA3, ",enableSpdy=");
            sbA26.append(this.e);
            TBSdkLog.f(sbA26.toString());
        }
        strA4 = a("enableSsl", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        this.f = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(strA4);
        if (TBSdkLog.h(logEnable)) {
            StringBuilder sbA27 = androidx.appcompat.view.a.a("[setEnableSsl]remote spdySslSwitchConfig=", strA4, ",enableSsl=");
            sbA27.append(this.f);
            TBSdkLog.f(sbA27.toString());
        }
        strA5 = a("enableCache", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        this.g = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA5);
        if (TBSdkLog.h(logEnable)) {
            StringBuilder sbA28 = androidx.appcompat.view.a.a("[setEnableCache]remote cacheSwitchConfig=", strA5, ",enableCache=");
            sbA28.append(this.g);
            TBSdkLog.f(sbA28.toString());
        }
        strA6 = a("enableProperty", "false");
        this.h = !"false".equalsIgnoreCase(strA6);
        if (TBSdkLog.h(logEnable)) {
            StringBuilder sbA29 = androidx.appcompat.view.a.a("[setEnableProperty]remote mtopsdkPropertySwitchConfig=", strA6, ",enableProperty=");
            sbA29.append(this.h);
            TBSdkLog.f(sbA29.toString());
        }
        strA7 = a("degradeToSQLite", "false");
        this.i = !"false".equalsIgnoreCase(strA7);
        if (TBSdkLog.h(logEnable)) {
            StringBuilder sbA30 = androidx.appcompat.view.a.a("[setDegradeToSQLite]remote degradeToSQLiteConfig=", strA7, ",degradeToSQLite=");
            sbA30.append(this.i);
            TBSdkLog.f(sbA30.toString());
        }
        strA8 = a("enableNewExecutor", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        this.j = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA8);
        if (TBSdkLog.h(logEnable)) {
            StringBuilder sbA31 = androidx.appcompat.view.a.a("[setEnableNewExecutor]remote enableNewExecutorConfig=", strA8, ",enableNewExecutor=");
            sbA31.append(this.j);
            TBSdkLog.f(sbA31.toString());
        }
        strA9 = a("apiLockInterval", null);
        if (c3.e(strA9)) {
            this.k = Long.parseLong(strA9);
        }
        logEnable2 = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.h(logEnable2)) {
            StringBuilder sbA32 = androidx.appcompat.view.a.a("[setApiLockInterval]remote apiLockIntervalConfig=", strA9, ",apiLockInterval=");
            sbA32.append(this.k);
            TBSdkLog.f(sbA32.toString());
        }
        strA10 = a("openPrefetch", "false");
        this.z = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA10);
        if (TBSdkLog.h(logEnable2)) {
            StringBuilder sbA110 = androidx.appcompat.view.a.a("[setPrefetch]remote openPrefetchConfig=", strA10, ",prefetch=");
            sbA110.append(this.z);
            TBSdkLog.f(sbA110.toString());
        }
        strA11 = a("enableFullTraceId", "false");
        this.L = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA11);
        if (TBSdkLog.h(logEnable2)) {
            StringBuilder sbA111 = androidx.appcompat.view.a.a("[setFullTraceIdEnable]remote fullTraceIdConfig=", strA11, ",enable=");
            sbA111.append(this.L);
            TBSdkLog.f(sbA111.toString());
        }
        strA12 = a("enableFalcoId", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        this.M = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA12);
        if (TBSdkLog.h(logEnable2)) {
            StringBuilder sbA112 = androidx.appcompat.view.a.a("[setFalcoIdEnable]remote falcoIdConfig=", strA12, ",enable=");
            sbA112.append(this.M);
            TBSdkLog.f(sbA112.toString());
        }
        strA13 = a("addReferer", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        this.T = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA13);
        if (TBSdkLog.h(logEnable2)) {
            StringBuilder sbA113 = androidx.appcompat.view.a.a("[addReferer]remote addRefererField=", strA13, ",addRefererField=");
            sbA113.append(this.T);
            TBSdkLog.f(sbA113.toString());
        }
        strA14 = a("enableExtDataAlignIos", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        if (c3.e(strA14)) {
            str = "[dynamicInjectMtopInstance]remote dynamicInjectMtopInstance=";
            this.P = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA14);
            if (TBSdkLog.h(logEnable2)) {
                StringBuilder sbA114 = androidx.appcompat.view.a.a("[setExtTypeAlignIosConfig]remote extTypeAlignIosConfig=", strA14, ",enable=");
                sbA114.append(this.P);
                TBSdkLog.f(sbA114.toString());
            }
            mtopInstance24 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance24.f().e != null) {
                b bVarB25 = b.b();
                Context context25 = mtopInstance24.f().e;
                bVarB25.getClass();
                b.c(context25, "MtopConfigStore", "", "enableExtDataAlignIos", strA14);
            } else {
                TBSdkLog.c("[extTypeAlignIosConfig]context can't be null.wait INNER mtopInstance init.");
            }
        } else {
            str = "[dynamicInjectMtopInstance]remote dynamicInjectMtopInstance=";
            str2 = "[optH5LoginTimeout]remote optH5LoginTimeout=";
        }
        mtopInstance23 = Mtop.instance("INNER", (Context) null);
        if (mtopInstance23.f().e != null) {
            b bVarB26 = b.b();
            Context context26 = mtopInstance23.f().e;
            bVarB26.getClass();
            b.c(context26, "MtopConfigStore", "", "openPrefetch", strA10);
        } else {
            TBSdkLog.c("[prefetch]context can't be null.wait INNER mtopInstance init.");
        }
        strA15 = a("processBgMethodNew", "");
        if (c3.e(strA15)) {
            this.C = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA15);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                StringBuilder sbA115 = androidx.appcompat.view.a.a("[setPrefetch]remote openPrefetchConfig=", strA10, ",prefetch=");
                sbA115.append(this.z);
                TBSdkLog.f(sbA115.toString());
            }
            mtopInstance22 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance22.f().e != null) {
                b bVarB27 = b.b();
                Context context27 = mtopInstance22.f().e;
                bVarB27.getClass();
                b.c(context27, "MtopConfigStore", "", "processBgMethodNew", strA15);
            } else {
                TBSdkLog.c("[processBgMethodNew]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA16 = a("enableChannelLazy", "");
        if (c3.e(strA16)) {
            this.N = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA16);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                StringBuilder sbA116 = androidx.appcompat.view.a.a("[setChannelLazyConfig]remote channelLazyConfig=", strA16, ",enable=");
                sbA116.append(this.N);
                TBSdkLog.f(sbA116.toString());
            }
            mtopInstance21 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance21.f().e != null) {
                b bVarB28 = b.b();
                Context context28 = mtopInstance21.f().e;
                bVarB28.getClass();
                b.c(context28, "MtopConfigStore", "", "enableChannelLazy", strA16);
            } else {
                TBSdkLog.c("[enableChannelLazy]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA17 = a("antiAttackWaitInterval", null);
        if (c3.e(strA17)) {
            this.x = Long.parseLong(strA17);
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sbA117 = androidx.appcompat.view.a.a("[setAntiAttackWaitInterval]remote antiAttackWaitIntervalConfig=", strA17, ",antiAttackWaitInterval=");
            sbA117.append(this.x);
            TBSdkLog.f(sbA117.toString());
        }
        strA18 = a("bizErrorMappingCodeLength", null);
        if (c3.e(strA18)) {
            this.d = Long.parseLong(strA18);
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sbA118 = androidx.appcompat.view.a.a("[setBizErrorMappingCodeLength]remote bizErrorMappingCodeLengthConfig=", strA18, ",bizErrorMappingCodeLength=");
            sbA118.append(this.d);
            TBSdkLog.f(sbA118.toString());
        }
        this.l = a("individualApiLockInterval", "");
        this.m = a("degradeApiCacheList", "");
        this.n = a("removeCacheBlockList", "");
        this.o = a("degradeBizErrorMappingApiList", "");
        this.w = a("errorMappingMsg", "");
        strA19 = a("enableLongParamOptimize", "");
        if (c3.e(strA19)) {
            z = Boolean.parseBoolean(strA19);
            if (z != this.p) {
                this.p = z;
                mtopInstance = Mtop.instance("INNER", (Context) null);
                if (mtopInstance.f().e != null) {
                    b bVarB29 = b.b();
                    Context context29 = mtopInstance.f().e;
                    bVarB29.getClass();
                    b.c(context29, "MtopConfigStore", "", "enableLongParamOptimize", strA19);
                } else {
                    TBSdkLog.c("[setEnableLongParamOptimize]context can't be null.wait INNER mtopInstance init.");
                }
            }
        }
        strA20 = a("switchGetToPostApiList", "");
        if (c3.e(strA20)) {
            this.q = strA20;
            mtopInstance20 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance20.f().e != null) {
                b bVarB30 = b.b();
                Context context30 = mtopInstance20.f().e;
                String str11 = this.q;
                bVarB30.getClass();
                b.c(context30, "MtopConfigStore", "", "switchGetToPostApiList", str11);
            } else {
                TBSdkLog.c("[setAllowSwitchToPostApiList]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA21 = a("prefetchExpiredTimeApiList", "");
        if (c3.e(strA21)) {
            this.v = strA21;
            mtopInstance19 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance19.f().e != null) {
                b bVarB31 = b.b();
                Context context31 = mtopInstance19.f().e;
                String str12 = this.v;
                bVarB31.getClass();
                b.c(context31, "MtopConfigStore", "", "prefetchExpiredTimeApiList", str12);
            } else {
                TBSdkLog.c("[allowCustomPrefetchExpiredTimeApiList]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA22 = a("allowPageUrlCutApiList", "");
        if (c3.e(strA22)) {
            this.r = strA22;
            mtopInstance18 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance18.f().e != null) {
                b bVarB32 = b.b();
                Context context32 = mtopInstance18.f().e;
                String str13 = this.r;
                bVarB32.getClass();
                b.c(context32, "MtopConfigStore", "", "allowPageUrlCutApiList", str13);
            } else {
                TBSdkLog.c("[setAllowPageUrlCutApiList]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA23 = a("allowRefererCutApiList", "");
        if (c3.e(strA23)) {
            this.s = strA23;
            mtopInstance17 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance17.f().e != null) {
                b bVarB33 = b.b();
                Context context33 = mtopInstance17.f().e;
                String str14 = this.s;
                bVarB33.getClass();
                b.c(context33, "MtopConfigStore", "", "allowRefererCutApiList", str14);
            } else {
                TBSdkLog.c("[setAllowRefererCutApiList]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA24 = a("switchToPostThreshold", "");
        if (c3.e(strA24)) {
            j = Long.parseLong(strA24);
            if (j > 0) {
                this.t = j;
            }
            mtopInstance2 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance2.f().e != null) {
                b bVarB110 = b.b();
                Context context110 = mtopInstance2.f().e;
                bVarB110.getClass();
                b.c(context110, "MtopConfigStore", "", "switchToPostThreshold", strA24);
            } else {
                TBSdkLog.c("[setSwitchToPostThreshold]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA25 = a("mtopSignDegradedApiList", "");
        if (c3.e(strA25)) {
            this.Q = strA25;
            mtopInstance16 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance16.f().e != null) {
                b bVarB111 = b.b();
                Context context111 = mtopInstance16.f().e;
                String str15 = this.Q;
                bVarB111.getClass();
                b.c(context111, "MtopConfigStore", "", "mtopSignDegradedApiList", str15);
            } else {
                TBSdkLog.c("[setSignDegradedApiList]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA26 = a("mtopSignDegradedApiList2", "");
        if (c3.e(strA26)) {
            this.V = strA26;
            mtopInstance15 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance15.f().e != null) {
                b bVarB112 = b.b();
                Context context112 = mtopInstance15.f().e;
                String str16 = this.V;
                bVarB112.getClass();
                b.c(context112, "MtopConfigStore", "", "mtopSignDegradedApiList2", str16);
            } else {
                TBSdkLog.c("[setSignDegradedApiList2]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA27 = a("jsBridgeTimeoutApiList", "");
        if (c3.e(strA27)) {
            this.R = strA27;
            mtopInstance14 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance14.f().e != null) {
                b bVarB113 = b.b();
                Context context113 = mtopInstance14.f().e;
                String str17 = this.R;
                bVarB113.getClass();
                b.c(context113, "MtopConfigStore", "", "jsBridgeTimeoutApiList", str17);
            } else {
                TBSdkLog.c("[setJsBridgeTimeoutApiList]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA28 = a("zstdApiList", "");
        if (c3.e(strA28)) {
            this.S = strA28;
            mtopInstance13 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance13.f().e != null) {
                b bVarB114 = b.b();
                Context context114 = mtopInstance13.f().e;
                String str18 = this.S;
                bVarB114.getClass();
                b.c(context114, "MtopConfigStore", "", "zstdApiList", str18);
            } else {
                TBSdkLog.c("[setSupportZstdApiList]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA29 = a("allowRemoveDeviceInfo", "");
        if (c3.e(strA29)) {
            this.E = Boolean.parseBoolean(strA29);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.f("[allowRemoveDeviceInfo]remote allowRemoveDeviceInfo=" + strA29 + ",allow=" + this.E);
            }
            mtopInstance3 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance3.f().e != null) {
                b bVarB115 = b.b();
                Context context115 = mtopInstance3.f().e;
                bVarB115.getClass();
                b.c(context115, "MtopConfigStore", "", "allowRemoveDeviceInfo", strA29);
            } else {
                TBSdkLog.c("[setRemoveDeviceInfo]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA30 = a("allowRemoveWifiInfo", "");
        if (c3.e(strA30)) {
            this.U = Boolean.parseBoolean(strA30);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.f("[removeWifiInfo]remote removeWifiInfo=" + strA30 + ",allow=" + this.U);
            }
            mtopInstance4 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance4.f().e != null) {
                b bVarB116 = b.b();
                Context context116 = mtopInstance4.f().e;
                bVarB116.getClass();
                b.c(context116, "MtopConfigStore", "", "allowRemoveWifiInfo", strA30);
            } else {
                TBSdkLog.c("[removeWifiInfo]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA31 = a("opt_h5_login_timeout", "");
        if (c3.e(strA31)) {
            this.W = Boolean.parseBoolean(strA31);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.f(str2 + strA31 + ",allow=" + this.W);
            }
            mtopInstance5 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance5.f().e != null) {
                b bVarB117 = b.b();
                Context context117 = mtopInstance5.f().e;
                bVarB117.getClass();
                b.c(context117, "MtopConfigStore", "", "opt_h5_login_timeout", strA31);
            } else {
                TBSdkLog.c("[optH5LoginTimeout]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA32 = a("uaAddDeviceType", "");
        if (c3.e(strA32)) {
            this.X = Boolean.parseBoolean(strA32);
            mtopInstance6 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance6.f().e != null) {
                b bVarB118 = b.b();
                Context context118 = mtopInstance6.f().e;
                bVarB118.getClass();
                b.c(context118, "MtopConfigStore", "", "uaAddDeviceType", strA32);
            } else {
                TBSdkLog.c("[uaAddDeviceType]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA33 = a("dynamicInjectMtopInstance", "");
        if (c3.e(strA33)) {
            this.F = Boolean.parseBoolean(strA33);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.f(str + strA33 + ",allow=" + this.F);
            }
            mtopInstance7 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance7.f().e != null) {
                b bVarB119 = b.b();
                Context context119 = mtopInstance7.f().e;
                bVarB119.getClass();
                b.c(context119, "MtopConfigStore", "", "dynamicInjectMtopInstance", strA33);
            } else {
                TBSdkLog.c("[dynamicInjectMtopInstanceStr]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA34 = a("fetchRemoteMtopInstance", "");
        if (c3.e(strA34)) {
            this.G = Boolean.parseBoolean(strA34);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.f("[fetchRemoteMtopInstance]remote fetchRemoteMtopInstance=" + strA34 + ",allow=" + this.G);
            }
            mtopInstance8 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance8.f().e != null) {
                b bVarB210 = b.b();
                Context context210 = mtopInstance8.f().e;
                bVarB210.getClass();
                b.c(context210, "MtopConfigStore", "", "fetchRemoteMtopInstance", strA34);
            } else {
                TBSdkLog.c("[fetchRemoteMtopInstanceStr]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA35 = a("removePrelimitOfLogin", "");
        if (c3.e(strA35)) {
            this.H = Boolean.parseBoolean(strA35);
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sbA119 = androidx.appcompat.view.a.a("[removePreLimitOfLogin]remote removePreLimitOfLogin=", strA35, ", remove=");
            sbA119.append(this.H);
            TBSdkLog.f(sbA119.toString());
        }
        strA36 = a("checkLoginStatus", "");
        if (c3.e(strA36)) {
            this.I = Boolean.parseBoolean(strA36);
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sbA210 = androidx.appcompat.view.a.a("[checkLoginStatusStr]remote checkLoginStatusStr=", strA36, ", remove=");
            sbA210.append(this.I);
            TBSdkLog.f(sbA210.toString());
        }
        strA37 = a("headerCutThreshold", "");
        if (c3.e(strA37)) {
            i = Integer.parseInt(strA37);
            if (i > 0) {
                this.u = i;
            }
            mtopInstance9 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance9.f().e != null) {
                b bVarB211 = b.b();
                Context context211 = mtopInstance9.f().e;
                bVarB211.getClass();
                b.c(context211, "MtopConfigStore", "", "headerCutThreshold", strA37);
            } else {
                TBSdkLog.c("[setHeaderCutThreshold]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA38 = a("useSecurityAdapter", "");
        if (c3.e(strA38)) {
            i2 = Integer.parseInt(strA38);
            if (i2 != this.y) {
                this.y = i2;
                mtopInstance10 = Mtop.instance("INNER", (Context) null);
                if (mtopInstance10.f().e != null) {
                    b bVarB212 = b.b();
                    Context context212 = mtopInstance10.f().e;
                    bVarB212.getClass();
                    b.c(context212, "MtopConfigStore", "", "useSecurityAdapter", strA38);
                } else {
                    TBSdkLog.c("[useSecurityAdapter]context can't be null.wait INNER mtopInstance init.");
                }
            }
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sbA211 = androidx.appcompat.view.a.a("[useSecurityAdapter]remote useSecurityAdapterSwitchConfig=", strA38, ",useSecurityAdapter=");
            sbA211.append(this.y);
            TBSdkLog.f(sbA211.toString());
        }
        strA39 = a(OConstant.DIMEN_INDEX_UPDATE_RESPONSE_HEADER, "");
        if (c3.e(strA39)) {
            zEqualsIgnoreCase = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA39);
            if (zEqualsIgnoreCase != this.D) {
                this.D = zEqualsIgnoreCase;
                mtopInstance11 = Mtop.instance("INNER", (Context) null);
                if (mtopInstance11.f().e != null) {
                    b bVarB213 = b.b();
                    Context context213 = mtopInstance11.f().e;
                    bVarB213.getClass();
                    b.c(context213, "MtopConfigStore", "", OConstant.DIMEN_INDEX_UPDATE_RESPONSE_HEADER, strA39);
                } else {
                    TBSdkLog.c("[responseHeader]context can't be null.wait INNER mtopInstance init.");
                }
            }
        }
        strA40 = a("isWidgetUseLocalData", "");
        if (c3.e(strA40)) {
            this.O = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(strA40);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                StringBuilder sbA212 = androidx.appcompat.view.a.a("[setWidgetUseLocalData]remote isWidgetUseLocalData=", strA40, ",enable=");
                sbA212.append(this.O);
                TBSdkLog.f(sbA212.toString());
            }
            mtopInstance12 = Mtop.instance("INNER", (Context) null);
            if (mtopInstance12.f().e != null) {
                b bVarB214 = b.b();
                Context context214 = mtopInstance12.f().e;
                bVarB214.getClass();
                b.c(context214, "MtopConfigStore", "", "isWidgetUseLocalData", strA40);
            } else {
                TBSdkLog.c("[setWidgetUseLocalData]context can't be null.wait INNER mtopInstance init.");
            }
        }
        strA41 = a("commitMtopCustomStats", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        if (c3.e(strA41)) {
            this.Y = Boolean.parseBoolean(strA41);
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sbA213 = androidx.fragment.app.a.a(128, "[setOtherConfigItemKey] individualApiLockInterval =");
            sbA213.append(this.l);
            sbA213.append(", degradeApiCacheList =");
            sbA213.append(this.m);
            sbA213.append(", removeCacheBlockList =");
            sbA213.append(this.n);
            sbA213.append(", degradeBizErrorMappingApiList =");
            sbA213.append(this.o);
            sbA213.append(", errorMappingMsg =");
            sbA213.append(this.w);
            sbA213.append(", commitMtopCustomStats =");
            sbA213.append(this.Y);
            TBSdkLog.f(sbA213.toString());
        }
    }
}
