package androidx.appcompat.graphics.drawable;

import com.taobao.message.kit.ConfigManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a {
    public static float a(float f12, float f13, float f14, float f15) {
        return ((f12 - f13) * f14) + f15;
    }

    public static Object b(String str) {
        return ConfigManager.getInstance().getEnvParamsProvider().getRemoteApis().get(str);
    }
}
