package com.taobao.alivfsadapter.database.alidatabase;

import com.ali.alidatabasees.CallableStatement;
import com.ali.alidatabasees.DBConfig;
import com.ali.alidatabasees.Database;
import com.ali.alidatabasees.PreparedStatement;
import com.ali.alidatabasees.Property;
import com.ali.alidatabasees.Result;
import com.ali.alidatabasees.ResultSet;
import com.taobao.alivfsadapter.AVFSDataBase;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AliDatabaseESImpl extends AVFSDataBase {
    private static final String LOG_TAG = "AliDatabaseES";
    private Database database;

    public AliDatabaseESImpl(String str, int i) {
        super(str, i);
        this.database = Database.c(new DBConfig(str));
    }

    @Override // com.taobao.alivfsadapter.AVFSDataBase
    public int close() {
        return 0;
    }

    @Override // com.taobao.alivfsadapter.AVFSDataBase
    public boolean execUpdate(String str) throws Exception {
        CallableStatement callableStatementB;
        Result resultC;
        Database database = this.database;
        if (database == null || (callableStatementB = database.b(str)) == null || (resultC = callableStatementB.c()) == null) {
            return false;
        }
        resultC.a();
        callableStatementB.a();
        return true;
    }

    @Override // com.taobao.alivfsadapter.AVFSDataBase
    public AliDatabaseESCursorImpl execQuery(String str) throws Exception {
        CallableStatement callableStatementB;
        ResultSet resultSetB;
        Database database = this.database;
        if (database == null || (callableStatementB = database.b(str)) == null || (resultSetB = callableStatementB.b()) == null) {
            return null;
        }
        return new AliDatabaseESCursorImpl(callableStatementB, resultSetB);
    }

    public AliDatabaseESImpl(String str, String str2, int i) {
        super(str, str2, i);
        DBConfig dBConfig = new DBConfig(str);
        dBConfig.setProperty(Property.Key, str2);
        this.database = Database.c(dBConfig);
    }

    @Override // com.taobao.alivfsadapter.AVFSDataBase
    public void execUpdate(String str, AVFSDataBase.IExecCallback iExecCallback) {
        Database database = this.database;
        if (database == null) {
            return;
        }
        CallableStatement callableStatementB = database.b(str);
        Result resultC = callableStatementB.c();
        if (resultC != null) {
            resultC.a();
            callableStatementB.a();
        }
        iExecCallback.onExecDone(resultC != null);
    }

    @Override // com.taobao.alivfsadapter.AVFSDataBase
    public AliDatabaseESCursorImpl execQuery(String str, Object[] objArr) throws Exception {
        PreparedStatement preparedStatementD;
        Database database = this.database;
        if (database == null || (preparedStatementD = database.d(str)) == null) {
            return null;
        }
        if (objArr != null && objArr.length != preparedStatementD.d()) {
            throw new RuntimeException("arguments count does not match");
        }
        if (objArr == null) {
            return null;
        }
        int i = 0;
        for (Object obj : objArr) {
            i++;
            if (obj instanceof Integer) {
                preparedStatementD.g(i, ((Integer) obj).intValue());
            } else if (!(obj instanceof Float) && !(obj instanceof Double)) {
                if (obj instanceof String) {
                    preparedStatementD.h(i, (String) obj);
                } else if (obj instanceof byte[]) {
                    preparedStatementD.e(i, (byte[]) obj);
                }
            } else {
                preparedStatementD.f(i, ((Double) obj).doubleValue());
            }
        }
        return new AliDatabaseESCursorImpl(preparedStatementD, preparedStatementD.b());
    }

    @Override // com.taobao.alivfsadapter.AVFSDataBase
    public boolean execUpdate(String str, Object[] objArr) throws Exception {
        PreparedStatement preparedStatementD;
        Database database = this.database;
        if (database != null && (preparedStatementD = database.d(str)) != null) {
            if (objArr != null && objArr.length != preparedStatementD.d()) {
                throw new RuntimeException("arguments count does not match");
            }
            if (objArr != null) {
                int i = 0;
                for (Object obj : objArr) {
                    i++;
                    if (obj instanceof Integer) {
                        preparedStatementD.g(i, ((Integer) obj).intValue());
                    } else if (!(obj instanceof Float) && !(obj instanceof Double)) {
                        if (obj instanceof String) {
                            preparedStatementD.h(i, (String) obj);
                        } else if (obj instanceof byte[]) {
                            preparedStatementD.e(i, (byte[]) obj);
                        }
                    } else {
                        preparedStatementD.f(i, ((Double) obj).doubleValue());
                    }
                }
                Result resultC = preparedStatementD.c();
                if (resultC != null) {
                    resultC.a();
                    preparedStatementD.a();
                }
                if (resultC != null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.taobao.alivfsadapter.AVFSDataBase
    public void execUpdate(String str, Object[] objArr, AVFSDataBase.IExecCallback iExecCallback) {
        try {
            boolean zExecUpdate = execUpdate(str, objArr);
            if (iExecCallback != null) {
                iExecCallback.onExecDone(zExecUpdate);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
