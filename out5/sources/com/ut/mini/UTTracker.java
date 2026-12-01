package com.ut.mini;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.analytics.core.config.q;
import com.alibaba.analytics.core.config.r;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.model.UTMCLogFields;
import com.alibaba.fastjson.JSON;
import com.aliexpress.android.aesearch.category.module.categorynav.d;
import com.ut.mini.exposure.ExposureUtils;
import com.ut.mini.exposure.TrackerFrameLayout;
import com.ut.mini.module.plugin.UTPlugin;
import com.ut.mini.module.plugin.UTPluginMgr;
import com.ut.mini.module.trackerlistener.UTTrackerListenerMgr;
import com.ut.mini.module.util.ReadonlyMap;
import fh.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import org.android.agoo.message.MessageService;
import ph.e;
import ph.m;
import ph.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTTracker {
    public static final int PAGE_STATUS_CODE_302 = 1;
    private static final String TAG = "UTTracker";
    private static List<String> s_logfield_cache;
    private static Pattern s_p = Pattern.compile("(\\|\\||[\t\r\n]|\u0001|\u0000)+");
    private String mTrackerId = null;
    private Map<String, String> mGlobalArgsMap = new ConcurrentHashMap();
    private List<String> mGlobalArgsList = d.b();
    private String mAppkey = null;

    static {
        s_logfield_cache = null;
        s_logfield_cache = new ArrayList(34);
        for (LogField logField : LogField.values()) {
            s_logfield_cache.add(String.valueOf(logField).toLowerCase());
        }
    }

    private static void dropAllIllegalKey(Map<String, String> map) {
        if (map != null) {
            map.remove(LogField.IMEI.toString());
            map.remove(LogField.IMSI.toString());
            map.remove(LogField.CARRIER.toString());
            map.remove(LogField.ACCESS.toString());
            map.remove(LogField.ACCESS_SUBTYPE.toString());
            map.remove(LogField.CHANNEL.toString());
            map.remove(LogField.LL_USERNICK.toString());
            map.remove(LogField.USERNICK.toString());
            map.remove(LogField.LL_USERID.toString());
            map.remove(LogField.USERID.toString());
            map.remove(LogField.SDKVERSION.toString());
            map.remove(LogField.START_SESSION_TIMESTAMP.toString());
            map.remove(LogField.UTDID.toString());
            map.remove(LogField.SDKTYPE.toString());
            map.remove(LogField.RESERVE2.toString());
            map.remove(LogField.RESERVE3.toString());
            map.remove(LogField.RESERVE4.toString());
            map.remove(LogField.RESERVE5.toString());
            map.remove(LogField.RESERVES.toString());
        }
    }

    private void fillReserve1Fields(Map<String, String> map) {
        map.put(LogField.SDKTYPE.toString(), "mini");
        if (TextUtils.isEmpty(this.mAppkey)) {
            map.put(LogField.APPKEY.toString(), a.a().c);
        } else {
            map.put(LogField.APPKEY.toString(), this.mAppkey);
        }
    }

    private static void fillReservesFields(Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (map.containsKey("_track_id")) {
            String str = map.get("_track_id");
            map.remove("_track_id");
            if (!m.e(str)) {
                map2.put("_tkid", str);
            }
        }
        if (map2.size() > 0) {
            map.put(LogField.RESERVES.toString(), m.a(map2));
        }
        LogField logField = LogField.PAGE;
        if (map.containsKey(logField.toString())) {
            return;
        }
        map.put(logField.toString(), "UT");
    }

    private static Map<String, Object> parseJsonToMap(String str) {
        try {
            return (Map) JSON.parseObject(str, Map.class);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void processPluginMap(UTPlugin uTPlugin, Map<String, String> map, String str, int i, String str2, String str3, String str4, Map<String, String> map2) {
        Map<String, String> mapOnEventDispatch;
        if (!UTPlugin.isEventIDInRange(uTPlugin.getAttentionEventIds(), i) || (mapOnEventDispatch = uTPlugin.onEventDispatch(str, i, str2, str3, str4, map2)) == null || mapOnEventDispatch.size() <= 0) {
            return;
        }
        e.f(TAG, new Object[]{"UTPlugin", uTPlugin.getPluginName(), "PluginArgs", mapOnEventDispatch});
        String str5 = "";
        for (Map.Entry<String, String> entry : mapOnEventDispatch.entrySet()) {
            String key = entry.getKey();
            if (!s_logfield_cache.contains(String.valueOf(key).toLowerCase())) {
                if (UTPluginMgr.getInstance().getUTPluginConfigMgr().isWritableKey(uTPlugin, key)) {
                    map.put(key, entry.getValue());
                }
                if ("utparam-cnt".equals(key)) {
                    str5 = mapOnEventDispatch.get(key);
                }
            }
        }
        if (TextUtils.isEmpty(str5)) {
            return;
        }
        try {
            Map<String, Object> jsonToMap = parseJsonToMap(str5);
            if (jsonToMap != null && jsonToMap.size() >= 1) {
                Iterator<Map.Entry<String, Object>> it = jsonToMap.entrySet().iterator();
                while (it.hasNext()) {
                    if (!UTPluginMgr.getInstance().getUTPluginConfigMgr().isWritableUtparamCnt(uTPlugin, it.next().getKey())) {
                        it.remove();
                    }
                }
                if (jsonToMap.size() < 1) {
                    return;
                }
                String str6 = map.get("utparam-cnt");
                if (TextUtils.isEmpty(str6)) {
                    map.put("utparam-cnt", JSON.toJSONString(jsonToMap));
                    return;
                }
                Map<String, Object> jsonToMap2 = parseJsonToMap(str6);
                if (jsonToMap2 != null && jsonToMap2.size() >= 1) {
                    jsonToMap2.putAll(jsonToMap);
                    map.put("utparam-cnt", JSON.toJSONString(jsonToMap2));
                    return;
                }
                map.put("utparam-cnt", JSON.toJSONString(jsonToMap));
            }
        } catch (Exception e) {
            if (e.a) {
                e.h(TAG, e, new Object[0]);
            }
        }
    }

    private void removeIllegalTmpProperties(Map<String, String> map) {
        if (map != null) {
            map.remove("spm");
            map.remove("spm-cnt");
            map.remove("spm-url");
            map.remove("spm-pre");
            map.remove("utparam-cnt");
            map.remove("utparam-url");
            map.remove("utparam-pre");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendLog(Map<String, String> map, int i, List<String> list) {
        String str;
        if (i == 2201) {
            try {
                str = map.get(LogField.PAGE.toString());
            } catch (Exception unused) {
                str = "";
            }
            if (RepeatExposurePageMgr.getInstance().isRepeatExposurePage(str)) {
                updateLogMap(map, list);
                RepeatExposureQueueMgr.getInstance().putExposureEvent(map);
                return;
            }
        }
        if (i == 2001) {
            UTPageHitHelper.encodeUtParam(map);
        }
        updateLogMap(map, list);
        UTAnalytics.getInstance().transferLog(map);
    }

    private static void translateFieldsName(Map<String, String> map) {
        if (map != null) {
            if (map.containsKey("_field_os")) {
                String str = map.get("_field_os");
                map.remove("_field_os");
                map.put(LogField.OS.toString(), str);
            }
            if (map.containsKey("_field_os_version")) {
                String str2 = map.get("_field_os_version");
                map.remove("_field_os_version");
                map.put(LogField.OSVERSION.toString(), str2);
            }
        }
    }

    private void updateLogMap(Map<String, String> map, List<String> list) {
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        String strA = "";
        String strA2 = "";
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            String key = next.getKey();
            if (key != null && key.startsWith("__UT_TMP_ARGS_KEY__")) {
                String strSubstring = key.substring(19);
                String value = next.getValue();
                it.remove();
                if (!map.containsKey(strSubstring)) {
                    strA2 = m.e(strA2) ? com.aliexpress.framework.base.a.a(strSubstring, "=", value) : strA2 + "," + strSubstring + "=" + value;
                }
            }
        }
        for (String str : list) {
            if (map.containsKey(str)) {
                String strRemove = map.remove(str);
                strA = m.e(strA) ? com.aliexpress.framework.base.a.a(str, "=", strRemove) : strA + "," + str + "=" + strRemove;
            }
        }
        if (!m.e(strA)) {
            map.put("__UT_GLOBAL_ARGS__", strA);
        }
        if (m.e(strA2)) {
            return;
        }
        map.put("__UT_TMP_ARGS__", strA2);
    }

    public void addTPKCache(String str, String str2) {
        q qVarC = q.c();
        synchronized (qVarC) {
            try {
                if (!m.e(str)) {
                    if (str2 == null) {
                        qVarC.b.remove(str);
                    } else {
                        qVarC.b.put(str, str2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addTPKItem(r rVar) {
        q qVarC = q.c();
        synchronized (qVarC) {
            if (rVar != null) {
                qVarC.a.add(rVar);
            }
        }
    }

    public void commitExposureData() {
        TrackerFrameLayout.commitExposureData();
    }

    public synchronized String getGlobalProperty(String str) {
        if (m.e(str)) {
            return null;
        }
        return this.mGlobalArgsMap.get(str);
    }

    public Map<String, String> getPageAllProperties(Activity activity) {
        return UTPageHitHelper.getInstance().getPageAllProperties(activity);
    }

    public Map<String, String> getPageProperties(Object obj) {
        return UTPageHitHelper.getInstance().getPageProperties(obj);
    }

    public String getPageScmPre(Activity activity) {
        return UTPageHitHelper.getInstance().getPageScmPre(activity);
    }

    public String getPageSpmPre(Activity activity) {
        return UTPageHitHelper.getInstance().getPageSpmPre(activity);
    }

    public String getPageSpmUrl(Activity activity) {
        return UTPageHitHelper.getInstance().getPageSpmUrl(activity);
    }

    public void pageAppear(Object obj) {
        pageAppear(obj, null, false);
    }

    public void pageAppearDonotSkip(Object obj) {
        pageAppear(obj, null, true);
    }

    public void pageDisAppear(Object obj) {
        UTPageHitHelper.getInstance().pageDisAppear(obj, this);
    }

    public void refreshExposureData() {
        TrackerFrameLayout.refreshExposureData();
    }

    public void refreshExposureDataByViewId(String str, String str2) {
        TrackerFrameLayout.refreshExposureDataByViewId(str, str2);
    }

    public synchronized void removeGlobalProperty(String str) {
        if (!m.e(str)) {
            this.mGlobalArgsMap.remove(str);
            this.mGlobalArgsList.remove(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f8  */
    public void send(Map<String, String> map) {
        ReadonlyMap readonlyMap;
        ReadonlyMap readonlyMap2;
        if (!UTAnalytics.getInstance().isInit()) {
            e.i(TAG, new Object[]{"send", "Please initialize UT-Analytics first"});
            return;
        }
        if (map == null) {
            e.i(TAG, new Object[]{"send", "aLogMap is null"});
            return;
        }
        try {
            final int iIntValue = Integer.valueOf(map.get(LogField.EVENTID.toString())).intValue();
            if (map.containsKey(UTEvent.TAG_UTEVENT)) {
                map.remove(UTEvent.TAG_UTEVENT);
            } else {
                UTTrackerListenerMgr.getInstance().sendEvent(map, iIntValue);
            }
            UTTrackerListenerMgr.getInstance().send(this, map);
            final HashMap map2 = new HashMap(map);
            map2.remove(UTConstants.PrivateLogFields.FLAG_BUILD_MAP_BY_UT);
            List<String> arrayList = new ArrayList<>(this.mGlobalArgsList);
            map2.putAll(this.mGlobalArgsMap);
            UTPagePropertiesHelper.updateEventProperties(iIntValue, map2);
            try {
                if (!a.a().h) {
                    LogField logField = LogField.RECORD_TIMESTAMP;
                    if (!map2.containsKey(logField.toString())) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        map2.put(logField.toString(), "" + jCurrentTimeMillis);
                    }
                }
            } catch (Exception unused) {
            }
            if (!m.e(this.mTrackerId)) {
                map2.put("_track_id", this.mTrackerId);
            }
            if (a.a().d) {
                map2.put(UTMCLogFields.ALIYUN_PLATFORM_FLAG.toString(), "yes");
            }
            String str = a.a().f;
            if (!m.e(str)) {
                map2.put("UTPVID_T", str);
            }
            if (map.containsKey(UTConstants.PrivateLogFields.FLAG_USE_ALL_MAP_FIELDS)) {
                map2.remove(UTConstants.PrivateLogFields.FLAG_USE_ALL_MAP_FIELDS);
            } else {
                dropAllIllegalKey(map2);
            }
            translateFieldsName(map2);
            fillReserve1Fields(map2);
            fillReservesFields(map2);
            if (iIntValue == 2101 || iIntValue == 2102) {
                map2.put("_priority", MessageService.MSG_ACCS_READY_REPORT);
            }
            UTPvidHelper.processOtherPvid(iIntValue, map2);
            if (UTPluginMgr.getInstance().getUTPluginConfigMgr().isOpen()) {
                ReadonlyMap readonlyMap3 = new ReadonlyMap(map2);
                String str2 = (String) map2.get(LogField.PAGE.toString());
                String str3 = (String) map2.get(LogField.ARG1.toString());
                String str4 = (String) map2.get(LogField.ARG2.toString());
                String str5 = (String) map2.get(LogField.ARG3.toString());
                try {
                    Iterator openUTPluginMapIterator = UTPluginMgr.getInstance().getUTPluginConfigMgr().getOpenUTPluginMapIterator();
                    while (openUTPluginMapIterator.hasNext()) {
                        UTPlugin uTPlugin = (UTPlugin) ((Map.Entry) openUTPluginMapIterator.next()).getValue();
                        if (uTPlugin != null) {
                            HashMap map3 = map2;
                            readonlyMap2 = readonlyMap3;
                            try {
                                processPluginMap(uTPlugin, map3, str2, iIntValue, str3, str4, str5, readonlyMap2);
                            } catch (Throwable th) {
                                map2 = map3;
                                try {
                                    if (e.a) {
                                        e.h(TAG, th, new Object[0]);
                                    } else {
                                        continue;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (e.a) {
                                        e.h(TAG, th, new Object[0]);
                                    }
                                    readonlyMap = readonlyMap2;
                                    if (UTPluginMgr.getInstance().getUTPluginConfigMgr().isAsyncOpen()) {
                                        sendLog(map2, iIntValue, arrayList);
                                        return;
                                    }
                                    if (readonlyMap == null) {
                                        readonlyMap = new ReadonlyMap(map2);
                                    }
                                    final ReadonlyMap readonlyMap4 = readonlyMap;
                                    final String str6 = (String) map2.get(LogField.PAGE.toString());
                                    final String str7 = (String) map2.get(LogField.ARG1.toString());
                                    final String str8 = (String) map2.get(LogField.ARG2.toString());
                                    final String str9 = (String) map2.get(LogField.ARG3.toString());
                                    final ArrayList arrayList2 = new ArrayList(arrayList);
                                    o oVarB = o.b();
                                    Runnable runnable = new Runnable() { // from class: com.ut.mini.UTTracker.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            try {
                                                Iterator openAsyncUTPluginMapIterator = UTPluginMgr.getInstance().getUTPluginConfigMgr().getOpenAsyncUTPluginMapIterator();
                                                while (openAsyncUTPluginMapIterator.hasNext()) {
                                                    UTPlugin uTPlugin2 = (UTPlugin) ((Map.Entry) openAsyncUTPluginMapIterator.next()).getValue();
                                                    if (uTPlugin2 != null) {
                                                        try {
                                                            UTTracker.processPluginMap(uTPlugin2, map2, str6, iIntValue, str7, str8, str9, readonlyMap4);
                                                        } catch (Throwable th3) {
                                                            if (e.a) {
                                                                e.h(UTTracker.TAG, th3, new Object[0]);
                                                            }
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th4) {
                                                if (e.a) {
                                                    e.h(UTTracker.TAG, th4, new Object[0]);
                                                }
                                            }
                                            UTTracker.this.sendLog(map2, iIntValue, arrayList2);
                                        }
                                    };
                                    oVarB.getClass();
                                    o.d(runnable);
                                }
                            }
                        } else {
                            readonlyMap2 = readonlyMap3;
                        }
                        readonlyMap3 = readonlyMap2;
                    }
                    readonlyMap2 = readonlyMap3;
                } catch (Throwable th3) {
                    th = th3;
                    readonlyMap2 = readonlyMap3;
                }
                readonlyMap = readonlyMap2;
            } else {
                readonlyMap = null;
            }
            if (UTPluginMgr.getInstance().getUTPluginConfigMgr().isAsyncOpen()) {
                sendLog(map2, iIntValue, arrayList);
                return;
            }
            if (readonlyMap == null) {
                readonlyMap = new ReadonlyMap(map2);
            }
            final Map readonlyMap5 = readonlyMap;
            final String str10 = (String) map2.get(LogField.PAGE.toString());
            final String str11 = (String) map2.get(LogField.ARG1.toString());
            final String str12 = (String) map2.get(LogField.ARG2.toString());
            final String str13 = (String) map2.get(LogField.ARG3.toString());
            final List arrayList3 = new ArrayList(arrayList);
            o oVarB2 = o.b();
            Runnable runnable2 = new Runnable() { // from class: com.ut.mini.UTTracker.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Iterator openAsyncUTPluginMapIterator = UTPluginMgr.getInstance().getUTPluginConfigMgr().getOpenAsyncUTPluginMapIterator();
                        while (openAsyncUTPluginMapIterator.hasNext()) {
                            UTPlugin uTPlugin2 = (UTPlugin) ((Map.Entry) openAsyncUTPluginMapIterator.next()).getValue();
                            if (uTPlugin2 != null) {
                                try {
                                    UTTracker.processPluginMap(uTPlugin2, map2, str10, iIntValue, str11, str12, str13, readonlyMap5);
                                } catch (Throwable th4) {
                                    if (e.a) {
                                        e.h(UTTracker.TAG, th4, new Object[0]);
                                    }
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        if (e.a) {
                            e.h(UTTracker.TAG, th5, new Object[0]);
                        }
                    }
                    UTTracker.this.sendLog(map2, iIntValue, arrayList3);
                }
            };
            oVarB2.getClass();
            o.d(runnable2);
        } catch (Exception unused2) {
        }
    }

    public void setAppKey(String str) {
        this.mAppkey = str;
    }

    public void setCommitImmediatelyExposureBlock(String str) {
        TrackerFrameLayout.setCommitImmediatelyExposureBlock(str);
    }

    public void setExposureSpmAB(View view, String str, String str2) {
        ExposureUtils.setExposureSpmAB(view, str, str2);
    }

    public void setExposureSpmCD(View view, String str, String str2) {
        ExposureUtils.setExposureSpmCD(view, str, str2);
    }

    public void setExposureTag(View view, String str, String str2, Map<String, String> map) {
        ExposureUtils.setExposure(view, str, str2, map);
    }

    public synchronized void setGlobalProperty(String str, String str2) {
        try {
            if (m.e(str) || str2 == null) {
                e.i("setGlobalProperty", new Object[]{"key is null or key is empty or value is null,please check it!"});
            } else {
                this.mGlobalArgsMap.put(str, str2);
                if (!this.mGlobalArgsList.contains(str)) {
                    this.mGlobalArgsList.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setH5Url(String str) {
        if (str != null) {
            UTVariables.getInstance().setH5Url(str);
        }
    }

    public void setPageSessionPropertiesRule(Activity activity, ArrayList<Integer> arrayList, ArrayList<String> arrayList2) {
        UTPagePropertiesHelper.setPageSessionPropertiesRule(activity, arrayList, arrayList2);
    }

    public void setPageStatusCode(Object obj, int i) {
        UTPageHitHelper.getInstance().setPageStatusCode(obj, i);
    }

    public void setTrackId(String str) {
        this.mTrackerId = str;
    }

    public void skipNextPageBack() {
        UTPageHitHelper.getInstance().skipNextPageBack();
    }

    public void skipPage(Object obj) {
        UTTrackerListenerMgr.getInstance().skipPage(obj);
        UTPageHitHelper.getInstance().skipPage(obj);
    }

    public void skipPageBack(Activity activity) {
        UTPageHitHelper.getInstance().skipBack(activity);
    }

    @Deprecated
    public void skipPageBackForever(Activity activity, boolean z) {
        UTPageHitHelper.getInstance().skipBackForever(activity, z);
    }

    public void updateNextPageProperties(Map<String, String> map) {
        UTTrackerListenerMgr.getInstance().updateNextPageProperties(this, map);
        UTPageHitHelper.getInstance().updateNextPageProperties(map);
    }

    public void updateNextPageTmpProperties(Map<String, String> map) {
        removeIllegalTmpProperties(map);
        UTPageHitHelper.getInstance().updateNextPageTmpProperties(map);
    }

    public void updateNextPageUtparam(String str) {
        UTTrackerListenerMgr.getInstance().updateNextPageUtparam(str);
        UTPageHitHelper.getInstance().updateNextPageUtparam(str);
    }

    public void updateNextPageUtparamCnt(String str) {
        UTPageHitHelper.getInstance().updateNextPageUtparamCnt(str);
    }

    public void updatePageName(Object obj, String str) {
        UTTrackerListenerMgr.getInstance().updatePageName(this, obj, str);
        UTPageHitHelper.getInstance().updatePageName(obj, str);
    }

    public void updatePageProperties(Object obj, Map<String, String> map) {
        e.f(TAG, new Object[]{"updatePageProperties", map});
        UTTrackerListenerMgr.getInstance().updatePageProperties(this, obj, map);
        UTPageHitHelper.getInstance().updatePageProperties(obj, map);
        UTTrackerListenerMgr.getInstance().updatePagePropertiesEnd(this, obj);
    }

    public void updatePageStatus(Object obj, UTPageStatus uTPageStatus) {
        UTTrackerListenerMgr.getInstance().updatePageStatus(obj);
        UTPageHitHelper.getInstance().updatePageStatus(obj, uTPageStatus);
    }

    public void updatePageTmpProperties(Object obj, Map<String, String> map) {
        e.f(TAG, new Object[]{"updatePageTmpProperties", map});
        removeIllegalTmpProperties(map);
        UTPageHitHelper.getInstance().updatePageTmpProperties(obj, map);
    }

    public void updatePageUrl(Object obj, Uri uri) {
        UTTrackerListenerMgr.getInstance().updatePageUrl(obj, uri);
        UTPageHitHelper.getInstance().updatePageUrl(obj, uri);
    }

    public void updatePageUtparam(Object obj, String str) {
        UTTrackerListenerMgr.getInstance().updatePageUtparam(obj, str);
        UTPageHitHelper.getInstance().updatePageUtparam(obj, str);
    }

    public void pageAppear(Object obj, String str) {
        pageAppear(obj, str, false);
    }

    public void pageAppearDonotSkip(Object obj, String str) {
        pageAppear(obj, str, true);
    }

    public void refreshExposureData(String str) {
        TrackerFrameLayout.refreshExposureData(str);
    }

    public void pageAppear(Object obj, String str, boolean z) {
        UTPageHitHelper.getInstance().pageAppear(obj, str, z);
    }
}
