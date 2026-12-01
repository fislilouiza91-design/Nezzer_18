package com.ahe.jscore.adapter.useragent.impl;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.ahe.jscore.adapter.useragent.IUserAgentAdapter;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/ahe/jscore/adapter/useragent/impl/DefaultUserAgentAdapter;", "Lcom/ahe/jscore/adapter/useragent/IUserAgentAdapter;", "()V", "defaultUA", CodeInputView.EMPTY_TEXT, "getUserAgent", "context", "Landroid/content/Context;", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DefaultUserAgentAdapter implements IUserAgentAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private String defaultUA = CodeInputView.EMPTY_TEXT;

    @Override // com.ahe.jscore.adapter.useragent.IUserAgentAdapter
    @NotNull
    public String getUserAgent(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1751597748")) {
            return (String) iSurgeon.surgeon$dispatch("1751597748", new Object[]{this, context});
        }
        if (context == null || !TextUtils.isEmpty(this.defaultUA)) {
            return this.defaultUA;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
            sb2.append(Build.MODEL);
            sb2.append("(Android/");
            sb2.append(Build.VERSION.SDK_INT);
            sb2.append(") AliApp(");
            sb2.append(packageName);
            sb2.append("/");
            sb2.append(packageInfo.versionName);
            sb2.append(") Weex/0.26.5.67-ae ");
            StringBuilder sb3 = new StringBuilder();
            sb3.append(displayMetrics.widthPixels);
            sb3.append('x');
            sb3.append(displayMetrics.heightPixels);
            sb2.append(sb3.toString());
            String string = sb2.toString();
            i.e(string, "builder.toString()");
            this.defaultUA = string;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return this.defaultUA;
    }
}
