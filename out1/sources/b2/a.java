package b2;

import android.view.View;
import androidx.core.view.z0;
import java.util.ArrayList;
import kotlin.collections.r;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.i;
import kotlin.sequences.j;
import kotlin.sequences.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@JvmName(name = "PoolingContainer")
public final class a {
    public static final void a(@NotNull View view) {
        i.f(view, "<this>");
        j jVarA = m.a(z0.a(view).a);
        while (jVarA.hasNext()) {
            View view2 = (View) jVarA.next();
            c cVar = (c) view2.getTag(2131365472);
            if (cVar == null) {
                cVar = new c();
                view2.setTag(2131365472, cVar);
            }
            ArrayList<b> arrayList = cVar.f4462a;
            for (int iF = r.f(arrayList); -1 < iF; iF--) {
                arrayList.get(iF).a();
            }
        }
    }
}
