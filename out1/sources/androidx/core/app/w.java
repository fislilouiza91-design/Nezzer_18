package androidx.core.app;

import android.app.Notification;
import android.content.res.Resources;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import java.text.NumberFormat;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w extends x {

    @RequiresApi(15)
    public static class a {
        @DoNotInline
        public static void a(RemoteViews remoteViews, int i10, CharSequence charSequence) {
            remoteViews.setContentDescription(i10, charSequence);
        }
    }

    @RequiresApi(16)
    public static class b {
        @DoNotInline
        public static Notification.Builder a(Notification.Builder builder, Object obj) {
            return builder.setStyle((Notification.Style) obj);
        }
    }

    @RequiresApi(24)
    public static class c {
        @DoNotInline
        public static Notification.DecoratedCustomViewStyle a() {
            return new Notification.DecoratedCustomViewStyle();
        }
    }

    @Override // androidx.core.app.x
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final void a(y yVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            b.a(yVar.f1765b, c.a());
        }
    }

    @Override // androidx.core.app.x
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final String d() {
        return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
    }

    @Override // androidx.core.app.x
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final RemoteViews e() {
        if (Build.VERSION.SDK_INT >= 24) {
            return null;
        }
        v vVar = this.f1760a;
        RemoteViews remoteViews = vVar.f1754u;
        if (remoteViews == null) {
            remoteViews = vVar.f1753t;
        }
        if (remoteViews == null) {
            return null;
        }
        return h(remoteViews, true);
    }

    @Override // androidx.core.app.x
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final RemoteViews f() {
        RemoteViews remoteViews;
        if (Build.VERSION.SDK_INT < 24 && (remoteViews = this.f1760a.f1753t) != null) {
            return h(remoteViews, false);
        }
        return null;
    }

    @Override // androidx.core.app.x
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final RemoteViews g() {
        if (Build.VERSION.SDK_INT >= 24) {
            return null;
        }
        v vVar = this.f1760a;
        RemoteViews remoteViews = vVar.f1755v;
        RemoteViews remoteViews2 = remoteViews != null ? remoteViews : vVar.f1753t;
        if (remoteViews == null) {
            return null;
        }
        return h(remoteViews2, true);
    }

    public final RemoteViews h(RemoteViews remoteViews, boolean z10) {
        boolean z11;
        boolean z12;
        ArrayList arrayList;
        int iMin;
        Resources resources = this.f1760a.f1734a.getResources();
        RemoteViews remoteViews2 = new RemoteViews(this.f1760a.f1734a.getPackageName(), 2131560311);
        v vVar = this.f1760a;
        int i10 = vVar.f1744k;
        if (vVar.f1742i != null) {
            remoteViews2.setViewVisibility(2131363849, 0);
            remoteViews2.setImageViewBitmap(2131363849, this.f1760a.f1742i);
            if (this.f1760a.f1759z.icon != 0) {
                int dimensionPixelSize = resources.getDimensionPixelSize(2131166259);
                int dimensionPixelSize2 = dimensionPixelSize - (resources.getDimensionPixelSize(2131166261) * 2);
                v vVar2 = this.f1760a;
                remoteViews2.setImageViewBitmap(2131365826, c(vVar2.f1759z.icon, dimensionPixelSize, dimensionPixelSize2, vVar2.f1751r));
                remoteViews2.setViewVisibility(2131365826, 0);
            }
        } else if (vVar.f1759z.icon != 0) {
            remoteViews2.setViewVisibility(2131363849, 0);
            int dimensionPixelSize3 = resources.getDimensionPixelSize(2131166256) - resources.getDimensionPixelSize(2131166251);
            int dimensionPixelSize4 = resources.getDimensionPixelSize(2131166262);
            v vVar3 = this.f1760a;
            remoteViews2.setImageViewBitmap(2131363849, c(vVar3.f1759z.icon, dimensionPixelSize3, dimensionPixelSize4, vVar3.f1751r));
        }
        CharSequence charSequence = this.f1760a.f1738e;
        if (charSequence != null) {
            remoteViews2.setTextViewText(2131366812, charSequence);
        }
        CharSequence charSequence2 = this.f1760a.f1739f;
        boolean z13 = true;
        if (charSequence2 != null) {
            remoteViews2.setTextViewText(2131366744, charSequence2);
            z11 = true;
        } else {
            z11 = false;
        }
        this.f1760a.getClass();
        if (this.f1760a.f1743j > 0) {
            if (this.f1760a.f1743j > resources.getInteger(2131427370)) {
                remoteViews2.setTextViewText(2131363945, resources.getString(2131891169));
            } else {
                remoteViews2.setTextViewText(2131363945, NumberFormat.getIntegerInstance().format(this.f1760a.f1743j));
            }
            remoteViews2.setViewVisibility(2131363945, 0);
            z12 = true;
            z11 = true;
        } else {
            remoteViews2.setViewVisibility(2131363945, 8);
            z12 = false;
        }
        this.f1760a.getClass();
        v vVar4 = this.f1760a;
        if ((vVar4.f1745l ? vVar4.f1759z.when : 0L) != 0) {
            vVar4.getClass();
            remoteViews2.setViewVisibility(2131366800, 0);
            v vVar5 = this.f1760a;
            remoteViews2.setLong(2131366800, "setTime", vVar5.f1745l ? vVar5.f1759z.when : 0L);
            z12 = true;
        }
        remoteViews2.setViewVisibility(2131365831, z12 ? 0 : 8);
        remoteViews2.setViewVisibility(2131364540, z11 ? 0 : 8);
        remoteViews2.removeAllViews(2131361937);
        ArrayList<NotificationCompat$Action> arrayList2 = this.f1760a.f1735b;
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (NotificationCompat$Action notificationCompat$Action : arrayList2) {
                notificationCompat$Action.getClass();
                arrayList3.add(notificationCompat$Action);
            }
            arrayList = arrayList3;
        }
        if (!z10 || arrayList == null || (iMin = Math.min(arrayList.size(), 3)) <= 0) {
            z13 = false;
        } else {
            for (int i11 = 0; i11 < iMin; i11++) {
                NotificationCompat$Action notificationCompat$Action2 = (NotificationCompat$Action) arrayList.get(i11);
                boolean z14 = notificationCompat$Action2.f1685g == null;
                RemoteViews remoteViews3 = new RemoteViews(this.f1760a.f1734a.getPackageName(), z14 ? 2131560301 : 2131560299);
                IconCompat iconCompatA = notificationCompat$Action2.a();
                if (iconCompatA != null) {
                    remoteViews3.setImageViewBitmap(2131361923, b(iconCompatA, 2131100836, 0));
                }
                CharSequence charSequence3 = notificationCompat$Action2.f1684f;
                remoteViews3.setTextViewText(2131361931, charSequence3);
                if (!z14) {
                    remoteViews3.setOnClickPendingIntent(2131361918, notificationCompat$Action2.f1685g);
                }
                a.a(remoteViews3, 2131361918, charSequence3);
                remoteViews2.addView(2131361937, remoteViews3);
            }
        }
        int i12 = z13 ? 0 : 8;
        remoteViews2.setViewVisibility(2131361937, i12);
        remoteViews2.setViewVisibility(2131361921, i12);
        remoteViews2.setViewVisibility(2131366812, 8);
        remoteViews2.setViewVisibility(2131366746, 8);
        remoteViews2.setViewVisibility(2131366744, 8);
        remoteViews2.removeAllViews(2131365224);
        remoteViews2.addView(2131365224, remoteViews.clone());
        remoteViews2.setViewVisibility(2131365224, 0);
        Resources resources2 = this.f1760a.f1734a.getResources();
        int dimensionPixelSize5 = resources2.getDimensionPixelSize(2131166264);
        int dimensionPixelSize6 = resources2.getDimensionPixelSize(2131166265);
        float f10 = resources2.getConfiguration().fontScale;
        if (f10 < 1.0f) {
            f10 = 1.0f;
        } else if (f10 > 1.3f) {
            f10 = 1.3f;
        }
        float f11 = (f10 - 1.0f) / 0.29999995f;
        x.a.b(remoteViews2, 2131365225, 0, Math.round((f11 * dimensionPixelSize6) + ((1.0f - f11) * dimensionPixelSize5)), 0, 0);
        return remoteViews2;
    }
}
