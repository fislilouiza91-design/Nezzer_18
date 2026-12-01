package q60;

import com.alibaba.surgeon.bridge.ISurgeon;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final i a;

    @Nullable
    public final String b;

    @Nullable
    public final String c;

    public c(@NotNull i iVar, @Nullable String str, @Nullable String str2) {
        kotlin.jvm.internal.i.f(iVar, "rawParams");
        this.a = iVar;
        this.b = str;
        this.c = str2;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v1 y50.e, still in use, count: 2, list:
          (r2v1 y50.e) from 0x008a: MOVE (r20v1 y50.e) = (r2v1 y50.e) (LINE:139)
          (r2v1 y50.e) from 0x007d: MOVE (r20v4 y50.e) = (r2v1 y50.e) (LINE:126)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    @org.jetbrains.annotations.NotNull
    public final y50.e a() {
        /*
            Method dump skipped, instruction units count: 995
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q60.c.a():y50.e");
    }
}
