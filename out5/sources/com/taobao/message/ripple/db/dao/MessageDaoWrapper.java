package com.taobao.message.ripple.db.dao;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.ripple.db.DatabaseManager;
import org.greenrobot.greendao.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageDaoWrapper extends BaseMessageDaoWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public MessageDaoWrapper(String str) {
        super(str);
    }

    @Override // com.taobao.message.ripple.db.dao.BaseMessageDaoWrapper
    public a getMessageDao() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1689322537") ? (a) iSurgeon.surgeon$dispatch("1689322537", new Object[]{this}) : DatabaseManager.getInstance(this.mIdentifier).getSession().getMessageModelDao();
    }
}
