package a50;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.aliexpress.module.view.im.ImOfficialMessageListActivity;
import com.google.android.material.internal.s;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements s.b, xi1.a {
    public static Integer c(int i12, HashMap map, Integer num, int i13) {
        map.put(num, Integer.valueOf(i12));
        return Integer.valueOf(i13);
    }

    public static String d(StringBuilder sb2, long j12, String str) {
        sb2.append(j12);
        sb2.append(str);
        return sb2.toString();
    }

    @Override // xi1.a
    public Object a(xi1.g gVar) {
        return FcmBroadcastProcessor.lambda$bindToMessagingService$3(gVar);
    }

    @Override // com.google.android.material.internal.s.b
    public WindowInsetsCompat b(View view, WindowInsetsCompat windowInsetsCompat, s.c cVar) {
        return ImOfficialMessageListActivity.p(view, windowInsetsCompat, cVar);
    }
}
