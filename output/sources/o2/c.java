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
        public final int f63644a;

        public a(int i12) {
            this.f63644a = i12;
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

        public abstract void c(@NonNull p2.a aVar, int i12, int i13);

        public abstract void d(@NonNull p2.a aVar);

        public abstract void e(@NonNull p2.a aVar, int i12, int i13);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final Context f63645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f63646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final a f63647c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f63648d;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Context f63649a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f63650b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public a f63651c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f63652d;

            @NonNull
            public final b a() {
                if (this.f63651c == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                Context context = this.f63649a;
                if (context == null) {
                    throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
                }
                if (this.f63652d && TextUtils.isEmpty(this.f63650b)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(context, this.f63650b, this.f63651c, this.f63652d);
            }
        }

        public b(@NonNull Context context, @Nullable String str, @NonNull a aVar, boolean z12) {
            this.f63645a = context;
            this.f63646b = str;
            this.f63647c = aVar;
            this.f63648d = z12;
        }

        @NonNull
        public static a a(@NonNull Context context) {
            a aVar = new a();
            aVar.f63649a = context;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: o2.c$c, reason: collision with other inner class name */
    public interface InterfaceC0808c {
        @NonNull
        c create(@NonNull b bVar);
    }

    o2.b Y();

    @RequiresApi(api = 16)
    void setWriteAheadLoggingEnabled(boolean z12);
}
