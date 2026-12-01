package zf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpresshd.data.db.AgooMessageDatabase;
import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1277851712")) {
            iSurgeon.surgeon$dispatch("-1277851712", new Object[]{Long.valueOf(j10)});
            return;
        }
        try {
            AgooMessageDatabase.a().b().d(j10);
        } catch (Throwable th2) {
            th2.printStackTrace();
            rg.a.a("delete", th2);
        }
    }

    @Nullable
    public static AgooPushMessage b(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1254320648")) {
            return (AgooPushMessage) iSurgeon.surgeon$dispatch("1254320648", new Object[]{Long.valueOf(j10)});
        }
        try {
            return AgooMessageDatabase.a().b().c(j10);
        } catch (Throwable th2) {
            th2.printStackTrace();
            rg.a.a("query", th2);
            return null;
        }
    }

    public static void c(@NonNull AgooPushMessage agooPushMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "578113669")) {
            iSurgeon.surgeon$dispatch("578113669", new Object[]{agooPushMessage});
            return;
        }
        try {
            AgooMessageDatabase.a().b().e(agooPushMessage);
        } catch (Throwable th2) {
            th2.printStackTrace();
            rg.a.a("insert", th2);
        }
    }

    public static void d(@NonNull AgooPushMessage agooPushMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "176464121")) {
            iSurgeon.surgeon$dispatch("176464121", new Object[]{agooPushMessage});
            return;
        }
        try {
            AgooMessageDatabase.a().b().b(agooPushMessage);
        } catch (Throwable th2) {
            th2.printStackTrace();
            rg.a.a("update", th2);
        }
    }

    public static void e(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310958047")) {
            iSurgeon.surgeon$dispatch("1310958047", new Object[]{str, Integer.valueOf(i10)});
            return;
        }
        try {
            AgooMessageDatabase.a().b().a(i10, str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            rg.a.a("update_status", th2);
        }
    }

    public static void f(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "44434438")) {
            iSurgeon.surgeon$dispatch("44434438", new Object[]{str, Integer.valueOf(i10)});
            return;
        }
        try {
            AgooMessageDatabase.a().b().f(i10, str);
        } catch (Throwable th2) {
            th2.printStackTrace();
            rg.a.a("update_notify_id", th2);
        }
    }
}
