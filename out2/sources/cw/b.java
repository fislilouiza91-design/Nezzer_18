package cw;

import android.app.Activity;
import android.taobao.windvane.webview.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.gop.GopModule$registerUploadTrack$1;
import com.aliexpress.app.AEApp;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final String a(AEApp aEApp, String str) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-126424234")) {
            return (String) iSurgeon.surgeon$dispatch("-126424234", new Object[]{a, aEApp, str, "home_track"});
        }
        File file = new File(aEApp.getExternalFilesDir(null), "home_track");
        FileOutputStream fileOutputStream = new FileOutputStream(file, false);
        try {
            byte[] bytes = str.getBytes(kotlin.text.d.b);
            i.e(bytes, "this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            l lVar = l.a;
            fileOutputStream.close();
            String absolutePath = file.getAbsolutePath();
            i.e(absolutePath, "file.absolutePath");
            return absolutePath;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kotlin.io.b.a(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-776164713")) {
            iSurgeon.surgeon$dispatch("-776164713", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1598117673")) {
            iSurgeon2.surgeon$dispatch("1598117673", new Object[]{this});
        } else {
            com.aliexpress.module.navigation.c.a("home/gop_debug/upload/track", new GopModule$registerUploadTrack$1());
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1651797807")) {
            iSurgeon3.surgeon$dispatch("-1651797807", new Object[]{this});
        } else {
            com.aliexpress.module.navigation.c.a("home/gop_debug/screenshot", new com.aliexpress.module.navigation.a() { // from class: com.aliexpress.android.aehome.modules.gop.GopModule$registerScreenshot$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void run(@Nullable h hVar, @Nullable Activity activity, @Nullable String str) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1388044149")) {
                        iSurgeon4.surgeon$dispatch("-1388044149", new Object[]{this, hVar, activity, str});
                    }
                }
            });
        }
    }
}
