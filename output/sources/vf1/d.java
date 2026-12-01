package vf1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class d {

    public static class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile boolean f71465a;

        public final void a() {
            if (this.f71465a) {
                throw new IllegalStateException("Already released");
            }
        }
    }
}
