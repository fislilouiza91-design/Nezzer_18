package com.alibaba.aliexpress.android.search.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.aliexpress.android.search.widget.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.s;
import com.aliexpress.android.aeaicart.ui.dialog.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FloatingSearchView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String CAMERA_GIF_SHOW_TIMESTAMP = "imagesearch.gif.timestamp";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f7548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f7549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f7550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewGroup f7551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f7552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f7553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f7554h;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2015573014")) {
                iSurgeon.surgeon$dispatch("2015573014", new Object[]{this, view});
            }
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "5469173")) {
                iSurgeon.surgeon$dispatch("5469173", new Object[]{this, view});
                return;
            }
            FloatingSearchView floatingSearchView = FloatingSearchView.this;
            if (floatingSearchView.f7554h != null) {
                ((g) floatingSearchView.f7554h).a();
            }
        }
    }

    public interface c {
    }

    public interface d {
    }

    public interface e {
    }

    public FloatingSearchView(Context context) {
        super(context);
        this.f7547a = context;
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635363198")) {
            iSurgeon.surgeon$dispatch("-635363198", new Object[]{this});
            return;
        }
        View viewInflate = LayoutInflater.from(this.f7547a).inflate(2131560825, (ViewGroup) this, true);
        setOnClickListener(new a());
        this.f7548b = (ImageView) viewInflate.findViewById(2131364525);
        this.f7549c = (ImageView) viewInflate.findViewById(2131365822);
        this.f7550d = (TextView) viewInflate.findViewById(2131366252);
        this.f7551e = (ViewGroup) viewInflate.findViewById(2131366052);
        this.f7548b.setOnClickListener(new s(this, 3));
        this.f7549c.setOnClickListener(new t(this, 4));
        this.f7551e.setOnClickListener(new b());
    }

    public TextView getShadingTextView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1809698176") ? (TextView) iSurgeon.surgeon$dispatch("-1809698176", new Object[]{this}) : this.f7550d;
    }

    public void setHintVisible(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1610157931")) {
            iSurgeon.surgeon$dispatch("1610157931", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            this.f7550d.setVisibility(0);
        } else {
            this.f7550d.setVisibility(8);
        }
    }

    public void setLeftActionIcon(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1322717245")) {
            iSurgeon.surgeon$dispatch("-1322717245", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f7548b.setImageResource(i10);
        }
    }

    public void setLeftActionIconVisible(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1696000540")) {
            iSurgeon.surgeon$dispatch("1696000540", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            this.f7548b.setVisibility(0);
        } else {
            this.f7548b.setVisibility(8);
        }
    }

    public void setLeftClickListener(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "312158559")) {
            iSurgeon.surgeon$dispatch("312158559", new Object[]{this, cVar});
        } else {
            this.f7552f = cVar;
        }
    }

    public void setMarqueenVisible(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184883654")) {
            iSurgeon.surgeon$dispatch("1184883654", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        View viewFindViewById = findViewById(2131366261);
        if (viewFindViewById == null) {
            return;
        }
        if (z10) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public void setRighClickListener(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1894650003")) {
            iSurgeon.surgeon$dispatch("-1894650003", new Object[]{this, dVar});
        } else {
            this.f7553g = dVar;
        }
    }

    public void setRightActionIcon(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1172225907")) {
            iSurgeon.surgeon$dispatch("-1172225907", new Object[]{this, drawable});
        } else {
            this.f7549c.setImageDrawable(drawable);
        }
    }

    public void setRightActionIconVisible(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1204132923")) {
            iSurgeon.surgeon$dispatch("-1204132923", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            this.f7549c.setVisibility(0);
        } else {
            this.f7549c.setVisibility(8);
        }
    }

    public void setSearchHintClickListener(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "274614943")) {
            iSurgeon.surgeon$dispatch("274614943", new Object[]{this, eVar});
        } else {
            this.f7554h = eVar;
        }
    }

    public void setSearchHintText(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1064556631")) {
            iSurgeon.surgeon$dispatch("-1064556631", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        TextView textView = this.f7550d;
        if (textView != null) {
            textView.setText(i10);
        }
    }

    public void showBackgroundResource(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1423124394")) {
            iSurgeon.surgeon$dispatch("1423124394", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f7551e.setBackgroundResource(i10);
        }
    }

    public void setLeftActionIcon(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1598067100")) {
            iSurgeon.surgeon$dispatch("-1598067100", new Object[]{this, drawable});
        } else {
            this.f7548b.setImageDrawable(drawable);
        }
    }

    public void setSearchHintText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1825532444")) {
            iSurgeon.surgeon$dispatch("-1825532444", new Object[]{this, str});
            return;
        }
        TextView textView = this.f7550d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public FloatingSearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7547a = context;
        a();
    }
}
