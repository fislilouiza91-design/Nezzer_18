package ec;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f13140a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f13141a = new ArrayList(20);

        public final a a(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1096855571")) {
                return (a) iSurgeon.surgeon$dispatch("-1096855571", new Object[]{this, str, str2});
            }
            if (str == null || str2 == null) {
                return this;
            }
            d(str, str2);
            return b(str, str2);
        }

        public final a b(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "296406108")) {
                return (a) iSurgeon.surgeon$dispatch("296406108", new Object[]{this, str, str2});
            }
            ArrayList arrayList = this.f13141a;
            arrayList.add(str);
            arrayList.add(str2.trim());
            return this;
        }

        public final g c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1849824669") ? (g) iSurgeon.surgeon$dispatch("-1849824669", new Object[]{this}) : new g(this);
        }

        public final void d(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-11350438")) {
                iSurgeon.surgeon$dispatch("-11350438", new Object[]{this, str, str2});
            } else {
                if (str == null) {
                    throw new IllegalArgumentException("name == null");
                }
                if (str.isEmpty()) {
                    throw new IllegalArgumentException("name is empty");
                }
                if (str2 == null) {
                    throw new IllegalArgumentException("value == null");
                }
            }
        }

        public final void e(String str) {
            int i10 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "281165895")) {
                return;
            }
            while (true) {
                ArrayList arrayList = this.f13141a;
                if (i10 >= arrayList.size()) {
                    return;
                }
                if (str.equalsIgnoreCase((String) arrayList.get(i10))) {
                    arrayList.remove(i10);
                    arrayList.remove(i10);
                    i10 -= 2;
                }
                i10 += 2;
            }
        }

        public final void f(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-137995252")) {
                return;
            }
            try {
                d(str, str2);
            } catch (Exception unused) {
            }
            e(str);
            b(str, str2);
        }
    }

    public g(a aVar) {
        ArrayList arrayList = aVar.f13141a;
        this.f13140a = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static g e(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-204318452")) {
            return (g) iSurgeon.surgeon$dispatch("-204318452", new Object[]{map});
        }
        if (map == null) {
            throw new IllegalArgumentException("Expected map with header names and values");
        }
        String[] strArr = new String[map.size() * 2];
        int i10 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            String strTrim = entry.getKey().trim();
            String strTrim2 = entry.getValue().trim();
            if (strTrim.length() == 0 || strTrim.indexOf(0) != -1 || strTrim2.indexOf(0) != -1) {
                throw new IllegalArgumentException(com.facebook.m.c("Unexpected header: ", strTrim, ": ", strTrim2));
            }
            strArr[i10] = strTrim;
            strArr[i10 + 1] = strTrim2;
            i10 += 2;
        }
        return new g(strArr);
    }

    public static g f(String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1711192614")) {
            return (g) iSurgeon.surgeon$dispatch("1711192614", new Object[]{strArr});
        }
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        for (int i10 = 0; i10 < strArr2.length; i10++) {
            String str = strArr2[i10];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i10] = str.trim();
        }
        for (int i11 = 0; i11 < strArr2.length; i11 += 2) {
            String str2 = strArr2[i11];
            String str3 = strArr2[i11 + 1];
            if (str2.length() == 0 || str2.indexOf(0) != -1 || str3.indexOf(0) != -1) {
                throw new IllegalArgumentException(com.facebook.m.c("Unexpected header: ", str2, ": ", str3));
            }
        }
        return new g(strArr2);
    }

    public final String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-10812240")) {
            return (String) iSurgeon.surgeon$dispatch("-10812240", new Object[]{this, str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-727478339");
        String[] strArr = this.f13140a;
        if (zSupport) {
            return (String) iSurgeon2.surgeon$dispatch("-727478339", new Object[]{strArr, str});
        }
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public final String b(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1216741856") ? (String) iSurgeon.surgeon$dispatch("1216741856", new Object[]{this, Integer.valueOf(i10)}) : this.f13140a[i10 * 2];
    }

    public final Set<String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690470493")) {
            return (Set) iSurgeon.surgeon$dispatch("-1690470493", new Object[]{this});
        }
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int iG = g();
        for (int i10 = 0; i10 < iG; i10++) {
            treeSet.add(b(i10));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    public final a d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1424565478")) {
            return (a) iSurgeon.surgeon$dispatch("-1424565478", new Object[]{this});
        }
        a aVar = new a();
        Collections.addAll(aVar.f13141a, this.f13140a);
        return aVar;
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1162192032") ? ((Integer) iSurgeon.surgeon$dispatch("-1162192032", new Object[]{this})).intValue() : this.f13140a.length / 2;
    }

    public final String h(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "767660840") ? (String) iSurgeon.surgeon$dispatch("767660840", new Object[]{this, Integer.valueOf(i10)}) : this.f13140a[(i10 * 2) + 1];
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "872035390")) {
            return (String) iSurgeon.surgeon$dispatch("872035390", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder();
        int iG = g();
        for (int i10 = 0; i10 < iG; i10++) {
            if (i10 == iG - 1) {
                sb2.append(b(i10));
                sb2.append("=");
                sb2.append(h(i10));
            } else {
                sb2.append(b(i10));
                sb2.append("=");
                sb2.append(h(i10));
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    public g(String[] strArr) {
        this.f13140a = strArr;
    }
}
