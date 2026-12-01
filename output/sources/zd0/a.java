package zd0;

import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import wa0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C1123a f75308a = new C1123a();

    /* JADX INFO: renamed from: zd0.a$a, reason: collision with other inner class name */
    public static final class C1123a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "695783426")) {
                return (Map) iSurgeon.surgeon$dispatch("695783426", new Object[]{this});
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = Build.VERSION.RELEASE;
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("os_version", str);
            String strC = b.c();
            linkedHashMap.put("app_client_v", strC != null ? strC : "");
            return linkedHashMap;
        }
    }

    @JvmStatic
    @NotNull
    public static final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "745385866") ? (Map) iSurgeon.surgeon$dispatch("745385866", new Object[0]) : f75308a.a();
    }
}
