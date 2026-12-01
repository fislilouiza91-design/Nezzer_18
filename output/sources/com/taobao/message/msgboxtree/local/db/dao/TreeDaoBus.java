package com.taobao.message.msgboxtree.local.db.dao;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.core.BaseContainer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TreeDaoBus extends BaseContainer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class SingletonHolder {
        private static TreeDaoBus instance = new TreeDaoBus();

        private SingletonHolder() {
        }
    }

    public static TreeDaoBus getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-121797941") ? (TreeDaoBus) iSurgeon.surgeon$dispatch("-121797941", new Object[0]) : (TreeDaoBus) SingletonHolder.instance.getLazy();
    }
}
