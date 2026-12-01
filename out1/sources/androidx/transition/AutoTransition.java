package androidx.transition;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        R(1);
        O(new Fade(2));
        O(new ChangeBounds());
        O(new Fade(1));
    }
}
