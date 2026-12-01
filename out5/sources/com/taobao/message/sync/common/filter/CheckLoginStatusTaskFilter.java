package com.taobao.message.sync.common.filter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.util.Login;
import com.taobao.message.sync.common.TaskFilter;
import com.taobao.message.sync.common.filter.LoginDataProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CheckLoginStatusTaskFilter<E extends LoginDataProvider> implements TaskFilter<E> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.sync.common.TaskFilter
    public boolean filter(E e) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1767851171")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1767851171", new Object[]{this, e})).booleanValue();
        }
        return !Login.isLogin(ConfigManager.getInstance().getLoginAdapter() != null ? ConfigManager.getInstance().getLoginAdapter().getIdentifier() : "");
    }
}
