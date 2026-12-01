package v1;

import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(19)
public final class b {
    @DoNotInline
    public static int a(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getContentChangeTypes();
    }

    @DoNotInline
    public static void b(AccessibilityEvent accessibilityEvent, int i12) {
        accessibilityEvent.setContentChangeTypes(i12);
    }
}
