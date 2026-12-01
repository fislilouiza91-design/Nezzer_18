package androidx.core.app;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t extends x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IconCompat f1728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IconCompat f1729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1730g;

    @RequiresApi(16)
    public static class a {
        @DoNotInline
        public static Notification.BigPictureStyle a(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
            return bigPictureStyle.bigPicture(bitmap);
        }

        @DoNotInline
        public static Notification.BigPictureStyle b(Notification.Builder builder) {
            return new Notification.BigPictureStyle(builder);
        }

        @DoNotInline
        public static Notification.BigPictureStyle c(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
            return bigPictureStyle.setBigContentTitle(charSequence);
        }

        @RequiresApi(16)
        public static void d(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
            bigPictureStyle.bigLargeIcon(bitmap);
        }

        @RequiresApi(16)
        public static void e(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
            bigPictureStyle.setSummaryText(charSequence);
        }
    }

    @RequiresApi(23)
    public static class b {
        @RequiresApi(23)
        public static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
            bigPictureStyle.bigLargeIcon(icon);
        }
    }

    @RequiresApi(31)
    public static class c {
        @RequiresApi(31)
        public static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
            bigPictureStyle.bigPicture(icon);
        }

        @RequiresApi(31)
        public static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
            bigPictureStyle.setContentDescription(charSequence);
        }

        @RequiresApi(31)
        public static void c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
            bigPictureStyle.showBigPictureWhenCollapsed(z10);
        }
    }

    @Override // androidx.core.app.x
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final void a(y yVar) {
        int i10 = Build.VERSION.SDK_INT;
        Notification.BigPictureStyle bigPictureStyleC = a.c(a.b(yVar.f1765b), this.f1761b);
        IconCompat iconCompat = this.f1728e;
        Context context = yVar.f1764a;
        if (iconCompat != null) {
            if (i10 >= 31) {
                c.a(bigPictureStyleC, iconCompat.k(context));
            } else if (iconCompat.h() == 1) {
                bigPictureStyleC = a.a(bigPictureStyleC, this.f1728e.d());
            }
        }
        if (this.f1730g) {
            IconCompat iconCompat2 = this.f1729f;
            if (iconCompat2 == null) {
                a.d(bigPictureStyleC, null);
            } else if (i10 >= 23) {
                b.a(bigPictureStyleC, iconCompat2.k(context));
            } else if (iconCompat2.h() == 1) {
                a.d(bigPictureStyleC, this.f1729f.d());
            } else {
                a.d(bigPictureStyleC, null);
            }
        }
        if (this.f1763d) {
            a.e(bigPictureStyleC, this.f1762c);
        }
        if (i10 >= 31) {
            c.c(bigPictureStyleC, false);
            c.b(bigPictureStyleC, null);
        }
    }

    @Override // androidx.core.app.x
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final String d() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
