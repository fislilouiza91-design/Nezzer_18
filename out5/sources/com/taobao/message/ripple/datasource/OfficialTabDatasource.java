package com.taobao.message.ripple.datasource;

import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.DBDataResult;
import com.taobao.message.ripple.datasource.dataobject.OfficialTab;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface OfficialTabDatasource {
    List<OfficialTab> getTabs(CallContext callContext);

    DBDataResult<List<OfficialTab>> saveTabs(List<OfficialTab> list, CallContext callContext);

    boolean updateTabs(List<ChangedRecoder> list, CallContext callContext);
}
