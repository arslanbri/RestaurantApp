package de.hdmstuttgart.liste.data

import android.os.Parcel
import android.os.Parcelable
import de.hdmstuttgart.liste.DetailActivity.PieChartView

data class DataClass(
    var dataImage: Int,
    var dataTitle: String,
    var dataDesc: String,
    var dataDetailImage: Int,
    var dataDescription: String,
    var pieChartData: List<PieChartView.Segment>
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readInt(),
        parcel.readString()!!,
        mutableListOf<PieChartView.Segment>().apply {
            parcel.readTypedList(this, PieChartView.Segment.CREATOR)
        }
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(dataImage)
        parcel.writeString(dataTitle)
        parcel.writeString(dataDesc)
        parcel.writeInt(dataDetailImage)
        parcel.writeString(dataDescription)
        parcel.writeTypedList(pieChartData)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<DataClass> {
        override fun createFromParcel(parcel: Parcel): DataClass {
            return DataClass(parcel)
        }

        override fun newArray(size: Int): Array<DataClass?> {
            return arrayOfNulls(size)
        }
    }
}