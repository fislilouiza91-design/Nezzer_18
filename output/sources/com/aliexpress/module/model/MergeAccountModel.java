package com.aliexpress.module.model;

import androidx.databinding.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.conversationlist.model.ConversationViewModel;
import com.lazada.msg.ui.model.TypeData;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MergeAccountModel implements TypeData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final k<ConversationViewModel> mergeAccounts;

    public MergeAccountModel(k<ConversationViewModel> kVar) {
        this.mergeAccounts = kVar;
    }

    @Override // com.lazada.msg.ui.model.TypeData
    public int getDataType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1117102843")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1117102843", new Object[]{this})).intValue();
        }
        return 2;
    }
}
