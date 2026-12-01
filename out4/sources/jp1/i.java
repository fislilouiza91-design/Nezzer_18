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
    public final /* synthetic */ AsyncToSyncLock a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String[] c;
    public final /* synthetic */ j.b d;
    public final /* synthetic */ j e;

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        /* JADX INFO: renamed from: jp1.i$a$a, reason: collision with other inner class name */
        public class RunnableC0093a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public RunnableC0093a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2102986320")) {
                    iSurgeon.surgeon$dispatch("-2102986320", new Object[]{this});
                } else {
                    i.this.a.tryNotify();
                }
            }
        }

        public a(String str) {
            this.a = str;
        }

        public final void a(float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1581804592")) {
                iSurgeon.surgeon$dispatch("1581804592", new Object[]{this, Float.valueOf(f)});
            } else if (Float.compare(f, 1.0f) == 0) {
                i iVar = i.this;
                iVar.c[0] = this.a;
                iVar.d.a = true;
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0093a(), 500L);
            }
        }
    }

    public i(j jVar, AsyncToSyncLock asyncToSyncLock, String str, String[] strArr, j.b bVar) {
        this.e = jVar;
        this.a = asyncToSyncLock;
        this.b = str;
        this.c = strArr;
        this.d = bVar;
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
                this.a.tryNotify();
                return;
            }
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(this.b);
            int i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(20));
            mediaMetadataRetriever.release();
            int[] iArrA = j.a(this.e, i, i2, i3);
            if (iArrA == null) {
                this.c[0] = this.b;
                this.d.a = true;
                this.a.tryNotify();
                return;
            }
            String absolutePath = new File(file, System.currentTimeMillis() + ".mp4").getAbsolutePath();
            Env.getApplication();
            yp1.d dVar = new yp1.d();
            String str = this.b;
            pl1.e eVar = new pl1.e();
            eVar.a = str;
            dVar.a = eVar;
            dVar.b = absolutePath;
            dVar.c = Integer.valueOf(iArrA[0]);
            dVar.d = Integer.valueOf(iArrA[1]);
            dVar.e = Integer.valueOf(iArrA[2]);
            dVar.g = new a(absolutePath);
            dVar.a();
        } catch (Exception e) {
            e.printStackTrace();
            this.a.tryNotify();
        }
    }
}
