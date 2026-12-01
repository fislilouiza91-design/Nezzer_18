package com.ut.mini;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import anet.channel.session.h;
import com.alibaba.analytics.core.config.q;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.fastjson.JSON;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.ut.mini.extend.JTrackExtend;
import com.ut.mini.extend.UTExtendSwitch;
import com.ut.mini.module.UTOperationStack;
import com.ut.mini.module.trackerlistener.UTTrackerListenerMgr;
import fh.a;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import org.android.agoo.message.MessageService;
import ph.e;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTPageHitHelper {
    private static final String FORCE_SPM_CNT = "force-spm-cnt";
    private static final String FORCE_SPM_URL = "force-spm-url";
    static final String ISBF = "isbf";
    static final String ISFM = "isfm";
    private static final int MAX_SKIP_CLEAR_PAGE_OBJECT_CACHE_CAPACITY = 100;
    private static final int MAX_SPM_OBJECT_CACHE_CAPACITY = 50;
    static final String SKIPBK = "skipbk";
    static final String SPM_URL = "spm-url";
    private static final String TAG = "UTPageHitHelper";
    static final String UTPARAM_CNT = "utparam-cnt";
    static final String UTPARAM_PRE = "utparam-pre";
    static final String UTPARAM_URL = "utparam-url";
    static final String UT_ISBK = "ut_isbk";
    private static UTPageHitHelper s_instance = new UTPageHitHelper();
    private static ArrayList<PageChangeListener> mPageChangerListeners = new ArrayList<>();
    private Map<String, UTPageStateObject> mPageStateObjects = new HashMap();
    private Queue<String> mClearUTPageStateObjectList = new LinkedList();
    private String mLastCacheKey = null;
    private String mLastCacheKeySpmUrl = null;
    private String mLastCacheKeyScmUrl = null;
    private String mLastCacheKeyUtParam = null;
    private String mLastCacheKeyUtParamCnt = null;
    private boolean mIsTurnOff = false;
    private Map<String, String> mPageProperties = new HashMap();
    private Map<String, UTPageEventObject> mPageEventObjects = new HashMap();
    private String mCurrentPageCacheKey = null;
    private Map<String, String> mNextPageProperties = new HashMap();
    private Map<String, String> mNextPageTmpProperties = new HashMap();
    private boolean mNextPageSkipBack = false;
    private Map<String, String> mBackupNextPageProperties = null;
    private Map<String, String> mBackupNextPageTmpProperties = null;
    private String mCurPage = null;
    private Queue<UTPageEventObject> mSkipClearPageObjectList = new LinkedList();
    private Map<String, String> mSPMObjectMap = new HashMap();
    private Queue<String> mSPMObjectList = new LinkedList();

    public interface PageChangeListener {
        void onPageAppear(Object obj);

        void onPageDisAppear(Object obj);
    }

    public static class UTPageEventObject {
        private Map<String, String> mPageProperties = new HashMap();
        private long mPageAppearTimestamp = 0;
        private long mPageStayTimstamp = 0;
        private Uri mPageUrl = null;
        private String mPageName = null;
        private String mRefPage = null;
        private UTPageStatus mPageStatus = null;
        private boolean mIsPageAppearCalled = false;
        private boolean mIsSkipPage = false;
        private boolean mIsH5Called = false;
        private String mCacheKey = null;
        private int mPageStatusCode = 0;
        private Map<String, String> mNextPageProperties = null;
        private Map<String, String> mPageTmpProperties = new HashMap();
        private Map<String, String> mNextPageTmpProperties = null;

        public String getCacheKey() {
            return this.mCacheKey;
        }

        public Map<String, String> getNextPageProperties() {
            return this.mNextPageProperties;
        }

        public Map<String, String> getNextPageTmpProperties() {
            return this.mNextPageTmpProperties;
        }

        public long getPageAppearTimestamp() {
            return this.mPageAppearTimestamp;
        }

        public String getPageName() {
            return this.mPageName;
        }

        public Map<String, String> getPageProperties() {
            return this.mPageProperties;
        }

        public UTPageStatus getPageStatus() {
            return this.mPageStatus;
        }

        public int getPageStatusCode() {
            return this.mPageStatusCode;
        }

        public long getPageStayTimstamp() {
            return this.mPageStayTimstamp;
        }

        public Map<String, String> getPageTmpProperties() {
            return this.mPageTmpProperties;
        }

        public Uri getPageUrl() {
            return this.mPageUrl;
        }

        public String getRefPage() {
            return this.mRefPage;
        }

        public boolean isH5Called() {
            return this.mIsH5Called;
        }

        public boolean isPageAppearCalled() {
            return this.mIsPageAppearCalled;
        }

        public boolean isSkipPage() {
            return this.mIsSkipPage;
        }

        public void resetPropertiesWithoutSkipFlagAndH5Flag() {
            this.mPageProperties = new HashMap();
            this.mPageTmpProperties = new HashMap();
            this.mPageAppearTimestamp = 0L;
            this.mPageStayTimstamp = 0L;
            this.mPageUrl = null;
            this.mPageName = null;
            this.mRefPage = null;
            UTPageStatus uTPageStatus = this.mPageStatus;
            if (uTPageStatus == null || uTPageStatus != UTPageStatus.UT_H5_IN_WebView) {
                this.mPageStatus = null;
            }
            this.mIsPageAppearCalled = false;
            this.mIsH5Called = false;
            this.mPageStatusCode = 0;
            this.mNextPageProperties = null;
            this.mNextPageTmpProperties = null;
        }

        public void setCacheKey(String str) {
            this.mCacheKey = str;
        }

        public void setH5Called() {
            this.mIsH5Called = true;
        }

        public void setNextPageProperties(Map<String, String> map) {
            this.mNextPageProperties = map;
        }

        public void setNextPageTmpProperties(Map<String, String> map) {
            this.mNextPageTmpProperties = map;
        }

        public void setPageAppearCalled() {
            this.mIsPageAppearCalled = true;
        }

        public void setPageAppearTimestamp(long j) {
            this.mPageAppearTimestamp = j;
        }

        public void setPageName(String str) {
            this.mPageName = str;
        }

        public void setPageProperties(Map<String, String> map) {
            this.mPageProperties = map;
        }

        public void setPageStatus(UTPageStatus uTPageStatus) {
            this.mPageStatus = uTPageStatus;
        }

        public void setPageStatusCode(int i) {
            this.mPageStatusCode = i;
        }

        public void setPageStayTimstamp(long j) {
            this.mPageStayTimstamp = j;
        }

        public void setPageTmpProperties(Map<String, String> map) {
            this.mPageTmpProperties = map;
        }

        public void setPageUrl(Uri uri) {
            this.mPageUrl = uri;
        }

        public void setRefPage(String str) {
            this.mRefPage = str;
        }

        public void setToSkipPage() {
            this.mIsSkipPage = true;
        }
    }

    public static class UTPageStateObject {
        public String mSpmCnt = null;
        public String mSpmUrl = null;
        public String mSpmPre = null;
        public boolean mIsBack = false;
        public boolean mIsFrame = false;
        public boolean mIsSwitchBackground = false;
        public String mUtparamCnt = null;
        public String mUtparamUrl = null;
        public String mUtparamPre = null;
        public String mScmUrl = null;
        public String mScmPre = null;
        boolean mIsSkipBack = false;
        boolean mIsSkipBackForever = false;
        public boolean mIsH5Page = false;

        public Map<String, String> getPageStatMap(boolean z) {
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(this.mSpmCnt)) {
                map.put("spm-cnt", this.mSpmCnt);
            }
            if (!TextUtils.isEmpty(this.mSpmUrl)) {
                map.put(UTPageHitHelper.SPM_URL, this.mSpmUrl);
            }
            if (!TextUtils.isEmpty(this.mSpmPre)) {
                map.put("spm-pre", this.mSpmPre);
            }
            if (!TextUtils.isEmpty(this.mScmPre)) {
                map.put("scm-pre", this.mScmPre);
            }
            if (this.mIsSwitchBackground) {
                map.put(UTPageHitHelper.ISBF, "1");
            } else if (this.mIsFrame && z) {
                map.put(UTPageHitHelper.ISFM, "1");
            } else if (this.mIsBack) {
                map.put(UTPageHitHelper.UT_ISBK, "1");
            }
            if (!TextUtils.isEmpty(this.mUtparamCnt)) {
                map.put(UTPageHitHelper.UTPARAM_CNT, this.mUtparamCnt);
            }
            if (!TextUtils.isEmpty(this.mUtparamUrl)) {
                map.put(UTPageHitHelper.UTPARAM_URL, this.mUtparamUrl);
            }
            if (!TextUtils.isEmpty(this.mUtparamPre)) {
                map.put(UTPageHitHelper.UTPARAM_PRE, this.mUtparamPre);
            }
            return map;
        }
    }

    private void _clearPageDisAppearContext() {
        this.mPageProperties = new HashMap();
        this.mCurrentPageCacheKey = null;
        this.mCurPage = null;
        this.mBackupNextPageProperties = null;
        this.mBackupNextPageTmpProperties = null;
        UTVariables.getInstance().setBackupH5Url(null);
    }

    private synchronized void _clearUTPageEventObjectCache(UTPageEventObject uTPageEventObject) {
        if (this.mPageEventObjects.containsKey(uTPageEventObject.getCacheKey())) {
            this.mPageEventObjects.remove(uTPageEventObject.getCacheKey());
        }
    }

    private synchronized UTPageEventObject _getOrNewAUTPageEventObject(Object obj) {
        String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(obj);
        if (this.mPageEventObjects.containsKey(str_getPageEventObjectCacheKey)) {
            return this.mPageEventObjects.get(str_getPageEventObjectCacheKey);
        }
        UTPageEventObject uTPageEventObject = new UTPageEventObject();
        this.mPageEventObjects.put(str_getPageEventObjectCacheKey, uTPageEventObject);
        uTPageEventObject.setCacheKey(str_getPageEventObjectCacheKey);
        return uTPageEventObject;
    }

    private static String _getOutsideTTID(Uri uri) {
        List<String> queryParameters;
        if (uri == null || (queryParameters = uri.getQueryParameters(MtopJSBridge.MtopJSParam.TTID)) == null) {
            return null;
        }
        for (String str : queryParameters) {
            if (!str.contains("@") && !str.contains("%40")) {
                return str;
            }
        }
        return null;
    }

    private String _getPageEventObjectCacheKey(Object obj) {
        return (obj instanceof String ? (String) obj : obj.getClass().getSimpleName()) + obj.hashCode();
    }

    private static String _getPageName(Object obj) {
        String simpleName = obj.getClass().getSimpleName();
        return simpleName.toLowerCase().endsWith("activity") ? h.b(8, 0, simpleName) : simpleName;
    }

    private String _getSpmByUri(Uri uri) {
        String queryParameter = uri.getQueryParameter("spm");
        if (m.e(queryParameter)) {
            try {
                uri = Uri.parse(URLDecoder.decode(uri.toString(), "UTF-8"));
                queryParameter = uri.getQueryParameter("spm");
            } catch (Exception e) {
                e.l("", e, new Object[0]);
            }
        }
        if (!m.e(queryParameter)) {
            return queryParameter;
        }
        String queryParameter2 = uri.getQueryParameter(UTDataCollectorNodeColumn.SPM_URL);
        if (!m.e(queryParameter2)) {
            return queryParameter2;
        }
        try {
            return Uri.parse(URLDecoder.decode(uri.toString(), "UTF-8")).getQueryParameter(UTDataCollectorNodeColumn.SPM_URL);
        } catch (Exception e2) {
            e.l("", e2, new Object[0]);
            return queryParameter2;
        }
    }

    private synchronized void _putUTPageEventObjectToCache(String str, UTPageEventObject uTPageEventObject) {
        this.mPageEventObjects.put(str, uTPageEventObject);
    }

    private synchronized void _releaseUTPageStateObject() {
        if (this.mClearUTPageStateObjectList.size() > 100) {
            for (int i = 0; i < 50; i++) {
                String strPoll = this.mClearUTPageStateObjectList.poll();
                if (strPoll != null && this.mPageStateObjects.containsKey(strPoll)) {
                    this.mPageStateObjects.remove(strPoll);
                }
            }
        }
    }

    private synchronized void _removeUTPageEventObject(Object obj) {
        String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(obj);
        if (this.mPageEventObjects.containsKey(str_getPageEventObjectCacheKey)) {
            this.mPageEventObjects.remove(str_getPageEventObjectCacheKey);
        }
    }

    public static synchronized void addPageChangerListener(PageChangeListener pageChangeListener) {
        if (pageChangeListener == null) {
            return;
        }
        if (!mPageChangerListeners.contains(pageChangeListener)) {
            mPageChangerListeners.add(pageChangeListener);
        }
    }

    private void clearMapEmptyValue(Map<String, Object> map) {
        try {
            Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Object value = it.next().getValue();
                if (value == null) {
                    it.remove();
                } else if ((value instanceof String) && TextUtils.isEmpty((String) value)) {
                    it.remove();
                }
            }
        } catch (Exception e) {
            e.f("", new Object[]{e});
        }
    }

    private void clearUTPageStateObject(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        map.remove("spm-cnt");
        map.remove(SPM_URL);
        map.remove("spm-pre");
        map.remove(UTPARAM_CNT);
        map.remove(UTPARAM_URL);
        map.remove(UTPARAM_PRE);
        map.remove("scm-pre");
    }

    private UTPageStateObject copyUTPageStateObject(UTPageStateObject uTPageStateObject) {
        if (uTPageStateObject == null) {
            return null;
        }
        UTPageStateObject uTPageStateObject2 = new UTPageStateObject();
        uTPageStateObject2.mSpmCnt = uTPageStateObject.mSpmCnt;
        uTPageStateObject2.mSpmUrl = uTPageStateObject.mSpmUrl;
        uTPageStateObject2.mSpmPre = uTPageStateObject.mSpmPre;
        uTPageStateObject2.mIsBack = uTPageStateObject.mIsBack;
        uTPageStateObject2.mIsFrame = uTPageStateObject.mIsFrame;
        uTPageStateObject2.mIsSwitchBackground = uTPageStateObject.mIsSwitchBackground;
        uTPageStateObject2.mUtparamCnt = uTPageStateObject.mUtparamCnt;
        uTPageStateObject2.mUtparamUrl = uTPageStateObject.mUtparamUrl;
        uTPageStateObject2.mUtparamPre = uTPageStateObject.mUtparamPre;
        uTPageStateObject2.mScmUrl = uTPageStateObject.mScmUrl;
        uTPageStateObject2.mScmPre = uTPageStateObject.mScmPre;
        uTPageStateObject2.mIsSkipBack = uTPageStateObject.mIsSkipBack;
        uTPageStateObject2.mIsSkipBackForever = uTPageStateObject.mIsSkipBackForever;
        return uTPageStateObject2;
    }

    public static synchronized void disPathcherPageChangerEvent(int i, Object obj) {
        try {
            int size = mPageChangerListeners.size();
            for (int i2 = 0; i2 < size; i2++) {
                PageChangeListener pageChangeListener = mPageChangerListeners.get(i2);
                if (pageChangeListener != null) {
                    if (i == 0) {
                        pageChangeListener.onPageAppear(obj);
                    } else {
                        pageChangeListener.onPageDisAppear(obj);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static Map<String, String> encodeUtParam(Map<String, String> map) {
        if (map == null) {
            return map;
        }
        try {
            String str = map.get(UTPARAM_CNT);
            if (!TextUtils.isEmpty(str)) {
                map.put(UTPARAM_CNT, URLEncoder.encode(str));
            }
        } catch (Throwable th) {
            e.h((String) null, th, new Object[0]);
        }
        try {
            String str2 = map.get(UTPARAM_URL);
            if (!TextUtils.isEmpty(str2)) {
                map.put(UTPARAM_URL, URLEncoder.encode(str2));
            }
        } catch (Throwable th2) {
            e.h((String) null, th2, new Object[0]);
        }
        try {
            String str3 = map.get(UTPARAM_PRE);
            if (!TextUtils.isEmpty(str3)) {
                map.put(UTPARAM_PRE, URLEncoder.encode(str3));
            }
        } catch (Throwable th3) {
            e.h((String) null, th3, new Object[0]);
        }
        try {
            String str4 = map.get("ut_seq");
            if (!TextUtils.isEmpty(str4)) {
                map.put("ut_seq", URLEncoder.encode(str4));
            }
        } catch (Throwable th4) {
            e.h((String) null, th4, new Object[0]);
        }
        return map;
    }

    private void forceSetSpm(UTPageStateObject uTPageStateObject, Map<String, String> map) {
        if (uTPageStateObject == null || map == null) {
            return;
        }
        String str = map.get(FORCE_SPM_CNT);
        if (!TextUtils.isEmpty(str)) {
            uTPageStateObject.mSpmCnt = str;
        }
        String str2 = map.get(FORCE_SPM_URL);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        uTPageStateObject.mSpmUrl = str2;
    }

    public static UTPageHitHelper getInstance() {
        return s_instance;
    }

    private String getSpmUrl(Map<String, String> map, String str) {
        if (map != null) {
            String str2 = map.get(SPM_URL);
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            String str3 = map.get(UTDataCollectorNodeColumn.SPM_URL);
            if (!TextUtils.isEmpty(str3)) {
                return str3;
            }
            if (TextUtils.isEmpty(str)) {
                String str4 = map.get("spm");
                return !TextUtils.isEmpty(str4) ? str4 : "";
            }
        }
        return str;
    }

    private static boolean isDefaultActivityName(Object obj, String str) {
        String str_getPageName;
        return (obj instanceof Activity) && (str_getPageName = _getPageName(obj)) != null && str_getPageName.equalsIgnoreCase(str);
    }

    private boolean isEmptyMap(Map<String, Object> map) {
        return map == null || map.size() < 1;
    }

    private Map<String, Object> parseJsonToMap(String str) {
        try {
            return (Map) JSON.parseObject(str, Map.class);
        } catch (Exception unused) {
            return null;
        }
    }

    private void refreshUTPageStateObject(UTPageStateObject uTPageStateObject, Map<String, String> map, String str, String str2, String str3, String str4) {
        String str5 = map.get("spm-cnt");
        if (TextUtils.isEmpty(str5)) {
            uTPageStateObject.mSpmCnt = map.get(UTDataCollectorNodeColumn.SPM_CNT);
        } else {
            uTPageStateObject.mSpmCnt = str5;
        }
        uTPageStateObject.mSpmUrl = getSpmUrl(map, str);
        if (TextUtils.isEmpty(this.mLastCacheKey)) {
            uTPageStateObject.mSpmPre = "";
        } else {
            uTPageStateObject.mSpmPre = this.mLastCacheKeySpmUrl;
        }
        if (TextUtils.isEmpty(str3)) {
            uTPageStateObject.mScmUrl = map.get(UTDataCollectorNodeColumn.SCM);
        } else {
            uTPageStateObject.mScmUrl = str3;
        }
        if (TextUtils.isEmpty(this.mLastCacheKey)) {
            uTPageStateObject.mScmPre = "";
        } else {
            uTPageStateObject.mScmPre = this.mLastCacheKeyScmUrl;
        }
        String strRefreshUtParam = refreshUtParam(map.get(UTPARAM_CNT), str4);
        if (TextUtils.isEmpty(strRefreshUtParam)) {
            uTPageStateObject.mUtparamCnt = "";
        } else {
            uTPageStateObject.mUtparamCnt = strRefreshUtParam;
        }
        uTPageStateObject.mUtparamUrl = refreshUtParam(str2, refreshUtParam(map.get(UTPARAM_URL), !TextUtils.isEmpty(this.mLastCacheKey) ? this.mLastCacheKeyUtParamCnt : ""));
        if (TextUtils.isEmpty(this.mLastCacheKey)) {
            uTPageStateObject.mUtparamPre = "";
        } else {
            uTPageStateObject.mUtparamPre = this.mLastCacheKeyUtParam;
        }
    }

    public synchronized void _releaseSPMCacheObj(String str) {
        try {
            if (!this.mSPMObjectList.contains(str)) {
                this.mSPMObjectList.add(str);
            }
            if (this.mSPMObjectList.size() > 100) {
                for (int i = 0; i < 50; i++) {
                    String strPoll = this.mSPMObjectList.poll();
                    if (strPoll != null && this.mSPMObjectMap.containsKey(strPoll)) {
                        this.mSPMObjectMap.remove(strPoll);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void _releaseSkipFlagAndH5FlagPageObject(UTPageEventObject uTPageEventObject) {
        try {
            uTPageEventObject.resetPropertiesWithoutSkipFlagAndH5Flag();
            if (!this.mSkipClearPageObjectList.contains(uTPageEventObject)) {
                this.mSkipClearPageObjectList.add(uTPageEventObject);
            }
            if (this.mSkipClearPageObjectList.size() > 200) {
                for (int i = 0; i < 100; i++) {
                    UTPageEventObject uTPageEventObjectPoll = this.mSkipClearPageObjectList.poll();
                    if (uTPageEventObjectPoll != null && this.mPageEventObjects.containsKey(uTPageEventObjectPoll.getCacheKey())) {
                        this.mPageEventObjects.remove(uTPageEventObjectPoll.getCacheKey());
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String getCurrentPageName() {
        return this.mCurPage;
    }

    public String getLastCacheKey() {
        return this.mLastCacheKey;
    }

    public String getLastCacheKeyScmUrl() {
        return this.mLastCacheKeyScmUrl;
    }

    public String getLastCacheKeySpmUrl() {
        return this.mLastCacheKeySpmUrl;
    }

    public String getLastCacheKeyUtParam() {
        return this.mLastCacheKeyUtParam;
    }

    public String getLastCacheKeyUtParamCnt() {
        return this.mLastCacheKeyUtParamCnt;
    }

    public synchronized Map<String, String> getNextPageProperties(Object obj) {
        if (obj == null) {
            return null;
        }
        return _getOrNewAUTPageEventObject(obj).getNextPageProperties();
    }

    public synchronized Map<String, String> getNextPageTmpProperties(Object obj) {
        if (obj == null) {
            return null;
        }
        return _getOrNewAUTPageEventObject(obj).getNextPageTmpProperties();
    }

    public synchronized UTPageStateObject getOrNewUTPageStateObject(Object obj) {
        try {
            if (!(obj instanceof Activity)) {
                return null;
            }
            String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(obj);
            if (!this.mClearUTPageStateObjectList.contains(str_getPageEventObjectCacheKey)) {
                this.mClearUTPageStateObjectList.add(str_getPageEventObjectCacheKey);
            }
            if (this.mPageStateObjects.containsKey(str_getPageEventObjectCacheKey)) {
                return this.mPageStateObjects.get(str_getPageEventObjectCacheKey);
            }
            UTPageStateObject uTPageStateObject = new UTPageStateObject();
            this.mPageStateObjects.put(str_getPageEventObjectCacheKey, uTPageStateObject);
            return uTPageStateObject;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Map<String, String> getPageAllProperties(Activity activity) throws Throwable {
        Throwable th;
        Intent intent;
        try {
            if (activity != null) {
                try {
                    if (this.mCurrentPageCacheKey != null) {
                        UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(activity);
                        try {
                            if (!uTPageEventObject_getOrNewAUTPageEventObject.isPageAppearCalled()) {
                                e.i("getPagePropertiesWithSpmAndUtparam", new Object[]{"activity isPageAppearCalled is false"});
                                return null;
                            }
                            UTPageStateObject uTPageStateObjectCopyUTPageStateObject = copyUTPageStateObject(getOrNewUTPageStateObject(activity));
                            if (uTPageStateObjectCopyUTPageStateObject == null) {
                                e.i("getPagePropertiesWithSpmAndUtparam", new Object[]{"getOrNewUTPageStateObject is null"});
                                return null;
                            }
                            HashMap map = new HashMap();
                            map.putAll(this.mPageProperties);
                            if (uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties() != null) {
                                map.putAll(uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties());
                            }
                            String str_getSpmByUri = "";
                            String queryParameter = "";
                            String queryParameter2 = "";
                            String queryParameter3 = "";
                            Uri pageUrl = uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl();
                            if (pageUrl == null && (intent = activity.getIntent()) != null) {
                                pageUrl = intent.getData();
                            }
                            if (pageUrl != null) {
                                try {
                                    str_getSpmByUri = _getSpmByUri(pageUrl);
                                } catch (Throwable unused) {
                                }
                                try {
                                    queryParameter = pageUrl.getQueryParameter("utparamcnt");
                                } catch (Throwable unused2) {
                                }
                                try {
                                    queryParameter2 = pageUrl.getQueryParameter("utparam");
                                } catch (Throwable unused3) {
                                }
                                try {
                                    queryParameter3 = pageUrl.getQueryParameter(UTDataCollectorNodeColumn.SCM);
                                } catch (Throwable unused4) {
                                }
                            }
                            String str = str_getSpmByUri;
                            String str2 = queryParameter;
                            String str3 = queryParameter2;
                            String str4 = queryParameter3;
                            boolean zEquals = _getPageEventObjectCacheKey(activity).equals(this.mLastCacheKey);
                            if (uTPageStateObjectCopyUTPageStateObject.mIsSwitchBackground) {
                                uTPageStateObjectCopyUTPageStateObject.mIsBack = false;
                                clearUTPageStateObject(map);
                            } else {
                                if ("1".equals(map.get(SKIPBK)) || uTPageStateObjectCopyUTPageStateObject.mIsSkipBackForever || uTPageStateObjectCopyUTPageStateObject.mIsSkipBack) {
                                    uTPageStateObjectCopyUTPageStateObject.mIsBack = false;
                                    uTPageStateObjectCopyUTPageStateObject.mIsSkipBack = false;
                                }
                                if (!uTPageStateObjectCopyUTPageStateObject.mIsBack || (uTPageStateObjectCopyUTPageStateObject.mIsFrame && zEquals)) {
                                    refreshUTPageStateObject(uTPageStateObjectCopyUTPageStateObject, map, str, str3, str4, str2);
                                }
                            }
                            if (uTPageStateObjectCopyUTPageStateObject.mIsBack) {
                                clearUTPageStateObject(map);
                            }
                            forceSetSpm(uTPageStateObjectCopyUTPageStateObject, map);
                            map.putAll(uTPageStateObjectCopyUTPageStateObject.getPageStatMap(zEquals));
                            return map;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                }
            }
            e.i("getPagePropertiesWithSpmAndUtparam", new Object[]{"activity or CurrentPageCacheKey is null"});
            return null;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public synchronized Map<String, String> getPageProperties(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            Map<String, String> map2 = this.mPageProperties;
            if (map2 != null) {
                map.putAll(map2);
            }
            Map<String, String> pageProperties = _getOrNewAUTPageEventObject(obj).getPageProperties();
            if (pageProperties != null) {
                map.putAll(pageProperties);
            }
            return map;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized String getPageScmPre(Activity activity) {
        if (activity == null) {
            return "";
        }
        UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(activity);
        if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
            return "";
        }
        String str = "";
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(activity);
        if (orNewUTPageStateObject != null) {
            boolean z = orNewUTPageStateObject.mIsBack;
            if (orNewUTPageStateObject.mIsSwitchBackground) {
                str = orNewUTPageStateObject.mScmPre;
            } else {
                boolean z2 = false;
                if (orNewUTPageStateObject.mIsSkipBackForever || orNewUTPageStateObject.mIsSkipBack) {
                    z = false;
                }
                boolean zEquals = _getPageEventObjectCacheKey(activity).equals(this.mLastCacheKey);
                if (!orNewUTPageStateObject.mIsFrame || !zEquals) {
                    z2 = z;
                }
                if (z2) {
                    str = orNewUTPageStateObject.mScmPre;
                } else if (!TextUtils.isEmpty(this.mLastCacheKey)) {
                    str = this.mLastCacheKeyScmUrl;
                }
            }
        }
        if (str == null) {
            str = "";
        }
        return str;
    }

    public synchronized String getPageSpmPre(Activity activity) {
        if (activity == null) {
            return "";
        }
        UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(activity);
        if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
            return "";
        }
        String str = "";
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(activity);
        if (orNewUTPageStateObject != null) {
            boolean z = orNewUTPageStateObject.mIsBack;
            if (orNewUTPageStateObject.mIsSwitchBackground) {
                str = orNewUTPageStateObject.mSpmPre;
            } else {
                boolean z2 = false;
                if (orNewUTPageStateObject.mIsSkipBackForever || orNewUTPageStateObject.mIsSkipBack) {
                    z = false;
                }
                boolean zEquals = _getPageEventObjectCacheKey(activity).equals(this.mLastCacheKey);
                if (!orNewUTPageStateObject.mIsFrame || !zEquals) {
                    z2 = z;
                }
                if (z2) {
                    str = orNewUTPageStateObject.mSpmPre;
                } else if (!TextUtils.isEmpty(this.mLastCacheKey)) {
                    str = this.mLastCacheKeySpmUrl;
                }
            }
        }
        if (str == null) {
            str = "";
        }
        return str;
    }

    public synchronized String getPageSpmUrl(Activity activity) {
        Intent intent;
        if (activity == null) {
            return "";
        }
        UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(activity);
        if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
            return "";
        }
        String str_getSpmByUri = "";
        Uri pageUrl = uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl();
        if (pageUrl == null && (intent = activity.getIntent()) != null) {
            pageUrl = intent.getData();
        }
        if (pageUrl != null) {
            try {
                str_getSpmByUri = _getSpmByUri(pageUrl);
            } catch (Throwable unused) {
            }
        }
        if (!TextUtils.isEmpty(str_getSpmByUri)) {
            return str_getSpmByUri;
        }
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(activity);
        if (orNewUTPageStateObject != null) {
            boolean z = orNewUTPageStateObject.mIsBack;
            if (orNewUTPageStateObject.mIsSwitchBackground) {
                str_getSpmByUri = orNewUTPageStateObject.mSpmUrl;
            } else {
                boolean z2 = false;
                if (orNewUTPageStateObject.mIsSkipBackForever || orNewUTPageStateObject.mIsSkipBack) {
                    z = false;
                }
                boolean zEquals = _getPageEventObjectCacheKey(activity).equals(this.mLastCacheKey);
                if (!orNewUTPageStateObject.mIsFrame || !zEquals) {
                    z2 = z;
                }
                if (z2) {
                    str_getSpmByUri = orNewUTPageStateObject.mSpmUrl;
                } else {
                    Map<String, String> pageProperties = uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties();
                    String str = pageProperties.get(SPM_URL);
                    String str2 = pageProperties.get(UTDataCollectorNodeColumn.SPM_URL);
                    if (TextUtils.isEmpty(str)) {
                        str = !TextUtils.isEmpty(str2) ? str2 : pageProperties.get("spm");
                    }
                    str_getSpmByUri = str;
                }
            }
        }
        if (str_getSpmByUri == null) {
            str_getSpmByUri = "";
        }
        return str_getSpmByUri;
    }

    public synchronized String getPageUrl(Object obj) {
        if (obj == null) {
            return null;
        }
        UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
        if (uTPageEventObject_getOrNewAUTPageEventObject == null || uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl() == null) {
            return null;
        }
        return uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl().toString();
    }

    public synchronized boolean isH52001(Object obj) {
        if (obj != null) {
            UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
            if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() == UTPageStatus.UT_H5_IN_WebView) {
                e.f(TAG, new Object[]{"isH52001:true aPageObject", obj});
                return true;
            }
        }
        e.f(TAG, new Object[]{"isH52001:false aPageObject", obj});
        return false;
    }

    @Deprecated
    public synchronized void pageAppear(Object obj) {
        pageAppear(obj, null, false);
    }

    public void pageAppearByAuto(Activity activity) {
        if (this.mIsTurnOff) {
            return;
        }
        pageAppear(activity);
    }

    public void pageDestroyed(Activity activity) {
        String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(activity);
        if (this.mPageStateObjects.containsKey(str_getPageEventObjectCacheKey)) {
            this.mPageStateObjects.remove(str_getPageEventObjectCacheKey);
        }
        if (this.mClearUTPageStateObjectList.contains(str_getPageEventObjectCacheKey)) {
            this.mClearUTPageStateObjectList.remove(str_getPageEventObjectCacheKey);
        }
        _releaseUTPageStateObject();
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0265 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0270 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x027d  */
    /* JADX WARN: Code duplicated, block: B:117:0x027f  */
    /* JADX WARN: Code duplicated, block: B:125:0x029e  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:134:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:146:0x0303 A[Catch: all -> 0x02f8, TRY_LEAVE, TryCatch #8 {all -> 0x02f8, blocks: (B:137:0x02d1, B:139:0x02eb, B:146:0x0303), top: B:294:0x02d1 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0319  */
    /* JADX WARN: Code duplicated, block: B:162:0x0350  */
    /* JADX WARN: Code duplicated, block: B:167:0x035e  */
    /* JADX WARN: Code duplicated, block: B:170:0x036c A[Catch: all -> 0x0358, TryCatch #6 {all -> 0x0358, blocks: (B:163:0x0352, B:168:0x0360, B:170:0x036c, B:171:0x0373, B:173:0x037d, B:174:0x0383, B:176:0x0389), top: B:290:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x037d A[Catch: all -> 0x0358, TryCatch #6 {all -> 0x0358, blocks: (B:163:0x0352, B:168:0x0360, B:170:0x036c, B:171:0x0373, B:173:0x037d, B:174:0x0383, B:176:0x0389), top: B:290:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0389 A[Catch: all -> 0x0358, TRY_LEAVE, TryCatch #6 {all -> 0x0358, blocks: (B:163:0x0352, B:168:0x0360, B:170:0x036c, B:171:0x0373, B:173:0x037d, B:174:0x0383, B:176:0x0389), top: B:290:0x0352 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:192:0x03e5 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x03eb A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x040e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x041e A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x042e A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x0436 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x043f A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x0445  */
    /* JADX WARN: Code duplicated, block: B:218:0x045f A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x0471 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:228:0x04f3 A[Catch: all -> 0x0045, Exception -> 0x04f9, TRY_LEAVE, TryCatch #5 {Exception -> 0x04f9, blocks: (B:226:0x04e1, B:228:0x04f3), top: B:288:0x04e1, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x0510 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x0530 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x053e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:246:0x054a A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x0553 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:249:0x055b  */
    /* JADX WARN: Code duplicated, block: B:252:0x0563  */
    /* JADX WARN: Code duplicated, block: B:256:0x05bb A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:257:0x05d8 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:262:0x060b A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x0611 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:265:0x0619 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x0625 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:270:0x062a A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x001b, B:6:0x0034, B:12:0x004a, B:14:0x004e, B:17:0x005b, B:19:0x0065, B:21:0x0087, B:23:0x008f, B:25:0x0095, B:26:0x00ac, B:28:0x00b2, B:32:0x00bc, B:34:0x00cd, B:35:0x00d0, B:38:0x00d8, B:40:0x00ec, B:42:0x00f4, B:44:0x00fd, B:46:0x010a, B:47:0x0131, B:49:0x0137, B:51:0x013d, B:53:0x0146, B:56:0x014e, B:59:0x0156, B:66:0x0167, B:69:0x016f, B:71:0x0177, B:73:0x0181, B:76:0x0189, B:78:0x018d, B:79:0x0192, B:109:0x025f, B:111:0x0265, B:112:0x026c, B:114:0x0270, B:118:0x0281, B:120:0x0287, B:122:0x028d, B:123:0x0294, B:128:0x02a5, B:190:0x03df, B:192:0x03e5, B:194:0x03eb, B:196:0x03f5, B:198:0x03f9, B:199:0x03fc, B:223:0x0482, B:226:0x04e1, B:228:0x04f3, B:232:0x050a, B:234:0x0510, B:236:0x051c, B:237:0x0528, B:239:0x0530, B:241:0x0538, B:254:0x057d, B:256:0x05bb, B:260:0x0605, B:262:0x060b, B:270:0x062a, B:263:0x0611, B:265:0x0619, B:267:0x0621, B:268:0x0625, B:257:0x05d8, B:258:0x05df, B:244:0x0540, B:246:0x054a, B:248:0x0553, B:250:0x055d, B:253:0x0565, B:231:0x04fa, B:201:0x0410, B:203:0x041e, B:205:0x042e, B:207:0x0432, B:210:0x043b, B:212:0x043f, B:219:0x046d, B:221:0x0471, B:222:0x0474, B:217:0x045b, B:209:0x0436, B:218:0x045f, B:188:0x03bb, B:62:0x015e, B:259:0x05e0, B:271:0x062e), top: B:279:0x001b, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:284:0x02b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x0337 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0175  */
    @Deprecated
    public synchronized void pageDisAppear(Object obj, UTTracker uTTracker) {
        UTPageEventObject uTPageEventObject;
        boolean z;
        UTPageEventObject uTPageEventObject2;
        String str;
        String str2;
        Map<String, String> map;
        String str3;
        String str_getSpmByUri;
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        Uri pageUrl;
        Object obj2;
        String str4;
        String str5;
        String str6;
        HashMap map2;
        String str7;
        String str8;
        String queryParameter4;
        String str9;
        String str_getOutsideTTID;
        String string;
        UTPageStateObject orNewUTPageStateObject;
        String string2;
        int iIndexOf;
        String strSubstring;
        UTHitBuilders.UTPageHitBuilder uTPageHitBuilder;
        String strD;
        String str10;
        String referPage;
        Map<String, String> pageProperties;
        String pageName;
        Map<? extends String, ? extends String> argsMap;
        String str11;
        boolean z2;
        String string3;
        e.f(TAG, new Object[]{"pageDisAppear aPageObject", obj});
        if (!UTAnalytics.getInstance().isInit()) {
            e.i(TAG, new Object[]{"pageDisAppear", "Please initialize UT_Analytics first"});
            return;
        }
        if (obj == null) {
            e.i("pageDisAppear", new Object[]{"The page object should not be null"});
        } else {
            if (this.mCurrentPageCacheKey == null) {
                e.i("pageDisAppear", new Object[]{"UT has already recorded the page disappear event on this page"});
                return;
            }
            UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
            boolean zIsPageAppearCalled = uTPageEventObject_getOrNewAUTPageEventObject.isPageAppearCalled();
            if (zIsPageAppearCalled) {
                UTTrackerListenerMgr.getInstance().pageDisAppear(uTTracker, obj);
                UTOperationStack.getInstance().addAction("pageDisAppear:".concat(obj.getClass().getSimpleName()));
                if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
                    if (1 == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatusCode()) {
                        this.mNextPageProperties = this.mBackupNextPageProperties;
                        this.mNextPageTmpProperties = this.mBackupNextPageTmpProperties;
                        UTVariables.getInstance().setH5Url(UTVariables.getInstance().getBackupH5Url());
                    }
                    if (1 != uTPageEventObject_getOrNewAUTPageEventObject.getPageStatusCode()) {
                        if (uTPageEventObject_getOrNewAUTPageEventObject.isH5Called()) {
                        }
                    }
                    e.f("pageDisAppear", new Object[]{"UTTracker.PAGE_STATUS_CODE_302 or PageEventObject.isH5Called"});
                    UTPageStateObject orNewUTPageStateObject2 = getOrNewUTPageStateObject(obj);
                    if (orNewUTPageStateObject2 != null) {
                        orNewUTPageStateObject2.mIsH5Page = false;
                    }
                    _releaseSkipFlagAndH5FlagPageObject(uTPageEventObject_getOrNewAUTPageEventObject);
                    _clearPageDisAppearContext();
                    return;
                }
                long pageAppearTimestamp = uTPageEventObject_getOrNewAUTPageEventObject.getPageAppearTimestamp();
                long jElapsedRealtime = SystemClock.elapsedRealtime() - uTPageEventObject_getOrNewAUTPageEventObject.getPageStayTimstamp();
                if (obj instanceof Activity) {
                    disPathcherPageChangerEvent(1, obj);
                    if (e.a && ((Activity) obj).getIntent() != null && ((Activity) obj).getIntent().getData() != null) {
                        e.j("pageDisAppear", new Object[]{"uri=" + ((Activity) obj).getIntent().getData().toString()});
                    }
                    Uri pageUrl2 = uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl();
                    String string4 = pageUrl2 != null ? pageUrl2.toString() : null;
                    Intent intent = ((Activity) obj).getIntent();
                    Uri data = intent != null ? intent.getData() : null;
                    if (data != null) {
                        string3 = data.toString();
                    } else {
                        str11 = null;
                    }
                    if ((string4 == null || string4.equals(str11)) && (str11 == null || str11.equals(string4))) {
                        z2 = false;
                    } else {
                        str11 = string3;
                        z2 = true;
                    }
                    if (uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl() == null && z2) {
                        uTPageEventObject = uTPageEventObject_getOrNewAUTPageEventObject;
                        uTPageEventObject.setPageUrl(data);
                    } else {
                        uTPageEventObject = uTPageEventObject_getOrNewAUTPageEventObject;
                    }
                } else {
                    uTPageEventObject = uTPageEventObject_getOrNewAUTPageEventObject;
                }
                String pageName2 = uTPageEventObject.getPageName();
                String refPage = uTPageEventObject.getRefPage();
                if (refPage == null || refPage.length() == 0) {
                    refPage = "-";
                }
                Map<String, String> map3 = this.mPageProperties;
                if (map3 == null) {
                    map3 = new HashMap<>();
                }
                try {
                    if (UTExtendSwitch.bJTrackExtend) {
                        str = pageName2;
                        try {
                            if (obj instanceof Activity) {
                                Uri data2 = ((Activity) obj).getIntent().getData();
                                if (data2 != null) {
                                    str2 = refPage;
                                    z = zIsPageAppearCalled;
                                    try {
                                        e.j("JTrack", new Object[]{"uri:" + data2.toString()});
                                    } catch (Throwable unused) {
                                    }
                                } else {
                                    str2 = refPage;
                                    z = zIsPageAppearCalled;
                                }
                                if (m.e(uTPageEventObject.getPageName())) {
                                    argsMap = null;
                                } else {
                                    Map<? extends String, ? extends String> argsMap2 = JTrackExtend.getArgsMap(uTPageEventObject.getPageName(), data2);
                                    e.j("JTrack", new Object[]{"getArgsMap by pagename:" + uTPageEventObject.getPageName()});
                                    argsMap = argsMap2;
                                }
                                if (argsMap == null || argsMap.size() == 0) {
                                    argsMap = JTrackExtend.getArgsMap((Activity) obj, data2);
                                    e.j("JTrack", new Object[]{"getArgsMap by activity:".concat(obj.getClass().getName())});
                                }
                                Map<? extends String, ? extends String> map4 = argsMap;
                                if (map4 != null && map4.size() > 0) {
                                    map3.putAll(map4);
                                    e.j("JTrack", new Object[]{"ArgsMap:" + m.a(map4)});
                                }
                            }
                        } catch (Throwable unused2) {
                        }
                        if (uTPageEventObject.getPageProperties() != null) {
                            map3.putAll(uTPageEventObject.getPageProperties());
                        }
                        if (obj instanceof IUTPageTrack) {
                            IUTPageTrack iUTPageTrack = (IUTPageTrack) obj;
                            referPage = iUTPageTrack.getReferPage();
                            if (m.e(referPage)) {
                                str3 = str2;
                            } else {
                                str3 = referPage;
                            }
                            pageProperties = iUTPageTrack.getPageProperties();
                            if (pageProperties != null && pageProperties.size() > 0) {
                                this.mPageProperties.putAll(pageProperties);
                                map3 = this.mPageProperties;
                            }
                            pageName = iUTPageTrack.getPageName();
                            if (!m.e(pageName)) {
                                str = pageName;
                            }
                            map = map3;
                        } else {
                            map = map3;
                            str3 = str2;
                        }
                        str_getSpmByUri = "";
                        queryParameter = "";
                        queryParameter2 = "";
                        queryParameter3 = "";
                        pageUrl = uTPageEventObject.getPageUrl();
                        if (pageUrl != null) {
                            try {
                                map2 = new HashMap();
                                try {
                                    str_getSpmByUri = _getSpmByUri(pageUrl);
                                    if (m.e(str_getSpmByUri)) {
                                        str7 = "";
                                        str8 = "";
                                    } else {
                                        str7 = "";
                                        try {
                                            StringBuilder sb = new StringBuilder();
                                            str8 = "";
                                            try {
                                                sb.append(obj.getClass().getSimpleName());
                                                sb.append(obj.hashCode());
                                                string = sb.toString();
                                                if (this.mSPMObjectMap.containsKey(string) || !str_getSpmByUri.equals(this.mSPMObjectMap.get(string))) {
                                                    map2.put("spm", str_getSpmByUri);
                                                    this.mSPMObjectMap.put(string, str_getSpmByUri);
                                                    _releaseSPMCacheObj(string);
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                str_getSpmByUri = "";
                                                queryParameter = str7;
                                                queryParameter2 = str8;
                                                obj2 = th;
                                                String str12 = queryParameter;
                                                e.f("", new Object[]{obj2});
                                                str4 = str_getSpmByUri;
                                                str5 = queryParameter3;
                                                str6 = str12;
                                                orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
                                                if (orNewUTPageStateObject != null) {
                                                    if (uTPageEventObject.getPageStatus() == null) {
                                                    }
                                                    boolean zEquals = _getPageEventObjectCacheKey(obj).equals(this.mLastCacheKey);
                                                    if (orNewUTPageStateObject.mIsSwitchBackground) {
                                                        orNewUTPageStateObject.mIsBack = false;
                                                        clearUTPageStateObject(map);
                                                    } else {
                                                        str10 = queryParameter2;
                                                        if ("1".equals(map.get(SKIPBK))) {
                                                            orNewUTPageStateObject.mIsBack = false;
                                                            orNewUTPageStateObject.mIsSkipBack = false;
                                                        } else {
                                                            orNewUTPageStateObject.mIsBack = false;
                                                            orNewUTPageStateObject.mIsSkipBack = false;
                                                        }
                                                        if (orNewUTPageStateObject.mIsBack) {
                                                            refreshUTPageStateObject(orNewUTPageStateObject, map, str4, str10, str5, str6);
                                                        } else {
                                                            refreshUTPageStateObject(orNewUTPageStateObject, map, str4, str10, str5, str6);
                                                        }
                                                    }
                                                    if (orNewUTPageStateObject.mIsBack) {
                                                        clearUTPageStateObject(map);
                                                    }
                                                    forceSetSpm(orNewUTPageStateObject, uTPageEventObject.getPageProperties());
                                                    map.putAll(orNewUTPageStateObject.getPageStatMap(zEquals));
                                                    setLastCacheKey(_getPageEventObjectCacheKey(obj));
                                                    setLastCacheKeySpmUrl(orNewUTPageStateObject.mSpmUrl);
                                                    setLastCacheKeyScmUrl(orNewUTPageStateObject.mScmUrl);
                                                    setLastCacheKeyUtParam(orNewUTPageStateObject.mUtparamUrl);
                                                    setLastCacheKeyUtParamCnt(orNewUTPageStateObject.mUtparamCnt);
                                                    e.f("", new Object[]{"mLastCacheKey:" + this.mLastCacheKey + ",mLastCacheKeySpmUrl:" + this.mLastCacheKeySpmUrl + ",mLastCacheKeyUtParam:" + this.mLastCacheKeyUtParam + ",mLastCacheKeyUtParamCnt:" + this.mLastCacheKeyUtParamCnt});
                                                    orNewUTPageStateObject.mIsBack = true;
                                                    orNewUTPageStateObject.mIsSwitchBackground = false;
                                                } else {
                                                    uTPageEventObject = uTPageEventObject;
                                                    pageUrl = pageUrl;
                                                    str = str;
                                                    str3 = str3;
                                                }
                                                strD = q.c().d(uTPageEventObject.getPageUrl(), map);
                                                if (!m.e(strD)) {
                                                    map.put("_tpk", strD);
                                                }
                                                if (uTPageEventObject.getPageProperties() != null) {
                                                    map.putAll(uTPageEventObject.getPageProperties());
                                                    map.remove("_allow_override_value");
                                                }
                                                if ("Page_Webview".equalsIgnoreCase(str)) {
                                                    string2 = pageUrl.toString();
                                                    if (!TextUtils.isEmpty(string2)) {
                                                        iIndexOf = string2.indexOf("?");
                                                        if (iIndexOf != -1) {
                                                            strSubstring = string2.substring(0, iIndexOf);
                                                        } else {
                                                            strSubstring = string2;
                                                        }
                                                        if (!TextUtils.isEmpty(strSubstring)) {
                                                            str = strSubstring;
                                                        }
                                                        e.f("", new Object[]{"temp", string2, "urlForPageName", strSubstring});
                                                    }
                                                } else {
                                                    string2 = pageUrl.toString();
                                                    if (!TextUtils.isEmpty(string2)) {
                                                        iIndexOf = string2.indexOf("?");
                                                        if (iIndexOf != -1) {
                                                            strSubstring = string2.substring(0, iIndexOf);
                                                        } else {
                                                            strSubstring = string2;
                                                        }
                                                        if (!TextUtils.isEmpty(strSubstring)) {
                                                            str = strSubstring;
                                                        }
                                                        e.f("", new Object[]{"temp", string2, "urlForPageName", strSubstring});
                                                    }
                                                }
                                                uTPageHitBuilder = new UTHitBuilders.UTPageHitBuilder(str);
                                                uTPageHitBuilder.setReferPage(str3).setDurationOnPage(jElapsedRealtime).setProperties(map);
                                                uTPageHitBuilder.setTmpProperties(uTPageEventObject.getPageTmpProperties());
                                                uTPageHitBuilder.setProperty(LogField.RECORD_TIMESTAMP.toString(), "" + pageAppearTimestamp);
                                                uTPageHitBuilder.setProperty("_priority", MessageService.MSG_ACCS_READY_REPORT);
                                                UTVariables.getInstance().setRefPage(str);
                                                if (uTTracker == null) {
                                                    throw new NullPointerException("Tracker instance is null,please init sdk first.");
                                                }
                                                Map<String, String> mapProcessPagePvid = UTPvidHelper.processPagePvid(uTPageHitBuilder.build());
                                                UTPageSequenceMgr.pushNode(obj, mapProcessPagePvid);
                                                mapProcessPagePvid.put(UTEvent.TAG_UTEVENT, "1");
                                                uTTracker.send(mapProcessPagePvid);
                                                UTTrackerListenerMgr.getInstance().pageDisAppearEnd(uTTracker, obj, mapProcessPagePvid);
                                                if (uTPageEventObject.isSkipPage()) {
                                                    _releaseSkipFlagAndH5FlagPageObject(uTPageEventObject);
                                                } else {
                                                    uTPageEventObject2 = uTPageEventObject;
                                                    if (uTPageEventObject2.getPageStatus() == null) {
                                                        _removeUTPageEventObject(obj);
                                                    } else {
                                                        _removeUTPageEventObject(obj);
                                                    }
                                                }
                                                if (z) {
                                                    _clearPageDisAppearContext();
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            str_getSpmByUri = "";
                                            queryParameter = str7;
                                            obj2 = th;
                                            String str13 = queryParameter;
                                            e.f("", new Object[]{obj2});
                                            str4 = str_getSpmByUri;
                                            str5 = queryParameter3;
                                            str6 = str13;
                                            orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
                                            if (orNewUTPageStateObject != null) {
                                                if (uTPageEventObject.getPageStatus() == null) {
                                                }
                                                boolean zEquals2 = _getPageEventObjectCacheKey(obj).equals(this.mLastCacheKey);
                                                if (orNewUTPageStateObject.mIsSwitchBackground) {
                                                    str10 = queryParameter2;
                                                    if ("1".equals(map.get(SKIPBK))) {
                                                        orNewUTPageStateObject.mIsBack = false;
                                                        orNewUTPageStateObject.mIsSkipBack = false;
                                                    } else {
                                                        orNewUTPageStateObject.mIsBack = false;
                                                        orNewUTPageStateObject.mIsSkipBack = false;
                                                    }
                                                    if (orNewUTPageStateObject.mIsBack) {
                                                        refreshUTPageStateObject(orNewUTPageStateObject, map, str4, str10, str5, str6);
                                                    } else {
                                                        refreshUTPageStateObject(orNewUTPageStateObject, map, str4, str10, str5, str6);
                                                    }
                                                } else {
                                                    orNewUTPageStateObject.mIsBack = false;
                                                    clearUTPageStateObject(map);
                                                }
                                                if (orNewUTPageStateObject.mIsBack) {
                                                    clearUTPageStateObject(map);
                                                }
                                                forceSetSpm(orNewUTPageStateObject, uTPageEventObject.getPageProperties());
                                                map.putAll(orNewUTPageStateObject.getPageStatMap(zEquals2));
                                                setLastCacheKey(_getPageEventObjectCacheKey(obj));
                                                setLastCacheKeySpmUrl(orNewUTPageStateObject.mSpmUrl);
                                                setLastCacheKeyScmUrl(orNewUTPageStateObject.mScmUrl);
                                                setLastCacheKeyUtParam(orNewUTPageStateObject.mUtparamUrl);
                                                setLastCacheKeyUtParamCnt(orNewUTPageStateObject.mUtparamCnt);
                                                e.f("", new Object[]{"mLastCacheKey:" + this.mLastCacheKey + ",mLastCacheKeySpmUrl:" + this.mLastCacheKeySpmUrl + ",mLastCacheKeyUtParam:" + this.mLastCacheKeyUtParam + ",mLastCacheKeyUtParamCnt:" + this.mLastCacheKeyUtParamCnt});
                                                orNewUTPageStateObject.mIsBack = true;
                                                orNewUTPageStateObject.mIsSwitchBackground = false;
                                            } else {
                                                uTPageEventObject = uTPageEventObject;
                                                pageUrl = pageUrl;
                                                str = str;
                                                str3 = str3;
                                            }
                                            strD = q.c().d(uTPageEventObject.getPageUrl(), map);
                                            if (!m.e(strD)) {
                                                map.put("_tpk", strD);
                                            }
                                            if (uTPageEventObject.getPageProperties() != null) {
                                                map.putAll(uTPageEventObject.getPageProperties());
                                                map.remove("_allow_override_value");
                                            }
                                            if ("Page_Webview".equalsIgnoreCase(str)) {
                                                string2 = pageUrl.toString();
                                                if (!TextUtils.isEmpty(string2)) {
                                                    iIndexOf = string2.indexOf("?");
                                                    if (iIndexOf != -1) {
                                                        strSubstring = string2.substring(0, iIndexOf);
                                                    } else {
                                                        strSubstring = string2;
                                                    }
                                                    if (!TextUtils.isEmpty(strSubstring)) {
                                                        str = strSubstring;
                                                    }
                                                    e.f("", new Object[]{"temp", string2, "urlForPageName", strSubstring});
                                                }
                                            } else {
                                                string2 = pageUrl.toString();
                                                if (!TextUtils.isEmpty(string2)) {
                                                    iIndexOf = string2.indexOf("?");
                                                    if (iIndexOf != -1) {
                                                        strSubstring = string2.substring(0, iIndexOf);
                                                    } else {
                                                        strSubstring = string2;
                                                    }
                                                    if (!TextUtils.isEmpty(strSubstring)) {
                                                        str = strSubstring;
                                                    }
                                                    e.f("", new Object[]{"temp", string2, "urlForPageName", strSubstring});
                                                }
                                            }
                                            uTPageHitBuilder = new UTHitBuilders.UTPageHitBuilder(str);
                                            uTPageHitBuilder.setReferPage(str3).setDurationOnPage(jElapsedRealtime).setProperties(map);
                                            uTPageHitBuilder.setTmpProperties(uTPageEventObject.getPageTmpProperties());
                                            uTPageHitBuilder.setProperty(LogField.RECORD_TIMESTAMP.toString(), "" + pageAppearTimestamp);
                                            uTPageHitBuilder.setProperty("_priority", MessageService.MSG_ACCS_READY_REPORT);
                                            UTVariables.getInstance().setRefPage(str);
                                            if (uTTracker == null) {
                                                throw new NullPointerException("Tracker instance is null,please init sdk first.");
                                            }
                                            Map<String, String> mapProcessPagePvid2 = UTPvidHelper.processPagePvid(uTPageHitBuilder.build());
                                            UTPageSequenceMgr.pushNode(obj, mapProcessPagePvid2);
                                            mapProcessPagePvid2.put(UTEvent.TAG_UTEVENT, "1");
                                            uTTracker.send(mapProcessPagePvid2);
                                            UTTrackerListenerMgr.getInstance().pageDisAppearEnd(uTTracker, obj, mapProcessPagePvid2);
                                            if (uTPageEventObject.isSkipPage()) {
                                                _releaseSkipFlagAndH5FlagPageObject(uTPageEventObject);
                                            } else {
                                                uTPageEventObject2 = uTPageEventObject;
                                                if (uTPageEventObject2.getPageStatus() == null) {
                                                    _removeUTPageEventObject(obj);
                                                } else {
                                                    _removeUTPageEventObject(obj);
                                                }
                                            }
                                            if (z) {
                                                _clearPageDisAppearContext();
                                            }
                                        }
                                    }
                                    try {
                                        queryParameter = pageUrl.getQueryParameter("utparamcnt");
                                        try {
                                            queryParameter2 = pageUrl.getQueryParameter("utparam");
                                            try {
                                                queryParameter3 = pageUrl.getQueryParameter(UTDataCollectorNodeColumn.SCM);
                                                if (!m.e(queryParameter3)) {
                                                    try {
                                                        map2.put(UTDataCollectorNodeColumn.SCM, queryParameter3);
                                                    } catch (Throwable th3) {
                                                        obj2 = th3;
                                                        str_getSpmByUri = str_getSpmByUri;
                                                        String str14 = queryParameter;
                                                        e.f("", new Object[]{obj2});
                                                        str4 = str_getSpmByUri;
                                                        str5 = queryParameter3;
                                                        str6 = str14;
                                                    }
                                                }
                                                queryParameter4 = pageUrl.getQueryParameter("pg1stepk");
                                                if (m.e(queryParameter4)) {
                                                    str9 = queryParameter;
                                                } else {
                                                    str9 = queryParameter;
                                                    try {
                                                        map2.put("pg1stepk", queryParameter4);
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        queryParameter = str9;
                                                        str_getSpmByUri = str_getSpmByUri;
                                                        obj2 = th;
                                                        String str15 = queryParameter;
                                                        e.f("", new Object[]{obj2});
                                                        str4 = str_getSpmByUri;
                                                        str5 = queryParameter3;
                                                        str6 = str15;
                                                    }
                                                }
                                                if (!m.e(pageUrl.getQueryParameter("point"))) {
                                                    map2.put("issb", "1");
                                                }
                                                str_getOutsideTTID = _getOutsideTTID(pageUrl);
                                                if (!m.e(str_getOutsideTTID)) {
                                                    a.a().e = str_getOutsideTTID;
                                                }
                                                if (map2.size() > 0) {
                                                    map.putAll(map2);
                                                }
                                                str5 = queryParameter3;
                                                str6 = str9;
                                                str4 = str_getSpmByUri;
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            queryParameter2 = str8;
                                            obj2 = th;
                                            String str16 = queryParameter;
                                            e.f("", new Object[]{obj2});
                                            str4 = str_getSpmByUri;
                                            str5 = queryParameter3;
                                            str6 = str16;
                                            orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
                                            if (orNewUTPageStateObject != null) {
                                                if (uTPageEventObject.getPageStatus() == null) {
                                                }
                                                boolean zEquals3 = _getPageEventObjectCacheKey(obj).equals(this.mLastCacheKey);
                                                if (orNewUTPageStateObject.mIsSwitchBackground) {
                                                    str10 = queryParameter2;
                                                    if ("1".equals(map.get(SKIPBK))) {
                                                        orNewUTPageStateObject.mIsBack = false;
                                                        orNewUTPageStateObject.mIsSkipBack = false;
                                                    } else {
                                                        orNewUTPageStateObject.mIsBack = false;
                                                        orNewUTPageStateObject.mIsSkipBack = false;
                                                    }
                                                    if (orNewUTPageStateObject.mIsBack) {
                                                        refreshUTPageStateObject(orNewUTPageStateObject, map, str4, str10, str5, str6);
                                                    } else {
                                                        refreshUTPageStateObject(orNewUTPageStateObject, map, str4, str10, str5, str6);
                                                    }
                                                } else {
                                                    orNewUTPageStateObject.mIsBack = false;
                                                    clearUTPageStateObject(map);
                                                }
                                                if (orNewUTPageStateObject.mIsBack) {
                                                    clearUTPageStateObject(map);
                                                }
                                                forceSetSpm(orNewUTPageStateObject, uTPageEventObject.getPageProperties());
                                                map.putAll(orNewUTPageStateObject.getPageStatMap(zEquals3));
                                                setLastCacheKey(_getPageEventObjectCacheKey(obj));
                                                setLastCacheKeySpmUrl(orNewUTPageStateObject.mSpmUrl);
                                                setLastCacheKeyScmUrl(orNewUTPageStateObject.mScmUrl);
                                                setLastCacheKeyUtParam(orNewUTPageStateObject.mUtparamUrl);
                                                setLastCacheKeyUtParamCnt(orNewUTPageStateObject.mUtparamCnt);
                                                e.f("", new Object[]{"mLastCacheKey:" + this.mLastCacheKey + ",mLastCacheKeySpmUrl:" + this.mLastCacheKeySpmUrl + ",mLastCacheKeyUtParam:" + this.mLastCacheKeyUtParam + ",mLastCacheKeyUtParamCnt:" + this.mLastCacheKeyUtParamCnt});
                                                orNewUTPageStateObject.mIsBack = true;
                                                orNewUTPageStateObject.mIsSwitchBackground = false;
                                            } else {
                                                uTPageEventObject = uTPageEventObject;
                                                pageUrl = pageUrl;
                                                str = str;
                                                str3 = str3;
                                            }
                                            strD = q.c().d(uTPageEventObject.getPageUrl(), map);
                                            if (!m.e(strD)) {
                                                map.put("_tpk", strD);
                                            }
                                            if (uTPageEventObject.getPageProperties() != null) {
                                                map.putAll(uTPageEventObject.getPageProperties());
                                                map.remove("_allow_override_value");
                                            }
                                            if ("Page_Webview".equalsIgnoreCase(str)) {
                                                string2 = pageUrl.toString();
                                                if (!TextUtils.isEmpty(string2)) {
                                                    iIndexOf = string2.indexOf("?");
                                                    if (iIndexOf != -1) {
                                                        strSubstring = string2.substring(0, iIndexOf);
                                                    } else {
                                                        strSubstring = string2;
                                                    }
                                                    if (!TextUtils.isEmpty(strSubstring)) {
                                                        str = strSubstring;
                                                    }
                                                    e.f("", new Object[]{"temp", string2, "urlForPageName", strSubstring});
                                                }
                                            } else {
                                                string2 = pageUrl.toString();
                                                if (!TextUtils.isEmpty(string2)) {
                                                    iIndexOf = string2.indexOf("?");
                                                    if (iIndexOf != -1) {
                                                        strSubstring = string2.substring(0, iIndexOf);
                                                    } else {
                                                        strSubstring = string2;
                                                    }
                                                    if (!TextUtils.isEmpty(strSubstring)) {
                                                        str = strSubstring;
                                                    }
                                                    e.f("", new Object[]{"temp", string2, "urlForPageName", strSubstring});
                                                }
                                            }
                                            uTPageHitBuilder = new UTHitBuilders.UTPageHitBuilder(str);
                                            uTPageHitBuilder.setReferPage(str3).setDurationOnPage(jElapsedRealtime).setProperties(map);
                                            uTPageHitBuilder.setTmpProperties(uTPageEventObject.getPageTmpProperties());
                                            uTPageHitBuilder.setProperty(LogField.RECORD_TIMESTAMP.toString(), "" + pageAppearTimestamp);
                                            uTPageHitBuilder.setProperty("_priority", MessageService.MSG_ACCS_READY_REPORT);
                                            UTVariables.getInstance().setRefPage(str);
                                            if (uTTracker == null) {
                                                throw new NullPointerException("Tracker instance is null,please init sdk first.");
                                            }
                                            Map<String, String> mapProcessPagePvid3 = UTPvidHelper.processPagePvid(uTPageHitBuilder.build());
                                            UTPageSequenceMgr.pushNode(obj, mapProcessPagePvid3);
                                            mapProcessPagePvid3.put(UTEvent.TAG_UTEVENT, "1");
                                            uTTracker.send(mapProcessPagePvid3);
                                            UTTrackerListenerMgr.getInstance().pageDisAppearEnd(uTTracker, obj, mapProcessPagePvid3);
                                            if (uTPageEventObject.isSkipPage()) {
                                                _releaseSkipFlagAndH5FlagPageObject(uTPageEventObject);
                                            } else {
                                                uTPageEventObject2 = uTPageEventObject;
                                                if (uTPageEventObject2.getPageStatus() == null) {
                                                    _removeUTPageEventObject(obj);
                                                } else {
                                                    _removeUTPageEventObject(obj);
                                                }
                                            }
                                            if (z) {
                                                _clearPageDisAppearContext();
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        obj2 = th7;
                                        queryParameter = str7;
                                        queryParameter2 = str8;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    str_getSpmByUri = "";
                                }
                            } catch (Throwable th9) {
                                th = th9;
                            }
                        } else {
                            str5 = "";
                            str6 = "";
                            str4 = "";
                        }
                        orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
                        if (orNewUTPageStateObject != null) {
                            if (uTPageEventObject.getPageStatus() == null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject.getPageStatus()) {
                                if (orNewUTPageStateObject.mIsBack) {
                                    clearUTPageStateObject(map);
                                }
                                map.putAll(orNewUTPageStateObject.getPageStatMap(false));
                                uTPageEventObject = uTPageEventObject;
                                pageUrl = pageUrl;
                                str = str;
                                str3 = str3;
                            } else {
                                boolean zEquals4 = _getPageEventObjectCacheKey(obj).equals(this.mLastCacheKey);
                                if (orNewUTPageStateObject.mIsSwitchBackground) {
                                    str10 = queryParameter2;
                                    if ("1".equals(map.get(SKIPBK)) || orNewUTPageStateObject.mIsSkipBackForever || orNewUTPageStateObject.mIsSkipBack) {
                                        orNewUTPageStateObject.mIsBack = false;
                                        orNewUTPageStateObject.mIsSkipBack = false;
                                    }
                                    if (orNewUTPageStateObject.mIsBack || (orNewUTPageStateObject.mIsFrame && zEquals4)) {
                                        refreshUTPageStateObject(orNewUTPageStateObject, map, str4, str10, str5, str6);
                                    }
                                } else {
                                    orNewUTPageStateObject.mIsBack = false;
                                    clearUTPageStateObject(map);
                                }
                                if (orNewUTPageStateObject.mIsBack) {
                                    clearUTPageStateObject(map);
                                }
                                forceSetSpm(orNewUTPageStateObject, uTPageEventObject.getPageProperties());
                                map.putAll(orNewUTPageStateObject.getPageStatMap(zEquals4));
                            }
                            setLastCacheKey(_getPageEventObjectCacheKey(obj));
                            setLastCacheKeySpmUrl(orNewUTPageStateObject.mSpmUrl);
                            setLastCacheKeyScmUrl(orNewUTPageStateObject.mScmUrl);
                            setLastCacheKeyUtParam(orNewUTPageStateObject.mUtparamUrl);
                            setLastCacheKeyUtParamCnt(orNewUTPageStateObject.mUtparamCnt);
                            e.f("", new Object[]{"mLastCacheKey:" + this.mLastCacheKey + ",mLastCacheKeySpmUrl:" + this.mLastCacheKeySpmUrl + ",mLastCacheKeyUtParam:" + this.mLastCacheKeyUtParam + ",mLastCacheKeyUtParamCnt:" + this.mLastCacheKeyUtParamCnt});
                            orNewUTPageStateObject.mIsBack = true;
                            orNewUTPageStateObject.mIsSwitchBackground = false;
                        } else {
                            uTPageEventObject = uTPageEventObject;
                            pageUrl = pageUrl;
                            str = str;
                            str3 = str3;
                        }
                        strD = q.c().d(uTPageEventObject.getPageUrl(), map);
                        if (!m.e(strD)) {
                            map.put("_tpk", strD);
                        }
                        if (uTPageEventObject.getPageProperties() != null && uTPageEventObject.getPageProperties().containsKey("_allow_override_value")) {
                            map.putAll(uTPageEventObject.getPageProperties());
                            map.remove("_allow_override_value");
                        }
                        if (("Page_Webview".equalsIgnoreCase(str) || (UTPageStatus.UT_H5_IN_WebView == uTPageEventObject.getPageStatus() && isDefaultActivityName(obj, str))) && pageUrl != null) {
                            string2 = pageUrl.toString();
                            if (!TextUtils.isEmpty(string2)) {
                                iIndexOf = string2.indexOf("?");
                                if (iIndexOf != -1) {
                                    strSubstring = string2.substring(0, iIndexOf);
                                } else {
                                    strSubstring = string2;
                                }
                                if (!TextUtils.isEmpty(strSubstring)) {
                                    str = strSubstring;
                                }
                                e.f("", new Object[]{"temp", string2, "urlForPageName", strSubstring});
                            }
                        }
                        uTPageHitBuilder = new UTHitBuilders.UTPageHitBuilder(str);
                        uTPageHitBuilder.setReferPage(str3).setDurationOnPage(jElapsedRealtime).setProperties(map);
                        uTPageHitBuilder.setTmpProperties(uTPageEventObject.getPageTmpProperties());
                        uTPageHitBuilder.setProperty(LogField.RECORD_TIMESTAMP.toString(), "" + pageAppearTimestamp);
                        uTPageHitBuilder.setProperty("_priority", MessageService.MSG_ACCS_READY_REPORT);
                        UTVariables.getInstance().setRefPage(str);
                        if (uTTracker == null) {
                            throw new NullPointerException("Tracker instance is null,please init sdk first.");
                        }
                        Map<String, String> mapProcessPagePvid4 = UTPvidHelper.processPagePvid(uTPageHitBuilder.build());
                        UTPageSequenceMgr.pushNode(obj, mapProcessPagePvid4);
                        mapProcessPagePvid4.put(UTEvent.TAG_UTEVENT, "1");
                        uTTracker.send(mapProcessPagePvid4);
                        UTTrackerListenerMgr.getInstance().pageDisAppearEnd(uTTracker, obj, mapProcessPagePvid4);
                    } else {
                        str = pageName2;
                    }
                    strD = q.c().d(uTPageEventObject.getPageUrl(), map);
                    if (!m.e(strD)) {
                        map.put("_tpk", strD);
                    }
                } catch (Exception e) {
                    e.f("", new Object[]{e.toString()});
                }
                str2 = refPage;
                z = zIsPageAppearCalled;
                if (uTPageEventObject.getPageProperties() != null) {
                    map3.putAll(uTPageEventObject.getPageProperties());
                }
                if (obj instanceof IUTPageTrack) {
                    IUTPageTrack iUTPageTrack2 = (IUTPageTrack) obj;
                    referPage = iUTPageTrack2.getReferPage();
                    if (m.e(referPage)) {
                        str3 = referPage;
                    } else {
                        str3 = str2;
                    }
                    pageProperties = iUTPageTrack2.getPageProperties();
                    if (pageProperties != null) {
                        this.mPageProperties.putAll(pageProperties);
                        map3 = this.mPageProperties;
                    }
                    pageName = iUTPageTrack2.getPageName();
                    if (!m.e(pageName)) {
                        str = pageName;
                    }
                    map = map3;
                } else {
                    map = map3;
                    str3 = str2;
                }
                str_getSpmByUri = "";
                queryParameter = "";
                queryParameter2 = "";
                queryParameter3 = "";
                pageUrl = uTPageEventObject.getPageUrl();
                if (pageUrl != null) {
                    map2 = new HashMap();
                    str_getSpmByUri = _getSpmByUri(pageUrl);
                    if (m.e(str_getSpmByUri)) {
                        str7 = "";
                        StringBuilder sb2 = new StringBuilder();
                        str8 = "";
                        sb2.append(obj.getClass().getSimpleName());
                        sb2.append(obj.hashCode());
                        string = sb2.toString();
                        if (this.mSPMObjectMap.containsKey(string)) {
                            map2.put("spm", str_getSpmByUri);
                            this.mSPMObjectMap.put(string, str_getSpmByUri);
                            _releaseSPMCacheObj(string);
                        } else {
                            map2.put("spm", str_getSpmByUri);
                            this.mSPMObjectMap.put(string, str_getSpmByUri);
                            _releaseSPMCacheObj(string);
                        }
                    } else {
                        str7 = "";
                        str8 = "";
                    }
                    queryParameter = pageUrl.getQueryParameter("utparamcnt");
                    queryParameter2 = pageUrl.getQueryParameter("utparam");
                    queryParameter3 = pageUrl.getQueryParameter(UTDataCollectorNodeColumn.SCM);
                    if (!m.e(queryParameter3)) {
                        map2.put(UTDataCollectorNodeColumn.SCM, queryParameter3);
                    }
                    queryParameter4 = pageUrl.getQueryParameter("pg1stepk");
                    if (m.e(queryParameter4)) {
                        str9 = queryParameter;
                        map2.put("pg1stepk", queryParameter4);
                    } else {
                        str9 = queryParameter;
                    }
                    if (!m.e(pageUrl.getQueryParameter("point"))) {
                        map2.put("issb", "1");
                    }
                    str_getOutsideTTID = _getOutsideTTID(pageUrl);
                    if (!m.e(str_getOutsideTTID)) {
                        a.a().e = str_getOutsideTTID;
                    }
                    if (map2.size() > 0) {
                        map.putAll(map2);
                    }
                    str5 = queryParameter3;
                    str6 = str9;
                    str4 = str_getSpmByUri;
                } else {
                    str5 = "";
                    str6 = "";
                    str4 = "";
                }
                orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
                if (orNewUTPageStateObject != null) {
                    if (uTPageEventObject.getPageStatus() == null) {
                    }
                    boolean zEquals5 = _getPageEventObjectCacheKey(obj).equals(this.mLastCacheKey);
                    if (orNewUTPageStateObject.mIsSwitchBackground) {
                        str10 = queryParameter2;
                        if ("1".equals(map.get(SKIPBK))) {
                            orNewUTPageStateObject.mIsBack = false;
                            orNewUTPageStateObject.mIsSkipBack = false;
                        } else {
                            orNewUTPageStateObject.mIsBack = false;
                            orNewUTPageStateObject.mIsSkipBack = false;
                        }
                        if (orNewUTPageStateObject.mIsBack) {
                            refreshUTPageStateObject(orNewUTPageStateObject, map, str4, str10, str5, str6);
                        } else {
                            refreshUTPageStateObject(orNewUTPageStateObject, map, str4, str10, str5, str6);
                        }
                    } else {
                        orNewUTPageStateObject.mIsBack = false;
                        clearUTPageStateObject(map);
                    }
                    if (orNewUTPageStateObject.mIsBack) {
                        clearUTPageStateObject(map);
                    }
                    forceSetSpm(orNewUTPageStateObject, uTPageEventObject.getPageProperties());
                    map.putAll(orNewUTPageStateObject.getPageStatMap(zEquals5));
                    setLastCacheKey(_getPageEventObjectCacheKey(obj));
                    setLastCacheKeySpmUrl(orNewUTPageStateObject.mSpmUrl);
                    setLastCacheKeyScmUrl(orNewUTPageStateObject.mScmUrl);
                    setLastCacheKeyUtParam(orNewUTPageStateObject.mUtparamUrl);
                    setLastCacheKeyUtParamCnt(orNewUTPageStateObject.mUtparamCnt);
                    e.f("", new Object[]{"mLastCacheKey:" + this.mLastCacheKey + ",mLastCacheKeySpmUrl:" + this.mLastCacheKeySpmUrl + ",mLastCacheKeyUtParam:" + this.mLastCacheKeyUtParam + ",mLastCacheKeyUtParamCnt:" + this.mLastCacheKeyUtParamCnt});
                    orNewUTPageStateObject.mIsBack = true;
                    orNewUTPageStateObject.mIsSwitchBackground = false;
                } else {
                    uTPageEventObject = uTPageEventObject;
                    pageUrl = pageUrl;
                    str = str;
                    str3 = str3;
                }
                if (uTPageEventObject.getPageProperties() != null) {
                    map.putAll(uTPageEventObject.getPageProperties());
                    map.remove("_allow_override_value");
                }
                if ("Page_Webview".equalsIgnoreCase(str)) {
                    string2 = pageUrl.toString();
                    if (!TextUtils.isEmpty(string2)) {
                        iIndexOf = string2.indexOf("?");
                        if (iIndexOf != -1) {
                            strSubstring = string2.substring(0, iIndexOf);
                        } else {
                            strSubstring = string2;
                        }
                        if (!TextUtils.isEmpty(strSubstring)) {
                            str = strSubstring;
                        }
                        e.f("", new Object[]{"temp", string2, "urlForPageName", strSubstring});
                    }
                } else {
                    string2 = pageUrl.toString();
                    if (!TextUtils.isEmpty(string2)) {
                        iIndexOf = string2.indexOf("?");
                        if (iIndexOf != -1) {
                            strSubstring = string2.substring(0, iIndexOf);
                        } else {
                            strSubstring = string2;
                        }
                        if (!TextUtils.isEmpty(strSubstring)) {
                            str = strSubstring;
                        }
                        e.f("", new Object[]{"temp", string2, "urlForPageName", strSubstring});
                    }
                }
                uTPageHitBuilder = new UTHitBuilders.UTPageHitBuilder(str);
                uTPageHitBuilder.setReferPage(str3).setDurationOnPage(jElapsedRealtime).setProperties(map);
                uTPageHitBuilder.setTmpProperties(uTPageEventObject.getPageTmpProperties());
                uTPageHitBuilder.setProperty(LogField.RECORD_TIMESTAMP.toString(), "" + pageAppearTimestamp);
                uTPageHitBuilder.setProperty("_priority", MessageService.MSG_ACCS_READY_REPORT);
                UTVariables.getInstance().setRefPage(str);
                if (uTTracker == null) {
                    throw new NullPointerException("Tracker instance is null,please init sdk first.");
                }
                Map<String, String> mapProcessPagePvid5 = UTPvidHelper.processPagePvid(uTPageHitBuilder.build());
                UTPageSequenceMgr.pushNode(obj, mapProcessPagePvid5);
                mapProcessPagePvid5.put(UTEvent.TAG_UTEVENT, "1");
                uTTracker.send(mapProcessPagePvid5);
                UTTrackerListenerMgr.getInstance().pageDisAppearEnd(uTTracker, obj, mapProcessPagePvid5);
            } else {
                uTPageEventObject = uTPageEventObject_getOrNewAUTPageEventObject;
                z = zIsPageAppearCalled;
                e.i("UT", new Object[]{"Please call pageAppear first(" + _getPageName(obj) + ")."});
            }
            if (uTPageEventObject.isSkipPage()) {
                _releaseSkipFlagAndH5FlagPageObject(uTPageEventObject);
            } else {
                uTPageEventObject2 = uTPageEventObject;
                if (uTPageEventObject2.getPageStatus() == null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject2.getPageStatus()) {
                    _releaseSkipFlagAndH5FlagPageObject(uTPageEventObject2);
                } else {
                    _removeUTPageEventObject(obj);
                }
            }
            if (z) {
                _clearPageDisAppearContext();
            }
        }
    }

    public void pageDisAppearByAuto(Activity activity) {
        if (this.mIsTurnOff) {
            return;
        }
        pageDisAppear(activity, UTAnalytics.getInstance().getDefaultTracker());
    }

    public void pageSwitchBackground() {
        UTPageStateObject uTPageStateObject;
        if (!this.mPageStateObjects.containsKey(this.mLastCacheKey) || (uTPageStateObject = this.mPageStateObjects.get(this.mLastCacheKey)) == null) {
            return;
        }
        uTPageStateObject.mIsSwitchBackground = true;
    }

    public String refreshUtParam(String str, String str2) {
        try {
            Map<String, Object> jsonToMap = !TextUtils.isEmpty(str) ? parseJsonToMap(str) : null;
            Map<String, Object> jsonToMap2 = TextUtils.isEmpty(str2) ? null : parseJsonToMap(str2);
            if (!isEmptyMap(jsonToMap) && !isEmptyMap(jsonToMap2)) {
                jsonToMap2.putAll(jsonToMap);
                clearMapEmptyValue(jsonToMap2);
                return JSON.toJSONString(jsonToMap2);
            }
            if (!isEmptyMap(jsonToMap) && isEmptyMap(jsonToMap2)) {
                clearMapEmptyValue(jsonToMap);
                return JSON.toJSONString(jsonToMap);
            }
            if (!isEmptyMap(jsonToMap) || isEmptyMap(jsonToMap2)) {
                return "";
            }
            clearMapEmptyValue(jsonToMap2);
            return JSON.toJSONString(jsonToMap2);
        } catch (Exception e) {
            e.f("", new Object[]{e});
            return "";
        }
    }

    public synchronized void setH5Called(Object obj) {
        if (obj != null) {
            UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
            if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null) {
                uTPageEventObject_getOrNewAUTPageEventObject.setH5Called();
            }
        }
    }

    public void setLastCacheKey(String str) {
        this.mLastCacheKey = str;
    }

    public void setLastCacheKeyScmUrl(String str) {
        this.mLastCacheKeyScmUrl = str;
    }

    public void setLastCacheKeySpmUrl(String str) {
        this.mLastCacheKeySpmUrl = str;
    }

    public void setLastCacheKeyUtParam(String str) {
        this.mLastCacheKeyUtParam = str;
    }

    public void setLastCacheKeyUtParamCnt(String str) {
        this.mLastCacheKeyUtParamCnt = str;
    }

    public synchronized void setPageStatusCode(Object obj, int i) {
        if (obj == null) {
            return;
        }
        _getOrNewAUTPageEventObject(obj).setPageStatusCode(i);
    }

    public synchronized void skipBack(Object obj) {
        if (obj == null) {
            return;
        }
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
        if (orNewUTPageStateObject != null) {
            orNewUTPageStateObject.mIsSkipBack = true;
        }
    }

    public synchronized void skipBackForever(Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
        if (orNewUTPageStateObject != null) {
            orNewUTPageStateObject.mIsSkipBackForever = z;
        }
    }

    public synchronized void skipNextPageBack() {
        this.mNextPageSkipBack = true;
    }

    public synchronized void skipPage(Object obj) {
        if (obj == null) {
            return;
        }
        e.f(TAG, new Object[]{"skipPage", obj});
        _getOrNewAUTPageEventObject(obj).setToSkipPage();
    }

    @Deprecated
    public synchronized void turnOffAutoPageTrack() {
        this.mIsTurnOff = true;
    }

    public synchronized void updateNextPageProperties(Map<String, String> map) {
        if (map != null) {
            try {
                Map<String, String> map2 = this.mNextPageProperties;
                if (map2 == null) {
                    this.mNextPageProperties = new HashMap(map);
                } else {
                    map2.putAll(map);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void updateNextPageTmpProperties(Map<String, String> map) {
        if (map != null) {
            try {
                Map<String, String> map2 = this.mNextPageTmpProperties;
                if (map2 == null) {
                    this.mNextPageTmpProperties = new HashMap(map);
                } else {
                    map2.putAll(map);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void updateNextPageUtparam(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String str2 = "";
                Map<String, String> map = this.mNextPageProperties;
                if (map != null) {
                    str2 = map.get(UTPARAM_URL);
                } else {
                    this.mNextPageProperties = new HashMap();
                }
                String strRefreshUtParam = refreshUtParam(str, str2);
                if (!TextUtils.isEmpty(strRefreshUtParam)) {
                    HashMap map2 = new HashMap();
                    map2.put(UTPARAM_URL, strRefreshUtParam);
                    this.mNextPageProperties.putAll(map2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void updateNextPageUtparamCnt(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String str2 = "";
                Map<String, String> map = this.mNextPageProperties;
                if (map != null) {
                    str2 = map.get(UTPARAM_CNT);
                } else {
                    this.mNextPageProperties = new HashMap();
                }
                String strRefreshUtParam = refreshUtParam(str, str2);
                if (!TextUtils.isEmpty(strRefreshUtParam)) {
                    HashMap map2 = new HashMap();
                    map2.put(UTPARAM_CNT, strRefreshUtParam);
                    this.mNextPageProperties.putAll(map2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void updatePageName(Object obj, String str) {
        e.f(TAG, new Object[]{"updatePageName", str});
        if (obj != null && !m.e(str)) {
            _getOrNewAUTPageEventObject(obj).setPageName(str);
            this.mCurPage = str;
        }
    }

    @Deprecated
    public synchronized void updatePageProperties(Map<String, String> map) {
        if (map != null) {
            e.i(TAG, new Object[]{"UTPageHitHelper.updatePageProperties is deprecated.Please use UTAnalytics.getInstance().getDefaultTracker().updatePageProperties with PageObject parameter."});
            this.mPageProperties.putAll(map);
        }
    }

    public synchronized void updatePageStatus(Object obj, UTPageStatus uTPageStatus) {
        if (obj == null) {
            return;
        }
        _getOrNewAUTPageEventObject(obj).setPageStatus(uTPageStatus);
    }

    public synchronized void updatePageTmpProperties(Object obj, Map<String, String> map) {
        if (obj != null && map != null) {
            try {
                if (map.size() != 0) {
                    HashMap map2 = new HashMap(map);
                    UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
                    Map<String, String> pageTmpProperties = uTPageEventObject_getOrNewAUTPageEventObject.getPageTmpProperties();
                    if (pageTmpProperties == null) {
                        uTPageEventObject_getOrNewAUTPageEventObject.setPageTmpProperties(map2);
                    } else {
                        HashMap map3 = new HashMap();
                        map3.putAll(pageTmpProperties);
                        map3.putAll(map2);
                        uTPageEventObject_getOrNewAUTPageEventObject.setPageTmpProperties(map3);
                    }
                    return;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e.i("", new Object[]{"failed to update project tmp properties"});
    }

    public synchronized void updatePageUrl(Object obj, Uri uri) {
        if (obj == null) {
            return;
        }
        _getOrNewAUTPageEventObject(obj).setPageUrl(uri);
        UTPagePropertiesHelper.updatePageProperties(obj);
    }

    public synchronized void updatePageUtparam(Object obj, String str) {
        if (obj != null) {
            try {
                if (!m.e(str)) {
                    Map<String, String> pageProperties = getPageProperties(obj);
                    String strRefreshUtParam = refreshUtParam(str, pageProperties != null ? pageProperties.get(UTPARAM_CNT) : "");
                    if (!TextUtils.isEmpty(strRefreshUtParam)) {
                        HashMap map = new HashMap();
                        map.put(UTPARAM_CNT, strRefreshUtParam);
                        updatePageProperties(obj, map);
                    }
                    UTPagePropertiesHelper.updatePageProperties(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void pageAppear(Object obj, String str, boolean z) {
        UTPageStateObject orNewUTPageStateObject;
        UTPageStateObject orNewUTPageStateObject2;
        e.f(TAG, new Object[]{"pageAppear aPageObject", obj, "aCustomPageName", str, "aIsDonotSkipFlag", Boolean.valueOf(z)});
        if (!UTAnalytics.getInstance().isInit()) {
            e.i(TAG, new Object[]{"pageAppear", "Please initialize UT_Analytics first"});
            return;
        }
        if (obj != null) {
            String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(obj);
            if (str_getPageEventObjectCacheKey != null && str_getPageEventObjectCacheKey.equals(this.mCurrentPageCacheKey)) {
                e.f(TAG, new Object[]{"pageAppear", "pageAppear repeat"});
                return;
            }
            if (this.mCurrentPageCacheKey != null) {
                e.i("lost 2001", new Object[]{"Last page requires leave(" + this.mCurrentPageCacheKey + ")."});
            }
            UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
            if (!z && uTPageEventObject_getOrNewAUTPageEventObject.isSkipPage()) {
                e.j("skip page[pageAppear]", new Object[]{"page name:".concat(obj.getClass().getSimpleName())});
                return;
            }
            UTPvidHelper.pageAppear();
            UTTrackerListenerMgr.getInstance().pageAppear(UTAnalytics.getInstance().getDefaultTracker(), obj, str, z);
            disPathcherPageChangerEvent(0, obj);
            UTOperationStack.getInstance().addAction("pageAppear:".concat(obj.getClass().getSimpleName()));
            String h5Url = UTVariables.getInstance().getH5Url();
            if (h5Url != null) {
                UTVariables.getInstance().setBackupH5Url(h5Url);
                try {
                    Uri uri = Uri.parse(h5Url);
                    String queryParameter = uri.getQueryParameter("spm");
                    String queryParameter2 = uri.getQueryParameter(UTDataCollectorNodeColumn.SCM);
                    this.mPageProperties.put("spm", queryParameter);
                    this.mPageProperties.put(UTDataCollectorNodeColumn.SCM, queryParameter2);
                } catch (Throwable th) {
                    e.f("", new Object[]{th});
                }
                UTVariables.getInstance().setH5Url(null);
            }
            String str_getPageName = _getPageName(obj);
            if (UTExtendSwitch.bJTrackExtend) {
                try {
                    String pageName = JTrackExtend.getPageName(obj.getClass().getSimpleName());
                    if (!TextUtils.isEmpty(pageName)) {
                        if (pageName.toLowerCase().endsWith("activity")) {
                            pageName = pageName.substring(0, pageName.length() - 8);
                        }
                        e.j("JTrack", new Object[]{"getPageName:" + pageName});
                        str_getPageName = pageName;
                    }
                } catch (Throwable unused) {
                }
            }
            if (m.e(str)) {
                str = str_getPageName;
            }
            if (!m.e(uTPageEventObject_getOrNewAUTPageEventObject.getPageName())) {
                str = uTPageEventObject_getOrNewAUTPageEventObject.getPageName();
            }
            this.mCurPage = str;
            uTPageEventObject_getOrNewAUTPageEventObject.setPageName(str);
            uTPageEventObject_getOrNewAUTPageEventObject.setPageAppearTimestamp(System.currentTimeMillis());
            uTPageEventObject_getOrNewAUTPageEventObject.setPageStayTimstamp(SystemClock.elapsedRealtime());
            uTPageEventObject_getOrNewAUTPageEventObject.setRefPage(UTVariables.getInstance().getRefPage());
            uTPageEventObject_getOrNewAUTPageEventObject.setPageAppearCalled();
            Map<String, String> map = this.mNextPageProperties;
            if (map != null) {
                this.mBackupNextPageProperties = map;
                uTPageEventObject_getOrNewAUTPageEventObject.setNextPageProperties(map);
                Map<String, String> pageProperties = uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties();
                if (pageProperties == null) {
                    uTPageEventObject_getOrNewAUTPageEventObject.setPageProperties(this.mNextPageProperties);
                } else {
                    HashMap map2 = new HashMap();
                    map2.putAll(pageProperties);
                    map2.putAll(this.mNextPageProperties);
                    uTPageEventObject_getOrNewAUTPageEventObject.setPageProperties(map2);
                }
            }
            this.mNextPageProperties = null;
            Map<String, String> map3 = this.mNextPageTmpProperties;
            if (map3 != null) {
                this.mBackupNextPageTmpProperties = map3;
                uTPageEventObject_getOrNewAUTPageEventObject.setNextPageTmpProperties(map3);
                Map<String, String> pageTmpProperties = uTPageEventObject_getOrNewAUTPageEventObject.getPageTmpProperties();
                if (pageTmpProperties == null) {
                    uTPageEventObject_getOrNewAUTPageEventObject.setPageTmpProperties(this.mNextPageTmpProperties);
                } else {
                    HashMap map4 = new HashMap();
                    map4.putAll(pageTmpProperties);
                    map4.putAll(this.mNextPageTmpProperties);
                    uTPageEventObject_getOrNewAUTPageEventObject.setPageTmpProperties(map4);
                }
            }
            this.mNextPageTmpProperties = null;
            this.mCurrentPageCacheKey = _getPageEventObjectCacheKey(obj);
            if (this.mNextPageSkipBack && (orNewUTPageStateObject2 = getOrNewUTPageStateObject(obj)) != null) {
                orNewUTPageStateObject2.mIsSkipBack = true;
                this.mNextPageSkipBack = false;
            }
            _clearUTPageEventObjectCache(uTPageEventObject_getOrNewAUTPageEventObject);
            _putUTPageEventObjectToCache(_getPageEventObjectCacheKey(obj), uTPageEventObject_getOrNewAUTPageEventObject);
            if (z && uTPageEventObject_getOrNewAUTPageEventObject.isSkipPage() && (orNewUTPageStateObject = getOrNewUTPageStateObject(obj)) != null) {
                orNewUTPageStateObject.mIsFrame = true;
            }
        } else {
            e.i("pageAppear", new Object[]{"The page object should not be null"});
        }
    }

    public synchronized void updatePageProperties(Object obj, Map<String, String> map) {
        if (obj != null && map != null) {
            try {
                if (map.size() != 0) {
                    HashMap map2 = new HashMap();
                    map2.putAll(map);
                    UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
                    Map<String, String> pageProperties = uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties();
                    if (pageProperties == null) {
                        uTPageEventObject_getOrNewAUTPageEventObject.setPageProperties(map2);
                    } else {
                        HashMap map3 = new HashMap();
                        map3.putAll(pageProperties);
                        map3.putAll(map2);
                        uTPageEventObject_getOrNewAUTPageEventObject.setPageProperties(map3);
                    }
                    UTPagePropertiesHelper.updatePageProperties(obj);
                    return;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e.i("", new Object[]{"failed to update project properties"});
    }

    public synchronized void pageAppear(Object obj, String str) {
        pageAppear(obj, str, false);
    }

    @Deprecated
    public synchronized void pageDisAppear(Object obj) {
        pageDisAppear(obj, UTAnalytics.getInstance().getDefaultTracker());
    }
}
