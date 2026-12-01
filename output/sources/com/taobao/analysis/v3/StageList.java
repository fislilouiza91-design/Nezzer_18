package com.taobao.analysis.v3;

import android.text.TextUtils;
import com.taobao.opentracing.impl.Utils;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class StageList extends CopyOnWriteArrayList<FalcoStageImpl> {
    @Override // java.util.concurrent.CopyOnWriteArrayList
    public String toString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (FalcoStageImpl falcoStageImpl : this) {
                if (falcoStageImpl.startTime > 0) {
                    if (sb2.length() > 0) {
                        sb2.append(",");
                    }
                    sb2.append(falcoStageImpl.name());
                    sb2.append("=");
                    sb2.append(falcoStageImpl.startTime);
                    sb2.append(Constants.Symbol.COLON);
                    sb2.append(falcoStageImpl.duration);
                    sb2.append(Constants.Symbol.COLON);
                    sb2.append(!TextUtils.isEmpty(falcoStageImpl.errorCode) ? Utils.urlEncode(falcoStageImpl.errorCode) : "");
                }
            }
            return sb2.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
