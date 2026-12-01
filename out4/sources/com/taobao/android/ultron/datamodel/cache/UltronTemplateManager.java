package com.taobao.android.ultron.datamodel.cache;

import android.content.Context;
import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.utils.UnifyLog;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UltronTemplateManager {
    private static final long FILE_CAPACITY = 16777216;
    private static final String TAG = "UltronTemplateManager";
    private static final int TEMPLATE_MEM_CACHE_SIZE = 16;
    private static Map<String, UltronTemplateManager> templateManagerMap = new HashMap();
    private final TemplateCache templateFileCache;
    private volatile List<String> templateIds;
    private final LruCache<String, String> templateMemCache = new LruCache<>(16);
    private final LruCache<String, CacheDataResult> cacheDataResultCache = new LruCache<>(4);
    private final Object cacheLock = new Object();

    private UltronTemplateManager(Context context, String str) {
        String strB = d.b(str, "_ultron_template_cache");
        this.templateFileCache = new TemplateCache.Builder().withContext(context.getApplicationContext()).withDbName(strB + ".db").withRootDirName(strB).withMemCacheSize(1).withFileCapacity(FILE_CAPACITY).build();
    }

    public static UltronTemplateManager getInstance(Context context, @NonNull String str) {
        UltronTemplateManager ultronTemplateManager;
        UltronTemplateManager ultronTemplateManager2 = templateManagerMap.get(str);
        if (ultronTemplateManager2 != null) {
            return ultronTemplateManager2;
        }
        synchronized (UltronTemplateManager.class) {
            try {
                ultronTemplateManager = templateManagerMap.get(str);
                if (ultronTemplateManager == null) {
                    Map<String, UltronTemplateManager> map = templateManagerMap;
                    UltronTemplateManager ultronTemplateManager3 = new UltronTemplateManager(context, str);
                    map.put(str, ultronTemplateManager3);
                    ultronTemplateManager = ultronTemplateManager3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ultronTemplateManager;
    }

    @Nullable
    public static UltronTemplateManager getNullableInstance(@NonNull String str) {
        return templateManagerMap.get(str);
    }

    public void deleteCacheDataResult(String str) {
        synchronized (this.cacheLock) {
            this.cacheDataResultCache.remove(str);
        }
    }

    public void deleteTemplateById(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.cacheLock) {
            try {
                if (this.templateIds != null) {
                    this.templateIds.remove(str);
                }
                this.templateMemCache.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.templateFileCache.delTemplateById(str);
    }

    public CacheDataResult getCacheDataResult(String str) {
        return this.cacheDataResultCache.get(str);
    }

    public JSONObject getTemplateById(String str) {
        String str2;
        byte[] bArrFetchTemplate;
        synchronized (this.cacheLock) {
            str2 = this.templateMemCache.get(str);
        }
        if (str2 == null && (bArrFetchTemplate = this.templateFileCache.fetchTemplate(str)) != null && bArrFetchTemplate.length > 0) {
            str2 = new String(bArrFetchTemplate, Charset.forName("UTF-8"));
            synchronized (this.cacheLock) {
                this.templateMemCache.put(str, str2);
            }
        }
        return JSON.parseObject(str2);
    }

    public List<String> getTemplateIds() {
        if (this.templateIds == null) {
            List<String> templateIds = this.templateFileCache.getTemplateIds();
            synchronized (this.cacheLock) {
                try {
                    if (this.templateIds == null) {
                        this.templateIds = templateIds;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.templateIds == null ? Collections.EMPTY_LIST : this.templateIds;
    }

    public void preloadTemplates() {
        List<String> templateIds = getTemplateIds();
        if (templateIds != null) {
            for (int i = 0; i < templateIds.size(); i++) {
                if (i < 16) {
                    getTemplateById(templateIds.get(i));
                }
            }
        }
    }

    public void saveCacheDataResult(String str, CacheDataResult cacheDataResult) {
        if (TextUtils.isEmpty(str) || cacheDataResult == null) {
            return;
        }
        synchronized (this.cacheLock) {
            this.cacheDataResultCache.put(str, cacheDataResult);
        }
    }

    public void saveTemplate(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        saveTemplate(str, jSONObject.toJSONString());
    }

    public void saveTemplate(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            synchronized (this.cacheLock) {
                try {
                    if (this.templateIds != null && !this.templateIds.contains(str)) {
                        this.templateIds.add(str);
                    }
                    if (this.templateMemCache.get(str) == null) {
                        this.templateMemCache.put(str, str2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.templateFileCache.saveTemplate(str, str2.getBytes(Charset.forName("UTF-8")));
        } catch (Throwable th2) {
            UnifyLog.e(TAG, "saveTemplate", Log.getStackTraceString(th2));
        }
    }
}
