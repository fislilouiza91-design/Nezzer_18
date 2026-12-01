package com.aliexpress.module.imsdk.init;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.provider.LoginProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DefaultLoginAdapter implements LoginProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.kit.provider.LoginProvider
    public boolean checkSessionValid(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557732378")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1557732378", new Object[]{this, str})).booleanValue();
        }
        return false;
    }

    @Override // com.taobao.message.kit.provider.LoginProvider
    public int getAccountType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1236931932")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1236931932", new Object[]{this, str})).intValue();
        }
        return 11;
    }

    @Override // com.taobao.message.kit.provider.LoginProvider
    public String getIdentifier() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1425524667") ? (String) iSurgeon.surgeon$dispatch("-1425524667", new Object[]{this}) : mr0.a.c();
    }

    @Override // com.taobao.message.kit.provider.LoginProvider
    public String getMasterUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1578863718")) {
            return (String) iSurgeon.surgeon$dispatch("-1578863718", new Object[]{this, str});
        }
        return null;
    }

    @Override // com.taobao.message.kit.provider.LoginProvider
    public String getNick(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "980814965") ? (String) iSurgeon.surgeon$dispatch("980814965", new Object[]{this, str}) : str;
    }

    @Override // com.taobao.message.kit.provider.LoginProvider
    public String getSellerId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "717631564")) {
            return (String) iSurgeon.surgeon$dispatch("717631564", new Object[]{this, str});
        }
        return null;
    }

    @Override // com.taobao.message.kit.provider.LoginProvider
    public String getUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1570377512") ? (String) iSurgeon.surgeon$dispatch("-1570377512", new Object[]{this, str}) : mr0.a.c();
    }

    @Override // com.taobao.message.kit.provider.LoginProvider
    public boolean isLogin(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-478731575") ? ((Boolean) iSurgeon.surgeon$dispatch("-478731575", new Object[]{this, str})).booleanValue() : mr0.a.e(str);
    }

    @Override // com.taobao.message.kit.provider.LoginProvider
    public void login(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1518829891")) {
            iSurgeon.surgeon$dispatch("1518829891", new Object[]{this, Boolean.valueOf(z12)});
        }
    }
}
