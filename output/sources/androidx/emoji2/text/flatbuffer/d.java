package androidx.emoji2.text.flatbuffer;

import com.facebook.internal.FeatureManager;
import com.facebook.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d implements FeatureManager.a {
    public static String a(int i12, int i13, String str, String str2) {
        return str + i12 + str2 + i13;
    }

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z12) {
        if (z12) {
            p.f42897p = true;
        }
    }
}
