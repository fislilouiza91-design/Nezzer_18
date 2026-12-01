package b30;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.Domain;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.info.pageControll.PopPageControlManager;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import t30.f;
import t30.h;
import t30.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd");

    public static void A(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367463439")) {
            iSurgeon.surgeon$dispatch("-1367463439", new Object[]{Long.valueOf(j)});
            return;
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU == null) {
                return;
            }
            h.f(j, "mock_time_travel");
            sharedPreferencesU.edit().putLong("mock_time_travel", j).apply();
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference putPersistentTimeTravelSec error.", th);
        }
    }

    public static void B(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2083319228")) {
            iSurgeon.surgeon$dispatch("2083319228", new Object[]{str, str2});
            return;
        }
        long j = j(str, str2);
        K(0L, i(str, str2));
        HashMap map = new HashMap(8);
        map.put("sp_key", "sp_global_houyi_info/" + i(str, str2));
        if (str == null) {
            str = "none_value";
        }
        map.put("pageName", str);
        if (str2 == null) {
            str2 = "none_value";
        }
        map.put("cfg_interactionType", str2);
        map.put("old_value", String.valueOf(j));
        map.put("new_value", "0");
        map.put("caller_tag", "PoplayerInfoSharePreference#resetCountWithPageUriAndLayerType");
        l30.b.a().c(map);
    }

    public static void C(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18003147")) {
            iSurgeon.surgeon$dispatch("18003147", new Object[]{str});
            return;
        }
        long jK = k(str);
        K(0L, "global_one_day_count_" + str);
        HashMap map = new HashMap(8);
        map.put("sp_key", "sp_global_houyi_info/global_one_day_count_" + str);
        if (str == null) {
            str = "none_value";
        }
        map.put("cfg_interactionType", str);
        map.put("old_value", String.valueOf(jK));
        map.put("new_value", "0");
        map.put("caller_tag", "PoplayerInfoSharePreference#resetGlobalShowCountOneDay");
        l30.b.a().c(map);
    }

    public static void D(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1603007319")) {
            iSurgeon.surgeon$dispatch("1603007319", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArrayS = s();
            int size = jSONArrayS == null ? 0 : jSONArrayS.size();
            if (jSONArrayS == null) {
                jSONArrayS = new JSONArray();
            }
            jSONArrayS.add(str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(PhotoPickerActivity.PHOTO_PICKER_LIST, jSONArrayS);
            jSONObject.put("date", e(PopLayer.m().f()));
            String string = jSONObject.toString();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "122727783")) {
                iSurgeon2.surgeon$dispatch("122727783", new Object[]{"per_day_uuid_list", string});
            } else {
                try {
                    SharedPreferences sharedPreferencesU = u();
                    if (sharedPreferencesU != null) {
                        h.l("per_day_uuid_list", string);
                        sharedPreferencesU.edit().putString("per_day_uuid_list", string).apply();
                    }
                } catch (Throwable th) {
                    f.h("PoplayerInfoSharePreference updateStringData error.", th);
                }
            }
            HashMap map = new HashMap(8);
            map.put("uuid", str);
            map.put("sp_key", "sp_global_houyi_info/per_day_uuid_list");
            map.put("old_value", String.valueOf(size));
            map.put("new_value", String.valueOf(jSONArrayS.size()));
            map.put("caller_tag", "PoplayerInfoSharePreference#savePerDayActivityOneTimeList");
            l30.b.a().c(map);
        } catch (Exception e) {
            e.printStackTrace();
            f.h("PoplayerInfoSharePreference savePerDayActivityOneTimeList error.", e);
        }
    }

    public static void E(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "821471014")) {
            iSurgeon.surgeon$dispatch("821471014", new Object[]{Long.valueOf(j)});
            return;
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU == null) {
                return;
            }
            h.f(j, "increment_configs_max_time");
            sharedPreferencesU.edit().putLong("increment_configs_max_time", j).apply();
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference setIncrementMaxEffectTimeSec error.", th);
        }
    }

    public static void F(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-905596765")) {
            iSurgeon.surgeon$dispatch("-905596765", new Object[]{str, Long.valueOf(j)});
            return;
        }
        K(j, "global_one_day_timestamp_" + str);
        long jK = k(str);
        long j2 = 1 + jK;
        K(j2, "global_one_day_count_" + str);
        HashMap map = new HashMap(8);
        map.put("sp_key", "sp_global_houyi_info/global_one_day_count_" + str);
        if (str == null) {
            str = "none_value";
        }
        map.put("cfg_interactionType", str);
        map.put("old_value", String.valueOf(jK));
        map.put("new_value", String.valueOf(j2));
        map.put("caller_tag", "PoplayerInfoSharePreference#updateGlobalShowCountOneDay");
        l30.b.a().c(map);
    }

    public static void G(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-504866848")) {
            iSurgeon.surgeon$dispatch("-504866848", new Object[]{Boolean.valueOf(z)});
            return;
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU == null) {
                return;
            }
            h.e(z);
            sharedPreferencesU.edit().putBoolean("increment_enable", z).apply();
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference updateIsIncrementEnable error.", th);
        }
    }

    public static void H(final String str, final String str2, final String str3, final Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1968675839")) {
            iSurgeon.surgeon$dispatch("1968675839", new Object[]{str, bundle, str2, str3});
            return;
        }
        try {
            final int i = 0;
            k.p(new Runnable() { // from class: b30.d
                @Override // java.lang.Runnable
                public final void run() {
                    byte[] bArrN;
                    switch (i) {
                        case 0:
                            Bundle bundle2 = (Bundle) bundle;
                            String str4 = (String) str3;
                            String str5 = (String) str2;
                            String str6 = (String) str;
                            try {
                                SharedPreferences sharedPreferencesU = e.u();
                                if (sharedPreferencesU != null && (bArrN = k.n(bundle2)) != null && bArrN.length > 0) {
                                    String strEncodeToString = Base64.encodeToString(bArrN, 0, bArrN.length, 0);
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("pageUrl", str4);
                                    jSONObject.put("pageUri", str5);
                                    jSONObject.put("intentUri", str6);
                                    jSONObject.put("bundle", strEncodeToString);
                                    jSONObject.put("recordTime", Long.valueOf(PopLayer.m().g(false)));
                                    jSONObject.put("recordTimeType", "enterTime");
                                    h.l("last_open_page", jSONObject.toJSONString());
                                    sharedPreferencesU.edit().putString("last_open_page", jSONObject.toJSONString()).apply();
                                }
                            } catch (Throwable th) {
                                f.h("PoplayerInfoSharePreference updateLastOpenPageBundle error.", th);
                                return;
                            }
                            break;
                        default:
                            up0.c.a((up0.c) bundle, str3, (pt.e.a) str2, (List) str);
                            break;
                    }
                }
            });
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference updateLastOpenPage error.", th);
        }
    }

    public static void I(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-148416170")) {
            iSurgeon.surgeon$dispatch("-148416170", new Object[]{activity});
            return;
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU == null) {
                return;
            }
            String string = InitSecurityBridge.BLANK_STRING;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1794004070")) {
                string = (String) iSurgeon2.surgeon$dispatch("1794004070", new Object[]{activity});
            } else {
                try {
                    SharedPreferences sharedPreferencesU2 = u();
                    if (sharedPreferencesU2 != null) {
                        string = sharedPreferencesU2.getString("last_open_page", InitSecurityBridge.BLANK_STRING);
                    }
                } catch (Throwable th) {
                    f.h("PoplayerInfoSharePreference getLastOpenPage error.", th);
                }
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            JSONObject object = JSON.parseObject(string);
            if (object.getLongValue("recordTime") > 0) {
                object.put("recordTime", Long.valueOf(PopLayer.m().g(false)));
                object.put("recordTimeType", "leaveTime");
            }
            h.l("last_open_page", object.toJSONString());
            sharedPreferencesU.edit().putString("last_open_page", object.toJSONString()).apply();
        } catch (Throwable th2) {
            f.h("PoplayerInfoSharePreference updateLastOpenPageBundle error.", th2);
        }
    }

    public static void J(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1331844204")) {
            iSurgeon.surgeon$dispatch("-1331844204", new Object[]{str, Long.valueOf(j)});
            return;
        }
        K(j, "lastPageLayerPopShowTime_" + str);
    }

    public static void K(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-494494222")) {
            iSurgeon.surgeon$dispatch("-494494222", new Object[]{str, Long.valueOf(j)});
            return;
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU == null) {
                return;
            }
            h.f(j, str);
            sharedPreferencesU.edit().putLong(str, j).apply();
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference updateLongData error.", th);
        }
    }

    public static void L(long j, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "827265853")) {
            iSurgeon.surgeon$dispatch("827265853", new Object[]{str, str2, Long.valueOf(j)});
            return;
        }
        K(j, v(str, str2));
        long j2 = j(str, str2);
        long j3 = 1 + j2;
        K(j3, i(str, str2));
        HashMap map = new HashMap(8);
        map.put("sp_key", "sp_global_houyi_info/" + i(str, str2));
        if (str == null) {
            str = "none_value";
        }
        map.put("pageName", str);
        if (str2 == null) {
            str2 = "none_value";
        }
        map.put("cfg_interactionType", str2);
        map.put("old_value", String.valueOf(j2));
        map.put("new_value", String.valueOf(j3));
        map.put("caller_tag", "PoplayerInfoSharePreference#updateShowTimeAndCountWithPageUriAndLayerType");
        l30.b.a().c(map);
    }

    public static void a(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2091313163")) {
            iSurgeon.surgeon$dispatch("2091313163", new Object[]{Integer.valueOf(i), str});
            return;
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU == null) {
                return;
            }
            Set<String> setQ = q(i);
            if (setQ == null) {
                setQ = new HashSet<>();
            }
            setQ.add(str);
            h.m(setQ.size(), n(i));
            sharedPreferencesU.edit().putStringSet(n(i), setQ).apply();
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference addMockCheckedIndexID error.", th);
        }
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934453430")) {
            iSurgeon.surgeon$dispatch("-1934453430", new Object[0]);
            return;
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU != null) {
                h.k("[CLEAR ALL] sp_global_houyi_info");
                sharedPreferencesU.edit().clear().apply();
            }
        } catch (Throwable th) {
            f.h("clearGlobalShowCountOneDayAll: clear sp_global_houyi_info error.", th);
        }
        try {
            f30.b.d().clearPopCounts();
        } catch (Throwable th2) {
            f.h("clearGlobalShowCountOneDayAll: clear sp_global_houyi_pop_count error.", th2);
        }
        try {
            com.aliexpress.android.globalhouyi.info.frequency.c.r().clearAll();
        } catch (Throwable th3) {
            f.h("clearGlobalShowCountOneDayAll: clear frequency info error.", th3);
        }
        try {
            PopPageControlManager.m().clearAll();
        } catch (Throwable th4) {
            f.h("clearGlobalShowCountOneDayAll: clear page control info error.", th4);
        }
        try {
            if (PopLayer.m() == null || PopLayer.m().c() == null) {
                return;
            }
            File file = new File(PopLayer.m().c().getFilesDir(), "global_houyi");
            if (file.exists()) {
                d(file);
            }
        } catch (Throwable th5) {
            f.h("clearGlobalShowCountOneDayAll: delete global_houyi dir error.", th5);
        }
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-663581984")) {
            iSurgeon.surgeon$dispatch("-663581984", new Object[0]);
            return;
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU == null) {
                return;
            }
            h.k(n(2));
            sharedPreferencesU.edit().remove(n(2)).apply();
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference clearMockCheckInfo error.", th);
        }
    }

    public static void d(File file) {
        File[] fileArrListFiles;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-729616906")) {
            iSurgeon.surgeon$dispatch("-729616906", new Object[]{file});
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                d(file2);
            }
        }
        file.delete();
    }

    public static String e(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1407646171")) {
            return (String) iSurgeon.surgeon$dispatch("-1407646171", new Object[]{Long.valueOf(j)});
        }
        return !t30.a.c() ? a.format(new Date(j)) : t30.a.a(j);
    }

    public static Map<String, ?> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "659887287")) {
            return (Map) iSurgeon.surgeon$dispatch("659887287", new Object[0]);
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            return sharedPreferencesU == null ? new HashMap() : sharedPreferencesU.getAll();
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference getAllData error.", th);
            return new HashMap();
        }
    }

    public static String g(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1736559229") ? (String) iSurgeon.surgeon$dispatch("1736559229", new Object[]{str, str2}) : com.aliexpress.framework.base.a.a(str, "_", str2);
    }

    public static String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-222313511")) {
            return (String) iSurgeon.surgeon$dispatch("-222313511", new Object[0]);
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            return sharedPreferencesU == null ? InitSecurityBridge.BLANK_STRING : sharedPreferencesU.getString("mock_data", InitSecurityBridge.BLANK_STRING);
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference getPersistentMockData error.", th);
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public static String i(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-483015413")) {
            return (String) iSurgeon.surgeon$dispatch("-483015413", new Object[]{str, str2});
        }
        return g(str, str2) + "_count";
    }

    public static long j(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1678876215") ? ((Long) iSurgeon.surgeon$dispatch("-1678876215", new Object[]{str, str2})).longValue() : p(i(str, str2));
    }

    public static long k(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1271595386")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1271595386", new Object[]{str})).longValue();
        }
        return p("global_one_day_count_" + str);
    }

    public static long l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484195871")) {
            return ((Long) iSurgeon.surgeon$dispatch("484195871", new Object[]{str})).longValue();
        }
        return p("global_one_day_timestamp_" + str);
    }

    public static long m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "728031966")) {
            return ((Long) iSurgeon.surgeon$dispatch("728031966", new Object[0])).longValue();
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU == null) {
                return 15552000L;
            }
            return sharedPreferencesU.getLong("increment_configs_max_time", 15552000L);
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference getIncrementMaxEffectTime error.", th);
            return 15552000L;
        }
    }

    public static String n(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "375953039")) {
            return (String) iSurgeon.surgeon$dispatch("375953039", new Object[]{Integer.valueOf(i), "mock_checked_index_ids"});
        }
        return Domain.toString(i) + "_mock_checked_index_ids";
    }

    public static long o(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1882018331")) {
            return ((Long) iSurgeon.surgeon$dispatch("1882018331", new Object[]{str})).longValue();
        }
        return p("lastPageLayerPopShowTime_" + str);
    }

    public static long p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1398784073")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1398784073", new Object[]{str, 0L})).longValue();
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU == null) {
                return 0L;
            }
            return sharedPreferencesU.getLong(str, 0L);
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference getLongData error.", th);
            return 0L;
        }
    }

    public static Set<String> q(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1349059336")) {
            return (Set) iSurgeon.surgeon$dispatch("1349059336", new Object[]{Integer.valueOf(i)});
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU == null) {
                return null;
            }
            return sharedPreferencesU.getStringSet(n(i), null);
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference getMockCheckedIndexIDs error.", th);
            return null;
        }
    }

    public static String r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1015767648")) {
            return (String) iSurgeon.surgeon$dispatch("1015767648", new Object[0]);
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            return sharedPreferencesU == null ? InitSecurityBridge.BLANK_STRING : sharedPreferencesU.getString("mock_params", InitSecurityBridge.BLANK_STRING);
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference getMockParamData error.", th);
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public static JSONArray s() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "734294612")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("734294612", new Object[0]);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2113163414")) {
            string = (String) iSurgeon2.surgeon$dispatch("-2113163414", new Object[]{"per_day_uuid_list", null});
        } else {
            try {
                SharedPreferences sharedPreferencesU = u();
                string = sharedPreferencesU == null ? null : sharedPreferencesU.getString("per_day_uuid_list", null);
            } catch (Throwable th) {
                f.h("PoplayerInfoSharePreference getStringData error.", th);
            }
        }
        if (string != null) {
            try {
                JSONObject object = JSON.parseObject(string);
                if (object.getString("date").equals(e(PopLayer.m().f()))) {
                    return object.getJSONArray(PhotoPickerActivity.PHOTO_PICKER_LIST);
                }
            } catch (Exception e) {
                e.printStackTrace();
                f.h("PoplayerInfoSharePreference getPerDayActivityOneTimeList error.", e);
            }
        }
        return null;
    }

    public static long t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1673082030")) {
            return ((Long) iSurgeon.surgeon$dispatch("1673082030", new Object[0])).longValue();
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU == null) {
                return 0L;
            }
            return sharedPreferencesU.getLong("mock_time_travel", 0L);
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference getPersistentTimeTravelSec error.", th);
            return 0L;
        }
    }

    public static SharedPreferences u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1642937582")) {
            return (SharedPreferences) iSurgeon.surgeon$dispatch("1642937582", new Object[0]);
        }
        if (PopLayer.m() == null || PopLayer.m().c() == null) {
            return null;
        }
        return PopLayer.m().c().getSharedPreferences("sp_global_houyi_info", 0);
    }

    public static String v(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1610749162")) {
            return (String) iSurgeon.surgeon$dispatch("-1610749162", new Object[]{str, str2});
        }
        return g(str, str2) + "_timestamp";
    }

    public static long w(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-535916908") ? ((Long) iSurgeon.surgeon$dispatch("-535916908", new Object[]{str, str2})).longValue() : p(v(str, str2));
    }

    public static boolean x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "49224079")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("49224079", new Object[0])).booleanValue();
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU == null) {
                return true;
            }
            return sharedPreferencesU.getBoolean("increment_enable", true);
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference isIncrementEnable error.", th);
            return true;
        }
    }

    public static void y(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1336018088")) {
            iSurgeon.surgeon$dispatch("-1336018088", new Object[]{str});
            return;
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU == null) {
                return;
            }
            h.l("mock_data", str);
            sharedPreferencesU.edit().putString("mock_data", str).apply();
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference putConfigMockData error.", th);
        }
    }

    public static void z(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-293901949")) {
            iSurgeon.surgeon$dispatch("-293901949", new Object[]{str});
            return;
        }
        try {
            SharedPreferences sharedPreferencesU = u();
            if (sharedPreferencesU == null) {
                return;
            }
            h.l("mock_params", str);
            sharedPreferencesU.edit().putString("mock_params", str).apply();
        } catch (Throwable th) {
            f.h("PoplayerInfoSharePreference putMockParamData error.", th);
        }
    }
}
