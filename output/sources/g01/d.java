package g01;

import android.graphics.Typeface;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EditText f53278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f53279b = new a();

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1083141927")) {
                iSurgeon.surgeon$dispatch("1083141927", new Object[]{this, editable});
            } else {
                d.this.c();
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1243655548")) {
                iSurgeon.surgeon$dispatch("1243655548", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "253001756")) {
                iSurgeon.surgeon$dispatch("253001756", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }
    }

    public final void a(@NotNull EditText editText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-501984019")) {
            iSurgeon.surgeon$dispatch("-501984019", new Object[]{this, editText});
            return;
        }
        kotlin.jvm.internal.i.f(editText, "editText");
        b();
        this.f53278a = editText;
        editText.addTextChangedListener(this.f53279b);
        c();
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484180612")) {
            iSurgeon.surgeon$dispatch("484180612", new Object[]{this});
            return;
        }
        EditText editText = this.f53278a;
        if (editText != null) {
            editText.removeTextChangedListener(this.f53279b);
        }
        this.f53278a = null;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-652954559")) {
            iSurgeon.surgeon$dispatch("-652954559", new Object[]{this});
            return;
        }
        EditText editText = this.f53278a;
        if (editText != null) {
            Editable text = editText.getText();
            if (text != null ? !TextUtils.isEmpty(text.toString()) : false) {
                editText.setTypeface(Typeface.create(editText.getTypeface(), 1));
            } else {
                editText.setTypeface(Typeface.create(editText.getTypeface(), 0));
            }
        }
    }
}
