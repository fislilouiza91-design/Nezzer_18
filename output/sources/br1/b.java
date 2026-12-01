package br1;

import android.os.AsyncTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements ar1.a {

    public class a extends AsyncTask<Void, Void, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f6124a;

        public a(Runnable runnable) {
            this.f6124a = runnable;
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(Void[] voidArr) {
            this.f6124a.run();
            return null;
        }
    }

    @Override // ar1.a
    public final void execute(Runnable runnable) {
        new a(runnable).execute(new Void[0]);
    }
}
