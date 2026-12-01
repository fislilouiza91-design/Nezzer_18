package com.taobao.monitor.impl.data.image;

import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.ImageStageDispatcher;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.phenix.lifecycle.IPhenixLifeCycle;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.uc.webview.export.media.MessageID;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PhenixLifeCycleImpl implements IPhenixLifeCycle {
    private static final String LOG_TAG = "image";
    private static final String ON_DISK_CACHE = "onDiskCache";
    private static final String ON_MEM_CACHE = "onMemCache";
    private static final String ON_REMOTE = "onRemote";
    private static final String TAG = "PhenixLifeCycleImpl";
    private ImageStageDispatcher stageDispatcher = null;

    public PhenixLifeCycleImpl() {
        init();
    }

    private void init() {
        IDispatcher dispatcher = DispatcherManager.getDispatcher(APMContext.IMAGE_STAGE_DISPATCHER);
        if (dispatcher instanceof ImageStageDispatcher) {
            this.stageDispatcher = (ImageStageDispatcher) dispatcher;
        }
    }

    private void logMap(Map map) {
        if (DynamicConstants.needImage) {
            DataLoggerUtils.log("image", map);
        }
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onCancel(String str, String str2, Map<String, Object> map) {
        if (!DispatcherManager.isEmpty(this.stageDispatcher)) {
            this.stageDispatcher.dispatchImageStage(3);
        }
        if (DynamicConstants.needImage || !DynamicConstants.imageLogOpt) {
            HashMap map2 = new HashMap(map);
            map2.put("procedureName", "ImageLib");
            map2.put(TLogEventConst.PARAM_UPLOAD_STAGE, "onCancel");
            map2.put("requestId", str);
            map2.put("requestUrl", str2);
            logMap(map2);
        }
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onError(String str, String str2, Map<String, Object> map) {
        if (!DispatcherManager.isEmpty(this.stageDispatcher)) {
            this.stageDispatcher.dispatchImageStage(2);
        }
        if (DynamicConstants.needImage || !DynamicConstants.imageLogOpt) {
            HashMap map2 = new HashMap(map);
            map2.put("procedureName", "ImageLib");
            map2.put(TLogEventConst.PARAM_UPLOAD_STAGE, MessageID.onError);
            map2.put("requestId", str);
            map2.put("requestUrl", str2);
            logMap(map2);
        }
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onEvent(String str, String str2, Map<String, Object> map) {
        String safeString = map != null ? ParseUtil.getSafeString(map.get("requestUrl"), "") : null;
        if (DynamicConstants.needImage || !DynamicConstants.imageLogOpt) {
            HashMap map2 = new HashMap(map);
            map2.put("procedureName", "ImageLib");
            map2.put(TLogEventConst.PARAM_UPLOAD_STAGE, str2);
            map2.put("requestId", str);
            map2.put("requestUrl", safeString);
            logMap(map2);
        }
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onFinished(String str, String str2, Map<String, Object> map) {
        if (!DispatcherManager.isEmpty(this.stageDispatcher)) {
            this.stageDispatcher.dispatchImageStage(1);
        }
        if (DynamicConstants.needImage || !DynamicConstants.imageLogOpt) {
            HashMap map2 = new HashMap(map);
            map2.put("procedureName", "ImageLib");
            map2.put(TLogEventConst.PARAM_UPLOAD_STAGE, "onFinished");
            map2.put("requestId", str);
            map2.put("requestUrl", str2);
            logMap(map2);
        }
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onRequest(String str, String str2, Map<String, Object> map) {
        if (!DispatcherManager.isEmpty(this.stageDispatcher)) {
            this.stageDispatcher.dispatchImageStage(0);
        }
        if (DynamicConstants.needImage || !DynamicConstants.imageLogOpt) {
            try {
                HashMap map2 = new HashMap(map);
                map2.put("procedureName", "ImageLib");
                map2.put(TLogEventConst.PARAM_UPLOAD_STAGE, "onRequest");
                map2.put("requestId", str);
                map2.put("requestUrl", str2);
                logMap(map2);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }
}
