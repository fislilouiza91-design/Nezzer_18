package lm1;

import androidx.annotation.StringRes;
import com.aliexpress.common.util.ToastUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface k {
    void showToast(@StringRes int i, int i2, @NotNull ToastUtil.ToastType toastType);

    void showToast(@Nullable String str, int i, @NotNull ToastUtil.ToastType toastType);
}
