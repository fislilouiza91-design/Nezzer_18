package com.alibaba.aliexpresshd.data.db;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.i;
import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import o2.b;
import ph.e;
import zf.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@TypeConverters({l.class})
@Database(entities = {AgooPushMessage.class}, version = 1)
public abstract class AgooMessageDatabase extends RoomDatabase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final AgooMessageDatabase f8137a;

        /* JADX INFO: renamed from: com.alibaba.aliexpresshd.data.db.AgooMessageDatabase$a$a, reason: collision with other inner class name */
        public static final class C0071a extends RoomDatabase.b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // androidx.room.RoomDatabase.b
            public final void onCreate(@NonNull b bVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "777775766")) {
                    iSurgeon.surgeon$dispatch("777775766", new Object[]{this, bVar});
                } else {
                    super.onCreate(bVar);
                    e.f(CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT);
                }
            }

            @Override // androidx.room.RoomDatabase.b
            public final void onOpen(@NonNull b bVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1738190856")) {
                    iSurgeon.surgeon$dispatch("1738190856", new Object[]{this, bVar});
                } else {
                    super.onOpen(bVar);
                }
            }
        }

        static {
            RoomDatabase.a aVarA = i.a(com.aidc.immortal.a.f6247a, AgooMessageDatabase.class, "recall-agoo-push-message.db");
            aVarA.f3281j = false;
            aVarA.f3282k = true;
            C0071a c0071a = new C0071a();
            if (aVarA.f3275d == null) {
                aVarA.f3275d = new ArrayList<>();
            }
            aVarA.f3275d.add(c0071a);
            f8137a = (AgooMessageDatabase) aVarA.b();
        }
    }

    public static AgooMessageDatabase a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1678879125") ? (AgooMessageDatabase) iSurgeon.surgeon$dispatch("-1678879125", new Object[0]) : a.f8137a;
    }

    public abstract zf.a b();
}
