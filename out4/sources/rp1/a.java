package rp1;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.settings.OfficialSortActivity;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends RecyclerView.ItemDecoration {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int b;
    public final int c;
    public int d;
    public int e;
    public boolean f = true;
    public final Rect g = new Rect();

    @NonNull
    public Drawable a = new ShapeDrawable();

    public a(@NonNull OfficialSortActivity officialSortActivity) {
        this.b = officialSortActivity.getResources().getDimensionPixelSize(2131166038);
        a(0);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-754780608")) {
            iSurgeon.surgeon$dispatch("-754780608", new Object[]{this, 1});
        } else {
            this.c = 1;
        }
    }

    public final void a(@ColorInt int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922192650")) {
            iSurgeon.surgeon$dispatch("-1922192650", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        Drawable drawableD = p1.a.d(this.a);
        this.a = drawableD;
        p1.a.b.g(drawableD, i);
    }

    public final void b(@NonNull OfficialSortActivity officialSortActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1447434694")) {
            iSurgeon.surgeon$dispatch("-1447434694", new Object[]{this, officialSortActivity, 2131100757});
        } else {
            a(ContextCompat.b(officialSortActivity, 2131100757));
        }
    }

    public final void c(@Px int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1175793497")) {
            iSurgeon.surgeon$dispatch("-1175793497", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.e = i;
        }
    }

    public final void d(@Px int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1466933550")) {
            iSurgeon.surgeon$dispatch("1466933550", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.d = i;
        }
    }

    public final void e(@Px int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1986000889")) {
            iSurgeon.surgeon$dispatch("-1986000889", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.b = i;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155601391")) {
            iSurgeon.surgeon$dispatch("155601391", new Object[]{this, Boolean.FALSE});
        } else {
            this.f = false;
        }
    }

    public final boolean g(@NonNull RecyclerView recyclerView, @NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1703240054")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1703240054", new Object[]{this, recyclerView, view})).booleanValue();
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        boolean z = adapter != null && childAdapterPosition == adapter.getItemCount() - 1;
        if (childAdapterPosition != -1 && (!z || this.f)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "713762404") ? ((Boolean) iSurgeon2.surgeon$dispatch("713762404", new Object[]{this, Integer.valueOf(childAdapterPosition), adapter})).booleanValue() : true) {
                return true;
            }
        }
        return false;
    }

    public final void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "947320934")) {
            iSurgeon.surgeon$dispatch("947320934", new Object[]{this, rect, view, recyclerView, state});
            return;
        }
        rect.set(0, 0, 0, 0);
        if (g(recyclerView, view)) {
            if (this.c == 1) {
                rect.bottom = this.b;
            } else {
                rect.right = this.b;
            }
        }
    }

    public final void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int height;
        int paddingTop;
        int width;
        int paddingLeft;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1128738570")) {
            iSurgeon.surgeon$dispatch("1128738570", new Object[]{this, canvas, recyclerView, state});
            return;
        }
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        int i2 = this.c;
        Rect rect = this.g;
        if (i2 != 1) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1430866780")) {
                iSurgeon2.surgeon$dispatch("1430866780", new Object[]{this, canvas, recyclerView});
                return;
            }
            canvas.save();
            if (recyclerView.getClipToPadding()) {
                paddingTop = recyclerView.getPaddingTop();
                height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
                canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
            } else {
                height = recyclerView.getHeight();
                paddingTop = 0;
            }
            int i3 = paddingTop + this.d;
            int i4 = height - this.e;
            int childCount = recyclerView.getChildCount();
            while (i < childCount) {
                View childAt = recyclerView.getChildAt(i);
                if (g(recyclerView, childAt)) {
                    recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, rect);
                    int iRound = Math.round(childAt.getTranslationX()) + rect.right;
                    this.a.setBounds(iRound - this.b, i3, iRound, i4);
                    this.a.draw(canvas);
                }
                i++;
            }
            canvas.restore();
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-81366418")) {
            iSurgeon3.surgeon$dispatch("-81366418", new Object[]{this, canvas, recyclerView});
            return;
        }
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        boolean z = ViewCompat.e.d(recyclerView) == 1;
        int i5 = paddingLeft + (z ? this.e : this.d);
        int i6 = width - (z ? this.d : this.e);
        int childCount2 = recyclerView.getChildCount();
        while (i < childCount2) {
            View childAt2 = recyclerView.getChildAt(i);
            if (g(recyclerView, childAt2)) {
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt2, rect);
                int iRound2 = Math.round(childAt2.getTranslationY()) + rect.bottom;
                this.a.setBounds(i5, iRound2 - this.b, i6, iRound2);
                this.a.draw(canvas);
            }
            i++;
        }
        canvas.restore();
    }
}
