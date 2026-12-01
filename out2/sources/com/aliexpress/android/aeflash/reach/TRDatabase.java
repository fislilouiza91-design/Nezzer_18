package com.aliexpress.android.aeflash.reach;

import android.app.Application;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import com.aliexpress.android.aeflash.utils.e;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@TypeConverters({Converters.class})
@Database(entities = {TRRule.class, TRRuleConsumedTime.class}, exportSchema = false, version = 4)
public abstract class TRDatabase extends RoomDatabase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static volatile TRDatabase INSTANCE;

    @Nullable
    public static TRDatabase getInstance() {
        Application applicationD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177492841")) {
            return (TRDatabase) iSurgeon.surgeon$dispatch("1177492841", new Object[0]);
        }
        if (INSTANCE == null) {
            synchronized (TRDatabase.class) {
                if (INSTANCE == null && (applicationD = AESreFlash.f.a().d()) != null) {
                    try {
                        RoomDatabase.a aVarA = i.a(applicationD, TRDatabase.class, "tech_reach.db");
                        aVarA.j = false;
                        aVarA.k = true;
                        INSTANCE = (TRDatabase) aVarA.b();
                    } catch (Exception e) {
                        e.a.b("TRRuleDB:", "onCreate Error", e);
                    }
                }
            }
        }
        return INSTANCE;
    }

    public abstract TRRuleConsumedTimeDAO consumedTimeDAO();

    public abstract TRRuleDAO trRuleDAO();
}
