package vf1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class d {

    public static class a extends d {
        public volatile boolean a;

        public final void a() {
            if (this.a) {
                throw new IllegalStateException("Already released");
            }
        }
    }
}
