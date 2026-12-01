package com.taobao.android.launcher.statistics.common.monitor.network;

import com.taobao.network.lifecycle.IMtopLifecycle;
import com.taobao.network.lifecycle.INetworkLifecycle;
import com.taobao.network.lifecycle.MtopLifecycleManager;
import com.taobao.network.lifecycle.NetworkLifecycleManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Network implements INetworkLifecycle, IMtopLifecycle {
    public final List<RequestInfo> mtopRequests = new ArrayList(256);
    public final List<RequestInfo> otherRequests = new ArrayList(256);

    public static class RequestInfo {
        final long endTime;
        final String requestId;
        final String requestUrl;
        final long startTime;

        public RequestInfo(String str, String str2) {
            this(str, str2, 0L, 0L);
        }

        public Map<String, Object> toMap() {
            HashMap map = new HashMap(7);
            map.put("request_id", this.requestId);
            map.put("request_url", this.requestUrl);
            map.put("start_time", Long.valueOf(this.startTime));
            map.put("end_time", Long.valueOf(this.endTime));
            return map;
        }

        public RequestInfo(String str, String str2, long j12, long j13) {
            this.requestId = str;
            this.requestUrl = str2;
            this.startTime = j12;
            this.endTime = j13;
        }
    }

    public void clear() {
    }

    @Override // com.taobao.network.lifecycle.INetworkLifecycle
    public void onCancel(String str, Map<String, Object> map) {
    }

    @Override // com.taobao.network.lifecycle.INetworkLifecycle
    public void onError(String str, Map<String, Object> map) {
    }

    @Override // com.taobao.network.lifecycle.INetworkLifecycle
    public void onEvent(String str, String str2, Map<String, Object> map) {
    }

    @Override // com.taobao.network.lifecycle.INetworkLifecycle
    public void onFinished(String str, Map<String, Object> map) {
    }

    @Override // com.taobao.network.lifecycle.IMtopLifecycle
    public void onMtopCancel(String str, Map<String, Object> map) {
    }

    @Override // com.taobao.network.lifecycle.IMtopLifecycle
    public void onMtopError(String str, Map<String, Object> map) {
    }

    @Override // com.taobao.network.lifecycle.IMtopLifecycle
    public void onMtopEvent(String str, String str2, Map<String, Object> map) {
    }

    @Override // com.taobao.network.lifecycle.IMtopLifecycle
    public void onMtopFinished(String str, Map<String, Object> map) {
    }

    @Override // com.taobao.network.lifecycle.IMtopLifecycle
    public void onMtopRequest(String str, String str2, Map<String, Object> map) {
        this.mtopRequests.add(new RequestInfo(str, str2));
    }

    @Override // com.taobao.network.lifecycle.INetworkLifecycle
    public void onRequest(String str, String str2, Map<String, Object> map) {
        this.otherRequests.add(new RequestInfo(str, str2));
    }

    @Override // com.taobao.network.lifecycle.INetworkLifecycle
    public void onValidRequest(String str, String str2, Map<String, Object> map) {
    }

    public void start() {
        NetworkLifecycleManager.instance().setLifecycle(this);
        MtopLifecycleManager.instance().setLifecycle(this);
    }

    public void stop() {
        NetworkLifecycleManager.instance().removeLifecycle(this);
        MtopLifecycleManager.instance().removeLifecycle(this);
    }
}
