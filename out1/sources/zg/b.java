package zg;

import aj1.j;
import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.n0;
import com.aliexpress.module.push.service.PushServiceImpl;
import dh.t;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public PopupWindow f17467a;

    public static void a(Activity activity, b bVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "314022509")) {
            iSurgeon.surgeon$dispatch("314022509", new Object[]{activity, bVar, view});
            return;
        }
        i.f(bVar, "this$0");
        PushServiceImpl.toPermissionSetting(activity);
        j.c((String) null, "Notification_Pop_Go_Click", (Map) null);
        PopupWindow popupWindow = bVar.f17467a;
        if (popupWindow == null) {
            return;
        }
        popupWindow.dismiss();
    }

    public static void b(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-522108839")) {
            iSurgeon.surgeon$dispatch("-522108839", new Object[]{bVar});
            return;
        }
        i.f(bVar, "this$0");
        PopupWindow popupWindow = bVar.f17467a;
        if (popupWindow == null) {
            return;
        }
        popupWindow.dismiss();
    }

    public static void c(b bVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "672768378")) {
            iSurgeon.surgeon$dispatch("672768378", new Object[]{bVar, view});
            return;
        }
        i.f(bVar, "this$0");
        j.c((String) null, "Notification_Pop_Cross_Click", (Map) null);
        PopupWindow popupWindow = bVar.f17467a;
        if (popupWindow == null) {
            return;
        }
        popupWindow.dismiss();
    }

    public final void d(@NotNull Activity activity, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1189767078")) {
            iSurgeon.surgeon$dispatch("1189767078", new Object[]{this, activity, str, str2, str3, str4});
            return;
        }
        View viewInflate = LayoutInflater.from(activity).inflate(2131560923, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(2131362568);
        ImageView imageView = (ImageView) viewInflate.findViewById(2131362807);
        j.i("Page_Push", "Notification_Pop_Exposure", new HashMap());
        if (!TextUtils.isEmpty(str)) {
            ((TextView) viewInflate.findViewById(2131366812)).setText(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            ((TextView) viewInflate.findViewById(2131363068)).setText(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            textView.setText(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            ((RemoteImageView) viewInflate.findViewById(2131363901)).load(str4);
        }
        textView.setOnClickListener(new sw0.a(activity, this, 1));
        imageView.setOnClickListener(new n0(this, 5));
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        this.f17467a = popupWindow;
        popupWindow.showAtLocation(activity.getWindow().getDecorView(), 80, 0, 0);
        PopupWindow popupWindow2 = this.f17467a;
        if (popupWindow2 != null) {
            popupWindow2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: zg.a
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    b.b(this.f17466a);
                }
            });
        }
        t.a("NotificationCloseGuideView");
    }
}
