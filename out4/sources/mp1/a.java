package mp1;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements View.OnTouchListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final AlertDialog a;
    public final int b;
    public final int c;
    public final int d;
    public final WeakReference<View> e;

    @Nullable
    public final WeakReference<View> f;

    public a(@NonNull AlertDialog alertDialog, @NonNull Rect rect, @NonNull View view, @Nullable ImageButton imageButton) {
        this.a = alertDialog;
        this.b = rect.left;
        this.c = rect.top;
        this.e = new WeakReference<>(view);
        this.f = imageButton == null ? null : new WeakReference<>(imageButton);
        this.d = ViewConfiguration.get(alertDialog.getContext()).getScaledWindowTouchSlop();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a1, code lost:
    
        if (r4.contains(r11.getX(), r11.getY()) != false) goto L20;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(@androidx.annotation.NonNull android.view.View r10, @androidx.annotation.NonNull android.view.MotionEvent r11) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mp1.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
