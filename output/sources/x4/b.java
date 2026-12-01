package x4;

import android.content.Context;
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
    public static final b f72745a = new b();

    @NotNull
    public final String a(@NotNull Context context, @NotNull String bizType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "280876359")) {
            return (String) iSurgeon.surgeon$dispatch("280876359", new Object[]{this, context, bizType});
        }
        i.f(context, "context");
        i.f(bizType, "bizType");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getFilesDir().toString());
        String str = File.separator;
        sb2.append((Object) str);
        sb2.append("ahe_snapshot");
        sb2.append((Object) str);
        sb2.append(bizType);
        return sb2.toString();
    }

    public final boolean b(@Nullable File file, @NotNull File file2, @NotNull String toName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1499810225")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1499810225", new Object[]{this, file, file2, toName})).booleanValue();
        }
        i.f(toName, "toName");
        File file3 = new File(file, toName);
        if (file3.exists()) {
            file3.delete();
        }
        return file2.renameTo(file3);
    }
}
