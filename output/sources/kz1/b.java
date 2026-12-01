package kz1;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b extends SQLiteOpenHelper {
    private final Context context;
    private boolean loadSQLCipherNativeLibs;
    private final String name;
    private final int version;

    public b(Context context, String str, int i12) {
        this(context, str, null, i12);
    }

    public a getReadableDb() {
        return wrap(getReadableDatabase());
    }

    public a getWritableDb() {
        return wrap(getWritableDatabase());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        onCreate(wrap(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        onOpen(wrap(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i12, int i13) {
        onUpgrade(wrap(sQLiteDatabase), i12, i13);
    }

    public void setLoadSQLCipherNativeLibs(boolean z12) {
        this.loadSQLCipherNativeLibs = z12;
    }

    public a wrap(SQLiteDatabase sQLiteDatabase) {
        return new d(sQLiteDatabase);
    }

    public b(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i12) {
        super(context, str, cursorFactory, i12);
        this.loadSQLCipherNativeLibs = true;
        this.context = context;
        this.name = str;
        this.version = i12;
    }

    public void onCreate(a aVar) {
    }

    public void onOpen(a aVar) {
    }

    public void onUpgrade(a aVar, int i12, int i13) {
    }

    public b(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i12, DatabaseErrorHandler databaseErrorHandler) {
        super(context, str, cursorFactory, i12, databaseErrorHandler);
        this.loadSQLCipherNativeLibs = true;
        this.context = context;
        this.name = str;
        this.version = i12;
    }
}
