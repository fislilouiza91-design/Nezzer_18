package ha;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import du.c;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import la.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f13729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f13730c = {"seqId", "sessionId", "bizId", "scene", "createTime", "updateTime", "userId", "actionType", "actionName", "actionDuration", "actionArgs", "bizArgs", "isFirstEnter", "fromScene", "toScene", "reserve1", "reserve2", "dc_create_time"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f13731a;

    /* JADX INFO: renamed from: ha.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC0130a implements ThreadFactory {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13732a;

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(@NonNull Runnable runnable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1521210983")) {
                return (Thread) iSurgeon.surgeon$dispatch("1521210983", new Object[]{this, runnable});
            }
            StringBuilder sb2 = new StringBuilder("jvs_feature_t");
            int i10 = this.f13732a;
            this.f13732a = 1 + i10;
            sb2.append(i10);
            return new Thread(runnable, sb2.toString());
        }
    }

    public a() {
        ThreadFactoryC0130a threadFactoryC0130a = new ThreadFactoryC0130a();
        threadFactoryC0130a.f13732a = 0;
        this.f13731a = Executors.newFixedThreadPool(2, threadFactoryC0130a);
    }

    public static synchronized a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-150629798")) {
            return (a) iSurgeon.surgeon$dispatch("-150629798", new Object[0]);
        }
        if (f13729b == null) {
            f13729b = new a();
        }
        return f13729b;
    }

    public final void b(String str, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "83821716")) {
            iSurgeon.surgeon$dispatch("83821716", new Object[]{this, str, dVar});
            return;
        }
        du.b bVarA = c.b.a();
        if (bVarA == null) {
            dVar.error("jarvis error", "aeDaiWrapperService == null");
        } else if (bVarA.isBXEnable()) {
            this.f13731a.execute(new b(bVarA, str, dVar));
        } else {
            dVar.error("jarvis error", "jarvis is not init");
        }
    }
}
