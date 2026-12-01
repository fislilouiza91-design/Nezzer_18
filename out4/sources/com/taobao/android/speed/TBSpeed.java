package com.taobao.android.speed;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.taobao.analysis.v3.Constants;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import com.ut.mini.UTAnalytics;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TBSpeed {
    private static final String ENABLE_SPEED_GRAY = "speedGray";
    private static final boolean ENABLE_SPEED_GRAY_DEFAULT = false;
    private static final String ENABLE_SPEED_OPEN = "speedOpen";
    private static final boolean ENABLE_SPEED_OPEN_DEFAULT = false;
    private static final boolean ENABLE_SPEED_PROXY_DEFAULT = false;
    private static final String ENABLE_SPEED_SWITCH = "isSpeedEnable";
    private static final boolean ENABLE_SPEED_SWITCH_DEFAULT = true;
    private static final String ORANGE_GROUP_NAME = "taobao_speed";
    private static final String SPEED_OPEN_BLACKLIST = "speedBlackList";
    private static final String SP_FILE_NAME = "taobao_speed";
    private static final String SP_SPEED_BIZ_MAP_KEY = "taobao_speed_biz_map";
    private static final String SP_SPEED_DESC = "taobao_speed_desc";
    private static final String SP_SPEED_GRAY_KEY = "taobao_speed_gray";
    private static final String SP_SPEED_OPEN_BLACKLIST_KEY = "taobao_speed_open_blacklist";
    private static final String SP_SPEED_OPEN_KEY = "taobao_speed_open";
    private static final String SP_SPEED_PROXY_KEY = "taobao_speed_proxy_enable";
    private static final String SP_SPEED_SWITCH_KEY = "taobao_speed_switch_enable";
    private static final String SP_SPEED_UTDID_KEY = "taobao_speed_utdid";
    private static final String SP_SUB_EDITION_KEY = "taobao_sub_edition";
    private static final String SP_SUB_EDITION_PASS_PARAMS_KEY = "taobao_sub_edition_pass_params";
    private static final String TAG = "TBSpeed";
    public static final String TAO_SUB_EDITION_DEFAULT = "";
    public static final String TAO_SUB_EDITION_SPEED_DEFAULT = "speed_-1";
    public static final String TAO_SUB_EDITION_SPEED_GRAY = "speed_-2";
    public static final String TAO_SUB_EDITION_STANDARD_GRAY = "standard_-2";
    private static Map<String, Boolean> bizSpeedMap = null;
    private static String blackListSP = null;
    private static Context globalContext = null;
    private static String homeBuckets = null;
    private static boolean isClientSpeed = false;
    private static boolean isInit = false;
    private static LinkedList<WeakReference<ISpeedSwitchListener>> listenerRefs = new LinkedList<>();
    private static Object lock = new Object();
    private static String newSubEdition = null;
    private static String[] openBlackLlist = null;
    private static OConfigListener orangeListener = null;
    private static String speedDesc = null;
    private static boolean speedGray = false;
    private static boolean speedOpen = false;
    private static boolean speedProxyEnable = false;
    private static boolean speedSwithEnable = true;
    private static String subEdition;
    private static String subEditionPassParams;

    private static boolean getBoolean(String str, boolean z) {
        Context context = globalContext;
        if (context != null) {
            try {
                return getSharedPreferences(context).getBoolean(str, z);
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    public static String getCurrentSpeedStatus() {
        StringBuffer stringBuffer = new StringBuffer("speedOpen=");
        stringBuffer.append(speedOpen);
        stringBuffer.append(", speedGray=");
        stringBuffer.append(speedGray);
        stringBuffer.append(", speedSwitch=");
        stringBuffer.append(speedSwithEnable);
        stringBuffer.append(", speedProxy=");
        stringBuffer.append(speedProxyEnable);
        stringBuffer.append(", blackList=");
        stringBuffer.append(blackListSP);
        stringBuffer.append(", bizIds=");
        Map<String, Boolean> map = bizSpeedMap;
        if (map != null && !map.isEmpty()) {
            for (String str : bizSpeedMap.keySet()) {
                Boolean bool = bizSpeedMap.get(str);
                if (bool != null && bool.booleanValue()) {
                    stringBuffer.append(str);
                    stringBuffer.append("|");
                }
            }
        }
        return stringBuffer.toString();
    }

    public static String getHomeBuckets() {
        return homeBuckets;
    }

    private static SharedPreferences getSharedPreferences(Context context) {
        return context.getSharedPreferences("taobao_speed", 0);
    }

    public static String getSpeedDesc(Context context) {
        try {
            if (globalContext == null && context != null) {
                globalContext = context.getApplicationContext();
            }
            init();
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(speedDesc)) {
            return null;
        }
        return speedDesc;
    }

    public static String getSpeedPassParams() {
        return subEditionPassParams;
    }

    private static String getString(String str, String str2) {
        Context context = globalContext;
        if (context != null) {
            try {
                return getSharedPreferences(context).getString(str, str2);
            } catch (Throwable unused) {
            }
        }
        return str2;
    }

    public static String getSubEdition() {
        return subEdition;
    }

    private static void init() {
        if (isInit) {
            return;
        }
        synchronized (lock) {
            try {
                if (isInit) {
                    return;
                }
                speedDesc = getString(SP_SPEED_DESC, "");
                boolean z = getBoolean(SP_SPEED_SWITCH_KEY, true);
                speedSwithEnable = z;
                if (!z) {
                    subEdition = "";
                    isInit = true;
                    return;
                }
                boolean z2 = getBoolean(SP_SPEED_PROXY_KEY, false);
                speedProxyEnable = z2;
                if (z2) {
                    isClientSpeed = true;
                    subEdition = TAO_SUB_EDITION_SPEED_DEFAULT;
                    isInit = true;
                    return;
                }
                String string = getString(SP_SPEED_OPEN_BLACKLIST_KEY, "");
                blackListSP = string;
                if (!TextUtils.isEmpty(string)) {
                    openBlackLlist = blackListSP.split(Constants.Symbol.COMMA);
                }
                boolean z3 = getBoolean(SP_SPEED_OPEN_KEY, false);
                speedOpen = z3;
                if (z3) {
                    isClientSpeed = true;
                    isInit = true;
                    return;
                }
                boolean z4 = getBoolean(SP_SPEED_GRAY_KEY, false);
                speedGray = z4;
                if (z4) {
                    initGray();
                    isInit = true;
                    return;
                }
                subEditionPassParams = getString(SP_SUB_EDITION_PASS_PARAMS_KEY, "");
                String string2 = getString(SP_SUB_EDITION_KEY, "");
                subEdition = string2;
                newSubEdition = string2;
                try {
                    String string3 = getString(SP_SPEED_BIZ_MAP_KEY, "");
                    if (TextUtils.isEmpty(string3)) {
                        isInit = true;
                        return;
                    }
                    bizSpeedMap = (Map) JSON.parseObject(string3, new TypeReference<Map<String, Boolean>>() { // from class: com.taobao.android.speed.TBSpeed.1
                    }, new Feature[0]);
                } catch (Throwable unused) {
                }
                isInit = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void initGray() {
        String string = getString(SP_SPEED_UTDID_KEY, "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            if (Math.abs(((long) string.hashCode()) % 100) < 50) {
                isClientSpeed = true;
            } else {
                isClientSpeed = false;
            }
        } catch (Throwable unused) {
        }
    }

    private static void initOrange() {
        try {
            if (orangeListener == null) {
                orangeListener = new OConfigListener() { // from class: com.taobao.android.speed.TBSpeed.2
                    public void onConfigUpdate(String str, Map<String, String> map) {
                        Map configs = OrangeConfig.getInstance().getConfigs(str);
                        String str2 = configs == null ? "" : (String) configs.get(TBSpeed.ENABLE_SPEED_SWITCH);
                        boolean zBooleanValue = TextUtils.isEmpty(str2) ? true : Boolean.valueOf(str2).booleanValue();
                        if (TBSpeed.speedSwithEnable != zBooleanValue) {
                            TBSpeed.putBoolean(TBSpeed.SP_SPEED_SWITCH_KEY, zBooleanValue);
                            boolean unused = TBSpeed.speedSwithEnable = zBooleanValue;
                            TBSpeed.updateSpeedStatus(TBSpeed.newSubEdition, TBSpeed.bizSpeedMap, true);
                        }
                        String str3 = configs == null ? "" : (String) configs.get(TBSpeed.ENABLE_SPEED_OPEN);
                        boolean zBooleanValue2 = TextUtils.isEmpty(str3) ? false : Boolean.valueOf(str3).booleanValue();
                        if (TBSpeed.speedOpen != zBooleanValue2) {
                            TBSpeed.putBoolean(TBSpeed.SP_SPEED_OPEN_KEY, zBooleanValue2);
                        }
                        String str4 = configs == null ? "" : (String) configs.get(TBSpeed.ENABLE_SPEED_GRAY);
                        boolean zBooleanValue3 = TextUtils.isEmpty(str4) ? false : Boolean.valueOf(str4).booleanValue();
                        if (TBSpeed.speedGray != zBooleanValue3) {
                            TBSpeed.putBoolean(TBSpeed.SP_SPEED_GRAY_KEY, zBooleanValue3);
                        }
                        String str5 = configs != null ? (String) configs.get(TBSpeed.SPEED_OPEN_BLACKLIST) : "";
                        if (TextUtils.equals(str5, TBSpeed.blackListSP)) {
                            return;
                        }
                        TBSpeed.putString(TBSpeed.SP_SPEED_OPEN_BLACKLIST_KEY, str5);
                    }
                };
                boolean zBooleanValue = true;
                OrangeConfig.getInstance().registerListener(new String[]{"taobao_speed"}, orangeListener, true);
                Map configs = OrangeConfig.getInstance().getConfigs("taobao_speed");
                String str = configs == null ? "" : (String) configs.get(ENABLE_SPEED_SWITCH);
                if (!TextUtils.isEmpty(str)) {
                    zBooleanValue = Boolean.valueOf(str).booleanValue();
                }
                speedSwithEnable = zBooleanValue;
            }
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    public static boolean isSpeedEdition(Context context) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putBoolean(String str, boolean z) {
        Context context = globalContext;
        if (context == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = getSharedPreferences(context).edit();
            editorEdit.putBoolean(str, z);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putString(String str, String str2) {
        Context context = globalContext;
        if (context == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = getSharedPreferences(context).edit();
            editorEdit.putString(str, str2);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    public static void registerSpeedSwitchListener(ISpeedSwitchListener iSpeedSwitchListener) {
    }

    public static void setSpeedEdition(Context context, String str, Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (map != null && !map.isEmpty()) {
            putString(SP_SPEED_DESC, map.get("desc"));
            for (String str2 : map.keySet()) {
                if (Boolean.valueOf(map.get(str2)).booleanValue()) {
                    map2.put(str2, Boolean.TRUE);
                }
            }
        }
        try {
            if (globalContext == null) {
                globalContext = context.getApplicationContext();
            }
            init();
            initOrange();
            updateSpeedStatus(str, map2, false);
        } catch (Throwable unused) {
        }
    }

    public static void setSpeedPassParams(String str) {
        if (speedOpen || speedGray || TextUtils.equals(subEditionPassParams, str)) {
            return;
        }
        subEditionPassParams = str;
        putString(SP_SUB_EDITION_PASS_PARAMS_KEY, str);
    }

    @Deprecated
    public static void unregisterSpeedSwitchListener(ISpeedSwitchListener iSpeedSwitchListener) {
    }

    public static void updateHomeBuckets(String str) {
        homeBuckets = str;
    }

    public static void updateSpeedProxy(Context context, boolean z) {
        if (speedOpen || speedGray) {
            return;
        }
        try {
            if (speedProxyEnable != z) {
                speedProxyEnable = z;
                putBoolean(SP_SPEED_PROXY_KEY, z);
                updateSpeedStatus(z ? TAO_SUB_EDITION_SPEED_DEFAULT : "", bizSpeedMap, true);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void updateSpeedStatus(String str, Map<String, Boolean> map, boolean z) {
        try {
            if (!speedOpen && !speedGray) {
                if (speedProxyEnable) {
                    str = TAO_SUB_EDITION_SPEED_DEFAULT;
                } else if (!speedSwithEnable) {
                    str = "";
                    map.clear();
                }
                if (map == null) {
                    putString(SP_SPEED_BIZ_MAP_KEY, "");
                } else if (!map.equals(bizSpeedMap)) {
                    putString(SP_SPEED_BIZ_MAP_KEY, JSON.toJSONString(map));
                }
                if (!TextUtils.equals(str, newSubEdition)) {
                    newSubEdition = str;
                    putString(SP_SUB_EDITION_KEY, str);
                    if (z) {
                        subEdition = str;
                        bizSpeedMap = map;
                        if (TextUtils.equals(str, TAO_SUB_EDITION_SPEED_DEFAULT)) {
                            isClientSpeed = true;
                        } else {
                            isClientSpeed = false;
                        }
                        updateUTParams();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void updateSpeedUtdid(String str) {
        if (globalContext != null && TextUtils.isEmpty(getString(SP_SPEED_UTDID_KEY, ""))) {
            putString(SP_SPEED_UTDID_KEY, str);
        }
    }

    public static void updateUTParams() {
        String str;
        if (speedOpen) {
            return;
        }
        if (speedGray) {
            str = isClientSpeed ? TAO_SUB_EDITION_SPEED_GRAY : TAO_SUB_EDITION_STANDARD_GRAY;
        } else {
            str = subEdition;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                UTAnalytics.getInstance().getDefaultTracker().removeGlobalProperty("x-v-s");
            } else {
                UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("x-v-s", str);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean isSpeedEdition(Context context, String str) {
        try {
            if (globalContext == null && context != null) {
                globalContext = context.getApplicationContext();
            }
            init();
        } catch (Throwable unused) {
        }
        if (!isClientSpeed) {
            Map<String, Boolean> map = bizSpeedMap;
            if (map == null || !map.containsKey(str)) {
                return false;
            }
            return bizSpeedMap.get(str).booleanValue();
        }
        String[] strArr = openBlackLlist;
        if (strArr == null || strArr.length <= 0) {
            return true;
        }
        for (String str2 : strArr) {
            if (TextUtils.equals(str2, str)) {
                return false;
            }
        }
        return true;
    }
}
