package yl;

import com.alibaba.sky.auth.user.pojo.PopularEmailSuffix;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ SkyLoginOrRegisterFragment.b b;
    public final /* synthetic */ d c;

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: yl.b$a$a, reason: collision with other inner class name */
        public class RunnableC0237a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ PopularEmailSuffix a;

            public RunnableC0237a(PopularEmailSuffix popularEmailSuffix) {
                this.a = popularEmailSuffix;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1136154674")) {
                    iSurgeon.surgeon$dispatch("-1136154674", new Object[]{this});
                } else {
                    b.this.b.c(this.a);
                }
            }
        }

        /* JADX INFO: renamed from: yl.b$a$b, reason: collision with other inner class name */
        public class RunnableC0238b implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public RunnableC0238b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1351358159")) {
                    iSurgeon.surgeon$dispatch("1351358159", new Object[]{this});
                } else {
                    b.this.b.b();
                }
            }
        }

        public a() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1967598204")) {
                iSurgeon.surgeon$dispatch("-1967598204", new Object[]{this});
            } else {
                b.this.c.a.post(new RunnableC0238b());
            }
        }

        public final void b(PopularEmailSuffix popularEmailSuffix) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "483977576")) {
                iSurgeon.surgeon$dispatch("483977576", new Object[]{this, popularEmailSuffix});
            } else {
                b.this.c.a.post(new RunnableC0237a(popularEmailSuffix));
            }
        }
    }

    public b(d dVar, String str, SkyLoginOrRegisterFragment.b bVar) {
        this.c = dVar;
        this.a = str;
        this.b = bVar;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-190231365")) {
            return iSurgeon.surgeon$dispatch("-190231365", new Object[]{this, bVar});
        }
        this.c.h(this.a, new a());
        return null;
    }
}
