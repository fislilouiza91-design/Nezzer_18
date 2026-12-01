package com.aliexpress.adc.utils;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nURlUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 URlUtil.kt\ncom/aliexpress/adc/utils/URIUtil\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,191:1\n215#2,2:192\n215#2,2:209\n766#3:194\n857#3,2:195\n1855#3,2:197\n766#3:199\n857#3,2:200\n1855#3,2:202\n766#3:204\n857#3,2:205\n1855#3,2:207\n766#3:211\n857#3,2:212\n1855#3,2:214\n1855#3,2:216\n1#4:218\n*S KotlinDebug\n*F\n+ 1 URlUtil.kt\ncom/aliexpress/adc/utils/URIUtil\n*L\n30#1:192,2\n82#1:209,2\n47#1:194\n47#1:195,2\n47#1:197,2\n62#1:199\n62#1:200,2\n62#1:202,2\n78#1:204\n78#1:205,2\n78#1:207,2\n102#1:211\n102#1:212,2\n102#1:214,2\n122#1:216,2\n*E\n"})
public final class w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final w a = new w();

    @JvmStatic
    @NotNull
    public static final Uri f(@NotNull Uri uri, @NotNull List list, @NotNull HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1882231350")) {
            return (Uri) iSurgeon.surgeon$dispatch("1882231350", new Object[]{uri, list, map});
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        kotlin.jvm.internal.i.f(list, "paramKeys");
        try {
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            kotlin.jvm.internal.i.e(queryParameterNames, "uri.queryParameterNames");
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : queryParameterNames) {
                if (!list.contains((String) obj)) {
                    arrayList.add(obj);
                }
            }
            for (String str : arrayList) {
                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
            for (Map.Entry entry : map.entrySet()) {
                builderClearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            Uri uriBuild = builderClearQuery.build();
            kotlin.jvm.internal.i.e(uriBuild, "newUriBuilder.build()");
            try {
                Result.constructor-impl(kotlin.l.a);
                return uriBuild;
            } catch (Throwable th) {
                th = th;
                uri = uriBuild;
                Result.constructor-impl(kotlin.g.a(th));
                return uri;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @NotNull
    public final Uri a(@NotNull Uri uri, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "413215081")) {
            return (Uri) iSurgeon.surgeon$dispatch("413215081", new Object[]{this, uri, map});
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        Uri.Builder builderBuildUpon = uri.buildUpon();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!uri.getQueryParameterNames().contains(entry.getKey())) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        Uri uriBuild = builderBuildUpon.build();
        kotlin.jvm.internal.i.e(uriBuild, "resultUriBuilder.build()");
        return uriBuild;
    }

    @NotNull
    public final String b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366319919")) {
            return (String) iSurgeon.surgeon$dispatch("1366319919", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        if (kotlin.text.t.t(str, "https", false)) {
            return str;
        }
        if (kotlin.text.t.t(str, "://", false)) {
            return "https".concat(str);
        }
        if (kotlin.text.t.t(str, "//", false)) {
            return "https:".concat(str);
        }
        return kotlin.text.t.t(str, "www.aliexpress.com", false) ? "https://".concat(str) : str;
    }

    @NotNull
    public final String c(@NotNull String str, @NotNull List<String> list, boolean z) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-989646472")) {
            return (String) iSurgeon.surgeon$dispatch("-989646472", new Object[]{this, str, list, Boolean.valueOf(z)});
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        kotlin.jvm.internal.i.f(list, "paramKeys");
        try {
            Uri uri = Uri.parse(str);
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            kotlin.jvm.internal.i.e(queryParameterNames, "uri.queryParameterNames");
            List listD0 = kotlin.collections.y.d0(queryParameterNames);
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : listD0) {
                if (!list.contains((String) obj)) {
                    arrayList.add(obj);
                }
            }
            for (String str2 : arrayList) {
                builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
            string = builderClearQuery.build().toString();
            kotlin.jvm.internal.i.e(string, "newUriBuilder.build().toString()");
            try {
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                th = th;
                str = string;
                Result.constructor-impl(kotlin.g.a(th));
                string = str;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (z) {
            return string;
        }
        byte[] bytes = string.getBytes(kotlin.text.d.b);
        kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
        String strA = ph.f.a(bytes);
        kotlin.jvm.internal.i.e(strA, "{\n            MD5Utils.g….toByteArray())\n        }");
        return strA;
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
    public final String d(@Nullable String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1507929212")) {
            return (String) iSurgeon.surgeon$dispatch("-1507929212", new Object[]{this, str});
        }
        if (str == null || str.length() == 0) {
            return str;
        }
        try {
            obj = Result.constructor-impl(Uri.parse(str).getPath());
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Object obj2 = str;
        if (Result.exceptionOrNull-impl(obj) == null) {
            obj2 = obj;
        }
        return (String) obj2;
    }

    public final boolean e(@NotNull Uri uri, @NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "298767084")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("298767084", new Object[]{this, uri, list})).booleanValue();
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        kotlin.jvm.internal.i.f(list, "regexList");
        if (!list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Pattern.compile((String) it.next()).matcher(uri.toString()).find()) {
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    public final Uri g(@NotNull Uri uri, @NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1337839762")) {
            return (Uri) iSurgeon.surgeon$dispatch("-1337839762", new Object[]{this, uri, list});
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        kotlin.jvm.internal.i.f(list, "paramKeys");
        try {
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            kotlin.jvm.internal.i.e(queryParameterNames, "uri.queryParameterNames");
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : queryParameterNames) {
                if (!list.contains((String) obj)) {
                    arrayList.add(obj);
                }
            }
            for (String str : arrayList) {
                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
            Uri uriBuild = builderClearQuery.build();
            kotlin.jvm.internal.i.e(uriBuild, "newUriBuilder.build()");
            try {
                Result.constructor-impl(kotlin.l.a);
                return uriBuild;
            } catch (Throwable th) {
                th = th;
                uri = uriBuild;
                Result.constructor-impl(kotlin.g.a(th));
                return uri;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @NotNull
    public final String h(@NotNull String str, @NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1908925052")) {
            return (String) iSurgeon.surgeon$dispatch("-1908925052", new Object[]{this, str, list});
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        try {
            Uri uri = Uri.parse(str);
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            kotlin.jvm.internal.i.e(queryParameterNames, "uri.queryParameterNames");
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : queryParameterNames) {
                if (!list.contains((String) obj)) {
                    arrayList.add(obj);
                }
            }
            for (String str2 : arrayList) {
                builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
            String string = builderClearQuery.build().toString();
            kotlin.jvm.internal.i.e(string, "newUriBuilder.build().toString()");
            try {
                Result.constructor-impl(kotlin.l.a);
                return string;
            } catch (Throwable th) {
                th = th;
                str = string;
                Result.constructor-impl(kotlin.g.a(th));
                return str;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
