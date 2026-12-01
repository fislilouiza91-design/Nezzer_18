package androidx.core.app;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.IconCompat;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class NotificationCompat$Action {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f1679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public IconCompat f1680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public final int f1683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f1684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final PendingIntent f1685g;

    @Retention(RetentionPolicy.SOURCE)
    public @interface SemanticAction {
    }

    public NotificationCompat$Action(@Nullable String str, @Nullable PendingIntent pendingIntent) {
        IconCompat iconCompatC = IconCompat.c(null, CodeInputView.EMPTY_TEXT, 2131231647);
        Bundle bundle = new Bundle();
        this.f1682d = true;
        this.f1680b = iconCompatC;
        if (iconCompatC.h() == 2) {
            this.f1683e = iconCompatC.e();
        }
        this.f1684f = v.b(str);
        this.f1685g = pendingIntent;
        this.f1679a = bundle;
        this.f1681c = true;
        this.f1682d = true;
    }

    @Nullable
    public final IconCompat a() {
        int i10;
        if (this.f1680b == null && (i10 = this.f1683e) != 0) {
            this.f1680b = IconCompat.c(null, CodeInputView.EMPTY_TEXT, i10);
        }
        return this.f1680b;
    }
}
