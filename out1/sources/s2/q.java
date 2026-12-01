package s2;

import android.view.ViewGroup;
import android.view.WindowId;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(18)
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowId f15741a;

    public q(@NonNull ViewGroup viewGroup) {
        this.f15741a = viewGroup.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof q) && ((q) obj).f15741a.equals(this.f15741a);
    }

    public final int hashCode() {
        return this.f15741a.hashCode();
    }
}
