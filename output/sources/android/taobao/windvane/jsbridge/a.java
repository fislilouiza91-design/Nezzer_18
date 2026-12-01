package android.taobao.windvane.jsbridge;

import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.m;
import kotlin.reflect.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a {
    public static String a(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2.toString();
    }

    public static j b(Class cls, String str, String str2, int i12, m mVar) {
        return mVar.mutableProperty1(new MutablePropertyReference1Impl(cls, str, str2, i12));
    }
}
