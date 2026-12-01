package o40;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.FileOutputStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @Nullable
    public final String a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2097475070")) {
            return (String) iSurgeon.surgeon$dispatch("-2097475070", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "fileName");
        try {
            return gg0.c.a(com.aidc.immortal.a.a.getFileStreamPath(str));
        } catch (Exception e) {
            q40.b bVar = q40.b.a;
            bVar.a(bVar.h(), "readFileFail", e.getMessage());
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public final void b(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2042055888")) {
            iSurgeon.surgeon$dispatch("-2042055888", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "fileName");
        if (str2 != null) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                FileOutputStream fileOutputStreamOpenFileOutput = com.aidc.immortal.a.a.openFileOutput(str, 0);
                try {
                    byte[] bytes = str2.getBytes(kotlin.text.d.b);
                    kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
                    fileOutputStreamOpenFileOutput.write(bytes);
                    fileOutputStreamOpenFileOutput.close();
                    kotlin.l lVar = kotlin.l.a;
                    fileOutputStreamOpenFileOutput.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        kotlin.io.b.a(fileOutputStreamOpenFileOutput, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                q40.b bVar = q40.b.a;
                bVar.a(bVar.h(), "saveFileFail", e.getMessage());
            }
        }
    }
}
