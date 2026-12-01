package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.health.tools.HealthAbUtils;
import com.aliexpress.module.launcher.task.AeOneTimeTask;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitEmojiCompat;", "Lcom/aliexpress/module/launcher/task/AeOneTimeTask;", "<init>", "()V", "Landroid/app/Application;", "application", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitEmojiCompat extends AeOneTimeTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitEmojiCompat";

    public InitEmojiCompat() {
        super(TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onExcute$lambda$1$lambda$0(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635168635")) {
            iSurgeon.surgeon$dispatch("-635168635", new Object[]{application});
            return;
        }
        try {
            kotlin.jvm.internal.i.c(new EmojiCompatInitializer().create(application));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onExcute(@Nullable Application application, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-448822547")) {
            iSurgeon.surgeon$dispatch("-448822547", new Object[]{this, application, params});
            return;
        }
        if (application != null) {
            try {
                if (HealthAbUtils.a.e()) {
                    return;
                }
                new Handler(Looper.getMainLooper()).post(new b8.a(application, 2));
            } catch (Exception e) {
                e.printStackTrace();
                kotlin.l lVar = kotlin.l.a;
            }
        }
    }
}
