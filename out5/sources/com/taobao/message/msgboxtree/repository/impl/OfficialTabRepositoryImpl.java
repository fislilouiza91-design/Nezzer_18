package com.taobao.message.msgboxtree.repository.impl;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.repository.OfficialTabRepository;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.OfficialTabDatasource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.DBDataResult;
import com.taobao.message.ripple.datasource.dataobject.OfficialTab;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialTabRepositoryImpl implements OfficialTabRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String mIdentifier;

    public OfficialTabRepositoryImpl(String str) {
        this.mIdentifier = str;
    }

    private OfficialTabDatasource getDatasource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1922985677") ? (OfficialTabDatasource) iSurgeon.surgeon$dispatch("-1922985677", new Object[]{this}) : (OfficialTabDatasource) DataSourceManager.getInstance().get(OfficialTabDatasource.class, this.mIdentifier);
    }

    @Override // com.taobao.message.msgboxtree.repository.OfficialTabRepository
    public List<OfficialTab> getOfficialTabs() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2128997918")) {
            return (List) iSurgeon.surgeon$dispatch("-2128997918", new Object[]{this});
        }
        OfficialTabDatasource datasource = getDatasource();
        return datasource != null ? datasource.getTabs(null) : Collections.EMPTY_LIST;
    }

    @Override // com.taobao.message.msgboxtree.repository.OfficialTabRepository
    public boolean save(List<OfficialTab> list) {
        DBDataResult<List<OfficialTab>> dBDataResultSaveTabs;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-402251522")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-402251522", new Object[]{this, list})).booleanValue();
        }
        OfficialTabDatasource datasource = getDatasource();
        return (datasource == null || (dBDataResultSaveTabs = datasource.saveTabs(list, null)) == null || !dBDataResultSaveTabs.success) ? false : true;
    }

    @Override // com.taobao.message.msgboxtree.repository.OfficialTabRepository
    public void update(List<ChangedRecoder> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "578610670")) {
            iSurgeon.surgeon$dispatch("578610670", new Object[]{this, list});
            return;
        }
        OfficialTabDatasource datasource = getDatasource();
        if (datasource != null) {
            datasource.updateTabs(list, null);
        }
    }
}
