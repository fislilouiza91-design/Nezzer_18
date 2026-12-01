package com.ali.alidatabasees;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class SQLTrace implements Serializable {
    protected final String dbName;

    public SQLTrace(String str) {
        this.dbName = str;
    }

    public abstract void onDBError(String str, int i10, String str2);

    public abstract void onSQLFail(String str, int i10, String str2, int i11);

    public abstract void onSQLSuccess(String str, int i10);
}
