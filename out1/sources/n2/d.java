package n2;

import android.database.Cursor;
import android.taobao.windvane.jsbridge.WVPluginManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.credentials.d1;
import androidx.room.ColumnInfo;
import androidx.room.Index;
import aq0.a0;
import com.ahe.android.hybridengine.expression.parser.AHEArraySortDataParser;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, a> f14800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<b> f14801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Set<C0165d> f14802d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f14804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @ColumnInfo.SQLiteTypeAffinity
        public final int f14805c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f14806d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f14807e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f14808f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f14809g;

        @Deprecated
        public a(String str, int i10, String str2, boolean z10) {
            this(str, str2, z10, i10, null, 0);
        }

        public static boolean a(@NonNull String str, @Nullable String str2) {
            if (str2 == null) {
                return false;
            }
            if (str.equals(str2)) {
                return true;
            }
            if (str.length() != 0) {
                int i10 = 0;
                for (int i11 = 0; i11 < str.length(); i11++) {
                    char cCharAt = str.charAt(i11);
                    if (i11 != 0 || cCharAt == '(') {
                        if (cCharAt == '(') {
                            i10++;
                        } else if (cCharAt != ')' || (i10 = i10 - 1) != 0 || i11 == str.length() - 1) {
                        }
                    }
                }
                if (i10 == 0) {
                    return str.substring(1, str.length() - 1).trim().equals(str2);
                }
            }
            return false;
        }

        public final boolean equals(Object obj) {
            if (this != obj) {
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                if (this.f14807e != aVar.f14807e) {
                    return false;
                }
                if (!this.f14803a.equals(aVar.f14803a) || this.f14806d != aVar.f14806d) {
                    return false;
                }
                String str = this.f14808f;
                int i10 = this.f14809g;
                int i11 = aVar.f14809g;
                String str2 = aVar.f14808f;
                if (i10 == 1 && i11 == 2 && str != null && !a(str, str2)) {
                    return false;
                }
                if (i10 == 2 && i11 == 1 && str2 != null && !a(str2, str)) {
                    return false;
                }
                if (i10 != 0 && i10 == i11) {
                    if (str != null) {
                        if (!a(str, str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                }
                if (this.f14805c != aVar.f14805c) {
                    return false;
                }
            }
            return true;
        }

        public final int hashCode() {
            return (((((this.f14803a.hashCode() * 31) + this.f14805c) * 31) + (this.f14806d ? 1231 : 1237)) * 31) + this.f14807e;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Column{name='");
            sb2.append(this.f14803a);
            sb2.append("', type='");
            sb2.append(this.f14804b);
            sb2.append("', affinity='");
            sb2.append(this.f14805c);
            sb2.append("', notNull=");
            sb2.append(this.f14806d);
            sb2.append(", primaryKeyPosition=");
            sb2.append(this.f14807e);
            sb2.append(", defaultValue='");
            return a0.b(sb2, this.f14808f, "'}");
        }

        public a(String str, String str2, boolean z10, int i10, String str3, int i11) {
            this.f14803a = str;
            this.f14804b = str2;
            this.f14806d = z10;
            this.f14807e = i10;
            int i12 = 5;
            if (str2 != null) {
                String upperCase = str2.toUpperCase(Locale.US);
                if (upperCase.contains("INT")) {
                    i12 = 3;
                } else if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                    i12 = 2;
                } else if (!upperCase.contains("BLOB")) {
                    i12 = (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
                }
            }
            this.f14805c = i12;
            this.f14808f = str3;
            this.f14809g = i11;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final String f14810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final String f14811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final String f14812c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NonNull
        public final List<String> f14813d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NonNull
        public final List<String> f14814e;

        public b(@NonNull String str, @NonNull String str2, @NonNull List list, @NonNull String str3, @NonNull List list2) {
            this.f14810a = str;
            this.f14811b = str2;
            this.f14812c = str3;
            this.f14813d = Collections.unmodifiableList(list);
            this.f14814e = Collections.unmodifiableList(list2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f14810a.equals(bVar.f14810a) && this.f14811b.equals(bVar.f14811b) && this.f14812c.equals(bVar.f14812c) && this.f14813d.equals(bVar.f14813d)) {
                return this.f14814e.equals(bVar.f14814e);
            }
            return false;
        }

        public final int hashCode() {
            return this.f14814e.hashCode() + ((this.f14813d.hashCode() + d1.a(d1.a(this.f14810a.hashCode() * 31, 31, this.f14811b), 31, this.f14812c)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ForeignKey{referenceTable='");
            sb2.append(this.f14810a);
            sb2.append("', onDelete='");
            sb2.append(this.f14811b);
            sb2.append("', onUpdate='");
            sb2.append(this.f14812c);
            sb2.append("', columnNames=");
            sb2.append(this.f14813d);
            sb2.append(", referenceColumnNames=");
            return d20.c.a(sb2, this.f14814e, '}');
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f14816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f14817c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f14818d;

        public c(int i10, int i11, String str, String str2) {
            this.f14815a = i10;
            this.f14816b = i11;
            this.f14817c = str;
            this.f14818d = str2;
        }

        @Override // java.lang.Comparable
        public final int compareTo(@NonNull c cVar) {
            c cVar2 = cVar;
            int i10 = this.f14815a - cVar2.f14815a;
            return i10 == 0 ? this.f14816b - cVar2.f14816b : i10;
        }
    }

    /* JADX INFO: renamed from: n2.d$d, reason: collision with other inner class name */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final class C0165d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f14820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<String> f14821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<String> f14822d;

        public C0165d() {
            throw null;
        }

        public C0165d(String str, boolean z10, List list, ArrayList arrayList) {
            List<String> listNCopies;
            this.f14819a = str;
            this.f14820b = z10;
            this.f14821c = list;
            if (arrayList == null || arrayList.size() == 0) {
                listNCopies = arrayList;
                listNCopies = Collections.nCopies(list.size(), Index.Order.ASC.name());
            }
            listNCopies = arrayList;
            this.f14822d = listNCopies;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0165d)) {
                return false;
            }
            C0165d c0165d = (C0165d) obj;
            if (this.f14820b != c0165d.f14820b || !this.f14821c.equals(c0165d.f14821c) || !this.f14822d.equals(c0165d.f14822d)) {
                return false;
            }
            String str = this.f14819a;
            boolean zStartsWith = str.startsWith("index_");
            String str2 = c0165d.f14819a;
            return zStartsWith ? str2.startsWith("index_") : str.equals(str2);
        }

        public final int hashCode() {
            String str = this.f14819a;
            return this.f14822d.hashCode() + ((this.f14821c.hashCode() + ((((str.startsWith("index_") ? -1184239155 : str.hashCode()) * 31) + (this.f14820b ? 1 : 0)) * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Index{name='");
            sb2.append(this.f14819a);
            sb2.append("', unique=");
            sb2.append(this.f14820b);
            sb2.append(", columns=");
            sb2.append(this.f14821c);
            sb2.append(", orders=");
            return d20.c.a(sb2, this.f14822d, '}');
        }
    }

    public d(String str, HashMap map, HashSet hashSet, HashSet hashSet2) {
        this.f14799a = str;
        this.f14800b = Collections.unmodifiableMap(map);
        this.f14801c = Collections.unmodifiableSet(hashSet);
        this.f14802d = hashSet2 == null ? null : Collections.unmodifiableSet(hashSet2);
    }

    public static d a(o2.b bVar, String str) {
        int i10;
        ArrayList arrayList;
        Cursor cursorQuery = bVar.query("PRAGMA table_info(`" + str + "`)");
        HashMap map = new HashMap();
        try {
            if (cursorQuery.getColumnCount() > 0) {
                int columnIndex = cursorQuery.getColumnIndex(WVPluginManager.KEY_NAME);
                int columnIndex2 = cursorQuery.getColumnIndex("type");
                int columnIndex3 = cursorQuery.getColumnIndex("notnull");
                int columnIndex4 = cursorQuery.getColumnIndex("pk");
                int columnIndex5 = cursorQuery.getColumnIndex("dflt_value");
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(columnIndex);
                    map.put(string, new a(string, cursorQuery.getString(columnIndex2), cursorQuery.getInt(columnIndex3) != 0, cursorQuery.getInt(columnIndex4), cursorQuery.getString(columnIndex5), 2));
                }
            }
            cursorQuery.close();
            HashSet hashSet = new HashSet();
            Cursor cursorQuery2 = bVar.query("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = cursorQuery2.getColumnIndex("id");
                int columnIndex7 = cursorQuery2.getColumnIndex("seq");
                int columnIndex8 = cursorQuery2.getColumnIndex("table");
                int columnIndex9 = cursorQuery2.getColumnIndex("on_delete");
                int columnIndex10 = cursorQuery2.getColumnIndex("on_update");
                ArrayList<c> arrayListB = b(cursorQuery2);
                int count = cursorQuery2.getCount();
                int i11 = 0;
                while (i11 < count) {
                    cursorQuery2.moveToPosition(i11);
                    if (cursorQuery2.getInt(columnIndex7) != 0) {
                        i10 = columnIndex7;
                        arrayList = arrayListB;
                    } else {
                        int i12 = cursorQuery2.getInt(columnIndex6);
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        for (c cVar : arrayListB) {
                            int i13 = columnIndex7;
                            ArrayList arrayList4 = arrayListB;
                            if (cVar.f14815a == i12) {
                                arrayList2.add(cVar.f14817c);
                                arrayList3.add(cVar.f14818d);
                            }
                            columnIndex7 = i13;
                            arrayListB = arrayList4;
                        }
                        i10 = columnIndex7;
                        arrayList = arrayListB;
                        hashSet.add(new b(cursorQuery2.getString(columnIndex8), cursorQuery2.getString(columnIndex9), arrayList2, cursorQuery2.getString(columnIndex10), arrayList3));
                    }
                    i11++;
                    columnIndex6 = columnIndex6;
                    columnIndex7 = i10;
                    arrayListB = arrayList;
                }
                cursorQuery2.close();
                Cursor cursorQuery3 = bVar.query("PRAGMA index_list(`" + str + "`)");
                try {
                    int columnIndex11 = cursorQuery3.getColumnIndex(WVPluginManager.KEY_NAME);
                    int columnIndex12 = cursorQuery3.getColumnIndex("origin");
                    int columnIndex13 = cursorQuery3.getColumnIndex("unique");
                    HashSet hashSet2 = null;
                    if (columnIndex11 == -1 || columnIndex12 == -1 || columnIndex13 == -1) {
                        cursorQuery3.close();
                        break;
                    }
                    HashSet hashSet3 = new HashSet();
                    while (true) {
                        if (!cursorQuery3.moveToNext()) {
                            cursorQuery3.close();
                            hashSet2 = hashSet3;
                            break;
                        }
                        if ("c".equals(cursorQuery3.getString(columnIndex12))) {
                            C0165d c0165dC = c(bVar, cursorQuery3.getString(columnIndex11), cursorQuery3.getInt(columnIndex13) == 1);
                            if (c0165dC == null) {
                                cursorQuery3.close();
                                break;
                            }
                            hashSet3.add(c0165dC);
                        }
                    }
                    return new d(str, map, hashSet, hashSet2);
                } catch (Throwable th2) {
                    cursorQuery3.close();
                    throw th2;
                }
            } catch (Throwable th3) {
                cursorQuery2.close();
                throw th3;
            }
        } catch (Throwable th4) {
            cursorQuery.close();
            throw th4;
        }
    }

    public static ArrayList b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < count; i10++) {
            cursor.moveToPosition(i10);
            arrayList.add(new c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    @Nullable
    public static C0165d c(o2.b bVar, String str, boolean z10) {
        Cursor cursorQuery = bVar.query("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorQuery.getColumnIndex("seqno");
            int columnIndex2 = cursorQuery.getColumnIndex(SearchPageParams.KEY_CID);
            int columnIndex3 = cursorQuery.getColumnIndex(WVPluginManager.KEY_NAME);
            int columnIndex4 = cursorQuery.getColumnIndex(AHEArraySortDataParser.DESC);
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorQuery.moveToNext()) {
                    if (cursorQuery.getInt(columnIndex2) >= 0) {
                        int i10 = cursorQuery.getInt(columnIndex);
                        String string = cursorQuery.getString(columnIndex3);
                        String str2 = cursorQuery.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        treeMap.put(Integer.valueOf(i10), string);
                        treeMap2.put(Integer.valueOf(i10), str2);
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                ArrayList arrayList2 = new ArrayList(treeMap2.size());
                arrayList2.addAll(treeMap2.values());
                return new C0165d(str, z10, arrayList, arrayList2);
            }
            return null;
        } finally {
            cursorQuery.close();
        }
    }

    public final boolean equals(Object obj) {
        Set<C0165d> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f14799a;
        if (str == null ? dVar.f14799a != null : !str.equals(dVar.f14799a)) {
            return false;
        }
        Map<String, a> map = this.f14800b;
        if (map == null ? dVar.f14800b != null : !map.equals(dVar.f14800b)) {
            return false;
        }
        Set<b> set2 = this.f14801c;
        if (set2 == null ? dVar.f14801c != null : !set2.equals(dVar.f14801c)) {
            return false;
        }
        Set<C0165d> set3 = this.f14802d;
        if (set3 == null || (set = dVar.f14802d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public final int hashCode() {
        String str = this.f14799a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, a> map = this.f14800b;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set<b> set = this.f14801c;
        return iHashCode2 + (set != null ? set.hashCode() : 0);
    }

    public final String toString() {
        return "TableInfo{name='" + this.f14799a + "', columns=" + this.f14800b + ", foreignKeys=" + this.f14801c + ", indices=" + this.f14802d + '}';
    }
}
