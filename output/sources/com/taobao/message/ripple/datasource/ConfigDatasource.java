package com.taobao.message.ripple.datasource;

import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.orm_common.model.ConfigModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ConfigDatasource {
    boolean addConfig(ConfigModel configModel);

    ConfigModel getConfig(String str, String str2, String str3, String str4, int i12);

    void getConfig(String str, String str2, String str3, String str4, int i12, GetResultListener<ConfigModel, Object> getResultListener);

    boolean updateConfig(ConfigModel configModel);
}
