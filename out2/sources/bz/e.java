package bz;

import android.content.Context;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopicker.m;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public final String a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final e a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "826861939")) {
                return (e) iSurgeon.surgeon$dispatch("826861939", new Object[]{this, str});
            }
            kotlin.jvm.internal.i.f(str, "bizType");
            return new e(str.concat("_tab"));
        }

        @NotNull
        public final e b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-254698538")) {
                return (e) iSurgeon.surgeon$dispatch("-254698538", new Object[]{this, str});
            }
            kotlin.jvm.internal.i.f(str, "bizType");
            return new e(str.concat("_waterfall"));
        }
    }

    public e(@NotNull String str) {
        kotlin.jvm.internal.i.f(str, "cacheKey");
        this.a = str;
    }

    public final File a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1908394265")) {
            return (File) iSurgeon.surgeon$dispatch("1908394265", new Object[]{this, context});
        }
        return new File(context.getCacheDir(), "aesearch_rcmd_data_cache/" + this.a);
    }

    @Nullable
    public final String b(@NotNull Context context) {
        String str = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "534340094")) {
            return (String) iSurgeon.surgeon$dispatch("534340094", new Object[]{this, context});
        }
        kotlin.jvm.internal.i.f(context, "context");
        File fileA = a(context);
        if (!fileA.exists()) {
            return null;
        }
        try {
            String strB = gg0.c.b(fileA.getAbsolutePath());
            if (strB != null && strB.length() != 0) {
                if (!ky.b.a.b()) {
                    return strB;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(ky.b.a("RcmdDataCache"));
                sb.append(": ");
                sb.append("cache read: key=" + str + ", size=" + strB.length());
                System.out.println((Object) sb.toString());
                return strB;
            }
            return null;
        } catch (Exception e) {
            if (ky.b.a.b()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ky.b.a("RcmdDataCache"));
                sb2.append(": ");
                sb2.append("cache read failed: key=" + str + ", " + e.getMessage());
                System.out.println((Object) sb2.toString());
            }
            return null;
        }
    }

    public final void c(@NotNull Context context, @NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "275749373")) {
            iSurgeon.surgeon$dispatch("275749373", new Object[]{this, context, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        try {
            String jSONString = JSON.toJSONString(jSONObject, new SerializerFeature[]{SerializerFeature.DisableCircularReferenceDetect});
            int length = jSONString.length();
            String str = this.a;
            if (length > 3145728) {
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ky.b.a("RcmdDataCache"));
                    sb.append(": ");
                    sb.append("cache write skipped: key=" + str + ", size=" + jSONString.length() + " > max=3145728");
                    System.out.println((Object) sb.toString());
                    return;
                }
                return;
            }
            File fileA = a(context);
            File parentFile = fileA.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            gg0.c.e(fileA.getAbsolutePath(), jSONString);
            if (ky.b.a.b()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ky.b.a("RcmdDataCache"));
                sb2.append(": ");
                sb2.append("cache write: key=" + str + ", size=" + jSONString.length());
                System.out.println((Object) sb2.toString());
            }
        } catch (Exception e) {
            if (ky.b.a.b()) {
                StringBuilder sb3 = new StringBuilder();
                System.out.println((Object) m.a(e, com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdDataCache", ": ", "cache write failed: ", sb3), sb3));
            }
        }
    }
}
