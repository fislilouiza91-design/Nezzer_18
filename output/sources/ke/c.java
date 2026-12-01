package ke;

import android.content.IntentFilter;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.service.utils.s;
import com.aliexpress.service.utils.u;
import com.taobao.message.platform.service.impl.action.messagesetting.MessageSettingAction;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f57685a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f57686b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f57687c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f57688d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, Map<String, Map<String, a>>> f57689e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f57690f = null;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f57691a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f57692b = true;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    public static Map<String, String> a(String str, String str2, String str3, String str4, Map<String, String> map) {
        byte b12;
        a aVar;
        try {
            if (TextUtils.isEmpty(str)) {
                return map;
            }
            if (map == null) {
                map = new HashMap();
            }
            String strConcat = !str2.startsWith("Page_") ? "Page_".concat(str2) : str2;
            if (d() != null && d().containsKey(str4) && d().get(str4).containsKey(strConcat) && d().get(str4).get(strConcat).containsKey(str3) && (aVar = d().get(str4).get(strConcat).get(str3)) != null && !aVar.f57692b) {
                return map;
            }
            if (!TextUtils.isEmpty(str)) {
                map.put("__rtm_biz", str);
            }
            String str5 = com.aidc.immortal.a.f8353c;
            if (!TextUtils.isEmpty(str5)) {
                map.put("__rtm_uid", str5);
            }
            if (!TextUtils.isEmpty(str2)) {
                map.put("__rtm_page", strConcat);
            }
            if (!TextUtils.isEmpty(str4)) {
                int iHashCode = str4.hashCode();
                if (iHashCode != 1538176) {
                    if (iHashCode != 1539137) {
                        if (iHashCode == 47007217 && str4.equals("19999")) {
                            b12 = 2;
                        } else {
                            b12 = -1;
                        }
                    } else if (str4.equals("2201")) {
                        b12 = 1;
                    } else {
                        b12 = -1;
                    }
                } else if (str4.equals("2101")) {
                    b12 = 0;
                } else {
                    b12 = -1;
                }
                if (b12 == 0) {
                    map.put("__rtm_type", "biz_click_event");
                } else if (b12 == 1) {
                    map.put("__rtm_type", "biz_exposure_event");
                } else if (b12 == 2) {
                    map.put("__rtm_type", "biz_custom_event");
                }
            }
            if (!TextUtils.isEmpty(f57687c)) {
                map.put("__rtm_spm_pre", f57687c);
            }
            if (!TextUtils.isEmpty(f57686b)) {
                map.put("__rtm_spm_url", f57686b);
            }
            map.put("__is_realtime_monitor", "1");
            return map;
        } catch (Exception e12) {
            e12.toString();
            return map;
        }
    }

    public static Map<String, String> b(String str, String str2, String str3, Map<String, String> map) {
        String str4;
        a aVar;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || (map != null && map.containsKey("__is_realtime_monitor"))) {
            return map;
        }
        int i12 = f57688d;
        if (i12 == 0) {
            str4 = "false";
        } else if (i12 == 1) {
            str4 = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;
        } else {
            if (f57690f == null) {
                if (f57685a == null) {
                    b bVar = new b();
                    f57685a = bVar;
                    com.aidc.immortal.a.f8351a.registerReceiver(bVar, new IntentFilter("biz_monitor_config_update"));
                }
                if (u.a(com.aidc.immortal.a.f8351a)) {
                    OrangeConfig.getInstance().registerListener(new String[]{"ae_android_biz_monitor_config"}, new ke.a(), false);
                }
                f57690f = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;
                String strC = c();
                if (!TextUtils.isEmpty(strC)) {
                    HashMap<String, String> mapE = e(strC);
                    if (mapE.containsKey("isOpen")) {
                        f57690f = mapE.get("isOpen");
                    }
                }
            }
            str4 = f57690f;
        }
        if (MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str4)) {
            if (map == null) {
                try {
                    map = new HashMap();
                } catch (Exception e12) {
                    e12.toString();
                }
            }
            String strConcat = !str.startsWith("Page_") ? "Page_".concat(str) : str;
            if (d() != null && d().containsKey(str3) && d().get(str3).containsKey(strConcat)) {
                if (d().get(str3).get(strConcat).containsKey(str2)) {
                    a aVar2 = d().get(str3).get(strConcat).get(str2);
                    if (aVar2 != null && aVar2.f57692b) {
                        return a(aVar2.f57691a, str, str2, str3, map);
                    }
                } else if (d().get(str3).get(strConcat).containsKey(MessageSettingAction.ALL_SWITCH_TYPE) && (aVar = d().get(str3).get(strConcat).get(MessageSettingAction.ALL_SWITCH_TYPE)) != null && aVar.f57692b) {
                    return a(aVar.f57691a, str, str2, str3, map);
                }
            }
            return map;
        }
        return map;
    }

    public static String c() {
        int i12 = f57688d;
        String string = "";
        if (i12 == 0) {
            f57690f = "false";
            return "";
        }
        if (i12 == 1) {
            return "{\"19999\":\"{\\\"Detail\\\":{\\\"Page_Extend\\\":[\\\"GOPDetailCompExp|100\\\"]}}\",\"2101\":\"{\\\"Detail\\\":{\\\"Page_Detail\\\":[\\\"all\\\"],\\\"Page_SKUSelecting\\\":[\\\"all\\\"]}}\",\"2201\":\"{}\",\"isOpen\":\"true\"}";
        }
        try {
            string = com.aidc.immortal.a.f8351a.getSharedPreferences("ae_android_biz_monitor_config", 0).getString("ae_android_biz_monitor_config_key", null);
        } catch (Exception e12) {
            e12.toString();
        }
        if (TextUtils.isEmpty(string)) {
            f57690f = "false";
        }
        return string;
    }

    public static ConcurrentHashMap<String, Map<String, Map<String, a>>> d() {
        if (f57689e == null || f57689e.size() == 0) {
            if (!MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(f57690f)) {
                return null;
            }
            String strC = ne.a.c(com.aidc.immortal.a.f8351a);
            if (TextUtils.isEmpty(strC)) {
                return null;
            }
            int iHashCode = strC.hashCode();
            if (iHashCode < 0) {
                iHashCode = -iHashCode;
            }
            int i12 = iHashCode % 10000;
            String strC2 = c();
            if (TextUtils.isEmpty(strC2)) {
                return null;
            }
            HashMap<String, String> mapE = e(strC2);
            for (String str : mapE.keySet()) {
                if (s.a(str)) {
                    JSONObject object = JSON.parseObject(mapE.get(str));
                    for (String str2 : object.keySet()) {
                        if (object.get(str2) instanceof JSONObject) {
                            JSONObject jSONObject = object.getJSONObject(str2);
                            for (String str3 : jSONObject.keySet()) {
                                if (jSONObject.get(str3) instanceof JSONArray) {
                                    for (Object obj : jSONObject.getJSONArray(str3)) {
                                        if (obj instanceof String) {
                                            String[] strArrSplit = ((String) obj).split("\\|");
                                            if (f57689e == null) {
                                                f57689e = new ConcurrentHashMap<>();
                                            }
                                            if (!f57689e.containsKey(str)) {
                                                f57689e.put(str, new HashMap());
                                            }
                                            if (!f57689e.get(str).containsKey(str3)) {
                                                f57689e.get(str).put(str3, new HashMap());
                                            }
                                            a aVar = new a();
                                            aVar.f57691a = str2;
                                            if (strArrSplit.length > 1 && s.a(strArrSplit[1])) {
                                                try {
                                                    if (i12 > Integer.parseInt(strArrSplit[1])) {
                                                        aVar.f57692b = false;
                                                    }
                                                } catch (Exception e12) {
                                                    e12.toString();
                                                }
                                            }
                                            f57689e.get(str).get(str3).put(strArrSplit[0], aVar);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return f57689e;
    }

    public static HashMap<String, String> e(String str) {
        HashMap<String, String> map = new HashMap<>();
        try {
            JSONObject object = JSON.parseObject(str);
            for (String str2 : object.keySet()) {
                map.put(str2, object.getString(str2));
            }
        } catch (Exception e12) {
            e12.toString();
        }
        return map;
    }
}
