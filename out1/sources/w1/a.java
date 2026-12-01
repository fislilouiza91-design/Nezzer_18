package w1;

import android.graphics.Path;
import android.view.animation.PathInterpolator;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.alibaba.fastjson.parser.JSONToken;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(JSONToken.SET)
public final class a {
    @DoNotInline
    public static PathInterpolator a(float f10, float f11) {
        return new PathInterpolator(f10, f11);
    }

    @DoNotInline
    public static PathInterpolator b(float f10, float f11, float f12, float f13) {
        return new PathInterpolator(f10, f11, f12, f13);
    }

    @DoNotInline
    public static PathInterpolator c(Path path) {
        return new PathInterpolator(path);
    }
}
