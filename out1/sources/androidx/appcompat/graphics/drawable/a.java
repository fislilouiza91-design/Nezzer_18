package androidx.appcompat.graphics.drawable;

import com.taobao.message.kit.ConfigManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a {
    public static float a(float f10, float f11, float f12, float f13) {
        return ((f10 - f11) * f12) + f13;
    }

    public static Object b(String str) {
        return ConfigManager.getInstance().getEnvParamsProvider().getRemoteApis().get(str);
    }
}
