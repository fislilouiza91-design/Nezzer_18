package com.taobao.message.kit.provider;

import android.app.ProgressDialog;
import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface ConfigParamProvider {
    int getBuyerCountryFlag(String str);

    Map<String, String> getConfigParams();

    ProgressDialog getProgressDialog(Context context);
}
