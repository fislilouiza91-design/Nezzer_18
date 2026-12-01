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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f71960a = new b();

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

    public final void c(@Nullable String str, @Nullable a aVar, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1615150505")) {
            iSurgeon.surgeon$dispatch("1615150505", new Object[]{this, str, aVar, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        if (str == null) {
            str = "Unknown Url";
        }
        Map<String, String> mapA = a(str, aVar);
        mapA.put("playError", String.valueOf(i12));
        mapA.put("PlayErrExt", String.valueOf(i13));
        if (aVar != null) {
            aVar.a("Video_Error", mapA);
        }
    }

    public final void d(@Nullable String str, @Nullable a aVar, long j12, long j13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-138186975")) {
            iSurgeon.surgeon$dispatch("-138186975", new Object[]{this, str, aVar, Long.valueOf(j12), Long.valueOf(j13)});
            return;
        }
        if (str == null) {
            str = "Unknown Url";
        }
        Map<String, String> mapA = a(str, aVar);
        mapA.put("video_max_pos", String.valueOf(j12));
        mapA.put("video_duration", String.valueOf(j13));
        if (aVar != null) {
            aVar.a("Video_Max_Played", mapA);
        }
    }

    public final void e(@Nullable String str, @Nullable a aVar, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1998782165")) {
            iSurgeon.surgeon$dispatch("1998782165", new Object[]{this, str, aVar, Integer.valueOf(i12)});
            return;
        }
        if (str == null) {
            str = "Unknown Url";
        }
        Map<String, String> mapA = a(str, aVar);
        mapA.put("playMode", String.valueOf(i12));
        if (aVar != null) {
            aVar.a("Video_Mode_Change", mapA);
        }
    }
}
