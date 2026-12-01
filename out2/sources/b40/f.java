package b40;

import aj1.j;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import c40.h;
import c40.l;
import com.alibaba.fastjson.JSON;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.InnerTrackUtil;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PopxListResult;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitPoplayer;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.common.util.s;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.utils.x;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(BaseConfigItem baseConfigItem, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1440750884")) {
            iSurgeon.surgeon$dispatch("-1440750884", new Object[]{baseConfigItem, map});
            return;
        }
        if (baseConfigItem != null) {
            try {
                for (Map.Entry entry : b.a(baseConfigItem).entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null && str.startsWith("cfg_")) {
                        map.put(str, (String) entry.getValue());
                    }
                }
            } catch (Throwable th) {
                l.b("PoplayerTrack_addConfigDiagnosticField", th);
            }
        }
    }

    public static void b(BaseConfigItem baseConfigItem, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-869948746")) {
            iSurgeon.surgeon$dispatch("-869948746", new Object[]{baseConfigItem, map});
            return;
        }
        if (baseConfigItem != null) {
            try {
                String str = baseConfigItem.params;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                InnerTrackUtil.putTrackParam(map, JSON.parseObject(str));
            } catch (Throwable th) {
                l.b("PoplayerTrack_addTrackField", th);
                LogUtil.e("PoplayerTrack", th, new Object[0]);
            }
        }
    }

    public static String c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1273372810")) {
            return (String) iSurgeon.surgeon$dispatch("1273372810", new Object[]{str});
        }
        return TextUtils.isEmpty(str) ? "0" : str;
    }

    public static String d() {
        ke.f fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1956228605")) {
            return (String) iSurgeon.surgeon$dispatch("-1956228605", new Object[0]);
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1968485196")) {
                fVar = (ke.f) iSurgeon2.surgeon$dispatch("1968485196", new Object[0]);
            } else {
                ke.f fVarR = AEHouyiProcessor.s().r();
                fVar = fVarR instanceof ke.f ? fVarR : null;
            }
            ke.f fVarA = ke.g.a(fVar);
            return fVarA != null ? fVarA.getPage() : InitPoplayer.TAG;
        } catch (Throwable th) {
            l.b("PoplayerTrack_getPage", th);
            LogUtil.e("PoplayerTrack", th, new Object[0]);
            return InitPoplayer.TAG;
        }
    }

    public static String e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671106557")) {
            return (String) iSurgeon.surgeon$dispatch("-1671106557", new Object[]{str});
        }
        if (x.c(str)) {
            return null;
        }
        try {
            String strD = s.d(str);
            return strD != null ? strD.replace('.', '_') : strD;
        } catch (Exception e) {
            l.a("PoplayerTrack_getPageNameFromUrl", e);
            LogUtil.e("PoplayerTrack", "on get page name", e, new Object[0]);
            return str;
        }
    }

    public static void f(PopRequest popRequest, String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1298729251")) {
            iSurgeon.surgeon$dispatch("1298729251", new Object[]{popRequest, str, map});
            return;
        }
        try {
            k(popRequest, str, map);
        } catch (Throwable th) {
            l.b("PoplayerTrack_track", th);
            LogUtil.d("PoplayerTrack", "trackImpl occur error", th);
        }
    }

    public static void g(PopRequest popRequest, String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "835721467")) {
            iSurgeon.surgeon$dispatch("835721467", new Object[]{popRequest, str, map});
            return;
        }
        HashMap map2 = new HashMap();
        if (str == null) {
            str = "NULL";
        }
        map2.put("reason", str);
        if (map != null) {
            map2.putAll(map);
        }
        a(k.v(popRequest), map2);
        f(popRequest, "AEPLCheckActivityResult", map2);
    }

    public static void h(BaseConfigItem baseConfigItem, String str) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1086744276")) {
            iSurgeon.surgeon$dispatch("-1086744276", new Object[]{baseConfigItem, str});
            return;
        }
        HashMap map = new HashMap();
        if (baseConfigItem == null || (str2 = baseConfigItem.trackUuid) == null) {
            str2 = "NULL";
        }
        map.put("uuid", str2);
        if (str == null) {
            str = "NULL";
        }
        map.put("reason", str);
        b(baseConfigItem, map);
        a(baseConfigItem, map);
        f(null, "AEPLCheckActivityResult", map);
    }

    public static void i(BaseConfigItem baseConfigItem) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-606505134")) {
            iSurgeon.surgeon$dispatch("-606505134", new Object[]{baseConfigItem});
            return;
        }
        HashMap map = new HashMap();
        if (baseConfigItem == null || (str = baseConfigItem.trackUuid) == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        map.put("uuid", str);
        b(baseConfigItem, map);
        a(baseConfigItem, map);
        f(null, "AEPLCheckActivityResultValid", map);
    }

    public static void j(PopxListResult popxListResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370797871")) {
            iSurgeon.surgeon$dispatch("1370797871", new Object[]{popxListResult});
            return;
        }
        if (popxListResult == null || TextUtils.isEmpty(popxListResult.globalTrack)) {
            return;
        }
        try {
            ((com.alibaba.arch.e) hh0.a.a()).b.execute(new e(popxListResult.globalTrack, 0));
        } catch (Throwable th) {
            l.b("PoplayerTrack_trackGlobalTrack_dispatch", th);
            LogUtil.e("PoplayerTrack", "trackGlobalTrack dispatch", th, new Object[0]);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x023a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0242  */
    /* JADX WARN: Code duplicated, block: B:112:0x024a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0252  */
    /* JADX WARN: Code duplicated, block: B:116:0x025a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0262  */
    /* JADX WARN: Code duplicated, block: B:120:0x026d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0277  */
    /* JADX WARN: Code duplicated, block: B:123:0x0284  */
    /* JADX WARN: Code duplicated, block: B:125:0x028a  */
    /* JADX WARN: Code duplicated, block: B:126:0x028c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0298  */
    /* JADX WARN: Code duplicated, block: B:129:0x029a  */
    /* JADX WARN: Code duplicated, block: B:131:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:136:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:139:0x02be  */
    /* JADX WARN: Code duplicated, block: B:140:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:143:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:144:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:147:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:150:0x02db  */
    /* JADX WARN: Code duplicated, block: B:151:0x02de  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:160:0x0300  */
    /* JADX WARN: Code duplicated, block: B:163:0x0311 A[Catch: all -> 0x0367, TryCatch #2 {all -> 0x0367, blocks: (B:161:0x030d, B:163:0x0311, B:169:0x032e, B:172:0x0335, B:174:0x033f, B:175:0x0348, B:176:0x035e, B:164:0x0319, B:166:0x0326), top: B:186:0x030d }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0319 A[Catch: all -> 0x0367, TryCatch #2 {all -> 0x0367, blocks: (B:161:0x030d, B:163:0x0311, B:169:0x032e, B:172:0x0335, B:174:0x033f, B:175:0x0348, B:176:0x035e, B:164:0x0319, B:166:0x0326), top: B:186:0x030d }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0326 A[Catch: all -> 0x0367, TryCatch #2 {all -> 0x0367, blocks: (B:161:0x030d, B:163:0x0311, B:169:0x032e, B:172:0x0335, B:174:0x033f, B:175:0x0348, B:176:0x035e, B:164:0x0319, B:166:0x0326), top: B:186:0x030d }] */
    /* JADX WARN: Code duplicated, block: B:167:0x032b  */
    /* JADX WARN: Code duplicated, block: B:174:0x033f A[Catch: all -> 0x0367, TryCatch #2 {all -> 0x0367, blocks: (B:161:0x030d, B:163:0x0311, B:169:0x032e, B:172:0x0335, B:174:0x033f, B:175:0x0348, B:176:0x035e, B:164:0x0319, B:166:0x0326), top: B:186:0x030d }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0348 A[Catch: all -> 0x0367, TryCatch #2 {all -> 0x0367, blocks: (B:161:0x030d, B:163:0x0311, B:169:0x032e, B:172:0x0335, B:174:0x033f, B:175:0x0348, B:176:0x035e, B:164:0x0319, B:166:0x0326), top: B:186:0x030d }] */
    /* JADX WARN: Code duplicated, block: B:184:0x01ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x030d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a8 A[Catch: Exception -> 0x00a6, TryCatch #3 {Exception -> 0x00a6, blocks: (B:27:0x009e, B:29:0x00a2, B:34:0x00b0, B:36:0x00b4, B:38:0x00bf, B:32:0x00a8), top: B:187:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:72:0x017c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0190 A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:63:0x013b, B:65:0x0141, B:67:0x014d, B:69:0x0158, B:82:0x01c6, B:73:0x017e, B:75:0x0184, B:77:0x0190, B:79:0x0199, B:80:0x01a0), top: B:181:0x013b }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0199 A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:63:0x013b, B:65:0x0141, B:67:0x014d, B:69:0x0158, B:82:0x01c6, B:73:0x017e, B:75:0x0184, B:77:0x0190, B:79:0x0199, B:80:0x01a0), top: B:181:0x013b }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:96:0x0206 A[Catch: Exception -> 0x020a, TryCatch #1 {Exception -> 0x020a, blocks: (B:88:0x01ee, B:91:0x01f9, B:94:0x0200, B:96:0x0206, B:99:0x020c, B:101:0x0212, B:103:0x0218), top: B:184:0x01ee }] */
    /* JADX WARN: Code duplicated, block: B:99:0x020c A[Catch: Exception -> 0x020a, TryCatch #1 {Exception -> 0x020a, blocks: (B:88:0x01ee, B:91:0x01f9, B:94:0x0200, B:96:0x0206, B:99:0x020c, B:101:0x0212, B:103:0x0218), top: B:184:0x01ee }] */
    public static void k(PopRequest popRequest, String str, Map<String, String> map) {
        String str2;
        String strE;
        ISurgeon iSurgeon;
        Activity activityR;
        Intent intent;
        String stringExtra;
        ISurgeon iSurgeon2;
        String strD;
        k kVarC;
        long jCurrentTimeMillis;
        ISurgeon iSurgeon3;
        String strC;
        String lowerCase;
        String str3;
        String str4;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "742723683")) {
            iSurgeon4.surgeon$dispatch("742723683", new Object[]{popRequest, str, map});
            return;
        }
        Map<String, String> map2 = map == null ? new HashMap() : map;
        map2.put("globalHouyiSDK", "1");
        map2.put("popTrackTag", "true");
        map2.put("fatigueTz", t30.a.b());
        if (map2.get("_lang") == null) {
            map2.put("_lang", LanguageUtil.getAppLanguage());
        }
        if (map2.get("shipTo") == null) {
            map2.put("shipTo", tg0.e.q().g());
        }
        if (popRequest != null) {
            map2.put("uuid", k.D(popRequest));
            map2.put("page", popRequest.d());
            BaseConfigItem baseConfigItemV = k.v(popRequest);
            boolean z = baseConfigItemV != null;
            if (z && (str4 = baseConfigItemV.type) != null) {
                map2.put("type", str4);
            }
            if (z) {
                try {
                    String str5 = baseConfigItemV.bizType;
                    if (str5 != null) {
                        map2.put("bizType", str5);
                    } else {
                        map2.put("bizType", "normalPop");
                    }
                    if (z && baseConfigItemV.params != null && IGlobalHouyiService.Constant.TYPE_WEBVIEW.equals(baseConfigItemV.type)) {
                        map2.put(DialogData.ActionBtn.ACTION_URL, Uri.decode(JSON.parseObject(baseConfigItemV.params).getString(DialogData.ActionBtn.ACTION_URL)));
                    }
                } catch (Exception e) {
                    l.a(TrackConst.HOUYI_TRACK, e);
                }
                b(baseConfigItemV, map2);
            } else {
                map2.put("bizType", "normalPop");
                if (z) {
                    map2.put(DialogData.ActionBtn.ACTION_URL, Uri.decode(JSON.parseObject(baseConfigItemV.params).getString(DialogData.ActionBtn.ACTION_URL)));
                }
                b(baseConfigItemV, map2);
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon5, "758324674")) {
            try {
                ke.f fVarR = AEHouyiProcessor.s().r();
                if (fVarR instanceof AEBasicActivity) {
                    ke.f fVarA = ke.g.a(fVarR);
                    if (fVarA == null) {
                        fVarA = fVarR;
                    }
                    String strD2 = "0.0.Poplayer.0";
                    if (fVarA != null && fVarA.getSpmTracker() != null) {
                        strD2 = fVarA.getSpmTracker().d("poplayer", InitSecurityBridge.BLANK_STRING);
                    }
                    if (fVarA != null) {
                        Map kvMap = fVarA.getKvMap();
                        if (kvMap != null) {
                            try {
                                if (kvMap.containsKey("spm-cnt")) {
                                    String str6 = (String) kvMap.get("spm-cnt");
                                    if (!TextUtils.isEmpty(str6)) {
                                        String[] strArrSplit = str6.split("\\.");
                                        if (strArrSplit.length >= 4) {
                                            strD2 = c(strArrSplit[0]) + '.' + c(strArrSplit[1]) + ".poplayer.0";
                                        }
                                    }
                                } else if (kvMap != null && kvMap.containsKey("renderUrl")) {
                                    str2 = (String) kvMap.get("renderUrl");
                                    strE = e(str2);
                                    if (str2 != null) {
                                        map2.put("pop_url", s.d(str2));
                                    }
                                    if (strE == null) {
                                        strE = ((AEBasicActivity) fVarR).getPage();
                                    }
                                    strD2 = c(((AEBasicActivity) fVarR).getSPM_A()) + '.' + c(strE) + ".poplayer.0";
                                }
                            } catch (Exception e2) {
                                e = e2;
                                l.a("PoplayerTrack_injectSpm", e);
                                LogUtil.e("PoplayerTrack", "on get spm-cnt", e, new Object[0]);
                            }
                        } else if (kvMap != null) {
                            str2 = (String) kvMap.get("renderUrl");
                            strE = e(str2);
                            if (str2 != null) {
                                map2.put("pop_url", s.d(str2));
                            }
                            if (strE == null) {
                                strE = ((AEBasicActivity) fVarR).getPage();
                            }
                            strD2 = c(((AEBasicActivity) fVarR).getSPM_A()) + '.' + c(strE) + ".poplayer.0";
                        }
                    }
                    map2.put("spm-cnt", strD2);
                    map2.put("pop_url", strD2);
                }
            } catch (Exception e3) {
                e = e3;
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-654960276")) {
                iSurgeon.surgeon$dispatch("-654960276", new Object[]{map2});
            } else {
                try {
                    activityR = AEHouyiProcessor.s().r();
                    if (activityR != null && (intent = activityR.getIntent()) != null) {
                        stringExtra = intent.getStringExtra(DialogData.ActionBtn.ACTION_URL);
                        if (stringExtra != null) {
                            map2.put("pop_url", stringExtra);
                        } else if (TextUtils.isEmpty(stringExtra) && intent.getData() != null) {
                            map2.put("pop_url", intent.getData().toString());
                        }
                    }
                } catch (Exception e4) {
                    l.a("PoplayerTrack_injectPopUrl", e4);
                    LogUtil.e("PoplayerTrack", "injectPopUrl", e4, new Object[0]);
                }
            }
            if (x.a(str, TrackConst.EVENT_POPLAYER_CLICK)) {
                j.c(d(), TrackConst.EVENT_POPLAYER_CLICK, map2);
                return;
            }
            if (x.a(str, TrackConst.EVENT_POPLAYER_CLOSE_CLICK)) {
                j.c(d(), TrackConst.EVENT_POPLAYER_CLOSE_CLICK, map2);
                return;
            }
            if (x.a(str, "Event_Popnotice_Close_Click")) {
                j.c(d(), "Event_Popnotice_Close_Click", map2);
                return;
            }
            j.e(str, map2);
            if (x.a(str, "AEPLDisplay")) {
                iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1739304821")) {
                    str3 = (String) iSurgeon3.surgeon$dispatch("-1739304821", new Object[]{popRequest});
                } else if (!(popRequest instanceof k)) {
                    strC = k.C(popRequest);
                    if (TextUtils.isEmpty(strC)) {
                        lowerCase = strC.toLowerCase();
                        lowerCase.getClass();
                        switch (lowerCase) {
                            case "floatnotice":
                                str3 = "Event_Floatnotice_Exposure";
                                break;
                            case "popnotice":
                                str3 = "Event_Popnotice_Exposure";
                                break;
                            case "snackbar":
                                str3 = "Event_SnackBar_Exposure";
                                break;
                            case "poplayer":
                                str3 = TrackConst.EVENT_POPLAYER_EXPOSURE;
                                break;
                            default:
                                str3 = "Event_PopUnknown_Exposure";
                                break;
                        }
                    } else {
                        str3 = TrackConst.EVENT_POPLAYER_EXPOSURE;
                    }
                } else {
                    str3 = "Event_PopUnknown_Exposure";
                }
                j.i("Houyi", str3, map2);
            }
            if (!x.a(str, "AEPLDisplay") || x.a(str, "AEPopLayerDisplay")) {
                iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1756104622")) {
                    iSurgeon2.surgeon$dispatch("1756104622", new Object[]{popRequest, map2});
                    return;
                }
                try {
                    if (popRequest instanceof k) {
                        kVarC = (k) popRequest;
                        strD = k.D(popRequest);
                    } else {
                        strD = map2.get("uuid");
                        if (TextUtils.isEmpty(strD)) {
                            kVarC = null;
                        } else {
                            kVarC = h.c(strD);
                        }
                    }
                    if (kVarC != null && !TextUtils.isEmpty(strD)) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        if (!AEBasePopLayerView.putExposeTimeIfAbsent(strD, jCurrentTimeMillis)) {
                            LogUtil.e("PoplayerTrack", "reportMtopExposeIfNeeded: exposeTime putIfAbsent failed", new Object[0]);
                            return;
                        }
                        HashMap map3 = new HashMap();
                        map3.put("exposeTime", Long.valueOf(jCurrentTimeMillis));
                        x30.e.h("expose", map3, kVarC);
                        return;
                    }
                    LogUtil.e("PoplayerTrack", "reportMtopExposeIfNeeded: popRequest or uuid is null", new Object[0]);
                } catch (Throwable th) {
                    l.b("PoplayerTrack_reportMtopExpose", th);
                    return;
                }
            }
            return;
        }
        iSurgeon5.surgeon$dispatch("758324674", new Object[]{map2});
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-654960276")) {
            iSurgeon.surgeon$dispatch("-654960276", new Object[]{map2});
        } else {
            activityR = AEHouyiProcessor.s().r();
            if (activityR != null) {
                stringExtra = intent.getStringExtra(DialogData.ActionBtn.ACTION_URL);
                if (stringExtra != null) {
                    map2.put("pop_url", stringExtra);
                } else if (TextUtils.isEmpty(stringExtra)) {
                    map2.put("pop_url", intent.getData().toString());
                }
            }
        }
        if (x.a(str, TrackConst.EVENT_POPLAYER_CLICK)) {
            j.c(d(), TrackConst.EVENT_POPLAYER_CLICK, map2);
            return;
        }
        if (x.a(str, TrackConst.EVENT_POPLAYER_CLOSE_CLICK)) {
            j.c(d(), TrackConst.EVENT_POPLAYER_CLOSE_CLICK, map2);
            return;
        }
        if (x.a(str, "Event_Popnotice_Close_Click")) {
            j.c(d(), "Event_Popnotice_Close_Click", map2);
            return;
        }
        j.e(str, map2);
        if (x.a(str, "AEPLDisplay")) {
            iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1739304821")) {
                str3 = (String) iSurgeon3.surgeon$dispatch("-1739304821", new Object[]{popRequest});
            } else if (!(popRequest instanceof k)) {
                strC = k.C(popRequest);
                if (TextUtils.isEmpty(strC)) {
                    lowerCase = strC.toLowerCase();
                    lowerCase.getClass();
                    switch (lowerCase) {
                        case -1032616908:
                            if (lowerCase.equals("floatnotice")) {
                            }
                            break;
                        case -816543639:
                            if (lowerCase.equals("popnotice")) {
                            }
                            break;
                        case 272623877:
                            if (lowerCase.equals("snackbar")) {
                            }
                            break;
                        case 664137120:
                            if (lowerCase.equals("poplayer")) {
                            }
                            break;
                        default:
                            break;
                    }
                    /*  JADX ERROR: Method code generation error
                        java.lang.NullPointerException: Switch insn not found in header
                        	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        */
                    /*
                        Method dump skipped, instruction units count: 910
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: b40.f.k(com.aliexpress.android.globalhouyi.layermanager.PopRequest, java.lang.String, java.util.Map):void");
                }

                public static void l(String str, String str2) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-902016989")) {
                        iSurgeon.surgeon$dispatch("-902016989", new Object[]{str, str2});
                        return;
                    }
                    HashMap mapB = androidx.appcompat.widget.k.b("popTrackTag", "true");
                    mapB.put("fatigueTz", t30.a.b());
                    if (!TextUtils.isEmpty(str2)) {
                        mapB.put("uuid", str2);
                    }
                    j.e("showPopByDataMonitor".concat(str), mapB);
                    AppMonitor.Counter.commit("showPopByDataMonitor", str, str2, 1.0d);
                }

                public static void m(PopRequest popRequest) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1377088397")) {
                        iSurgeon.surgeon$dispatch("-1377088397", new Object[]{popRequest});
                    } else {
                        f(popRequest, "AEPLUserClosePageAfterDisplayed", null);
                    }
                }

                public static void n(PopRequest popRequest) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "147295081")) {
                        iSurgeon.surgeon$dispatch("147295081", new Object[]{popRequest});
                    } else {
                        f(popRequest, "AEPLUserSwitchAppToBackground", null);
                    }
                }
            }
