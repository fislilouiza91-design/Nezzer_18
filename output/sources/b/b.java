package b;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.module.launcher.biz.task.InitTLog;
import com.aliexpress.module.view.im.ImConversationDetailActivity;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements q31.b.a, g0 {
    public static String a(String str, String str2, String str3, StringBuilder sb2) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static void b(String str, int i12, EventCenter eventCenter) {
        eventCenter.d(EventBean.build(EventType.build(str, i12)));
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        String str = ImConversationDetailActivity.ACTION_UPDATE_ISPUSH;
        WindowInsetsCompat.k kVar = windowInsetsCompat.f2439a;
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), Math.max(kVar.f(2).f63597d, kVar.f(8).f63597d));
        return windowInsetsCompat;
    }

    @Override // q31.b.a
    public void onFinished() {
        InitTLog.m110onExcute$lambda0();
    }
}
