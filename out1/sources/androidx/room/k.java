package androidx.room;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class k extends o2.c.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public c f3326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final a f3327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final String f3328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final String f3329e;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f3330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f3331b;

        public b(boolean z10, @Nullable String str) {
            this.f3330a = z10;
            this.f3331b = str;
        }
    }

    public k(@NonNull c cVar, @NonNull a aVar, @NonNull String str, @NonNull String str2) {
        super(aVar.version);
        this.f3326b = cVar;
        this.f3327c = aVar;
        this.f3328d = str;
        this.f3329e = str2;
    }

    @Override // o2.c.a
    public final void b(p2.a aVar) {
        Cursor cursorQuery = aVar.query("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (cursorQuery.moveToFirst() && cursorQuery.getInt(0) == 0) {
                z10 = true;
            }
            cursorQuery.close();
            a aVar2 = this.f3327c;
            aVar2.createAllTables(aVar);
            if (!z10) {
                b bVarOnValidateSchema = aVar2.onValidateSchema(aVar);
                if (!bVarOnValidateSchema.f3330a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarOnValidateSchema.f3331b);
                }
            }
            f(aVar);
            aVar2.onCreate(aVar);
        } catch (Throwable th2) {
            cursorQuery.close();
            throw th2;
        }
    }

    @Override // o2.c.a
    public final void c(p2.a aVar, int i10, int i11) {
        e(aVar, i10, i11);
    }

    @Override // o2.c.a
    public final void d(p2.a aVar) {
        Cursor cursorQuery = aVar.query("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z10 = cursorQuery.moveToFirst() && cursorQuery.getInt(0) != 0;
            cursorQuery.close();
            a aVar2 = this.f3327c;
            if (z10) {
                Cursor cursorL = aVar.l(new o2.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1", null));
                try {
                    String string = cursorL.moveToFirst() ? cursorL.getString(0) : null;
                    cursorL.close();
                    if (!this.f3328d.equals(string) && !this.f3329e.equals(string)) {
                        throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
                    }
                } catch (Throwable th2) {
                    cursorL.close();
                    throw th2;
                }
            } else {
                b bVarOnValidateSchema = aVar2.onValidateSchema(aVar);
                if (!bVarOnValidateSchema.f3330a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarOnValidateSchema.f3331b);
                }
                aVar2.onPostMigrate(aVar);
                f(aVar);
            }
            aVar2.onOpen(aVar);
            this.f3326b = null;
        } catch (Throwable th3) {
            cursorQuery.close();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0025  */
    /* JADX WARN: Code duplicated, block: B:19:0x0034 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:64:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:? A[LOOP:1: B:12:0x001e->B:70:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0055 A[SYNTHETIC] */
    @Override // o2.c.a
    public final void e(p2.a aVar, int i10, int i11) {
        List list;
        TreeMap<Integer, m2.b> treeMap;
        Set<Integer> setKeySet;
        Iterator<Integer> it;
        boolean z10;
        int iIntValue;
        c cVar = this.f3326b;
        a aVar2 = this.f3327c;
        if (cVar != null) {
            RoomDatabase.c cVar2 = cVar.f3289d;
            cVar2.getClass();
            if (i10 == i11) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean z11 = i11 > i10;
                ArrayList arrayList = new ArrayList();
                int i12 = i10;
                while (true) {
                    if (z11) {
                        if (i12 < i11) {
                            treeMap = cVar2.f3285a.get(Integer.valueOf(i12));
                            if (treeMap != null) {
                                if (z11) {
                                    setKeySet = treeMap.descendingKeySet();
                                } else {
                                    setKeySet = treeMap.keySet();
                                }
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z10 = false;
                                        break;
                                    }
                                    Integer next = it.next();
                                    iIntValue = next.intValue();
                                    if (!z11) {
                                        if (iIntValue >= i11 && iIntValue < i12) {
                                            arrayList.add(treeMap.get(next));
                                            i12 = iIntValue;
                                            z10 = true;
                                            break;
                                            break;
                                        }
                                    } else if (iIntValue <= i11 && iIntValue > i12) {
                                        arrayList.add(treeMap.get(next));
                                        i12 = iIntValue;
                                        z10 = true;
                                        break;
                                    }
                                }
                                if (!z10) {
                                }
                            }
                            list = null;
                        } else {
                            list = arrayList;
                        }
                    } else if (i12 > i11) {
                        treeMap = cVar2.f3285a.get(Integer.valueOf(i12));
                        if (treeMap != null) {
                            if (z11) {
                                setKeySet = treeMap.descendingKeySet();
                            } else {
                                setKeySet = treeMap.keySet();
                            }
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z10 = false;
                                    break;
                                    break;
                                }
                                Integer next2 = it.next();
                                iIntValue = next2.intValue();
                                if (!z11) {
                                    if (iIntValue <= i11) {
                                        continue;
                                    }
                                } else if (iIntValue >= i11) {
                                    continue;
                                }
                            }
                            if (!z10) {
                            }
                        }
                        list = null;
                    } else {
                        list = arrayList;
                    }
                }
            }
            if (list != null) {
                aVar2.onPreMigrate(aVar);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ((m2.b) it2.next()).migrate(aVar);
                }
                b bVarOnValidateSchema = aVar2.onValidateSchema(aVar);
                if (bVarOnValidateSchema.f3330a) {
                    aVar2.onPostMigrate(aVar);
                    f(aVar);
                    return;
                } else {
                    throw new IllegalStateException("Migration didn't properly handle: " + bVarOnValidateSchema.f3331b);
                }
            }
        }
        c cVar3 = this.f3326b;
        if (cVar3 != null) {
            if (!((i10 <= i11 || !cVar3.f3298m) && cVar3.f3297l)) {
                aVar2.dropAllTables(aVar);
                aVar2.createAllTables(aVar);
                return;
            }
        }
        throw new IllegalStateException(j.d(i10, "A migration from ", i11, " to ", " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."));
    }

    public final void f(p2.a aVar) {
        aVar.b("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        aVar.b("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + this.f3328d + "')");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static abstract class a {
        public final int version;

        public a(int i10) {
            this.version = i10;
        }

        public abstract void createAllTables(o2.b bVar);

        public abstract void dropAllTables(o2.b bVar);

        public abstract void onCreate(o2.b bVar);

        public abstract void onOpen(o2.b bVar);

        @NonNull
        public b onValidateSchema(@NonNull o2.b bVar) {
            validateMigration(bVar);
            return new b(true, null);
        }

        @Deprecated
        public void validateMigration(o2.b bVar) {
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }

        public void onPostMigrate(o2.b bVar) {
        }

        public void onPreMigrate(o2.b bVar) {
        }
    }
}
