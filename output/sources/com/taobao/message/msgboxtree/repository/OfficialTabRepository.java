package com.taobao.message.msgboxtree.repository;

import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.OfficialTab;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface OfficialTabRepository {
    List<OfficialTab> getOfficialTabs();

    boolean save(List<OfficialTab> list);

    void update(List<ChangedRecoder> list);
}
