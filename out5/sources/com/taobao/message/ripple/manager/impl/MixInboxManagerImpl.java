package com.taobao.message.ripple.manager.impl;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.orm_common.model.MixInboxModel;
import com.taobao.message.ripple.db.dao.MixInboxDaoWrapper;
import com.taobao.message.ripple.manager.MixInboxManager;
import com.taobao.message.ripple.segment.MixInbox;
import com.taobao.message.ripple.utils.MixInboxUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MixInboxManagerImpl implements MixInboxManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private CallContext mCallContext;
    private String mIdentifier;
    private MixInboxDaoWrapper mixInboxDaoWrapper;

    public MixInboxManagerImpl(String str) {
        this.mIdentifier = str;
        this.mixInboxDaoWrapper = new MixInboxDaoWrapper(str);
        this.mCallContext = CallContext.obtain(this.mIdentifier);
    }

    @Override // com.taobao.message.ripple.manager.MixInboxManager
    @Nullable
    public MixInbox getMixInbox(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1419906607")) {
            return (MixInbox) iSurgeon.surgeon$dispatch("-1419906607", new Object[]{this, str});
        }
        MixInboxModel mixInboxModel = new MixInboxModel();
        mixInboxModel.setKey(str);
        List<MixInbox> listListParseMixInboxModelToMixInboxDo = MixInboxUtils.listParseMixInboxModelToMixInboxDo(this.mixInboxDaoWrapper.query(mixInboxModel, -1, null, this.mCallContext));
        if (listListParseMixInboxModelToMixInboxDo == null || listListParseMixInboxModelToMixInboxDo.size() <= 0) {
            return null;
        }
        return listListParseMixInboxModelToMixInboxDo.get(0);
    }

    @Override // com.taobao.message.ripple.manager.MixInboxManager
    @Nullable
    public void save(List<MixInbox> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1082251550")) {
            iSurgeon.surgeon$dispatch("1082251550", new Object[]{this, list});
        } else {
            this.mixInboxDaoWrapper.replaceBatch(MixInboxUtils.listParseMixInboxDoToMixInboxModel(list), this.mCallContext);
        }
    }
}
