package androidx.room;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f3301l = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f3303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Map<String, Set<String>> f3304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RoomDatabase f3305d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile o2.f f3308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f3309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f3310i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f3306e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f3307f = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SuppressLint({"RestrictedApi"})
    @VisibleForTesting
    public final g1.b<c, d> f3311j = new g1.b<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @VisibleForTesting
    public final a f3312k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final HashMap<String, Integer> f3302a = new HashMap<>();

    public class a implements Runnable {
        public a() {
        }

        public final HashSet a() {
            HashSet hashSet = new HashSet();
            Cursor cursorQuery = h.this.f3305d.query(new o2.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;", null));
            while (cursorQuery.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(cursorQuery.getInt(0)));
                } catch (Throwable th2) {
                    cursorQuery.close();
                    throw th2;
                }
            }
            cursorQuery.close();
            if (!hashSet.isEmpty()) {
                h.this.f3308g.o();
            }
            return hashSet;
        }

        @Override // java.lang.Runnable
        public final void run() {
            HashSet hashSetA;
            Lock closeLock = h.this.f3305d.getCloseLock();
            closeLock.lock();
            try {
                try {
                    if (h.this.b() && h.this.f3306e.compareAndSet(true, false) && !h.this.f3305d.inTransaction()) {
                        try {
                            o2.b bVarY = h.this.f3305d.getOpenHelper().Y();
                            bVarY.t();
                            try {
                                hashSetA = a();
                                try {
                                    bVarY.e();
                                    bVarY.g();
                                    closeLock.unlock();
                                    h.this.getClass();
                                    if (hashSetA == null || hashSetA.isEmpty()) {
                                        return;
                                    }
                                    synchronized (h.this.f3311j) {
                                        try {
                                            Iterator<Map.Entry<c, d>> it = h.this.f3311j.iterator();
                                            while (true) {
                                                g1.b.e eVar = (g1.b.e) it;
                                                if (eVar.hasNext()) {
                                                    d dVar = (d) ((Map.Entry) eVar.next()).getValue();
                                                    int[] iArr = dVar.f3320a;
                                                    int length = iArr.length;
                                                    Set<String> hashSet = null;
                                                    for (int i10 = 0; i10 < length; i10++) {
                                                        if (hashSetA.contains(Integer.valueOf(iArr[i10]))) {
                                                            if (length == 1) {
                                                                hashSet = dVar.f3323d;
                                                            } else {
                                                                if (hashSet == null) {
                                                                    hashSet = new HashSet<>(length);
                                                                }
                                                                hashSet.add(dVar.f3321b[i10]);
                                                            }
                                                        }
                                                    }
                                                    if (hashSet != null) {
                                                        dVar.f3322c.a(hashSet);
                                                    }
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                    return;
                                } catch (Throwable th3) {
                                    th = th3;
                                    bVarY.g();
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (SQLiteException | IllegalStateException unused) {
                        }
                    }
                    closeLock.unlock();
                    h.this.getClass();
                } catch (Throwable th5) {
                    closeLock.unlock();
                    h.this.getClass();
                    throw th5;
                }
            } catch (SQLiteException | IllegalStateException unused2) {
                hashSetA = null;
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f3314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f3315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f3316c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f3317d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f3318e;

        public b(int i10) {
            long[] jArr = new long[i10];
            this.f3314a = jArr;
            boolean[] zArr = new boolean[i10];
            this.f3315b = zArr;
            this.f3316c = new int[i10];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        @Nullable
        public final int[] a() {
            synchronized (this) {
                try {
                    if (this.f3317d && !this.f3318e) {
                        int length = this.f3314a.length;
                        int i10 = 0;
                        while (true) {
                            int i11 = 1;
                            if (i10 >= length) {
                                this.f3318e = true;
                                this.f3317d = false;
                                return this.f3316c;
                            }
                            boolean z10 = this.f3314a[i10] > 0;
                            boolean[] zArr = this.f3315b;
                            if (z10 != zArr[i10]) {
                                int[] iArr = this.f3316c;
                                if (!z10) {
                                    i11 = 2;
                                }
                                iArr[i10] = i11;
                            } else {
                                this.f3316c[i10] = 0;
                            }
                            zArr[i10] = z10;
                            i10++;
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final boolean b(int... iArr) {
            boolean z10;
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : iArr) {
                        long[] jArr = this.f3314a;
                        long j10 = jArr[i10];
                        jArr[i10] = 1 + j10;
                        if (j10 == 0) {
                            z10 = true;
                            this.f3317d = true;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return z10;
        }

        public final boolean c(int... iArr) {
            boolean z10;
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : iArr) {
                        long[] jArr = this.f3314a;
                        long j10 = jArr[i10];
                        jArr[i10] = j10 - 1;
                        if (j10 == 1) {
                            z10 = true;
                            this.f3317d = true;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return z10;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f3319a;

        public c(@NonNull String[] strArr) {
            this.f3319a = (String[]) Arrays.copyOf(strArr, strArr.length);
        }

        public abstract void a(@NonNull Set<String> set);
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f3320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String[] f3321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f3322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set<String> f3323d;

        public d(c cVar, int[] iArr, String[] strArr) {
            this.f3322c = cVar;
            this.f3320a = iArr;
            this.f3321b = strArr;
            if (iArr.length != 1) {
                this.f3323d = null;
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(strArr[0]);
            this.f3323d = Collections.unmodifiableSet(hashSet);
        }
    }

    public static class e extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h f3324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WeakReference<c> f3325c;

        public e(h hVar, m.c cVar) {
            super(cVar.f3319a);
            this.f3324b = hVar;
            this.f3325c = new WeakReference<>(cVar);
        }

        @Override // androidx.room.h.c
        public final void a(@NonNull Set<String> set) {
            d dVarD;
            c cVar = this.f3325c.get();
            if (cVar != null) {
                cVar.a(set);
                return;
            }
            h hVar = this.f3324b;
            synchronized (hVar.f3311j) {
                dVarD = hVar.f3311j.d(this);
            }
            if (dVarD == null || !hVar.f3309h.c(dVarD.f3320a)) {
                return;
            }
            RoomDatabase roomDatabase = hVar.f3305d;
            if (roomDatabase.isOpen()) {
                hVar.e(roomDatabase.getOpenHelper().Y());
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public h(RoomDatabase roomDatabase, HashMap map, Map map2, String... strArr) {
        this.f3305d = roomDatabase;
        this.f3309h = new b(strArr.length);
        this.f3304c = map2;
        this.f3310i = new g(roomDatabase);
        int length = strArr.length;
        this.f3303b = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.f3302a.put(lowerCase, Integer.valueOf(i10));
            String str2 = (String) map.get(strArr[i10]);
            if (str2 != null) {
                this.f3303b[i10] = str2.toLowerCase(locale);
            } else {
                this.f3303b[i10] = lowerCase;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = str3.toLowerCase(locale2);
            if (this.f3302a.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                HashMap<String, Integer> map3 = this.f3302a;
                map3.put(lowerCase3, map3.get(lowerCase2));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final m a(String[] strArr, boolean z10, Callable callable) {
        String[] strArrC = c(strArr);
        for (String str : strArrC) {
            if (!this.f3302a.containsKey(str.toLowerCase(Locale.US))) {
                throw new IllegalArgumentException("There is no table with name ".concat(str));
            }
        }
        g gVar = this.f3310i;
        return new m(gVar.f3300b, gVar, z10, callable, strArrC);
    }

    public final boolean b() {
        if (!this.f3305d.isOpen()) {
            return false;
        }
        if (!this.f3307f) {
            this.f3305d.getOpenHelper().Y();
        }
        return this.f3307f;
    }

    public final String[] c(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            Map<String, Set<String>> map = this.f3304c;
            if (map.containsKey(lowerCase)) {
                hashSet.addAll(map.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public final void d(o2.b bVar, int i10) {
        bVar.b("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)");
        String str = this.f3303b[i10];
        StringBuilder sb2 = new StringBuilder();
        String[] strArr = f3301l;
        for (int i11 = 0; i11 < 3; i11++) {
            String str2 = strArr[i11];
            sb2.setLength(0);
            sb2.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            sb2.append("`");
            sb2.append("room_table_modification_trigger_");
            com.lazada.msg.ui.component.translationpanel.i.b(sb2, str, "_", str2, "`");
            com.lazada.msg.ui.component.translationpanel.i.b(sb2, " AFTER ", str2, " ON `", str);
            com.lazada.msg.ui.component.translationpanel.i.b(sb2, "` BEGIN UPDATE ", "room_table_modification_log", " SET ", "invalidated");
            com.lazada.msg.ui.component.translationpanel.i.b(sb2, " = 1", " WHERE ", "table_id", " = ");
            sb2.append(i10);
            sb2.append(" AND ");
            sb2.append("invalidated");
            sb2.append(" = 0");
            sb2.append("; END");
            bVar.b(sb2.toString());
        }
    }

    public final void e(o2.b bVar) {
        if (bVar.c0()) {
            return;
        }
        while (true) {
            try {
                Lock closeLock = this.f3305d.getCloseLock();
                closeLock.lock();
                try {
                    int[] iArrA = this.f3309h.a();
                    if (iArrA == null) {
                        closeLock.unlock();
                        return;
                    }
                    int length = iArrA.length;
                    if (bVar.e0()) {
                        bVar.t();
                    } else {
                        bVar.a();
                    }
                    for (int i10 = 0; i10 < length; i10++) {
                        try {
                            int i11 = iArrA[i10];
                            if (i11 == 1) {
                                d(bVar, i10);
                            } else if (i11 == 2) {
                                String str = this.f3303b[i10];
                                StringBuilder sb2 = new StringBuilder();
                                String[] strArr = f3301l;
                                for (int i12 = 0; i12 < 3; i12++) {
                                    String str2 = strArr[i12];
                                    sb2.setLength(0);
                                    sb2.append("DROP TRIGGER IF EXISTS ");
                                    sb2.append("`");
                                    sb2.append("room_table_modification_trigger_");
                                    sb2.append(str);
                                    sb2.append("_");
                                    sb2.append(str2);
                                    sb2.append("`");
                                    bVar.b(sb2.toString());
                                }
                            }
                        } catch (Throwable th2) {
                            bVar.g();
                            throw th2;
                        }
                    }
                    bVar.e();
                    bVar.g();
                    b bVar2 = this.f3309h;
                    synchronized (bVar2) {
                        bVar2.f3318e = false;
                    }
                    closeLock.unlock();
                } catch (Throwable th3) {
                    closeLock.unlock();
                    throw th3;
                }
            } catch (SQLiteException | IllegalStateException unused) {
                return;
            }
        }
    }
}
