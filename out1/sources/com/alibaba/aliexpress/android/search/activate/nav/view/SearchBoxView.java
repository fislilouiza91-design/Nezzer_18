package com.alibaba.aliexpress.android.search.activate.nav.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SearchBoxView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f6713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f6714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewGroup f6715d;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2041123757")) {
                iSurgeon.surgeon$dispatch("2041123757", new Object[]{this, view});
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
            if (InstrumentAPI.support(iSurgeon, "31019916")) {
                iSurgeon.surgeon$dispatch("31019916", new Object[]{this, view});
            } else {
                SearchBoxView.access$000(SearchBoxView.this);
            }
        }
    }

    public class c implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1979083925")) {
                iSurgeon.surgeon$dispatch("-1979083925", new Object[]{this, view});
            } else {
                SearchBoxView.access$100(SearchBoxView.this);
            }
        }
    }

    public interface d {
    }

    public interface e {
    }

    public interface f {
    }

    public SearchBoxView(@NonNull Context context) {
        super(context);
        this.f6712a = context;
        a();
    }

    public static /* synthetic */ d access$000(SearchBoxView searchBoxView) {
        searchBoxView.getClass();
        return null;
    }

    public static /* synthetic */ f access$100(SearchBoxView searchBoxView) {
        searchBoxView.getClass();
        return null;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "742757657")) {
            iSurgeon.surgeon$dispatch("742757657", new Object[]{this});
            return;
        }
        View viewInflate = LayoutInflater.from(this.f6712a).inflate(2131560953, (ViewGroup) this, true);
        dh0.f.j(viewInflate);
        setOnClickListener(new a());
        this.f6713b = (ImageView) viewInflate.findViewById(2131364525);
        this.f6714c = (TextView) viewInflate.findViewById(2131366252);
        this.f6715d = (ViewGroup) viewInflate.findViewById(2131366052);
        this.f6713b.setOnClickListener(new b());
        this.f6715d.setOnClickListener(new c());
    }

    public void setLeftActionIcon(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-522317798")) {
            iSurgeon.surgeon$dispatch("-522317798", new Object[]{this, Integer.valueOf(i10)});
        } else if (i10 > 0) {
            this.f6713b.setImageResource(i10);
        }
    }

    public void setLeftClickListener(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954269919")) {
            iSurgeon.surgeon$dispatch("1954269919", new Object[]{this, dVar});
        }
    }

    public void setRighClickListener(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-715924243")) {
            iSurgeon.surgeon$dispatch("-715924243", new Object[]{this, eVar});
        }
    }

    public void setSearchHintClickListener(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "997558623")) {
            iSurgeon.surgeon$dispatch("997558623", new Object[]{this, fVar});
        }
    }

    public void setSearchHintText(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264157184")) {
            iSurgeon.surgeon$dispatch("-264157184", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        TextView textView = this.f6714c;
        if (textView != null) {
            textView.setText(i10);
        }
    }

    public void setLeftActionIcon(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1433564845")) {
            iSurgeon.surgeon$dispatch("1433564845", new Object[]{this, drawable});
        } else {
            this.f6713b.setImageDrawable(drawable);
        }
    }

    public void setSearchHintText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "770920045")) {
            iSurgeon.surgeon$dispatch("770920045", new Object[]{this, str});
            return;
        }
        TextView textView = this.f6714c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public SearchBoxView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6712a = context;
        a();
    }
}
