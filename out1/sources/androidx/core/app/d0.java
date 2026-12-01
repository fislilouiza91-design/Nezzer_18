package androidx.core.app;

import android.app.Person;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.PersistableBundle;
import android.taobao.windvane.jsbridge.WVPluginManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public CharSequence f1700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public IconCompat f1701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f1702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f1703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1705f;

    @RequiresApi(22)
    public static class a {
        @DoNotInline
        public static d0 a(PersistableBundle persistableBundle) {
            String string = persistableBundle.getString(WVPluginManager.KEY_NAME);
            String string2 = persistableBundle.getString("uri");
            String string3 = persistableBundle.getString("key");
            boolean z10 = persistableBundle.getBoolean("isBot");
            boolean z11 = persistableBundle.getBoolean("isImportant");
            d0 d0Var = new d0();
            d0Var.f1700a = string;
            d0Var.f1701b = null;
            d0Var.f1702c = string2;
            d0Var.f1703d = string3;
            d0Var.f1704e = z10;
            d0Var.f1705f = z11;
            return d0Var;
        }

        @DoNotInline
        public static PersistableBundle b(d0 d0Var) {
            PersistableBundle persistableBundle = new PersistableBundle();
            CharSequence charSequence = d0Var.f1700a;
            persistableBundle.putString(WVPluginManager.KEY_NAME, charSequence != null ? charSequence.toString() : null);
            persistableBundle.putString("uri", d0Var.f1702c);
            persistableBundle.putString("key", d0Var.f1703d);
            persistableBundle.putBoolean("isBot", d0Var.f1704e);
            persistableBundle.putBoolean("isImportant", d0Var.f1705f);
            return persistableBundle;
        }
    }

    @RequiresApi(28)
    public static class b {
        @DoNotInline
        public static d0 a(Person person) {
            IconCompat iconCompat;
            CharSequence name = person.getName();
            IconCompat iconCompatC = null;
            if (person.getIcon() != null) {
                Icon icon = person.getIcon();
                PorterDuff.Mode mode = IconCompat.f1835k;
                icon.getClass();
                int iC = IconCompat.a.c(icon);
                if (iC != 2) {
                    if (iC == 4) {
                        Uri uriD = IconCompat.a.d(icon);
                        uriD.getClass();
                        String string = uriD.toString();
                        string.getClass();
                        iconCompat = new IconCompat(4);
                        iconCompat.f1837b = string;
                    } else if (iC != 6) {
                        iconCompatC = new IconCompat(-1);
                        iconCompatC.f1837b = icon;
                    } else {
                        Uri uriD2 = IconCompat.a.d(icon);
                        uriD2.getClass();
                        String string2 = uriD2.toString();
                        string2.getClass();
                        iconCompat = new IconCompat(6);
                        iconCompat.f1837b = string2;
                    }
                    iconCompatC = iconCompat;
                } else {
                    iconCompatC = IconCompat.c(null, IconCompat.a.b(icon), IconCompat.a.a(icon));
                }
            }
            String uri = person.getUri();
            String key = person.getKey();
            boolean zIsBot = person.isBot();
            boolean zIsImportant = person.isImportant();
            d0 d0Var = new d0();
            d0Var.f1700a = name;
            d0Var.f1701b = iconCompatC;
            d0Var.f1702c = uri;
            d0Var.f1703d = key;
            d0Var.f1704e = zIsBot;
            d0Var.f1705f = zIsImportant;
            return d0Var;
        }

        @DoNotInline
        public static Person b(d0 d0Var) {
            Person.Builder name = new Person.Builder().setName(d0Var.f1700a);
            IconCompat iconCompat = d0Var.f1701b;
            return name.setIcon(iconCompat != null ? iconCompat.k(null) : null).setUri(d0Var.f1702c).setKey(d0Var.f1703d).setBot(d0Var.f1704e).setImportant(d0Var.f1705f).build();
        }
    }
}
