package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.parser.JSONToken;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v {
    public boolean A;

    @Deprecated
    public final ArrayList<String> B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final Context f1734a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f1738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f1739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f1740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PendingIntent f1741h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f1742i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1743j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1744k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public x f1746m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f1747n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f1749p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Bundle f1750q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public RemoteViews f1753t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public RemoteViews f1754u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public RemoteViews f1755v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f1756w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f1757x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f1758y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Notification f1759z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final ArrayList<NotificationCompat$Action> f1735b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final ArrayList<d0> f1736c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<NotificationCompat$Action> f1737d = new ArrayList<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1745l = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1748o = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1751r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1752s = 0;

    @RequiresApi(JSONToken.SET)
    public static class a {
        @DoNotInline
        public static AudioAttributes a(AudioAttributes.Builder builder) {
            return builder.build();
        }

        @DoNotInline
        public static AudioAttributes.Builder b() {
            return new AudioAttributes.Builder();
        }

        @DoNotInline
        public static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i10) {
            return builder.setContentType(i10);
        }

        @DoNotInline
        public static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i10) {
            return builder.setLegacyStreamType(i10);
        }

        @DoNotInline
        public static AudioAttributes.Builder e(AudioAttributes.Builder builder, int i10) {
            return builder.setUsage(i10);
        }
    }

    public v(@NonNull Context context, @NonNull String str) {
        Notification notification = new Notification();
        this.f1759z = notification;
        this.f1734a = context;
        this.f1756w = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f1744k = 0;
        this.B = new ArrayList<>();
        this.f1758y = true;
    }

    @Nullable
    public static CharSequence b(@Nullable CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    @NonNull
    public final Notification a() {
        Notification notificationA;
        Bundle bundle;
        RemoteViews remoteViewsG;
        RemoteViews remoteViewsE;
        y yVar = new y(this);
        v vVar = yVar.f1766c;
        x xVar = vVar.f1746m;
        if (xVar != null) {
            xVar.a(yVar);
        }
        RemoteViews remoteViewsF = xVar != null ? xVar.f() : null;
        int i10 = Build.VERSION.SDK_INT;
        Notification.Builder builder = yVar.f1765b;
        if (i10 >= 26) {
            notificationA = y.a.a(builder);
        } else {
            int i11 = yVar.f1770g;
            if (i10 >= 24) {
                notificationA = y.a.a(builder);
                if (i11 != 0) {
                    if (y.d.f(notificationA) != null && (notificationA.flags & 512) != 0 && i11 == 2) {
                        y.a(notificationA);
                    }
                    if (y.d.f(notificationA) != null && (notificationA.flags & 512) == 0 && i11 == 1) {
                        y.a(notificationA);
                    }
                }
            } else {
                y.c.a(builder, yVar.f1769f);
                Notification notificationA2 = y.a.a(builder);
                RemoteViews remoteViews = yVar.f1767d;
                if (remoteViews != null) {
                    notificationA2.contentView = remoteViews;
                }
                RemoteViews remoteViews2 = yVar.f1768e;
                if (remoteViews2 != null) {
                    notificationA2.bigContentView = remoteViews2;
                }
                RemoteViews remoteViews3 = yVar.f1771h;
                if (remoteViews3 != null) {
                    notificationA2.headsUpContentView = remoteViews3;
                }
                if (i11 != 0) {
                    if (y.d.f(notificationA2) != null && (notificationA2.flags & 512) != 0 && i11 == 2) {
                        y.a(notificationA2);
                    }
                    if (y.d.f(notificationA2) != null && (notificationA2.flags & 512) == 0 && i11 == 1) {
                        y.a(notificationA2);
                    }
                }
                notificationA = notificationA2;
            }
        }
        if (remoteViewsF != null) {
            notificationA.contentView = remoteViewsF;
        } else {
            RemoteViews remoteViews4 = vVar.f1753t;
            if (remoteViews4 != null) {
                notificationA.contentView = remoteViews4;
            }
        }
        if (xVar != null && (remoteViewsE = xVar.e()) != null) {
            notificationA.bigContentView = remoteViewsE;
        }
        if (xVar != null && (remoteViewsG = vVar.f1746m.g()) != null) {
            notificationA.headsUpContentView = remoteViewsG;
        }
        if (xVar != null && (bundle = notificationA.extras) != null) {
            if (xVar.f1763d) {
                bundle.putCharSequence("android.summaryText", xVar.f1762c);
            }
            CharSequence charSequence = xVar.f1761b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", xVar.d());
        }
        return notificationA;
    }

    @NonNull
    public final void c(boolean z10) {
        g(16, z10);
    }

    @NonNull
    public final void d(@Nullable CharSequence charSequence) {
        this.f1739f = b(charSequence);
    }

    @NonNull
    public final void e(@Nullable CharSequence charSequence) {
        this.f1738e = b(charSequence);
    }

    @NonNull
    public final void f(int i10) {
        Notification notification = this.f1759z;
        notification.defaults = i10;
        if ((i10 & 4) != 0) {
            notification.flags |= 1;
        }
    }

    public final void g(int i10, boolean z10) {
        Notification notification = this.f1759z;
        if (z10) {
            notification.flags = i10 | notification.flags;
        } else {
            notification.flags = (~i10) & notification.flags;
        }
    }

    @NonNull
    public final void h(@Nullable Bitmap bitmap) {
        if (bitmap != null && Build.VERSION.SDK_INT < 27) {
            Resources resources = this.f1734a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(2131165499);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(2131165498);
            if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
            }
        }
        this.f1742i = bitmap;
    }

    @NonNull
    public final void i(@Nullable Uri uri) {
        Notification notification = this.f1759z;
        notification.sound = uri;
        notification.audioStreamType = -1;
        notification.audioAttributes = a.a(a.e(a.c(a.b(), 4), 5));
    }

    @NonNull
    public final void j(@Nullable x xVar) {
        if (this.f1746m != xVar) {
            this.f1746m = xVar;
            if (xVar.f1760a != this) {
                xVar.f1760a = this;
                j(xVar);
            }
        }
    }

    @NonNull
    public final void k(@Nullable CharSequence charSequence) {
        this.f1759z.tickerText = b(charSequence);
    }
}
