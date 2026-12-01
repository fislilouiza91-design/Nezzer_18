package wc0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final b a = new b();

    @NotNull
    public final Map<String, String> a(@NotNull String str, @Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1618181171")) {
            return (Map) iSurgeon.surgeon$dispatch("-1618181171", new Object[]{this, str, aVar});
        }
        HashMap map = new HashMap(4);
        map.put("videoUrl", str);
        return map;
    }

    public final void b(@Nullable String str, @Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "786072113")) {
            iSurgeon.surgeon$dispatch("786072113", new Object[]{this, str, aVar});
            return;
        }
        if (str == null) {
            str = "Unknown Url";
        }
        Map<String, String> mapA = a(str, aVar);
        if (aVar != null) {
            aVar.a("Video_Start", mapA);
        }
    }

    public final void c(@Nullable String str, @Nullable a aVar, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1615150505")) {
            iSurgeon.surgeon$dispatch("1615150505", new Object[]{this, str, aVar, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (str == null) {
            str = "Unknown Url";
        }
        Map<String, String> mapA = a(str, aVar);
        mapA.put("playError", String.valueOf(i));
        mapA.put("PlayErrExt", String.valueOf(i2));
        if (aVar != null) {
            aVar.a("Video_Error", mapA);
        }
    }

    public final void d(@Nullable String str, @Nullable a aVar, long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-138186975")) {
            iSurgeon.surgeon$dispatch("-138186975", new Object[]{this, str, aVar, Long.valueOf(j), Long.valueOf(j2)});
            return;
        }
        if (str == null) {
            str = "Unknown Url";
        }
        Map<String, String> mapA = a(str, aVar);
        mapA.put("video_max_pos", String.valueOf(j));
        mapA.put("video_duration", String.valueOf(j2));
        if (aVar != null) {
            aVar.a("Video_Max_Played", mapA);
        }
    }

    public final void e(@Nullable String str, @Nullable a aVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1998782165")) {
            iSurgeon.surgeon$dispatch("1998782165", new Object[]{this, str, aVar, Integer.valueOf(i)});
            return;
        }
        if (str == null) {
            str = "Unknown Url";
        }
        Map<String, String> mapA = a(str, aVar);
        mapA.put("playMode", String.valueOf(i));
        if (aVar != null) {
            aVar.a("Video_Mode_Change", mapA);
        }
    }
}
