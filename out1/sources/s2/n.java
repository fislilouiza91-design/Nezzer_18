package s2;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(22)
public class n extends m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f15739h = true;

    @Override // s2.m
    @SuppressLint({"NewApi"})
    public void b(@NonNull View view, int i10, int i11, int i12, int i13) {
        if (f15739h) {
            try {
                com.huawei.hms.framework.common.g.b(view, i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f15739h = false;
            }
        }
    }
}
