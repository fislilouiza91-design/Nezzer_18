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
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.data.Message;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CheckableImageView extends AppCompatImageView implements Checkable {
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
            if (InstrumentAPI.support(iSurgeon, "124374526")) {
                iSurgeon.surgeon$dispatch("124374526", new Object[]{this, parcel});
            } else {
                this.checked = parcel.readInt() == 1;
            }
        }

        public void writeToParcel(@NonNull Parcel parcel, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1750329659")) {
                iSurgeon.surgeon$dispatch("-1750329659", new Object[]{this, parcel, Integer.valueOf(i)});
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
                return InstrumentAPI.support(iSurgeon, "1602871433") ? (SavedState) iSurgeon.surgeon$dispatch("1602871433", new Object[]{this, parcel}) : new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-860296838") ? (SavedState[]) iSurgeon.surgeon$dispatch("-860296838", new Object[]{this, Integer.valueOf(i)}) : new SavedState[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1575657377") ? (SavedState) iSurgeon.surgeon$dispatch("1575657377", new Object[]{this, parcel, classLoader}) : new SavedState(parcel, classLoader);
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
            if (InstrumentAPI.support(iSurgeon, "1306162674")) {
                iSurgeon.surgeon$dispatch("1306162674", new Object[]{this, view, accessibilityEvent});
            } else {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setChecked(CheckableImageView.this.isChecked());
            }
        }

        public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull w wVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "173925052")) {
                iSurgeon.surgeon$dispatch("173925052", new Object[]{this, view, wVar});
                return;
            }
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            CheckableImageView checkableImageView = CheckableImageView.this;
            wVar.i(checkableImageView.isCheckable());
            wVar.a.setChecked(checkableImageView.isChecked());
        }
    }

    public CheckableImageView(Context context) {
        this(context, null);
    }

    public boolean isCheckable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1836505780") ? ((Boolean) iSurgeon.surgeon$dispatch("1836505780", new Object[]{this})).booleanValue() : this.b;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1692724593") ? ((Boolean) iSurgeon.surgeon$dispatch("-1692724593", new Object[]{this})).booleanValue() : this.a;
    }

    public boolean isPressable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "633049881") ? ((Boolean) iSurgeon.surgeon$dispatch("633049881", new Object[]{this})).booleanValue() : this.c;
    }

    public int[] onCreateDrawableState(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "564030193")) {
            return (int[]) iSurgeon.surgeon$dispatch("564030193", new Object[]{this, Integer.valueOf(i)});
        }
        return this.a ? View.mergeDrawableStates(super/*android.widget.ImageView*/.onCreateDrawableState(i + 1), d) : super/*android.widget.ImageView*/.onCreateDrawableState(i);
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124735522")) {
            iSurgeon.surgeon$dispatch("-124735522", new Object[]{this, parcelable});
        } else {
            if (!(parcelable instanceof SavedState)) {
                super/*android.widget.ImageView*/.onRestoreInstanceState(parcelable);
                return;
            }
            SavedState savedState = (SavedState) parcelable;
            super/*android.widget.ImageView*/.onRestoreInstanceState(savedState.getSuperState());
            setChecked(savedState.checked);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.os.Parcelable, com.lazada.msg.ui.view.CheckableImageView$SavedState] */
    @NonNull
    public Parcelable onSaveInstanceState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-494717525")) {
            return (Parcelable) iSurgeon.surgeon$dispatch("-494717525", new Object[]{this});
        }
        ?? savedState = new SavedState(super/*android.widget.ImageView*/.onSaveInstanceState());
        savedState.checked = this.a;
        return savedState;
    }

    public void setCheckable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827783694")) {
            iSurgeon.surgeon$dispatch("-1827783694", new Object[]{this, Boolean.valueOf(z)});
        } else if (this.b != z) {
            this.b = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "81140471")) {
            iSurgeon.surgeon$dispatch("81140471", new Object[]{this, Boolean.valueOf(z)});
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
        if (InstrumentAPI.support(iSurgeon, "-480210899")) {
            iSurgeon.surgeon$dispatch("-480210899", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }

    public void setPressed(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1150697970")) {
            iSurgeon.surgeon$dispatch("1150697970", new Object[]{this, Boolean.valueOf(z)});
        } else if (this.c) {
            super/*android.widget.ImageView*/.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1513810222")) {
            iSurgeon.surgeon$dispatch("1513810222", new Object[]{this});
        } else {
            setChecked(true ^ this.a);
        }
    }

    public CheckableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CheckableImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = true;
        this.c = true;
        ViewCompat.p(this, new a());
    }
}
