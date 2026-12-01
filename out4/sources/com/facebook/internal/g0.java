package com.facebook.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.result.DefaultAudience;
import com.facebook.result.LoginTargetApp;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.analysis.v3.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g0 {

    @NotNull
    public static final g0 a;

    @NotNull
    public static final ArrayList b;

    @NotNull
    public static final HashMap c;

    @NotNull
    public static final AtomicBoolean d;

    @NotNull
    public static final Integer[] e;

    public static final class a extends e {
        @Override // com.facebook.internal.g0.e
        public final /* bridge */ /* synthetic */ String b() {
            return null;
        }

        @Override // com.facebook.internal.g0.e
        @NotNull
        public final String c() {
            return "com.facebook.arstudio.player";
        }
    }

    public static final class b extends e {
        @Override // com.facebook.internal.g0.e
        @NotNull
        public final String b() {
            return "com.instagram.platform.AppAuthorizeActivity";
        }

        @Override // com.facebook.internal.g0.e
        @NotNull
        public final String c() {
            return "com.instagram.android";
        }

        @Override // com.facebook.internal.g0.e
        @NotNull
        public final String d() {
            return "token,signed_request,graph_domain,granted_scopes";
        }
    }

    public static final class c extends e {
        @Override // com.facebook.internal.g0.e
        @NotNull
        public final String b() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // com.facebook.internal.g0.e
        @NotNull
        public final String c() {
            return "com.facebook.katana";
        }

        @Override // com.facebook.internal.g0.e
        public final void e() {
            if (com.facebook.p.a().getApplicationInfo().targetSdkVersion < 30 || dh1.a.b(g0.class)) {
                return;
            }
            try {
                g0 g0Var = g0.a;
            } catch (Throwable th) {
                dh1.a.a(g0.class, th);
            }
        }
    }

    public static final class d extends e {
        @Override // com.facebook.internal.g0.e
        public final /* bridge */ /* synthetic */ String b() {
            return null;
        }

        @Override // com.facebook.internal.g0.e
        @NotNull
        public final String c() {
            return "com.facebook.orca";
        }
    }

    public static abstract class e {

        @Nullable
        public TreeSet<Integer> a;

        /* JADX WARN: Code duplicated, block: B:11:0x001a A[Catch: all -> 0x0018, TRY_LEAVE, TryCatch #0 {all -> 0x0018, blocks: (B:4:0x0003, B:6:0x0007, B:20:0x0031, B:22:0x0035, B:24:0x003b, B:11:0x001a, B:19:0x002f, B:18:0x002c, B:15:0x0026), top: B:29:0x0003, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public final synchronized void a(boolean z) {
            g0 g0Var;
            TreeSet<Integer> treeSetG;
            if (z) {
                g0Var = g0.a;
                treeSetG = null;
                if (!dh1.a.b(g0.class)) {
                    treeSetG = g0Var.g(this);
                }
                this.a = treeSetG;
            } else {
                try {
                    TreeSet<Integer> treeSet = this.a;
                    if (treeSet == null || !kotlin.jvm.internal.i.a(Boolean.valueOf(treeSet.isEmpty()), Boolean.FALSE)) {
                        g0Var = g0.a;
                        treeSetG = null;
                        if (!dh1.a.b(g0.class)) {
                            try {
                                treeSetG = g0Var.g(this);
                            } catch (Throwable th) {
                                dh1.a.a(g0.class, th);
                            }
                        }
                        this.a = treeSetG;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            TreeSet<Integer> treeSet2 = this.a;
            if (treeSet2 == null || treeSet2.isEmpty()) {
                e();
            }
        }

        @Nullable
        public abstract String b();

        @NotNull
        public abstract String c();

        @NotNull
        public String d() {
            return "id_token,token,signed_request,graph_domain";
        }

        public void e() {
        }
    }

    public static final class f {

        @Nullable
        public e a;
        public int b;
    }

    public static final class g extends e {
        @Override // com.facebook.internal.g0.e
        @NotNull
        public final String b() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // com.facebook.internal.g0.e
        @NotNull
        public final String c() {
            return "com.facebook.wakizashi";
        }
    }

    static {
        ArrayList arrayListC;
        g0 g0Var = new g0();
        a = g0Var;
        b = g0Var.a();
        HashMap map = null;
        if (dh1.a.b(g0Var)) {
            arrayListC = null;
        } else {
            try {
                arrayListC = kotlin.collections.r.c(new e[]{new a()});
                arrayListC.addAll(g0Var.a());
            } catch (Throwable th) {
                dh1.a.a(g0Var, th);
                arrayListC = null;
            }
        }
        g0 g0Var2 = a;
        g0Var2.getClass();
        if (!dh1.a.b(g0Var2)) {
            try {
                HashMap map2 = new HashMap();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new d());
                ArrayList arrayList2 = b;
                map2.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", arrayList2);
                map2.put("com.facebook.platform.action.request.FEED_DIALOG", arrayList2);
                map2.put("com.facebook.platform.action.request.LIKE_DIALOG", arrayList2);
                map2.put("com.facebook.platform.action.request.APPINVITES_DIALOG", arrayList2);
                map2.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList);
                map2.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList);
                map2.put("com.facebook.platform.action.request.CAMERA_EFFECT", arrayListC);
                map2.put("com.facebook.platform.action.request.SHARE_STORY", arrayList2);
                map = map2;
            } catch (Throwable th2) {
                dh1.a.a(g0Var2, th2);
            }
        }
        c = map;
        d = new AtomicBoolean(false);
        e = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    @JvmStatic
    public static final int b(@Nullable TreeSet<Integer> treeSet, int i, @NotNull int[] iArr) {
        if (dh1.a.b(g0.class)) {
            return 0;
        }
        if (treeSet != null) {
            try {
                int length = iArr.length - 1;
                Iterator<Integer> itDescendingIterator = treeSet.descendingIterator();
                int iMax = -1;
                while (itDescendingIterator.hasNext()) {
                    Integer next = itDescendingIterator.next();
                    kotlin.jvm.internal.i.e(next, "fbAppVersion");
                    iMax = Math.max(iMax, next.intValue());
                    while (length >= 0 && iArr[length] > next.intValue()) {
                        length--;
                    }
                    if (length < 0) {
                        break;
                    }
                    if (iArr[length] == next.intValue()) {
                        if (length % 2 != 0) {
                            break;
                        }
                        return Math.min(iMax, i);
                    }
                }
            } catch (Throwable th) {
                dh1.a.a(g0.class, th);
                return 0;
            }
        }
        return -1;
    }

    @JvmStatic
    @Nullable
    public static final Bundle c(@Nullable FacebookException facebookException) {
        if (dh1.a.b(g0.class) || facebookException == null) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("error_description", facebookException.toString());
            if (!(facebookException instanceof FacebookOperationCanceledException)) {
                return bundle;
            }
            bundle.putString("error_type", "UserCanceled");
            return bundle;
        } catch (Throwable th) {
            dh1.a.a(g0.class, th);
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final Intent e(@NotNull Context context) {
        if (!dh1.a.b(g0.class)) {
            try {
                kotlin.jvm.internal.i.f(context, "context");
                Iterator it = b.iterator();
                while (it.hasNext()) {
                    Intent intentAddCategory = new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(((e) it.next()).c()).addCategory("android.intent.category.DEFAULT");
                    if (dh1.a.b(g0.class) || intentAddCategory == null) {
                        intentAddCategory = null;
                    } else {
                        try {
                            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intentAddCategory, 0);
                            if (resolveInfoResolveService != null) {
                                HashSet<String> hashSet = l.a;
                                String str = resolveInfoResolveService.serviceInfo.packageName;
                                kotlin.jvm.internal.i.e(str, "resolveInfo.serviceInfo.packageName");
                                if (!l.a(context, str)) {
                                }
                            }
                        } catch (Throwable th) {
                            dh1.a.a(g0.class, th);
                        }
                        intentAddCategory = null;
                    }
                    if (intentAddCategory != null) {
                        return intentAddCategory;
                    }
                }
            } catch (Throwable th2) {
                dh1.a.a(g0.class, th2);
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Intent f(@NotNull Intent intent, @Nullable Bundle bundle, @Nullable FacebookException facebookException) {
        if (!dh1.a.b(g0.class)) {
            try {
                UUID uuidI = i(intent);
                if (uuidI != null) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", n(intent));
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("action_id", uuidI.toString());
                    if (facebookException != null) {
                        bundle2.putBundle("error", c(facebookException));
                    }
                    intent2.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
                    if (bundle != null) {
                        intent2.putExtra("com.facebook.platform.protocol.RESULT_ARGS", bundle);
                    }
                    return intent2;
                }
            } catch (Throwable th) {
                dh1.a.a(g0.class, th);
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Bundle h(@NotNull Intent intent) {
        if (dh1.a.b(g0.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.i.f(intent, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            if (p(n(intent))) {
                return intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
            }
            return null;
        } catch (Throwable th) {
            dh1.a.a(g0.class, th);
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final UUID i(@Nullable Intent intent) {
        String stringExtra;
        if (dh1.a.b(g0.class) || intent == null) {
            return null;
        }
        try {
            if (p(n(intent))) {
                Bundle bundleExtra = intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
                stringExtra = bundleExtra != null ? bundleExtra.getString("action_id") : null;
            } else {
                stringExtra = intent.getStringExtra("com.facebook.platform.protocol.CALL_ID");
            }
            if (stringExtra != null) {
                try {
                    return UUID.fromString(stringExtra);
                } catch (IllegalArgumentException unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            dh1.a.a(g0.class, th);
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final FacebookException j(@Nullable Bundle bundle) {
        if (dh1.a.b(g0.class) || bundle == null) {
            return null;
        }
        try {
            String string = bundle.getString("error_type");
            if (string == null) {
                string = bundle.getString("com.facebook.platform.status.ERROR_TYPE");
            }
            String string2 = bundle.getString("error_description");
            if (string2 == null) {
                string2 = bundle.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
            }
            return (string == null || !string.equalsIgnoreCase("UserCanceled")) ? new FacebookException(string2) : new FacebookOperationCanceledException(string2);
        } catch (Throwable th) {
            dh1.a.a(g0.class, th);
            return null;
        }
    }

    @JvmStatic
    public static final int l() {
        if (dh1.a.b(g0.class)) {
            return 0;
        }
        try {
            return e[0].intValue();
        } catch (Throwable th) {
            dh1.a.a(g0.class, th);
            return 0;
        }
    }

    @JvmStatic
    @Nullable
    public static final Bundle m(@NotNull Intent intent) {
        if (dh1.a.b(g0.class)) {
            return null;
        }
        try {
            return !p(n(intent)) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
        } catch (Throwable th) {
            dh1.a.a(g0.class, th);
            return null;
        }
    }

    @JvmStatic
    public static final int n(@NotNull Intent intent) {
        if (dh1.a.b(g0.class)) {
            return 0;
        }
        try {
            kotlin.jvm.internal.i.f(intent, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
        } catch (Throwable th) {
            dh1.a.a(g0.class, th);
            return 0;
        }
    }

    @JvmStatic
    public static final boolean o(@NotNull Intent intent) {
        if (dh1.a.b(g0.class)) {
            return false;
        }
        try {
            kotlin.jvm.internal.i.f(intent, "resultIntent");
            Bundle bundleH = h(intent);
            Boolean boolValueOf = bundleH == null ? null : Boolean.valueOf(bundleH.containsKey("error"));
            return boolValueOf == null ? intent.hasExtra("com.facebook.platform.status.ERROR_TYPE") : boolValueOf.booleanValue();
        } catch (Throwable th) {
            dh1.a.a(g0.class, th);
            return false;
        }
    }

    @JvmStatic
    public static final boolean p(int i) {
        if (dh1.a.b(g0.class)) {
            return false;
        }
        try {
            return kotlin.collections.o.k(Integer.valueOf(i), e) && i >= 20140701;
        } catch (Throwable th) {
            dh1.a.a(g0.class, th);
            return false;
        }
    }

    @JvmStatic
    public static final void q(@NotNull Intent intent, @Nullable String str, @Nullable String str2, int i, @Nullable Bundle bundle) {
        if (dh1.a.b(g0.class)) {
            return;
        }
        try {
            String strB = com.facebook.p.b();
            q0.g();
            String str3 = com.facebook.p.f;
            intent.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", i).putExtra("com.facebook.platform.protocol.PROTOCOL_ACTION", str2).putExtra("com.facebook.platform.extra.APPLICATION_ID", strB);
            if (!p(i)) {
                intent.putExtra("com.facebook.platform.protocol.CALL_ID", str);
                if (!p0.A(str3)) {
                    intent.putExtra("com.facebook.platform.extra.APPLICATION_NAME", str3);
                }
                if (bundle != null) {
                    intent.putExtras(bundle);
                    return;
                }
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("action_id", str);
            p0.H(bundle2, "app_name", str3);
            intent.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
            if (bundle == null) {
                bundle = new Bundle();
            }
            intent.putExtra("com.facebook.platform.protocol.METHOD_ARGS", bundle);
        } catch (Throwable th) {
            dh1.a.a(g0.class, th);
        }
    }

    @JvmStatic
    public static final void r() {
        if (dh1.a.b(g0.class)) {
            return;
        }
        try {
            if (d.compareAndSet(false, true)) {
                com.facebook.p.d().execute(new f0(0));
            }
        } catch (Throwable th) {
            dh1.a.a(g0.class, th);
        }
    }

    @JvmStatic
    @Nullable
    public static final Intent s(@NotNull Context context, @Nullable Intent intent) {
        if (!dh1.a.b(g0.class) && intent != null) {
            try {
                ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0);
                if (resolveInfoResolveActivity != null) {
                    HashSet<String> hashSet = l.a;
                    String str = resolveInfoResolveActivity.activityInfo.packageName;
                    kotlin.jvm.internal.i.e(str, "resolveInfo.activityInfo.packageName");
                    if (l.a(context, str)) {
                        return intent;
                    }
                }
            } catch (Throwable th) {
                dh1.a.a(g0.class, th);
                return null;
            }
        }
        return null;
    }

    public final ArrayList a() {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            return kotlin.collections.r.c(new e[]{new c(), new g()});
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    public final Intent d(e eVar, String str, Set set, String str2, boolean z, DefaultAudience defaultAudience, String str3, String str4, boolean z2, String str5, boolean z3, LoginTargetApp loginTargetApp, boolean z4, boolean z5, String str6) {
        if (!dh1.a.b(this)) {
            try {
                String strB = eVar.b();
                if (strB != null) {
                    Intent intentPutExtra = new Intent().setClassName(eVar.c(), strB).putExtra(CommonConstant.ReqAccessTokenParam.CLIENT_ID, str);
                    kotlin.jvm.internal.i.e(intentPutExtra, "Intent()\n            .setClassName(appInfo.getPackage(), activityName)\n            .putExtra(FACEBOOK_PROXY_AUTH_APP_ID_KEY, applicationId)");
                    com.facebook.p pVar = com.facebook.p.a;
                    intentPutExtra.putExtra("facebook_sdk_version", "17.0.2");
                    p0 p0Var = p0.a;
                    if (!set.isEmpty()) {
                        intentPutExtra.putExtra(CommonConstant.ReqAccessTokenParam.SCOPE_LABEL, TextUtils.join(Constants.Symbol.COMMA, set));
                    }
                    if (!p0.A(str2)) {
                        intentPutExtra.putExtra("e2e", str2);
                    }
                    intentPutExtra.putExtra(CommonConstant.ReqAccessTokenParam.STATE_LABEL, str3);
                    intentPutExtra.putExtra(CommonConstant.ReqAccessTokenParam.RESPONSE_TYPE, eVar.d());
                    intentPutExtra.putExtra(AuthenticationTokenClaims.JSON_KEY_NONCE, str6);
                    intentPutExtra.putExtra("return_scopes", "true");
                    if (z) {
                        intentPutExtra.putExtra("default_audience", defaultAudience.getNativeProtocolAudience());
                    }
                    intentPutExtra.putExtra("legacy_override", com.facebook.p.e());
                    intentPutExtra.putExtra("auth_type", str4);
                    if (z2) {
                        intentPutExtra.putExtra("fail_on_logged_out", true);
                    }
                    intentPutExtra.putExtra("messenger_page_id", str5);
                    intentPutExtra.putExtra("reset_messenger_state", z3);
                    if (z4) {
                        intentPutExtra.putExtra("fx_app", loginTargetApp.getTargetApp());
                    }
                    if (z5) {
                        intentPutExtra.putExtra("skip_dedupe", true);
                    }
                    return intentPutExtra;
                }
            } catch (Throwable th) {
                dh1.a.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final TreeSet<Integer> g(e eVar) {
        Uri uri;
        Throwable th;
        Cursor cursor;
        ProviderInfo providerInfoResolveContentProvider;
        Cursor cursorQuery;
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            TreeSet<Integer> treeSet = new TreeSet<>();
            ContentResolver contentResolver = com.facebook.p.a().getContentResolver();
            String[] strArr = {"version"};
            if (dh1.a.b(this)) {
                uri = null;
            } else {
                try {
                    Uri uri2 = Uri.parse("content://" + eVar.c() + ".provider.PlatformProvider/versions");
                    kotlin.jvm.internal.i.e(uri2, "parse(CONTENT_SCHEME + appInfo.getPackage() + PLATFORM_PROVIDER_VERSIONS)");
                    uri = uri2;
                } catch (Throwable th2) {
                    dh1.a.a(this, th2);
                    uri = null;
                }
            }
            try {
                try {
                    providerInfoResolveContentProvider = com.facebook.p.a().getPackageManager().resolveContentProvider(kotlin.jvm.internal.i.l(".provider.PlatformProvider", eVar.c()), 0);
                } catch (RuntimeException unused) {
                    providerInfoResolveContentProvider = null;
                }
                if (providerInfoResolveContentProvider != null) {
                    try {
                        cursorQuery = contentResolver.query(uri, strArr, null, null, null);
                    } catch (IllegalArgumentException | NullPointerException | SecurityException unused2) {
                        cursorQuery = null;
                    }
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                treeSet.add(Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("version"))));
                            } catch (Throwable th3) {
                                cursor = cursorQuery;
                                th = th3;
                                if (cursor == null) {
                                    throw th;
                                }
                                cursor.close();
                                throw th;
                            }
                        }
                    }
                } else {
                    cursorQuery = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return treeSet;
            } catch (Throwable th4) {
                th = th4;
                cursor = null;
            }
        } catch (Throwable th5) {
            dh1.a.a(this, th5);
            return null;
        }
    }

    public final f k(List<? extends e> list, int[] iArr) {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            r();
            if (list == null) {
                f fVar = new f();
                fVar.b = -1;
                return fVar;
            }
            for (e eVar : list) {
                TreeSet<Integer> treeSet = eVar.a;
                if (treeSet == null || !Boolean.valueOf(treeSet.isEmpty()).equals(Boolean.FALSE)) {
                    eVar.a(false);
                }
                int iB = b(eVar.a, l(), iArr);
                if (iB != -1) {
                    f fVar2 = new f();
                    fVar2.a = eVar;
                    fVar2.b = iB;
                    return fVar2;
                }
            }
            f fVar3 = new f();
            fVar3.b = -1;
            return fVar3;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }
}
