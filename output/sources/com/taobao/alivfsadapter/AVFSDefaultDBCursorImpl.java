package com.taobao.alivfsadapter;

import android.database.Cursor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSDefaultDBCursorImpl extends AVFSDBCursor {
    public Cursor mCursor;

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public void close() {
        this.mCursor.close();
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public byte[] getBytes(int i12) {
        return this.mCursor.getBlob(i12);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public int getColumnCount() {
        return this.mCursor.getColumnCount();
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public int getColumnIndex(String str) {
        return this.mCursor.getColumnIndex(str);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public String getColumnName(int i12) {
        return this.mCursor.getColumnName(i12);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public double getDouble(int i12) {
        return this.mCursor.getDouble(i12);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public int getInt(int i12) {
        return this.mCursor.getInt(i12);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public long getLong(int i12) {
        return this.mCursor.getLong(i12);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public String getString(int i12) {
        return this.mCursor.getString(i12);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public int getType(int i12) {
        return this.mCursor.getType(i12);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public boolean next() {
        return this.mCursor.moveToNext();
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public byte[] getBytes(String str) {
        Cursor cursor = this.mCursor;
        return cursor.getBlob(cursor.getColumnIndex(str));
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public double getDouble(String str) {
        Cursor cursor = this.mCursor;
        return cursor.getDouble(cursor.getColumnIndex(str));
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public int getInt(String str) {
        Cursor cursor = this.mCursor;
        return cursor.getInt(cursor.getColumnIndex(str));
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public long getLong(String str) {
        Cursor cursor = this.mCursor;
        return cursor.getLong(cursor.getColumnIndex(str));
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public String getString(String str) {
        Cursor cursor = this.mCursor;
        return cursor.getString(cursor.getColumnIndex(str));
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public int getType(String str) {
        Cursor cursor = this.mCursor;
        return cursor.getType(cursor.getColumnIndex(str));
    }
}
