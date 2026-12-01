package com.lazada.msg.ui.view;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.data.Message;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final int[] d = {R.attr.state_checked};
    public boolean a;
    public boolean b;
    public boolean c;

    public static class SavedState extends AbsSavedState {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        boolean checked;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void readFromParcel(@NonNull Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-301398959")) {
                iSurgeon.surgeon$dispatch("-301398959", new Object[]{this, parcel});
            } else {
                this.checked = parcel.readInt() == 1;
            }
        }

        public void writeToParcel(@NonNull Parcel parcel, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2118864152")) {
                iSurgeon.surgeon$dispatch("2118864152", new Object[]{this, parcel, Integer.valueOf(i)});
            } else {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.checked ? 1 : 0);
            }
        }

        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object createFromParcel(@NonNull Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1269430691") ? (SavedState) iSurgeon.surgeon$dispatch("1269430691", new Object[]{this, parcel}) : new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1320186394") ? (SavedState[]) iSurgeon.surgeon$dispatch("1320186394", new Object[]{this, Integer.valueOf(i)}) : new SavedState[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-592795519") ? (SavedState) iSurgeon.surgeon$dispatch("-592795519", new Object[]{this, parcel, classLoader}) : new SavedState(parcel, classLoader);
            }
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            readFromParcel(parcel);
        }
    }

    public class a extends androidx.core.view.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onInitializeAccessibilityEvent(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-678637563")) {
                iSurgeon.surgeon$dispatch("-678637563", new Object[]{this, view, accessibilityEvent});
            } else {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
            }
        }

        public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull w wVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1972567567")) {
                iSurgeon.surgeon$dispatch("1972567567", new Object[]{this, view, wVar});
                return;
            }
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            CheckableImageButton checkableImageButton = CheckableImageButton.this;
            wVar.i(checkableImageButton.isCheckable());
            wVar.a.setChecked(checkableImageButton.isChecked());
        }
    }

    public CheckableImageButton(Context context) {
        this(context, null);
    }

    public boolean isCheckable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-164199935") ? ((Boolean) iSurgeon.surgeon$dispatch("-164199935", new Object[]{this})).booleanValue() : this.b;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1111894300") ? ((Boolean) iSurgeon.surgeon$dispatch("1111894300", new Object[]{this})).booleanValue() : this.a;
    }

    public boolean isPressable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1367655834") ? ((Boolean) iSurgeon.surgeon$dispatch("-1367655834", new Object[]{this})).booleanValue() : this.c;
    }

    public int[] onCreateDrawableState(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1165719874")) {
            return (int[]) iSurgeon.surgeon$dispatch("-1165719874", new Object[]{this, Integer.valueOf(i)});
        }
        return this.a ? View.mergeDrawableStates(super/*android.widget.ImageButton*/.onCreateDrawableState(i + 1), d) : super/*android.widget.ImageButton*/.onCreateDrawableState(i);
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-438811669")) {
            iSurgeon.surgeon$dispatch("-438811669", new Object[]{this, parcelable});
        } else {
            if (!(parcelable instanceof SavedState)) {
                super/*android.widget.ImageButton*/.onRestoreInstanceState(parcelable);
                return;
            }
            SavedState savedState = (SavedState) parcelable;
            super/*android.widget.ImageButton*/.onRestoreInstanceState(savedState.getSuperState());
            setChecked(savedState.checked);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.os.Parcelable, com.lazada.msg.ui.view.CheckableImageButton$SavedState] */
    @NonNull
    public Parcelable onSaveInstanceState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-139929544")) {
            return (Parcelable) iSurgeon.surgeon$dispatch("-139929544", new Object[]{this});
        }
        ?? savedState = new SavedState(super/*android.widget.ImageButton*/.onSaveInstanceState());
        savedState.checked = this.a;
        return savedState;
    }

    public void setCheckable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-360627201")) {
            iSurgeon.surgeon$dispatch("-360627201", new Object[]{this, Boolean.valueOf(z)});
        } else if (this.b != z) {
            this.b = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1919565244")) {
            iSurgeon.surgeon$dispatch("-1919565244", new Object[]{this, Boolean.valueOf(z)});
        } else {
            if (!this.b || this.a == z) {
                return;
            }
            this.a = z;
            refreshDrawableState();
            sendAccessibilityEvent(Message.FLAG_RET);
        }
    }

    public void setPressable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "986945594")) {
            iSurgeon.surgeon$dispatch("986945594", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }

    public void setPressed(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-850007745")) {
            iSurgeon.surgeon$dispatch("-850007745", new Object[]{this, Boolean.valueOf(z)});
        } else if (this.c) {
            super/*android.widget.ImageButton*/.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1104750017")) {
            iSurgeon.surgeon$dispatch("1104750017", new Object[]{this});
        } else {
            setChecked(true ^ this.a);
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130969545);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CheckableImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = true;
        this.c = true;
        ViewCompat.p(this, new a());
    }
}
