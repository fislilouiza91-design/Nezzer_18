package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Notification.Builder f1765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f1766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RemoteViews f1767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RemoteViews f1768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f1769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RemoteViews f1771h;

    @RequiresApi(16)
    public static class a {
        @DoNotInline
        public static Notification a(Notification.Builder builder) {
            return builder.build();
        }

        @DoNotInline
        public static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setPriority(i10);
        }

        @DoNotInline
        public static Notification.Builder c(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSubText(charSequence);
        }

        @DoNotInline
        public static Notification.Builder d(Notification.Builder builder, boolean z10) {
            return builder.setUsesChronometer(z10);
        }
    }

    @RequiresApi(JSONToken.COLON)
    public static class b {
        @DoNotInline
        public static Notification.Builder a(Notification.Builder builder, boolean z10) {
            return builder.setShowWhen(z10);
        }
    }

    @RequiresApi(19)
    public static class c {
        @DoNotInline
        public static Notification.Builder a(Notification.Builder builder, Bundle bundle) {
            return builder.setExtras(bundle);
        }
    }

    @RequiresApi(20)
    public static class d {
        @DoNotInline
        public static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        @DoNotInline
        public static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        @DoNotInline
        public static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        @DoNotInline
        public static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        @DoNotInline
        public static Notification.Action.Builder e(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i10, charSequence, pendingIntent);
        }

        @DoNotInline
        public static String f(Notification notification) {
            return notification.getGroup();
        }

        @DoNotInline
        public static Notification.Builder g(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        @DoNotInline
        public static Notification.Builder h(Notification.Builder builder, boolean z10) {
            return builder.setGroupSummary(z10);
        }

        @DoNotInline
        public static Notification.Builder i(Notification.Builder builder, boolean z10) {
            return builder.setLocalOnly(z10);
        }

        @DoNotInline
        public static Notification.Builder j(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    @RequiresApi(JSONToken.SET)
    public static class e {
        @DoNotInline
        public static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        @DoNotInline
        public static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        @DoNotInline
        public static Notification.Builder c(Notification.Builder builder, int i10) {
            return builder.setColor(i10);
        }

        @DoNotInline
        public static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        @DoNotInline
        public static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        @DoNotInline
        public static Notification.Builder f(Notification.Builder builder, int i10) {
            return builder.setVisibility(i10);
        }
    }

    @RequiresApi(23)
    public static class f {
        @DoNotInline
        public static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        @DoNotInline
        public static Notification.Builder b(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    @RequiresApi(24)
    public static class g {
        @DoNotInline
        public static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAllowGeneratedReplies(z10);
        }

        @DoNotInline
        public static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        @DoNotInline
        public static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        @DoNotInline
        public static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        @DoNotInline
        public static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    @RequiresApi(26)
    public static class h {
        @DoNotInline
        public static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        @DoNotInline
        public static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setBadgeIconType(i10);
        }

        @DoNotInline
        public static Notification.Builder c(Notification.Builder builder, boolean z10) {
            return builder.setColorized(z10);
        }

        @DoNotInline
        public static Notification.Builder d(Notification.Builder builder, int i10) {
            return builder.setGroupAlertBehavior(i10);
        }

        @DoNotInline
        public static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        @DoNotInline
        public static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        @DoNotInline
        public static Notification.Builder g(Notification.Builder builder, long j10) {
            return builder.setTimeoutAfter(j10);
        }
    }

    @RequiresApi(28)
    public static class i {
        @DoNotInline
        public static Notification.Builder a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        @DoNotInline
        public static Notification.Action.Builder b(Notification.Action.Builder builder, int i10) {
            return builder.setSemanticAction(i10);
        }
    }

    @RequiresApi(29)
    public static class j {
        @DoNotInline
        public static Notification.Builder a(Notification.Builder builder, boolean z10) {
            return builder.setAllowSystemGeneratedContextualActions(z10);
        }

        @DoNotInline
        public static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        @DoNotInline
        public static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z10) {
            return builder.setContextual(z10);
        }

        @DoNotInline
        public static Notification.Builder d(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    @RequiresApi(31)
    public static class k {
        @DoNotInline
        public static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAuthenticationRequired(z10);
        }

        @DoNotInline
        public static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setForegroundServiceBehavior(i10);
        }
    }

    public y(v vVar) {
        ArrayList<String> arrayList;
        new ArrayList();
        this.f1769f = new Bundle();
        this.f1766c = vVar;
        Context context = vVar.f1734a;
        this.f1764a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1765b = h.a(context, vVar.f1756w);
        } else {
            this.f1765b = new Notification.Builder(vVar.f1734a);
        }
        Notification notification = vVar.f1759z;
        int i10 = 0;
        this.f1765b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(vVar.f1738e).setContentText(vVar.f1739f).setContentInfo(null).setContentIntent(vVar.f1740g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(vVar.f1741h, (notification.flags & 128) != 0).setLargeIcon(vVar.f1742i).setNumber(vVar.f1743j).setProgress(0, 0, false);
        a.b(a.d(a.c(this.f1765b, null), false), vVar.f1744k);
        for (NotificationCompat$Action notificationCompat$Action : vVar.f1735b) {
            int i11 = Build.VERSION.SDK_INT;
            IconCompat iconCompatA = notificationCompat$Action.a();
            PendingIntent pendingIntent = notificationCompat$Action.f1685g;
            CharSequence charSequence = notificationCompat$Action.f1684f;
            Notification.Action.Builder builderA = i11 >= 23 ? f.a(iconCompatA != null ? iconCompatA.k(null) : null, charSequence, pendingIntent) : d.e(iconCompatA != null ? iconCompatA.e() : 0, charSequence, pendingIntent);
            Bundle bundle = notificationCompat$Action.f1679a;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            boolean z10 = notificationCompat$Action.f1681c;
            bundle2.putBoolean("android.support.allowGeneratedReplies", z10);
            if (i11 >= 24) {
                g.a(builderA, z10);
            }
            bundle2.putInt("android.support.action.semanticAction", 0);
            if (i11 >= 28) {
                i.b(builderA, 0);
            }
            if (i11 >= 29) {
                j.c(builderA, false);
            }
            if (i11 >= 31) {
                k.a(builderA, false);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", notificationCompat$Action.f1682d);
            d.b(builderA, bundle2);
            d.a(this.f1765b, d.d(builderA));
        }
        Bundle bundle3 = vVar.f1750q;
        if (bundle3 != null) {
            this.f1769f.putAll(bundle3);
        }
        int i12 = Build.VERSION.SDK_INT;
        this.f1767d = vVar.f1753t;
        this.f1768e = vVar.f1754u;
        b.a(this.f1765b, vVar.f1745l);
        d.i(this.f1765b, vVar.f1748o);
        d.g(this.f1765b, vVar.f1747n);
        d.j(this.f1765b, null);
        d.h(this.f1765b, false);
        this.f1770g = 0;
        e.b(this.f1765b, vVar.f1749p);
        e.c(this.f1765b, vVar.f1751r);
        e.f(this.f1765b, vVar.f1752s);
        e.d(this.f1765b, null);
        e.e(this.f1765b, notification.sound, notification.audioAttributes);
        ArrayList<String> arrayList2 = vVar.B;
        ArrayList<d0> arrayList3 = vVar.f1736c;
        if (i12 < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList<>(arrayList3.size());
                for (d0 d0Var : arrayList3) {
                    String str = d0Var.f1702c;
                    if (str == null) {
                        CharSequence charSequence2 = d0Var.f1700a;
                        str = charSequence2 != null ? "name:" + ((Object) charSequence2) : CodeInputView.EMPTY_TEXT;
                    }
                    arrayList.add(str);
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    androidx.collection.c cVar = new androidx.collection.c(arrayList2.size() + arrayList.size());
                    cVar.addAll(arrayList);
                    cVar.addAll(arrayList2);
                    arrayList2 = new ArrayList<>(cVar);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator<String> it = arrayList2.iterator();
            while (it.hasNext()) {
                e.a(this.f1765b, it.next());
            }
        }
        this.f1771h = vVar.f1755v;
        ArrayList<NotificationCompat$Action> arrayList4 = vVar.f1737d;
        if (arrayList4.size() > 0) {
            if (vVar.f1750q == null) {
                vVar.f1750q = new Bundle();
            }
            Bundle bundle4 = vVar.f1750q.getBundle("android.car.EXTENSIONS");
            bundle4 = bundle4 == null ? new Bundle() : bundle4;
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            int i13 = 0;
            while (i13 < arrayList4.size()) {
                String string = Integer.toString(i13);
                NotificationCompat$Action notificationCompat$Action2 = arrayList4.get(i13);
                Bundle bundle7 = new Bundle();
                IconCompat iconCompatA2 = notificationCompat$Action2.a();
                bundle7.putInt("icon", iconCompatA2 != null ? iconCompatA2.e() : i10);
                bundle7.putCharSequence("title", notificationCompat$Action2.f1684f);
                bundle7.putParcelable("actionIntent", notificationCompat$Action2.f1685g);
                Bundle bundle8 = notificationCompat$Action2.f1679a;
                Bundle bundle9 = bundle8 != null ? new Bundle(bundle8) : new Bundle();
                bundle9.putBoolean("android.support.allowGeneratedReplies", notificationCompat$Action2.f1681c);
                bundle7.putBundle("extras", bundle9);
                bundle7.putParcelableArray("remoteInputs", null);
                bundle7.putBoolean("showsUserInterface", notificationCompat$Action2.f1682d);
                bundle7.putInt("semanticAction", 0);
                bundle6.putBundle(string, bundle7);
                i13++;
                i10 = 0;
            }
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            if (vVar.f1750q == null) {
                vVar.f1750q = new Bundle();
            }
            vVar.f1750q.putBundle("android.car.EXTENSIONS", bundle4);
            this.f1769f.putBundle("android.car.EXTENSIONS", bundle5);
        }
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 24) {
            c.a(this.f1765b, vVar.f1750q);
            g.e(this.f1765b, null);
            RemoteViews remoteViews = vVar.f1753t;
            if (remoteViews != null) {
                g.c(this.f1765b, remoteViews);
            }
            RemoteViews remoteViews2 = vVar.f1754u;
            if (remoteViews2 != null) {
                g.b(this.f1765b, remoteViews2);
            }
            RemoteViews remoteViews3 = vVar.f1755v;
            if (remoteViews3 != null) {
                g.d(this.f1765b, remoteViews3);
            }
        }
        if (i14 >= 26) {
            h.b(this.f1765b, 0);
            h.e(this.f1765b, null);
            h.f(this.f1765b, null);
            h.g(this.f1765b, vVar.f1757x);
            h.d(this.f1765b, 0);
            if (!TextUtils.isEmpty(vVar.f1756w)) {
                this.f1765b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i14 >= 28) {
            for (d0 d0Var2 : arrayList3) {
                Notification.Builder builder = this.f1765b;
                d0Var2.getClass();
                i.a(builder, d0.b.b(d0Var2));
            }
        }
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 29) {
            j.a(this.f1765b, vVar.f1758y);
            j.b(this.f1765b, null);
        }
        if (vVar.A) {
            this.f1766c.getClass();
            this.f1770g = 1;
            this.f1765b.setVibrate(null);
            this.f1765b.setSound(null);
            int i16 = notification.defaults & (-4);
            notification.defaults = i16;
            this.f1765b.setDefaults(i16);
            if (i15 >= 26) {
                if (TextUtils.isEmpty(this.f1766c.f1747n)) {
                    d.g(this.f1765b, "silent");
                }
                h.d(this.f1765b, 1);
            }
        }
    }

    public static void a(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }
}
