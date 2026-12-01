package com.taobao.message.ripple.listener;

import android.database.sqlite.SQLiteDatabase;
import java.util.Map;
import org.greenrobot.greendao.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface RippleDatabaseChangeListener {
    void daoSessionPlugin(Map<String, c> map, SQLiteDatabase sQLiteDatabase);

    void onChange(SQLiteDatabase sQLiteDatabase, int i12, int i13, boolean z12);

    void onCreate(SQLiteDatabase sQLiteDatabase);

    void onDrop(SQLiteDatabase sQLiteDatabase, int i12, int i13);
}
