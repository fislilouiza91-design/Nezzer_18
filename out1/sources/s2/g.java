package s2;

import android.taobao.windvane.extra.uc.v;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f15723b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15722a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<Transition> f15724c = new ArrayList<>();

    @Deprecated
    public g() {
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f15723b == gVar.f15723b && this.f15722a.equals(gVar.f15722a);
    }

    public final int hashCode() {
        return this.f15722a.hashCode() + (this.f15723b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbB = v.b("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbB.append(this.f15723b);
        sbB.append("\n");
        String strB = android.taobao.windvane.jsbridge.api.d.b(sbB.toString(), "    values:");
        HashMap map = this.f15722a;
        for (String str : map.keySet()) {
            strB = strB + "    " + str + ": " + map.get(str) + "\n";
        }
        return strB;
    }

    public g(@NonNull View view) {
        this.f15723b = view;
    }
}
