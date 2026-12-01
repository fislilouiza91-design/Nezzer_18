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
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v {
    public boolean A;

    @Deprecated
    public final ArrayList<String> B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final Context f2262a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f2266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f2267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f2268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PendingIntent f2269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f2270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2271j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2272k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public x f2274m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f2275n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f2277p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Bundle f2278q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public RemoteViews f2281t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public RemoteViews f2282u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public RemoteViews f2283v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f2284w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f2285x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f2286y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Notification f2287z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final ArrayList<NotificationCompat$Action> f2263b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final ArrayList<d0> f2264c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<NotificationCompat$Action> f2265d = new ArrayList<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2273l = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2276o = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2279r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2280s = 0;

    @RequiresApi(21)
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
        public static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i12) {
            return builder.setContentType(i12);
        }

        @DoNotInline
        public static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i12) {
            return builder.setLegacyStreamType(i12);
        }

        @DoNotInline
        public static AudioAttributes.Builder e(AudioAttributes.Builder builder, int i12) {
            return builder.setUsage(i12);
        }
    }

    public v(@NonNull Context context, @NonNull String str) {
        Notification notification = new Notification();
        this.f2287z = notification;
        this.f2262a = context;
        this.f2284w = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f2272k = 0;
        this.B = new ArrayList<>();
        this.f2286y = true;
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
        v vVar = yVar.f2294c;
        x xVar = vVar.f2274m;
        if (xVar != null) {
            xVar.a(yVar);
        }
        RemoteViews remoteViewsF = xVar != null ? xVar.f() : null;
        int i12 = Build.VERSION.SDK_INT;
        Notification.Builder builder = yVar.f2293b;
        if (i12 >= 26) {
            notificationA = y.a.a(builder);
        } else {
            int i13 = yVar.f2298g;
            if (i12 >= 24) {
                notificationA = y.a.a(builder);
                if (i13 != 0) {
                    if (y.d.f(notificationA) != null && (notificationA.flags & 512) != 0 && i13 == 2) {
                        y.a(notificationA);
                    }
                    if (y.d.f(notificationA) != null && (notificationA.flags & 512) == 0 && i13 == 1) {
                        y.a(notificationA);
                    }
                }
            } else {
                y.c.a(builder, yVar.f2297f);
                Notification notificationA2 = y.a.a(builder);
                RemoteViews remoteViews = yVar.f2295d;
                if (remoteViews != null) {
                    notificationA2.contentView = remoteViews;
                }
                RemoteViews remoteViews2 = yVar.f2296e;
                if (remoteViews2 != null) {
                    notificationA2.bigContentView = remoteViews2;
                }
                RemoteViews remoteViews3 = yVar.f2299h;
                if (remoteViews3 != null) {
                    notificationA2.headsUpContentView = remoteViews3;
                }
                if (i13 != 0) {
                    if (y.d.f(notificationA2) != null && (notificationA2.flags & 512) != 0 && i13 == 2) {
                        y.a(notificationA2);
                    }
                    if (y.d.f(notificationA2) != null && (notificationA2.flags & 512) == 0 && i13 == 1) {
                        y.a(notificationA2);
                    }
                }
                notificationA = notificationA2;
            }
        }
        if (remoteViewsF != null) {
            notificationA.contentView = remoteViewsF;
        } else {
            RemoteViews remoteViews4 = vVar.f2281t;
            if (remoteViews4 != null) {
                notificationA.contentView = remoteViews4;
            }
        }
        if (xVar != null && (remoteViewsE = xVar.e()) != null) {
            notificationA.bigContentView = remoteViewsE;
        }
        if (xVar != null && (remoteViewsG = vVar.f2274m.g()) != null) {
            notificationA.headsUpContentView = remoteViewsG;
        }
        if (xVar != null && (bundle = notificationA.extras) != null) {
            if (xVar.f2291d) {
                bundle.putCharSequence("android.summaryText", xVar.f2290c);
            }
            CharSequence charSequence = xVar.f2289b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", xVar.d());
        }
        return notificationA;
    }

    @NonNull
    public final void c(boolean z12) {
        g(16, z12);
    }

    @NonNull
    public final void d(@Nullable CharSequence charSequence) {
        this.f2267f = b(charSequence);
    }

    @NonNull
    public final void e(@Nullable CharSequence charSequence) {
        this.f2266e = b(charSequence);
    }

    @NonNull
    public final void f(int i12) {
        Notification notification = this.f2287z;
        notification.defaults = i12;
        if ((i12 & 4) != 0) {
            notification.flags |= 1;
        }
    }

    public final void g(int i12, boolean z12) {
        Notification notification = this.f2287z;
        if (z12) {
            notification.flags = i12 | notification.flags;
        } else {
            notification.flags = (~i12) & notification.flags;
        }
    }

    @NonNull
    public final void h(@Nullable Bitmap bitmap) {
        if (bitmap != null && Build.VERSION.SDK_INT < 27) {
            Resources resources = this.f2262a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(2131165499);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(2131165498);
            if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
            }
        }
        this.f2270i = bitmap;
    }

    @NonNull
    public final void i(@Nullable Uri uri) {
        Notification notification = this.f2287z;
        notification.sound = uri;
        notification.audioStreamType = -1;
        notification.audioAttributes = a.a(a.e(a.c(a.b(), 4), 5));
    }

    @NonNull
    public final void j(@Nullable x xVar) {
        if (this.f2274m != xVar) {
            this.f2274m = xVar;
            if (xVar.f2288a != this) {
                xVar.f2288a = this;
                j(xVar);
            }
        }
    }

    @NonNull
    public final void k(@Nullable CharSequence charSequence) {
        this.f2287z.tickerText = b(charSequence);
    }
}
