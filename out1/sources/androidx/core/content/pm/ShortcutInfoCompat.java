package androidx.core.content.pm;

import android.app.Person;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.app.d0;
import androidx.core.content.d;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.g;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import m1.e;
import m1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ShortcutInfoCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f1802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Intent[] f1804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ComponentName f1805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f1806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f1807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CharSequence f1808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IconCompat f1809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d0[] f1810i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Set<String> f1811j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public d f1812k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1813l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PersistableBundle f1814m;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface Surface {
    }

    @RequiresApi(33)
    public static class a {
        public static void a(@NonNull ShortcutInfo.Builder builder) {
            builder.setExcludedFromSurfaces(0);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ShortcutInfoCompat f1815a;

        @RequiresApi(25)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public b(@NonNull Context context, @NonNull ShortcutInfo shortcutInfo) {
            d0[] d0VarArr;
            String string;
            ShortcutInfoCompat shortcutInfoCompat = new ShortcutInfoCompat();
            this.f1815a = shortcutInfoCompat;
            shortcutInfoCompat.f1802a = context;
            shortcutInfoCompat.f1803b = shortcutInfo.getId();
            shortcutInfo.getPackage();
            Intent[] intents = shortcutInfo.getIntents();
            shortcutInfoCompat.f1804c = (Intent[]) Arrays.copyOf(intents, intents.length);
            shortcutInfoCompat.f1805d = shortcutInfo.getActivity();
            shortcutInfoCompat.f1806e = shortcutInfo.getShortLabel();
            shortcutInfoCompat.f1807f = shortcutInfo.getLongLabel();
            shortcutInfoCompat.f1808g = shortcutInfo.getDisabledMessage();
            if (Build.VERSION.SDK_INT >= 28) {
                shortcutInfo.getDisabledReason();
            } else {
                shortcutInfo.isEnabled();
            }
            shortcutInfoCompat.f1811j = shortcutInfo.getCategories();
            PersistableBundle extras = shortcutInfo.getExtras();
            d dVar = null;
            if (extras == null || !extras.containsKey("extraPersonCount")) {
                d0VarArr = null;
            } else {
                int i10 = extras.getInt("extraPersonCount");
                d0VarArr = new d0[i10];
                int i11 = 0;
                while (i11 < i10) {
                    StringBuilder sb2 = new StringBuilder("extraPerson_");
                    int i12 = i11 + 1;
                    sb2.append(i12);
                    d0VarArr[i11] = d0.a.a(extras.getPersistableBundle(sb2.toString()));
                    i11 = i12;
                }
            }
            shortcutInfoCompat.f1810i = d0VarArr;
            ShortcutInfoCompat shortcutInfoCompat2 = this.f1815a;
            shortcutInfo.getUserHandle();
            shortcutInfoCompat2.getClass();
            ShortcutInfoCompat shortcutInfoCompat3 = this.f1815a;
            shortcutInfo.getLastChangedTimestamp();
            shortcutInfoCompat3.getClass();
            int i13 = Build.VERSION.SDK_INT;
            if (i13 >= 30) {
                ShortcutInfoCompat shortcutInfoCompat4 = this.f1815a;
                shortcutInfo.isCached();
                shortcutInfoCompat4.getClass();
            }
            ShortcutInfoCompat shortcutInfoCompat5 = this.f1815a;
            shortcutInfo.isDynamic();
            shortcutInfoCompat5.getClass();
            ShortcutInfoCompat shortcutInfoCompat6 = this.f1815a;
            shortcutInfo.isPinned();
            shortcutInfoCompat6.getClass();
            ShortcutInfoCompat shortcutInfoCompat7 = this.f1815a;
            shortcutInfo.isDeclaredInManifest();
            shortcutInfoCompat7.getClass();
            ShortcutInfoCompat shortcutInfoCompat8 = this.f1815a;
            shortcutInfo.isImmutable();
            shortcutInfoCompat8.getClass();
            ShortcutInfoCompat shortcutInfoCompat9 = this.f1815a;
            shortcutInfo.isEnabled();
            shortcutInfoCompat9.getClass();
            ShortcutInfoCompat shortcutInfoCompat10 = this.f1815a;
            shortcutInfo.hasKeyFieldsOnly();
            shortcutInfoCompat10.getClass();
            ShortcutInfoCompat shortcutInfoCompat11 = this.f1815a;
            if (i13 < 29) {
                PersistableBundle extras2 = shortcutInfo.getExtras();
                if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                    dVar = new d(string);
                }
            } else if (cz1.a.a(shortcutInfo) != null) {
                LocusId locusIdA = cz1.a.a(shortcutInfo);
                g.d(locusIdA, "locusId cannot be null");
                String strB = d.a.b(locusIdA);
                if (TextUtils.isEmpty(strB)) {
                    throw new IllegalArgumentException("id cannot be empty");
                }
                dVar = new d(strB);
            }
            shortcutInfoCompat11.f1812k = dVar;
            this.f1815a.f1813l = shortcutInfo.getRank();
            this.f1815a.f1814m = shortcutInfo.getExtras();
        }
    }

    @RequiresApi(25)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static ArrayList b(@NonNull Context context, @NonNull List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ShortcutInfoCompat shortcutInfoCompat = new b(context, m1.d.a(it.next())).f1815a;
            if (TextUtils.isEmpty(shortcutInfoCompat.f1806e)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            Intent[] intentArr = shortcutInfoCompat.f1804c;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            arrayList.add(shortcutInfoCompat);
        }
        return arrayList;
    }

    public final void a(Intent intent) {
        Bitmap bitmapB;
        Intent[] intentArr = this.f1804c;
        intent.putExtra("android.intent.extra.shortcut.INTENT", intentArr[intentArr.length - 1]).putExtra("android.intent.extra.shortcut.NAME", this.f1806e.toString());
        IconCompat iconCompat = this.f1809h;
        if (iconCompat != null) {
            Context context = this.f1802a;
            iconCompat.a(context);
            int i10 = iconCompat.f1836a;
            if (i10 == 1) {
                bitmapB = (Bitmap) iconCompat.f1837b;
            } else {
                if (i10 == 2) {
                    try {
                        intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(context.createPackageContext(iconCompat.f(), 0), iconCompat.f1840e));
                        return;
                    } catch (PackageManager.NameNotFoundException e10) {
                        throw new IllegalArgumentException("Can't find package " + iconCompat.f1837b, e10);
                    }
                }
                if (i10 != 5) {
                    throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
                }
                bitmapB = IconCompat.b((Bitmap) iconCompat.f1837b, true);
            }
            intent.putExtra("android.intent.extra.shortcut.ICON", bitmapB);
        }
    }

    @RequiresApi(25)
    public final ShortcutInfo c() {
        f.a();
        ShortcutInfo.Builder intents = e.a(this.f1802a, this.f1803b).setShortLabel(this.f1806e).setIntents(this.f1804c);
        IconCompat iconCompat = this.f1809h;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.k(this.f1802a));
        }
        if (!TextUtils.isEmpty(this.f1807f)) {
            intents.setLongLabel(this.f1807f);
        }
        if (!TextUtils.isEmpty(this.f1808g)) {
            intents.setDisabledMessage(this.f1808g);
        }
        ComponentName componentName = this.f1805d;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set<String> set = this.f1811j;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setRank(this.f1813l);
        PersistableBundle persistableBundle = this.f1814m;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        int i10 = 0;
        if (Build.VERSION.SDK_INT >= 29) {
            d0[] d0VarArr = this.f1810i;
            if (d0VarArr != null && d0VarArr.length > 0) {
                int length = d0VarArr.length;
                Person[] personArr = new Person[length];
                while (i10 < length) {
                    d0 d0Var = this.f1810i[i10];
                    d0Var.getClass();
                    personArr[i10] = d0.b.b(d0Var);
                    i10++;
                }
                com.huawei.hms.framework.common.f.b(intents, personArr);
            }
            d dVar = this.f1812k;
            if (dVar != null) {
                intents.setLocusId(dVar.f1800b);
            }
            intents.setLongLived(false);
        } else {
            if (this.f1814m == null) {
                this.f1814m = new PersistableBundle();
            }
            d0[] d0VarArr2 = this.f1810i;
            if (d0VarArr2 != null && d0VarArr2.length > 0) {
                this.f1814m.putInt("extraPersonCount", d0VarArr2.length);
                while (i10 < this.f1810i.length) {
                    PersistableBundle persistableBundle2 = this.f1814m;
                    StringBuilder sb2 = new StringBuilder("extraPerson_");
                    int i11 = i10 + 1;
                    sb2.append(i11);
                    String string = sb2.toString();
                    d0 d0Var2 = this.f1810i[i10];
                    d0Var2.getClass();
                    persistableBundle2.putPersistableBundle(string, d0.a.b(d0Var2));
                    i10 = i11;
                }
            }
            d dVar2 = this.f1812k;
            if (dVar2 != null) {
                this.f1814m.putString("extraLocusId", dVar2.f1799a);
            }
            this.f1814m.putBoolean("extraLongLived", false);
            intents.setExtras(this.f1814m);
        }
        if (Build.VERSION.SDK_INT >= 33) {
            a.a(intents);
        }
        return intents.build();
    }
}
