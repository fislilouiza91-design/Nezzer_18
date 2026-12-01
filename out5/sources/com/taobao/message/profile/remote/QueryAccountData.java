package com.taobao.message.profile.remote;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.profile.datasource.dataobject.Account;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class QueryAccountData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<Account> result;

    public List<Account> getResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-994705732") ? (List) iSurgeon.surgeon$dispatch("-994705732", new Object[]{this}) : this.result;
    }

    public void setResult(List<Account> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158316656")) {
            iSurgeon.surgeon$dispatch("-158316656", new Object[]{this, list});
        } else {
            this.result = list;
        }
    }
}
