package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s implements Iterable<Pair<? extends String, ? extends String>>, lv1.a {
    public static final b b = new b();
    public final String[] a;

    public static final class a {

        @NotNull
        public final ArrayList a = new ArrayList(20);

        @NotNull
        public final void a(@NotNull String name, @NotNull String value) {
            kotlin.jvm.internal.i.f(name, "name");
            kotlin.jvm.internal.i.f(value, "value");
            s.b.getClass();
            b.a(name);
            b.b(value, name);
            c(name, value);
        }

        @NotNull
        public final void b(@NotNull String str) {
            int iB = kotlin.text.w.B(str, ':', 1, 4);
            if (iB != -1) {
                String strSubstring = str.substring(0, iB);
                kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strSubstring2 = str.substring(iB + 1);
                kotlin.jvm.internal.i.e(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                c(strSubstring, strSubstring2);
                return;
            }
            if (str.charAt(0) != ':') {
                c("", str);
                return;
            }
            String strSubstring3 = str.substring(1);
            kotlin.jvm.internal.i.e(strSubstring3, "(this as java.lang.String).substring(startIndex)");
            c("", strSubstring3);
        }

        @NotNull
        public final void c(@NotNull String name, @NotNull String value) {
            kotlin.jvm.internal.i.f(name, "name");
            kotlin.jvm.internal.i.f(value, "value");
            ArrayList arrayList = this.a;
            arrayList.add(name);
            arrayList.add(kotlin.text.w.X(value).toString());
        }

        @NotNull
        public final s d() {
            Object[] array = this.a.toArray(new String[0]);
            if (array != null) {
                return new s((String[]) array);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }

        @Nullable
        public final String e(@NotNull String name) {
            kotlin.jvm.internal.i.f(name, "name");
            ArrayList arrayList = this.a;
            int size = arrayList.size() - 2;
            kotlin.ranges.c.INSTANCE.getClass();
            kotlin.ranges.c cVarD = kotlin.ranges.h.d(new kotlin.ranges.c(size, 0, -1), 2);
            int first = cVarD.getFirst();
            int last = cVarD.getLast();
            int step = cVarD.getStep();
            if (step >= 0) {
                if (first > last) {
                    return null;
                }
            } else if (first < last) {
                return null;
            }
            while (!name.equalsIgnoreCase((String) arrayList.get(first))) {
                if (first == last) {
                    return null;
                }
                first += step;
            }
            return (String) arrayList.get(first + 1);
        }

        @NotNull
        public final void f(@NotNull String name) {
            kotlin.jvm.internal.i.f(name, "name");
            int i = 0;
            while (true) {
                ArrayList arrayList = this.a;
                if (i >= arrayList.size()) {
                    return;
                }
                if (name.equalsIgnoreCase((String) arrayList.get(i))) {
                    arrayList.remove(i);
                    arrayList.remove(i);
                    i -= 2;
                }
                i += 2;
            }
        }

        @NotNull
        public final void g(@NotNull String name, @NotNull String value) {
            kotlin.jvm.internal.i.f(name, "name");
            kotlin.jvm.internal.i.f(value, "value");
            s.b.getClass();
            b.a(name);
            b.b(value, name);
            f(name);
            c(name, value);
        }
    }

    public static final class b {
        public static void a(String str) {
            if (str.length() <= 0) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if ('!' > cCharAt || '~' < cCharAt) {
                    throw new IllegalArgumentException(wy1.d.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str).toString());
                }
            }
        }

        public static void b(String str, String str2) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\t' && (' ' > cCharAt || '~' < cCharAt)) {
                    throw new IllegalArgumentException(wy1.d.h("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str2, str).toString());
                }
            }
        }

        @JvmStatic
        @JvmName(name = "of")
        @NotNull
        public static s c(@NotNull String... strArr) throws CloneNotSupportedException {
            if (strArr.length % 2 != 0) {
                throw new IllegalArgumentException("Expected alternating header names and values");
            }
            Object objClone = strArr.clone();
            if (objClone == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            String[] strArr2 = (String[]) objClone;
            int length = strArr2.length;
            for (int i = 0; i < length; i++) {
                String str = strArr2[i];
                if (str == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                strArr2[i] = kotlin.text.w.X(str).toString();
            }
            kotlin.ranges.c cVarD = kotlin.ranges.h.d(kotlin.ranges.h.e(0, strArr2.length), 2);
            int first = cVarD.getFirst();
            int last = cVarD.getLast();
            int step = cVarD.getStep();
            if (step < 0 ? first >= last : first <= last) {
                while (true) {
                    String str2 = strArr2[first];
                    String str3 = strArr2[first + 1];
                    a(str2);
                    b(str3, str2);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
            return new s(strArr2);
        }
    }

    public s(String[] strArr) {
        this.a = strArr;
    }

    @JvmStatic
    @JvmName(name = "of")
    @NotNull
    public static final s g(@NotNull Map<String, String> map) {
        b.getClass();
        String[] strArr = new String[map.size() * 2];
        int i = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            String string = kotlin.text.w.X(key).toString();
            if (value == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            String string2 = kotlin.text.w.X(value).toString();
            b.a(string);
            b.b(string2, string);
            strArr[i] = string;
            strArr[i + 1] = string2;
            i += 2;
        }
        return new s(strArr);
    }

    @Nullable
    public final String a(@NotNull String name) {
        kotlin.jvm.internal.i.f(name, "name");
        b.getClass();
        String[] strArr = this.a;
        int length = strArr.length - 2;
        kotlin.ranges.c.INSTANCE.getClass();
        kotlin.ranges.c cVarD = kotlin.ranges.h.d(new kotlin.ranges.c(length, 0, -1), 2);
        int first = cVarD.getFirst();
        int last = cVarD.getLast();
        int step = cVarD.getStep();
        if (step >= 0) {
            if (first > last) {
                return null;
            }
        } else if (first < last) {
            return null;
        }
        while (!name.equalsIgnoreCase(strArr[first])) {
            if (first == last) {
                return null;
            }
            first += step;
        }
        return strArr[first + 1];
    }

    @NotNull
    public final String c(int i) {
        return this.a[i * 2];
    }

    @NotNull
    public final Set<String> d() {
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        kotlin.jvm.internal.i.e(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        TreeSet treeSet = new TreeSet(CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i = 0; i < size; i++) {
            treeSet.add(c(i));
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        kotlin.jvm.internal.i.e(setUnmodifiableSet, "Collections.unmodifiableSet(result)");
        return setUnmodifiableSet;
    }

    @NotNull
    public final a e() {
        a aVar = new a();
        kotlin.collections.v.r(aVar.a, this.a);
        return aVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof s) {
            return Arrays.equals(this.a, ((s) obj).a);
        }
        return false;
    }

    @NotNull
    public final TreeMap h() {
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        kotlin.jvm.internal.i.e(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        TreeMap treeMap = new TreeMap(CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i = 0; i < size; i++) {
            String strC = c(i);
            Locale locale = Locale.US;
            kotlin.jvm.internal.i.e(locale, "Locale.US");
            if (strC == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = strC.toLowerCase(locale);
            kotlin.jvm.internal.i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(j(i));
        }
        return treeMap;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<Pair<? extends String, ? extends String>> iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i = 0; i < size; i++) {
            pairArr[i] = new Pair(c(i), j(i));
        }
        return kotlin.jvm.internal.b.a(pairArr);
    }

    @NotNull
    public final String j(int i) {
        return this.a[(i * 2) + 1];
    }

    @NotNull
    public final List<String> l(@NotNull String name) {
        kotlin.jvm.internal.i.f(name, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            if (name.equalsIgnoreCase(c(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(j(i));
            }
        }
        if (arrayList == null) {
            return EmptyList.INSTANCE;
        }
        List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        kotlin.jvm.internal.i.e(listUnmodifiableList, "Collections.unmodifiableList(result)");
        return listUnmodifiableList;
    }

    @JvmName(name = "size")
    public final int size() {
        return this.a.length / 2;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            sb.append(c(i));
            sb.append(": ");
            sb.append(j(i));
            sb.append("\n");
        }
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
