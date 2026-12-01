package br1;

import android.os.AsyncTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements ar1.a {

    public class a extends AsyncTask<Void, Void, Void> {
        public final /* synthetic */ Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(Void[] voidArr) {
            this.a.run();
            return null;
        }
    }

    @Override // ar1.a
    public final void execute(Runnable runnable) {
        new a(runnable).execute(new Void[0]);
    }
}
