package pn1;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlTextView;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.ArrayList;
import java.util.Iterator;
import rf1.i;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static Integer c;
    public final HtmlTextView a;
    public final ArrayList b = new ArrayList();

    public c(@NonNull HtmlTextView htmlTextView) {
        this.a = htmlTextView;
    }

    public abstract void a();

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1730379179")) {
            iSurgeon.surgeon$dispatch("-1730379179", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return;
        }
        int iE = e();
        if (g(iE)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "909547884")) {
                iSurgeon2.surgeon$dispatch("909547884", new Object[]{this, Integer.valueOf(iE)});
            } else {
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    ((i) it.next()).b(iE, Integer.MIN_VALUE);
                }
            }
            c();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1220802024")) {
            iSurgeon.surgeon$dispatch("-1220802024", new Object[]{this});
        } else {
            i();
            this.b.clear();
        }
    }

    public int d(int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-212910536")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-212910536", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)})).intValue();
        }
        int i4 = i2 - i3;
        if (i4 > 0) {
            return i4;
        }
        int i5 = i - i3;
        if (i5 > 0) {
            return i5;
        }
        AppCompatTextView appCompatTextView = this.a;
        if (appCompatTextView.isLayoutRequested() || i2 != -2) {
            return 0;
        }
        Context context = appCompatTextView.getContext();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "172251571")) {
            return ((Integer) iSurgeon2.surgeon$dispatch("172251571", new Object[]{context})).intValue();
        }
        if (c == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW);
            l.c(windowManager, "Argument must not be null");
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            c = Integer.valueOf(Math.max(point.x, point.y));
        }
        return c.intValue();
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1439878948")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1439878948", new Object[]{this})).intValue();
        }
        AppCompatTextView appCompatTextView = this.a;
        int paddingRight = appCompatTextView.getPaddingRight() + appCompatTextView.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
        return d(appCompatTextView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
    }

    public final void f(@NonNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1036709343")) {
            iSurgeon.surgeon$dispatch("-1036709343", new Object[]{this, iVar});
            return;
        }
        int iE = e();
        if (g(iE)) {
            iVar.b(iE, Integer.MIN_VALUE);
            return;
        }
        ArrayList arrayList = this.b;
        if (!arrayList.contains(iVar)) {
            arrayList.add(iVar);
        }
        a();
    }

    public final boolean g(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-571710677")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-571710677", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2021757953")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("-2021757953", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        return i > 0 || i == Integer.MIN_VALUE;
    }

    public final void h(@NonNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1928227386")) {
            iSurgeon.surgeon$dispatch("1928227386", new Object[]{this, iVar});
        } else {
            this.b.remove(iVar);
        }
    }

    public abstract void i();
}
