package com.taobao.android.trade.template.manager;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LayoutFileManager {
    private static final int BYTE_MEM_CACHE_SIZE = 16;
    private static final String DB_NAME = "home_page_layout.db";
    private static final long FILE_CAPACITY = 2097152;
    private static final String ROOT_DIR_NAME = "home_page_layout";
    private static final String TAG = "LayoutFileManager";
    private static volatile TemplateCache templateCache;
    private final Context context;
    private final AtomicInteger finishedTaskNumber = new AtomicInteger(0);

    public static final class LayoutFileDownLoadTask extends AsyncTask<Void, Void, Boolean> {
        private final LayoutFileManager layoutFileManager;
        private LayoutFileLoadListener listener;
        private LayoutFileRequest request;
        private int totalDownloadNum;

        public LayoutFileDownLoadTask(LayoutFileManager layoutFileManager) {
            this.layoutFileManager = layoutFileManager;
        }

        @Override // android.os.AsyncTask
        public Boolean doInBackground(Void... voidArr) {
            try {
                TemplateCache templateCache = this.layoutFileManager.getTemplateCache();
                LayoutFileRequest layoutFileRequest = this.request;
                templateCache.getTemplateById(layoutFileRequest.layoutKey, layoutFileRequest.url, new TemplatePerfInfo());
            } catch (Throwable unused) {
            }
            int iIncrementAndGet = this.layoutFileManager.finishedTaskNumber.incrementAndGet();
            return Boolean.valueOf(iIncrementAndGet == this.totalDownloadNum || iIncrementAndGet == 3 || iIncrementAndGet == 6 || iIncrementAndGet == 12);
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
            if (bool.booleanValue()) {
                this.listener.onFinished();
            }
        }
    }

    public interface LayoutFileLoadListener {
        void onFinished();
    }

    public static final class LayoutFileRequest {
        public String layoutKey;
        public String url;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || LayoutFileRequest.class != obj.getClass()) {
                return false;
            }
            return TextUtils.equals(this.layoutKey, ((LayoutFileRequest) obj).layoutKey);
        }

        public int hashCode() {
            String str = this.layoutKey;
            if (str == null) {
                return -1;
            }
            return str.hashCode();
        }
    }

    public LayoutFileManager(@NonNull Context context, @Nullable TemplateCache.HttpLoader httpLoader) {
        this.context = context.getApplicationContext();
        if (httpLoader != null) {
            getTemplateCache().httpLoader = httpLoader;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TemplateCache getTemplateCache() {
        if (templateCache == null) {
            synchronized (TemplateCache.class) {
                try {
                    if (templateCache == null) {
                        templateCache = new TemplateCache.Builder().withContext(this.context).withDbName(DB_NAME).withRootDirName(ROOT_DIR_NAME).withMemCacheSize(16).withFileCapacity(FILE_CAPACITY).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return templateCache;
    }

    public boolean isLocalLayoutFileExists(@NonNull String str) {
        return getTemplateCache().memCache.get(str) != null || new File(templateCache.getRootDir(), str).exists();
    }

    @Nullable
    public byte[] readLocalLayoutFileAndUpdateDB(@NonNull String str) {
        TemplateCache templateCache2 = getTemplateCache();
        try {
            byte[] bArr = templateCache2.memCache.get(str);
            if (bArr != null) {
                return bArr;
            }
            try {
                return templateCache2.fetchTemplateFromDisk(str, new TemplatePerfInfo());
            } catch (Throwable unused) {
                return bArr;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public byte[] readLocalLayoutFileWithoutAccessDB(@NonNull String str) {
        TemplateCache templateCache2 = getTemplateCache();
        byte[] bArr = templateCache2.memCache.get(str);
        if (bArr != null) {
            return bArr;
        }
        File file = new File(templateCache2.getRootDir(), str);
        if (!file.exists()) {
            return null;
        }
        byte[] templateFromFile = templateCache2.readTemplateFromFile(file);
        templateCache2.memCache.put(str, templateFromFile);
        return templateFromFile;
    }

    public void sendLayoutFileRequests(@NonNull List<LayoutFileRequest> list, @Nullable LayoutFileLoadListener layoutFileLoadListener) {
        for (LayoutFileRequest layoutFileRequest : list) {
            LayoutFileDownLoadTask layoutFileDownLoadTask = new LayoutFileDownLoadTask(this);
            layoutFileDownLoadTask.request = layoutFileRequest;
            layoutFileDownLoadTask.listener = layoutFileLoadListener;
            layoutFileDownLoadTask.totalDownloadNum = list.size();
            layoutFileDownLoadTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }
}
