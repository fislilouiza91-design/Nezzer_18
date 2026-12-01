package s2;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(23)
public class o extends n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f15740i = true;

    @Override // s2.m
    @SuppressLint({"NewApi"})
    public void d(int i10, @NonNull View view) {
        if (Build.VERSION.SDK_INT == 28) {
            super.d(i10, view);
        } else if (f15740i) {
            try {
                com.huawei.hms.framework.common.h.b(i10, view);
            } catch (NoSuchMethodError unused) {
                f15740i = false;
            }
        }
    }
}
