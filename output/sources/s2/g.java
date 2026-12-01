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
    public final View f67821b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f67820a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<Transition> f67822c = new ArrayList<>();

    @Deprecated
    public g() {
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f67821b == gVar.f67821b && this.f67820a.equals(gVar.f67820a);
    }

    public final int hashCode() {
        return this.f67820a.hashCode() + (this.f67821b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbB = v.b("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbB.append(this.f67821b);
        sbB.append("\n");
        String strB = android.taobao.windvane.jsbridge.api.d.b(sbB.toString(), "    values:");
        HashMap map = this.f67820a;
        for (String str : map.keySet()) {
            strB = strB + "    " + str + ": " + map.get(str) + "\n";
        }
        return strB;
    }

    public g(@NonNull View view) {
        this.f67821b = view;
    }
}
