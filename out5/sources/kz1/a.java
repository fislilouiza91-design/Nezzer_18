package kz1;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface a {
    void a();

    void b(String str) throws SQLException;

    void e();

    void g();

    e j(String str);

    SQLiteDatabase k();

    void l(String str, Object[] objArr) throws SQLException;

    boolean m();

    Cursor n(String str, String[] strArr);
}
