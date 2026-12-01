package com.taobao.message.profile;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.core.BaseContainer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DataSourceManager extends BaseContainer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class SingletonHolder {
        private static DataSourceManager instance = new DataSourceManager();

        private SingletonHolder() {
        }
    }

    public static DataSourceManager getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-204123398") ? (DataSourceManager) iSurgeon.surgeon$dispatch("-204123398", new Object[0]) : (DataSourceManager) SingletonHolder.instance.getLazy();
    }
}
