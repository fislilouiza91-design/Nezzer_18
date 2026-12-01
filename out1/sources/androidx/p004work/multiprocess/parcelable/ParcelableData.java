package androidx.p004work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.c;
import androidx.p004work.Data;
import com.alibaba.fastjson.parser.JSONToken;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"BanParcelableUsage"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ParcelableData implements Parcelable {
    public static final Parcelable.Creator<ParcelableData> CREATOR = new Parcelable.Creator<ParcelableData>() { // from class: androidx.work.multiprocess.parcelable.ParcelableData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParcelableData createFromParcel(@NonNull Parcel parcel) {
            return new ParcelableData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParcelableData[] newArray(int i10) {
            return new ParcelableData[i10];
        }
    };
    private static final byte TYPE_BOOLEAN = 1;
    private static final byte TYPE_BOOLEAN_ARRAY = 8;
    private static final byte TYPE_BYTE = 2;
    private static final byte TYPE_BYTE_ARRAY = 9;
    private static final byte TYPE_DOUBLE = 6;
    private static final byte TYPE_DOUBLE_ARRAY = 13;
    private static final byte TYPE_FLOAT = 5;
    private static final byte TYPE_FLOAT_ARRAY = 12;
    private static final byte TYPE_INTEGER = 3;
    private static final byte TYPE_INTEGER_ARRAY = 10;
    private static final byte TYPE_LONG = 4;
    private static final byte TYPE_LONG_ARRAY = 11;
    private static final byte TYPE_NULL = 0;
    private static final byte TYPE_STRING = 7;
    private static final byte TYPE_STRING_ARRAY = 14;
    private final Data mData;

    public ParcelableData(@NonNull Data data) {
        this.mData = data;
    }

    private void addEntry(@NonNull Parcel parcel, @NonNull Map<String, Object> map) {
        Object objValueOf;
        byte b10 = parcel.readByte();
        switch (b10) {
            case 0:
                objValueOf = null;
                break;
            case 1:
                objValueOf = Boolean.valueOf(ParcelUtils.readBooleanValue(parcel));
                break;
            case 2:
                objValueOf = Byte.valueOf(parcel.readByte());
                break;
            case 3:
                objValueOf = Integer.valueOf(parcel.readInt());
                break;
            case 4:
                objValueOf = Long.valueOf(parcel.readLong());
                break;
            case 5:
                objValueOf = Float.valueOf(parcel.readFloat());
                break;
            case 6:
                objValueOf = Double.valueOf(parcel.readDouble());
                break;
            case 7:
                objValueOf = parcel.readString();
                break;
            case 8:
                objValueOf = Data.convertPrimitiveBooleanArray(parcel.createBooleanArray());
                break;
            case 9:
                objValueOf = Data.convertPrimitiveByteArray(parcel.createByteArray());
                break;
            case 10:
                objValueOf = Data.convertPrimitiveIntArray(parcel.createIntArray());
                break;
            case 11:
                objValueOf = Data.convertPrimitiveLongArray(parcel.createLongArray());
                break;
            case 12:
                objValueOf = Data.convertPrimitiveFloatArray(parcel.createFloatArray());
                break;
            case JSONToken.RBRACE /* 13 */:
                objValueOf = Data.convertPrimitiveDoubleArray(parcel.createDoubleArray());
                break;
            case JSONToken.LBRACKET /* 14 */:
                objValueOf = parcel.createStringArray();
                break;
            default:
                throw new IllegalStateException(c.a(b10, "Unsupported type "));
        }
        map.put(parcel.readString(), objValueOf);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public Data getData() {
        return this.mData;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        Map<String, Object> keyValueMap = this.mData.getKeyValueMap();
        parcel.writeInt(keyValueMap.size());
        for (Map.Entry<String, Object> entry : keyValueMap.entrySet()) {
            writeToParcel(parcel, entry.getKey(), entry.getValue());
        }
    }

    public ParcelableData(@NonNull Parcel parcel) {
        HashMap map = new HashMap();
        int i10 = parcel.readInt();
        for (int i11 = 0; i11 < i10; i11++) {
            addEntry(parcel, map);
        }
        this.mData = new Data(map);
    }

    private void writeToParcel(@NonNull Parcel parcel, @NonNull String str, @Nullable Object obj) {
        if (obj == null) {
            parcel.writeByte(TYPE_NULL);
        } else {
            Class<?> cls = obj.getClass();
            if (cls == Boolean.class) {
                parcel.writeByte(TYPE_BOOLEAN);
                ParcelUtils.writeBooleanValue(parcel, ((Boolean) obj).booleanValue());
            } else if (cls == Byte.class) {
                parcel.writeByte(TYPE_BYTE);
                parcel.writeByte(((Byte) obj).byteValue());
            } else if (cls == Integer.class) {
                parcel.writeByte(TYPE_INTEGER);
                parcel.writeInt(((Integer) obj).intValue());
            } else if (cls == Long.class) {
                parcel.writeByte(TYPE_LONG);
                parcel.writeLong(((Long) obj).longValue());
            } else if (cls == Float.class) {
                parcel.writeByte(TYPE_FLOAT);
                parcel.writeFloat(((Float) obj).floatValue());
            } else if (cls == Double.class) {
                parcel.writeByte(TYPE_DOUBLE);
                parcel.writeDouble(((Double) obj).doubleValue());
            } else if (cls == String.class) {
                parcel.writeByte(TYPE_STRING);
                parcel.writeString((String) obj);
            } else if (cls == Boolean[].class) {
                parcel.writeByte(TYPE_BOOLEAN_ARRAY);
                parcel.writeBooleanArray(Data.convertToPrimitiveArray((Boolean[]) obj));
            } else if (cls == Byte[].class) {
                parcel.writeByte(TYPE_BYTE_ARRAY);
                parcel.writeByteArray(Data.convertToPrimitiveArray((Byte[]) obj));
            } else if (cls == Integer[].class) {
                parcel.writeByte(TYPE_INTEGER_ARRAY);
                parcel.writeIntArray(Data.convertToPrimitiveArray((Integer[]) obj));
            } else if (cls == Long[].class) {
                parcel.writeByte(TYPE_LONG_ARRAY);
                parcel.writeLongArray(Data.convertToPrimitiveArray((Long[]) obj));
            } else if (cls == Float[].class) {
                parcel.writeByte(TYPE_FLOAT_ARRAY);
                parcel.writeFloatArray(Data.convertToPrimitiveArray((Float[]) obj));
            } else if (cls == Double[].class) {
                parcel.writeByte(TYPE_DOUBLE_ARRAY);
                parcel.writeDoubleArray(Data.convertToPrimitiveArray((Double[]) obj));
            } else if (cls == String[].class) {
                parcel.writeByte(TYPE_STRING_ARRAY);
                parcel.writeStringArray((String[]) obj);
            } else {
                throw new IllegalArgumentException("Unsupported value type ".concat(cls.getName()));
            }
        }
        parcel.writeString(str);
    }
}
