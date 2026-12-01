package androidx.p004work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.p004work.Constraints;
import androidx.p004work.ContentUriTriggers;
import androidx.p004work.impl.model.WorkTypeConverters;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"BanParcelableUsage"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ParcelableConstraints implements Parcelable {
    public static final Parcelable.Creator<ParcelableConstraints> CREATOR = new Parcelable.Creator<ParcelableConstraints>() { // from class: androidx.work.multiprocess.parcelable.ParcelableConstraints.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParcelableConstraints createFromParcel(Parcel parcel) {
            return new ParcelableConstraints(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParcelableConstraints[] newArray(int i10) {
            return new ParcelableConstraints[i10];
        }
    };
    private final Constraints mConstraints;

    public ParcelableConstraints(@NonNull Constraints constraints) {
        this.mConstraints = constraints;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public Constraints getConstraints() {
        return this.mConstraints;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeInt(WorkTypeConverters.networkTypeToInt(this.mConstraints.getRequiredNetworkType()));
        ParcelUtils.writeBooleanValue(parcel, this.mConstraints.requiresBatteryNotLow());
        ParcelUtils.writeBooleanValue(parcel, this.mConstraints.requiresCharging());
        ParcelUtils.writeBooleanValue(parcel, this.mConstraints.requiresStorageNotLow());
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 23) {
            ParcelUtils.writeBooleanValue(parcel, this.mConstraints.requiresDeviceIdle());
        }
        if (i11 >= 24) {
            boolean zHasContentUriTriggers = this.mConstraints.hasContentUriTriggers();
            ParcelUtils.writeBooleanValue(parcel, zHasContentUriTriggers);
            if (zHasContentUriTriggers) {
                parcel.writeByteArray(WorkTypeConverters.contentUriTriggersToByteArray(this.mConstraints.getContentUriTriggers()));
            }
            parcel.writeLong(this.mConstraints.getTriggerMaxContentDelay());
            parcel.writeLong(this.mConstraints.getTriggerContentUpdateDelay());
        }
    }

    public ParcelableConstraints(@NonNull Parcel parcel) {
        Constraints.Builder builder = new Constraints.Builder();
        builder.setRequiredNetworkType(WorkTypeConverters.intToNetworkType(parcel.readInt()));
        builder.setRequiresBatteryNotLow(ParcelUtils.readBooleanValue(parcel));
        builder.setRequiresCharging(ParcelUtils.readBooleanValue(parcel));
        builder.setRequiresStorageNotLow(ParcelUtils.readBooleanValue(parcel));
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 23) {
            builder.setRequiresDeviceIdle(ParcelUtils.readBooleanValue(parcel));
        }
        if (i10 >= 24) {
            if (ParcelUtils.readBooleanValue(parcel)) {
                for (ContentUriTriggers.Trigger trigger : WorkTypeConverters.byteArrayToContentUriTriggers(parcel.createByteArray()).getTriggers()) {
                    builder.addContentUriTrigger(trigger.getUri(), trigger.shouldTriggerForDescendants());
                }
            }
            long j10 = parcel.readLong();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            builder.setTriggerContentMaxDelay(j10, timeUnit);
            builder.setTriggerContentUpdateDelay(parcel.readLong(), timeUnit);
        }
        this.mConstraints = builder.build();
    }
}
