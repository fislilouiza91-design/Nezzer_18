package androidx.emoji2.text.flatbuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class Utf8Safe extends Utf8 {

    public static class UnpairedSurrogateException extends IllegalArgumentException {
        public UnpairedSurrogateException(int i12, int i13) {
            super(d.a(i12, i13, "Unpaired surrogate at index ", " of "));
        }
    }
}
