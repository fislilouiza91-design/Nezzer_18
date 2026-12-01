package v1;

import android.view.accessibility.AccessibilityRecord;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(15)
public final class y {
    @DoNotInline
    public static int a(AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollX();
    }

    @DoNotInline
    public static int b(AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollY();
    }

    @DoNotInline
    public static void c(AccessibilityRecord accessibilityRecord, int i12) {
        accessibilityRecord.setMaxScrollX(i12);
    }

    @DoNotInline
    public static void d(AccessibilityRecord accessibilityRecord, int i12) {
        accessibilityRecord.setMaxScrollY(i12);
    }
}
