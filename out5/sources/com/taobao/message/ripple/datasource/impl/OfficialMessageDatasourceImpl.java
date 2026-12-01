package com.taobao.message.ripple.datasource.impl;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.orm_common.model.OfficialMessageModel;
import com.taobao.message.orm_common.model.OfficialMessageModelDao;
import com.taobao.message.ripple.datasource.OfficialMessageDatasource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.db.SessionIdWriteAccess;
import com.taobao.message.ripple.db.dao.OfficialMessageDaoWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialMessageDatasourceImpl implements OfficialMessageDatasource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "OfficialMessageDatasourceImpl";
    private String mIdentifier;
    private OfficialMessageDaoWrapper mMessageDao;
    private ReadWriteLock mReadWriteLock = new ReentrantReadWriteLock();

    public OfficialMessageDatasourceImpl(String str) {
        this.mIdentifier = str;
        this.mMessageDao = new OfficialMessageDaoWrapper(str);
    }

    private void lockRead() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "572600171")) {
            iSurgeon.surgeon$dispatch("572600171", new Object[]{this});
        } else {
            this.mReadWriteLock.readLock().lock();
        }
    }

    private void lockWrite() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-406876310")) {
            iSurgeon.surgeon$dispatch("-406876310", new Object[]{this});
        } else {
            this.mReadWriteLock.writeLock().lock();
        }
    }

    private void unlockRead() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1175202446")) {
            iSurgeon.surgeon$dispatch("-1175202446", new Object[]{this});
        } else {
            this.mReadWriteLock.readLock().unlock();
        }
    }

    private void unlockWrite() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1245817411")) {
            iSurgeon.surgeon$dispatch("1245817411", new Object[]{this});
        } else {
            this.mReadWriteLock.writeLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.OfficialMessageDatasource
    public void delete(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331763602")) {
            iSurgeon.surgeon$dispatch("331763602", new Object[]{this, list});
            return;
        }
        lockWrite();
        try {
            Iterator<OfficialMessageModel> it = OfficialMessageUtils.listParseMessageDoToMessageModel(list).iterator();
            while (it.hasNext()) {
                this.mMessageDao.deleteAllMessages(it.next());
            }
            unlockWrite();
        } catch (Throwable th) {
            unlockWrite();
            throw th;
        }
    }

    @Override // com.taobao.message.ripple.datasource.OfficialMessageDatasource
    public void deleteAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-966822488")) {
            iSurgeon.surgeon$dispatch("-966822488", new Object[]{this});
            return;
        }
        lockWrite();
        try {
            this.mMessageDao.deleteAllMessage();
        } finally {
            unlockWrite();
        }
    }

    @Override // com.taobao.message.ripple.datasource.OfficialMessageDatasource
    public List<Message> getMessageList(String str, long j, int i, boolean z, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1187070167")) {
            return (List) iSurgeon.surgeon$dispatch("-1187070167", new Object[]{this, str, Long.valueOf(j), Integer.valueOf(i), Boolean.valueOf(z), callContext});
        }
        if (str == null) {
            return null;
        }
        lockRead();
        try {
            return OfficialMessageUtils.listParseMessageModelToMessageDo(this.mMessageDao.query(str, j, i, z, null, callContext));
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.ripple.datasource.OfficialMessageDatasource
    public boolean save(List<Message> list, CallContext callContext) {
        int size = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264193232")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-264193232", new Object[]{this, list, callContext})).booleanValue();
        }
        SessionIdWriteAccess.Permit permitMessages = SessionIdWriteAccess.messages(this.mIdentifier, list);
        if (!permitMessages.allowed) {
            return false;
        }
        lockWrite();
        try {
            boolean zReplaceBatch = this.mMessageDao.replaceBatch(OfficialMessageUtils.listParseMessageDoToMessageModel(list), callContext);
            String str = this.mIdentifier;
            if (list != null) {
                size = list.size();
            }
            SessionIdWriteAccess.result(str, OfficialMessageModelDao.TABLENAME, size, zReplaceBatch);
            if (zReplaceBatch && list != null && !list.isEmpty()) {
                SessionIdWriteAccess.saved(this.mIdentifier, OfficialMessageModelDao.TABLENAME);
            }
            return zReplaceBatch;
        } finally {
            unlockWrite();
            permitMessages.close();
        }
    }

    @Override // com.taobao.message.ripple.datasource.OfficialMessageDatasource
    public List<Message> update(List<Message> list, boolean z, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-320069893")) {
            return (List) iSurgeon.surgeon$dispatch("-320069893", new Object[]{this, list, Boolean.valueOf(z), callContext});
        }
        SessionIdWriteAccess.Permit permitMessages = SessionIdWriteAccess.messages(this.mIdentifier, list);
        if (!permitMessages.allowed) {
            return null;
        }
        lockWrite();
        try {
            return OfficialMessageUtils.listParseMessageModelToMessageDo(this.mMessageDao.updateAll(OfficialMessageUtils.listParseMessageDoToMessageModel(list), z, callContext));
        } finally {
            unlockWrite();
            permitMessages.close();
        }
    }

    @Override // com.taobao.message.ripple.datasource.OfficialMessageDatasource
    public List<Message> updateMessages(List<ChangedRecoder> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208250845")) {
            return (List) iSurgeon.surgeon$dispatch("-208250845", new Object[]{this, list, callContext});
        }
        lockWrite();
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<ChangedRecoder> it = list.iterator();
            while (it.hasNext()) {
                ChangedRecoder next = it.next();
                String clientId = null;
                String messageId = next == null ? null : MessageCodeConverter.getMessageId(next.getEntryCode());
                if (next != null) {
                    clientId = MessageCodeConverter.getClientId(next.getEntryCode());
                }
                if (next != null && (!TextUtils.isEmpty(messageId) || !TextUtils.isEmpty(clientId))) {
                    HashMap map = new HashMap();
                    if (next.getDbId() != null) {
                        map.put("id", next.getDbId());
                    }
                    map.put("messageId", messageId);
                    map.put("clientCode", clientId);
                    map.put("serverTime", Long.valueOf(next.getChangedTime()));
                    map.put("modifyTime", Long.valueOf(TimeStamp.getCurrentTimeStamp()));
                    map.putAll(next.getChangedMap());
                    OfficialMessageModel officialMessageModel = new OfficialMessageModel();
                    if (next.getDbId() != null) {
                        officialMessageModel.setId(next.getDbId());
                    }
                    if (!TextUtils.isEmpty(messageId)) {
                        officialMessageModel.setMessageId(messageId);
                    }
                    if (!TextUtils.isEmpty(clientId)) {
                        officialMessageModel.setClientCode(clientId);
                    }
                    officialMessageModel.setStoreSenseableMap(map);
                    arrayList.add(officialMessageModel);
                }
            }
            return OfficialMessageUtils.listParseMessageModelToMessageDo(this.mMessageDao.update(arrayList, callContext));
        } finally {
            unlockWrite();
        }
    }

    @Override // com.taobao.message.ripple.datasource.OfficialMessageDatasource
    public List<Message> getMessageList(List<String> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1764146295")) {
            return (List) iSurgeon.surgeon$dispatch("-1764146295", new Object[]{this, list, callContext});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        lockRead();
        try {
            return OfficialMessageUtils.listParseMessageModelToMessageDo(this.mMessageDao.query(list, null, callContext));
        } finally {
            unlockRead();
        }
    }
}
