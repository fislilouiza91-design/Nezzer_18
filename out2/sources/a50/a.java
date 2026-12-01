package a50;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.aliexpress.module.view.im.ImOfficialMessageListActivity;
import com.google.android.material.internal.s;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements s.b, xi1.a {
    public static Integer c(int i, HashMap map, Integer num, int i2) {
        map.put(num, Integer.valueOf(i));
        return Integer.valueOf(i2);
    }

    public static String d(StringBuilder sb, long j, String str) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public Object a(xi1.g gVar) {
        return FcmBroadcastProcessor.c(gVar);
    }

    public WindowInsetsCompat b(View view, WindowInsetsCompat windowInsetsCompat, s.c cVar) {
        return ImOfficialMessageListActivity.p(view, windowInsetsCompat, cVar);
    }
}
