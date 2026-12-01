package com.ali.alidatabasees;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DBConfig implements Serializable {
    private String dbName;
    private a dbOpenCallback;
    private String journalMode;
    private String key;
    private int maxConnectionsCount;
    private String path;
    private SQLTrace sqlTrace;
    private int userVersion;

    public DBConfig(String str) {
        this.path = str;
        String[] strArrSplit = str.split(File.pathSeparator);
        if (strArrSplit.length > 0) {
            this.dbName = strArrSplit[strArrSplit.length - 1];
        } else {
            this.dbName = CodeInputView.EMPTY_TEXT;
        }
    }

    public String getDbName() {
        return this.dbName;
    }

    public a getDbOpenCallback() {
        return null;
    }

    public String getJournalMode() {
        return this.journalMode;
    }

    public String getKey() {
        return this.key;
    }

    public int getMaxConnectionsCount() {
        return this.maxConnectionsCount;
    }

    public String getPath() {
        return this.path;
    }

    public SQLTrace getSqlTrace() {
        return this.sqlTrace;
    }

    public int getUserVersion() {
        return this.userVersion;
    }

    public void onDatabaseOpenedCallback(long j10, int i10, int i11) {
    }

    public void setDbOpenCallback(a aVar) {
    }

    public void setJournalMode(String str) {
        this.journalMode = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setMaxConnectionsCount(int i10) {
        this.maxConnectionsCount = i10;
    }

    public void setProperty(Property property, String str) {
        if (property == Property.Key) {
            this.key = str;
        } else if (property == Property.UserVersion) {
            this.userVersion = Integer.valueOf(str).intValue();
        } else if (property == Property.JournalMode) {
            this.journalMode = str;
        }
    }

    public void setSqlTrace(SQLTrace sQLTrace) {
        this.sqlTrace = sQLTrace;
    }

    public void setUserVersion(int i10) {
        this.userVersion = i10;
    }

    public DBConfig(String str, String str2) {
        this.path = str;
        this.dbName = str2;
    }
}
