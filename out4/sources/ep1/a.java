package ep1;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.lazada.msg.ui.quickandautoreply.AutoReplySettingActivity;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements g0, zg0.c {
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int i = AutoReplySettingActivity.REQ_CODE;
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), windowInsetsCompat.a.f(2).d);
        return windowInsetsCompat;
    }

    public void onConfigUpdate(String str, Map map) {
        y41.f.b(str, map);
    }
}
