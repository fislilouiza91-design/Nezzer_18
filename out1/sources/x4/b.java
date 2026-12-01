package x4;

import android.content.Context;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f16866a = new b();

    @NotNull
    public final String a(@NotNull Context context, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "280876359")) {
            return (String) iSurgeon.surgeon$dispatch("280876359", new Object[]{this, context, str});
        }
        i.f(context, "context");
        i.f(str, AHESnapshotModel.KEY_BIZ_TYPE);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getFilesDir().toString());
        String str2 = File.separator;
        sb2.append((Object) str2);
        sb2.append("ahe_snapshot");
        sb2.append((Object) str2);
        sb2.append(str);
        return sb2.toString();
    }

    public final boolean b(@Nullable File file, @NotNull File file2, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1499810225")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1499810225", new Object[]{this, file, file2, str})).booleanValue();
        }
        i.f(str, "toName");
        File file3 = new File(file, str);
        if (file3.exists()) {
            file3.delete();
        }
        return file2.renameTo(file3);
    }
}
