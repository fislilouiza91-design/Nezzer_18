package com.aliexpress.android.aeflash.config;

import android.app.Application;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Landroid/content/SharedPreferences;"}, k = 3, mv = {1, 5, 1}, xi = 48)
public final class ConfigRepository$errorCommandSP$2 extends Lambda implements kv1.a<SharedPreferences> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ConfigRepository$errorCommandSP$2 INSTANCE = new ConfigRepository$errorCommandSP$2();

    public ConfigRepository$errorCommandSP$2() {
        super(0);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final SharedPreferences m155invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261778922")) {
            return (SharedPreferences) iSurgeon.surgeon$dispatch("-1261778922", new Object[]{this});
        }
        Application applicationD = AESreFlash.f.a().d();
        if (applicationD == null) {
            return null;
        }
        return applicationD.getSharedPreferences("ae_sre_error_config", 0);
    }
}
