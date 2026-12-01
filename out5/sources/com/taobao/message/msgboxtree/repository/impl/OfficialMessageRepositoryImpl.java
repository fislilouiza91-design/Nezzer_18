package com.taobao.message.msgboxtree.repository.impl;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.repository.OfficialMessageRepository;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.OfficialMessageDatasource;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialMessageRepositoryImpl implements OfficialMessageRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mIdentifier;

    public OfficialMessageRepositoryImpl(String str) {
        this.mIdentifier = str;
    }

    @Override // com.taobao.message.msgboxtree.repository.OfficialMessageRepository
    public void delete(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1450748186")) {
            iSurgeon.surgeon$dispatch("1450748186", new Object[]{this, list});
        } else {
            ((OfficialMessageDatasource) DataSourceManager.getInstance().get(OfficialMessageDatasource.class, this.mIdentifier)).delete(list);
        }
    }

    @Override // com.taobao.message.msgboxtree.repository.OfficialMessageRepository
    public void deleteAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "204619552")) {
            iSurgeon.surgeon$dispatch("204619552", new Object[]{this});
        } else {
            ((OfficialMessageDatasource) DataSourceManager.getInstance().get(OfficialMessageDatasource.class, this.mIdentifier)).deleteAll();
        }
    }

    @Override // com.taobao.message.msgboxtree.repository.OfficialMessageRepository
    public List<Message> getMessageList(String str, long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-955198791") ? (List) iSurgeon.surgeon$dispatch("-955198791", new Object[]{this, str, Long.valueOf(j), Integer.valueOf(i)}) : ((OfficialMessageDatasource) DataSourceManager.getInstance().get(OfficialMessageDatasource.class, this.mIdentifier)).getMessageList(str, j, i, false, CallContext.obtain(this.mIdentifier));
    }

    @Override // com.taobao.message.msgboxtree.repository.OfficialMessageRepository
    public List<Message> getOldMessageList(String str, long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-699454436") ? (List) iSurgeon.surgeon$dispatch("-699454436", new Object[]{this, str, Long.valueOf(j), Integer.valueOf(i)}) : ((OfficialMessageDatasource) DataSourceManager.getInstance().get(OfficialMessageDatasource.class, this.mIdentifier)).getMessageList(str, j, i, true, CallContext.obtain(this.mIdentifier));
    }

    @Override // com.taobao.message.msgboxtree.repository.OfficialMessageRepository
    public boolean save(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "770436044")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("770436044", new Object[]{this, list})).booleanValue();
        }
        if (list == null) {
            return true;
        }
        return ((OfficialMessageDatasource) DataSourceManager.getInstance().get(OfficialMessageDatasource.class, this.mIdentifier)).save(list, CallContext.obtain(this.mIdentifier));
    }

    @Override // com.taobao.message.msgboxtree.repository.OfficialMessageRepository
    public List<Message> update(List<Message> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2088229423")) {
            return (List) iSurgeon.surgeon$dispatch("2088229423", new Object[]{this, list, Boolean.valueOf(z)});
        }
        if (list == null) {
            return null;
        }
        return ((OfficialMessageDatasource) DataSourceManager.getInstance().get(OfficialMessageDatasource.class, this.mIdentifier)).update(list, z, CallContext.obtain(this.mIdentifier));
    }
}
