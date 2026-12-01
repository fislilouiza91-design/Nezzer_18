package jp1;

import android.media.MediaMetadataRetriever;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.lock.AsyncToSyncLock;
import com.taobao.message.kit.util.Env;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AsyncToSyncLock f57129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f57130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String[] f57131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j.b f57132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f57133e;

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f57134a;

        /* JADX INFO: renamed from: jp1.i$a$a, reason: collision with other inner class name */
        public class RunnableC0668a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public RunnableC0668a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2102986320")) {
                    iSurgeon.surgeon$dispatch("-2102986320", new Object[]{this});
                } else {
                    i.this.f57129a.tryNotify();
                }
            }
        }

        public a(String str) {
            this.f57134a = str;
        }

        public final void a(float f12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1581804592")) {
                iSurgeon.surgeon$dispatch("1581804592", new Object[]{this, Float.valueOf(f12)});
            } else if (Float.compare(f12, 1.0f) == 0) {
                i iVar = i.this;
                iVar.f57131c[0] = this.f57134a;
                iVar.f57132d.f57144a = true;
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0668a(), 500L);
            }
        }
    }

    public i(j jVar, AsyncToSyncLock asyncToSyncLock, String str, String[] strArr, j.b bVar) {
        this.f57133e = jVar;
        this.f57129a = asyncToSyncLock;
        this.f57130b = str;
        this.f57131c = strArr;
        this.f57132d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1231650986")) {
            iSurgeon.surgeon$dispatch("-1231650986", new Object[]{this});
            return;
        }
        try {
            File file = new File(Env.getApplication().getCacheDir(), "compress-files");
            if (!file.exists() && !file.mkdirs()) {
                this.f57129a.tryNotify();
                return;
            }
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(this.f57130b);
            int i12 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i13 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i14 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
            mediaMetadataRetriever.release();
            int[] iArrA = j.a(this.f57133e, i12, i13, i14);
            if (iArrA == null) {
                this.f57131c[0] = this.f57130b;
                this.f57132d.f57144a = true;
                this.f57129a.tryNotify();
                return;
            }
            String absolutePath = new File(file, System.currentTimeMillis() + ".mp4").getAbsolutePath();
            Env.getApplication();
            yp1.d dVar = new yp1.d();
            String str = this.f57130b;
            pl1.e eVar = new pl1.e();
            eVar.f65803a = str;
            dVar.f74812a = eVar;
            dVar.f74813b = absolutePath;
            dVar.f74814c = Integer.valueOf(iArrA[0]);
            dVar.f74815d = Integer.valueOf(iArrA[1]);
            dVar.f74816e = Integer.valueOf(iArrA[2]);
            dVar.f74818g = new a(absolutePath);
            dVar.a();
        } catch (Exception e12) {
            e12.printStackTrace();
            this.f57129a.tryNotify();
        }
    }
}
