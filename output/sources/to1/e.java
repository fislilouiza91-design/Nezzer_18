package to1;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e f69548b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f69549a = new LinkedList();

    public class a implements d.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // to1.d.a
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1824408750")) {
                iSurgeon.surgeon$dispatch("1824408750", new Object[]{this, Boolean.TRUE});
            } else {
                e.a(e.this);
            }
        }
    }

    public static class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f69551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Runnable f69552b;

        public final Runnable a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1862863345") ? (Runnable) iSurgeon.surgeon$dispatch("1862863345", new Object[]{this}) : this.f69552b;
        }

        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1915276112") ? (String) iSurgeon.surgeon$dispatch("1915276112", new Object[]{this}) : this.f69551a;
        }
    }

    public e() {
        d.c().e(new a());
    }

    public static void a(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177797084")) {
            iSurgeon.surgeon$dispatch("-177797084", new Object[]{eVar});
            return;
        }
        while (true) {
            LinkedList linkedList = eVar.f69549a;
            try {
                if (linkedList.isEmpty()) {
                    return;
                }
                b bVar = (b) linkedList.poll();
                if (bVar != null && bVar.a() != null) {
                    MessageLog.e("ImInitilizedEventPoster", "ImSdk inited after waited, run taskName:" + bVar.b());
                    bVar.a().run();
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                return;
            }
        }
    }

    public static e b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1713326627")) {
            return (e) iSurgeon.surgeon$dispatch("-1713326627", new Object[0]);
        }
        if (f69548b == null) {
            synchronized (e.class) {
                try {
                    if (f69548b == null) {
                        f69548b = new e();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f69548b;
    }

    public final void c(Runnable runnable, @NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387318139")) {
            iSurgeon.surgeon$dispatch("1387318139", new Object[]{this, str, runnable});
            return;
        }
        if (d.c().b()) {
            MessageLog.d("ImInitilizedEventPoster", "ImSdk has inited when call, run taskName:" + str);
            runnable.run();
            return;
        }
        MessageLog.e("ImInitilizedEventPoster", "ImSdk hasn't init yet, insert to queue, taskName:" + str);
        LinkedList linkedList = this.f69549a;
        b bVar = new b();
        bVar.f69551a = str;
        bVar.f69552b = runnable;
        linkedList.add(bVar);
    }
}
