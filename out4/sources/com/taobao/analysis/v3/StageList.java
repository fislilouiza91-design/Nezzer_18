package com.taobao.analysis.v3;

import android.text.TextUtils;
import com.taobao.opentracing.impl.Utils;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class StageList extends CopyOnWriteArrayList<FalcoStageImpl> {
    @Override // java.util.concurrent.CopyOnWriteArrayList
    public String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            for (FalcoStageImpl falcoStageImpl : this) {
                if (falcoStageImpl.startTime > 0) {
                    if (sb.length() > 0) {
                        sb.append(Constants.Symbol.COMMA);
                    }
                    sb.append(falcoStageImpl.name());
                    sb.append("=");
                    sb.append(falcoStageImpl.startTime);
                    sb.append(Constants.Symbol.COLON);
                    sb.append(falcoStageImpl.duration);
                    sb.append(Constants.Symbol.COLON);
                    sb.append(!TextUtils.isEmpty(falcoStageImpl.errorCode) ? Utils.urlEncode(falcoStageImpl.errorCode) : "");
                }
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
