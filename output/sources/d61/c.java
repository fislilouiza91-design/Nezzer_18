package d61;

import android.os.Process;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c implements ThreadFactory {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50921c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f50920b = new AtomicInteger();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f50919a = 10;

    public class a extends Thread {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a(Runnable runnable, String str) {
            super(runnable, str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1179874273")) {
                iSurgeon.surgeon$dispatch("1179874273", new Object[]{this});
            } else {
                Process.setThreadPriority(c.this.f50919a);
                super.run();
            }
        }
    }

    public c(String str) {
        this.f50921c = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1157444940")) {
            return (Thread) iSurgeon.surgeon$dispatch("-1157444940", new Object[]{this, runnable});
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f50921c);
        sb2.append('-');
        return new a(runnable, a8.a.c(this.f50920b, sb2));
    }
}
