package androidx.emoji2.text.flatbuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class Utf8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Utf8Safe f2855a;

    public static class UnpairedSurrogateException extends IllegalArgumentException {
        public UnpairedSurrogateException(int i12, int i13) {
            super(d.a(i12, i13, "Unpaired surrogate at index ", " of "));
        }
    }
}
