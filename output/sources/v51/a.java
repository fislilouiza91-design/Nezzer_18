package v51;

import android.app.Application;
import android.database.sqlite.SQLiteDatabase;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static c a(Application application, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1001172031")) {
            return (c) iSurgeon.surgeon$dispatch("1001172031", new Object[]{application, str});
        }
        d dVar = new d();
        dVar.f71241a = null;
        d.a aVar = new d.a(application, "appdata.db", null, 1);
        aVar.f71242a = "dblock";
        aVar.f71243b = str;
        try {
            SQLiteDatabase writableDatabase = aVar.getWritableDatabase();
            aVar.onCreate(aVar.getWritableDatabase());
            writableDatabase.close();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        dVar.f71241a = aVar;
        return dVar;
    }
}
