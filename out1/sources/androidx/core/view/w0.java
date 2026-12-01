package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w0 implements kotlin.sequences.i<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1984a;

    public w0(ViewGroup viewGroup) {
        this.f1984a = viewGroup;
    }

    @NotNull
    public final Iterator<View> iterator() {
        ViewGroup viewGroup = this.f1984a;
        kotlin.jvm.internal.i.f(viewGroup, "<this>");
        return new x0(viewGroup);
    }
}
