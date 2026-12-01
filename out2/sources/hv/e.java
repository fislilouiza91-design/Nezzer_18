package hv;

import android.os.Process;
import androidx.core.os.l;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final File b;

    @Nullable
    public static final Method c;
    public static final int e;

    @NotNull
    public static final e a = new e();

    @NotNull
    public static final int[] d = {4128};

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        @NotNull
        public final String b;

        public a(int i, @NotNull String str) {
            i.f(str, "tN");
            this.a = i;
            this.b = str;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "161264313")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("161264313", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && i.a(this.b, aVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1383020656") ? ((Integer) iSurgeon.surgeon$dispatch("1383020656", new Object[]{this})).intValue() : this.b.hashCode() + (this.a * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1815902612")) {
                return (String) iSurgeon.surgeon$dispatch("1815902612", new Object[]{this});
            }
            return this.b + " : " + this.a;
        }
    }

    static {
        int iMyPid = Process.myPid();
        e = iMyPid;
        b = new File(l.c(iMyPid, "/proc/", "/task/"));
        try {
            Method method = Process.class.getMethod("readProcFile", String.class, int[].class, String[].class, long[].class, float[].class);
            c = method;
            if (method == null) {
                return;
            }
            method.setAccessible(true);
        } catch (Throwable th) {
            th.printStackTrace();
            c = null;
        }
    }

    @Override // hv.b
    @NotNull
    public final Map<String, String> a() {
        List list;
        String[] list2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-908455775")) {
            return (Map) iSurgeon.surgeon$dispatch("-908455775", new Object[]{this});
        }
        HashMap map = new HashMap();
        e eVar = a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1328842740")) {
            list = (List) iSurgeon2.surgeon$dispatch("-1328842740", new Object[]{eVar});
        } else {
            ArrayList arrayList = new ArrayList();
            try {
                File file = b;
                if (file.isDirectory() && (list2 = file.list()) != null) {
                    ArrayList arrayList2 = new ArrayList(list2.length);
                    for (String str : list2) {
                        int iB = eVar.b(str);
                        arrayList2.add(new a(iB, iB != -1 ? eVar.c(iB) : InitSecurityBridge.BLANK_STRING));
                    }
                    list = arrayList2;
                } else {
                    list = arrayList;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        String jSONString = JSON.toJSONString(list);
        i.e(jSONString, "toJSONString(threadInfos())");
        map.put("ThreadInfo", jSONString);
        return map;
    }

    public final int b(String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "679466744")) {
            return ((Integer) iSurgeon.surgeon$dispatch("679466744", new Object[]{this, str})).intValue();
        }
        if (str == null) {
            return -1;
        }
        int iF = w.F(str, "\\.", 0, 6);
        if (iF != -1) {
            str = str.substring(iF + 1);
            i.e(str, "(this as java.lang.String).substring(startIndex)");
        }
        try {
            obj = Result.constructor-impl(Integer.valueOf(str));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            obj = -1;
        }
        return ((Number) obj).intValue();
    }

    public final String c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-640714858")) {
            return (String) iSurgeon.surgeon$dispatch("-640714858", new Object[]{this, Integer.valueOf(i)});
        }
        String[] strArr = new String[1];
        try {
            Method method = c;
            if (method != null) {
                method.invoke(null, "/proc/" + e + "/task/" + i + "/comm", d, strArr, null, null);
            }
        } catch (Throwable unused) {
        }
        String str = strArr[0];
        if (str == null) {
            return InitSecurityBridge.BLANK_STRING;
        }
        int length = str.length() - 1;
        if (str.charAt(length) != '\n') {
            return str;
        }
        String strSubstring = str.substring(0, length);
        i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
