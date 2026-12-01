package com.alibaba.mtl.appmonitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.appmonitor.pool.Reusable;
import ii.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class MeasureValue implements IMerge<MeasureValue>, Reusable, Parcelable {
    public static final Parcelable.Creator<MeasureValue> CREATOR = new Parcelable.Creator<MeasureValue>() { // from class: com.alibaba.mtl.appmonitor.model.MeasureValue.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MeasureValue createFromParcel(Parcel parcel) {
            return MeasureValue.readFromParcel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MeasureValue[] newArray(int i12) {
            return new MeasureValue[i12];
        }
    };
    private List<Bucket> buckets;
    private boolean finish;
    private Double offset;
    private double value;

    public class Bucket {
        private long count = 0;
        private Double max;
        private Double min;

        public Bucket(Double d12, Double d13) {
            this.min = d12;
            this.max = d13;
        }

        public boolean in(Double d12) {
            if (d12 == null) {
                return false;
            }
            Double dValueOf = this.min;
            Double dValueOf2 = this.max;
            if (dValueOf == null) {
                dValueOf = Double.valueOf(Double.MIN_VALUE);
            }
            if (dValueOf2 == null) {
                dValueOf2 = Double.valueOf(Double.MAX_VALUE);
            }
            return d12.doubleValue() >= dValueOf.doubleValue() && d12.doubleValue() < dValueOf2.doubleValue();
        }

        public void increase() {
            this.count++;
        }
    }

    @Deprecated
    public MeasureValue() {
    }

    public static MeasureValue create() {
        return (MeasureValue) a.f55986b.c(MeasureValue.class, new Object[0]);
    }

    private Bucket getBucket(double d12) {
        if (this.buckets == null) {
            return null;
        }
        for (int i12 = 0; i12 < this.buckets.size(); i12++) {
            if (this.buckets.get(i12).in(Double.valueOf(d12))) {
                return this.buckets.get(i12);
            }
        }
        return null;
    }

    public static MeasureValue readFromParcel(Parcel parcel) {
        MeasureValue measureValueCreate = null;
        try {
            boolean z12 = parcel.readInt() != 0;
            Double dValueOf = Double.valueOf(parcel.readDouble());
            double d12 = parcel.readDouble();
            measureValueCreate = create();
            measureValueCreate.finish = z12;
            measureValueCreate.offset = dValueOf;
            measureValueCreate.value = d12;
            return measureValueCreate;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return measureValueCreate;
        }
    }

    @Override // com.alibaba.appmonitor.pool.Reusable
    public synchronized void clean() {
        this.value = 0.0d;
        this.offset = null;
        this.finish = false;
        this.buckets = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.alibaba.appmonitor.pool.Reusable
    public synchronized void fill(Object... objArr) {
        if (objArr == null) {
            return;
        }
        try {
            if (objArr.length > 0) {
                this.value = ((Double) objArr[0]).doubleValue();
            }
            if (objArr.length > 1) {
                this.offset = (Double) objArr[1];
                this.finish = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized Map<String, Double> getBuckets() {
        try {
            if (this.buckets == null) {
                return null;
            }
            HashMap map = new HashMap();
            for (Bucket bucket : this.buckets) {
                if (bucket.count > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(bucket.min == null ? "-∞" : bucket.min);
                    sb2.append(",");
                    sb2.append(bucket.max == null ? "∞" : bucket.max);
                    map.put(sb2.toString(), Long.valueOf(bucket.count));
                }
            }
            return map;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public Double getOffset() {
        return this.offset;
    }

    public double getValue() {
        return this.value;
    }

    public boolean isFinish() {
        return this.finish;
    }

    public synchronized void setBuckets(Measure measure) {
        try {
            List<Double> bounds = measure.getBounds();
            if (bounds != null && bounds.size() >= 2) {
                if (this.buckets != null) {
                    return;
                }
                this.buckets = new ArrayList();
                int i12 = 0;
                while (true) {
                    int i13 = i12 + 1;
                    if (i13 >= bounds.size()) {
                        break;
                    }
                    this.buckets.add(new Bucket(bounds.get(i12), bounds.get(i13)));
                    i12 = i13;
                }
                Bucket bucket = getBucket(this.value);
                if (bucket != null) {
                    bucket.increase();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setFinish(boolean z12) {
        this.finish = z12;
    }

    public void setOffset(double d12) {
        this.offset = Double.valueOf(d12);
    }

    public void setValue(double d12) {
        this.value = d12;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        try {
            parcel.writeInt(this.finish ? 1 : 0);
            Double d12 = this.offset;
            parcel.writeDouble(d12 == null ? 0.0d : d12.doubleValue());
            parcel.writeDouble(this.value);
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    public MeasureValue(double d12) {
        this.value = d12;
    }

    @Override // com.alibaba.mtl.appmonitor.model.IMerge
    public synchronized void merge(MeasureValue measureValue) {
        if (measureValue == null) {
            return;
        }
        try {
            this.value += measureValue.getValue();
            if (measureValue.getOffset() != null) {
                if (this.offset == null) {
                    this.offset = Double.valueOf(0.0d);
                }
                this.offset = Double.valueOf(this.offset.doubleValue() + measureValue.getOffset().doubleValue());
            }
            Bucket bucket = getBucket(measureValue.getValue());
            if (bucket != null) {
                bucket.increase();
            }
        } catch (Throwable unused) {
        }
    }

    public static MeasureValue create(double d12) {
        return (MeasureValue) a.f55986b.c(MeasureValue.class, Double.valueOf(d12));
    }

    @Deprecated
    public MeasureValue(double d12, double d13) {
        this.offset = Double.valueOf(d13);
        this.value = d12;
        this.finish = false;
    }

    public static MeasureValue create(double d12, double d13) {
        return (MeasureValue) a.f55986b.c(MeasureValue.class, Double.valueOf(d12), Double.valueOf(d13));
    }
}
