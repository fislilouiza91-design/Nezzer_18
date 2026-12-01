package com.taobao.alivfsadapter.database.alidatabase;

import com.ali.alidatabasees.ResultSet;
import com.ali.alidatabasees.b;
import com.taobao.alivfsadapter.AVFSDBCursor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AliDatabaseESCursorImpl extends AVFSDBCursor {
    private final ResultSet resultSet;
    private final b statement;

    public AliDatabaseESCursorImpl(b bVar, ResultSet resultSet) {
        this.statement = bVar;
        this.resultSet = resultSet;
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public void close() {
        ResultSet resultSet = this.resultSet;
        if (resultSet != null) {
            resultSet.a();
        }
        b bVar = this.statement;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public byte[] getBytes(int i12) {
        return this.resultSet.b(i12);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public int getColumnCount() {
        return this.resultSet.g();
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public int getColumnIndex(String str) {
        return this.resultSet.d(str);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public String getColumnName(int i12) {
        return this.resultSet.e(i12);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public double getDouble(int i12) {
        return this.resultSet.h(i12);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public int getInt(int i12) {
        return this.resultSet.j(i12);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public long getLong(int i12) {
        return this.resultSet.l(i12);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public String getString(int i12) {
        return this.resultSet.n(i12);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public int getType(int i12) {
        return this.resultSet.f(i12);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public boolean next() {
        return this.resultSet.p();
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public byte[] getBytes(String str) {
        return this.resultSet.c(str);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public double getDouble(String str) {
        return this.resultSet.i(str);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public int getInt(String str) {
        return this.resultSet.k(str);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public long getLong(String str) {
        return this.resultSet.m(str);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public String getString(String str) {
        return this.resultSet.o(str);
    }

    @Override // com.taobao.alivfsadapter.AVFSDBCursor
    public int getType(String str) {
        ResultSet resultSet = this.resultSet;
        return resultSet.f(resultSet.d(str));
    }
}
