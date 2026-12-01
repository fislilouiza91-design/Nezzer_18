package com.aliexpress.module.share.service;

import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface IShareStatisticProvider {
    String getExposeName();

    String getPage();

    String getSPM_B();

    boolean needTrack();

    void onItemClicked(IShareUnit iShareUnit, ShareMessage shareMessage);
}
