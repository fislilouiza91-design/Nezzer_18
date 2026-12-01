package th1;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f69315c = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f69316d = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List<a> f69317e = Arrays.asList(new p(), new q(), new r(), new s(), new t());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f69319b;

    public interface a {
        void a(SQLiteDatabase sQLiteDatabase);
    }

    @Inject
    public u(Context context, @Named("SQLITE_DB_NAME") String str, @Named("SCHEMA_VERSION") int i12) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i12);
        this.f69319b = false;
        this.f69318a = i12;
    }

    public static void f(SQLiteDatabase sQLiteDatabase, int i12, int i13) {
        List<a> list = f69317e;
        if (i13 <= list.size()) {
            while (i12 < i13) {
                list.get(i12).a(sQLiteDatabase);
                i12++;
            }
        } else {
            StringBuilder sbB = androidx.recyclerview.widget.b.b(i12, "Migration from ", i13, " to ", " was requested, but cannot be performed. Only ");
            sbB.append(list.size());
            sbB.append(" migrations are provided");
            throw new IllegalArgumentException(sbB.toString());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f69319b = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (!this.f69319b) {
            onConfigure(sQLiteDatabase);
        }
        f(sQLiteDatabase, 0, this.f69318a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i12, int i13) {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        if (!this.f69319b) {
            onConfigure(sQLiteDatabase);
        }
        f(sQLiteDatabase, 0, i13);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (this.f69319b) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i12, int i13) {
        if (!this.f69319b) {
            onConfigure(sQLiteDatabase);
        }
        f(sQLiteDatabase, i12, i13);
    }
}
