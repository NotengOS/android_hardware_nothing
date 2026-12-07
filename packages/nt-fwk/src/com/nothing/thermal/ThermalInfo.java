package com.nothing.thermal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public class ThermalInfo implements Parcelable {
    public static final Parcelable.Creator<ThermalInfo> CREATOR = new Parcelable.Creator<ThermalInfo>() { // from class: com.nothing.thermal.ThermalInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ThermalInfo createFromParcel(Parcel in) {
            return new ThermalInfo(in.readString(), in.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ThermalInfo[] newArray(int size) {
            return new ThermalInfo[size];
        }
    };
    private final int mStatus;
    private final String mUnit;

    public ThermalInfo(String unit, int status) {
        this.mUnit = unit;
        this.mStatus = status;
    }

    public String getUnit() {
        return this.mUnit;
    }

    public int getStatus() {
        return this.mStatus;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mUnit);
        dest.writeInt(this.mStatus);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int hashCode() {
        int hash = this.mUnit.hashCode();
        return (hash * 31) + this.mStatus;
    }

    public boolean equals(Object o) {
        if (!(o instanceof ThermalInfo)) {
            return false;
        }
        ThermalInfo other = (ThermalInfo) o;
        return other.mStatus == this.mStatus && other.mUnit.equals(this.mUnit);
    }

    public String toString() {
        return "ThermalInfo{mType=" + this.mUnit + ", mStatus=" + this.mStatus + "}";
    }
}
