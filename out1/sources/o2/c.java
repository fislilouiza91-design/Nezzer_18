package o2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.Closeable;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface c extends Closeable {

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14958a;

        public a(int i10) {
            this.f14958a = i10;
        }

        public static void a(String str) {
            if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
                return;
            }
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception unused) {
            }
        }

        public abstract void b(@NonNull p2.a aVar);

        public abstract void c(@NonNull p2.a aVar, int i10, int i11);

        public abstract void d(@NonNull p2.a aVar);

        public abstract void e(@NonNull p2.a aVar, int i10, int i11);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final Context f14959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f14960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final a f14961c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f14962d;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Context f14963a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f14964b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public a f14965c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f14966d;

            @NonNull
            public final b a() {
                if (this.f14965c == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                Context context = this.f14963a;
                if (context == null) {
                    throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
                }
                if (this.f14966d && TextUtils.isEmpty(this.f14964b)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(context, this.f14964b, this.f14965c, this.f14966d);
            }
        }

        public b(@NonNull Context context, @Nullable String str, @NonNull a aVar, boolean z10) {
            this.f14959a = context;
            this.f14960b = str;
            this.f14961c = aVar;
            this.f14962d = z10;
        }

        @NonNull
        public static a a(@NonNull Context context) {
            a aVar = new a();
            aVar.f14963a = context;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: o2.c$c, reason: collision with other inner class name */
    public interface InterfaceC0169c {
        @NonNull
        c create(@NonNull b bVar);
    }

    o2.b Y();

    @RequiresApi(api = 16)
    void setWriteAheadLoggingEnabled(boolean z10);
}
