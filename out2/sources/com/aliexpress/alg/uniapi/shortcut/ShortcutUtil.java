package com.aliexpress.alg.uniapi.shortcut;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.os.Build;
import android.taobao.windvane.connect.b;
import android.text.TextUtils;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.URLUtil;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.text.d;
import kotlin.text.t;
import kotlin.text.w;
import m1.k0;
import m1.l0;
import m1.p0;
import m1.q0;
import m1.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vs.a;
import vs.c;
import vs.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ShortcutUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final String a;

    @NotNull
    public static final ShortcutUtil b = new ShortcutUtil();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/alg/uniapi/shortcut/ShortcutUtil$PermissionResult;", InitSecurityBridge.BLANK_STRING, "alg-uniapi_release"}, k = 1, mv = {1, 4, 2})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface PermissionResult {
    }

    static {
        String str = Build.MANUFACTURER;
        i.e(str, "Build.MANUFACTURER");
        Locale locale = Locale.ROOT;
        i.e(locale, "Locale.ROOT");
        String lowerCase = str.toLowerCase(locale);
        i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        a = lowerCase;
    }

    public final int a(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206246975")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1206246975", new Object[]{this, activity})).intValue();
        }
        String str = a;
        boolean zU = w.u(str, "huawei", false);
        a aVar = a.a;
        if (zU) {
            return aVar.a(activity);
        }
        if (w.u(str, "xiaomi", false)) {
            return aVar.b(activity);
        }
        if (w.u(str, "oppo", false)) {
            return aVar.c(activity);
        }
        if (w.u(str, "vivo", false)) {
            return aVar.d(activity);
        }
        return 0;
    }

    public final boolean b(@Nullable Context context, @Nullable String str) {
        List<ShortcutInfoCompat> listB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2138145162")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2138145162", new Object[]{this, context, str})).booleanValue();
        }
        if (context != null && !TextUtils.isEmpty(str)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                listB = ShortcutInfoCompat.b(context, q0.a(l0.a(p0.a(context, k0.a()))));
            } else if (i >= 25) {
                ShortcutManager shortcutManagerA = l0.a(p0.a(context, k0.a()));
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(r0.a(shortcutManagerA));
                listB = ShortcutInfoCompat.b(context, arrayList);
            } else {
                listB = Collections.EMPTY_LIST;
            }
            for (ShortcutInfoCompat shortcutInfoCompat : listB) {
                if (shortcutInfoCompat != null && t.m(str, shortcutInfoCompat.b, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Nullable
    public final void c(@NotNull String str, @Nullable e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "805139512")) {
            return;
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        if (URLUtil.isHttpUrl(str) || URLUtil.isHttpsUrl(str)) {
            b bVarC = b.c();
            vs.b bVar = new vs.b(objectRef, eVar);
            bVarC.getClass();
            a1.b.b().a(new android.taobao.windvane.connect.a(str, bVar));
        } else if (t.t(str, "data:", false)) {
            String strSubstring = str.substring(w.C(str, ",", 0, false, 6) + 1);
            i.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
            try {
                byte[] bytes = strSubstring.getBytes(d.b);
                i.e(bytes, "(this as java.lang.String).getBytes(charset)");
                byte[] bArrDecode = Base64.decode(bytes, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                PorterDuff.Mode mode = IconCompat.k;
                bitmapDecodeByteArray.getClass();
                IconCompat iconCompat = new IconCompat(1);
                iconCompat.b = bitmapDecodeByteArray;
                objectRef.element = iconCompat;
                eVar.b(iconCompat);
            } catch (Throwable th) {
                l.b("ShortcutPermission", th.getMessage(), th, new Object[0]);
                eVar.a(null);
            }
        }
    }

    public final void d(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "398762934")) {
            iSurgeon.surgeon$dispatch("398762934", new Object[]{this, activity});
            return;
        }
        try {
            View viewInflate = LayoutInflater.from(activity).inflate(2131560725, (ViewGroup) null);
            i.e(viewInflate, "LayoutInflater.from(cont…permission_request, null)");
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setView(viewInflate);
            builder.setCancelable(false);
            AlertDialog alertDialogCreate = builder.create();
            i.e(alertDialogCreate, "builder.create()");
            Window window = alertDialogCreate.getWindow();
            if (window != null) {
                window.setBackgroundDrawableResource(2131233962);
            }
            ((Button) viewInflate.findViewById(2131362471)).setOnClickListener(new c(alertDialogCreate));
            ((Button) viewInflate.findViewById(2131362472)).setOnClickListener(new vs.d(activity, alertDialogCreate));
            alertDialogCreate.show();
        } catch (Exception e) {
            l.b("ShortcutPermission", e.getMessage(), e, new Object[0]);
        }
    }
}
