package v1;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final AccessibilityNodeProvider f16567a;

    @RequiresApi(16)
    public static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x f16568a;

        public a(x xVar) {
            this.f16568a = xVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            w wVarA = this.f16568a.a(i10);
            if (wVarA == null) {
                return null;
            }
            return wVarA.f16548a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i10) {
            this.f16568a.getClass();
            return null;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f16568a.c(i10, i11, bundle);
        }
    }

    @RequiresApi(19)
    public static class b extends a {
        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo findFocus(int i10) {
            w wVarB = this.f16568a.b(i10);
            if (wVarB == null) {
                return null;
            }
            return wVarB.f16548a;
        }
    }

    @RequiresApi(26)
    public static class c extends b {
        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f16568a.getClass();
        }
    }

    public x() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f16567a = new c(this);
        } else {
            this.f16567a = new b(this);
        }
    }

    @Nullable
    public w a(int i10) {
        return null;
    }

    @Nullable
    public w b(int i10) {
        return null;
    }

    public boolean c(int i10, int i11, @Nullable Bundle bundle) {
        return false;
    }

    public x(@Nullable AccessibilityNodeProvider accessibilityNodeProvider) {
        this.f16567a = accessibilityNodeProvider;
    }
}
