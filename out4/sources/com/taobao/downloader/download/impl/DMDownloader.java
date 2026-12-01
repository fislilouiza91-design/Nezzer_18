package com.taobao.downloader.download.impl;

import android.app.DownloadManager;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import b.b;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.downloader.Configuration;
import com.taobao.downloader.download.IDownloader;
import com.taobao.downloader.download.IListener;
import com.taobao.downloader.request.Param;
import com.taobao.downloader.request.task.SingleTask;
import com.taobao.downloader.util.Dlog;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DMDownloader implements IDownloader {
    private static final String TAG = "DMDownloader";
    private ContentObserver downloadChangeObserver;
    private long mDownloadId;
    private IListener mListener;
    private SingleTask mTask;
    private static DownloadManager downloadManager = (DownloadManager) Configuration.sContext.getSystemService("download");
    public static final Uri CONTENT_URI = Uri.parse("content://downloads/my_downloads");

    private void destroy() {
        if (this.downloadChangeObserver != null) {
            Configuration.sContext.getContentResolver().unregisterContentObserver(this.downloadChangeObserver);
        }
    }

    private boolean hasPermission() {
        return Configuration.sContext.checkCallingOrSelfPermission("android.permission.DOWNLOAD_WITHOUT_NOTIFICATION") == 0;
    }

    private boolean isAvailableSapce(long j) {
        return Environment.getExternalStorageDirectory().getFreeSpace() >= j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void queryDownloadStatus() {
        if (this.mDownloadId <= 0) {
            return;
        }
        DownloadManager.Query query = new DownloadManager.Query();
        query.setFilterById(this.mDownloadId);
        Cursor cursorQuery = downloadManager.query(query);
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            return;
        }
        int i = cursorQuery.getInt(cursorQuery.getColumnIndex(CommonConstant.KEY_STATUS));
        int columnIndex = cursorQuery.getColumnIndex("reason");
        int columnIndex2 = cursorQuery.getColumnIndex("title");
        int columnIndex3 = cursorQuery.getColumnIndex("total_size");
        int columnIndex4 = cursorQuery.getColumnIndex("bytes_so_far");
        String string = cursorQuery.getString(columnIndex2);
        int i2 = cursorQuery.getInt(columnIndex3);
        int i3 = cursorQuery.getInt(columnIndex4);
        cursorQuery.getInt(columnIndex);
        this.mListener.onProgress(i3);
        Dlog.d(TAG, "queryDownloadStatus", "tag", string + "\nDownloaded " + i3 + " / " + i2);
        if (i == 1) {
            Dlog.d(TAG, "queryDownloadStatus", "STATUS_PENDING");
        } else if (i != 2) {
            if (i != 4) {
                if (i != 8) {
                    if (i != 16) {
                        return;
                    }
                    Dlog.d(TAG, "queryDownloadStatus", "STATUS_FAILED");
                    return;
                }
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("local_filename"));
                if (!TextUtils.isEmpty(string2)) {
                    this.mTask.storeFilePath = string2;
                }
                SingleTask singleTask = this.mTask;
                singleTask.success = true;
                this.mListener.onResult(singleTask);
                destroy();
                return;
            }
            Dlog.d(TAG, "queryDownloadStatus", "STATUS_PAUSED");
            Dlog.d(TAG, "queryDownloadStatus", "STATUS_PENDING");
        }
        Dlog.d(TAG, "queryDownloadStatus", "STATUS_RUNNING");
    }

    @Override // com.taobao.downloader.download.IDownloader
    public void cancel() {
        downloadManager.remove(this.mDownloadId);
        destroy();
    }

    @Override // com.taobao.downloader.download.IDownloader
    public void download(SingleTask singleTask, IListener iListener) {
        this.mListener = iListener;
        this.mTask = singleTask;
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(singleTask.item.url));
        int i = singleTask.param.network;
        int i2 = (i & 2) == 2 ? 1 : 0;
        if ((i & 1) == 1 || (i & 4) == 4) {
            i2 |= 2;
        }
        request.setAllowedNetworkTypes(i2);
        if ((singleTask.param.network & 4) != 4) {
            request.setAllowedOverMetered(false);
        }
        if (!TextUtils.isEmpty(singleTask.param.title)) {
            request.setTitle(singleTask.param.title);
            request.setDescription(singleTask.param.description);
        }
        String fileName = singleTask.getFileName();
        request.setDestinationUri(Uri.fromFile(new File(b.a(singleTask.storeDir, "/", fileName, new StringBuilder()))));
        this.mTask.storeFilePath = b.a(singleTask.storeDir, "/", fileName, new StringBuilder());
        if (singleTask.param.notificationUI) {
            request.setNotificationVisibility(this.mTask.param.notificationVisibility);
        } else {
            request.setVisibleInDownloadsUi(false);
            if (hasPermission()) {
                request.setNotificationVisibility(2);
            }
        }
        if (isAvailableSapce(singleTask.item.size)) {
            this.mDownloadId = downloadManager.enqueue(request);
            this.downloadChangeObserver = new ContentObserver(null) { // from class: com.taobao.downloader.download.impl.DMDownloader.1
                @Override // android.database.ContentObserver
                public void onChange(boolean z) {
                    DMDownloader.this.queryDownloadStatus();
                }
            };
            Configuration.sContext.getContentResolver().registerContentObserver(CONTENT_URI, true, this.downloadChangeObserver);
            return;
        }
        singleTask.success = false;
        singleTask.errorCode = -21;
        singleTask.errorMsg = "手机剩余空间不足";
        Param param = singleTask.param;
        param.retryTimes = 0;
        param.callbackCondition = 0;
        this.mListener.onResult(singleTask);
    }

    @Override // com.taobao.downloader.download.IDownloader
    public void pause() {
        destroy();
    }
}
