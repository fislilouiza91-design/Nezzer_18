package com.taobao.alivfsadapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSDefaultDBFactory extends AVFSDBFactory {
    @Override // com.taobao.alivfsadapter.AVFSDBFactory
    public AVFSDataBase createDataBase(String str) throws Exception {
        return new AVFSDefaultDataBaseImpl(str, 1);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBFactory
    public AVFSDataBase createDataBase(String str, int i) throws Exception {
        return new AVFSDefaultDataBaseImpl(str, i);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBFactory
    public AVFSDataBase createDataBase(String str, String str2) throws Exception {
        return new AVFSDefaultDataBaseImpl(str, str2, 1);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBFactory
    public AVFSDataBase createDataBase(String str, String str2, int i) throws Exception {
        return new AVFSDefaultDataBaseImpl(str, str2, i);
    }
}
