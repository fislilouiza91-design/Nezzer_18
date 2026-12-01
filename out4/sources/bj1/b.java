package bj1;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.h;
import java.util.WeakHashMap;
import v1.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements a0 {
    public final /* synthetic */ SwipeDismissBehavior a;

    public b(SwipeDismissBehavior swipeDismissBehavior) {
        this.a = swipeDismissBehavior;
    }

    public final boolean a(@NonNull View view) {
        SwipeDismissBehavior swipeDismissBehavior = this.a;
        if (!swipeDismissBehavior.y(view)) {
            return false;
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        boolean z = ViewCompat.e.d(view) == 1;
        int i = swipeDismissBehavior.d;
        ViewCompat.i((!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth(), view);
        view.setAlpha(BitmapDescriptorFactory.HUE_RED);
        h hVar = swipeDismissBehavior.b;
        if (hVar != null) {
            hVar.a(view);
        }
        return true;
    }
}
