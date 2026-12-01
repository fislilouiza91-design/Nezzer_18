package com.aliexpress.component.webview;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.push.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-801413289")) {
            return (String) iSurgeon.surgeon$dispatch("-801413289", new Object[]{str, str2, str3});
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str;
        }
        String strD = d(str, str2);
        return (TextUtils.isEmpty(strD) || TextUtils.isEmpty(str3)) ? strD : Uri.parse(strD).buildUpon().appendQueryParameter(str2, str3).toString();
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-880803432") ? ((Boolean) iSurgeon.surgeon$dispatch("-880803432", new Object[0])).booleanValue() : o.b("webview_simple", "enable_multi_webview", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2123668062") ? ((Boolean) iSurgeon.surgeon$dispatch("-2123668062", new Object[0])).booleanValue() : o.b("webview_simple", "show_share_action", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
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
    public static String d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1472754458")) {
            return (String) iSurgeon.surgeon$dispatch("1472754458", new Object[]{str, str2});
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).fragment(uri.getFragment());
        for (String str3 : uri.getQueryParameterNames()) {
            if (!str2.equals(str3)) {
                builder.appendQueryParameter(str3, uri.getQueryParameter(str3));
            }
        }
        return builder.toString();
    }
}
