package com.taobao.message.sync.sdk.model;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncModelConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "SyncModelConverter";

    public static <T extends BaseSyncModel> T convert(String str, Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-389685532")) {
            return (T) iSurgeon.surgeon$dispatch("-389685532", new Object[]{str, cls});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (T) JSON.parseObject(str, cls);
        } catch (Exception e) {
            if (Env.isDebug()) {
                throw new RuntimeException(e);
            }
            MessageLog.e(TAG, e, new Object[0]);
            return null;
        }
    }
}
