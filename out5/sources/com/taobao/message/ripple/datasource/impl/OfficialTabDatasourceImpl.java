package com.taobao.message.ripple.datasource.impl;

import android.text.TextUtils;
import androidx.appcompat.widget.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.OfficialDbCodeConverter;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.orm_common.model.OfficialTabModel;
import com.taobao.message.ripple.datasource.OfficialTabDatasource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.DBDataResult;
import com.taobao.message.ripple.datasource.dataobject.OfficialTab;
import com.taobao.message.ripple.db.SessionIdWriteAccess;
import com.taobao.message.ripple.db.dao.OfficialTabDaoWrapper;
import com.taobao.message.ripple.utils.OfficialTabUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialTabDatasourceImpl implements OfficialTabDatasource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String mIdentifier;
    private final ReentrantReadWriteLock mLock = new ReentrantReadWriteLock();
    private final OfficialTabDaoWrapper mOfficialTabDaoWrapper;

    public OfficialTabDatasourceImpl(String str) {
        this.mIdentifier = str;
        this.mOfficialTabDaoWrapper = new OfficialTabDaoWrapper(str);
    }

    @Override // com.taobao.message.ripple.datasource.OfficialTabDatasource
    public List<OfficialTab> getTabs(CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-547622253")) {
            return (List) iSurgeon.surgeon$dispatch("-547622253", new Object[]{this, callContext});
        }
        this.mLock.readLock().lock();
        try {
            return OfficialTabUtils.listParseOfficialTabModelToOfficialTabDo(this.mOfficialTabDaoWrapper.query(callContext));
        } finally {
            this.mLock.readLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.OfficialTabDatasource
    public DBDataResult<List<OfficialTab>> saveTabs(List<OfficialTab> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1271560632")) {
            return (DBDataResult) iSurgeon.surgeon$dispatch("-1271560632", new Object[]{this, list, callContext});
        }
        SessionIdWriteAccess.Permit permitTabs = SessionIdWriteAccess.tabs(this.mIdentifier, list);
        if (!permitTabs.allowed) {
            return new DBDataResult<>(false);
        }
        this.mLock.writeLock().lock();
        try {
            List<OfficialTabModel> listReplace = this.mOfficialTabDaoWrapper.replace(OfficialTabUtils.listParseOfficialTabDoToOfficialTabModel(list), callContext);
            return (listReplace == null || listReplace.isEmpty()) ? new DBDataResult<>(true) : new DBDataResult<>(OfficialTabUtils.listParseOfficialTabModelToOfficialTabDo(listReplace));
        } finally {
            this.mLock.writeLock().unlock();
            permitTabs.close();
        }
    }

    @Override // com.taobao.message.ripple.datasource.OfficialTabDatasource
    public boolean updateTabs(List<ChangedRecoder> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "38873320")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("38873320", new Object[]{this, list, callContext})).booleanValue();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ChangedRecoder> it = list.iterator();
        while (it.hasNext()) {
            ChangedRecoder next = it.next();
            String sessionId = next == null ? null : SessionCodeConverter.getSessionId(next.getEntryCode());
            if (next != null && !TextUtils.isEmpty(sessionId)) {
                HashMap mapB = k.b("sessionId", sessionId);
                Map<String, Object> changedMap = next.getChangedMap();
                Object obj = changedMap.get("parentSessionId");
                String str = obj != null ? (String) obj : null;
                mapB.putAll(changedMap);
                OfficialTabModel officialTabModel = new OfficialTabModel();
                officialTabModel.setDbCodeId(OfficialDbCodeConverter.getDbCodeId(sessionId, str));
                officialTabModel.setStoreSenseableMap(mapB);
                arrayList.add(officialTabModel);
            }
        }
        this.mLock.writeLock().lock();
        try {
            return this.mOfficialTabDaoWrapper.update(arrayList, callContext) != null;
        } finally {
            this.mLock.writeLock().unlock();
        }
    }
}
