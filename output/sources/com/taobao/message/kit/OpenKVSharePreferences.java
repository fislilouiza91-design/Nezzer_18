package com.taobao.message.kit;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.provider.KVStoreProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class OpenKVSharePreferences implements KVStoreProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.kit.provider.KVStoreProvider
    public boolean addStringKV(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "921074657") ? ((Boolean) iSurgeon.surgeon$dispatch("921074657", new Object[]{this, str, str2})).booleanValue() : OpenKVStore.addStringKV(str, str2);
    }

    @Override // com.taobao.message.kit.provider.KVStoreProvider
    public void addStringKVByApply(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1880005474")) {
            iSurgeon.surgeon$dispatch("-1880005474", new Object[]{this, str, str2});
        } else {
            OpenKVStore.addStringKVByApply(str, str2);
        }
    }

    @Override // com.taobao.message.kit.provider.KVStoreProvider
    public String getStringKV(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1779643938") ? (String) iSurgeon.surgeon$dispatch("1779643938", new Object[]{this, str}) : OpenKVStore.getStringKV(str);
    }
}
