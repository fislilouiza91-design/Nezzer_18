package com.ut.mini;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.analytics.core.config.q;
import com.taobao.ju.track.JTrack;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.ugc.aaf.base.net.error.NetError;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import com.ut.mini.internal.UTTeamWork;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import ph.e;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTHybridHelper {
    private static final String TAG = "UTHybridHelper";
    private static UTHybridHelper s_instance = new UTHybridHelper();

    private String _getPageEventObjectCacheKey(Object obj) {
        return (obj instanceof String ? (String) obj : obj.getClass().getSimpleName()) + obj.hashCode();
    }

    private void beginEvent(Map<String, String> map, Object obj, String str, String str2, Map<String, String> map2) {
        try {
            UTEvent eventByKey = UTEventTracker.getInstance().getEventByKey(UTEventTracker.getInstance().getKeyForObject(obj));
            eventByKey.setEventId(2001);
            eventByKey.setContext(obj);
            eventByKey.setPageName(str);
            eventByKey.setArg1(str2);
            eventByKey.updateProperties(map2);
            eventByKey.setH5Pv(true);
            UTEventTracker.getInstance().beginEvent(eventByKey);
            map.put(UTEvent.TAG_UTEVENT, "1");
        } catch (Exception unused) {
        }
    }

    private boolean checkUtUpdateSpm(Map<String, String> map) {
        if (map == null || !"1".equals(map.get("_ut_update_spm"))) {
            return false;
        }
        e.f(TAG, new Object[]{"_ut_update_spm=1"});
        return true;
    }

    private String getH5PageName(String str, String str2) {
        if (str != null && !m.e(str)) {
            return str;
        }
        if (m.e(str2)) {
            return "";
        }
        int iIndexOf = str2.indexOf("?");
        return iIndexOf == -1 ? str2 : str2.substring(0, iIndexOf);
    }

    public static UTHybridHelper getInstance() {
        return s_instance;
    }

    private Map<String, String> getUTPageStateObjectSpmMap(Object obj, Map<String, String> map, String str, Map<String, String> map2) {
        return getUTPageStateObjectSpmMap(obj, map, str, "", map2, false);
    }

    private void h5Ctrl(String str, Date date, Map<String, String> map) throws IllegalAccessException, InstantiationException {
        int i;
        Map<String, String> mapH5CtrlParseArgsWithAplus;
        try {
            i = Integer.parseInt(str);
        } catch (Throwable unused) {
            i = -1;
        }
        if (i == -1 || map == null || map.size() == 0) {
            return;
        }
        String h5PageName = getH5PageName(map.get("urlpagename"), map.get(ANetBridge.KEY_URL));
        if (h5PageName == null || m.e(h5PageName)) {
            e.j("h5Ctrl", new Object[]{"pageName is null,return"});
            return;
        }
        String str2 = map.get("logkey");
        if (str2 == null || m.e(str2)) {
            e.j("h5Ctrl", new Object[]{"logkey is null,return"});
            return;
        }
        String str3 = map.get("utjstype");
        map.remove("utjstype");
        if (str3 == null || str3.equals("0")) {
            mapH5CtrlParseArgsWithAplus = h5CtrlParseArgsWithAplus(map);
        } else {
            mapH5CtrlParseArgsWithAplus = str3.equals("1") ? h5CtrlParseArgsWithOutAplus(map) : null;
        }
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(h5PageName, i, str2, null, null, mapH5CtrlParseArgsWithAplus);
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            defaultTracker.send(uTOriginalCustomHitBuilder.build());
        } else {
            e.i("h5Ctrl event error", new Object[]{"Fatal Error,must call setRequestAuthentication method first."});
        }
    }

    private void h5Ctrl2(Map<String, String> map) throws IllegalAccessException, InstantiationException {
        int i;
        if (map == null || map.size() == 0) {
            return;
        }
        try {
            i = Integer.parseInt(map.remove("funcId"));
        } catch (Throwable unused) {
            i = -1;
        }
        if (i == -1) {
            return;
        }
        String strRemove = map.remove(ANetBridge.KEY_URL);
        if (strRemove == null || m.e(strRemove)) {
            e.j("h5Ctrl", new Object[]{"pageName is null,return"});
            return;
        }
        String strRemove2 = map.remove("logkey");
        if (strRemove2 == null || m.e(strRemove2)) {
            e.j("h5Ctrl", new Object[]{"logkey is null,return"});
            return;
        }
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(strRemove, i, strRemove2, null, null, map);
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            defaultTracker.send(uTOriginalCustomHitBuilder.build());
        } else {
            e.i("h5Ctrl event error", new Object[]{"Fatal Error,must call setRequestAuthentication method first."});
        }
    }

    private Map<String, String> h5CtrlParseArgsWithAplus(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get("logkeyargs");
        if (str == null) {
            str = "";
        }
        map2.put("_lka", str);
        String str2 = map.get("cna");
        if (str2 == null) {
            str2 = "";
        }
        map2.put("_cna", str2);
        String str3 = map.get("extendargs");
        map2.put("_h5ea", str3 != null ? str3 : "");
        map2.put("_ish5", "1");
        return map2;
    }

    private Map<String, String> h5CtrlParseArgsWithOutAplus(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get("extendargs");
        if (str == null) {
            str = "";
        }
        map2.put("_h5ea", str);
        map2.put("_ish5", "1");
        return map2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c9 A[Catch: Exception -> 0x00cf, TRY_LEAVE, TryCatch #0 {Exception -> 0x00cf, blocks: (B:42:0x00b7, B:44:0x00c9), top: B:60:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00de  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fb  */
    private void h5Page(Date date, Map<String, String> map, Object obj) throws IllegalAccessException, InstantiationException {
        Map<String, String> mapH5PageParseArgsWithAplus;
        Map<String, String> map2;
        int i;
        String refPage;
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder;
        Map<String, String> map3;
        int i2;
        UTTracker defaultTracker;
        Object obj2;
        Map<String, String> mapBuild;
        Map<String, String> map4;
        String strD;
        Map<String, String> nextPageProperties;
        Map<String, String> nextPageTmpProperties;
        e.d();
        if (map == null || map.size() == 0) {
            return;
        }
        String str = map.get("urlpagename");
        String str2 = map.get(ANetBridge.KEY_URL);
        String h5PageName = getH5PageName(str, str2);
        if (h5PageName == null || m.e(h5PageName)) {
            e.i("h5Page", new Object[]{"pageName is null,return"});
            return;
        }
        String str3 = map.get("utjstype");
        map.remove("utjstype");
        try {
            if (str3 != null && !str3.equals("0")) {
                if (str3.equals("1")) {
                    mapH5PageParseArgsWithAplus = h5PageParseArgsWithOutAplus(map);
                } else {
                    map2 = null;
                }
                if (UTPageHitHelper.getInstance().isH52001(obj)) {
                    i = 2001;
                } else {
                    i = NetError.CODE_SERVER_AUTHFAILURE;
                }
                refPage = UTVariables.getInstance().getRefPage();
                map3 = map2;
                uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(h5PageName, i, refPage, null, null, map3);
                i2 = i;
                if (2001 == i2) {
                    UTVariables.getInstance().setRefPage(h5PageName);
                    nextPageProperties = UTPageHitHelper.getInstance().getNextPageProperties(obj);
                    if (nextPageProperties != null && nextPageProperties.size() > 0) {
                        uTOriginalCustomHitBuilder.setProperties(nextPageProperties);
                    }
                    nextPageTmpProperties = UTPageHitHelper.getInstance().getNextPageTmpProperties(obj);
                    if (nextPageTmpProperties != null && nextPageTmpProperties.size() > 0) {
                        uTOriginalCustomHitBuilder.setTmpProperties(nextPageTmpProperties);
                    }
                    if (obj instanceof Activity) {
                        uTOriginalCustomHitBuilder.setProperties(getUTPageStateObjectSpmMap(obj, map, str2, nextPageProperties));
                    }
                }
                strD = q.c().d(Uri.parse(str2), (Map) null);
                if (!m.e(strD)) {
                    uTOriginalCustomHitBuilder.setProperty("_tpk", strD);
                }
                defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
                if (defaultTracker != null) {
                    mapBuild = uTOriginalCustomHitBuilder.build();
                    if (i2 == 2001) {
                        UTPageSequenceMgr.pushNode(obj, mapBuild);
                        obj2 = obj;
                        map4 = mapBuild;
                        beginEvent(map4, obj2, h5PageName, refPage, map3);
                    } else {
                        map4 = mapBuild;
                        obj2 = obj;
                    }
                    defaultTracker.send(UTPvidHelper.processH5PagePvid(i2, map4));
                } else {
                    obj2 = obj;
                    e.i("h5Page event error", new Object[]{"Fatal Error,must call setRequestAuthentication method first."});
                }
                UTPageHitHelper.getInstance().setH5Called(obj2);
            }
            mapH5PageParseArgsWithAplus = h5PageParseArgsWithAplus(map);
            strD = q.c().d(Uri.parse(str2), (Map) null);
            if (!m.e(strD)) {
                uTOriginalCustomHitBuilder.setProperty("_tpk", strD);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        map2 = mapH5PageParseArgsWithAplus;
        if (UTPageHitHelper.getInstance().isH52001(obj)) {
            i = 2001;
        } else {
            i = NetError.CODE_SERVER_AUTHFAILURE;
        }
        refPage = UTVariables.getInstance().getRefPage();
        map3 = map2;
        uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(h5PageName, i, refPage, null, null, map3);
        i2 = i;
        if (2001 == i2) {
            UTVariables.getInstance().setRefPage(h5PageName);
            nextPageProperties = UTPageHitHelper.getInstance().getNextPageProperties(obj);
            if (nextPageProperties != null) {
                uTOriginalCustomHitBuilder.setProperties(nextPageProperties);
            }
            nextPageTmpProperties = UTPageHitHelper.getInstance().getNextPageTmpProperties(obj);
            if (nextPageTmpProperties != null) {
                uTOriginalCustomHitBuilder.setTmpProperties(nextPageTmpProperties);
            }
            if (obj instanceof Activity) {
                uTOriginalCustomHitBuilder.setProperties(getUTPageStateObjectSpmMap(obj, map, str2, nextPageProperties));
            }
        }
        defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            mapBuild = uTOriginalCustomHitBuilder.build();
            if (i2 == 2001) {
                UTPageSequenceMgr.pushNode(obj, mapBuild);
                obj2 = obj;
                map4 = mapBuild;
                beginEvent(map4, obj2, h5PageName, refPage, map3);
            } else {
                map4 = mapBuild;
                obj2 = obj;
            }
            defaultTracker.send(UTPvidHelper.processH5PagePvid(i2, map4));
        } else {
            obj2 = obj;
            e.i("h5Page event error", new Object[]{"Fatal Error,must call setRequestAuthentication method first."});
        }
        UTPageHitHelper.getInstance().setH5Called(obj2);
    }

    private void h5Page2(Map<String, String> map, Object obj) throws IllegalAccessException, InstantiationException {
        Map<String, String> map2;
        Map<String, String> uTPageStateObjectSpmMap;
        Object obj2 = obj;
        e.d();
        if (map == null || map.size() == 0) {
            e.j("h5Page2", new Object[]{"dataMap is null or empty,return"});
            return;
        }
        String strRemove = map.remove(ANetBridge.KEY_URL);
        if (strRemove == null || m.e(strRemove)) {
            e.j("h5Page2", new Object[]{"pageName is null,return"});
            return;
        }
        String refPage = UTVariables.getInstance().getRefPage();
        int i = UTPageHitHelper.getInstance().isH52001(obj2) ? 2001 : NetError.CODE_SERVER_AUTHFAILURE;
        HashMap map3 = new HashMap(map);
        HashMap map4 = new HashMap();
        if (2001 == i) {
            UTVariables.getInstance().setRefPage(strRemove);
            Map<String, String> nextPageProperties = UTPageHitHelper.getInstance().getNextPageProperties(obj2);
            if (nextPageProperties != null && nextPageProperties.size() > 0) {
                map3.putAll(nextPageProperties);
            }
            Map<String, String> nextPageTmpProperties = UTPageHitHelper.getInstance().getNextPageTmpProperties(obj2);
            if (nextPageTmpProperties != null && nextPageTmpProperties.size() > 0) {
                map4.putAll(nextPageTmpProperties);
            }
            if ((obj2 instanceof Activity) && (uTPageStateObjectSpmMap = getUTPageStateObjectSpmMap(obj2, map, strRemove, map.get("_h5url"), nextPageProperties)) != null) {
                map3.putAll(uTPageStateObjectSpmMap);
            }
        }
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(strRemove, i, refPage, null, null, map3);
        uTOriginalCustomHitBuilder.setTmpProperties(map4);
        try {
            String strD = q.c().d(Uri.parse(map.get("_h5url")), (Map) null);
            if (!m.e(strD)) {
                uTOriginalCustomHitBuilder.setProperty("_tpk", strD);
            }
        } catch (Throwable th) {
            e.h((String) null, th, new Object[0]);
        }
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            Map<String, String> mapBuild = uTOriginalCustomHitBuilder.build();
            if (i == 2001) {
                UTPageSequenceMgr.pushNode(obj2, mapBuild);
                beginEvent(mapBuild, obj2, strRemove, refPage, map3);
                map2 = mapBuild;
                obj2 = obj2;
            } else {
                map2 = mapBuild;
            }
            defaultTracker.send(UTPvidHelper.processH5PagePvid(i, map2));
        } else {
            e.i("h5Page event error", new Object[]{"Fatal Error,must call setRequestAuthentication method first."});
        }
        UTPageHitHelper.getInstance().setH5Called(obj2);
    }

    private Map<String, String> h5PageParseArgsWithAplus(Map<String, String> map) {
        Map argsMap;
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get(ANetBridge.KEY_URL);
        map2.put("_h5url", str == null ? "" : str);
        if (str != null) {
            try {
                int iIndexOf = str.indexOf(63);
                if (iIndexOf > 0 && (argsMap = JTrack.Page.getArgsMap(str.substring(0, iIndexOf), Uri.parse(str))) != null) {
                    map2.putAll(argsMap);
                }
            } catch (Throwable unused) {
            }
        }
        if (str != null) {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("spm");
            if (queryParameter == null || m.e(queryParameter)) {
                map2.put("spm", "0.0.0.0");
            } else {
                map2.put("spm", queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter(UTDataCollectorNodeColumn.SCM);
            if (queryParameter2 != null && !m.e(queryParameter2)) {
                map2.put(UTDataCollectorNodeColumn.SCM, queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter("pg1stepk");
            if (queryParameter3 != null && !m.e(queryParameter3)) {
                map2.put("pg1stepk", queryParameter3);
            }
            if (!m.e(uri.getQueryParameter("point"))) {
                map2.put("issb", "1");
            }
        } else {
            map2.put("spm", "0.0.0.0");
        }
        String str2 = map.get("spmcnt");
        if (str2 == null) {
            str2 = "";
        }
        map2.put("_spmcnt", str2);
        String str3 = map.get("spmpre");
        if (str3 == null) {
            str3 = "";
        }
        map2.put("_spmpre", str3);
        String str4 = map.get("lzsid");
        if (str4 == null) {
            str4 = "";
        }
        map2.put("_lzsid", str4);
        String str5 = map.get("extendargs");
        if (str5 == null) {
            str5 = "";
        }
        map2.put("_h5ea", str5);
        String str6 = map.get("cna");
        map2.put("_cna", str6 != null ? str6 : "");
        map2.put("_ish5", "1");
        return map2;
    }

    private Map<String, String> h5PageParseArgsWithOutAplus(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get(ANetBridge.KEY_URL);
        if (str == null) {
            str = "";
        }
        map2.put("_h5url", str);
        String str2 = map.get("extendargs");
        map2.put("_h5ea", str2 != null ? str2 : "");
        map2.put("_ish5", "1");
        return map2;
    }

    public void h5UT(Map<String, String> map, Object obj) throws IllegalAccessException, InstantiationException {
        if (e.a) {
            e.f(TAG, new Object[]{"h5UT view", obj, "dataMap", map});
        }
        if (map == null || map.size() == 0) {
            e.i(TAG, new Object[]{"h5UT dataMap is empty"});
            return;
        }
        String str = map.get("functype");
        if (str == null) {
            e.i(TAG, new Object[]{"h5UT funcType is null"});
            return;
        }
        String str2 = map.get("utjstype");
        if (str2 != null && !str2.equals("0") && !str2.equals("1")) {
            e.i(TAG, new Object[]{"h5UT utjstype should be 1 or 0 or null"});
            return;
        }
        map.remove("functype");
        Date date = new Date();
        if (!str.equals("2001")) {
            h5Ctrl(str, date, map);
        } else {
            h5Page(date, map, obj);
            UTTeamWork.getInstance().dispatchH5JSCall(obj, map);
        }
    }

    public void h5UT2(Map<String, String> map, Object obj) throws IllegalAccessException, InstantiationException {
        if (e.a) {
            e.f(TAG, new Object[]{"h5UT2 view", obj, "dataMap", map});
        }
        if (map == null || map.size() == 0) {
            e.i("h5UT", new Object[]{"dataMap is empty"});
            return;
        }
        String strRemove = map.remove("functype");
        if (strRemove == null) {
            e.i("h5UT", new Object[]{"funcType is null"});
            return;
        }
        if (strRemove.equals("page")) {
            map.remove("funcId");
            h5Page2(map, obj);
            UTTeamWork.getInstance().dispatchH5JSCall(obj, map);
        } else if (strRemove.equals("ctrl")) {
            h5Ctrl2(map);
        }
    }

    public void setH5Url(String str) {
        UTAnalytics.getInstance().getDefaultTracker().setH5Url(str);
    }

    private Map<String, String> getUTPageStateObjectSpmMap(Object obj, Map<String, String> map, String str, String str2, Map<String, String> map2) {
        return getUTPageStateObjectSpmMap(obj, map, str, str2, map2, true);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0333  */
    /* JADX WARN: Code duplicated, block: B:104:0x034b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0354  */
    /* JADX WARN: Code duplicated, block: B:110:0x035d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0366  */
    /* JADX WARN: Code duplicated, block: B:116:0x036f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0378  */
    /* JADX WARN: Code duplicated, block: B:122:0x0381  */
    /* JADX WARN: Code duplicated, block: B:125:0x038e  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:55:0x0101  */
    /* JADX WARN: Code duplicated, block: B:58:0x010b  */
    /* JADX WARN: Code duplicated, block: B:64:0x011e A[PHI: r3 r13
      0x011e: PHI (r3v7 java.lang.String) = (r3v5 java.lang.String), (r3v4 java.lang.String) binds: [B:75:0x01bf, B:62:0x011b] A[DONT_GENERATE, DONT_INLINE]
      0x011e: PHI (r13v40 java.lang.String) = (r13v5 java.lang.String), (r13v4 java.lang.String) binds: [B:75:0x01bf, B:62:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0121  */
    /* JADX WARN: Code duplicated, block: B:67:0x0133  */
    /* JADX WARN: Code duplicated, block: B:70:0x014d  */
    /* JADX WARN: Code duplicated, block: B:73:0x018c  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:79:0x0233  */
    /* JADX WARN: Code duplicated, block: B:81:0x0253  */
    /* JADX WARN: Code duplicated, block: B:84:0x0279  */
    /* JADX WARN: Code duplicated, block: B:85:0x0289  */
    /* JADX WARN: Code duplicated, block: B:88:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:90:0x02b3 A[PHI: r13 r19 r21 r24 r26
      0x02b3: PHI (r13v24 java.lang.String) = (r13v18 java.lang.String), (r13v34 java.lang.String) binds: [B:100:0x0331, B:87:0x02a2] A[DONT_GENERATE, DONT_INLINE]
      0x02b3: PHI (r19v8 java.lang.String) = (r19v6 java.lang.String), (r19v12 java.lang.String) binds: [B:100:0x0331, B:87:0x02a2] A[DONT_GENERATE, DONT_INLINE]
      0x02b3: PHI (r21v1 java.lang.Object) = (r21v0 java.lang.Object), (r21v3 java.lang.Object) binds: [B:100:0x0331, B:87:0x02a2] A[DONT_GENERATE, DONT_INLINE]
      0x02b3: PHI (r24v2 java.lang.String) = (r24v1 java.lang.String), (r24v3 java.lang.String) binds: [B:100:0x0331, B:87:0x02a2] A[DONT_GENERATE, DONT_INLINE]
      0x02b3: PHI (r26v2 java.lang.String) = (r26v1 java.lang.String), (r26v4 java.lang.String) binds: [B:100:0x0331, B:87:0x02a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:93:0x02da  */
    /* JADX WARN: Code duplicated, block: B:94:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:97:0x0305  */
    /* JADX WARN: Code duplicated, block: B:98:0x0315  */
    private Map<String, String> getUTPageStateObjectSpmMap(Object obj, Map<String, String> map, String str, String str2, Map<String, String> map2, boolean z) {
        String str3;
        String str4;
        char c;
        String str5;
        char c2;
        String queryParameter;
        String queryParameter2;
        String strRefreshUtParam;
        String strRefreshUtParam2;
        String queryParameter3;
        boolean z2;
        Object obj2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        HashMap map3;
        String str14;
        UTPageHitHelper.UTPageStateObject orNewUTPageStateObject = UTPageHitHelper.getInstance().getOrNewUTPageStateObject(obj);
        if (orNewUTPageStateObject == null) {
            return null;
        }
        if (map2 != null) {
            str3 = map2.get("utparam-url");
            str4 = map2.get("utparam-cnt");
        } else {
            str3 = "";
            str4 = "";
        }
        if (z) {
            String str15 = map.get("spm-cnt");
            String str16 = map.get("utparam-cnt");
            String queryParameter4 = map.get("spm-url");
            String queryParameter5 = map.get("utparam-url");
            String queryParameter6 = map.get(UTDataCollectorNodeColumn.SCM);
            try {
                if (TextUtils.isEmpty(str2)) {
                    c = 2;
                } else {
                    c = 2;
                    try {
                        Uri uri = Uri.parse(str2);
                        if (TextUtils.isEmpty(queryParameter4)) {
                            queryParameter4 = uri.getQueryParameter("spm");
                        }
                        if (TextUtils.isEmpty(queryParameter5)) {
                            queryParameter5 = uri.getQueryParameter("utparam");
                        }
                        if (TextUtils.isEmpty(queryParameter6)) {
                            queryParameter6 = uri.getQueryParameter(UTDataCollectorNodeColumn.SCM);
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
            }
            try {
                if (!TextUtils.isEmpty(str)) {
                    Uri uri2 = Uri.parse(str);
                    if (TextUtils.isEmpty(queryParameter4)) {
                        queryParameter4 = uri2.getQueryParameter("spm");
                    }
                    if (TextUtils.isEmpty(queryParameter5)) {
                        queryParameter5 = uri2.getQueryParameter("utparam");
                    }
                    if (TextUtils.isEmpty(queryParameter6)) {
                        queryParameter6 = uri2.getQueryParameter(UTDataCollectorNodeColumn.SCM);
                    }
                }
            } catch (Exception unused3) {
            }
            str5 = str15;
            strRefreshUtParam = str16;
            queryParameter = queryParameter4;
            strRefreshUtParam2 = queryParameter5;
            queryParameter3 = queryParameter6;
            c2 = 0;
        } else {
            c = 2;
            str5 = map.get("spmcnt");
            String str17 = map.get("utparamcnt");
            c2 = 0;
            try {
                Uri uri3 = Uri.parse(str);
                queryParameter = uri3.getQueryParameter("spm");
                try {
                    queryParameter2 = uri3.getQueryParameter("utparam");
                    try {
                        queryParameter3 = uri3.getQueryParameter(UTDataCollectorNodeColumn.SCM);
                        strRefreshUtParam = str17;
                        strRefreshUtParam2 = queryParameter2;
                    } catch (Exception unused4) {
                        strRefreshUtParam = str17;
                        strRefreshUtParam2 = queryParameter2;
                        queryParameter3 = null;
                    }
                } catch (Exception unused5) {
                    queryParameter2 = null;
                    strRefreshUtParam = str17;
                    strRefreshUtParam2 = queryParameter2;
                    queryParameter3 = null;
                    if (TextUtils.isEmpty(orNewUTPageStateObject.mSpmUrl)) {
                        orNewUTPageStateObject.mSpmUrl = queryParameter;
                    }
                    if (TextUtils.isEmpty(orNewUTPageStateObject.mUtparamUrl)) {
                        orNewUTPageStateObject.mUtparamUrl = strRefreshUtParam2;
                    }
                    if (TextUtils.isEmpty(orNewUTPageStateObject.mScmUrl)) {
                        orNewUTPageStateObject.mScmUrl = queryParameter3;
                    }
                    if (orNewUTPageStateObject.mIsH5Page) {
                        orNewUTPageStateObject.mSpmCnt = str5;
                        orNewUTPageStateObject.mSpmUrl = queryParameter;
                        if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKey())) {
                            orNewUTPageStateObject.mSpmPre = UTPageHitHelper.getInstance().getLastCacheKeySpmUrl();
                        }
                        orNewUTPageStateObject.mScmUrl = queryParameter3;
                        if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKey())) {
                            orNewUTPageStateObject.mScmPre = UTPageHitHelper.getInstance().getLastCacheKeyScmUrl();
                        }
                        orNewUTPageStateObject.mIsBack = true;
                        strRefreshUtParam = UTPageHitHelper.getInstance().refreshUtParam(strRefreshUtParam, str4);
                        orNewUTPageStateObject.mUtparamCnt = strRefreshUtParam;
                        strRefreshUtParam2 = UTPageHitHelper.getInstance().refreshUtParam(UTPageHitHelper.getInstance().refreshUtParam(strRefreshUtParam2, str3), UTPageHitHelper.getInstance().getLastCacheKeyUtParamCnt());
                        orNewUTPageStateObject.mUtparamUrl = strRefreshUtParam2;
                        if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKeyUtParam())) {
                            orNewUTPageStateObject.mUtparamPre = UTPageHitHelper.getInstance().getLastCacheKeyUtParam();
                        }
                        UTPageHitHelper.getInstance().setLastCacheKey(_getPageEventObjectCacheKey(obj));
                        UTPageHitHelper.getInstance().setLastCacheKeySpmUrl(queryParameter);
                        UTPageHitHelper.getInstance().setLastCacheKeyScmUrl(queryParameter3);
                        UTPageHitHelper.getInstance().setLastCacheKeyUtParam(strRefreshUtParam2);
                        UTPageHitHelper.getInstance().setLastCacheKeyUtParamCnt(strRefreshUtParam);
                        if (e.a) {
                            String lastCacheKey = UTPageHitHelper.getInstance().getLastCacheKey();
                            String lastCacheKeySpmUrl = UTPageHitHelper.getInstance().getLastCacheKeySpmUrl();
                            String lastCacheKeyUtParam = UTPageHitHelper.getInstance().getLastCacheKeyUtParam();
                            String lastCacheKeyUtParamCnt = UTPageHitHelper.getInstance().getLastCacheKeyUtParamCnt();
                            Object[] objArr = new Object[8];
                            objArr[c2] = "h5Page mLastCacheKey";
                            objArr[1] = lastCacheKey;
                            objArr[c] = "mLastCacheKeySpmUrl";
                            objArr[3] = lastCacheKeySpmUrl;
                            objArr[4] = "mLastCacheKeyUtParam";
                            objArr[5] = lastCacheKeyUtParam;
                            objArr[6] = "mLastCacheKeyUtParamCnt";
                            objArr[7] = lastCacheKeyUtParamCnt;
                            e.f(TAG, objArr);
                            z2 = true;
                            e.f(TAG, new Object[]{"UTHybridHelper lPageStateObject PageStatMap", orNewUTPageStateObject.getPageStatMap(false)});
                        } else {
                            z2 = true;
                        }
                    } else {
                        orNewUTPageStateObject.mSpmCnt = str5;
                        orNewUTPageStateObject.mSpmUrl = queryParameter;
                        if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKey())) {
                            orNewUTPageStateObject.mSpmPre = UTPageHitHelper.getInstance().getLastCacheKeySpmUrl();
                        }
                        orNewUTPageStateObject.mScmUrl = queryParameter3;
                        if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKey())) {
                            orNewUTPageStateObject.mScmPre = UTPageHitHelper.getInstance().getLastCacheKeyScmUrl();
                        }
                        orNewUTPageStateObject.mIsBack = true;
                        strRefreshUtParam = UTPageHitHelper.getInstance().refreshUtParam(strRefreshUtParam, str4);
                        orNewUTPageStateObject.mUtparamCnt = strRefreshUtParam;
                        strRefreshUtParam2 = UTPageHitHelper.getInstance().refreshUtParam(UTPageHitHelper.getInstance().refreshUtParam(strRefreshUtParam2, str3), UTPageHitHelper.getInstance().getLastCacheKeyUtParamCnt());
                        orNewUTPageStateObject.mUtparamUrl = strRefreshUtParam2;
                        if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKeyUtParam())) {
                            orNewUTPageStateObject.mUtparamPre = UTPageHitHelper.getInstance().getLastCacheKeyUtParam();
                        }
                        UTPageHitHelper.getInstance().setLastCacheKey(_getPageEventObjectCacheKey(obj));
                        UTPageHitHelper.getInstance().setLastCacheKeySpmUrl(queryParameter);
                        UTPageHitHelper.getInstance().setLastCacheKeyScmUrl(queryParameter3);
                        UTPageHitHelper.getInstance().setLastCacheKeyUtParam(strRefreshUtParam2);
                        UTPageHitHelper.getInstance().setLastCacheKeyUtParamCnt(strRefreshUtParam);
                        if (e.a) {
                            String lastCacheKey2 = UTPageHitHelper.getInstance().getLastCacheKey();
                            String lastCacheKeySpmUrl2 = UTPageHitHelper.getInstance().getLastCacheKeySpmUrl();
                            String lastCacheKeyUtParam2 = UTPageHitHelper.getInstance().getLastCacheKeyUtParam();
                            String lastCacheKeyUtParamCnt2 = UTPageHitHelper.getInstance().getLastCacheKeyUtParamCnt();
                            Object[] objArr2 = new Object[8];
                            objArr2[c2] = "h5Page mLastCacheKey";
                            objArr2[1] = lastCacheKey2;
                            objArr2[c] = "mLastCacheKeySpmUrl";
                            objArr2[3] = lastCacheKeySpmUrl2;
                            objArr2[4] = "mLastCacheKeyUtParam";
                            objArr2[5] = lastCacheKeyUtParam2;
                            objArr2[6] = "mLastCacheKeyUtParamCnt";
                            objArr2[7] = lastCacheKeyUtParamCnt2;
                            e.f(TAG, objArr2);
                            z2 = true;
                            e.f(TAG, new Object[]{"UTHybridHelper lPageStateObject PageStatMap", orNewUTPageStateObject.getPageStatMap(false)});
                        } else {
                            z2 = true;
                        }
                    }
                    orNewUTPageStateObject.mIsH5Page = z2;
                    if (z) {
                        str8 = map.get("spm-pre");
                        obj2 = "utparam-url";
                        str6 = strRefreshUtParam2;
                        e.f(TAG, new Object[]{"UTHybridHelper spm-pre", str8});
                        if (TextUtils.isEmpty(str8)) {
                            str8 = orNewUTPageStateObject.mSpmPre;
                            e.f(TAG, new Object[]{"UTHybridHelper mSpmPre", str8});
                        }
                        str14 = map.get("scm-pre");
                        e.f(TAG, new Object[]{"UTHybridHelper scm-pre", str14});
                        if (TextUtils.isEmpty(str14)) {
                            String str18 = orNewUTPageStateObject.mScmPre;
                            e.f(TAG, new Object[]{"UTHybridHelper mScmPre", str18});
                            str10 = str18;
                        } else {
                            str10 = str14;
                        }
                        str11 = map.get("utparam-pre");
                        e.f(TAG, new Object[]{"UTHybridHelper utparam-pre", str11});
                        if (TextUtils.isEmpty(str11)) {
                            str12 = orNewUTPageStateObject.mUtparamPre;
                            e.f(TAG, new Object[]{"UTHybridHelper mUtparamPre", str12});
                        } else {
                            str12 = str11;
                        }
                    } else {
                        obj2 = "utparam-url";
                        str6 = strRefreshUtParam2;
                        str7 = map.get("spmpre");
                        e.f(TAG, new Object[]{"UTHybridHelper _spmpre", str7});
                        if (TextUtils.isEmpty(str7)) {
                            str8 = orNewUTPageStateObject.mSpmPre;
                            e.f(TAG, new Object[]{"UTHybridHelper mSpmPre", str8});
                        } else {
                            str8 = str7;
                        }
                        str9 = map.get("scmpre");
                        e.f(TAG, new Object[]{"UTHybridHelper _scmpre", str9});
                        if (TextUtils.isEmpty(str9)) {
                            String str19 = orNewUTPageStateObject.mScmPre;
                            e.f(TAG, new Object[]{"UTHybridHelper mScmPre", str19});
                            str10 = str19;
                        } else {
                            str10 = str9;
                        }
                        str11 = map.get("utparampre");
                        e.f(TAG, new Object[]{"UTHybridHelper _utparampre", str11});
                        if (TextUtils.isEmpty(str11)) {
                            str12 = orNewUTPageStateObject.mUtparamPre;
                            e.f(TAG, new Object[]{"UTHybridHelper mUtparamPre", str12});
                        } else {
                            str12 = str11;
                        }
                    }
                    str13 = str8;
                    map3 = new HashMap();
                    if (!TextUtils.isEmpty(str5)) {
                        map3.put("spm-cnt", str5);
                    }
                    if (!TextUtils.isEmpty(queryParameter)) {
                        map3.put("spm-url", queryParameter);
                    }
                    if (!TextUtils.isEmpty(str13)) {
                        map3.put("spm-pre", str13);
                    }
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        map3.put(UTDataCollectorNodeColumn.SCM, queryParameter3);
                    }
                    if (!TextUtils.isEmpty(str10)) {
                        map3.put("scm-pre", str10);
                    }
                    if (!TextUtils.isEmpty(strRefreshUtParam)) {
                        map3.put("utparam-cnt", strRefreshUtParam);
                    }
                    if (!TextUtils.isEmpty(str6)) {
                        map3.put(obj2, str6);
                    }
                    if (!TextUtils.isEmpty(str12)) {
                        map3.put("utparam-pre", str12);
                    }
                    return map3;
                }
            } catch (Exception unused6) {
                queryParameter = null;
            }
        }
        if (TextUtils.isEmpty(orNewUTPageStateObject.mSpmUrl)) {
            orNewUTPageStateObject.mSpmUrl = queryParameter;
        }
        if (TextUtils.isEmpty(orNewUTPageStateObject.mUtparamUrl)) {
            orNewUTPageStateObject.mUtparamUrl = strRefreshUtParam2;
        }
        if (TextUtils.isEmpty(orNewUTPageStateObject.mScmUrl)) {
            orNewUTPageStateObject.mScmUrl = queryParameter3;
        }
        if (orNewUTPageStateObject.mIsH5Page || checkUtUpdateSpm(map)) {
            orNewUTPageStateObject.mSpmCnt = str5;
            orNewUTPageStateObject.mSpmUrl = queryParameter;
            if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKey())) {
                orNewUTPageStateObject.mSpmPre = UTPageHitHelper.getInstance().getLastCacheKeySpmUrl();
            }
            orNewUTPageStateObject.mScmUrl = queryParameter3;
            if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKey())) {
                orNewUTPageStateObject.mScmPre = UTPageHitHelper.getInstance().getLastCacheKeyScmUrl();
            }
            orNewUTPageStateObject.mIsBack = true;
            strRefreshUtParam = UTPageHitHelper.getInstance().refreshUtParam(strRefreshUtParam, str4);
            orNewUTPageStateObject.mUtparamCnt = strRefreshUtParam;
            strRefreshUtParam2 = UTPageHitHelper.getInstance().refreshUtParam(UTPageHitHelper.getInstance().refreshUtParam(strRefreshUtParam2, str3), UTPageHitHelper.getInstance().getLastCacheKeyUtParamCnt());
            orNewUTPageStateObject.mUtparamUrl = strRefreshUtParam2;
            if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKeyUtParam())) {
                orNewUTPageStateObject.mUtparamPre = UTPageHitHelper.getInstance().getLastCacheKeyUtParam();
            }
            UTPageHitHelper.getInstance().setLastCacheKey(_getPageEventObjectCacheKey(obj));
            UTPageHitHelper.getInstance().setLastCacheKeySpmUrl(queryParameter);
            UTPageHitHelper.getInstance().setLastCacheKeyScmUrl(queryParameter3);
            UTPageHitHelper.getInstance().setLastCacheKeyUtParam(strRefreshUtParam2);
            UTPageHitHelper.getInstance().setLastCacheKeyUtParamCnt(strRefreshUtParam);
            if (e.a) {
                String lastCacheKey3 = UTPageHitHelper.getInstance().getLastCacheKey();
                String lastCacheKeySpmUrl3 = UTPageHitHelper.getInstance().getLastCacheKeySpmUrl();
                String lastCacheKeyUtParam3 = UTPageHitHelper.getInstance().getLastCacheKeyUtParam();
                String lastCacheKeyUtParamCnt3 = UTPageHitHelper.getInstance().getLastCacheKeyUtParamCnt();
                Object[] objArr3 = new Object[8];
                objArr3[c2] = "h5Page mLastCacheKey";
                objArr3[1] = lastCacheKey3;
                objArr3[c] = "mLastCacheKeySpmUrl";
                objArr3[3] = lastCacheKeySpmUrl3;
                objArr3[4] = "mLastCacheKeyUtParam";
                objArr3[5] = lastCacheKeyUtParam3;
                objArr3[6] = "mLastCacheKeyUtParamCnt";
                objArr3[7] = lastCacheKeyUtParamCnt3;
                e.f(TAG, objArr3);
                z2 = true;
                e.f(TAG, new Object[]{"UTHybridHelper lPageStateObject PageStatMap", orNewUTPageStateObject.getPageStatMap(false)});
            } else {
                z2 = true;
            }
        } else {
            z2 = true;
        }
        orNewUTPageStateObject.mIsH5Page = z2;
        if (z) {
            str8 = map.get("spm-pre");
            obj2 = "utparam-url";
            str6 = strRefreshUtParam2;
            e.f(TAG, new Object[]{"UTHybridHelper spm-pre", str8});
            if (TextUtils.isEmpty(str8)) {
                str8 = orNewUTPageStateObject.mSpmPre;
                e.f(TAG, new Object[]{"UTHybridHelper mSpmPre", str8});
            }
            str14 = map.get("scm-pre");
            e.f(TAG, new Object[]{"UTHybridHelper scm-pre", str14});
            if (TextUtils.isEmpty(str14)) {
                String str110 = orNewUTPageStateObject.mScmPre;
                e.f(TAG, new Object[]{"UTHybridHelper mScmPre", str110});
                str10 = str110;
            } else {
                str10 = str14;
            }
            str11 = map.get("utparam-pre");
            e.f(TAG, new Object[]{"UTHybridHelper utparam-pre", str11});
            if (TextUtils.isEmpty(str11)) {
                str12 = orNewUTPageStateObject.mUtparamPre;
                e.f(TAG, new Object[]{"UTHybridHelper mUtparamPre", str12});
            } else {
                str12 = str11;
            }
        } else {
            obj2 = "utparam-url";
            str6 = strRefreshUtParam2;
            str7 = map.get("spmpre");
            e.f(TAG, new Object[]{"UTHybridHelper _spmpre", str7});
            if (TextUtils.isEmpty(str7)) {
                str8 = orNewUTPageStateObject.mSpmPre;
                e.f(TAG, new Object[]{"UTHybridHelper mSpmPre", str8});
            } else {
                str8 = str7;
            }
            str9 = map.get("scmpre");
            e.f(TAG, new Object[]{"UTHybridHelper _scmpre", str9});
            if (TextUtils.isEmpty(str9)) {
                String str111 = orNewUTPageStateObject.mScmPre;
                e.f(TAG, new Object[]{"UTHybridHelper mScmPre", str111});
                str10 = str111;
            } else {
                str10 = str9;
            }
            str11 = map.get("utparampre");
            e.f(TAG, new Object[]{"UTHybridHelper _utparampre", str11});
            if (TextUtils.isEmpty(str11)) {
                str12 = orNewUTPageStateObject.mUtparamPre;
                e.f(TAG, new Object[]{"UTHybridHelper mUtparamPre", str12});
            } else {
                str12 = str11;
            }
        }
        str13 = str8;
        map3 = new HashMap();
        if (!TextUtils.isEmpty(str5)) {
            map3.put("spm-cnt", str5);
        }
        if (!TextUtils.isEmpty(queryParameter)) {
            map3.put("spm-url", queryParameter);
        }
        if (!TextUtils.isEmpty(str13)) {
            map3.put("spm-pre", str13);
        }
        if (!TextUtils.isEmpty(queryParameter3)) {
            map3.put(UTDataCollectorNodeColumn.SCM, queryParameter3);
        }
        if (!TextUtils.isEmpty(str10)) {
            map3.put("scm-pre", str10);
        }
        if (!TextUtils.isEmpty(strRefreshUtParam)) {
            map3.put("utparam-cnt", strRefreshUtParam);
        }
        if (!TextUtils.isEmpty(str6)) {
            map3.put(obj2, str6);
        }
        if (!TextUtils.isEmpty(str12)) {
            map3.put("utparam-pre", str12);
        }
        return map3;
    }
}
