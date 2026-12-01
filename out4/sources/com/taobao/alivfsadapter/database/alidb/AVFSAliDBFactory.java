package com.taobao.alivfsadapter.database.alidb;

import com.taobao.alivfsadapter.AVFSDBFactory;
import com.taobao.alivfsadapter.AVFSDataBase;
import com.taobao.alivfsadapter.database.alidatabase.AliDatabaseESImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSAliDBFactory extends AVFSDBFactory {
    @Override // com.taobao.alivfsadapter.AVFSDBFactory
    public AVFSDataBase createDataBase(String str) throws Exception {
        return new AliDatabaseESImpl(str, 1);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBFactory
    public AVFSDataBase createDataBase(String str, int i) throws Exception {
        return new AliDatabaseESImpl(str, i);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBFactory
    public AVFSDataBase createDataBase(String str, String str2) throws Exception {
        return new AliDatabaseESImpl(str, str2, 1);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBFactory
    public AVFSDataBase createDataBase(String str, String str2, int i) throws Exception {
        return new AliDatabaseESImpl(str, str2, i);
    }
}
