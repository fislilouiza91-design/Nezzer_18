package com.alibaba.android.prefetchx.core.data;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SupportH5 extends WVApiPlugin implements z0.b {
    private void getResult(String str, WVCallBackContext wVCallBackContext) {
        String str2 = (String) g.a().f9191a.get(str);
        if (TextUtils.isEmpty(str2)) {
            wVCallBackContext.error("502|no result find.");
        } else {
            wVCallBackContext.success(str2);
        }
    }

    private void removeResult(String str) {
        g.a().f9191a.remove(str);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("getResult".equals(str)) {
            getResult(str2, wVCallBackContext);
            return true;
        }
        if ("removeResult".equals(str)) {
            removeResult(str2);
            return true;
        }
        WVResult wVResult = new WVResult();
        wVResult.addData(AHESnapshotModel.KEY_ERROR_MSG, "no matched method");
        wVCallBackContext.error(wVResult);
        return false;
    }

    @Override // z0.b
    public z0.c onEvent(int i10, z0.a aVar, Object... objArr) {
        if (i10 == 1004 && aVar != null) {
            aVar.getClass();
        }
        return null;
    }
}
