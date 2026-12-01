package com.taobao.android.launcher.statistics.common.monitor.image;

import com.taobao.phenix.lifecycle.IPhenixLifeCycle;
import com.taobao.phenix.lifecycle.PhenixLifeCycleManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Phenix implements IPhenixLifeCycle {
    public final List<ImageInfo> requestedImages = new ArrayList(256);
    public final List<ImageInfo> finishedImages = new ArrayList(256);
    public final List<ImageInfo> canceledImages = new ArrayList(256);
    public final List<ImageInfo> failedImages = new ArrayList(256);

    public static class ImageInfo {
        final long endTime;
        final String extension;
        final String name;
        final String requestId;
        final String requestUrl;
        final long size;
        final long startTime;

        public ImageInfo(String str, String str2, String str3) {
            this(str, str2, str3, null, -1L, 0L, 0L);
        }

        public Map<String, Object> toMap() {
            HashMap map = new HashMap(7);
            map.put("name", this.name);
            map.put("size", Long.valueOf(this.size));
            map.put("request_id", this.requestId);
            map.put("request_url", this.requestUrl);
            map.put("start_time", Long.valueOf(this.startTime));
            map.put("end_time", Long.valueOf(this.endTime));
            map.put("extension", this.extension);
            return map;
        }

        public ImageInfo(String str, String str2, String str3, String str4, long j12, long j13, long j14) {
            this.requestId = str;
            this.requestUrl = str2;
            this.name = str3;
            this.extension = str4;
            this.size = j12;
            this.startTime = j13;
            this.endTime = j14;
        }
    }

    public void clear() {
        this.requestedImages.clear();
        this.finishedImages.clear();
        this.canceledImages.clear();
        this.failedImages.clear();
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onCancel(String str, String str2, Map<String, Object> map) {
        this.canceledImages.add(new ImageInfo(str, str2, str2));
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onError(String str, String str2, Map<String, Object> map) {
        this.failedImages.add(new ImageInfo(str, str2, str2));
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onEvent(String str, String str2, Map<String, Object> map) {
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onFinished(String str, String str2, Map<String, Object> map) {
        this.finishedImages.add(new ImageInfo(str, str2, str2));
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onRequest(String str, String str2, Map<String, Object> map) {
        this.requestedImages.add(new ImageInfo(str, str2, str2));
    }

    public void start() {
        PhenixLifeCycleManager.instance().addLifeCycle(this);
    }

    public void stop() {
        PhenixLifeCycleManager.instance().removeLifeCycle(this);
    }
}
