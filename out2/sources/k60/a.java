package k60;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.o0;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Set<String> e = o0.e("galaxy_bottom_bar");

    @NotNull
    public final ArrayList a = new ArrayList();

    @NotNull
    public final ArrayList b = new ArrayList();

    @NotNull
    public final LinkedHashMap c = new LinkedHashMap();

    @NotNull
    public final LinkedHashMap d = new LinkedHashMap();

    /* JADX INFO: renamed from: k60.a$a, reason: collision with other inner class name */
    public static final class C0151a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @Nullable
        public final String c;

        public C0151a(@NotNull String str, @NotNull String str2, @Nullable String str3) {
            i.f(str, "floorName");
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1631512237") ? (String) iSurgeon.surgeon$dispatch("1631512237", new Object[]{this}) : this.a;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "630943499") ? (String) iSurgeon.surgeon$dispatch("630943499", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "494301992") ? (String) iSurgeon.surgeon$dispatch("494301992", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1351599179")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1351599179", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0151a)) {
                return false;
            }
            C0151a c0151a = (C0151a) obj;
            return i.a(this.a, c0151a.a) && i.a(this.b, c0151a.b) && i.a(this.c, c0151a.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1795963244")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1795963244", new Object[]{this})).intValue();
            }
            int iA = d1.a(this.a.hashCode() * 31, 31, this.b);
            String str = this.c;
            return iA + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2133192680")) {
                return (String) iSurgeon.surgeon$dispatch("-2133192680", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("FloorMsg(floorName=");
            sb.append(this.a);
            sb.append(", textKey=");
            sb.append(this.b);
            sb.append(", textDisplay=");
            return z0.b(sb, this.c, ')');
        }
    }

    public final int a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1435736057")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1435736057", new Object[]{this, str})).intValue();
        }
        i.f(str, "floorName");
        return this.a.indexOf(str);
    }

    @Nullable
    public final String b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1278262182") ? (String) iSurgeon.surgeon$dispatch("-1278262182", new Object[]{this, Integer.valueOf(i)}) : (String) this.c.get(Integer.valueOf(i));
    }

    @NotNull
    public final List<C0151a> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-647263863") ? (List) iSurgeon.surgeon$dispatch("-647263863", new Object[]{this}) : this.b;
    }

    public final void d(@NotNull ArrayList arrayList) {
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1359691798")) {
            iSurgeon.surgeon$dispatch("-1359691798", new Object[]{this, arrayList});
            return;
        }
        ArrayList arrayList2 = this.a;
        arrayList2.clear();
        ArrayList arrayList3 = this.b;
        arrayList3.clear();
        LinkedHashMap linkedHashMap = this.c;
        linkedHashMap.clear();
        LinkedHashMap linkedHashMap2 = this.d;
        linkedHashMap2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            jt.b bVar = (jt.b) arrayList.get(i);
            String floorName = bVar.getFloorName();
            IGalaxyComponent data = bVar.getData();
            if (data != null && (fields = data.getFields()) != null && fields.containsKey("elevatorKey")) {
                String string = fields.getString("elevatorKey");
                if (string == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
                arrayList3.add(new C0151a(floorName, string, fields.getString("textDisplay")));
            }
            if (!arrayList3.isEmpty()) {
                C0151a c0151a = (C0151a) y.P(arrayList3);
                linkedHashMap.put(Integer.valueOf(i), c0151a.a());
                linkedHashMap2.put(Integer.valueOf(i), c0151a.c());
            }
            if (!e.contains(floorName)) {
                arrayList2.add(floorName);
            }
        }
    }
}
