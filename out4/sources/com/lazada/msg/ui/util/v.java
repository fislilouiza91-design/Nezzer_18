package com.lazada.msg.ui.util;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.constant.EventConstants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nJumpUrlHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JumpUrlHelper.kt\ncom/lazada/msg/ui/util/JumpUrlHelper\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,45:1\n29#2:46\n*S KotlinDebug\n*F\n+ 1 JumpUrlHelper.kt\ncom/lazada/msg/ui/util/JumpUrlHelper\n*L\n29#1:46\n*E\n"})
public final class v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @NotNull
    public static final Uri a(@NotNull Uri uri, @Nullable Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1681017585")) {
            return (Uri) iSurgeon.surgeon$dispatch("1681017585", new Object[]{uri, code});
        }
        kotlin.jvm.internal.i.f(uri, "<this>");
        String id = code != null ? code.getId() : null;
        if (id == null || id.length() == 0) {
            return uri;
        }
        if (!"aecmd".equals(uri.getScheme())) {
            Uri uriBuild = uri.buildUpon().appendQueryParameter(EventConstants.EVENT_KEY_MESSAGE_CODE, id).build();
            kotlin.jvm.internal.i.e(uriBuild, "buildUpon().appendQueryP…Y_MESSAGE_ID, id).build()");
            return uriBuild;
        }
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter == null || queryParameter.length() == 0) {
            return uri;
        }
        Uri uri2 = Uri.parse(queryParameter);
        kotlin.jvm.internal.i.e(uri2, "parse(this)");
        String string = uri2.buildUpon().appendQueryParameter(EventConstants.EVENT_KEY_MESSAGE_CODE, id).build().toString();
        kotlin.jvm.internal.i.e(string, "targetUrl\n              …              .toString()");
        return q0.a(uri, string);
    }
}
