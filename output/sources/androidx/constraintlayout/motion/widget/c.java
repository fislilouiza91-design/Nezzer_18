package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1435a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1436b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f1437c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap<String, ConstraintAttribute> f1438d;

    public abstract void a(HashSet<String> hashSet);

    public abstract void b(Context context, AttributeSet attributeSet);

    public void c(HashMap<String, Integer> map) {
    }
}
