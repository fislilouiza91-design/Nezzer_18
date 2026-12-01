package com.taobao.alivfsadapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class AVFSDBCursor {
    public abstract void close();

    public abstract byte[] getBytes(int i12);

    public abstract byte[] getBytes(String str);

    public abstract int getColumnCount();

    public abstract int getColumnIndex(String str);

    public abstract String getColumnName(int i12);

    public abstract double getDouble(int i12);

    public abstract double getDouble(String str);

    public abstract int getInt(int i12);

    public abstract int getInt(String str);

    public abstract long getLong(int i12);

    public abstract long getLong(String str);

    public abstract String getString(int i12);

    public abstract String getString(String str);

    public abstract int getType(int i12);

    public abstract int getType(String str);

    public abstract boolean next();
}
