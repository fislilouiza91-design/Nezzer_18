package com.uc.webview.internal.interfaces;

import android.os.Bundle;
import com.uc.webview.base.annotations.Interface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public interface IStatisticListener {
    public static final String ADV_FILTER_KEY = "core_2_shell_ad_filter_result";
    public static final String AJAX_PV_KEY = "Ajax_Pv_Key";
    public static final String BACKFORWARD_INFO_KEY = "backforward_info_statistics";

    void notifyStatics(String str, Bundle bundle);

    void notifyStatics(String str, String str2);

    void notifyStatics(String str, Object[] objArr);
}
