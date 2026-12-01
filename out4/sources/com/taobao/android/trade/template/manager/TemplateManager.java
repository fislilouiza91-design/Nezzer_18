package com.taobao.android.trade.template.manager;

import ag0.i;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import android.util.TimingLogger;
import aq0.a0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.accs.data.Message;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TemplateManager {
    private static final int BYTE_MEM_CACHE_SIZE = 8;
    private static final String DAILY_ENV_URL_PREFIX = "http://d.daily.taobaocdn.net/L0/avengers/component/";
    private static final String DB_NAME = "trade_template_db";
    private static final long FILE_CAPACITY = 4194304;
    private static final int JSON_OBJECT_CACHE_SIZE = 8;
    private static final String ONLINE_ENV_URL_PREFIX = "https://gw.alicdn.com/tfscom/L0/avengers/component/";
    private static final String ROOT_DIR_NAME = "trade_template";
    private static final String TAG = "TemplateManager";
    private static volatile TemplateManager instance;
    private final Context context;
    private int env = 0;
    private final LruCache<String, JSONObject> jsonObjectCache = new LruCache<>(8);
    private final TemplateCache templateCache;

    public static class JSONObjectShiftTask extends AsyncTask<Void, Void, Void> {
        private TemplateRequest request;
        private final WeakReference<TemplateManager> templateManagerRef;

        public JSONObjectShiftTask(TemplateManager templateManager) {
            this.templateManagerRef = new WeakReference<>(templateManager);
        }

        @Override // android.os.AsyncTask
        public Void doInBackground(Void... voidArr) {
            TemplateManager templateManager = this.templateManagerRef.get();
            if (templateManager == null) {
                return null;
            }
            TemplateResult templateResult = new TemplateResult();
            templateManager.getContentFromTemplateCache(this.request, templateResult, true);
            String str = this.request.templateId;
            LruCache lruCache = templateManager.jsonObjectCache;
            synchronized (templateManager.jsonObjectCache) {
                try {
                    if (templateResult.jsonObject != null && lruCache.get(str) == null) {
                        lruCache.put(str, templateResult.jsonObject);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        }
    }

    public static class TemplateLoadTask extends AsyncTask<Void, Void, TemplateResult> {
        private TemplateRequest request;
        private final WeakReference<TemplateManager> templateManagerRef;
        private boolean toJSONObject = true;

        public TemplateLoadTask(TemplateManager templateManager) {
            this.templateManagerRef = new WeakReference<>(templateManager);
        }

        @Override // android.os.AsyncTask
        public TemplateResult doInBackground(Void... voidArr) {
            return this.templateManagerRef.get().sendTemplateRequest(this.request, this.toJSONObject, false);
        }
    }

    private TemplateManager(Context context) {
        this.context = context.getApplicationContext();
        this.templateCache = new TemplateCache.Builder().withContext(context).withDbName(DB_NAME).withRootDirName(ROOT_DIR_NAME).withMemCacheSize(8).withFileCapacity(FILE_CAPACITY).withUseTemplateIdAsFileName(false).build();
    }

    private String bytes2String(byte[] bArr, String str) {
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    private String createDownloadUrl(String str) {
        return a0.b(new StringBuilder(), this.env == 2 ? DAILY_ENV_URL_PREFIX : ONLINE_ENV_URL_PREFIX, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getContentFromTemplateCache(TemplateRequest templateRequest, TemplateResult templateResult, boolean z) {
        TemplatePerfInfo templatePerfInfo = new TemplatePerfInfo();
        byte[] templateById = this.templateCache.getTemplateById(templateRequest.templateId, createDownloadUrl(templateRequest.templateId), templatePerfInfo);
        templateResult.fillPerfInfo(templatePerfInfo);
        if (templateById != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strBytes2String = bytes2String(templateById, "UTF-8");
            if (strBytes2String != null) {
                if (z) {
                    try {
                        templateResult.jsonObject = JSON.parseObject(strBytes2String);
                    } catch (Exception unused) {
                    }
                } else {
                    templateResult.content = strBytes2String;
                }
            }
            templateResult.jsonCostTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis;
        }
    }

    public static TemplateManager getInstance(Context context) {
        if (instance == null) {
            synchronized (TemplateManager.class) {
                try {
                    if (instance == null) {
                        instance = new TemplateManager(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    private void presetDefaultTemplate(TemplateRequest templateRequest) {
        TemplateResult defaultTemplate;
        String str;
        String str2 = templateRequest.templateId;
        if (str2 == null || !str2.equals(templateRequest.defaultTemplateId) || this.templateCache.memCache.get(templateRequest.templateId) != null || (defaultTemplate = readDefaultTemplate(templateRequest.defaultTemplateAssetName, false)) == null || (str = defaultTemplate.content) == null) {
            return;
        }
        this.templateCache.memCache.put(templateRequest.templateId, str.getBytes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TemplateResult readDefaultTemplate(String str, boolean z) throws Throwable {
        TemplateResult templateResult = new TemplateResult();
        templateResult.arrivedPhase = 4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String stringFromAssets = getStringFromAssets(str);
        templateResult.fileCostTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis;
        if (stringFromAssets == null || stringFromAssets.isEmpty()) {
            return null;
        }
        if (z) {
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                templateResult.jsonObject = JSON.parseObject(stringFromAssets);
                templateResult.jsonCostTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            } catch (Exception unused) {
            }
        }
        templateResult.content = stringFromAssets;
        return templateResult;
    }

    private void startJSONObjectShiftTask(final TemplateRequest templateRequest) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.taobao.android.trade.template.manager.TemplateManager.2
            @Override // java.lang.Runnable
            public void run() {
                JSONObjectShiftTask jSONObjectShiftTask = new JSONObjectShiftTask(TemplateManager.this);
                jSONObjectShiftTask.request = templateRequest;
                jSONObjectShiftTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            }
        }, 1000L);
    }

    public void clearFileCache() {
        this.templateCache.clearFileCache();
    }

    public void clearMemCache() {
        this.templateCache.clearMemCache();
    }

    public String getStringFromAssets(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        InputStream inputStreamOpen;
        try {
            inputStreamOpen = this.context.getAssets().open(str);
            try {
                byte[] bArr = new byte[Message.FLAG_ERR];
                byteArrayOutputStream = new ByteArrayOutputStream(Message.FLAG_ERR);
                while (true) {
                    try {
                        int i = inputStreamOpen.read(bArr);
                        if (i != -1) {
                            byteArrayOutputStream.write(bArr, 0, i);
                        } else {
                            try {
                                break;
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (IOException unused2) {
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        if (byteArrayOutputStream != null) {
                        }
                        if (byteArrayOutputStream != null) {
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (Throwable unused4) {
                            }
                        }
                        if (byteArrayOutputStream == null) {
                            throw th;
                        }
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (Throwable unused5) {
                            throw th;
                        }
                    }
                }
                inputStreamOpen.close();
            } catch (IOException unused6) {
                byteArrayOutputStream = null;
            } catch (Throwable th3) {
                byteArrayOutputStream = null;
                th = th3;
            }
        } catch (IOException unused7) {
            inputStreamOpen = null;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            byteArrayOutputStream = null;
            th = th4;
            inputStreamOpen = null;
        }
        try {
            byteArrayOutputStream.close();
        } catch (Throwable unused8) {
        }
        if (byteArrayOutputStream != null || byteArrayOutputStream.size() <= 0) {
            return null;
        }
        return bytes2String(byteArrayOutputStream.toByteArray(), "UTF-8");
    }

    public HashMap<String, TemplateResult> sendMultiTemplateRequests(final ArrayList<TemplateRequest> arrayList, final boolean z) {
        TimingLogger timingLogger = new TimingLogger(TAG, "[sendMultiTemplateRequests]");
        HashMap<String, TemplateResult> map = new HashMap<>(arrayList.size());
        int size = arrayList.size();
        TemplateLoadTask[] templateLoadTaskArr = new TemplateLoadTask[size];
        for (int i = 0; i < size; i++) {
            TemplateLoadTask templateLoadTask = new TemplateLoadTask(this);
            templateLoadTaskArr[i] = templateLoadTask;
            templateLoadTask.request = arrayList.get(i);
            templateLoadTaskArr[i].toJSONObject = z;
            templateLoadTaskArr[i].executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
        for (int i2 = 0; i2 < size; i2++) {
            try {
                if (templateLoadTaskArr[i2].get() != null) {
                    map.put(arrayList.get(i2).templateId, templateLoadTaskArr[i2].get());
                }
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        timingLogger.addSplit("work: fetch multiple templates");
        timingLogger.dumpToLog();
        if (map.size() == size) {
            return map;
        }
        map.clear();
        AsyncTask[] asyncTaskArr = new AsyncTask[size];
        for (final int i3 = 0; i3 < size; i3++) {
            AsyncTask<Void, Void, TemplateResult> asyncTask = new AsyncTask<Void, Void, TemplateResult>() { // from class: com.taobao.android.trade.template.manager.TemplateManager.1
                @Override // android.os.AsyncTask
                public TemplateResult doInBackground(Void... voidArr) {
                    return TemplateManager.this.readDefaultTemplate(((TemplateRequest) arrayList.get(i3)).defaultTemplateAssetName, z);
                }
            };
            asyncTaskArr[i3] = asyncTask;
            asyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
        for (int i4 = 0; i4 < size; i4++) {
            try {
                TemplateResult templateResult = (TemplateResult) asyncTaskArr[i4].get();
                if (templateResult == null) {
                    return null;
                }
                templateResult.loadDefault = true;
                map.put(arrayList.get(i4).templateId, templateResult);
            } catch (Exception unused2) {
            }
        }
        timingLogger.addSplit("work: degrade to read default templates");
        timingLogger.dumpToLog();
        return map;
    }

    public TemplateResult sendTemplateRequest(TemplateRequest templateRequest, boolean z) {
        TimingLogger timingLogger = new TimingLogger(TAG, "[sendTemplateRequest]");
        TemplateResult templateResultSendTemplateRequest = sendTemplateRequest(templateRequest, z, true);
        timingLogger.addSplit("fetch single template");
        timingLogger.dumpToLog();
        return templateResultSendTemplateRequest;
    }

    public void setEnv(int i) {
        this.env = i;
    }

    public void setHttpLoader(TemplateCache.HttpLoader httpLoader) {
        this.templateCache.httpLoader = httpLoader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TemplateResult sendTemplateRequest(TemplateRequest templateRequest, boolean z, boolean z2) {
        if (templateRequest == null) {
            return null;
        }
        i.c("[sendTemplateRequest] template id: ", templateRequest.templateId, ", default template Id: ", templateRequest.defaultTemplateId, ", toJSONObject: ").append(z);
        TemplateResult templateResult = new TemplateResult();
        if (z) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            templateResult.jsonObject = this.jsonObjectCache.remove(templateRequest.templateId);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            templateResult.arrivedPhase = 5;
            templateResult.memCostTimeMillis = jCurrentTimeMillis2 - jCurrentTimeMillis;
            if (templateResult.jsonObject != null) {
                startJSONObjectShiftTask(templateRequest);
                return templateResult;
            }
        }
        presetDefaultTemplate(templateRequest);
        getContentFromTemplateCache(templateRequest, templateResult, z);
        if (templateResult.content != null || templateResult.jsonObject != null) {
            startJSONObjectShiftTask(templateRequest);
            return templateResult;
        }
        if (z2) {
            return readDefaultTemplate(templateRequest.defaultTemplateAssetName, z);
        }
        return null;
    }
}
