package to1;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static e b;
    public final LinkedList a = new LinkedList();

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
        public String a;
        public Runnable b;

        public final Runnable a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1862863345") ? (Runnable) iSurgeon.surgeon$dispatch("1862863345", new Object[]{this}) : this.b;
        }

        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1915276112") ? (String) iSurgeon.surgeon$dispatch("1915276112", new Object[]{this}) : this.a;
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
            LinkedList linkedList = eVar.a;
            try {
                if (linkedList.isEmpty()) {
                    return;
                }
                b bVar = (b) linkedList.poll();
                if (bVar != null && bVar.a() != null) {
                    MessageLog.e("ImInitilizedEventPoster", "ImSdk inited after waited, run taskName:" + bVar.b());
                    bVar.a().run();
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }

    public static e b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1713326627")) {
            return (e) iSurgeon.surgeon$dispatch("-1713326627", new Object[0]);
        }
        if (b == null) {
            synchronized (e.class) {
                try {
                    if (b == null) {
                        b = new e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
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
        LinkedList linkedList = this.a;
        b bVar = new b();
        bVar.a = str;
        bVar.b = runnable;
        linkedList.add(bVar);
    }
}
