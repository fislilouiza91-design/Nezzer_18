package com.taobao.android.launcher.common.api.params;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface ILauncherParamFactory {
    Object getParamOrDefault(String str, Object obj);

    HashMap<String, Object> getParams(String str);
}
